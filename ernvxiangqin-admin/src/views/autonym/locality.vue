<template>
	<div class="nf-list-page">
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">筛选配置</span>
			<h2 class="nf-page-hero__title">筛选配置</h2>
			<p class="nf-page-hero__desc">管理年龄与身高筛选区间，支持按类型筛选及添加、修改、删除配置项</p>
		</div>

		<div class="nf-filter-card">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>
				<span>筛选条件</span>
			</div>
			<div class="nf-filter-row">
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">类型</span>
					<el-select v-model="typeT" class="nf-filter-item__control" @change="select()">
						<el-option v-for="(item,index) in statuss" :key="index" :label="item.title"
							:value="item.value">
						</el-option>
					</el-select>
				</div>
			</div>
			<div class="nf-filter-row nf-filter-row--actions">
				<div class="nf-filter-actions">
					<el-button type="primary" icon="el-icon-search" @click="phoneSelect">查询</el-button>
					<el-button :disabled="!isAuth('locality:add')" type="primary" icon="el-icon-plus"
						@click="openDialog(null,1)">添加</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card">
			<el-table v-loading="tableDataLoading" :data="classList.records" class="nf-data-table">
				<el-table-column label="编号" prop="screenId" width="80">
				</el-table-column>
				<el-table-column label="类型" prop="type">
					<template slot-scope="scope">
						<div v-if="scope.row.type==1">年龄筛选</div>
						<div v-if="scope.row.type==2">身高筛选</div>
					</template>
				</el-table-column>
				<el-table-column label="最小值" prop="minMoney">
				</el-table-column>
				<el-table-column label="最大值" prop="maxMoney">
				</el-table-column>
				<el-table-column label="排序" prop="sort">
				</el-table-column>
				<el-table-column label="创建时间" prop="createTime" width="160">
				</el-table-column>
				<el-table-column align="center" fixed='right' label="操作" prop="id" width="240">
					<template slot-scope="scope">
						<el-button :disabled="!isAuth('locality:update')" type="primary"
							@click="openDialog(scope.row,2)">修改
						</el-button>
						<el-button :disabled="!isAuth('locality:delete')" type="danger"
							@click="kongtoudelete(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="nf-table-card__footer">
				<el-pagination :current-page="page" :page-size="limit" :page-sizes="[10, 20, 30, 50, 100]"
					:total="classList.total" layout="total,sizes, prev, pager, next,jumper"
					@size-change="handleSizeChange" @current-change="handleCurrentChange">
				</el-pagination>
			</div>
		</div>

		<!--新增分类弹窗-->
		<el-dialog :title="title" :visible.sync="dialogVisible" width="60%" center>
			<el-form ref="dynamicValidateForm" :model="dynamicValidateForm" class="demo-dynamic" label-width="100px">
				<el-form-item label="类型" prop="minMoney">
					<el-radio-group v-model="dynamicValidateForm.type">
						<el-radio :label="1">年龄筛选</el-radio>
						<el-radio :label="2">身高筛选</el-radio>
					</el-radio-group>
				</el-form-item>
				<el-form-item label="最小值" prop="minMoney">
					<el-input v-model="dynamicValidateForm.minMoney" placeholder="请输入最小值"></el-input>
				</el-form-item>
				<el-form-item label="最大值" prop="maxMoney">
					<el-input v-model="dynamicValidateForm.maxMoney" placeholder="请输入最大值"></el-input>
				</el-form-item>
				<el-form-item label="排序" prop="sort">
					<el-input v-model="dynamicValidateForm.sort" placeholder="请输入排序" type="number"></el-input>
				</el-form-item>
			</el-form>
			<span slot="footer" class="dialog-footer">
				<el-button @click="dialogVisible = false">取 消</el-button>
				<el-button type="primary" @click="submitForm('dynamicValidateForm')">确 定</el-button>
			</span>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				mubanData2: [],
				mubanData: [],
				typeT:'',
				show: false,
				dynamicValidateForm: {
					minMoney: '',
					maxMoney: '', 
					sort: '', 
					type:1,
				},
				title: '新增',
				dialogVisible: false,
				closeValue: 0,
				openValue: 1,
				statusKt: '',
				statuss: [{
						value: '',
						title: '全部'
					},
					{
						value: 1,
						title: '年龄筛选'
					},
					{
						value: 2,
						title: '身高筛选'
					},
				],
				search: '',
				page: 1,
				limit: 10,
				classList: {},
				tableDataLoading: false,
				show2: false,
				columnId: '',
				classId: '',
			}
		},
		mounted() {
			this.getClassList()
		},
		methods: {
			//新增/修改分类
			submitForm(formName) {
				
				if (this.dynamicValidateForm.type===''||this.dynamicValidateForm.type==null) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择类型',
						type: 'warning'
					})
					return
				}
				if (this.dynamicValidateForm.minMoney===''&&this.dynamicValidateForm.maxMoney==='') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '最小值和最大值不能同时为空',
						type: 'warning'
					})
					return
				}
				this.$refs[formName].validate((valid) => {
					if (valid) {
						if (this.title == '修改') {
							this.$http({
								url: this.$http.adornUrl('admin/screenMoney/saveScreenMoney'),
								method: 'post',
								params: this.$http.adornParams(this.dynamicValidateForm)
							}).then(({
								data
							}) => {
								if (data.code == 0) {
									this.$message({
										type: 'success',
										message: '修改成功!'
									})
									this.dialogVisible = false
									this.getClassList()
								} else {
									this.$message({
										type: 'error',
										message: data.msg
									})
									// this.dialogVisible = false
									// this.getClassList()
								}
							})
						} else {
							this.$http({
								url: this.$http.adornUrl('admin/screenMoney/saveScreenMoney'),
								method: 'post',
								params: this.$http.adornParams(this.dynamicValidateForm)
							}).then(({
								data
							}) => {
								if (data.code == 0) {
									this.$message({
										type: 'success',
										message: '新增成功!'
									})
									this.dialogVisible = false
									this.getClassList()
								} else {
									this.$message({
										type: 'error',
										message: data.msg
									})
									// this.dialogVisible = false
									// this.getClassList()
								}
							})
						}

					} else {
						console.log('error submit!!')
						return false
					}
				})
			},
			//打开弹窗
			openDialog(row, type) {
				if (type == 1) {
					this.title = '新增'
					this.dynamicValidateForm = {
						minMoney: '',
						maxMoney: '', 
						sort: '', 
						screenId: '',
						type:1,
					}
				} else {
					this.title = '修改'
					this.dynamicValidateForm = {
						minMoney: row.minMoney, 
						maxMoney: row.maxMoney, 
						sort: row.sort, 
						screenId: row.screenId ,
						type:row.type
					}
				}
				this.dialogVisible = true
			},
			
			//删除分类
			kongtoudelete(row) {
				this.$http({
					url: this.$http.adornUrl('admin/screenMoney/deleteScreenMoney'),
					method: 'post',
					params: this.$http.adornParams({
						'screenId': row.screenId,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							type: 'success',
							message: '删除成功!'
						})
						this.getClassList()
					} else {
						this.$message({
							showClose: true,
							message: data.msg,
							type: 'error'
						})
					}
				})
			},
			//查询
			phoneSelect() {
				this.page = 1
				this.getClassList()
			},
			//获取分类列表数据
			getClassList() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/screenMoney/getScreenMoneyList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'type':this.typeT
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if (data.code == 0) {
						this.classList = data.data
					}
				})
			},
			//分页
			handleSizeChange(val) {
				this.limit = val
				this.getClassList()
			},
			handleCurrentChange(val) {
				this.page = val
				this.getClassList()
			},
			select(){
				this.page = 1
				this.getClassList()
			},
		},

	}
</script>

<style scoped="scoped">
	.nf-list-page {
		padding: 0;
		overflow-x: hidden;
	}

	.nf-filter-row {
		display: flex;
		flex-wrap: wrap;
		align-items: center;
		gap: 12px;
	}

	.nf-filter-actions {
		display: inline-flex;
		align-items: center;
		flex-wrap: wrap;
		gap: 8px;
	}

	.nf-table-card__footer {
		display: flex;
		justify-content: center;
		padding-top: 12px;
		margin-top: 4px;
	}

	.nf-data-table >>> .el-table__header th {
		background: var(--nf-sidebar-bg-alt, #f7f8fa);
		color: var(--nf-text-primary, #1a2433);
		font-weight: 500;
	}
</style>
