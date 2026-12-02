<template>
	<div class="nf-list-page">
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">服务分类</span>
			<h2 class="nf-page-hero__title">服务分类管理</h2>
			<p class="nf-page-hero__desc">管理动态表单服务分类，支持按名称与启用状态筛选，配置分类图标、模板字段及启用开关</p>
		</div>

		<div class="nf-filter-card">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>
				<span>筛选条件</span>
			</div>
			<div class="nf-filter-row">
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">分类名称</span>
					<el-input v-model="search" class="nf-filter-item__control" placeholder="请输入空投名称"
						@keydown.enter.native="phoneSelect">
					</el-input>
				</div>
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">启用状态</span>
					<el-select v-model="statusKt" class="nf-filter-item__control" @change="phoneSelect">
						<el-option v-for="item in statuss" :key="item.value" :label="item.title" :value="item.value">
						</el-option>
					</el-select>
				</div>
			</div>
			<div class="nf-filter-row nf-filter-row--actions">
				<div class="nf-filter-actions">
					<el-button type="primary" icon="el-icon-search" @click="phoneSelect">查询</el-button>
					<el-button type="primary" icon="el-icon-refresh" @click="cleans">重置</el-button>
					<el-button :disabled="!isAuth('locality:add')" type="primary" icon="el-icon-plus"
						@click="openDialog(null,1)">添加</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card">
		<el-table v-loading="tableDataLoading" :data="classList.records" class="nf-data-table">
			<el-table-column label="编号" prop="classId" width="80">
			</el-table-column>
			<el-table-column label="分类名称" prop="className">
			</el-table-column>
			<el-table-column label="图标" prop="cardFront" width="100">
				<template slot-scope="scope">
					<div v-if="scope.row.classImg == null || scope.row.classImg == ''">
						暂无图片
					</div>
					<div v-if="scope.row.classImg" style="display:flex;flex-wrap: wrap;">
						<el-popover placement="top-start" title="" trigger="hover">
							<img slot="reference" :src="scope.row.classImg" alt=""
								style="width: 50px; height: 50px">
							<img :src="scope.row.classImg" alt="" style="width: 200px; height: 200px">
						</el-popover>
					</div>
				</template>
			</el-table-column>
			<el-table-column label="是否启用" prop="isEnable">
				<template slot-scope="scope">
					<el-switch v-model="scope.row.isEnable" :active-value="openValue"
						:disabled="!isAuth('userList:delete')" :inactive-value="closeValue" active-color="#13ce66"
						inactive-color="#ff4949" @change="change(scope.row.isEnable,scope.row.classId)">
					</el-switch>
				</template>
			</el-table-column>
			<el-table-column label="备注" prop="remarks">
			</el-table-column>
			<el-table-column label="创建时间" prop="createTime" width="160">
			</el-table-column>
			<el-table-column align="center" fixed='right' label="操作" prop="id" width="240">
				<template slot-scope="scope">
					<el-button :disabled="!isAuth('locality:update')" size="mini" type="primary"
						@click="openDialog(scope.row,2)">修改
					</el-button>
					<el-button :disabled="!isAuth('locality:delete')" size="mini" type="danger"
						@click="kongtoudelete(scope.row)">删除
					</el-button>
					<el-button size="mini" type="primary" @click="getTableByClassId(scope.row.classId)">模板
					</el-button>
				</template>
			</el-table-column>
		</el-table>
		<div class="nf-table-card__footer">
			<el-pagination :current-page="page" :page-size="limit" :page-sizes="[10, 20, 30, 50, 100]"
				:total="classList.total" layout="total,sizes, prev, pager, next,jumper" @size-change="handleSizeChange"
				@current-change="handleCurrentChange">
			</el-pagination>
		</div>
		</div>
		<!--新增分类弹窗-->
		<el-dialog :title="title" :visible.sync="dialogVisible" width="60%" @close="close" center>
			<el-form ref="dynamicValidateForm" :model="dynamicValidateForm" class="demo-dynamic" label-width="100px">
				<el-form-item :rules="[
						  { required: true, message: '请输入分类名称', trigger: 'blur' },
   					 ]" label="分类名称" prop="className">
					<el-input v-model="dynamicValidateForm.className" placeholder="请输入分类名称"></el-input>
				</el-form-item>
				<el-form-item label="启用" prop="isEnable">
					<el-radio-group v-model="dynamicValidateForm.isEnable">
						<el-radio :label="1">启用</el-radio>
						<el-radio :label="0">不启用</el-radio>
					</el-radio-group>
				</el-form-item>
				<el-form-item :rules="[
						  { required: true, message: '请上传图标', trigger: 'blur' },
   					 ]" label="图标" prop="classImg">
					<el-upload :action="$http.adornUrl('alioss/upload')" :on-success="handleAvatarSuccess"
						:show-file-list="false" class="avatar-uploader">
						<img v-if="dynamicValidateForm.classImg" :src="dynamicValidateForm.classImg" class="avatar">
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</el-form-item>
				<el-form-item :rules="[
						  { required: true, message: '请输入备注', trigger: 'blur' },
   					 ]" label="备注" prop="remarks">
					<el-input v-model="dynamicValidateForm.remarks" :rows="4" placeholder="请输入备注"
						type="textarea"></el-input>
				</el-form-item>
			</el-form>
			<span slot="footer" class="dialog-footer">
				<el-button @click="dialogVisible = false">取 消</el-button>
				<el-button type="primary" @click="submitForm('dynamicValidateForm')">确 定</el-button>
			</span>
		</el-dialog>
		<!--查看模板弹窗-->
		<el-dialog :visible.sync="show" :close-on-click-modal="false" title="模板" width="90%">
			<el-button size="mini" style="margin-bottom: 10px" type="primary" @click="addRow">新增</el-button>
			<el-table :data="mubanData" border style="width: 100%">
				<el-table-column label="列名称" prop="columnName">
					<template slot-scope="scope">
						<el-input v-model="scope.row.columnName" placeholder="请输入列名称"></el-input>
					</template>
				</el-table-column>
				<el-table-column label="列描述" prop="columnComment">
					<template slot-scope="scope">
						<el-input v-model="scope.row.columnComment" placeholder="请输入列描述"></el-input>
					</template>
				</el-table-column>
				<el-table-column label="列长度" prop="columnLength">
					<template slot-scope="scope">
						<el-input v-model="scope.row.columnLength" placeholder="请输入列长度" type="number"></el-input>
					</template>
				</el-table-column>
				<el-table-column label="是否必填" prop="isRequired">
					<template slot-scope="scope">
						<el-select v-model="scope.row.isRequired" placeholder="请选择">
							<el-option :key="1" :value="1" label="是"></el-option>
							<el-option :key="0" :value="0" label="否"></el-option>
						</el-select>
					</template>
				</el-table-column>
				<el-table-column label="显示类型" prop="htmlType">
					<template slot-scope="scope">
						<el-select v-model="scope.row.htmlType" placeholder="请选择">
							<el-option :key="1" :value="1" label="文本框"></el-option>
							<el-option :key="2" :value="2" label="文本域"></el-option>
							<el-option :key="3" :value="3" label="下拉框"></el-option>
							<el-option :key="4" :value="4" label="复选框"></el-option>
							<el-option :key="5" :value="5" label="单选框"></el-option>
							<el-option :key="6" :value="6" label="日期控件"></el-option>
						</el-select>
					</template>
				</el-table-column>
				<el-table-column label="选项值" prop="optionJson" width="80">
					<template slot-scope="scope">
						<el-button size="small" type="text"
							@click.native="insterOptionJson(scope.row,scope.row.$index)">编辑
						</el-button>
					</template>
				</el-table-column>
				<el-table-column label="展示类型" prop="showType" width="170">
					<template slot-scope="scope">
						<el-select v-model="scope.row.showType" placeholder="请选择">
							<el-option :key="1" :value="1" label="仅用户端展示"></el-option>
							<el-option :key="2" :value="2" label="仅管理端展示"></el-option>
							<el-option :key="3" :value="3" label="全部展示"></el-option>
						</el-select>
					</template>
				</el-table-column>
				<el-table-column label="排序" prop="sort">
					<template slot-scope="scope">
						<el-input v-model="scope.row.sort" placeholder="请输入排序号" type="number"></el-input>
					</template>
				</el-table-column>
				<el-table-column fixed="right" label="操作" width="100">
					<template slot-scope="scope">
						<el-button size="small" type="text" @click="deleteRow(scope.$index)">删除</el-button>
					</template>
				</el-table-column>
			</el-table>
			<span slot="footer" class="dialog-footer">
				<el-button @click="show = false">取 消</el-button>
				<el-button type="primary" @click="addRows()">确 定</el-button>
			</span>
		</el-dialog>
		<!--增加选项值弹窗-->
		<el-dialog :visible.sync="show2" :close-on-click-modal="false" title="选项值" width="30%" @close="close2">
			<el-button size="mini" style="margin-bottom: 10px" type="primary" @click="addOptionJson">新增</el-button>
			<el-table :data="mubanData2" border style="width: 100%">
				<el-table-column label="选项值" prop="value">
					<template slot-scope="scope">
						<el-input v-model="scope.row.value" placeholder="请输入选项值"></el-input>
					</template>
				</el-table-column>

				<el-table-column fixed="right" label="操作" width="100">
					<template slot-scope="scope">
						<el-button size="small" type="text" @click="deleteoptionJson(scope.$index)">删除</el-button>
					</template>
				</el-table-column>
			</el-table>
			<span slot="footer" class="dialog-footer">
				<el-button @click="show2 = false">取 消</el-button>
				<el-button type="primary" @click="installSelectValue()">确 定</el-button>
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
				show: false,
				dynamicValidateForm: {
					className: '', //分类名称
					isEnable: 1, //1:启用  2:不启用
					classImg: '', //图标
					remarks: '', //备注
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
						value: 0,
						title: '不启用'
					},
					{
						value: 1,
						title: '启用'
					}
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
			//保存模板
			addRows() {
				this.mubanData.map(item => {
					if (item.columnId) {
						delete item.columnId
					}
					if (item.classId) {
						delete item.classId
					}
				})
				let flag = true;
				let obj = {
					classId: this.classId,
					columnData: this.mubanData,
				}
				obj.columnData.map(item => {
					if (item.columnName === '') {
						this.$message({
							type: 'error',
							message: '列名称不能为空'
						})
						flag = false;
					} else if (item.columnComment === '') {
						this.$message({
							type: 'error',
							message: '列描述不能为空'
						})
						flag = false;
					} else if (item.columnLength === '') {
						this.$message({
							type: 'error',
							message: '列长度不能为空'
						})
						flag = false;
					} else if (item.htmlType === 3 || item.htmlType === 4 || item.htmlType === 5) {
						if (item.optionJson.length === 0) {
							this.$message({
								type: 'error',
								message: '选项值不能为空'
							})
							flag = false;
						}
					} else if (item.sort === '') {
						this.$message({
							type: 'error',
							message: '排序值不能为空'
						})
						flag = false;
					}
				})
				if (flag === true) { //表格表单校验通过后提交数据
					console.log()
					this.$http({
						url: this.$http.adornUrl('admin/scTableColumn/insertScTable'),
						method: 'post',
						data: this.$http.adornData(obj)
					}).then(({
						data
					}) => {
						if (data.code === 0) {
							this.$message({
								type: 'success',
								message: '操作成功'
							})
							this.getClassList()
							this.show = false
						} else {
							this.$message({
								type: 'error',
								message: data.msg
							})
						}
					});
				}
			},
			//新增模板
			addRow() {
				let obj = {
					columnName: '', //字段名
					columnComment: '', //字段描述
					columnLength: '', //字段长度
					isRequired: 1, //是否必填
					htmlType: 1, //显示类型
					optionJson: [], //选项值
					showType: 2, //展示类型
					sort: '', //排序
				}
				this.mubanData.push(obj)
			},
			//删除模板
			deleteRow(index) {
				console.log(index)
				this.mubanData.splice(index, 1)
			},
			//插入选项值
			installSelectValue() {
				let arr = []
				this.mubanData2.map(item => {
					arr.push(item.value)
				})
				this.mubanData.map(item => {
					if (this.columnId === item.columnId) {
						item.optionJson = arr
					}
				})
				this.show2 = false
				console.log(this.mubanData)
			},
			//删除选项值
			deleteoptionJson(index) {
				this.mubanData2.splice(index, 1)
			},
			close2() {
				this.mubanData2 = []
			},
			//新增选项值
			addOptionJson() {
				let obj = {}
				this.mubanData2.push(obj)
				console.log(this.mubanData2)
			},
			//插入选项值
			insterOptionJson(row, index) {
				let arr = JSON.parse(JSON.stringify(row.optionJson))
				arr.map(item => {
					let obj = {
						value: item,
					}
					this.mubanData2.push(obj)
				})
				this.columnId = row.columnId
				this.show2 = true
			},
			//查看模板
			getTableByClassId(classId) {
				this.classId = classId
				this.$http({
					url: this.$http.adornUrl('admin/scTableColumn/getTableByClassId'),
					method: 'get',
					params: this.$http.adornParams({
						'classId': classId
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.mubanData = data.data
						this.show = true
					} else {
						this.$message({
							type: 'error',
							message: data.msg
						})
					}
				})
			},
			//关闭弹窗后初始化组件
			close() {
				this.dynamicValidateForm = {
					className: '', //分类名称
					isEnable: 1, //1:启用  2:不启用
					classImg: '', //图标
					remarks: '', //备注
					classId: '',
				}
			},
			//上传图标
			handleAvatarSuccess(res, file) {
				this.dynamicValidateForm.classImg = res.data
			},
			//新增/修改分类
			submitForm(formName) {
				this.$refs[formName].validate((valid) => {
					if (valid) {
						if (this.title == '修改') {
							this.$http({
								url: this.$http.adornUrl('admin/scTableClass/updateClass'),
								method: 'post',
								data: this.$http.adornData(this.dynamicValidateForm)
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
									this.dialogVisible = false
									this.getClassList()
								}
							})
						} else {
							this.$http({
								url: this.$http.adornUrl('admin/scTableClass/addClass'),
								method: 'post',
								data: this.$http.adornData(this.dynamicValidateForm)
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
									this.dialogVisible = false
									this.getClassList()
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
				} else {
					this.title = '修改'
					this.dynamicValidateForm = {
						className: row.className, //分类名称
						isEnable: row.isEnable, //1:启用  2:不启用
						classImg: row.classImg, //图标
						remarks: row.remarks, //备注
						classId: row.classId //分类id
					}
				}
				this.dialogVisible = true
			},
			//删除
			deleteClass(classId, type) {
				let title = ''
				if (type == 1) {
					title = '此操作将永久删除该分类和该分类下的模板与数据, 是否继续?'
				} else {
					title = '此操作将永久删除该分类, 是否继续?'
				}
				this.$confirm(title, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/scTableClass/deleteClass'),
						method: 'get',
						params: this.$http.adornParams({
							'classId': classId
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
								type: 'error',
								message: '删除失败!'
							})
							this.getClassList()
						}
					})

				}).catch(() => {
					this.$message({
						type: 'info',
						message: '已取消删除'
					})
				})
			},
			//删除分类
			kongtoudelete(row) {
				this.$http({
					url: this.$http.adornUrl('admin/scTableClass/hasTableOrData'),
					method: 'get',
					params: this.$http.adornParams({
						'classId': row.classId,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						if (data.data.columnCount > 0 || data.data.columnDataCount > 0) {
							this.deleteClass(row.classId, 1)
						} else {
							this.deleteClass(row.classId)
						}
					} else {
						this.$message({
							showClose: true,
							message: data.msg,
							type: 'error'
						})
					}
				})
			},
			//启用/不启用
			change(isEnable, classId) {
				this.$http({
					url: this.$http.adornUrl('admin/scTableClass/updateClass'),
					method: 'post',
					data: this.$http.adornData({
						'classId': classId,
						'isEnable': isEnable
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							showClose: true,
							message: '修改成功',
							type: 'success'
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
			//重置
			cleans() {
				this.page = 1
				this.statusKt = ''
				this.search = ''
				this.getClassList()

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
					url: this.$http.adornUrl('admin/scTableClass/getClassList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'className': this.search,
						'isEnable': this.statusKt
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

	.nf-filter-row--actions {
		margin-top: 12px;
		padding-top: 12px;
		border-top: 1px solid var(--nf-border, #e8eaed);
	}

	.nf-filter-item {
		display: inline-flex;
		align-items: center;
		gap: 8px;
	}

	.nf-filter-item__label {
		font-size: 13px;
		color: var(--nf-text-regular, #303133);
		white-space: nowrap;
	}

	.nf-filter-item__control {
		width: 200px;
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

<style>
	.customWidth {
		width: 80% !important;
	}

	.avatar-uploader .el-upload {
		border: 1px dashed #d9d9d9;
		border-radius: 6px;
		cursor: pointer;
		position: relative;
		overflow: hidden;
	}

	.avatar-uploader .el-upload:hover {
		border-color: #ff76a1;
	}

	.avatar-uploader-icon {
		font-size: 28px;
		color: #8c939d;
		width: 178px;
		height: 178px;
		line-height: 178px;
		text-align: center;
	}

	.avatar {
		width: 178px;
		height: 178px;
		display: block;
	}

	.adver_main.box {
		display: block;
		max-width: 100%;
		text-align: center;
		border: 1px dotted rgba(67, 79, 103, .4);
	}

	.cards {
		padding: 0 8px;
		margin-bottom: 15px;
	}

	.adver_main.box a {
		display: flex;
		justify-content: center;
		height: 150px;
		line-height: 150px;
		text-decoration: none
	}

	.bannerManin {
		border: 1px solid #e8e8e8;
		font-size: 14px;
		padding: 0 24px;
		display: flex;
		justify-content: center;
		align-items: center;
		height: 113px;
		color: rgba(0, 0, 0, .65);
	}

	.bannerManin span {
		display: inline-block;
		margin-left: 5px;
	}

	.bannerManin img {
		width: 48px;
		height: 48px;
		border-radius: 50%;
	}

	.bannerbtn {
		display: flex;
		border-top: none !important;
		border: 1px solid #e8e8e8;
		padding: 11px;
		font-size: 14px;
		color: #ff76a1;
	}

	.bannerbtn a {
		flex: 1;
		text-align: center;
		color: #ff76a1 !important;
		text-decoration: none;
	}

	.imgs {
		position: relative;
		border-radius: 6px;
		width: 148px;
		height: 148px;
		margin-right: 10px;
		display: inline-block;
	}

	.dels {
		position: absolute;
		top: 0;
		left: 0;
		display: none;
	}

	.dels .el-icon-delete {
		line-height: 148px;
		padding-left: 58px;
		font-size: 25px;
		color: #fff;
	}

	.imgs:hover .dels {
		width: 100%;
		height: 100%;
		background: #000;
		display: block;
		opacity: 0.5;
	}

	.bqList {
		padding: 4px 14px;
		margin: 4px;
		border: 1px solid #efefef;
		font-size: 12px;
		color: #999;
		border-radius: 4px;
		margin-right: 15px;
	}

	.delss {
		display: none;
		position: relative;
	}

	.delss .el-icon-delete {
		position: absolute;
		top: 0;
	}

	.bqList:hover .delss {
		display: initial;
		opacity: 0.5;

	}

	.tj {
		padding: 6px !important;
		margin: 4px;
		font-size: 12px;
		border: 1px solid #ccc;
		border-radius: 4px;
	}
</style>