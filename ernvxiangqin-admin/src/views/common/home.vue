<template>
	<div class="nf-data-page">
		<div class="nf-data-top">
			<div class="nf-page-hero nf-data-hero">
				<span class="nf-page-hero__badge">数据中心</span>
				<h2 class="nf-page-hero__title">运营概览</h2>
				<p class="nf-page-hero__desc">查看用户、订单与收入等核心运营指标，支持按天/月/年筛选明细数据</p>
			</div>
			<div class="nf-filter-card nf-data-filter">
				<div class="nf-filter-card__head">
					<i class="el-icon-date"></i>
					<span>数据筛选</span>
				</div>
				<div class="nf-filter-row">
					<div class="nf-filter-item">
						<span class="nf-filter-item__label">查询维度</span>
						<el-select v-model="flag" class="nf-filter-item__control" @change="orderfenxi">
							<el-option v-for="item in flags" :key="item.value" :label="item.label" :value="item.value">
							</el-option>
						</el-select>
					</div>
					<div class="nf-filter-item">
						<span class="nf-filter-item__label">开始时间</span>
						<el-date-picker class="nf-filter-item__control" v-model="info.stockDate" align="right"
							type="date" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间"
							@change="animeOrder">
						</el-date-picker>
					</div>
				</div>
			</div>
		</div>

		<div class="nf-kpi-grid">
			<div class="nf-kpi-card">
				<div class="nf-kpi-card__icon"><i class="el-icon-user"></i></div>
				<div class="nf-kpi-card__body">
					<div class="nf-kpi-card__label">总用户数</div>
					<div class="nf-kpi-card__value"><span>{{ tableData.totalUsers ? tableData.totalUsers : 0 }}</span>人</div>
				</div>
			</div>
			<div class="nf-kpi-card">
				<div class="nf-kpi-card__icon"><i class="el-icon-plus"></i></div>
				<div class="nf-kpi-card__body">
					<div class="nf-kpi-card__label">今日新增</div>
					<div class="nf-kpi-card__value"><span>{{ tableData.newToday ? tableData.newToday : 0 }}</span>人</div>
				</div>
			</div>
			<div class="nf-kpi-card">
				<div class="nf-kpi-card__icon"><i class="el-icon-date"></i></div>
				<div class="nf-kpi-card__body">
					<div class="nf-kpi-card__label">本月新增</div>
					<div class="nf-kpi-card__value"><span>{{ tableData.newMonth ? tableData.newMonth : 0 }}</span>人</div>
				</div>
			</div>
			<div class="nf-kpi-card">
				<div class="nf-kpi-card__icon"><i class="el-icon-star-on"></i></div>
				<div class="nf-kpi-card__body">
					<div class="nf-kpi-card__label">本年新增</div>
					<div class="nf-kpi-card__value"><span>{{ tableData.newYear ? tableData.newYear : 0 }}</span>人</div>
				</div>
			</div>
			<div class="nf-kpi-card">
				<div class="nf-kpi-card__icon"><i class="el-icon-s-order"></i></div>
				<div class="nf-kpi-card__body">
					<div class="nf-kpi-card__label">今日交易订单</div>
					<div class="nf-kpi-card__value"><span>{{ tableData.totalRevenue ? tableData.totalRevenue : 0 }}</span>元</div>
				</div>
			</div>
			<div class="nf-kpi-card">
				<div class="nf-kpi-card__icon"><i class="el-icon-s-order"></i></div>
				<div class="nf-kpi-card__body">
					<div class="nf-kpi-card__label">本月交易订单</div>
					<div class="nf-kpi-card__value"><span>{{ tableData.todayRevenue ? tableData.todayRevenue : 0 }}</span>元</div>
				</div>
			</div>
			<div class="nf-kpi-card">
				<div class="nf-kpi-card__icon"><i class="el-icon-s-marketing"></i></div>
				<div class="nf-kpi-card__body">
					<div class="nf-kpi-card__label">今日收入</div>
					<div class="nf-kpi-card__value"><span>{{ tableData.monthRevenue ? tableData.monthRevenue : 0 }}</span>元</div>
				</div>
			</div>
			<div class="nf-kpi-card">
				<div class="nf-kpi-card__icon"><i class="el-icon-data-analysis"></i></div>
				<div class="nf-kpi-card__body">
					<div class="nf-kpi-card__label">本月收入</div>
					<div class="nf-kpi-card__value"><span>{{ tableData.yearRevenue ? tableData.yearRevenue : 0 }}</span>元</div>
				</div>
			</div>
		</div>

		<el-tabs v-model="activeName" class="nf-tabs-bar" @tab-click="handleClick">
			<el-tab-pane label="用户分析" name="third">
				<div class="nf-detail-panel">
					<div class="nf-detail-grid">
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">总用户统计</div>
							<div class="nf-stat-tile__value"><span>{{ userStat2.allCount ? userStat2.allCount : 0 }}</span>人</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">普通用户</div>
							<div class="nf-stat-tile__value"><span>{{ userStat2.plainCount ? userStat2.plainCount : 0 }}</span>人</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">会员用户</div>
							<div class="nf-stat-tile__value"><span>{{ userStat2.vipCount ? userStat2.vipCount : 0 }}</span>人</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">H5用户</div>
							<div class="nf-stat-tile__value"><span>{{ userStat2.H5Count ? userStat2.H5Count : 0 }}</span>人</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">公众号用户</div>
							<div class="nf-stat-tile__value"><span>{{ userStat2.gzhCount ? userStat2.gzhCount : 0 }}</span>人</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">小程序用户</div>
							<div class="nf-stat-tile__value"><span>{{ userStat2.xcxCount ? userStat2.xcxCount : 0 }}</span>人</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">APP用户</div>
							<div class="nf-stat-tile__value"><span>{{ userStat2.appCount ? userStat2.appCount : 0 }}</span>人</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">男生用户</div>
							<div class="nf-stat-tile__value"><span>{{ userStat2.manCount ? userStat2.manCount : 0 }}</span>人</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">女生用户</div>
							<div class="nf-stat-tile__value"><span>{{ userStat2.womanCount ? userStat2.womanCount : 0 }}</span>人</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">已认证用户</div>
							<div class="nf-stat-tile__value"><span>{{ userStat2.certificationAddCount ? userStat2.certificationAddCount : 0 }}</span>人</div>
						</div>
					</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="充值统计" name="sixth">
				<div class="nf-detail-panel">
					<div class="nf-detail-grid">
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">充值总金额</div>
							<div class="nf-stat-tile__value"><span>{{ chongzhiData.allMoney ? chongzhiData.allMoney : 0 }}</span>元</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">小程序充值金额</div>
							<div class="nf-stat-tile__value"><span>{{ chongzhiData.wxAppMoney ? chongzhiData.wxAppMoney : 0 }}</span>元</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">APP充值金额</div>
							<div class="nf-stat-tile__value"><span>{{ chongzhiData.appMoney ? chongzhiData.appMoney : 0 }}</span>元</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">微信公众号充值金额</div>
							<div class="nf-stat-tile__value"><span>{{ chongzhiData.wxRwmMoney ? chongzhiData.wxRwmMoney : 0 }}</span>元</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">支付宝APP充值金额</div>
							<div class="nf-stat-tile__value"><span>{{ chongzhiData.zfbMoney ? chongzhiData.zfbMoney : 0 }}</span>元</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">支付宝H5充值金额</div>
							<div class="nf-stat-tile__value"><span>{{ chongzhiData.zfbH5Money ? chongzhiData.zfbH5Money : 0 }}</span>元</div>
						</div>
					</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="待审核统计" name="seven">
				<div class="nf-detail-panel">
					<div class="nf-detail-grid">
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">认证待审核</div>
							<div class="nf-stat-tile__value nf-stat-tile__value--alert">
								<span @click="btnDsh(1)">{{ chatNumRz ? chatNumRz : 0 }}</span>个
							</div>
						</div>
					</div>
				</div>
			</el-tab-pane>
		</el-tabs>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				limit: 5,
				page: 1,
				tableData: {},
				tableData2: {
					list: [],
					totalCount: 0
				},
				colonelData: [],
				commodityData: [],
				userjfData: [],
				incomeData: [],
				activeName: 'third',
				tableDataLoading: true,
				flag: 1,
				usersumData: {},
				taskStat: {},
				data: '',
				time: '',
				platform: '',
				type: '',
				balance: -1,
				flag: 1,
				info: {
					stockDate: this.getNowTime(), //日期
				},
				flags: [{
					value: 1,
					label: '按天查询'
				}, {
					value: 2,
					label: '按月查询'
				}, {
					value: 3,
					label: '按年查询'
				}],
				rechgeData: {},
				chongzhiData: {},
				userStat: {},
				userStat2: {},
				chatNumRz: 0,
				chatNumDp: 0,
				chatNumFw: 0,
			}
		},
		mounted() {
			// this.colonel()
			// this.taskData()
			this._getData() //用户统计
			this.userData()
			// this.incomeSelect()//收入
			setInterval(() => {
				// if (this.$cookie.get('numberFw')) {
				// 	this.chatNumFw = this.$cookie.get('numberFw')
				// }
				if (this.$cookie.get('numberDp')) {
					this.chatNumDp = this.$cookie.get('numberDp')
				}
				if (this.$cookie.get('numberRz')) {
					this.chatNumRz = this.$cookie.get('numberRz')

				}

			}, 1000)
		},
		methods: {
			// 详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			updates1(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId1
					}
				})
			},
			updates2(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId2
					}
				})
			},
			handleSizeChange(val) {
				this.limit = val;
				this.colonel();
			},
			handleCurrentChange(val) {
				this.page = val;
				this.colonel();
			},
			// 用户分析选择日期
			animeDat() {
				this._getData()
			},
			// 订单分析选择日期
			animeOrder() {
				// this.taskData()
				// this.colonel()
				this.userData()
				this.rechSelect()
			},
			// 订单分析年月日
			orderfenxi(value) {
				let vanumber = value
				if (vanumber === 1) {
					this.flag = 1
					// this.taskData()
					// this.colonel()
					this.userData()
					this.rechSelect()
				}
				if (vanumber === 2) {
					this.flag = 2
					// this.taskData()
					// this.colonel()
					this.userData()
					this.rechSelect()
				}
				if (vanumber === 3) {
					this.flag = 3
					// this.taskData()
					// this.colonel()
					this.userData()
					this.rechSelect()
				}
			},
			// Tabs点击事件
			handleClick(tab, event) {
				if (tab._props.label == '购买分析') {
					this.taskData()
				}
				if (tab._props.label == '收入分析') {
					this.colonel()
				}
				if (tab._props.label == '用户分析') {
					this.info.stockDate = this.getNowTime()
					this.userData()

				}
				if (tab._props.label == '充值统计') {
					this.info.stockDate = this.getNowTime()
					this.rechSelect()
				}
			},
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date();
				var year = now.getFullYear(); //得到年份
				var month = now.getMonth(); //得到月份
				var date = now.getDate(); //得到日期
				var hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
				var mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
				var ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
				month = month + 1;
				month = month.toString().padStart(2, "0");
				date = date.toString().padStart(2, "0");
				var defaultDate = `${year}-${month}-${date}`;
				// var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`;
				return defaultDate;
				this.$set(this.info, "stockDate", defaultDate);
			},
			// 用户统计
			_getData() {
				this.$http({
					url: this.$http.adornUrl('user/homeMessage'),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						let returnData = data.data;
						this.tableData = returnData
					}
				})
			},
			// 收入统计
			//  incomeSelect(){
			//  this.$http({
			// url: this.$http.adornUrl('statistical/income'),
			// method: 'get',
			// params: this.$http.adornParams({
			// })
			//  }).then(({data}) => {
			//   if(data.code == 0){
			// 	  let returnData = data.data;
			// 	  this.incomeData = returnData
			//   }
			//  })
			//  },
			//购买分析
			taskData() {
				this.$http({
					url: this.$http.adornUrl('admin/order/buyAnalysis'),
					method: 'get',
					params: this.$http.adornParams({
						'dateTime': this.info.stockDate,
						'flag': this.flag,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.rechgeData = returnData
				})
			},
			// 购买商品分析
			colonel() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/order/incomeStatistics'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'dateTime': this.info.stockDate,
						'flag': this.flag,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if (data.code == 0) {
						let returnData = data.data
						this.tableData2 = returnData
					}
				})
			},
			// 用户分析
			userData(platform, type) {
				this.$http({
					url: this.$http.adornUrl('user/getUserAnalysis'),
					method: 'get',
					params: this.$http.adornParams({
						'date': this.info.stockDate,
						'type': this.flag,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.userStat2 = returnData

				})
			},
			// 充值统计
			rechSelect() {
				this.$http({
					url: this.$http.adornUrl('user/payMessage'),
					method: 'get',
					params: this.$http.adornParams({
						'date': this.info.stockDate,
						'type': this.flag
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						let returnData = data.data
						this.chongzhiData = returnData
					}
				})
			},
			// 待审核跳转
			btnDsh(index) {
				if (index == 1) {
					this.$router.replace({
						name: 'authentication',
						query: {
							status: 0
						}
					})
				}
				if (index == 2) {
					this.$router.replace({
						name: 'autonym',
						query: {
							status: 1
						}
					})
				}
				if (index == 3) {
					this.$router.replace({
						name: 'shopManage',
						query: {
							status: 1
						}
					})
				}


			},
		}
	}
</script>

<style scoped>
	.nf-data-page {
		padding: 0;
		overflow-x: hidden;
	}

	.nf-data-top {
		display: flex;
		gap: 12px;
		margin-bottom: 12px;
		align-items: stretch;
	}

	.nf-data-hero {
		flex: 1;
		margin-bottom: 0;
	}

	.nf-data-filter {
		flex: 0 0 340px;
		margin-bottom: 0;
		display: flex;
		flex-direction: column;
		justify-content: center;
	}

	.nf-filter-row {
		display: flex;
		flex-wrap: wrap;
		align-items: center;
		gap: 12px;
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
		width: 150px;
	}

	.nf-kpi-grid {
		display: grid;
		grid-template-columns: repeat(4, 1fr);
		gap: 12px;
		margin-bottom: 12px;
	}

	.nf-kpi-card {
		background: #fff;
		border-radius: 8px;
		padding: 16px;
		box-shadow: var(--nf-shadow-card, 0 1px 4px rgba(0, 0, 0, 0.06));
		border: 1px solid var(--nf-border, #e8eaed);
		display: flex;
		align-items: center;
		gap: 12px;
	}

	.nf-kpi-card__icon {
		flex-shrink: 0;
		width: 44px;
		height: 44px;
		border-radius: 8px;
		background: var(--nf-brand-lite, #ffeff4);
		display: flex;
		align-items: center;
		justify-content: center;
		color: var(--nf-brand, #ff76a1);
		font-size: 20px;
	}

	.nf-kpi-card__body {
		min-width: 0;
		flex: 1;
	}

	.nf-kpi-card__label {
		font-size: 13px;
		color: var(--nf-text-secondary, #909399);
		margin-bottom: 4px;
		white-space: nowrap;
		overflow: hidden;
		text-overflow: ellipsis;
	}

	.nf-kpi-card__value {
		font-size: 13px;
		color: var(--nf-text-regular, #303133);
	}

	.nf-kpi-card__value span {
		font-size: 22px;
		font-weight: 600;
		color: var(--nf-brand, #ff76a1);
		margin-right: 4px;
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
	}

	.nf-detail-panel {
		background: #fff;
		border-radius: 0 0 8px 8px;
		padding: 16px;
		box-shadow: var(--nf-shadow-card, 0 1px 4px rgba(0, 0, 0, 0.06));
		border: 1px solid var(--nf-border, #e8eaed);
		border-top: none;
		margin-bottom: 0;
	}

	.nf-detail-grid {
		display: grid;
		grid-template-columns: repeat(2, 1fr);
		gap: 12px;
	}

	.nf-stat-tile {
		background: var(--nf-sidebar-bg-alt, #f7f8fa);
		border-radius: 8px;
		padding: 14px 16px;
		border: 1px solid var(--nf-border, #e8eaed);
	}

	.nf-stat-tile__label {
		font-size: 13px;
		color: var(--nf-text-secondary, #909399);
		margin-bottom: 8px;
	}

	.nf-stat-tile__value {
		font-size: 13px;
		color: var(--nf-text-regular, #303133);
	}

	.nf-stat-tile__value span {
		font-size: 20px;
		font-weight: 600;
		color: var(--nf-brand, #ff76a1);
		margin-right: 4px;
	}

	.nf-stat-tile__value--alert span {
		color: #f56c6c;
		cursor: pointer;
	}

	.nf-stat-tile__value--alert span:hover {
		color: #f78989;
	}

	@media (max-width: 1200px) {
		.nf-kpi-grid {
			grid-template-columns: repeat(2, 1fr);
		}
	}

	@media (max-width: 900px) {
		.nf-data-top {
			flex-direction: column;
		}

		.nf-data-filter {
			flex: 1 1 auto;
		}
	}

	@media (max-width: 768px) {
		.nf-kpi-grid {
			grid-template-columns: 1fr;
		}

		.nf-detail-grid {
			grid-template-columns: 1fr;
		}
	}
</style>
