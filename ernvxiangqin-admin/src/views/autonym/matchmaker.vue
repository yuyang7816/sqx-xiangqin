<template>
	<div class="nf-list-page">
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">合伙人管理</span>
			<h2 class="nf-page-hero__title">申请合伙人</h2>
			<p class="nf-page-hero__desc">查看推广员与代理商入驻申请，支持按分类、状态、姓名与电话筛选，审核通过或拒绝</p>
		</div>

		<el-tabs v-model="activeName" class="nf-tabs-bar" @tab-click="handleClick">
			<el-tab-pane label="申请列表" name="first">
				<div class="nf-filter-card nf-filter-card--in-tab">
					<div class="nf-filter-card__head">
						<i class="el-icon-search"></i>
						<span>筛选条件</span>
					</div>
					<div class="nf-filter-row">
						<div class="nf-filter-item">
							<span class="nf-filter-item__label">分类</span>
							<el-select v-model="cityT" class="nf-filter-item__control" @change="select()">
								<el-option v-for="(item,index) in statesnum2" :key="index" :label="item.label"
									:value="item.value">
								</el-option>
							</el-select>
						</div>
						<div class="nf-filter-item">
							<span class="nf-filter-item__label">状态</span>
							<el-select v-model="statusT" class="nf-filter-item__control" @change="select()">
								<el-option v-for="(item,index) in statesnum" :key="index" :label="item.label"
									:value="item.value">
								</el-option>
							</el-select>
						</div>
						<div class="nf-filter-item">
							<span class="nf-filter-item__label">姓名</span>
							<el-input v-model="userNameT" class="nf-filter-item__control" placeholder="请输入姓名"
								@keydown.enter.native="select">
							</el-input>
						</div>
						<div class="nf-filter-item">
							<span class="nf-filter-item__label">电话</span>
							<el-input v-model="dataTitleT" class="nf-filter-item__control" placeholder="请输入电话"
								@keydown.enter.native="select">
							</el-input>
						</div>
					</div>
					<div class="nf-filter-row nf-filter-row--actions">
						<div class="nf-filter-actions">
							<el-button type="primary" icon="el-icon-search" @click="select">查询</el-button>
							<el-button type="primary" icon="el-icon-refresh" @click="cleans">重置</el-button>
						</div>
					</div>
				</div>

				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" :data="tableData.list" class="nf-data-table">
						<el-table-column label="编号" prop="applyId" width="80" fixed="left">
						</el-table-column>
						<el-table-column label="分类" prop="classify">
							<template slot-scope="scope">
								<span v-if="scope.row.classify==1">推广员</span>
								<span v-if="scope.row.classify==2">代理商</span>
							</template>
						</el-table-column>
						<el-table-column label="姓名" prop="applyName">
							<template slot-scope="scope">
								<span class="nf-link" @click="updates(scope.row)">{{
									scope.row.applyName ? scope.row.applyName : '未绑定'
								}}</span>
							</template>
						</el-table-column>
						<el-table-column label="电话" prop="applyPhone">
						</el-table-column>
						<el-table-column label="年龄" prop="applyAge">
						</el-table-column>
						<el-table-column label="地址" prop="applyContent">
						</el-table-column>
						<el-table-column label="审核内容" prop="auditContent">
						</el-table-column>
						<el-table-column label="创建时间" prop="createTime">
						</el-table-column>
						<el-table-column fixed="right" label="状态" prop="status" width="80">
							<template slot-scope="scope">
								<span v-if="scope.row.status == 1" class="nf-status nf-status--warning">待审核</span>
								<span v-if="scope.row.status == 2" class="nf-status nf-status--success">通过</span>
								<span v-if="scope.row.status == 3" class="nf-status nf-status--danger">拒绝</span>
							</template>
						</el-table-column>
						<el-table-column fixed="right" label="操作" width="180">
							<template slot-scope="scope">
								<el-button :disabled="scope.row.status !== 1 || !isAuth('matchmaker:shenhe')" size="mini"
									type="warning" @click="refuseClick(scope.row)">
									拒绝
								</el-button>
								<el-button :disabled="scope.row.status !== 1 || !isAuth('matchmaker:shenhe')" size="mini"
									type="primary" @click="passClicks(scope.row)">通过
								</el-button>
							</template>
						</el-table-column>
					</el-table>
					<div class="nf-table-card__footer">
						<el-pagination :current-page="page" :page-size="limit" :page-sizes="[10, 20, 30, 50, 100]"
							:total="tableData.totalCount" layout="total,sizes, prev, pager, next,jumper"
							@size-change="handleSizeChange" @current-change="handleCurrentChange">
						</el-pagination>
					</div>
				</div>
			</el-tab-pane>
		</el-tabs>

		<!-- 审核拒绝弹框 -->
		<el-dialog :visible.sync="dialogFormVisible" center title="审核拒绝">
			<div style="margin-bottom: 10px;">
				<span
					style="width: 200px;display: inline-block;text-align: right;position: relative;top: -70px;">拒绝理由：</span>
				<el-input v-model="content" :rows="4" placeholder="请输入拒绝理由" style="width:50%;" type="textarea">
				</el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="refuseto()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	import {
		provinceAndCityData,
		regionData,
		provinceAndCityDataPlus,
		regionDataPlus,
		CodeToText,
		TextToCode
	} from 'element-china-area-data'
	import {
		jsonp
	} from 'vue-jsonp'
	var geocoder, map, markersArray = [];
	export default {
		data() {
			return {
				limit: 10,
				page: 1,
				dataTitleT: '',
				userNameT: '',
				phoneT: '',
				content: '',
				status: '',
				statusT: '',
				cityT: '',
				statesnum2: [{
						value: 1,
						label: '推广员'
					},
					{
						value: 2,
						label: '代理商'
					}
				],
				statesnum: [{
						value: '',
						label: '全部'
					},
					{
						value: 1,
						label: '待审核'
					}, {
						value: 2,
						label: '已通过'
					}, {
						value: 3,
						label: '已拒绝'
					}
				],
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: {},
				activeName: 'first',


			}
		},
		methods: {
			handleClick(tab, event) {
				if (tab._props.label === '申请列表') {
					this.page = 1
					this.limit = 10
					this.statusT = ''
					this.dataSelect()
				}
			},

			// 详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},

			//单条任务通过
			passClicks(row) {
				this.$http({
					url: this.$http.adornUrl('apply/auditApply'),
					method: 'post',
					params: this.$http.adornParams({
						'status': 2,
						'ids': row.applyId,
						'content': ''
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					}
				})
			},
			//审核拒绝
			refuseClick(rows) {
				this.status = 3
				this.helpTakeId = rows.applyId
				this.content = ''
				this.dialogFormVisible = true
			},
			refuseto() {
				if (this.content == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入拒绝理由',
						type: 'warning'
					})
					return
				}
				this.$http({
					url: this.$http.adornUrl('apply/auditApply'),
					method: 'post',
					params: this.$http.adornParams({
						'status': this.status,
						'ids': this.helpTakeId,
						'content': this.content
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.dialogFormVisible = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {}
						})
					}

				})
			},
			// 查询
			select() {
				this.page = 1
				this.limit = 10
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.statusT = ''
				this.dataTitleT = ''
				this.cityT = ''
				this.userNameT = ''
				this.phoneT = ''

				this.dataSelect()
			},
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('apply/selectApplyList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'applyPhone': this.dataTitleT,
						'status': this.statusT,
						'classify': this.cityT,
						'applyName': this.userNameT,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData
				})
			},
			dataSelect1() {
				if (this.$route.query.status) {
					this.statusT = Number(this.$route.query.status)
				} else {
					this.statusT = ''
				}
				this.dataSelect()
			},
		},
		mounted() {
			if (this.$route.query.status) {
				this.statusT = Number(this.$route.query.status)
			} else {
				this.statusT = ''
			}
			//资料列表
			this.dataSelect()
		},
		watch: {
			'$route': 'dataSelect1'
		}
	}
