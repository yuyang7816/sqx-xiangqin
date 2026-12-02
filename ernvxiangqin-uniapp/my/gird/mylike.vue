<template>
	<view>
		<view v-for="(item,index) in list" :key="index" class="listbox" @click="goDetail(item)">
			<view class="userInfo">
				<image :src="item.userData && item.userData.userImg?item.userData.userImg:'/static/logo.png'"
					class="userInfo_avatr" mode="aspectFill">
				</image>
				<view class="userInfo_info" v-if="item.userData">
					<view class="info_name">
						<text v-if="item.userData.sex==1">男</text>
						<text v-if="item.userData.sex==2">女</text>
						·
						<text v-if="item.userData.birthday">{{item.userData.birthday}}年</text>

						<image src="/static/images/my/rzicon.png"></image>
					</view>
					<view class="info_add">
						{{item.userData.locationCity=='市辖区'?item.userData.locationProvince:item.userData.locationCity}}/{{item.userData.locationCounty}}
					</view>
				</view>
			</view>
			<view class="userInfo_lt">
				<view class="lt_box">
					<view class="lt_tit">现居</view>
					<view class="lt_dd" v-if="item.userData">
						{{item.userData.locationCity=='市辖区'?item.userData.locationProvince:item.userData.locationCity}}
					</view>
				</view>
				<view class="lt_box" v-if="item.userData">
					<view class="lt_tit">婚况</view>
					<view class="lt_dd" v-if="item.userData.marriageStatus==1">未婚</view>
					<view class="lt_dd" v-if="item.userData.marriageStatus==2">离异</view>
					<view class="lt_dd" v-if="item.userData.marriageStatus==3">丧偶</view>
				</view>
				<view class="lt_box" v-if="item.userData">
					<view class="lt_tit">学历</view>
					<view class="lt_dd">{{item.userData.education}}</view>
				</view>
				<view class="lt_box" v-if="item.userData">
					<view class="lt_tit">身高</view>
					<view class="lt_dd">{{item.userData.userHeight}}cm</view>
				</view>
				<view class="lt_box" v-if="item.userData&&item.userData.career">
					<view class="lt_tit">职业</view>
					<view class="lt_dd">{{item.userData.career}}</view>
				</view>
				<view class="lt_box" v-if="item.userData&&item.userData.income">
					<view class="lt_tit">收入</view>
					<view class="lt_dd">{{item.userData.income}}</view>
				</view>
			</view>

			<view class="info_btn">
				<view class="info_btn1">
					<image src="/static/images/index/siliao.png"></image>
					<text>联系TA</text>
				</view>
				<view class="info_btn2">
					<image src="/static/images/index/dazhaohu.png"></image>
					<text>打招呼</text>
				</view>
			</view>
		</view>

		<empty v-if="list.length==0"></empty>
	</view>
</template>

<script>
	import empty from '../../components/empty.vue'
	export default {
		components: {
			empty
		},
		data() {
			return {
				list: [],
				count: 0,
				page: 1,
				limit: 10,
				name: ''

			}
		},
		onLoad(option) {
			if (option.name) {
				this.name = option.name
				uni.setNavigationBarTitle({
					title: option.name
				})
				this.getlist()
			}
		},
		onShow() {
			this.page = 1
			this.getlist()
		},
		methods: {

			goDetail(e) {
				uni.navigateTo({
					url: '/pages/index/detail?byUserId=' + e.byUserId
				})
			},
			getlist() {
				let userId = uni.getStorageSync('userId')
				this.$queue.showLoading("加载中...");
				let data = {}
				let url = ''
				if (this.name == '我的收藏') {
					url = '/app/scFollow/getMyScFollowList'
					data = {
						page: this.page,
						limit: this.limit,
						type: 2
					}
				} else if (this.name == '查看过我的') {
					url = '/app/scBrowse/getBrowseMe'
					data = {
						page: this.page,
						limit: this.limit,
						userId: userId
					}
				} else if (this.name == '联系过我的') {
					url = '/app/chat/charMeList'
					data = {
						page: this.page,
						limit: this.limit,
						userId: userId
					}
				}
				this.$Request.getT(url, data).then(res => {
					if (res.code === 0) {
						if (res.data.records.length != 0) {
							res.data.records.forEach(d => {
								if (d.userData && d.userData.userImg) {
									let userImg = d.userData.userImg.split(',')
									d.userData.userImg = userImg[0]
								}
								if (d.userData && d.userData.birthday) {
									let birthday = d.userData.birthday.substring(2, 4)
									d.userData.birthday = birthday
								}
							});
						}
						if (this.page == 1) {
							this.list = res.data.records
						} else {
							this.list = [...this.list, ...res.data.records]
						}
						this.count = res.data.total;
					}
					uni.stopPullDownRefresh();
					uni.hideLoading();
				});
			}
		},
		onReachBottom: function() {
			if (this.list.length == this.count) {
				uni.showToast({
					title: '已经到底了',
					icon: 'none'
				})
			} else {
				this.page = this.page + 1;
				this.getlist();
			}
		},
		onPullDownRefresh: function() {
			this.page = 1;
			this.getlist();
		}
	}
</script>

<style lang="less">
	page {
		background: #F6F6F6;
	}


	.listbox {
		// width: 686rpx;
		background: #FFFFFF;
		border-radius: 32rpx;
		margin: 20rpx 30rpx;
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
</style>