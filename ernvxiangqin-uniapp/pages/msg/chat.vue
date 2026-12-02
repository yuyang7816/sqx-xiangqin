<template>
	<view>
		<!-- #ifdef H5 -->
		<view class="margin-lr   " style="position: fixed;top: 90rpx;left: 0; right: 0;z-index: 9;">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<view class="margin-sm  " style="position: fixed;top: 0rpx;left: 0; right: 0;z-index: 9;">
			<!-- #endif -->
				<view class="userbox" @click="goNav('/pages/index/detail?byUserId='+formData.userId)"
					v-if="formData&&formData.userImg">
					<image :src="formData.userImg?formData.userImg:'../../static/logo.png'" mode="aspectFill"
						style="width: 160rpx;height: 160rpx;border-radius: 30rpx;"></image>
					<view class="margin-left-sm">
						<view class="flex align-center">
							<view class="yhm">{{formData.realName?formData.realName:''}}</view>
							<image class="rzicon" src="/static/images/my/rzicon.png"></image>
						</view>
						<view class="flex align-center margin-tb-xs">
							<view class="sexicon" v-if="formData.sex==1">
								<u-icon name="man" color="#FFFFFF"></u-icon>
								{{formData.age}}岁
							</view>
							<view class="sexicons" v-if="formData.sex==2">
								<u-icon name="woman" color="#FFFFFF"></u-icon>
								{{formData.age}}岁
							</view>
							<view class="labe">{{formData.education}}</view>
							<view class="labe" v-if="formData.marriageStatus==1">未婚</view>
							<view class="labe" v-if="formData.marriageStatus==2">离异</view>
							<view class="labe" v-if="formData.marriageStatus==3">丧偶</view>
							<view class="labe">{{formData.userHeight}}CM</view>
						</view>
						<view style="font-size: 26rpx;color: #999999;">
							{{formData.locationCity=='市辖区'?formData.locationProvince:formData.locationCity}}/{{formData.locationCounty}}
						</view>
					</view>
				</view>

				<view class="padding-sm" style="background: #FFFFFF;border-radius: 24rpx;">
					<view class="text-sm " style="color: #999999;">
						{{liaotian}}<text style="color: #FE6D88;" @click="goTousu()">{{tousu}}</text>
					</view>
				</view>
			</view>
			<view style="width: 100%;padding-bottom: 220rpx;padding-top: 400rpx;" @touchstart="hideDrawer">
				<view style="display: flex;flex-direction: column;" v-for="(item,index) in ListItem">
					<view style="margin-top: 15rpx;width: 100%;text-align: center;font-size: 26rpx;color: #999999;"
						v-if="item.createTime">
						{{item.createTime}}
					</view>
					<view v-if="item.userId && userId != item.userId" style="width: 83%;margin-right: 15%;">
						<view class="chat-listitem" style="float: left;margin-left: 10rpx;">
							<view>
								<image @tap="goGuanZhu(item)" :src="item.avatar ? item.avatar : '/static/logo.png'"
									class="chat-listitem-image"></image>
							</view>
							<view v-if="item.content && item.messageType === 1" @longpress="copy(item.content)"
								class="chat-listitem-text1" style="margin-left: 20rpx;">{{item.content}}</view>
							<image @tap="viewImg(item.content)" v-if="item.content && item.messageType === 2"
								:src="item.content" style="height: 200rpx;width: 200rpx;margin-left: 20rpx;">
							</image>
							<view class="chat-listitem-text1" style="background: transparent;padding: 0;"
								v-if="item.content && item.messageType === 4">
								<image @tap="viewImg(item.content)"
									:src="'https://pw.xianmxkj.com/emoji/' +item.content"
									style="height: 80rpx;width: 80rpx;margin-left: 20rpx;"></image>
							</view>


							<view v-if="item.content && item.messageType === 3" class="chat-listitem-text1 bubble voice"
								:class="playMsgid == index?'play':''"
								style="margin-left: 20rpx;display: flex;align-items: center;"
								@tap="playVoice(item.content,index)">
								<image v-if="playMsgid != index" src="../../static/pw/laba.png"
									style="width: 35upx;height: 40upx;margin-right: 10rpx;"></image>
								<image v-if="playMsgid == index" src="../../static/pw/labagif.gif"
									style="width: 35upx;height: 40upx;margin-right: 10rpx;"></image>

								<view class="length">{{item.voiceLength ? item.voiceLength : 0}}</view>
							</view>


						</view>
					</view>

					<view v-if="item.userId && userId == item.userId" style="width: 83%;margin-left: 15%;">
						<view class="chat-listitem" style="float: right;">
							<view v-if="item.content && item.messageType === 1" @longpress="copy(item.content)"
								class="chat-listitem-text" style="margin-right: 20rpx;">{{item.content}}</view>
							<image @tap="viewImg(item.content)" v-if="item.content && item.messageType === 2"
								:src="item.content" style="height: 200rpx;width: 200rpx;margin-right: 20rpx;">
							</image>
							<view class="chat-listitem-text" style="background: transparent;padding: 0;"
								v-if="item.content && item.messageType === 4">
								<image @tap="viewImg(item.content)"
									:src="'https://pw.xianmxkj.com/emoji/' +item.content"
									style="height: 80rpx;width: 80rpx;margin-right: 20rpx;">
								</image>
							</view>

							<view v-if="item.content && item.messageType === 3" class="chat-listitem-text bubble voice"
								:class="playMsgid == index?'play':''"
								style="margin-right: 20rpx;display: flex;align-items: center;"
								@tap="playVoice(item.content,index)">
								<view class="length">{{item.voiceLength ? item.voiceLength : 0}}</view>
								<image v-if="playMsgid != index" src="../../static/pw/labaleft.png"
									style="width: 35upx;height: 40upx;margin-left: 10rpx;"></image>
								<image v-if="playMsgid == index" src="../../static/pw/labaleft.png"
									style="width: 35upx;height: 40upx;margin-left: 10rpx;"></image>

							</view>
							<view>
								<image :src="imageUrl" class="chat-listitem-image"></image>
							</view>
						</view>
					</view>
				</view>
			</view>


			<!-- 抽屉栏 -->
			<view class="popup-layer" :class="popupLayerClass" @touchmove.stop.prevent="discard">
				<!-- 表情 -->
				<swiper class="emoji-swiper" indicator-active-color="#cccccc" :class="{hidden:hideEmoji}"
					indicator-dots="true" duration="150">
					<swiper-item v-for="(page1,pid) in emojiList" :key="pid">
						<view v-for="(em,eid) in page1" :key="eid" @tap="setChatSave(4,em.url)">
							<image mode="widthFix" :src="'https://pw.xianmxkj.com/emoji/'+em.url"></image>
						</view>
					</swiper-item>
				</swiper>
				<!-- 更多功能 相册-拍照-红包 -->
				<view class="more-layer" :class="{hidden:hideMore}">
					<view class="list">
						<!-- 上传图片 -->
						<view>
							<view class="box" @click="chooseImage(['album'])">
								<view class="icon tupian2" style="color: #000000;"></view>
							</view>
							<view style="width: 100%;text-align: center;color: #000000;">上传图片</view>
						</view>
						<!-- 常用语 -->
						<view>
							<view class="box" @tap="showChangYongSelect">
								<view class="icon jianpan" style="color: #000000;"></view>
							</view>
							<view style="width: 100%;text-align: center;color: #000000;">常用语句</view>
						</view>
						<!-- 添加常用语或自动回复内容 -->
						<view>
							<view class="box" @tap="goAdd">
								<view class="icon add" style="color: #000000;"></view>
							</view>
							<view style="width: 100%;text-align: center;color: #000000;">添加语句</view>
						</view>
						<view>
							<view class="box" @tap="goHistory">
								<view class="icon chehui" style="color: #000000;"></view>
							</view>
							<view style="width: 100%;text-align: center;color: #000000;">聊天记录</view>
						</view>

					</view>
				</view>
			</view>
			<!-- 底部输入栏 -->
			<view class="input-box" :class="popupLayerClass" @touchmove.stop.prevent="discard">
				<view class="flex">
					<view class="textbox" :style="isVoice ? 'width:100%' : ''">
						<view class="voice-mode" :class="[isVoice?'':'hidden',recording?'recording':'']"
							@touchstart="voiceBegin" @touchmove.stop.prevent="voiceIng" @touchend="voiceEnd"
							@touchcancel="voiceCancel">{{voiceTis}}</view>
						<view class="text-mode" :class="isVoice?'hidden':''">
							<view class="box">
								<input style="color: #000;width: 100%;" auto-height="true" @confirm='setChatSave(1)'
									v-model="content" @focus="textareaFocus" placeholder="请输入消息..."
									placeholderStyle="fontSize:24rpx" />
							</view>

						</view>
					</view>
					<view class="send" :class="isVoice?'hidden':''" @tap='setChatSave(1)'>
						<view class="btn">发送</view>
					</view>
				</view>
				<view class="action flex justify-between align-center">
					<!-- H5下不能录音，输入栏布局改动一下 -->
					<!-- #ifndef H5 -->
					<view class="voice">
						<view class="icon" :class="isVoice?'jianpan':'yuyin'" @tap="switchVoice"></view>
					</view>
					<!-- #endif -->
					<view class="em" @tap="chooseEmoji">
						<view class="icon biaoqing"></view>
					</view>

					<view class="more" @tap="showMore">
						<view class="icon add"></view>
					</view>

				</view>
			</view>
			<!-- 输入框下面的标签 -->

			<!-- 录音UI效果 -->
			<view class="record" :class="recording?'':'hidden'">
				<view class="ing" :class="willStop?'hidden':''">
					<view class="icon luyin2"></view>
				</view>
				<view class="cancel" :class="willStop?'':'hidden'">
					<view class="icon chehui"></view>
				</view>
				<view class="tis" :class="willStop?'change':''">{{recordTis}}</view>
			</view>


			<u-select v-model="showChangYong" title="常用词语" mode="single-column" :list="changYongList"
				@confirm="selConfirm">
			</u-select>
			<!-- modal弹窗 -->
			<u-modal v-model="meShowModel" :content="meContent" :title="meTitle" :show-cancel-button='meShowCancel'
				@cancel="meHandleClose" @confirm="meHandleBtn" :confirm-text='meConfirmText'
				:cancel-text='meCancelText'></u-modal>
		</view>
