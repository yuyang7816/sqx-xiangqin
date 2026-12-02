<template>
	<view style="padding-bottom: 280rpx;">
		<view class="box flex align-center">
			<image :src="avstr?avstr:'/static/logo.png'" class="avatr" mode="aspectFill"></image>
			<view class="flex align-center justify-between flex-sub margin-left-sm">
				<view class="">
					<view class="info_name">
						<text v-if="formData.sex==1">男</text>
						<text v-if="formData.sex==2">女</text>
						·
						<text v-if="formData.birthday">{{formData.birthday}}年</text>
						<image src="/static/images/my/rzicon.png"></image>
					</view>
					<view class="flex align-center">
						<view class="txt">
							<text>收藏</text>
							{{formData.followNum?formData.followNum:'0'}}
						</view>
						<view style="width: 1px;height:26rpx;background: #999999;" class="margin-lr-xs"></view>
						<view class="txt">
							<text>人气值</text>
							{{formData.popNum?formData.popNum:'0'}}
						</view>
					</view>
				</view>
				<view class="" style="position: relative;" v-if="byUserId!=userId">
					<image src="../../static/images/index/diandian.png" style="width: 40rpx;height: 9rpx;"
						@click="bindPopup"></image>
					<view class="xfPopup" v-if="isShow">
						<view class="linbox padding-bottom" @click="goTousu">
							<image src="/static/images/index/jb.png" mode="widthFix"></image>
							投诉
						</view>
						<view class="linbox" @click="saveLH()">
							<image src="/static/images/index/hmd.png" mode="widthFix"></image>
							<text v-if="stateLH">移出黑名单</text>
							<text v-if="!stateLH">加入黑名单</text>
						</view>
					</view>
				</view>
			</view>
		</view>

		<view class="box">
			<view class="title">基本资料</view>
			<view class="userInfo_lt">
				<view class="lt_box">
					<view class="lt_tit">
						<image src="/static/images/index/xj.png"></image>
						现居
					</view>
					<view class="lt_dd">{{formData.locationCity=='市辖区'?formData.locationProvince:formData.locationCity}}
					</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">
						<image src="/static/images/index/hk.png"></image>
						婚况
					</view>
					<view class="lt_dd" v-if="formData.marriageStatus==1">未婚</view>
					<view class="lt_dd" v-if="formData.marriageStatus==2">离异</view>
					<view class="lt_dd" v-if="formData.marriageStatus==3">丧偶</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">
						<image src="/static/images/index/xl.png"></image>
						学历
					</view>
					<view class="lt_dd">{{formData.education}}</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">
						<image src="/static/images/index/sg.png"></image>
						身高
					</view>
					<view class="lt_dd">{{formData.userHeight}}cm</view>
				</view>
				<view class="lt_box" v-if="formData.career">
					<view class="lt_tit">
						<image src="/static/images/index/zy.png"></image>
						职业
					</view>
					<view class="lt_dd">{{formData.career}}</view>
				</view>
				<view class="lt_box" v-if="formData.income">
					<view class="lt_tit">
						<image src="/static/images/index/sr.png"></image>
						年薪
					</view>
					<view class="lt_dd">{{formData.income}}</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">
						<image src="/static/images/index/jx.png"></image>
						家乡
					</view>
					<view class="lt_dd">{{formData.homeCity=='市辖区'?formData.homeProvince:formData.homeCity}}</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">
						<image src="/static/images/index/tx.png"></image>
						体型
					</view>
					<view class="lt_dd">{{formData.somatotype}}</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">
						<image src="/static/images/index/gf.png"></image>
						购房
					</view>
					<view class="lt_dd">
						<text v-if="formData.hasHouse==1">有</text>
						<text v-if="formData.hasHouse==2">无</text>
						房
					</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">
						<image src="/static/images/index/gc.png"></image>
						购车
					</view>
					<view class="lt_dd">
						<text v-if="formData.vehicle==1">有</text>
						<text v-if="formData.vehicle==2">无</text>
						车
					</view>
				</view>
			</view>
		</view>

		<view class="box">
			<view class="title">关于我</view>
			<view class="margin-top-xs">{{formData.myIntro}}</view>

			<view class="title margin-top">生活照片</view>
			<view class="flex align-center justify-between flex-wrap margin-top-xs">
				<view @click="prewImg(index,formData.userImg)" v-for="(item,index) in formData.userImg" :key="index"
					class="margin-right-xs" style="margin-bottom: 10rpx;">
					<image :src="item" style="width: 200rpx;height: 200rpx;border-radius: 24rpx;" mode="aspectFill">
					</image>
				</view>
				<view class="" style="width: 200rpx;height: 0;">

				</view>
			</view>

			<view class="title margin-top">兴趣爱好</view>
			<view class="margin-top-xs">{{formData.interest}}</view>
		</view>

		<view class="box">
			<view class="title">择偶要求</view>
			<view class="userInfo_lt">
				<view class="lt_box">
					<view class="lt_tit">年龄</view>
					<view class="lt_dd">{{formData.ageCond}}</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">身高</view>
					<view class="lt_dd">{{formData.heightCond}}</view>
				</view>

				<view class="lt_box">
					<view class="lt_tit">学历</view>
					<view class="lt_dd">{{formData.educationCond}}</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">购房</view>
					<view class="lt_dd">
						<text v-if="formData.houseCond==1">有</text>
						<text v-if="formData.houseCond==2">无</text>
						房
					</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">购车</view>
					<view class="lt_dd">
						<text v-if="formData.carCond==1">有</text>
						<text v-if="formData.carCond==2">无</text>
						车
					</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">年入</view>
					<view class="lt_dd">{{formData.yearIncomeCond}}</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">居住地</view>
					<view class="lt_dd">
						{{formData.locationCityCond=='市辖区'?formData.locationProvinceCond:formData.locationCityCond}}
					</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">婚况</view>
					<!-- <view class="lt_dd" v-if="formData.marriageCond==1">未婚</view>
					<view class="lt_dd" v-if="formData.marriageCond==2">离异</view>
					<view class="lt_dd" v-if="formData.marriageCond==3">丧偶</view> -->
					<view class="lt_dd flex align-center" v-if="formData.marriageCond">
						<view v-for="(item,index) in formData.marriageCond.split(',')" :key="index" class="lt_dds">
							{{item}}
						</view>

					</view>
				</view>
			</view>
		</view>
		<view class="box">
			<view class="title">父母信息</view>
			<view class="userInfo_lt">
				<view class="lt_box">
					<view class="lt_tit">家长所在地</view>
					<view class="lt_dd">
						{{formData.patriarchCity=='市辖区'?formData.patriarchProvince:formData.patriarchCity}}
					</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">收入状况</view>
					<view class="lt_dd">{{formData.educationCond}}</view>
				</view>
				<view class="lt_box">
					<view class="lt_tit">学历</view>
					<view class="lt_dd">{{formData.patriarchEdu}}</view>
				</view>
				<view class="lt_box" v-if="formData.fatherCareer">
					<view class="lt_tit">父亲职业</view>
					<view class="lt_dd">{{formData.fatherCareer}}</view>
				</view>
				<view class="lt_box" v-if="formData.montherCareer">
					<view class="lt_tit">母亲职业</view>
					<view class="lt_dd">{{formData.montherCareer}}</view>
				</view>
			</view>
		</view>

		<view class="taber" v-if="byUserId!=userId">
			<!-- 0否 1是 -->
			<view class="xihuan" @click="like()" v-if="formData.isLike!=0">
				<u-icon name="/static/images/index/xihuan.png" color="#FFFFFF" size="50"></u-icon>
			</view>
			<view class="xihuans" @click="like()" v-else>
				<u-icon name="/static/images/index/noxihuan.png" color="#FFFFFF" size="50"></u-icon>
			</view>


			<view class="chatMsg" @click="goMsg">
				<u-icon name="chat-fill" color="#FFFFFF" size="45"></u-icon>
				<text class="margin-left-xs">发消息</text>
			</view>

			<view class="chat" @click="callPhone">
				<u-icon name="phone-fill" color="#FFFFFF" size="45"></u-icon>
				<text class="margin-left-xs" v-if="formData.isGetPhone!=1">获取联系</text>
				<text class="margin-left-xs" v-else>查看联系</text>
			</view>
		</view>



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
				invitationCode: '',
				byUserId: '',
				userId: '',
				avstr: '',

				formData: {},
				isShow: false,
				statusStauts: null,
				loveKeyNum: 0, //钥匙数量
				msgNum: 0, //发消息联系次数

				//弹窗
				meShowModel: false, //是否显示弹框
				meShowCancel: true, //是否显示取消按钮
				meTitle: '提示', //弹框标题
				meContent: '', //弹框内容
				meConfirmText: '确认', //确认按钮的文字
				meCancelText: '取消', //关闭按钮的文字
				meIndex: '', //弹窗的key
				isVip: false,
				stateLH: false,
			}
		},
		onShareAppMessage(res) {
			return {
				path: '/pages/index/detail?invitation=' + this.invitationCode + '&byUserId=' + this
					.byUserId, //这是为了传参   onload(data){let id=data.id;} 
				title: this.formData && this.formData.myIntro ? this.formData.myIntro : ''
			}
		},
		/*
		 * uniapp微信小程序分享页面到微信朋友圈
		 */
		onShareTimeline(res) {
			return {
				path: '/pages/index/detail?invitation=' + this.invitationCode + '&byUserId=' + this
					.byUserId, //这是为了传参   onload(data){let id=data.id;} 
				title: this.formData && this.formData.myIntro ? this.formData.myIntro : ''
			}
		},
		onLoad(option) {
			let that = this
			// #ifdef MP-WEIXIN
			if (option.scene) {
				const scene = decodeURIComponent(option.scene);
				uni.setStorageSync('inviterCode', scene.split(',')[0])
			}
			// #endif

			// 获取邀请码保存到本地
			if (option.invitation) {
				uni.setStorageSync('inviterCode', option.invitation)
			}
			this.invitationCode = uni.getStorageSync('invitationCode');
			uni.showLoading({
				title: '加载中'
			})
			this.userId = uni.getStorageSync('userId')
			if (option.byUserId) {
				this.byUserId = option.byUserId

				console.log(this.byUserId == this.userId)
				console.log(this.byUserId)
				console.log(this.userId)
				// this.getInfo()
				// this.checkLH();
			}
		},
		onShow() {
			if (this.byUserId) {
				this.getInfo()
				this.checkLH();
			}
			if (uni.getStorageSync('userId')) {
				this.getUserInfo()
				this.getRenZheng()
			}

		},
		methods: {
			//预览图片
			prewImg(index, imgs) {
				uni.previewImage({
					urls: imgs,
					current: index
				})
			},
			//加入黑名单
			saveLH() {
				let that = this;
				let content
				if (!uni.getStorageSync('token')) {
					uni.navigateTo({
						url: '/pages/public/login'
					});
					return
				}
				if (that.stateLH) {
					content = '是否将当前用户移出黑名单？';
				} else {
					content = '是否将当前用户加入黑名单？';
				}
				let data = {
					byUserId: this.byUserId
				}
				that.isShow = false
				uni.showModal({
					title: '提示',
					content: content,
					success: function(res) {
						if (res.confirm) {
							console.log('用户点击确定');
							that.$Request.postT('/app/blacklist/insertBlacklist', data).then(res => {
								if (res.code == 0) {
									if (that.stateLH) {
										that.$queue.showToast('已成功将当前用户移出黑名单！')
									} else {
										that.$queue.showToast('已成功将当前用户加入黑名单中，如需移出请前往黑名单中移出！')
									}

									that.checkLH();

								} else {
									that.$queue.showToast(res.msg);
								}
							});
						} else if (res.cancel) {
							console.log('用户点击取消');
						}
					}
				})

			},
			checkLH() {
				this.$Request.getT('/app/blacklist/selectBlacklistByUserId?byUserId=' + this.byUserId).then(res => {
					if (res.code == 0 && res.data) {
						this.stateLH = true;
					} else {
						this.stateLH = false;
					}
				});
			},
			// 跳转投诉
			goTousu() {
				if (uni.getStorageSync('userId')) {
					uni.navigateTo({
						url: '/my/order/complain?byUserId=' + this.byUserId
					})
				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				}

			},
			// 获取联系
			callPhone() {
				if (uni.getStorageSync('token')) {
					if (this.statusStauts == 1) { //待审核
						this.meShowModel = true
						this.meTitle = '提示'
						this.meContent = '实名认证审核中,请通过后再来查看'
						this.meIndex = 'm6'
						this.meConfirmText = '去查看'
						this.meShowCancel = true
					} else if (this.statusStauts == 2) { //已通过
						this.$Request.get("/app/user/selectUserById").then(res => {
							if (res.code == 0 && res.data) {
								if (res.data.hasUserData) {
									if (this.formData.isGetPhone == 1) { //isBuy:是否已购买 0否 1是
										this.$Request.getT('/app/userGetPhoneRecord/getPostPushPhone?userId=' +
												this.formData.userId)
											.then(
												ret => {
													if (ret.code == 0) {
														let phone = ret.data
														uni.makePhoneCall({
															phoneNumber: phone
														})
													} else {
														uni.showToast({
															title: ret.msg,
															icon: 'none'
														})

													}
												});
									} else {
										if (this.loveKeyNum == 0) {
											this.meShowModel = true
											this.meTitle = '提示'
											this.meContent = '解锁钥匙数量不足，请先去购买钥匙'
											this.meIndex = 'm7'
											this.meConfirmText = '去购买'
											this.meShowCancel = true
										} else {
											this.meShowModel = true
											this.meTitle = '提示'
											this.meContent = '解锁钥匙剩余' + this.loveKeyNum +
												'次，是否使用钥匙获取联系方式'
											this.meIndex = 'm1'
											this.meConfirmText = '确认'
											this.meShowCancel = true
										}

									}

								} else {
									this.meShowModel = true
									this.meTitle = '提示'
									this.meContent = '请先去完善个人信息'
									this.meIndex = 'm4'
									this.meConfirmText = '去完善'
									this.meShowCancel = true
								}
							}
						})

					} else if (this.statusStauts == 3) { //已通过
						this.meShowModel = true
						this.meTitle = '提示'
						this.meContent = '实名审核被拒绝'
						this.meIndex = 'm6'
						this.meConfirmText = '去认证'
						this.meShowCancel = true
					} else if (this.statusStauts == -1) { //已通过
						this.meShowModel = true
						this.meTitle = '提示'
						this.meContent = '未实名认证，请先去实名认证'
						this.meIndex = 'm6'
						this.meConfirmText = '去认证'
						this.meShowCancel = true
					}



				} else {
					this.noLogin()
				}
			},
			// 获取用户信息
			getUserInfo() {
				this.$Request.get("/app/user/selectUserById").then(res => {
					if (res.code == 0) {
						this.loveKeyNum = res.data.loveKeyNum //获取钥匙数量
						this.msgNum = res.data.msgNum //发消息次数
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
						this.statusStauts = -1 //未实名
						uni.setStorageSync('statusStauts', this.statusStauts)
					}
				});
			},
			noLogin() {
				this.meShowModel = true
				this.meTitle = '提示'
				this.meContent = '您还未登录,请先登录'
				this.meIndex = 'm10'
				this.meShowCancel = true
			},
			like() {
				if (!uni.getStorageSync('token')) {
					this.noLogin()
					return
				}

				let that = this
				let userId = uni.getStorageSync('userId')
				this.$Request.postT("/app/scFollow/saveScFollow?byUserId=" + this
						.byUserId + '&type=2')
					.then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: res.msg,
								icon: 'none',
								duration: 3000
							})
							this.getInfo()
						}
					});
				// if (that.statusStauts == 1) { //待审核
				// 	that.meShowModel = true
				// 	that.meTitle = '提示'
				// 	that.meContent = '实名认证审核中，请通过后去完善资料'
				// 	that.meIndex = 'm6'
				// 	that.meConfirmText = '去查看'
				// 	that.meShowCancel = true
				// } else if (that.statusStauts == 2) { //已通过
				// 	that.$Request.get("/app/userData/getUserDataInfo?userId=" + userId).then(res => {
				// 		if (res.code == 0) {
				// 			if (res.data) {
				// 				that.$Request.postT("/app/scFollow/saveScFollow?byUserId=" + that
				// 						.byUserId + '&type=2')
				// 					.then(res => {
				// 						if (res.code == 0) {
				// 							uni.showToast({
				// 								title: res.msg,
				// 								icon: 'none',
				// 								duration: 3000
				// 							})
				// 							that.getInfo()
				// 						}
				// 					});
				// 			} else {
				// 				that.firstlogin = false
				// 				that.meShowModel = true
				// 				that.meTitle = '提示'
				// 				that.meContent = '完善个人资料可以被更多人看到哦'
				// 				that.meConfirmText = '去完善'
				// 				that.meIndex = 'm4'
				// 				that.meShowCancel = true
				// 			}

				// 		}

				// 	});

				// } else if (that.statusStauts == 3) { //已拒绝
				// 	that.meShowModel = true
				// 	that.meTitle = '提示'
				// 	that.meContent = '实名审核被拒绝，请先去认证'
				// 	that.meIndex = 'm6'
				// 	that.meConfirmText = '去认证'
				// 	that.meShowCancel = true
				// } else if (that.statusStauts == -1) { //已通过
				// 	// uni.navigateTo({
				// 	// 	url: '/my/renzheng/index'
				// 	// })
				// 	that.firstlogin = false
				// 	that.meShowModel = true
				// 	that.meTitle = '提示'
				// 	that.meContent = '未实名认证，请先去实名认证'
				// 	that.meConfirmText = '去认证'
				// 	that.meIndex = 'm6'
				// 	that.meShowCancel = true
				// }

			},
			// 发消息
			goMsg() {
				if (this.userId) {
					if (this.statusStauts == 1) { //待审核
						this.meShowModel = true
						this.meTitle = '提示'
						this.meContent = '实名认证审核中,请通过后再来查看'
						this.meIndex = 'm6'
						this.meConfirmText = '去查看'
						this.meShowCancel = true
					} else if (this.statusStauts == 2) { //已通过
						if (this.isVip) { //开通会员
							this.goChat()
						} else { //未开通会员  扣除次数联系
							if (this.msgNum == 0) {
								this.meShowModel = true
								this.meTitle = '提示'
								this.meContent = '联系次数不足，请去开通会员'
								this.meConfirmText = '去开通'
								this.meIndex = 'm2'
								this.meShowCancel = true
							} else {
								this.meShowModel = true
								this.meTitle = '提示'
								this.meContent = '解锁消息次数剩余' + this.msgNum +
									'次，是否使用次数联系'
								this.meIndex = 'm3'
								this.meConfirmText = '确认'
								this.meShowCancel = true
							}

						}
						// this.$Request.get("/app/user/selectUserById").then(res => {
						// 	if (res.code == 0 && res.data) {
						// 		if (res.data.hasUserData) {
						// 			if (this.formData.contacted) { //true 已联系
						// 				this.goChat()
						// 			} else {
						// 				if (!this.isVip) { //开通会员
						// 					this.goChat()
						// 				} else { //未开通会员  扣除次数联系
						// 					if (this.msgNum == 0) {
						// 						this.meShowModel = true
						// 						this.meTitle = '提示'
						// 						this.meContent = '联系次数不足，请去开通会员'
						// 						this.meConfirmText = '去开通'
						// 						this.meIndex = 'm2'
						// 						this.meShowCancel = true
						// 					} else {
						// 						this.meShowModel = true
						// 						this.meTitle = '提示'
						// 						this.meContent = '解锁消息次数剩余' + this.msgNum +
						// 							'次，是否使用次数联系'
						// 						this.meIndex = 'm3'
						// 						this.meConfirmText = '确认'
						// 						this.meShowCancel = true
						// 					}

						// 				}
						// 			}

						// 		} else {
						// 			this.meShowModel = true
						// 			this.meTitle = '提示'
						// 			this.meContent = '请先去完善个人信息'
						// 			this.meIndex = 'm4'
						// 			this.meConfirmText = '去完善'
						// 			this.meShowCancel = true
						// 		}
						// 	}
						// })

					} else if (this.statusStauts == 3) { //已通过
						this.meShowModel = true
						this.meTitle = '提示'
						this.meContent = '实名审核被拒绝'
						this.meIndex = 'm6'
						this.meConfirmText = '去认证'
						this.meShowCancel = true
					} else if (this.statusStauts == -1) { //已通过
						this.meShowModel = true
						this.meTitle = '提示'
						this.meContent = '未实名认证，请先去实名认证'
						this.meIndex = 'm6'
						this.meConfirmText = '去认证'
						this.meShowCancel = true
					}


				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					});
				}

			},
			// 联系客服
			goChat() {
				let data = {
					userId: this.userId,
					focusedUserId: this.byUserId,
				}
				this.$Request.postJson('/app/chat/insertChatConversation', data).then(res => {
					if (res.code == 0) {
						let id = this.byUserId == res.data.userId ? res.data.focusedUserId : this.byUserId
						uni.navigateTo({
							url: '/pages/msg/chat?chatConversationId=' + res.data.chatConversationId +
								'&byUserId=' + id + '&byNickName=' + this.formData.realName
						})
					} else {
						this.$queue.showToast(res.msg);
					}
				})
			},
			// 点击打开投诉 举报弹框
			bindPopup() {
				this.isShow = !this.isShow
			},
			getInfo() {
				this.$Request.get("/app/userData/getUserDataInfo?byUserId=" + this.userId + '&userId=' + this.byUserId)
					.then(res => {
						if (res.code == 0) {
							this.formData = res.data
							if (this.formData.userImg) {
								this.formData.userImg = this.formData.userImg.split(',')
								this.avstr = this.formData.userImg[0]
							}

							if (this.formData.birthday) {
								let birthday = this.formData.birthday.substring(2, 4)
								this.formData.birthday = birthday
							}
							this.$forceUpdate()
							// isLike 是否已喜欢 0否 1是
							// isGetPhone 是否已获取了电话号码 0否 1是
						}
						uni.hideLoading()
					});
			},
			//确认
			meHandleBtn() {
				let that = this
				if (that.meIndex == 'm1') { //解锁手机号码
					that.$Request.postT('/app/userData/useGetPhone?dataId=' + this.formData.dataId).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '获取成功',
								icon: 'none'
							})
							that.getInfo()
							that.getUserInfo()
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					});
				} else if (that.meIndex == 'm6') { //跳转实名认证
					uni.navigateTo({
						url: '/my/renzheng/index'
					})
				} else if (that.meIndex == 'm4') { //跳转完善信息
					uni.navigateTo({
						url: '/my/setting/userinfo'
					})
				} else if (that.meIndex == 'm7') { //跳转购买钥匙
					uni.navigateTo({
						url: '/package/pages/detail/loveKey'
					})
				} else if (that.meIndex == 'm9') { //个人资料
					uni.navigateTo({
						url: '/pages/my/userinfo'
					})
				} else if (that.meIndex == 'm10') { //跳转登录
					uni.navigateTo({
						url: '/pages/public/login'
					})
				} else if (that.meIndex == 'm2') { //跳转开通会员
					uni.navigateTo({
						url: '/my/vip/index'
					})
				} else if (that.meIndex == 'm3') { //// 发消息扣次数
					that.$Request.getT('/app/userData/updateUserMsgNum?userId=' + that.userId + '&byUserId=' + that
						.byUserId).then(res => {
						if (res.code == 0) {
							that.goChat()
						}
					});
				}

			},
			//取消
			meHandleClose() {
				let that = this
				if (that.meIndex == 'm1') {

				}
			},
		}
	}
