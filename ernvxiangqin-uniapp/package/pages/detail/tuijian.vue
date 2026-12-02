<template>
	<view class="page">
		<u-navbar title="超级推荐" :is-back="true" :border-bottom="false" :background="background"
			title-color="#111224"></u-navbar>
		<view class="bgimg">
			<image src="../static/tdbg.png" mode="" style="width: 100%;height:383rpx;"></image>
		</view>

		<view class="tuibox">
			<view class="tit">超级推荐·更快找到对的人</view>
			<view class="flex align-center flex-wrap justify-between margin-top">
				<view v-for="(item,index) in member" :key="index" class="itbox">
					<image :src="item.privilegeImg?item.privilegeImg:'/static/logo.png'"></image>
					<view class=" " style="width: 100%;">{{item.privilegeName}}</view>
				</view>
			</view>

			<view class="flex align-center flex-wrap justify-between margin-top">
				<view v-for="(item,index) in list" :key="index" class="paybox" :class="payIndex==index?'payboxAct':''"
					@click="bindPay(index)">
					<view class="titpay">买{{item.num}}次</view>
					<view class="price"><text>¥</text>{{item.price}}</view>
					<view class="oldprice">￥{{item.originalPrice}}</view>
				</view>
				<view class="paybox" style="height: 0;border: none;"></view>
			</view>

			<view class="btnpay" @click="nowPay()">立即购买</view>
		</view>





		<u-popup v-model="show" mode="bottom" border-radius="24">
			<view class="padding">
				<view class="text-center text-bold text-lg">支付方式</view>
				<view class="flex align-center justify-between" style="height: 100upx;padding: 30upx;"
					v-for="(item,index) in openLists" :key='index'>
					<image :src="item.image" style="width: 55upx;height: 55upx;border-radius: 50upx;"></image>
					<view style="font-size: 30upx;margin-left:0upx;width: 70%;">{{item.text}}
					</view>
					<radio-group name="openWay" style="margin-left: 20upx;" @tap='selectWay(item)'>
						<label class="tui-radio">
							<radio color="#FF8FBA" :checked="openWay === item.id ? true : false" />
						</label>
					</radio-group>
				</view>

				<view class="btn margin-top" @click="pay">立即支付</view>
			</view>
		</u-popup>
		<!-- modal弹窗 -->
		<u-modal v-model="meShowModel" :content="meContent" :title="meTitle" :show-cancel-button='meShowCancel'
			@cancel="meHandleClose" @confirm="meHandleBtn" :confirm-text='meConfirmText'
			:cancel-text='meCancelText'></u-modal>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				background: {
					backgroundColor: '#FDD8EC'
				},
				money: '',
				show: false,
				openLists: [],
				openWay: 1,
				updateRecommendCount: '',

				mymoney: 0,
				//弹窗
				meShowModel: false, //是否显示弹框
				meShowCancel: true, //是否显示取消按钮
				meTitle: '提示', //弹框标题
				meContent: '', //弹框内容
				meConfirmText: '确认', //确认按钮的文字
				meCancelText: '取消', //关闭按钮的文字
				meIndex: '', //弹窗的key
				hasUserData: false, //是否完善资料
				statusStauts: '',
				list: [],
				payIndex: 0,
				member: []
			}
		},
		onLoad() {


			// #ifdef APP-PLUS
			this.openLists = [{
				image: '../../../static/images/my/zhifubao.png',
				text: '支付宝',
				id: 1
			}, {
				image: '../../../static/images/my/icon_weixin.png',
				text: '微信',
				id: 2
			}];
			// , {
			// 	image: '../../../static/images/my/cz.png',
			// 	text: '零钱',
			// 	id: 3
			// }
			this.openWay = 1;
			// #endif

			// #ifdef MP-WEIXIN
			this.openLists = [{
				image: '../../../static/images/my/icon_weixin.png',
				text: '微信',
				id: 2
			}];
			// , {
			// 	image: '../../../static/images/my/cz.png',
			// 	text: '零钱',
			// 	id: 3
			// }
			this.openWay = 2;
			// #endif

			// #ifdef H5
			let ua = navigator.userAgent.toLowerCase();
			if (ua.indexOf('micromessenger') !== -1) {
				//公众号是否自动登录  416
				this.$Request.get('/app/common/type/416').then(res => {
					if (res.data && res.data.value && res.data.value == '是') {
						this.openLists = [{
							image: '../../../static/images/my/zhifubao.png',
							text: '支付宝',
							id: 1
						}, {
							image: '../../../static/images/my/icon_weixin.png',
							text: '微信',
							id: 2
						}];
						// , {
						// 	image: '../../../static/images/my/cz.png',
						// 	text: '零钱',
						// 	id: 3
						// }
						this.openWay = 2;
					} else {
						this.openLists = [{
							image: '../../../static/images/my/zhifubao.png',
							text: '支付宝',
							id: 1
						}];
						// , {
						// 	image: '../../../static/images/my/cz.png',
						// 	text: '零钱',
						// 	id: 3
						// }
						this.openWay = 1;
					}
				})
			} else {
				this.openLists = [{
					image: '../../../static/images/my/zhifubao.png',
					text: '支付宝',
					id: 1
				}];
				// , {
				// 	image: '../../../static/images/my/cz.png',
				// 	text: '零钱',
				// 	id: 3
				// }
				this.openWay = 1;
			}
			// #endif


		},
		onShow() {
			this.gettjList()
			this.memberlist()
			if (uni.getStorageSync('token')) {
				this.getUserInfo()
			}

			// this.getRenZheng()
			// this.taskData()
		},
		methods: {
			nowPay() {
				if (!this.hasUserData) {
					this.meShowModel = true
					this.meTitle = '提示'
					this.meContent = '请先完善资料'
					this.meIndex = 'm1'
					this.meConfirmText = '去完善'
					this.meShowCancel = true
					return
				}
				this.show = true
			},
			memberlist() {
				this.$Request.get('/app/recommendPrivilege/list').then(res => {
					if (res.code == 0) {
						this.member = res.data
					}
				})
			},
			// 选择购买分类
			bindPay(index) {
				this.payIndex = index
			},
			//获取推荐购买列表
			gettjList() {
				this.$Request.get('/app/recommend/list').then(res => {
					if (res.code == 0) {
						this.list = res.data
					}
				})
			},
			getRenZheng() {
				this.$Request.get("/app/userCertification/getMyUserCertification").then(res => {
					if (res.code == 0 && res.data) {
						// 0审核中 1通过 2拒绝 
						if (res.data.status == 0) {
							this.statusStauts = 1 //审核中
							uni.setStorageSync('statusStauts', this.statusStauts)
						} else if (res.data.status == 1) {
							this.statusStauts = 2 //已实名
							uni.setStorageSync('statusStauts', this.statusStauts)
						} else if (res.data.status == 2) {
							this.statusStauts = 3 //已拒绝
							uni.setStorageSync('statusStauts', this.statusStauts)
						}
					} else {
						this.statusStauts = -1 //未实名
						uni.setStorageSync('statusStauts', this.statusStauts)
					}
				});
			},
			//确认
			meHandleBtn() {
				if (this.meIndex == 'm1') {
					uni.navigateTo({
						url: '/my/setting/userinfo'
					})
					this.meShowModel = false
				}
			},
			//取消
			meHandleClose() {
				let that = this
				if (this.meIndex == 'm1') {

				}
			},
			// 获取余额
			taskData() {
				this.$Request.get("/app/userMoney/selectMyMoney").then(res => {
					if (res.code == 0 && res.data) {
						this.mymoney = res.data.money
					}
				});
			},
			getUserInfo() {
				this.$Request.get("/app/user/selectUserById").then(res => {
					if (res.code == 0) {
						this.updateRecommendCount = res.data.updateRecommendCount
						this.hasUserData = res.data.hasUserData //是否完善资料
					}
				});
			},
			selectWay: function(item) {
				this.openWay = item.id;
			},
			pay() {
				uni.showLoading({
					title: '支付中...'
				});
				this.show = false
				let id = this.list[this.payIndex].id
				let that = this
				if (that.openWay == 1) { //支付宝支付
					// #ifdef H5
					let data = {
						classify: 5,
						id: id
					}
					that.$Request.postT("/app/recommend/buyRecommend", data).then(res => {
						if (res.code == 0) {
							const div = document.createElement('div')
							div.innerHTML = res.data //此处form就是后台返回接收到的数据
							document.body.appendChild(div)
							document.forms[0].submit()
							uni.hideLoading()
						} else {
							uni.showToast({
								icon: 'none',
								title: '支付失败!'
							});
						}
					});
					// #endif

					// #ifdef APP
					let data = {
						classify: 4,
						id: id
					}
					that.$Request.postT("/app/recommend/buyRecommend", data).then(ret => {
						console.log(ret)
						that.isCheckPay(ret.code, 'alipay', ret.data);
					});
					// #endif
				} else if (that.openWay == 2) { //微信支付
					// #ifdef MP-WEIXIN
					let data = {
						classify: 2,
						id: id
					}
					that.$Request.postT("/app/recommend/buyRecommend", data).then(ret => {
						uni.hideLoading()
						uni.requestPayment({
							provider: 'wxpay',
							timeStamp: ret.data.timestamp,
							nonceStr: ret.data.noncestr,
							package: ret.data.package,
							signType: ret.data.signType,
							paySign: ret.data.sign,
							success: function(suc) {
								console.log('success:' + JSON.stringify(suc));
								uni.showToast({
									title: '支付成功',
									icon: 'success'
								})
								setTimeout(function() {
									uni.navigateBack()
								}, 1000)
							},
							fail: function(err) {
								console.log('fail:' + JSON.stringify(err));
								uni.showToast({
									title: '支付失败',
									icon: 'none'
								})
							}
						});
					});
					// #endif
					// #ifdef H5
					let data = {
						classify: 3,
						id: id
					}
					that.$Request.postT("/app/recommend/buyRecommend", data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							that.callPay(res.data);
						} else {
							uni.showToast({
								icon: 'none',
								title: '支付失败!'
							});
						}
					});
					// #endif
					// #ifdef APP
					let data = {
						classify: 1,
						id: id
					}
					that.$Request.postT("/app/recommend/buyRecommend", data).then(ret => {
						console.log(ret, 'retretretretretret')
						that.isCheckPay(ret.code, 'wxpay', JSON.stringify(ret.data));
					});
					// #endif
				} else if (that.openWay == 3) {
					if (that.mymoney >= that.money) {
						let data = {
							classify: 0,
							id: id
						}
						that.$Request.postT("/app/recommend/buyRecommend", data).then(ret => {
							uni.hideLoading()
							if (ret.code == 0) {
								uni.showToast({
									title: '支付成功',
									icon: 'success'
								})
								setTimeout(function() {
									uni.navigateBack()
								}, 1000)
							} else {
								uni.showToast({
									icon: 'none',
									title: ret.msg
								});
							}
						});
					} else {
						uni.hideLoading()
						that.meShowModel = true
						that.meTitle = '提示'
						that.meContent = '零钱余额不足，请选去充值'
						that.meConfirmText = '去充值'
						that.meIndex = 'm7'
						that.meShowCancel = true
					}

				}
			},
			callPay: function(response) {
				console.log(response)
				if (typeof WeixinJSBridge === "undefined") {

					if (document.addEventListener) {
						document.addEventListener('WeixinJSBridgeReady', this.onBridgeReady(response), false);
					} else if (document.attachEvent) {
						document.attachEvent('WeixinJSBridgeReady', this.onBridgeReady(response));
						document.attachEvent('onWeixinJSBridgeReady', this.onBridgeReady(response));
					}
				} else {
					console.log(1)
					this.onBridgeReady(response);
				}
			},
			onBridgeReady: function(response) {
				let that = this;
				if (!response.package) {
					return;
				}
				console.log(response, '++++++++')
				WeixinJSBridge.invoke(
					'getBrandWCPayRequest', {
						"appId": response.appid, //公众号名称，由商户传入
						"timeStamp": response.timestamp, //时间戳，自1970年以来的秒数
						"nonceStr": response.noncestr, //随机串
						"package": response.package,
						"signType": response.signType, //微信签名方式：
						"paySign": response.sign //微信签名
					},
					function(res) {
						console.log(res, '/*-/*-/*-')
						if (res.err_msg === "get_brand_wcpay_request:ok") {
							// 使用以上方式判断前端返回,微信团队郑重提示：
							//res.err_msg将在用户支付成功后返回ok，但并不保证它绝对可靠。
							uni.showLoading({
								title: '支付成功'
							});
							uni.hideLoading();
							setTimeout(function() {
								uni.navigateBack()
							}, 1000)
						} else {
							uni.hideLoading();
						}
						WeixinJSBridge.log(response.err_msg);
					}
				);
			},
			isCheckPay(status, name, order) {
				if (status == 0) {
					this.setPayment(name, order);
				} else {
					uni.hideLoading();
					uni.showToast({
						title: '支付信息有误',
						icon: 'none'
					});
				}
			},
			setPayment(name, order) {
				console.log('*-*-*')
				uni.requestPayment({
					provider: name,
					orderInfo: order, //微信、支付宝订单数据
					success: function(res) {
						console.log(res)
						uni.hideLoading();
						uni.showLoading({
							title: '支付成功'
						});
						setTimeout(function() {
							uni.navigateBack()
						}, 1000)
					},
					fail: function(err) {
						console.log(err)
						uni.hideLoading();
					},
					complete() {
						uni.hideLoading();
					}
				});
			},
		}
	}
