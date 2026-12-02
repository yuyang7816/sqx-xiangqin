<template>
	<view class="">
		<!-- #ifndef H5 -->
		<!-- 导航栏 -->
		<u-navbar title="首页" :is-back="false" :background="background"></u-navbar>
		<!-- #endif -->

		<!-- 顶部 添加推荐 -->
		<view class="bgColorTop">
			<view class="swiper">
				<image mode="widthFix"
					src="https://xiangqin.xianmaxiong.com/file/uploadPath/2025/03/03/8a499206c03757215efa5d606fa2c5c1.png">
				</image>
				<view class="qxbox">
					<view class="qx_tit">牵线超过4000对新人走进婚姻殿堂</view>
					<view class="qx_btn" @click="addTuijian">添加推荐</view>
				</view>
			</view>
		</view>

		<!-- 列表 -->
		<view v-for="(item,indexl) in list" :key="item.dataId" class="listbox" @click="goDetail(item)">
			<view class="userInfo">
				<image :src="item.userImg?item.userImg:'/static/logo.png'" class="userInfo_avatr" mode="aspectFill">
				</image>
				<view class="userInfo_info">
					<view class="info_name">
						<text v-if="item.sex==1">男</text>
						<text v-if="item.sex==2">女</text>
						·
						<text v-if="item.birthday">{{item.birthday}}年</text>

						<image src="/static/images/my/rzicon.png"></image>
					</view>
					<view class="info_add">
						{{item.locationCity=='市辖区'?item.locationProvince:item.locationCity}}/{{item.locationCounty}}
					</view>
				</view>
			</view>
			<view class="userInfo_lt">
				<view class="lt_box">
					<view class="lt_tit">现居</view>
					<view class="lt_dd">{{item.locationCity=='市辖区'?item.locationProvince:item.locationCity}}</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">婚况</view>
					<view class="lt_dd" v-if="item.marriageStatus==1">未婚</view>
					<view class="lt_dd" v-if="item.marriageStatus==2">离异</view>
					<view class="lt_dd" v-if="item.marriageStatus==3">丧偶</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">学历</view>
					<view class="lt_dd">{{item.education}}</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">身高</view>
					<view class="lt_dd">{{item.userHeight}}cm</view>
				</view>
				<view class="lt_box" v-if="item.career">
					<view class="lt_tit">职业</view>
					<view class="lt_dd">{{item.career}}</view>
				</view>
				<view class="lt_box" v-if="item.income">
					<view class="lt_tit">年薪</view>
					<view class="lt_dd">{{item.income}}</view>
				</view>
			</view>

			<view class="info_btn">
				<view class="info_btn1">
					<image src="/static/images/index/siliao.png"></image>
					<text>联系TA</text>
				</view>
				<view class="info_btn2">
					<image src="/static/images/index/dazhaohu.png"></image>
					<text>获取联系</text>
				</view>
			</view>
		</view>
		<view class="wszl_box" v-if="!hasUserData">
			<view class="wszl_tit">完善资料每天多看2个</view>
			<view class="wszl_btn" @click="goInfo">去完善</view>
		</view>

		<!-- 列表 -->
		<view v-for="(item,ind) in Viplist" :key="item.dataId" class=" listbox" :class="!isVip?'listboxVip':''"
			@click="goDetailVip(item)">
			<view class="userInfo">
				<image :src="item.userImg?item.userImg:'/static/logo.png'" class="userInfo_avatr" mode="aspectFill">
				</image>
				<view class="userInfo_info">
					<view class="info_name">
						<text v-if="item.sex==1">男</text>
						<text v-if="item.sex==2">女</text>
						·
						<text v-if="item.birthday">{{item.birthday}}年</text>
						<image src="/static/images/my/rzicon.png"></image>
					</view>
					<view class="info_add">
						{{item.locationCity=='市辖区'?item.locationProvince:item.locationCity}}/{{item.locationCounty}}
					</view>
				</view>
			</view>
			<view class="userInfo_lt">
				<view class="lt_box">
					<view class="lt_tit">现居</view>
					<view class="lt_dd">{{item.locationCity=='市辖区'?item.locationProvince:item.locationCity}}</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">婚况</view>
					<view class="lt_dd" v-if="item.marriageStatus==1">未婚</view>
					<view class="lt_dd" v-if="item.marriageStatus==2">离异</view>
					<view class="lt_dd" v-if="item.marriageStatus==3">丧偶</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">学历</view>
					<view class="lt_dd">{{item.education}}</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">身高</view>
					<view class="lt_dd">{{item.userHeight}}cm</view>
				</view>
				<view class="lt_box" v-if="item.career">
					<view class="lt_tit">职业</view>
					<view class="lt_dd">{{item.career}}</view>
				</view>
				<view class="lt_box" v-if="item.income">
					<view class="lt_tit">年薪</view>
					<view class="lt_dd">{{item.income}}</view>
				</view>
			</view>

			<view class="info_btnvip" v-if="!isVip&&item.userId!=myId">
				<image src="/static/images/index/vip.png"></image>
				<text>开通VIP才能查看联系</text>
			</view>
			<view class="info_btn" v-else>
				<view class="info_btn1">
					<image src="/static/images/index/siliao.png"></image>
					<text>联系TA</text>
				</view>
				<view class="info_btn2">
					<image src="/static/images/index/dazhaohu.png"></image>
					<text>获取联系</text>
				</view>
			</view>
		</view>


		<!-- modal弹窗 -->
		<u-modal v-model="meShowModel" :content="meContent" :title="meTitle" :show-cancel-button='meShowCancel'
			@cancel="meHandleClose" @confirm="meHandleBtn" :confirm-text='meConfirmText'
			:cancel-text='meCancelText'></u-modal>

		<u-popup z-index="10" v-model="showKf" @close="showKf= false" mode="center" border-radius="24" :closeable="true"
			close-icon-color="#000000">
			<view class="popupbox">
				<view class="title">专属资深红娘助你牵线</view>
				<view class="wxh">微信：{{SelKewxh}}
					<image src="../../static/images/my/copy.png" mode="aspectFill" @click="cpoyWxh"></image>
				</view>
				<view class="wxm margin-top">
					<image @click="prewImg(SelKeImage)" :src="SelKeImage" class="wxm"></image>
				</view>
				<view class="titip">长按识别二维码添加红娘微信</view>
				<view class="btn" @click="callKefu">打电话</view>
			</view>
		</u-popup>
	</view>