</script>

<style lang="scss">
	page {
		background: #F2F2F7;
	}

	.box {
		background: #FFFFFF;
		border-radius: 32rpx;
		margin: 20rpx 30rpx;
		padding: 30rpx;
	}

	.title {
		font-family: PingFang SC;
		font-weight: 800;
		font-size: 32rpx;
		color: #292929;
	}

	.avatr {
		width: 140rpx;
		height: 140rpx;
		background: #FFFFFF;
		border-radius: 32rpx;
	}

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

	.txt {
		font-family: PingFang SC;
		font-weight: 500;
		font-size: 32rpx;
		color: #191919;


		text {
			font-family: PingFang SC;
			font-weight: 500;
			font-size: 26rpx;
			color: #999999;
			margin-right: 10rpx;
		}
	}

	.xfPopup {
		position: absolute;
		right: 0rpx;
		width: 244rpx;
		background: #FFFFFF;
		box-shadow: 0rpx 5rpx 20rpx 0rpx #F2F2F7;
		border-radius: 16rpx;
		padding: 30rpx;

		.linbox {
			display: flex;
			align-items: center;

			image {
				width: 32rpx;
				height: 30rpx;
				margin-right: 10rpx;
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
				display: flex;
				align-items: center;

				image {
					width: 42rpx;
					height: 42rpx;
					margin-right: 10rpx;
				}
			}

			.lt_dd {
				color: #292929;
				margin-left: 30rpx;
			}

			.lt_dds {
				color: #292929;
				margin-right: 15rpx;
			}
		}

	}

	.taber {
		// background: #FFFFFF;
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 30rpx 30rpx;


		.xihuan {
			width: 100rpx;
			height: 100rpx;
			background: linear-gradient(0deg, #FF6F9C 0%, #FFA8C7 100%);
			box-shadow: 0rpx 10rpx 20rpx 0rpx #FFDBE7;
			border-radius: 50%;
			display: flex;
			align-items: center;
			justify-content: center;
		}

		.xihuans {
			width: 100rpx;
			height: 100rpx;
			background: linear-gradient(0deg, #cacad1 0%, #dedee2 100%);
			box-shadow: 0rpx 10rpx 20rpx 0rpx #dedee2;
			border-radius: 50%;
			display: flex;
			align-items: center;
			justify-content: center;
		}

		.chat {
			width: 252rpx;
			height: 100rpx;
			background: linear-gradient(111deg, #797CFD 0%, #6165FF 100%);
			box-shadow: 3rpx 6rpx 12rpx 0rpx #D3D4FF;
			border-radius: 50rpx;
			font-size: 28rpx;
			font-family: PingFang SC;
			font-weight: bold;
			color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
		}

		.chatMsg {
			width: 252rpx;
			height: 100rpx;
			background: #FF739F;
			box-shadow: 3rpx 6rpx 12rpx 0rpx #FFE8EF;
			border-radius: 50rpx;
			font-family: PingFang SC;
			font-weight: bold;
			font-size: 28rpx;
			color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
		}
	}
</style>