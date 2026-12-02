<template>
	<nav class="site-navbar site-navbar--nf" :class="'site-navbar--' + navbarLayoutType">
		<div class="site-navbar__header">
			<h1 class="site-navbar__brand">
				<a class="site-navbar__brand-link site-navbar__brand-lg" href="javascript:;">
					<img class="site-navbar__brand-logo" src="~@/assets/img/avatar.png" alt="logo">
					<span class="site-navbar__brand-text">{{ entryName }}</span>
				</a>
				<a class="site-navbar__brand-link site-navbar__brand-mini" href="javascript:;">
					<img class="site-navbar__brand-logo" src="~@/assets/img/avatar.png" alt="logo">
				</a>
			</h1>
		</div>
		<div class="site-navbar__body">
			<div class="site-navbar__body-inner">
				<div class="site-navbar__left">
					<el-menu class="site-navbar__menu" mode="horizontal">
						<el-menu-item class="site-navbar__switch" index="0" @click="sidebarFold = !sidebarFold">
							<icon-svg name="zhedie"></icon-svg>
						</el-menu-item>
					</el-menu>
				</div>
				<div class="site-navbar__center">
					<span class="site-navbar__page-badge">当前页面</span>
					<span class="site-navbar__page-title">{{ currentPageTitle }}</span>
				</div>
				<div class="site-navbar__right">
					<el-menu class="site-navbar__menu site-navbar__menu--right" mode="horizontal">
						<el-menu-item class="site-navbar__avatar" index="3">
							<el-dropdown :show-timeout="0" placement="bottom-end">
								<div class="user-pill">
									<img class="user-pill__avatar" src="~@/assets/img/avatar.png" :alt="userName">
									<div class="user-pill__info">
										<span class="user-pill__name">{{ username || userName || '管理员' }}</span>
										<span class="user-pill__role">欢迎您登录</span>
									</div>
									<i class="el-icon-arrow-down user-pill__arrow"></i>
								</div>
								<el-dropdown-menu slot="dropdown">
									<el-dropdown-item @click.native="logoutHandle()">退出</el-dropdown-item>
								</el-dropdown-menu>
							</el-dropdown>
						</el-menu-item>
					</el-menu>
				</div>
			</div>
		</div>

		<update-password v-if="updatePassowrdVisible" ref="updatePassowrd"></update-password>
	</nav>
</template>

<script>
	import UpdatePassword from './main-navbar-update-password'
	import {
		clearLoginInfo
	} from '@/utils'
	import { entryName } from '@/utils/httpRequest'
	export default {
		data() {
			return {
				updatePassowrdVisible: false,
				username: '',
				intervalId: 0,
				storeId: 0,
				isshow: false,
				chatNum: 0,
				errCount: 0,
				code: 0,
				chatNumRz: 0,
				chatNumDp: 0,
				chatNumFw: 0,
				entryName:'',
			}
		},
		components: {
			UpdatePassword
		},
		computed: {
			navbarLayoutType: {
				get() {
					return this.$store.state.common.navbarLayoutType
				}
			},
			sidebarFold: {
				get() {
					return this.$store.state.common.sidebarFold
				},
				set(val) {
					this.$store.commit('common/updateSidebarFold', val)
				}
			},
			mainTabs: {
				get() {
					return this.$store.state.common.mainTabs
				},
				set(val) {
					this.$store.commit('common/updateMainTabs', val)
				}
			},
			userName: {
				get() {
					return this.$store.state.user.name
				}
			},
			currentPageTitle() {
				if (this.$route.meta && this.$route.meta.title) {
					return this.$route.meta.title
				}
				const tab = this.mainTabs.find(item => item.name === this.$route.name)
				return tab ? tab.title : '数据中心'
			}
		},
		methods: {
			updatePasswordHandle() {
				this.updatePassowrdVisible = true
				this.$nextTick(() => {
					this.$refs.updatePassowrd.init()
				})
			},
			logoutHandle() {
				this.$confirm(`确定进行[退出]操作?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$cookie.set('token', '')
					this.$cookie.set('userId', '')
					clearInterval(this.chatNum2)
					clearInterval(this.chatNum)
					this.$router.push({
						name: 'login'
					})
				}).catch(() => {})
			},
			userSelect() {
				let userId = this.$cookie.get('userId')
				this.$http({
					url: this.$http.adornUrl(`sys/user/info`),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					let returnData = data.user;
					this.username = returnData.username
				})
			},
			dataSelectRz() {
				this.$http({
					url: this.$http.adornUrl('admin/userCertification/getUserCertificationList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 10,
						'status': 0,
						'userType': '',
						'realName': '',
						'enterprisePhone': '',
					})
				}).then(({
					data
				}) => {
					if (data.data) {
						this.$cookie.set('numberRz', data.data.total)
					}
				})
			},
			notification() {
				if (!("Notification" in window)) {
					return;
				}
				Notification.requestPermission(function(permission) {});
			},
		},
		mounted() {
			this.entryName = entryName
			this.userSelect()
			this.notification();
			this.dataSelectRz()
		},
		created() {
			this.chatNum = setInterval(() => {
				var token = this.$cookie.get('token')
				if (token !== '') {
				} else {
					clearInterval(this.chatNum)
				}
			}, 6000)
			
			this.chatNumRz = setInterval(() => {
				this.dataSelectRz()
			}, 6000)
		},
		beforeDestroy() {
			clearInterval(this.chatNum)
			clearInterval(this.chatNumRz)
			clearInterval(this.chatNumDp)
			clearInterval(this.chatNumFw)
		},
	}
</script>
