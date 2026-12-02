<template>
	<view class="">
		<!-- #ifndef H5 -->
		<!-- 导航栏 -->
		<u-navbar title="消息中心" :is-back="false" :background="!fixeds?background:backgrounds" title-color="#111224"
			:border="false"></u-navbar>
		<!-- #endif -->
		<view class="bgColorTop">
			<view class=" margin-lr" style="position: relative;z-index: 9;">
				<view class="flex   " @click="goMsg" v-for="(item,index) in msgList" style="border-radius: 24rpx;"
					:key='index'>
					<view>
						<image style="width: 80rpx;height: 80rpx;border-radius: 80rpx;"
							src="../../static/images/msg/xitong.png">
						</image>
					</view>
					<view class="flex-sub margin-left-sm">
						<view class="flex justify-between">
							<view class="text-white text-bold">{{item.title?item.title: '系统消息'}}</view>
							<view v-if="messageCount>0" style="position: relative;">
								<u-badge :offset="[54,0]" type="error" :count="messageCount"></u-badge>
							</view>
						</view>
						<view style="margin-top: 10rpx;">
							<view class="text-grey text-26">{{item.content}}</view>
						</view>
					</view>
				</view>
			</view>

			<view class="margin-top margin-lr" @tap="goChat" style="position: relative;z-index: 9;">
				<view class="flex   ">
					<view>
						<image style="width: 80rpx;height: 80rpx;border-radius: 80rpx;"
							src="../../static/images/msg/kefu.png"></image>
					</view>
					<view class="flex-sub margin-left-sm">
						<view class="flex justify-between">
							<view class="text-white text-bold">在线客服</view>
							<view style="position: relative;" v-if="adminmessageCount>0">
								<u-badge :offset="[56,0]" type="error" :count="adminmessageCount"></u-badge>
							</view>
						</view>
						<view style="margin-top: 10rpx;">
							<view class="text-grey text-26">有问题请联系在线客服~</view>
						</view>
					</view>
				</view>
			</view>
		</view>

		<view v-if="chatList&&chatList.length" class="margin-top-sm  content  margin-lr "
			style="border-top: 1px solid #F2F2F2;">
			<view class=" bg" style="margin-top: 20rpx;border-bottom: 1px solid #F2F2F2;" @click="goIM(item)"
				v-for="(item,index) in chatList" :key='index'>
				<view class="flex  padding-bottom" v-if="userId == item.userId">
					<view>
						<u-image shape="circle" width='80rpx' height="80rpx"
							:src="item.byAvatar ? item.byAvatar : '/static/logo.png'"></u-image>
					</view>
					<view class="flex-sub margin-left-sm">
						<view class="flex justify-between">
							<view class="text-white text-bold text-cut" style="width: 230rpx;">{{item.byUserName}}
							</view>
							<view class="text-grey text-26" v-if="item.messageTime">{{item.messageTime}}</view>
						</view>
						<view class="flex justify-between" style="padding-top: 10rpx;">
							<view class="text-grey text-26"
								style="width: 500rpx;white-space: nowrap;overflow: hidden;text-overflow: ellipsis;"
								v-if="item.messageType == 1">{{item.content}}</view>
							<view class="text-grey text-26" v-if="item.messageType == 2">[图片]</view>
							<view class="text-grey text-26" v-if="item.messageType == 3">[语音]</view>
							<view class="text-grey text-26" v-if="item.messageType == 4">[表情]</view>
							<view style="position: relative;" v-if="item.contentCount">
								<u-badge :offset="[8,0]" type="error" :count="item.contentCount"></u-badge>
							</view>
						</view>
					</view>
				</view>
				<view class="flex padding-bottom" v-else>
					<view>
						<u-image shape="circle" width='80rpx' height="80rpx"
							:src="item.avatar ? item.avatar : '/static/logo.png'"></u-image>
					</view>
					<view class="flex-sub margin-left-sm">
						<view class="flex justify-between">
							<view class="text-white text-bold text-cut" style="width: 230rpx;">{{item.userName}}</view>
							<view class="text-grey text-26" v-if="item.messageTime">{{item.messageTime}}</view>
						</view>
						<view class="flex justify-between">
							<view class="text-grey text-26"
								style="width: 500rpx;white-space: nowrap;overflow: hidden;text-overflow: ellipsis;"
								v-if="item.messageType == 1">{{item.content}}</view>
							<view class="text-grey text-26" v-if="item.messageType == 2">[图片]</view>
							<view class="text-grey text-26" v-if="item.messageType == 3">[语音]</view>
							<view class="text-grey text-26" v-if="item.messageType == 4">[表情]</view>
							<view style="position: relative;" v-if="item.contentCount">
								<u-badge :offset="[8,0]" type="error" :count="item.contentCount"></u-badge>
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>
		<empty v-if="chatList&&chatList.length==0" style="margin-top: 30rpx;" content='暂无消息'></empty>
		<uni-popup ref="isPhonePopup" type="center" :mask-click="false">
			<view class=""
				style="color: #303133;width: 624rpx;background:linear-gradient(-200deg, #e2d6fe 10%, #ffffff 40%);border-radius: 16rpx;">
				<view class=""
					style="width: 100%;text-align: center;font-size: 32rpx;padding-top: 20rpx;font-weight: 500;">
					请授权手机号
				</view>
				<view class="" style="width: 100%;margin-top: 40rpx;text-align: center;">
					绑定手机号才可以使用全部功能
				</view>
				<view class="flex justify-center"
					style="width: 100%;margin-top: 80rpx;height: 80rpx;padding-bottom: 20rpx;">
					<button @click="qvxiaophone"
						style="border: none !important;background-color: #ffffff;width: 40%;font-size: 24rpx;color: #606266;"
						class="bottom flex justify-center align-center">
						取消
					</button>
					<button
						style="border: none !important;background-color: #ffffff;color: #AC75FE;width: 40%;font-size: 24rpx;"
						class="bottom flex justify-center align-center" open-type="getPhoneNumber"
						@getphonenumber="getPhoneNumber">
						授权手机号
					</button>
				</view>

			</view>
		</uni-popup>

		<!-- modal弹窗 -->
		<u-modal v-model="meShowModel" :content="meContent" :title="meTitle" :show-cancel-button='meShowCancel'
			@cancel="meHandleClose" @confirm="meHandleBtn" :confirm-text='meConfirmText'
			:cancel-text='meCancelText'></u-modal>
	</view>