</template>

<script>
	import empty from '@/components/empty'
	export default {
		components: {
			empty,
		},
		data() {
			return {
				background: {
					backgroundImage: 'linear-gradient(90deg, #E4E7F8 0%, #F1E3F4 46%, #FDE1EF 100%)'
				},

				//弹窗
				meShowModel: false, //是否显示弹框
				meShowCancel: true, //是否显示取消按钮
				meTitle: '提示', //弹框标题
				meContent: '', //弹框内容
				meConfirmText: '确认', //确认按钮的文字
				meCancelText: '取消', //关闭按钮的文字
				meIndex: '', //弹窗的key

				list: [],

				show: false,
				// popupage: '',
				agelist: [],
				ageIndex: -1,
				heightlist: [],
				heightIndex: -1,

				popupcm: '',
				xllist: [],
				xllistIndex: -1,
				dqIndex: 0,
				dqshow: false,
				params: {
					province: true,
					city: true,
					area: false
				},
				city: '',
				province: '',
				minAge: '',
				maxAge: '',
				mixHeight: '',
				maxHeight: '',
				sxIstrue: 0,

				HeightIstrue: 0,
				statusStauts: '',

				sauto: false,
				firstlogin: true,
				arr: [],
				showModal: true,
				sex: '-1',
				Viplist: [],
				showKf: false,
				SelKeImage: '', //客服二维码
				SelKewxh: '', //客服微信号
				hasUserData: false,
				isVip: false,
				userId: '',
				page: 1,
				pages: 1,
				limit: 10,
			}
		},
		onShareAppMessage(res) {
			return {
				path: '/pages/index/index?invitation=' + this.invitationCode, //这是为了传参   onload(data){let id=data.id;} 
				title: this.tuiguang,
				imageUrl: this.bgImg
			}
		},
		/*
		 * uniapp微信小程序分享页面到微信朋友圈
		 */
		onShareTimeline(res) {
			return {
				path: '/pages/index/index?invitation=' + this.invitationCode, //这是为了传参   onload(data){let id=data.id;} 
				title: this.tuiguang,
				imageUrl: this.bgImg
			}
		},
		onLoad(e) {
			this.invitationCode = this.$queue.getData('invitationCode');
			this.shangxianSelect = this.$queue.getData('shangxianSelect');
			this.myId = this.$queue.getData('userId');
			this.SelKewxh = this.$queue.getData('SelKewxh');
			this.SelKeImage = this.$queue.getData('SelKeImage');
			let that = this

			that.$Request.getT('/app/common/type/292').then(res => { //审核状态通知
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.arr.push(res.data.value)
					}
				}
			})

			if (that.myId) {

				that.$Request.getT('/app/common/type/116').then(res => { //分享文字
					if (res.code === 0) {
						if (res.data && res.data.value) {
							that.tuiguang = res.data.value;
						}
					}
				});
				that.$Request.getT('/app/common/type/313').then(res => { //分享图片配置 
					if (res.code === 0) {
						if (res.data && res.data.value) {
							that.bgImg = res.data.value;
						}
					}
				});


			}

			uni.getLocation({
				type: 'gcj02',
				geocode: true, //设置该参数为true可直接获取经纬度及城市信息
				success: function(res) {
					console.log(res, '地理位置')
					that.latitude = res.latitude
					that.longitude = res.longitude
					uni.setStorageSync('latitude', res.latitude)
					uni.setStorageSync('longitude', res.longitude)

					that.selectCity(that.longitude, that.latitude);
				},
				fail: function() {
					console.log('获取地址失败')
				}
			})
			// #ifdef MP-WEIXIN
			if (e.scene) {
				const scene = decodeURIComponent(e.scene);
				that.$queue.setData('inviterCode', scene.split(',')[0]);
			}
			// #endif

			// 获取邀请码保存到本地
			if (e.invitation) {
				that.$queue.setData('inviterCode', e.invitation);
			}


		},
		onShow() {

			this.myId = uni.getStorageSync('userId')
			let that = this

			if (uni.getStorageSync('token')) {
				that.getUserInfo()
				that.getRenZheng()
				that.getViplist()
			} else {
				that.hasUserData = false
				that.getlist()
			}


			// #ifdef MP-WEIXIN
			//订阅
			if (that.myId) {
				if (that.showModal) {
					setTimeout(d => {
						that.openMsg()
					}, 2000)
				}
			}
			// #endif
		},
		methods: {
			prewImg(img) {
				uni.previewImage({
					urls: [img],
				})
			},
			goInfo() {
				if (uni.getStorageSync('token')) {
					if (this.statusStauts == 1) { //待审核
						this.meShowModel = true
						this.meTitle = '提示'
						this.meContent = '实名认证审核中'
						this.meIndex = 'm6'
						this.meConfirmText = '去查看'
						this.meShowCancel = true
					} else if (this.statusStauts == 2) { //已通过
						uni.navigateTo({
							url: '/my/setting/userinfo'
						})
					} else if (this.statusStauts == 3) { //已通过
						this.meShowModel = true
						this.meTitle = '提示'
						this.meContent = '实名审核被拒绝'
						this.meIndex = 'm6'
						this.meConfirmText = '去认证'
						this.meShowCancel = true
					} else { //待审核
						this.meShowModel = true
						this.meTitle = '提示'
						this.meContent = '你还未实名认证，请先去认证'
						this.meIndex = 'm6'
						this.meConfirmText = '去认证'
						this.meShowCancel = true
					}
				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				}
			},
			// 获取用户信息
			getUserInfo() {
				this.$Request.get("/app/user/selectUserById").then(res => {
					if (res.code == 0) {
						this.hasUserData = res.data.hasUserData //是否完善资料
						this.getlist()
						// 获取是否开通会员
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
			// 复制客服微信号
			cpoyWxh() {
				let that = this
				uni.setClipboardData({
					data: that.SelKewxh,
					success: function(res) {
						uni.getClipboardData({
							success: function(res) {
								uni.showToast({
									title: "复制成功",
									icon: 'none',
								});
							},
						});
					},
				});
			},
			// 打电话联系客服
			callKefu() {
				let that = this
				uni.makePhoneCall({
					phoneNumber: that.$queue.getData('SelKePhone') //仅为示例
				});
			},
			// 打开客服弹框
			addTuijian() {
				if (uni.getStorageSync('token')) {
					this.showKf = true
				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				}
			},
			// 查看会员用户
			goDetailVip(d) {
				if (uni.getStorageSync('token')) {
					if (d.userId == uni.getStorageSync('userId')) {
						uni.navigateTo({
							url: '/pages/index/detail?byUserId=' + d.userId
						})
					} else {
						if (this.isVip) {
							uni.navigateTo({
								url: '/pages/index/detail?byUserId=' + d.userId
							})
						} else {
							this.meShowModel = true
							this.meTitle = '提示'
							this.meContent = '你还未开通会员，请先去开通会员'
							this.meIndex = 'm3'
							this.meConfirmText = '去开通'
							this.meShowCancel = true
						}
					}

				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				}
			},
			// 查看资料
			goDetail(e) {
				if (uni.getStorageSync('token')) {
					uni.navigateTo({
						url: '/pages/index/detail?byUserId=' + e.userId
					})
				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				}
			},
			// 实名认证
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
						this.statusStauts = 0 //未实名
						uni.setStorageSync('statusStauts', this.statusStauts)
					}
				});
			},
			// 确认
			meHandleBtn() {
				let that = this
				// #ifdef MP-WEIXIN
				wx.requestSubscribeMessage({
					tmplIds: that.arr,
					success(re) {
						var datas = JSON.stringify(re);
						if (datas.indexOf("accept") != -1) {
							console.log(re)
						}
					},
					fail: (res) => {
						console.log(res)
					}
				})
				// #endif
				if (that.meIndex == 'm1') {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				} else if (that.meIndex == 'm3') {
					uni.navigateTo({
						url: '/my/vip/index'
					})
				} else if (that.meIndex == 'm2') {
					that.showModal = false
				} else if (that.meIndex == 'm4') {
					uni.navigateTo({
						url: '/my/setting/userinfo'
					})
				} else if (that.meIndex == 'm6') {
					uni.navigateTo({
						url: '/my/renzheng/index'
					})
				} else if (that.meIndex == 'm9') {
					uni.navigateTo({
						url: '/pages/my/userinfo'
					})
				}

			},
			//取消
			meHandleClose() {
				if (this.meIndex = 'm2') {
					this.showModal = true
				}

			},
			selectCity(longitude, latitude) {
				this.$Request.get('/app/Login/selectCity?lat=' + latitude + '&lng=' + longitude).then(
					res => {
						if (res.code == 0) {
							this.city = res.data.city
							uni.setStorageSync('city', res.data.city)
						}
					});
			},
			// 开启订阅消息
			openMsg() {
				console.log('订阅消息')
				var that = this
				uni.getSetting({
					withSubscriptions: true, //是否获取用户订阅消息的订阅状态，默认false不返回
					success(ret) {
						console.log(ret.subscriptionsSetting, '------------------')
						// if (ret.subscriptionsSetting.itemSettings && Object.keys(ret.subscriptionsSetting.itemSettings).length == 2) {
						if (ret.subscriptionsSetting.itemSettings) {
							uni.setStorageSync('sendMsg', true)
							uni.openSetting({ // 打开设置页 
								success(rea) {
									console.log(rea.authSetting)
								}
							});
						} else { // 用户没有点击“总是保持以上，不再询问”则每次都会调起订阅消息
							console.log(99999)
							uni.setStorageSync('sendMsg', false)
							that.meShowModel = true
							that.meTitle = '提示'
							that.meContent = '为了更好的体验,请绑定消息推送'
							that.meConfirmText = '确认'
							that.meIndex = 'm2'
						}
					}
				})
			},



			getlist() {
				let data = {
					userId: this.myId ? this.myId : '',
					limit: this.hasUserData ? 4 : 2
				}
				this.$Request.get("/app/userData/getRandomUserDataList", data).then(res => {
					if (res.code == 0) {
						if (res.data && res.data.length > 0) {
							res.data.forEach(d => {
								if (d.userImg) {
									let userImg = d.userImg.split(',')
									d.userImg = userImg[0]
								}
								if (d.birthday) {
									let birthday = d.birthday.substring(2, 4)
									d.birthday = birthday
								}
							})
							this.list = res.data
						} else {
							this.list = []
						}
						this.$nextTick(() => {
							this.$forceUpdate()
						})
					}
					uni.stopPullDownRefresh()
				});
			},
			getViplist() {
				let data = {
					userId: this.myId ? this.myId : '',
					page: this.page,
					limit: this.limit
				}

				this.$Request.get("/app/userData/getAppUserDataList", data).then(res => {
					uni.stopPullDownRefresh()
					if (res.code == 0) {
						this.pages = res.data.pages
						if (res.data && res.data.records.length > 0) {
							res.data.records.forEach(d => {
								if (d.userImg) {
									let userImg = d.userImg.split(',')
									d.userImg = userImg[0]
								}
								if (d.birthday) {
									let birthday = d.birthday.substring(2, 4)
									d.birthday = birthday
								}
							})
							if (this.page == 1) {
								this.Viplist = res.data.records
							} else {
								this.Viplist = [...this.Viplist, ...res.data.records]
							}

						} else {
							this.Viplist = []
						}
						this.$nextTick(() => {
							this.$forceUpdate()
						})
					}
				});
			}
		},
		onPullDownRefresh: function() {
			this.getlist();
			this.getViplist()
			// if (uni.getStorageSync('token')) {
			// 	this.getViplist()
			// }

		},
		onReachBottom() {
			if (this.page < this.pages) {
				this.page += 1
				this.getViplist()
			}
		}

	}