</script>

<style lang="less">
	page {
		background: #FFFFFF;
	}


	.page {
		width: 100%;
	}

	.bgimg {
		width: 100%;

	}

	.tuibox {
		background: #FFFFFF;
		border-radius: 48rpx;
		padding: 30rpx 30rpx;
		width: 100%;
		margin: 0 auto;
		position: relative;
		top: -50rpx;
		left: 0;
		right: 0;
		z-index: 99;

		.tit {
			text-align: center;
			font-family: Source Han Sans CN;
			font-weight: 400;
			font-size: 28rpx;
			color: #666666;
		}

		.itbox {
			// width: 20%;
			text-align: center;

			image {
				width: 88rpx;
				height: 88rpx;
				border-radius: 55rpx;
			}

			font-family: Source Han Sans CN;
			font-weight: 400;
			font-size: 24rpx;
			color: #666666;
		}

		// 支付选择模块样式
		.payboxAct {
			background: linear-gradient(0deg, #FAE8FA 0%, #FBF6FC 100%) !important;
			border: 2px solid #FF8FBA !important;
		}

		.paybox {
			width: 210rpx;
			height: 218rpx;
			background: #FFFFFF;
			border-radius: 24rpx;
			border: 2px solid #F2F2F7;
			display: flex;
			align-items: center;
			justify-content: center;
			flex-direction: column;
			margin-bottom: 20rpx;

			.titpay {
				font-family: PingFang SC;
				font-weight: bold;
				font-size: 32rpx;
				color: #333333;
			}

			.price {
				font-family: PingFang SC;
				font-weight: 800;
				font-size: 48rpx;
				color: #333333;

				text {
					font-family: PingFang SC;
					font-weight: 500;
					font-size: 24rpx;
					color: #333333;
				}
			}

			.oldprice {
				font-family: PingFang SC;
				font-weight: 400;
				font-size: 28rpx;
				color: #333333;
				text-decoration-line: line-through;
			}

		}

		.btnpay {
			width: 686rpx;
			height: 87rpx;
			background: #FF84C8;
			border-radius: 44rpx;
			border: 1px solid #FFCBE8;
			font-family: PingFang SC;
			font-weight: bold;
			font-size: 30rpx;
			color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
			margin-top: 50rpx;
		}
	}

	.btn {
		background: #FF8FBA;
		color: #FFFFFF;
		display: flex;
		align-items: center;
		justify-content: center;
		height: 90rpx;
		border-radius: 55rpx;
		font-size: 30rpx;
	}
</style>