<template>
	<view>
		<view class="pagebg">
			<image src="../static/hebg.png"></image>

			<view class="content">
				<view class="box">
					<view class="padding" style="background: #fff;border-radius: 32upx;">
						<view class="text-lg text-bold text-center padding-bottom">合伙人信息</view>
						<view>
							<view class="text-bold" style="color: #333333;">联系人姓名</view>
							<view class="inutline padding-tb-sm">
								<input v-model="form.applyName" type="text" placeholder="请输入联系人姓名"
									inputAlign="text-align:left" />
							</view>
						</view>
						<view class="margin-top">
							<view class="text-bold" style="color: #333333;">联系人手机号</view>
							<view class="inutline padding-tb-sm">
								<input v-model="form.applyPhone" type="text" placeholder="请输入联系人手机号"
									inputAlign="text-align:left" />
							</view>
						</view>
						<view class="margin-top">
							<view class="text-bold" style="color: #333333;">地址</view>
							<view class="inutline padding-tb-sm">
								<input v-model="form.applyContent" type="text" placeholder="请填写所在地址"
									inputAlign="text-align:left" />
							</view>
						</view>

						<view v-if="form.status==3&&form.auditContent">拒绝理由:{{form.auditContent}}</view>

						<!-- <view class="btn" v-if="form.status==1||form.status==3" @click="submit()">修改职称</view> -->
						<view class="btn" @click="submit()" v-if="form.status==0||form.status==2">确认提交</view>

					</view>
				</view>


			</view>




		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				form: {
					applyName: '',
					applyPhone: '',
					applyContent: '',
					classify: 2,
					status:0
				},
				userId: '',
				userName: ''

			}
		},
		onLoad() {
			this.userId = uni.getStorageSync('userId')
			this.userName = uni.getStorageSync('nickName')
			if (this.userId) {
				this.getDetails()
			}

		},
		onShow() {

		},
		methods: {
			getDetails() {
				let data = {
					classify: 2,
					userId:uni.getStorageSync('userId')
				}
				this.$Request.get('/app/apply/selectApplyByUserIdAndClassify', data).then(res => {
					if (res.code == 0 && res.data) {
						this.form = res.data
					}
				})
			},
			submit() {
				if (this.userId == '') {
					uni.showModal({
						title: '提示',
						content: '您还未登录,请先登录',
						success: function(res) {
							if (res.confirm) {
								console.log('用户点击确定');
								uni.navigateTo({
									url: '/pages/public/login'
								})
							} else if (res.cancel) {
								console.log('用户点击取消');
							}
						}
					})
					return
				}
				if (!this.form.applyName) {
					uni.showToast({
						title: '请输入联系人姓名',
						icon: 'none',
						duration: 1000
					})
					return;
				}
				if (!this.form.applyPhone) {
					uni.showToast({
						title: '联系人手机号',
						icon: 'none',
						duration: 1000
					})
					return;
				}

				if (!this.form.applyContent) {
					uni.showToast({
						title: '请填写所在地址',
						icon: 'none',
						duration: 1000
					})
					return;
				}
				this.form.userId = this.userId
				this.$Request.postJson('/app/apply/insertApply', this.form).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: '提交成功！',
							icon: 'none'
						})
						setTimeout(function() {
							uni.navigateBack()
						}, 1000)
					}
				})

			}
		}
	}
</script>

<style lang="less">
	.pagebg {
		width: 100%;
		height: 100vh;
	}

	.pagebg image {
		width: 100%;
		height: 100%;
	}

	.content {
		position: absolute;
		/* #ifndef H5 */
		top: 290px;
		/* #endif */
		/* #ifdef H5 */
		top: 400px;
		/* #endif */
		left: 0;
		right: 0;
		z-index: 99;
		margin: 0upx 30upx;
	}

	.box {
		background: linear-gradient(0deg, #FFB4C2 0%, #FFF2F3 100%);
		// border: 4upx solid #000000;
		border-radius: 20upx;
		padding: 30upx;
	}

	.inutline {

		border-bottom: 1rpx solid #E9E9E9;
	}

	.btn {
		background: #FF5974;
		border-radius: 44upx;
		text-align: center;
		margin-top: 30upx;
		padding: 30upx;
		color: #fff;
		font-weight: bold;
		letter-spacing: 2rpx;
	}
</style>