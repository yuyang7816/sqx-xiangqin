<template>
	<view>
		<view>
			<view class="margin flex align-center justify-between padding-bottom" v-for="(item,index) in list"
				style="border-bottom: 1px solid #F2F2F2;">
				<view class="flex align-center" style="width: 70%;">
					<image :src="item.user.avatar ? item.user.avatar : '/static/logo.png'" mode="aspectFill"
						style="border-radius: 50rpx;"></image>
					<view class="username_view">{{item.user.userName}}</view>
				</view>
				<view class="yichu_view" @tap="saveLH(item.byUserId)">移出</view>
			</view>
		</view>

		<!-- <popup :show="show" @closeT="show = false" @sureT="sureT" content="是否将当前用户移出黑名单？"></popup> -->

		<empty v-if="list.length === 0" content="暂无黑名单记录" show="false"></empty>
	</view>
</template>

<script>
	// import popup from '@/components/popup.vue'
	import empty from '@/components/empty.vue'
	export default {
		components: {
			empty,
		},
		data() {
			return {
				show: false,
				list: [],
				count: 0,
				page: 1,
				limit: 20,
				ByUserId: ''
			}
		},
		onLoad() {
			this.getList();
		},
		methods: {
			sureT() {
				let that = this;
				let data = {
					byUserId: this.ByUserId
				}
				that.$Request.postT('/app/blacklist/insertBlacklist', data).then(res => {
					if (res.code == 0) {
						that.show = false
						that.$queue.showToast('已成功将当前用户移出黑名单!')
						that.page = 1;
						that.getList();
					} else {
						that.$queue.showToast(res.msg);
					}
				});
			},
			saveLH(ByUserId) {
				this.ByUserId = ByUserId
				// this.show = true
				let data = {
					byUserId: ByUserId
				}
				let that = this;
				uni.showModal({
					title: '温馨提示',
					content: '是否将当前用户移出黑名单？',
					showCancel: true,
					cancelText: '取消',
					confirmText: '确认',
					success: red => {
						if (red.confirm) {
							that.$Request.postT('/app/blacklist/insertBlacklist', data).then(res => {
								if (res.code == 0) {
									that.$queue.showToast('已成功将当前用户移出黑名单!')
									that.page = 1;
									that.getList();
								} else {
									that.$queue.showToast(res.msg);
								}
							});
						}
					}
				});
			},
			getList() {
				let data = {
					page: this.page,
					limit: this.limit
				}
				this.$Request.getT('/app/blacklist/selectBlacklist?page=' + this.page + '&limit=' + this.limit, data).then(
					res => {
						if (res.code == 0) {
							if (this.page == 1) {
								this.list = []
							}
							res.data.records.forEach(d => {
								if (!d.user) {
									return;
								}
								this.list.push(d);
							});
						}
						uni.stopPullDownRefresh();
						uni.hideLoading();
					});
			}
		},
		onReachBottom: function() {
			this.page = this.page + 1;
			this.getList();
		},
		onPullDownRefresh: function() {
			this.page = 1;
			this.getList();
		}
	}
</script>

<style class="scss">
	page {
		background: #FFFFFF;
		/* background: #EAF0F8; */
	}

	image {
		width: 80rpx;
		height: 80rpx;
		border-radius: 4rpx;
	}

	.username_view {
		font-size: 32rpx;
		font-family: PingFang SC;
		font-weight: bold;
		width: 80%;
		margin-left: 20rpx;
		white-space: nowrap;
		text-overflow: ellipsis;
		overflow: hidden;
	}

	.yichu_view {
		width: 115rpx;
		height: 60rpx;
		background: #2FD7C8;
		border-radius: 8rpx;
		font-size: 24rpx;
		font-family: PingFang SC;
		font-weight: 500;
		color: #FFFFFF;
		line-height: 60rpx;
		text-align: center;
	}
</style>