</template>

<script>
	const RECONNECT_INTERVAL = 3000; // 延迟3秒后进行重连
	const HEARTBEAT_INTERVAL = 20000; // 每20秒发送一次心跳消息
	import configdata from '../../common/config.js';
	export default {
		data() {
			return {
				//弹窗
				meShowModel: false, //是否显示弹框
				meShowCancel: true, //是否显示取消按钮
				meTitle: '提示', //弹框标题
				meContent: '', //弹框内容
				meConfirmText: '确认', //确认按钮的文字
				meCancelText: '取消', //关闭按钮的文字
				meIndex: '', //弹窗的key
				money: 0,
				currentPageindex: 0,
				categoryHeight: '300rpx',
				recordLength: 0,
				initPoint: {
					identifier: 0,
					Y: 0
				},
				showChangYong: false,
				changYongList: [],
				//播放语音相关参数
				AUDIO: uni.createInnerAudioContext(),
				playMsgid: null,
				VoiceTimer: null,


				//文字消息
				textMsg: '',
				//消息列表
				isHistoryLoading: false,
				scrollAnimation: false,
				scrollTop: 0,
				scrollToView: '',
				msgList: [],
				msgImgList: [],
				myuid: 0,

				//录音相关参数
				// #ifndef H5
				//H5不能录音
				RECORDER: uni.getRecorderManager(),
				// #endif
				isVoice: false,
				voiceTis: '按住 说话',
				recordTis: "手指上滑 取消发送",
				recording: false,
				willStop: false,
				initPoint: {
					identifier: 0,
					Y: 0
				},
				recordTimer: null,
				recordLength: 0,

				//播放语音相关参数
				AUDIO: uni.createInnerAudioContext(),
				playMsgid: null,
				VoiceTimer: null,
				// 抽屉参数
				popupLayerClass: '',
				// more参数
				hideMore: true,
				//表情定义
				hideEmoji: true,
				emojiList: [],
				msg: false,
				type4: [],
				listRight: {
					chat: {
						userHead: ""
					},
					content: "",
					messageType: 1,
					type: 1
				},
				content: '',
				chatId: '',
				type: 1,
				ListItem: [],
				index: 0,
				page: 1,
				size: 100,
				byUserId: 0,
				imageUrl: '/static/logo.png',
				chatConversationId: 0,
				userId: 0,
				byNickName: '',
				countDown: '',


				tousu: '投诉举报',
				liaotian: '严禁诱导私下交易，非平台内交易均有诈骗风险，请勿相信！ 若对方要求添加微信、QQ、电话或涉黄等行为，请立即举报！ 平台已建立“天网中心”，如发布违规内容将自动屏蔽并受到警告封号处理！若有发现违规者，请及时联系客服或',
				contentt: '',
				isOpen: false,
				formData: {}
			};
		},
		onUnload() {
			uni.closeSocket()
			clearInterval(this.socketTimer)
			this.socketTimer = null
			this.isOpen = false
			uni.hideLoading()
		},
		onLoad(d) {
			this.emojiNumber = uni.getStorageSync('emojiNumber')
			if (Number(this.emojiNumber) > 0) {
				this.setEmojiList()
			}
			this.userId = this.$queue.getData('userId');
			this.connect();

			this.byNickName = d.byNickName;
			this.byUserId = d.byUserId;
			if (this.byUserId) {
				this.getInfo()
			}
			this.getUserInfo();
			if (d.chatConversationId) {
				this.chatConversationId = d.chatConversationId;
				this.getTimeOrListItem1();
			} else {
				this.insertChat();
			}
			if (this.byNickName) {
				uni.setNavigationBarTitle({
					title: this.byNickName
				})
			}
			let image_url = this.$queue.getData('avatar');
			if (image_url && image_url !== 'undefined') {
				this.imageUrl = image_url;
			} else {
				this.imageUrl = '/static/logo.png';
			}

			//语音自然播放结束
			this.AUDIO.onEnded((res) => {
				this.playMsgid = null;
			});
			// #ifndef H5
			//录音开始事件
			this.RECORDER.onStart((e) => {
				this.recordBegin(e);
			})
			//录音结束事件
			this.RECORDER.onStop((e) => {
				this.recordEnd(e);
			})
			// #endif
		},
		onShow() {
			// this.getChangYong();
			if (this.isOpen == false) {
				this.connect();
			}
			//投诉配置
			this.$Request.getT('/app/common/type/615').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.tousu = res.data.value
					}
				}
			});
			//聊天配置
			this.$Request.getT('/app/common/type/614').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.liaotian = res.data.value
					}
				}
			});
		},
		onBackPress() {
			this.AUDIO.stop();
			this.playMsgid = null;
		},
		onHide() {
			this.AUDIO.stop();
			this.playMsgid = null;

		},
		methods: {
			// 获取资料信息
			getInfo() {
				this.$Request.get("/app/userData/getUserDataInfo?byUserId=" + this.userId + '&userId=' + this.byUserId)
					.then(res => {
						if (res.code == 0) {
							this.formData = res.data
							if (this.formData.userImg) {
								let userImg = this.formData.userImg.split(',')
								this.formData.userImg = userImg[0]
							}
							this.$forceUpdate()
							// isLike 是否已喜欢 0否 1是
							// isGetPhone 是否已获取了电话号码 0否 1是
						} else {
							this.formData = {}
						}
						uni.hideLoading()
					});
			},
			//设置表情
			setEmojiList() {
				let emojiLists = []
				let emojiList = []
				for (let i = 1; i < this.emojiNumber; i++) {
					let data = {}
					data.url = i + '.gif';
					data.alt = '[表情' + i + ']';
					emojiList.push(data)
					if (emojiList.length == 24) {
						emojiLists.push(emojiList)
						emojiList = []
					}
				}
				this.emojiList = emojiLists
			},
			//确认
			meHandleBtn() {
				let that = this
				if (this.meIndex == 'm1') {
					uni.navigateBack();
				}
				if (this.meIndex == 'm2') {
					uni.setClipboardData({
						data: that.contentt,
						success: r => {
							this.$queue.showToast('复制成功');
						}
					});
				}
			},
			//取消
			meHandleClose() {
				let that = this
				if (this.meIndex == 'm1') {

				}
			},
			getUserInfo() {
				this.$Request.getT("/app/user/selectUserByUserId?userId=" + this.byUserId).then(res => {
					if (res.code == 0) {
						if (res.data.status && res.data.status == 2) {
							this.meShowModel = true
							this.meTitle = '提示'
							this.meContent = '该用户违反平台规则已被封号，请勿转账，谨防被骗！'
							this.meIndex = 'm1'
							this.meShowCancel = false
						} else {
							if (res.data.risk && res.data.risk == 1) {
								this.meShowModel = true
								this.meTitle = '提示'
								this.meContent = '该账号是风险账号，请勿转账，谨防被骗！'
								this.meIndex = 'm0'
								this.meShowCancel = false
							}
						}

					}
				});
			},

			goNav(e) {
				uni.navigateTo({
					url: e
				})
			},
			//送礼物
			showGift() {
				this.show = !this.show
			},
			// 去投诉
			goTousu() {
				uni.navigateTo({
					url: '/my/order/complain?byUserId=' + this.byUserId
				})
			},
			showChangYongSelect() {
				this.showMore();
				this.showChangYong = !this.showChangYong;
			},
			selConfirm(e) {
				this.content = e[0].label;
				this.setChatSave(1);
			},
			getChangYong() {
				this.$Request.getT('/app/message/selectMessageByUserId?page=1&limit=100&state=20')
					.then(res => {
						if (res.code == 0) {
							this.changYongList = [];
							res.data.list.forEach(d => {
								let data = {
									label: d.content,
									value: d.id
								}
								this.changYongList.push(data);
							});
						}
					});
			},
			goGuanZhu(item) {
				this.hideDrawer();
				//去关注页面
				uni.navigateTo({
					url: '/my/gird/guanzhuDetail?userId=' + item.userId
				});

			},
			//添加常用语/自动回复
			goAdd() {
				this.showMore();
				uni.navigateTo({
					url: '/pages/msg/addmsg'
				});
			},
			goHistory() {
				this.showMore();
				uni.navigateTo({
					url: '/pages/msg/chathistory?chatConversationId=' + this.chatConversationId
				});
			},
			insertChat() {
				let userId = this.$queue.getData('userId');
				let data = {
					focusedUserId: this.byUserId,
					userId: userId
				}
				this.$Request.postJson('/appChat/insertChatConversation', data).then(res => {
					if (res.code == 0 && res.data) {
						this.chatConversationId = res.data.chatConversationId;
						this.getTimeOrListItem1();
					}
				});
			},
			//更多功能(点击+弹出)
			showMore() {
				this.isVoice = false;
				this.hideEmoji = true;
				if (this.hideMore) {
					this.hideMore = false;
					this.openDrawer();
				} else {
					this.hideDrawer();
				}
			},
			// 打开抽屉
			openDrawer() {
				this.popupLayerClass = 'showLayer';
			},
			// 隐藏抽屉
			hideDrawer() {
				this.popupLayerClass = '';
				setTimeout(() => {
					this.hideMore = true;
					this.hideEmoji = true;
				}, 150);
			},
			// 选择表情
			chooseEmoji() {
				this.hideMore = true;
				if (this.hideEmoji) {
					this.hideEmoji = false;
					this.openDrawer();
				} else {
					this.hideDrawer();
				}
			},
			//添加表情
			addEmoji(em) {
				this.textMsg += em.alt;
			},
			//获取焦点，如果不是选表情ing,则关闭抽屉
			textareaFocus() {
				if (this.popupLayerClass == 'showLayer' && this.hideMore == false) {
					this.hideDrawer();
				}
			},
			//替换表情符号为图片
			replaceEmoji(str) {
				let replacedStr = str.replace(/\[([^(\]|\[)]*)\]/g, (item, index) => {
					console.log("item: " + item);
					for (let i = 0; i < this.emojiList.length; i++) {
						let row = this.emojiList[i];
						for (let j = 0; j < row.length; j++) {
							let EM = row[j];
							if (EM.alt == item) {
								//在线表情路径，图文混排必须使用网络路径，请上传一份表情到你的服务器后再替换此路径 
								//比如你上传服务器后，你的100.gif路径为https://www.xxx.com/emoji/100.gif 则替换onlinePath填写为https://www.xxx.com/emoji/
								let onlinePath = 'https://xxpw.xianmxkj.com/emoji/'
								let imgstr = '<img src="' + onlinePath + this.onlineEmoji[EM.url] + '">';
								console.log("imgstr: " + imgstr);
								return imgstr;
							}
						}
					}
				});
				return '<div style="display: flex;align-items: center;word-wrap:break-word;">' + replacedStr + '</div>';
			},
			// 播放语音
			playVoice(msg, index) {
				this.playMsgid = index;
				this.AUDIO.src = msg;
				this.$nextTick(function() {
					this.AUDIO.play();
				});
			},
			// 录音开始
			voiceBegin(e) {
				if (e.touches.length > 1) {
					return;
				}
				this.initPoint.Y = e.touches[0].clientY;
				this.initPoint.identifier = e.touches[0].identifier;
				this.RECORDER.start({
					format: "mp3"
				}); //录音开始,
			},
			//录音开始UI效果
			recordBegin(e) {
				this.recording = true;
				this.voiceTis = '松开 结束';
				this.recordLength = 0;
				this.recordTimer = setInterval(() => {
					this.recordLength++;
				}, 1000)
			},
			// 录音被打断
			voiceCancel() {
				this.recording = false;
				this.voiceTis = '按住 说话';
				this.recordTis = '手指上滑 取消发送'
				this.willStop = true; //不发送录音
				this.RECORDER.stop(); //录音结束
			},
			// 录音中(判断是否触发上滑取消发送)
			voiceIng(e) {
				if (!this.recording) {
					return;
				}
				let touche = e.touches[0];
				//上滑一个导航栏的高度触发上滑取消发送
				if (this.initPoint.Y - touche.clientY >= uni.upx2px(100)) {
					this.willStop = true;
					this.recordTis = '松开手指 取消发送'
				} else {
					this.willStop = false;
					this.recordTis = '手指上滑 取消发送'
				}
			},
			// 结束录音
			voiceEnd(e) {
				if (!this.recording) {
					return;
				}
				this.recording = false;
				this.voiceTis = '按住 说话';
				this.recordTis = '手指上滑 取消发送'
				this.RECORDER.stop(); //录音结束
			},
			//录音结束(回调文件)
			recordEnd(e) {
				clearInterval(this.recordTimer);
				if (!this.willStop) {
					this.$queue.showLoading('发送中...')
					console.log("e: " + JSON.stringify(e));
					let msg = {
						length: 0,
						url: e.tempFilePath
					}
					let min = parseInt(this.recordLength / 60);
					let sec = this.recordLength % 60;
					min = min < 10 ? '0' + min : min;
					sec = sec < 10 ? '0' + sec : sec;
					msg.length = min + ':' + sec;
					console.log('msg.length___:' + msg.length)
					uni.uploadFile({ // 上传接口
						url: this.config("APIHOST1") + '/alioss/upload', //真实的接口地址
						filePath: e.tempFilePath,
						name: 'file',
						success: (uploadFileRes) => {
							uni.hideLoading();
							this.content = JSON.parse(uploadFileRes.data).data;
							console.log("语音：" + this.content)
							this.setChatSave(3, msg.length);
							uni.hideLoading();
						}
					});
				} else {
					console.log('取消发送录音');
				}
				this.willStop = false;
			},
			// 切换语音/文字输入
			switchVoice() {
				this.hideDrawer();
				this.isVoice = this.isVoice ? false : true;
			},
			copy(content) {
				this.meShowModel = true
				this.meTitle = '温馨提示'
				this.meContent = '确认要复制此文字吗？'
				this.meIndex = 'm2'
				this.meShowCancel = true
				this.contentt = content
			},
			h5Copy(content) {
				if (!document.queryCommandSupported('copy')) {
					// 不支持
					return false
				}
				let textarea = document.createElement("textarea")
				textarea.value = content
				textarea.readOnly = "readOnly"
				document.body.appendChild(textarea)
				textarea.select() // 选择对象
				textarea.setSelectionRange(0, content.length) //核心
				let result = document.execCommand("copy") // 执行浏览器复制命令
				textarea.remove()
				return result
			},
			getDateDiff(data) {
				// 传进来的data必须是日期格式，不能是时间戳
				//var str = data;
				//将字符串转换成时间格式
				var timePublish = new Date(data);
				var timeNow = new Date();
				var minute = 1000 * 60;
				var hour = minute * 60;
				var day = hour * 24;
				var month = day * 30;
				var result = "2";

				var diffValue = timeNow - timePublish;
				var diffMonth = diffValue / month;
				var diffWeek = diffValue / (7 * day);
				var diffDay = diffValue / day;
				var diffHour = diffValue / hour;
				var diffMinute = diffValue / minute;


				if (diffMonth > 3) {
					result = timePublish.getFullYear() + "-";
					result += timePublish.getMonth() + "-";
					result += timePublish.getDate();
				} else if (diffMonth > 1) { //月
					result = data.substring(0, 10);
				} else if (diffWeek > 1) { //周
					result = data.substring(0, 10);
				} else if (diffDay > 1) { //天
					result = data.substring(0, 10);
				} else if (diffHour > 1) { //小时
					result = parseInt(diffHour) + "小时前";
				} else if (diffMinute > 1) { //分钟
					result = parseInt(diffMinute) + "分钟前";
				} else {
					result = "刚刚";
				}
				return result;
			},
			// 发送心跳包
			startHeartbeat() {
				// HeartBeat 这里是和后端约定好的值，我们发送给后端，后端再把这个值返给我们
				// 目的就是让后端知道我们一直在
				const heartbeatMsg = 'HeartBeat';
				const sendHeartbeat = () => {
					if (this.isOpen) {
						console.log('发送HeartBeat')
						uni.sendSocketMessage({
							data: heartbeatMsg,
						}).catch(error => {
							console.log('发送心跳消息失败:', error);
							//发送消息失败则进行重新链接
							this.connect()
						});
					}
				};
				this.socketTimer = setInterval(sendHeartbeat, HEARTBEAT_INTERVAL);
			},
			// 开始重连
			reconnect() {
				if (!this.isOpen) {
					clearTimeout(this.socketTimer);
					this.socketTimer = setTimeout(() => {
						console.log('开始重连...');
						this.connect();
					}, RECONNECT_INTERVAL);
				}
			},
			connect() {
				let userId = this.$queue.getData('userId');
				let that = this
				uni.showLoading({
					title: '连接中...'
				})
				uni.connectSocket({
					// url: 'wss://h5.youxb.icu/wss/sqx_fast/chatSocket/' + userId,
					url: this.config("WSHOST1") + userId,
					// url: 'ws://192.168.1.17:8893/sqx_fast/chatSocket/' + userId,
					data() {
						return {
							msg: 'Hello'
						}
					},
					header: {
						'content-type': 'application/json'
					},
					method: 'GET',
					success(res) {
						// 这里是接口调用成功的回调，不是连接成功的回调，请注意
					},
					fail(err) {
						// 这里是接口调用失败的回调，不是连接失败的回调，请注意
					}
				})
				uni.onSocketOpen((res) => {
					uni.hideLoading()
					that.isOpen = true;
					that.startHeartbeat()
				})
				uni.onSocketError((err) => {
					uni.hideLoading()
					//如果连接异常那么把状态设置为false
					that.isOpen = false;
					//并尝试进行重连
					that.reconnect();
				})
				uni.onSocketMessage((res) => {
					if (res.data == 'HeartBeat') { //如果是心跳回推则不进行处理
						return
					}
					let resData = JSON.parse(res.data);
					console.log('onMessage', resData.messageType)
					if (resData && resData.messageType == 10) {
						that.meShowModel = true
						that.meTitle = '提示'
						that.meContent = resData.content
						that.meIndex = 'm1'
						that.meShowCancel = false

					} else {
						this.getTimeOrListItem1();
						console.log('onMessage', resData)
					}

				})
				uni.onSocketClose((res) => {
					uni.hideLoading()
					that.isOpen = false;
					//链接关闭的时候也尝试进行重连
					// that.reconnect();
				})
			},
			close() {
				uni.closeSocket()
			},
			getTimeOrListItem1() {
				let userId = this.$queue.getData('userId')
				this.$Request.getT('/app/chat/selectChatContent?page=' + this.page + '&limit=' + this.size +
					'&chatConversationId=' + this.chatConversationId + '&userId=' + userId).then(
					res => {
						this.ListItem = [];
						if (res.data && res.data.records) {
							var time = '';
							res.data.records.forEach(d => {
								d.createTime = this.getDateDiff(d.createTime);
								if (d.createTime === time) {
									d.createTime = '';
								} else {
									time = d.createTime;
								}

								if (d.type === 4) {
									let data = d.content.split(',');
									d.content = data;
								}
								if (d.type === 3) {
									let data = d.content.split(',');
									d.content = data;
								}
								this.ListItem.push(d);
							});
							this.ListItem.reverse();
							setTimeout(() => {
								uni.pageScrollTo({
									scrollTop: 99999,
									duration: 0
								});
							}, 50);
						}
						uni.hideLoading();
					});
			},
			setChatSave(type, url) {
				//type:1文字 2图片
				if (type === 1 && this.content == '') {
					this.$queue.showToast('请输入聊天内容');
					return;
				}
				if (this.$queue.getChatSearchKeys(this.content)) {
					uni.showToast({
						title: "输入内容带有非法关键字请重新输入",
						mask: false,
						duration: 1500,
						icon: "none"
					});

					this.$Request.postT('/app/risk/insertRisk?riskType=5&content=' + this.content).then(res => {

					})
					return;
				}
				// if (type === 1 && this.$queue.getChatSearchKeys(this.content) != -1) {
				// 	uni.showToast({
				// 		title: "输入内容带有非法关键字请重新输入",
				// 		mask: false,
				// 		duration: 1500,
				// 		icon: "none"
				// 	});
				// 	return;
				// }

				let userId = this.$queue.getData('userId');
				if (type === 4) {
					this.content = url;
				}
				let data = {};
				if (type == 3) {
					data = {
						userId: this.byUserId,
						content: this.content,
						voiceLength: url,
						messageType: type,
						chatConversationId: this.chatConversationId
					}
				} else {
					data = {
						userId: this.byUserId,
						content: this.content,
						messageType: type,
						chatConversationId: this.chatConversationId
					}
				}

				data = JSON.stringify(data);
				let that = this;
				uni.sendSocketMessage({
					data: data,
					success(res) {
						let image_url = that.$queue.getData('image_url');
						if (!image_url) {
							image_url = '/static/logo.png';
						}
						let data = {
							chat: {
								userHead: image_url
							},
							content: that.content,
							type: type,
							sendType: 1
						}
						that.ListItem.push(data);
						setTimeout(() => {
							that.getTimeOrListItem1();
						}, 50);
						console.log(that.content);
					},
					fail(err) {
						console.log(err);
					}
				})

				this.content = '';
			},
			//发送图片
			chooseImage(sourceType) {

				uni.chooseImage({
					count: 1,
					sourceType: ['album'],
					success: res => {
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							this.$queue.showLoading("上传中...");
							uni.uploadFile({ // 上传接口
								url: this.config("APIHOST1") + '/alioss/upload', //真实的接口地址
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									this.content = JSON.parse(uploadFileRes.data).data;
									this.setChatSave(2);
									uni.hideLoading();
								}
							});
						}
					}
				})
			},
			config: function(name) {
				var info = null;
				if (name) {
					var name2 = name.split("."); //字符分割
					if (name2.length > 1) {
						info = configdata[name2[0]][name2[1]] || null;
					} else {
						info = configdata[name] || null;
					}
					if (info == null) {
						let web_config = cache.get("web_config");
						if (web_config) {
							if (name2.length > 1) {
								info = web_config[name2[0]][name2[1]] || null;
							} else {
								info = web_config[name] || null;
							}
						}
					}
				}
				return info;
			},
			//查看大图
			viewImg(item) {
				let imgsArray = [];
				imgsArray[0] = item;
				uni.previewImage({
					current: 0,
					urls: imgsArray
				});
			},
		},
	};