</script>

<style scoped="scoped">
	.nf-list-page {
		padding: 0;
		overflow-x: hidden;
	}

	.nf-filter-card--in-tab {
		margin-bottom: 12px;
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
		width: 160px;
	}

	.nf-filter-actions {
		display: inline-flex;
		align-items: center;
		flex-wrap: wrap;
		gap: 8px;
	}

	.nf-tabs-bar {
		margin-bottom: 0;
	}

	.nf-tabs-bar >>> .el-tabs__header {
		margin-bottom: 0;
		background: #fff;
		border-radius: 8px 8px 0 0;
		padding: 0 16px;
		box-shadow: var(--nf-shadow-card, 0 1px 4px rgba(0, 0, 0, 0.06));
		border: 1px solid var(--nf-border, #e8eaed);
		border-bottom: none;
	}

	.nf-tabs-bar >>> .el-tabs__content {
		overflow: visible;
		padding-top: 12px;
	}

	.nf-table-card {
		border-radius: 8px;
		margin-bottom: 0;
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

	.nf-link {
		color: var(--nf-brand, #ff76a1);
		cursor: pointer;
	}

	.nf-link:hover {
		color: var(--nf-brand-deep, #ff437e);
	}

	.nf-status {
		font-size: 13px;
	}

	.nf-status--warning {
		color: #e6a23c;
	}

	.nf-status--success {
		color: #67c23a;
	}

	.nf-status--danger {
		color: #f56c6c;
	}
</style>