</template>

<script>
	import empty from '../../components/empty.vue'
	export default {
		components: {
			empty
		},
		//判断粘性布局是否触顶
		onPageScroll(e) {
			console.log(e)
			if (Number(e.scrollTop) >= 50) {
				this.fixeds = true
			} else {
				this.fixeds = false
			}
		},
		data() {
			return {
				fixeds: false,
				background: {
					backgroundImage: 'linear-gradient(90deg, #FFFFFF 0%, #FFE8F3 42%, #FFF7FB 96%'
				},
				backgrounds: {
					background: '#FFFFFF'
				},
				//弹窗
				meShowModel: false, //是否显示弹框
				meShowCancel: false, //是否显示取消按钮
				meTitle: '提示', //弹框标题
				meContent: '', //弹框内容
				meConfirmText: '确认', //确认按钮的文字
				meCancelText: '取消', //关闭按钮的文字
				meIndex: '', //弹窗的key
				SelKeFu: '2',
				page: 1,
				limit: 100,
				chatList: [],
				userId: '',
				msgList: [],
				time: '',
				messageCount: 0,
				arr: [],
				adminmessageCount: 0,



				qdcSel: false,
				phone: '',
				myarr: [],
			}
		},
		onLoad() {
			this.SelKeFu = uni.getStorageSync('SelKeFu')
			let that = this;
			that.getChatList()
			that.$Request.getT('/app/common/type/728').then(res => { //抢单提醒 728
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.myarr.push(res.data.value)
					}
				}
			})
			that.$Request.getT('/app/common/type/235').then(res => { //报名成功通知
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.arr.push(res.data.value)
					}
				}
			})
			that.$Request.getT('/app/common/type/236').then(res => { //活动即将开始提醒
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.arr.push(res.data.value)
					}
				}
			})
			that.$Request.getT('/app/common/type/240').then(res => { //消息推送
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.arr.push(res.data.value)
					}
				}
			})
		},
		onShow() {
			let that = this
			that.userId = uni.getStorageSync('userId')
			if (that.userId) {
				that.getUserInfo()

				that.time = setInterval(function() {
					that.getChatList()
					that.getMsgList()
					that.$nextTick(function() {
						that.messageCount = uni.getStorageSync('msgNum')
						that.adminmessageCount = uni.getStorageSync('adminmessageCount')

					})

				}, 1000)

			} else {

				that.qdcSel = false;
				that.chatList = []
				that.msgList = []
				that.gfList = []

			}
		},
		onHide() {
			clearInterval(this.time)
		},
		methods: {
			getUserInfo() {
				this.$Request.get("/app/user/selectUserById").then(res => {
					if (res.code == 0) {
						if (res.data.phone) {
							this.phone = res.data.phone;
						} else {
							this.phone = '';
						}
						uni.setStorageSync('consortiaId', res.data.consortiaId)
						uni.setStorageSync('isSafetyMoney', res.data.isSafetyMoney)
						uni.setStorageSync('avatar', res.data.avatar)
						uni.setStorageSync('invitationCode', res.data.invitationCode)
						uni.setStorageSync('zhiFuBao', res.data.zhiFuBao)
						uni.setStorageSync('zhiFuBaoName', res.data.zhiFuBaoName)
					}
				});
			},

			//取消授权手机号
			qvxiaophone() {
				this.$refs.isPhonePopup.close();
			},
			//确认
			meHandleBtn() {
				let that = this
				if (this.meIndex == 'm1') {

				}
			},
			//取消
			meHandleClose() {
				let that = this
				if (this.meIndex == 'm1') {

				}
			},
			//更新手机号
			upPhone(phone) {
				this.$Request.postT("/app/Login/wxBindPhone", {
					phone: phone,
				}).then(res => {
					if (res.code === 0) {
						uni.showToast({
							title: '更新成功'
						})
						this.$refs.isPhonePopup.close();
						uni.setStorageSync('token', res.token)
						uni.setStorageSync('userId', res.user.userId)
						this.getUserInfo();

						this.getChatList()
						this.getMsgList()

					} else {
						uni.hideLoading();
						this.meShowModel = true
						this.meTitle = '更新失败'
						this.meContent = '确定删除吗？'
						this.meIndex = 'm1'
					}
				});
			},
			//授权成功后换取手机号
			setPhoneByInsert(decryptData, iv, session_key) {
				this.$queue.showLoading('更新中...');
				let data = {
					decryptData: decryptData,
					key: session_key,
					iv: iv
				};
				this.$Request.postJson('/app/Login/selectPhone', data).then(res => {
					if (res.code === 0) {
						uni.hideLoading();
						this.upPhone(res.data.phoneNumber)
					} else {
						uni.hideLoading();
						this.$queue.showToast(res.msg);
					}
				});
			},
			//手机号授权
			getPhoneNumber: function(e) {
				let _this = this
				console.log(e);
				if (e.detail.errMsg == 'getPhoneNumber:fail user deny') {
					console.log('用户拒绝提供手机号');
				} else {
					console.log('用户同意提供手机号');
					uni.login({
						provider: 'weixin',
						success: function(loginRes) {
							let code = loginRes.code;
							let data = {
								code: code
							};
							_this.$Request.getT("/app/Login/wxLogin", data).then(res => {
								if (res.code === 0) {
									_this.setPhoneByInsert(e.detail.encryptedData, e.detail.iv, res
										.data.session_key);
								}
							});
						},
					});

				}
			},


			// 在线客服
			goChat() {
				let that = this
				if (that.SelKeFu === '1') {
					// #ifdef MP-WEIXIN
					try {
						wx.openCustomerServiceChat({
							extInfo: {
								url: that.$queue.getData('SelKeFuLink')
							},
							corpId: that.$queue.getData('SelKeFuAppId'),
							success(res) {},
							fail(res) {
								console.error(res)
							}
						})
					} catch (error) {
						console.error("catchcatch" + error)
						uni.showToast({
							title: '请更新至微信最新版本'
						});
					}
					// #endif
					// #ifndef MP-WEIXIN
					let url = that.$queue.getData('SelKeFuLink');
					if (url.indexOf('/pages/') !== -1 || url.indexOf('/my/') !== -1) {
						uni.navigateTo({
							url
						});
					} else {
						//#ifndef H5
						uni.navigateTo({
							url: '/pages/index/webView?url=' + url
						});
						//#endif
						//#ifdef H5
						window.location.href = url;
						//#endif
					}
					// #endif
				} else {
					let token = that.$queue.getData('token');
					if (token) {
						uni.navigateTo({
							url: '/my/setting/chat'
						});
					} else {
						that.goLoginInfo();
					}
				}
			},
			getChatList() {
				this.$Request.getMsg("/app/chat/selectChatConversationPage", {
					page: this.page,
					limit: this.limit
				}).then(res => {
					if (res.code == 0) {
						this.chatList = res.data.records
					}
				});
			},
			getMsgList() {
				this.$Request.getMsg("/app/message/selectMessageByUserIdLimit1").then(res => {
					if (res.code == 0) {
						this.msgList = res.data.list
					}
				});
			},
			goIM(e) {
				let userId = this.$queue.getData('userId');
				let byNickName = ''
				if (e.userId == userId) {
					byNickName = e.byUserName
				} else {
					byNickName = e.userName
				}

				if (e.userId == userId) {
					userId = e.byUserId
				} else {
					userId = e.userId
				}
				// uni.navigateTo({
				// 	url: '/pages/msg/im?chatConversationId='+e.chatConversationId+'&byUserId=' + userId
				// })
				let token = this.$queue.getData('token');
				if (token) {
					// #ifdef MP-WEIXIN
					if (uni.getStorageSync('sendMsg')) {
						wx.requestSubscribeMessage({
							tmplIds: this.arr,
							success(re) {
								if (datas.indexOf("accept") != -1) {
									console.log(re)
								}
							},
							fail: (res) => {
								console.log(res)
							}
						})
					}
					// #endif
					uni.navigateTo({
						url: '/pages/msg/chat?chatConversationId=' + e.chatConversationId + '&byUserId=' + userId +
							'&byNickName=' + byNickName
					})
				} else {
					this.goLoginInfo();
				}
			},
			//统一登录跳转
			goLoginInfo() {
				uni.navigateTo({
					url: '/pages/public/login'
				})
			},
			goMsg() {
				let token = this.$queue.getData('token');
				if (token) {
					// #ifdef MP-WEIXIN
					if (uni.getStorageSync('sendMsg')) {
						wx.requestSubscribeMessage({
							tmplIds: this.arr,
							success(re) {
								if (datas.indexOf("accept") != -1) {
									console.log(re)
								}
							},
							fail: (res) => {
								console.log(res)
							}
						})
					}
					// #endif
					uni.navigateTo({
						url: '/pages/msg/message'
					})
				} else {
					this.goLoginInfo();
				}
			}
		}
	}
</script>

<style scoped>
	page {
		background-color: #FFFFFF;
	}

	uni-button:after {
		border: none !important;
	}

	.bg {
		background-color: #FFFFFF;
	}

	.bgColorTop {
		width: 100%;
		background: #FFFFFF;
		position: relative;
		padding: 30rpx 0 10rpx;
	}

	.bgColorTop::before {
		content: '';
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(90deg, #FFFFFF 0%, #FFE8F3 42%, #FFF7FB 96%);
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
		background: linear-gradient(to bottom, transparent, #FFFFFF);
		/* 垂直渐变，结束颜色为透明 */
		z-index: 2;
		/* 确保在水平渐变之上 */
	}
</style>