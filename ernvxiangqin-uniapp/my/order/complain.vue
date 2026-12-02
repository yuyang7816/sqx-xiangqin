<template>
	<view class="page">
		<view class="feedback-title">
			<text>投诉内容</text>
		</view>
		<view class="feedback-body">
			<textarea placeholder="请输入投诉内容..." v-model="sendDate.content" class="feedback-textare" />
		</view>

		<view class="feedback-title">
			<text>投诉图片</text>
		</view>

		<!-- <shmily-drag-image :list.sync="imageList" :number="6"></shmily-drag-image> -->
		<view class="margin-tb-sm">
			<view class="flex flex-wrap justify-between padding-lr">
				<view v-for="(item,index) in imageList" :key="index" class="flex align-center justify-center radius"
					style="background: #F5F5F5;width: 150rpx;height: 150rpx;margin-bottom: 12rpx;position: relative;">
					<image :src="item" style="width: 150rpx;height: 150rpx;border-radius: 8rpx;" mode="">
					</image>
					<view style="position: absolute;top: -10rpx;right: -10rpx;">
						<u-icon @click="dleteImg(index)" name="close-circle" color="red" size="20"></u-icon>
					</view>
				</view>
				<view @click="uploudImg(2)" v-if="imageList.length<6" class="flex align-center justify-center radius"
					style="background: #F5F5F5;width: 150rpx;height: 150rpx;margin-bottom: 12rpx;">
					<view class="text-center">
						<image src="../static/photo.png" style="width: 54rpx;height: 47rpx;"></image>
						<view style="font-size: 24rpx;color: #333333;">添加图片</view>
					</view>
				</view>
				<view class="flex align-center justify-center" style="background: #F5F5F5;width: 150rpx;height: 0rpx;">
				</view>
				<view class="flex align-center justify-center" style="background: #F5F5F5;width: 150rpx;height: 0rpx;">
				</view>

			</view>
		</view>

		<button class="feedback-submit" @tap="send">提交投诉</button>
		<!-- modal弹窗 -->
		<u-modal v-model="meShowModel" :content="meContent" :title="meTitle" :show-cancel-button='meShowCancel'
			@cancel="meHandleClose" @confirm="meHandleBtn" :confirm-text='meConfirmText'
			:cancel-text='meCancelText'></u-modal>
	</view>
</template>

