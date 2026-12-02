<template>
	<div class="nf-list-page">
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">会员配置</span>
			<h2 class="nf-page-hero__title">会员类型列表</h2>
			<p class="nf-page-hero__desc">配置会员套餐名称、价格、月数及曝光/联系方式权益次数，支持新增、编辑、启用与删除</p>
		</div>

		<div class="nf-filter-card">
			<div class="nf-filter-card__head">
				<i class="el-icon-setting"></i>
				<span>操作</span>
			</div>
			<div class="nf-filter-row">
				<p class="nf-filter-tip">维护各档会员权益与定价，新增后可通过启用开关控制前台展示</p>
				<div class="nf-filter-actions">
					<el-button type="primary" icon="el-icon-plus" @click="addVipType(1,{})"
						:disabled="!isAuth('coupon:add')">新增</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card">
			<el-table v-loading="tableDataLoading" :data="list.records" class="nf-data-table">
				<el-table-column label="编号" prop="id" width="80">
				</el-table-column>
				<el-table-column label="名称" prop="vipName">
				</el-table-column>
				<el-table-column label="月数" prop="vipMonthCount">
				</el-table-column>
				<el-table-column label="会员价格" prop="money">
				</el-table-column>
				<el-table-column label="手动曝光的次数" prop="addRecommendCount">
				</el-table-column>
				<el-table-column label="获取联系方式的次数" prop="addPhoneCount">
				</el-table-column>
				<el-table-column label="时间" prop="updateTime">
				</el-table-column>
				<el-table-column fixed="right" label="是否启用">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.isEnable" :active-value="1" :inactive-value="0"
							active-color="#13ce66" inactive-color="#ff4949"
							@change="e=>change(e,scope.row)" :disabled="!isAuth('coupon:update')">
						</el-switch>
					</template>
				</el-table-column>
				<el-table-column fixed="right" label="操作" width="160">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="addVipType(2,scope.row)"
							:disabled="!isAuth('coupon:update')">编辑</el-button>
						<el-button size="mini" type="danger" @click="deleteVipType(scope.row.id)"
							:disabled="!isAuth('coupon:delete')">删除</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="nf-table-card__footer">
				<el-pagination :current-page="page" :page-size="limit" :page-sizes="[10, 20, 30, 50, 100]"
					:total="list.total" layout="total,sizes, prev, pager, next,jumper"
					@size-change="handleSizeChange" @current-change="handleCurrentChange">
				</el-pagination>
			</div>
		</div>

		<!--新增弹窗-->
		<el-dialog :title="dialogVisibleTitle" :visible.sync="dialogVisible" width="60%"
			@close="resetForm('ruleForm')">
			<el-form ref="ruleForm" :model="ruleForm" :rules="rules" class="demo-ruleForm" label-width="200px">
				<el-form-item label="会员名称" prop="vipName">
					<el-input v-model="ruleForm.vipName" placeholder="请输入会员名称"></el-input>
				</el-form-item>
				<el-form-item label="会员价格" prop="money">
					<el-input v-model="ruleForm.money" placeholder="请输入会员价格" type="number"></el-input>
				</el-form-item>
				<el-form-item label="手动曝光的次数" prop="addRecommendCount">
					<el-input v-model="ruleForm.addRecommendCount" placeholder="请输入手动曝光的次数" type="number"></el-input>
				</el-form-item>
				<el-form-item label="获取联系方式的次数" prop="addPhoneCount">
					<el-input v-model="ruleForm.addPhoneCount" placeholder="请输入获取联系方式的次数" type="number"></el-input>
				</el-form-item>
				<el-form-item label="月数" prop="vipMonthCount">
					<el-input-number v-model="ruleForm.vipMonthCount" :min="1" label="请输入月数"></el-input-number>
				</el-form-item>
				<el-form-item label="是否启用" prop="isEnable">
					<el-radio v-model="ruleForm.isEnable" :label="1">启用</el-radio>
					<el-radio v-model="ruleForm.isEnable" :label="0">不启用</el-radio>
				</el-form-item>
			</el-form>
			<span slot="footer" class="dialog-footer">
				<el-button @click="dialogVisible = false">取 消</el-button>
				<el-button type="primary" @click="submitForm('ruleForm')">确 定</el-button>
			</span>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				page: 1,
				limit: 10,
				list: {},
				dialogVisible: false,
				tableDataLoading: false,
				dialogVisibleTitle: '',
				ruleForm: {
					vipName: '',
					money: '',
					discountMoney: '',
					vipMonthCount: '',
					isEnable: 1,
					id: '',
					addRecommendCount:'',
					addPhoneCount:'',
				},
				rules: { //表单验证
					vipName: [{
						required: true,
						message: '请输入会员名称',
						trigger: 'blur'
					}, ],
					money: [{
						required: true,
						message: '请输入会员价格',
						trigger: 'blur'
					}, ],
					addRecommendCount: [{
						required: true,
						message: '请输入手动曝光的次数',
						trigger: 'blur'
					}, ],
					addPhoneCount: [{
						required: true,
						message: '请输入获取联系方式的次数',
						trigger: 'blur'
					}, ],
					vipMonthCount: [{
						required: true,
						message: '请输入月数',
						trigger: 'blur'
					}, ],
					isEnable: [{
						required: true,
						message: '请选择',
						trigger: 'blur'
					}, ],
				}
			}
		},
		mounted() {
			this.dataSelect()
		},
		methods: {
			//删除
			deleteVipType(id) {
				this.$confirm('此操作将永久删除该分类, 是否继续?', '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/vipDetails/deleteVipDetails'),
						method: 'get',
						params: this.$http.adornParams({
							id: id
						})
					}).then(({
						data
					}) => {
						if (data && data.code === 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
							})
							this.dataSelect()
						} else {
							this.$message.error(data.msg)
						}

					})
				}).catch(() => {
					this.$message({
						type: 'info',
						message: '已取消删除'
					});
				});
			},
			//启用不启用
			change(e, row) {
				let obj = {
					vipName: row.vipName,
					money: row.money,
					discountMoney: row.discountMoney,
					vipMonthCount: row.vipMonthCount,
					isEnable: e,
					id: row.id,
					addRecommendCount: row.addRecommendCount,
					addPhoneCount: row.addPhoneCount,
					
					
				}
				this.$http({
					url: this.$http.adornUrl('admin/vipDetails/updateVipDetails'),
					method: 'post',
					data: this.$http.adornData(obj)
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
						})
						this.dialogVisible = false
						this.dataSelect()
					} else {
						this.dialogVisible = false
						this.$message.error(data.msg)
					}

				})
			},
			//重置表单
			resetForm(formName) {
				this.$refs[formName].resetFields()
				this.ruleForm = {
					vipName: '',
					money: '',
					discountMoney: '',
					vipMonthCount: '',
					isEnable: '1',
					id: '',
					addRecommendCount: '',
					addPhoneCount: '',
				}
			},
			//提交
			submitForm(formName) {
				this.$refs[formName].validate((valid) => {
					if (valid) {
						if (this.ruleForm.id === '') {
							this.$http({
								url: this.$http.adornUrl('admin/vipDetails/insetVipDetails'),
								method: 'post',
								data: this.$http.adornData(this.ruleForm)
							}).then(({
								data
							}) => {
								if (data && data.code === 0) {
									this.$message({
										message: '操作成功',
										type: 'success',
									})
									this.dialogVisible = false
									this.dataSelect()
								} else {
									this.dialogVisible = false
									this.$message.error(data.msg)
								}

							})
						} else {
							this.$http({
								url: this.$http.adornUrl('admin/vipDetails/updateVipDetails'),
								method: 'post',
								data: this.$http.adornData(this.ruleForm)
							}).then(({
								data
							}) => {
								if (data && data.code === 0) {
									this.$message({
										message: '操作成功',
										type: 'success',
									})
									this.dialogVisible = false
									this.dataSelect()
								} else {
									this.dialogVisible = false
									this.$message.error(data.msg)
								}

							})
						}

					} else {
						console.log('error submit!!')
						return false
					}
				})
			},
			//新增弹窗
			addVipType(type, row) { // type:  1:新增,2:修改
				if (type === 1) {
					this.dialogVisibleTitle = '新增'
				} else {
					this.dialogVisibleTitle = '修改'
					this.ruleForm = {
						vipName: row.vipName,
						money: row.money,
						discountMoney: row.discountMoney,
						vipMonthCount: row.vipMonthCount,
						isEnable: row.isEnable,
						id: row.id,
						addRecommendCount: row.addRecommendCount,
						addPhoneCount: row.addPhoneCount,
						
					}
				}
				this.dialogVisible = true

			},
			//分页
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			//获取会员列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/vipDetails/getVipDetailsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if (data && data.code === 0) {
						let returnData = data.data
						this.list = returnData
					}

				})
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
		justify-content: space-between;
		gap: 12px;
	}

	.nf-filter-tip {
		margin: 0;
		font-size: 13px;
		color: var(--nf-text-secondary, #606266);
		flex: 1;
		min-width: 200px;
	}

	.nf-filter-actions {
		display: inline-flex;
		align-items: center;
		gap: 8px;
		flex-shrink: 0;
	}

	.nf-table-card__footer {
		display: flex;
		justify-content: flex-end;
		padding-top: 12px;
		margin-top: 4px;
	}

	.nf-data-table >>> .el-table__header th {
		background: var(--nf-sidebar-bg-alt, #f7f8fa);
		color: var(--nf-text-primary, #1a2433);
		font-weight: 500;
	}
</style>