</script>

<style lang="scss">
	page {
		background-color: #F7F7F7;
	}

	.bgColorTop {
		width: 100%;
		background: #FFFFFF;
		position: relative;
		padding: 30rpx 0;
	}

	.bgColorTop::before {
		content: '';
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(90deg, #E4E7F8 0%, #F1E3F4 46%, #FDE1EF 100%);
		z-index: 1;
		/* 确保在垂直渐变之上 */
	}

	.bgColorTop::after {
		content: "";
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(to bottom, transparent, #F7F7F7);
		/* 垂直渐变，结束颜色为透明 */
		z-index: 2;
		/* 确保在水平渐变之上 */
	}

	.swiper {
		width: 686rpx;
		margin: 0 auto;
		height: 150rpx;
		position: relative;
		z-index: 9;

		.qxbox {
			width: 686rpx;
			height: 150rpx;
			position: absolute;
			top: 0;
			left: 0;
			right: 0;
			display: flex;
			align-items: center;
			justify-content: space-between;
			padding: 0 30rpx;

			.qx_tit {
				font-family: Source Han Sans CN;
				font-weight: 400;
				font-size: 24rpx;
				color: #FFFFFF;
				padding-top: 50rpx;
			}

			.qx_btn {
				width: 140rpx;
				height: 60rpx;
				background: #FDE1EF;
				border-radius: 30rpx;
				font-family: PingFang SC;
				font-weight: bold;
				font-size: 24rpx;
				color: #FF749F;
				display: flex;
				align-items: center;
				justify-content: center;
			}
		}

		image {
			width: 100%;
			height: 100%;
		}
	}

	.listboxVip {
		background: linear-gradient(0deg, #FFFFFF 0%, #FFF9EA 100%) !important;
		border: 3px solid #FFEEBB;

		// border-image: linear-gradient(111deg, #FFF6D4, #FFDF92) 10 10;
		.info_btnvip {
			width: 626rpx;
			height: 85rpx;
			background: linear-gradient(0deg, #EDBD57 0%, #FFE7A8 100%);
			border-radius: 43rpx;
			font-family: PingFang SC;
			font-weight: bold;
			font-size: 28rpx;
			color: #7D5608;
			display: flex;
			align-items: center;
			justify-content: center;
			margin-top: 20rpx;

			image {
				width: 38rpx;
				height: 36rpx;
				margin-right: 15rpx;
			}
		}
	}

	.listbox {
		// width: 686rpx;
		background: #FFFFFF;
		border-radius: 32rpx;
		margin: 0 30rpx 20rpx;
		padding: 30rpx;

		.userInfo {
			display: flex;
			align-items: center;

			.userInfo_avatr {
				width: 140rpx;
				height: 140rpx;
				border-radius: 32rpx;
			}

			.userInfo_info {
				flex: 1;
				margin-left: 15rpx;

				.info_name {
					font-family: PingFang SC;
					font-weight: bold;
					font-size: 42rpx;
					color: #292929;

					image {
						height: 40rpx;
						width: 40rpx;
						margin-left: 15rpx;
					}
				}

				.info_add {
					font-family: PingFang SC;
					font-weight: 500;
					font-size: 26rpx;
					color: #999999;
				}
			}
		}

		.userInfo_lt {
			display: flex;
			align-items: center;
			flex-wrap: wrap;
			margin-top: 15rpx;

			.lt_box {
				width: 50%;
				display: flex;
				align-items: center;
				font-family: PingFang SC;
				font-size: 28rpx;
				font-weight: bold;
				margin: 10rpx 0;

				.lt_tit {
					color: #999999;
				}

				.lt_dd {
					color: #292929;
					margin-left: 30rpx;
				}
			}

		}

		.info_btn {
			display: flex;
			align-items: center;
			justify-content: space-between;
			font-family: PingFang SC;
			font-weight: bold;
			font-size: 28rpx;
			color: #FFFFFF;
			margin-top: 20rpx;

			.info_btn1 {
				width: 303rpx;
				height: 85rpx;
				background: linear-gradient(180deg, #797CFD 0%, #6165FF 100%);
				border-radius: 43rpx;
				display: flex;
				align-items: center;
				justify-content: center;

				image {
					width: 38rpx;
					height: 38rpx;
					margin-right: 15rpx;
				}
			}

			.info_btn2 {
				width: 303rpx;
				height: 85rpx;
				background: linear-gradient(0deg, #FF6F9C 0%, #FFA8C7 100%);
				border-radius: 43rpx;
				display: flex;
				align-items: center;
				justify-content: center;

				image {
					width: 38rpx;
					height: 38rpx;
					margin-right: 15rpx;
				}
			}
		}

	}

	.wszl_box {
		width: 686rpx;
		height: 121rpx;
		margin: 20rpx auto;
		background: #FFEEF4;
		border-radius: 32rpx;
		border: 1px solid #FFA5C5;
		// border-image: linear-gradient(0deg, #FFA5C5, #FF709D) 10 10;
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 0 30rpx;

		.wszl_tit {
			font-family: PingFang SC;
			font-weight: 800;
			font-size: 30rpx;
			color: #FF4398;
		}

		.wszl_btn {
			width: 130rpx;
			height: 60rpx;
			background: linear-gradient(0deg, #FF6F9C 0%, #FFA8C7 100%);
			border-radius: 30rpx;
			font-family: PingFang SC;
			font-weight: bold;
			font-size: 24rpx;
			color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
		}
	}

	// 联系客服弹窗
	.popupbox {
		width: 606rpx;
		background: linear-gradient(0deg, #FFFFFF 40%, #FFE4E9 100%);
		border-radius: 24rpx;
		border: 1px solid #FFE9ED;
		padding: 45rpx 0;
		display: flex;
		flex-direction: column;
		align-items: center;


		.title {
			font-family: PingFang SC;
			font-weight: 800;
			font-size: 30rpx;
			color: #FF6684;
		}

		.wxh {
			font-family: PingFang SC;
			font-weight: 500;
			font-size: 26rpx;
			color: #999999;
			display: flex;
			align-items: center;
			margin-top: 10rpx;

			image {
				margin-left: 10rpx;
				width: 23rpx;
				height: 25rpx;
			}
		}

		.wxm {
			width: 299rpx;
			height: 282rpx;
			border-radius: 24rpx;

		}

		.titip {
			font-family: PingFang SC;
			font-weight: 500;
			font-size: 26rpx;
			color: #999999;
			margin-top: 20rpx;
		}

		.btn {
			width: 505rpx;
			height: 86rpx;
			background: linear-gradient(114deg, #FF6F9C 0%, #FF98BD 100%);
			border-radius: 43rpx;
			font-family: PingFang SC;
			font-weight: bold;
			font-size: 28rpx;
			color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
			margin-top: 40rpx;
		}
	}
</style>