<script>
	import shmilyDragImage from '../components/shmily-drag-image/shmily-drag-image.vue'
	export default {
		components: {
			shmilyDragImage
		},
		data() {
			return {
				meShowModel: false, //是否显示弹框
				meShowCancel: true, //是否显示取消按钮
				meTitle: '提示', //弹框标题
				meContent: '', //弹框内容
				meConfirmText: '确认', //确认按钮的文字
				meCancelText: '取消', //关闭按钮的文字
				meIndex: '', //弹窗的key
				msgContents: ['界面显示错乱', '启动缓慢，卡出翔了', 'UI无法直视，丑哭了', '偶发性崩溃'],
				stars: [1, 2, 3, 4, 5],
				imageList: [],
				byUserId: '',
				platform: 1,
				platformId: '',
				sendDate: {
					content: '',
					contact: ''
				}
			};
		},
		onLoad(e) {
			if (e.byUserId) {
				this.byUserId = e.byUserId;
			}
			if (e.platform) {
				this.platform = e.platform;
			}
			if (e.platformId) {
				this.platformId = e.platformId;
			}
		},
		methods: {
			//根据下标删除数组元素
			dleteImg(index) {
				this.imageList.splice(index, 1)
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
			send() {
				//发送反馈
				let images = '';
				let userId = this.$queue.getData('userId');
				if (!this.sendDate.content) {
					uni.showToast({
						icon: 'none',
						title: '请输入投诉内容'
					});
					return;
				}
				if (this.$queue.getChatSearchKeys(this.sendDate.content)) {
					uni.showToast({
						title: "输入内容带有非法关键字请重新输入",
						mask: false,
						duration: 1500,
						icon: "none"
					});
					this.$Request.postT('/app/risk/insertRisk?riskType=4&content=' + this.sendDate.content).then(res => {

					})
					return;
				}
				if (this.imageList.length == 0) {
					uni.hideLoading();
					this.$queue.showToast('请添加图片!');
					return;
				} else {
					for (var i = 0; i < this.imageList.length; i++) {
						if (i === 0) {
							images = this.imageList[i];
						} else {
							images = images + ',' + this.imageList[i];
						}
					}
				}
				this.$queue.showLoading('加载中...');
				this.$Request.postJson('/app/message/insertMessage', {
					content: this.sendDate.content,
					image: images,
					state: 3,
					platform: this.platform,
					userId: userId,
					byUserId: this.byUserId,
					platformId: this.platformId
				}).then(res => {
					if (res.code === 0) {
						this.$queue.showToast('投诉成功，等待平台处理！')
						setTimeout(function() {
							uni.navigateBack();
						}, 2000);
					} else {
						uni.hideLoading();
						this.meShowModel = true
						this.meTitle = '投诉失败'
						this.meContent = res.msg
						this.meIndex = 'm1'
					}
				});
			},
			//上传图片
			uploudImg() {
				let that = this
				// #ifdef APP
				// 在弹出选择弹框之前先判断一下是否获取了相册权限
				const sysInfo = uni.getSystemInfoSync()
				if (sysInfo.osName == 'ios') { //ios
				} else { //安卓
					var Manifest = plus.android.importClass("android.Manifest");
					var MainActivity = plus.android.runtimeMainActivity();
					let flag = MainActivity.checkSelfPermission(Manifest.permission
						.WRITE_EXTERNAL_STORAGE)
					// console.log(flag); // 查看是否拥有相机权限 -1/0
					if (flag == -1) { //没有授权
						that.isShowTipImg = true
						plus.android.requestPermissions([
							'android.permission.WRITE_EXTERNAL_STORAGE'
						], (success) => {
							that.isShowTipImg = false
						}, (err) => {
							that.isShowTipImg = false
						})
						return
					} else {
						that.isShowTipImg = false
					}

				}
				// #endif
				let count = 6 - that.imageList.length
				uni.chooseImage({
					count: count,
					// #ifdef APP
					sourceType: ['album'],
					// #endif
					// #ifndef APP
					sourceType: ['album', 'camera'],
					// #endif
					success: res => {
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							uni.showLoading({
								title: '上传中'
							});
							uni.uploadFile({ // 上传接口
								url: 'https://wap.dosuncoffee.com/sqx_fast/alioss/uploads',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									uni.hideLoading();
									let url = JSON.parse(uploadFileRes.data)
									if (url.code == 0) {
										that.imageList.push(url.data)
									} else {
										uni.showToast({
											title: url.msg,
											icon: 'none'
										})
									}

								}
							});
						}
					}
				})
			},
		}
	};
</script>

<style>
	@font-face {
		font-family: uniicons;
		font-weight: normal;
		font-style: normal;
		src: url('https://img-cdn-qiniu.dcloud.net.cn/fonts/uni.ttf') format('truetype');
	}

	page {
		background-color: #FFFFFF;
	}

	view {
		font-size: 28upx;
	}


	/*问题反馈*/
	.feedback-title {
		display: flex;
		flex-direction: row;
		justify-content: space-between;
		align-items: center;
		padding: 20upx;
		color: #8f8f94;
		font-size: 28upx;
	}

	.feedback-star-view.feedback-title {
		justify-content: flex-start;
		margin: 0;
	}

	.feedback-body {
		font-size: 32upx;
		padding: 16upx;
		margin: 16upx;
		border-radius: 16upx;
		background: #F5F5F5;

	}

	.feedback-textare {
		height: 200upx;
		font-size: 32upx;
		line-height: 50upx;
		width: 100%;
		box-sizing: border-box;
		padding: 0upx 10upx 0;
	}

	.feedback-input {
		font-size: 32upx;
		height: 60upx;
		padding: 15upx 20upx;
		line-height: 60upx;
	}


	.feedback-submit {
		background: #FF739F;
		box-shadow: 3rpx 6rpx 12rpx 0rpx #FFE8EF;
		color: #ffffff;
		margin: 20upx;
		margin-top: 32upx;
	}
</style>