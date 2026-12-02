<template>
	<div class="nf-list-page">
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">动态管理</span>
			<h2 class="nf-page-hero__title">动态列表</h2>
			<p class="nf-page-hero__desc">管理用户发布的动态内容，支持按状态筛选、审核、下架、评论查看与删除操作</p>
		</div>

		<div class="nf-filter-card">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>
				<span>筛选条件</span>
			</div>
			<div class="nf-filter-row">
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">状态</span>
					<el-select v-model="status" class="nf-filter-item__control" placeholder="请选择状态"
						@change="selectTrigger(status)">
						<el-option v-for="item in statusList" :key="item.value" :label="item.label" :value="item.value">
						</el-option>
					</el-select>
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
			<el-table v-loading="tableDataLoading" :data="guangaoData.records" class="nf-data-table">
				<el-table-column fixed prop="trendsId" label="编号" width="80"></el-table-column>
				<el-table-column prop="userName" label="发布用户" width="150">
					<template slot-scope="scope">
						<span class="nf-link" @click="updates(scope.row)">{{ scope.row.userName?scope.row.userName:'未绑定' }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="avatar" label="用户头像" width="100">
					<template slot-scope="scope">
						<img :src="scope.row.avatar" alt="" width="60px" height="60">
					</template>
				</el-table-column>
				<el-table-column prop="trendsContent" label="发布内容" width="300">
					<template slot-scope="scope">
						<el-popover placement="top-start" title="" trigger="hover">
							<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;" slot="reference">{{scope.row.trendsContent}}</div>
							<div style="width: 300px;">{{scope.row.trendsContent}}</div>
						</el-popover>
					</template>
				</el-table-column>
				<el-table-column prop="trendsImage" label="发布图片" width="210">
					<template slot-scope="scope">
						<div v-if="scope.row.trendsImage">
							<div v-for="(item,index) in scope.row.trendsImage.split(',')"
								style="display: inline-block;width: 60px;">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px;margin-bottom: 10px;" :src="item" alt=""
										slot="reference">
									<img style="width: 300px; height: auto" :src="item" alt="">
								</el-popover>
							</div>
						</div>
						<div v-else>暂无图片</div>
					</template>
				</el-table-column>
				<el-table-column prop="commentsCount" label="评论次数" width="80"></el-table-column>
				<el-table-column prop="likeCount" label="点赞次数" width="80"></el-table-column>
				<el-table-column prop="browseCount" label="浏览量" width="80"></el-table-column>
				<el-table-column prop="status" label="状态" width="80" fixed="right">
					<template slot-scope="scope">
						<span v-if="scope.row.status=='0'">待审核</span>
						<span v-if="scope.row.status=='1'">已发布</span>
						<span v-if="scope.row.status=='2'">已下架</span>
					</template>
				</el-table-column>
				<el-table-column prop="auditContent" label="审核/下架理由" width="180"></el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				<el-table-column label="操作" width="150" align="center" fixed="right">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" :disabled="!isAuth('trends:shenhe')"
							v-if="scope.row.status=='0'" style="margin: 5px;" @click="advertshenhe(scope.row)">审核
						</el-button>
						<el-button size="mini" type="primary" :disabled="!isAuth('trends:shenhe')"
							v-if="scope.row.status=='1'" style="margin: 5px;" @click="advertshenhe(scope.row,3)">下架
						</el-button>
						<el-button size="mini" type="primary" @click="talkAbout(scope.row)" style="margin: 5px;">评论列表
						</el-button>
						<el-button size="mini" type="warning" v-if="scope.row.isDelete!=1"
							:disabled="!isAuth('trends:delete')" style="margin: 5px;" @click="advertdeletes1(scope.row)">
							删除动态</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="nf-table-card__footer">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 40]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="guangaoData.total">
				</el-pagination>
			</div>
		</div>

		<!-- 评论列表 -->
		<el-dialog title="评论列表" :visible.sync="dialogFormVisible1" center width="80%">
			<el-table v-loading="tableDataLoading" :data="pinglunData.records">
				<el-table-column fixed prop="commentId" label="编号" width="80"></el-table-column>
				<el-table-column prop="userName" label="评论用户" width="100">
				</el-table-column>
				<el-table-column prop="avatar" label="用户头像" width="100">
					<template slot-scope="scope">
						<img :src="scope.row.avatar" alt="" width="80px" height="80">
					</template>
				</el-table-column>
				<el-table-column prop="commentContent" label="评论内容">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				<el-table-column label="操作" width="150">
					<template slot-scope="scope">
						<el-button size="mini" type="danger" :disabled="!isAuth('dynamic:delete')"
							@click="pldeletes(scope.row)">删除</el-button>
					</template>
				</el-table-column>
			</el-table>
		</el-dialog>
		<!-- 审核弹框 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisible2" center>
			<div style="margin-bottom: 10px;" v-if="titles=='审核'">
				<span style="width: 200px;display: inline-block;text-align: right;">审核结果：</span>
				<el-radio-group v-model="radio">
					<el-radio :label="1">通过</el-radio>
					<el-radio :label="2">驳回</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span
					style="width: 200px;display: inline-block;text-align: right;position: relative;top: -70px;">理由：</span>
				<el-input style="width:50%;" v-model="content" type="textarea" :rows="4" placeholder="请输入理由">
				</el-input>
			</div>

			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible2 = false">取 消</el-button>
				<el-button type="primary" @click="refuseto()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				page: 1,
				size: 10,
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				dialogFormVisible: false,
				guangaoData: {},
				pinglunData: {},
				talkId: '',
				gtitle: '',
				gambitId: '',
				status: '',
				statusList: [{
						value: '',
						label: '全部'
					},
					{
						value: 0,
						label: '待审核'
					},
					{
						value: 1,
						label: '已发布'
					},
					{
						value: 2,
						label: '已下架'
					},
				],
				content: '',
				radio: '',
				titles: '审核'
			}
		},
		methods: {
			handleAvatarSuccess(file) {
				this.imgUrl = file.data
				this.linkUrl = this.imgUrl
			},
			handleAvatarSuccess1(file) {
				this.form.imgUrl = file.data
				this.form.linkUrl = this.form.imgUrl
			},
			handleSizeChange(val) {
				this.size = val
				this.guangaoSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.guangaoSelect()
			},
			handleSizeChange1(val) {
				this.size = val
				this.pinglunSelect(this.talkId)
			},
			handleCurrentChange1(val) {
				this.page = val
				this.pinglunSelect(this.talkId)
			},
			// 刷新
			refresh() {
				this.choicenSelect()
				this.handpick()
			},
			// 添加话题弹框
			advertNotice() {
				this.dialogFormVisible = true
			},
			// 添加话题
			advertNoticeTo() {
				if (this.linkUrl == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入跳转链接',
						type: 'warning'
					})
					return
				}
				if (this.imgUrl == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请上传话题图',
						type: 'warning'
					})
					return
				}
				this.$http({
					url: this.$http.adornUrl(
						`banner/update/-1?url=${this.linkUrl}&image=${this.imgUrl}&type=${this.type}`),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					this.dialogFormVisible = false
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.imgUrl = ''
							this.linkUrl = ''
							this.guangaoSelect()
						}
					})
				})
			},
			// 谈论列表
			talkAbout(row) {
				this.talkId = row.trendsId
				this.pinglunSelect(this.talkId)
				this.dialogFormVisible1 = true
			},
			// 点击修改
			advertUpdates(rows) {
				this.form.id = rows.id
				this.form.imgUrl = rows.image_url
				this.form.linkUrl = rows.url
				this.dialogFormVisible1 = true
			},
			// 确定修改
			amendadvertTo() {
				if (this.form.linkUrl == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入跳转链接',
						type: 'warning'
					})
					return
				}
				if (this.form.imgUrl == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请上传话题图',
						type: 'warning'
					})
					return
				}
				this.$http({
					url: this.$http.adornUrl(
						`banner/update/${this.form.id}?url=${this.form.linkUrl}&image=${this.form.imgUrl}&type=${this.type}`
					),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.guangaoSelect()
							this.dialogFormVisible1 = false
						}
					})
				})
			},
			// 删除数据
			advertdeletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`gambit/deleteTalkById`),
						method: 'post',
						params: this.$http.adornParams({
							'talkId': row.talkId
						})
					}).then(({
						data
					}) => {
						this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.guangaoSelect()
							}
						})
					})
				})
			},
			advertdeletes1(row) {
				this.$confirm(`确定删除此条动态?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`admin/trends/deleteTrends`),
						method: 'post',
						params: this.$http.adornParams({
							'trendsId': row.trendsId
						})
					}).then(({
						data
					}) => {
						if(data.code==0){
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.guangaoSelect()
								}
							})
						}else{
							this.$message({
								message: data.msg,
								type: 'success',
								duration: 1500,
								onClose: () => {
								}
							})
						}
						
					})
				})
			},
			// 删除评论
			pldeletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`admin/trendsComment/deleteTrendsComment`),
						method: 'post',
						params: this.$http.adornParams({
							'commentId': row.commentId
						})
					}).then(({
						data
					}) => {
						this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.pinglunSelect(this.talkId)
							}
						})
					})
				})
			},
			// 获取话题数据
			guangaoSelect() {

				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/trends/getTrendsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'size': this.size,
						// 'trendsId': '',
						// 'userId': '',
						'status': this.status
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.guangaoData = returnData
				})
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
			// 获取评论数据
			pinglunSelect(talkId) {
				let gambitId = this.$route.query.gambitId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/trendsComment/getCommentList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'size': this.size,
						'trendsId': talkId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.pinglunData = returnData
				})
			},
			selectTrigger(status) {
				this.guangaoSelect()
			},
			select() {
				this.guangaoSelect()
			},
			cleans() {
				this.gambitId = ''
				this.gtitle = ''
				this.status = ''
				this.guangaoSelect()
			},
			// 审核
			advertshenhe(row, status) {
				if (status) {
					this.radio = status
					this.content == ''
					this.titles = '下架'
				} else {
					this.radio = ''
					this.content == ''
					this.titles = '审核'
				}
				this.talkId = row.trendsId
				this.dialogFormVisible2 = true
			},
			//提交审核
			refuseto() {
				if (this.radio === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择审核结果',
						type: 'warning'
					});
					return
				}
				if (this.radio === 2) {
					if (this.content == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入理由',
							type: 'warning'
						});
						return
					}
				}


				this.$http({
					url: this.$http.adornUrl('admin/trends/examineTrends'),
					method: 'post',
					params: this.$http.adornParams({
						'trendsId': this.talkId,
						'status': this.radio,
						'auditContent': this.content
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.dialogFormVisible2 = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								
								this.guangaoSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {}
						})
					}

				})
			},
		},
		mounted() {
			let gambitId = this.$route.query.gambitId
			this.gambitId = gambitId
			this.guangaoSelect()
		}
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

	.nf-link {
		color: var(--nf-brand, #ff76a1);
		cursor: pointer;
	}

	.nf-link:hover {
		color: var(--nf-brand-deep, #ff437e);
	}
</style>

<style>
	.customWidth {
		width: 80% !important;
	}
</style>