</script>

<style lang="scss">
	@import "../msg/css/style.scss";

	page {
		background: #F5F5F5;
		color: #FFFFFF;
	}

	.chat-listitem {
		display: flex;
		margin-top: 20rpx;
		padding: 10rpx;
	}

	.chat-listitem-text {
		color: #333333;
		margin-top: 6rpx;
		width: fit-content;
		padding: 15rpx;
		font-size: 30rpx;
		height: max-content;
		word-wrap: break-word;
		word-break: break-all;
		background: #FFFFFF;
		border-radius: 30rpx 30rpx 0 30rpx;
	}

	.chat-listitem-text1 {
		color: #FFFFFF;
		margin-top: 6rpx;
		width: fit-content;
		padding: 15rpx;
		font-size: 30rpx;
		height: max-content;
		word-wrap: break-word;
		word-break: break-all;
		background: #FE6D70;
		border-radius: 30rpx 30rpx 30rpx 0rpx;
	}

	.chat-listitem-image-type4 {
		color: #000000;
		background: #FFFFFF;
		width: fit-content;
		font-size: 30rpx;
		height: max-content;
		word-wrap: break-word;
		word-break: break-all;
		border-top-left-radius: 20rpx;
		border-top-right-radius: 20rpx;
	}

	.chat-listitem-image {
		margin-top: 5rpx;
		width: 75rpx;
		height: 75rpx;
		border-radius: 5rpx;
	}

	.save {
		width: 130rpx;
		text-align: center;
		border-radius: 10rpx;
		height: 70rpx;
		background: #FFFFFF;
		margin: 5rpx 10rpx 0;
		line-height: 70rpx;
	}


	.userbox {
		background: #FFFFFF;
		padding: 30rpx;
		display: flex;
		align-items: center;
		border-radius: 24rpx;
		margin-bottom: 20rpx;

		.yhm {
			font-family: PingFang SC;
			font-weight: 800;
			font-size: 34rpx;
			color: #333333;
			margin-right: 10rpx;
		}

		.rzicon {
			width: 40rpx;
			height: 40rpx;
		}

		.sexicon {
			background: #38CAFF;
			border-radius: 10rpx;
			font-size: 24rpx;
			font-family: PingFang SC;
			font-weight: 500;
			color: #FFFFFF;
			padding: 4rpx 10rpx;
			margin-right: 10rpx;
		}

		.sexicons {
			background: #edbef3;
			border-radius: 10rpx;
			font-size: 24rpx;
			font-family: PingFang SC;
			font-weight: 500;
			color: #FFFFFF;
			padding: 4rpx 10rpx;
			margin-right: 10rpx;
		}

		.labe {
			background: #F2F2F2;
			border-radius: 10rpx;
			font-size: 24rpx;
			font-family: PingFang SC;
			font-weight: 500;
			color: #999999;
			padding: 4rpx 10rpx;
			margin-right: 15rpx;
		}
	}
</style>