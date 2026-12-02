<template>
	<view class="pages">

		<!-- 导航栏 -->
		<u-navbar title="开通会员" :autoBack="true" @rightClick="rightClick" :background="background"
			title-color="#111224"></u-navbar>
		<!-- 会员顶部标题 -->
		<view class="vipTop">
			<image src="/my/static/viptit.png" class="viptit" v-if="!isVip"></image>
			<image src="/my/static/viptits.png" class="viptits" v-if="isVip"></image>
			<view class="liew"></view>

			<view class="tit margin-top">提高相亲成功率</view>
			<view class="tit margin-top-xs" v-if="!isVip">开通会员解锁全部高级功能</view>
			<view class="tits margin-top-xs" v-if="isVip">会员到期时间：{{vipEndTime}}</view>

			<view class="vipbg">
				<image src="../static/vipbg.png"></image>
			</view>
		</view>

		<!-- 会员内容 -->
		<view class="vipItem">

			<view class="flex margin-top-xs flex-wrap justify-between">
				<view v-for="(item,index) in vipList" :key='index' @click="select(item,index)" class="box"
					:class="selNum == index?'active': ''">
					<view class="text-center">
						<view class="">{{item.vipName}}</view>
						<view class=" margin-top-xs"><text class="text-xxl text-bold">{{item.money}}</text>
							元
						</view>
					</view>
				</view>
				<view class="box" style="border: none;height: 0;"></view>
				<view class="box" style="border: none;height: 0;"></view>
			</view>


			<!-- 会员开通权限 -->
			<view>
				<view v-for="(item,index) in MemberList" :key="index" class="itebox">
					<image :src="item.memberImg" style="width: 48rpx;height: 48rpx;" mode="aspectFill"></image>
					<view class="text-bold margin-left" style="color:#333333 ;">{{item.memberName}}</view>
				</view>
			</view>

		</view>

		<view class="vipbtn" @click="openpay">立即开通</view>
		<view class="flex align-center justify-center margin-lr">
			<u-checkbox-group>
				<u-checkbox v-model="checked" shape="circle" active-color="#FF5974" size="28">
					<view class="text-sm" style="color: #666666;">
						支付即代表您已阅读并同意
						<text style="color: #FF84C8;" @click="govip">《会员服务协议》</text>
					</view>
				</u-checkbox>
			</u-checkbox-group>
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
							<radio color="#FF84C8" :checked="openWay === item.id ? true : false" />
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
					backgroundImage: 'linear-gradient(92deg, #E4E7F8 0%, #F1E3F4 46%, #FDE1EF 100%)'
				},
				vipList: [],
				selNum: 0,
				price: 0,
				MemberList: [],
				checked: false,
				isVip: false,
				vipEndTime: '',
				show: false,
				openLists: [],
				openWay: 1,
				openList: [{
					image: '../../static/images/my/cz.png',
					text: '零钱',
					id: 3
				}],
				mymoney: 0,
				//弹窗
				meShowModel: false, //是否显示弹框
				meShowCancel: true, //是否显示取消按钮
				meTitle: '提示', //弹框标题
				meContent: '', //弹框内容
				meConfirmText: '确认', //确认按钮的文字
				meCancelText: '取消', //关闭按钮的文字
				meIndex: '', //弹窗的key

				addRecommendCount: '', //曝光次数
				addPhoneCount: '', //联系方式
			}
		},
		onLoad() {
			// #ifdef APP-PLUS
			this.openLists = [{
				image: '../static/zhifubao.png',
				text: '支付宝',
				id: 1
			}, {
				image: '../static/icon_weixin.png',
				text: '微信',
				id: 2
			}];
			// , {
			// 	image: '../../static/images/my/cz.png',
			// 	text: '零钱',
			// 	id: 3
			// }
			this.openWay = 1;
			// #endif

			// #ifdef MP-WEIXIN
			this.openLists = [{
				image: '../static/icon_weixin.png',
				text: '微信',
				id: 2
			}];
			// , {
			// 	image: '../../static/images/my/cz.png',
			// 	text: '零钱',
			// 	id: 3
			// }
			this.openWay = 2;
			// #endif

			// #ifdef H5
			let ua = navigator.userAgent.toLowerCase();
			if (ua.indexOf('micromessenger') !== -1) {
				//公众号是否自动登录  333
				this.$Request.get('/app/common/type/333').then(res => {
					if (res.data && res.data.value && res.data.value == '是') {
						this.openLists = [{
							image: '../static/zhifubao.png',
							text: '支付宝',
							id: 1
						}, {
							image: '../static/icon_weixin.png',
							text: '微信',
							id: 2
						}];
						// , {
						// 	image: '../../static/images/my/cz.png',
						// 	text: '零钱',
						// 	id: 3
						// }
						this.openWay = 2;
					} else {
						this.openLists = [{
							image: '../static/zhifubao.png',
							text: '支付宝',
							id: 1
						}];
						// , {
						// 	image: '../../static/images/my/cz.png',
						// 	text: '零钱',
						// 	id: 3
						// }
						this.openWay = 1;
					}
				})
			} else {
				this.openLists = [{
					image: '../static/zhifubao.png',
					text: '支付宝',
					id: 1
				}];
				// , {
				// 	image: '../../static/images/my/cz.png',
				// 	text: '零钱',
				// 	id: 3
				// }
				this.openWay = 1;
			}
			// #endif

			this.getUserInfo()
			this.getVipList()
			// this.getUserVip()
			this.getMemberList()
			this.taskData()
		},
		methods: {
			rightClick() {
				uni.navigateBack()
			},
			//确认
			meHandleBtn() {
				let that = this
				if (that.meIndex == 'm7') {
					uni.navigateTo({
						url: '/my/wallet/Txmoney'
					})
				}
			},
			//取消
			meHandleClose() {
				let that = this
				if (that.meIndex == 'm7') {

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
			govip() {
				uni.navigateTo({
					url: '/my/setting/vipxieyi'
				})
			},
			getUserInfo() {
				this.$Request.get("/app/user/selectUserById").then(res => {
					if (res.code == 0) {
						this.vipEndTime = res.data.vipEndTime
						// 会员  0不是  1是
						if (res.data.isVip && res.data.isVip == 1) {
							this.isVip = true
							uni.setStorageSync('isVIP', this.isVip)
						} else {
							this.isVip = false
							uni.setStorageSync('isVIP', this.isVip)
						}

					}
				});
			},
			//获取VIP列表
			getVipList() {
				this.$Request.get('/app/vipDetails/getVipDetailsList').then(res => {
					if (res.code == 0) {
						let arr = []
						res.data.records.forEach(d => {
							if (d.isEnable == 1) {
								arr.push(d)
							}
						})
						this.vipList = arr
						// this.selNum = this.vipList.records[0].id
						if (this.vipList.length != 0) {
							this.price = this.vipList[0].money
							this.addRecommendCount = this.vipList[0].addRecommendCount
							this.addPhoneCount = this.vipList[0].addPhoneCount
						}
					}
				})
			},
			select(e, index) {
				console.log(e)
				this.selNum = index
				this.price = e.money
				this.addRecommendCount = e.addRecommendCount
				this.addPhoneCount = e.addPhoneCount
			},
			// 获取特权列表
			getMemberList() {
				this.$Request.get('/app/member/getMemberList').then(res => {
					if (res.code == 0) {
						this.MemberList = res.data.records
					}
				})
			},
			selectWay: function(item) {
				this.openWay = item.id;
			},
			openpay() {
				if (!this.checked) {
					uni.showToast({
						title: '请同意会员服务协议',
						icon: 'none'
					})
					return
				}
				this.show = true
			},
			pay() {
				uni.showLoading({
					title: '支付中...'
				});
				this.show = false
				let id = this.vipList[this.selNum].id
				if (this.openWay == 1) { //支付宝支付
					// #ifdef H5
					let data = {
						classify: 5,
						id: id
					}
					this.$Request.postT("/app/vipDetails/userBuyVip", data).then(res => {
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
					this.$Request.postT("/app/vipDetails/userBuyVip", data).then(ret => {
						console.log(ret)
						this.isCheckPay(ret.code, 'alipay', ret.data);
					});
					// #endif
				} else if (this.openWay == 2) { //微信支付
					// #ifdef MP-WEIXIN
					let data = {
						classify: 2,
						id: id
					}
					this.$Request.postT("/app/vipDetails/userBuyVip", data).then(ret => {
						uni.hideLoading()
						console.log(ret)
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
					this.$Request.postT("/app/vipDetails/userBuyVip", data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							this.callPay(res.data);


						} else {
							uni.showToast({
								icon: 'none',
								title: res.msg
							});
						}
					});
					// #endif
					// #ifdef APP
					let data = {
						classify: 1,
						id: id
					}
					this.$Request.postT("/app/vipDetails/userBuyVip", data).then(ret => {
						console.log(ret, 'retretretretretret')
						this.isCheckPay(ret.code, 'wxpay', JSON.stringify(ret.data));
					});
					// #endif
				} else if (this.openWay == 3) {
					if (this.mymoney >= this.price) {
						let data = {
							classify: 0,
							id: id
						}
						this.$Request.postT("/app/vipDetails/userBuyVip", data).then(res => {
							if (res.code == 0) {
								uni.hideLoading()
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
									title: res.msg
								});
							}
						});
					} else {
						uni.hideLoading()
						this.meShowModel = true
						this.meTitle = '提示'
						this.meContent = '零钱余额不足，请选去充值'
						this.meConfirmText = '去充值'
						this.meIndex = 'm7'
						this.meShowCancel = true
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

<style lang="scss">
	.pages {
		height: 100vh;
		background: linear-gradient(92deg, #E4E7F8 0%, #F1E3F4 46%, #FDE1EF 100%);
	}

	// 会员顶部样式
	.vipTop {
		position: relative;
		padding: 60rpx 0 0 30rpx;

		.viptit {
			width: 175rpx;
			height: 41rpx;
		}

		.viptits {
			width: 140rpx;
			height: 41rpx;
		}

		.liew {
			width: 47rpx;
			height: 8rpx;
			background: #FD5898;
			border-radius: 4rpx;
			margin-top: 10rpx;
		}

		.tits {
			font-family: PingFang SC;
			font-weight: 400;
			font-size: 26rpx;
			color: #333333;
		}

		.tit {
			font-family: PingFang SC;
			font-weight: 400;
			font-size: 32rpx;
			color: #333333;
		}

		.vipbg {
			width: 362rpx;
			height: 244rpx;
			position: absolute;
			bottom: 0;
			right: 0;


			image {
				width: 100%;
				height: 100%;
			}
		}
	}

	.vipItem {
		border-radius: 24rpx;
		margin: 20rpx 19rpx;
		background: #FFFFFF;
		padding: 30rpx 25rpx;

		.box {
			background: linear-gradient(0deg, #FAE8FA 0%, #FBF6FC 100%);
			border-radius: 24rpx;
			width: 201rpx;
			height: 218rpx;
			display: flex;
			align-items: center;
			justify-content: center;
			margin-bottom: 18rpx;
		}

		.active {
			background: linear-gradient(0deg, #FAE8FA 0%, #FBF6FC 100%);
			border: 2px solid #FF8FBA;
		}

		.itebox {
			width: 666rpx;
			height: 107rpx;
			background: linear-gradient(269deg, #FAE8FA 0%, #FBF6FC 100%);
			border-radius: 24rpx;
			display: flex;
			align-items: center;
			padding: 0 30rpx;
			margin-bottom: 20rpx;
		}
	}

	.vipbtn {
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
		margin: 30rpx auto;
	}

	.btn {
		width: 100%;
		height: 88rpx;
		background: #FF84C8;
		border-radius: 15rpx;
		font-size: 28rpx;
		font-family: PingFang SC;
		font-weight: bold;
		color: #FFFFFF;
		display: flex;
		align-items: center;
		justify-content: center;
		margin: 30rpx 0;
	}
</style>