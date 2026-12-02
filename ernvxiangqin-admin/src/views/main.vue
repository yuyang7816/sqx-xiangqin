<template>
  <div
    class="site-wrapper nf-shell-root"
    :class="{ 'site-sidebar--fold': sidebarFold }"
    v-loading.fullscreen.lock="loading"
    element-loading-text="加载中..."
    element-loading-background="rgba(244, 246, 250, 0.88)">
    <template v-if="!loading">
      <main-navbar />
      <main-sidebar />
      <div class="site-content__wrapper" :style="{ 'min-height': documentClientHeight + 'px' }">
        <main-content v-if="!$store.state.common.contentIsNeedRefresh" />
      </div>
    </template>
  </div>
</template>

<script>
  import MainNavbar from './main-navbar'
  import MainSidebar from './main-sidebar'
  import MainContent from './main-content'
  export default {
    provide () {
      return {
        // 刷新
        refresh () {
          this.$store.commit('common/updateContentIsNeedRefresh', true)
          this.$nextTick(() => {
            this.$store.commit('common/updateContentIsNeedRefresh', false)
          })
        }
      }
    },
    data () {
      return {
        loading: true
      }
    },
    components: {
      MainNavbar,
      MainSidebar,
      MainContent
    },
    computed: {
      documentClientHeight: {
        get () { return this.$store.state.common.documentClientHeight },
        set (val) { this.$store.commit('common/updateDocumentClientHeight', val) }
      },
      sidebarFold: {
        get () { return this.$store.state.common.sidebarFold }
      },
      userId: {
        get () { return this.$store.state.user.id },
        set (val) { this.$store.commit('user/updateId', val) }
      },
      userName: {
        get () { return this.$store.state.user.name },
        set (val) { this.$store.commit('user/updateName', val) }
      }
    },
    created () {
      this.getUserInfo()
    },
    mounted () {
      this.resetDocumentClientHeight()
    },
    methods: {
      // 重置窗口可视高度
      resetDocumentClientHeight () {
        this.documentClientHeight = document.documentElement['clientHeight']
        window.onresize = () => {
          this.documentClientHeight = document.documentElement['clientHeight']
        }
      },
      // 获取当前管理员信息
      getUserInfo () {
        this.$http({
          url: this.$http.adornUrl('/sys/user/info'),
          method: 'get',
          params: this.$http.adornParams()
        }).then(({data}) => {
          if (data && data.code === 0) {
            this.loading = false
            this.userId = data.user.userId
            this.userName = data.user.username
          }
        })
      }
    }
  }
</script>

<style lang="scss" scoped>
@import '@/assets/scss/_nf-scaffold-tokens.scss';

.site-wrapper.nf-shell-root {
  position: relative;
  min-width: 1180px;
  overflow-x: hidden;
  background: var(--nf-page-bg);
  color: $nf-text-regular;

  .site-content__wrapper {
    position: relative;
    padding-top: 56px;
    margin-left: 230px;
    min-height: 100%;
    background: var(--nf-page-bg);
    transition: margin-left 0.3s ease;
  }

  &.site-sidebar--fold .site-content__wrapper {
    margin-left: 64px;
  }

  >>> .site-content {
    position: relative;
    padding: 16px;
    min-height: calc(100vh - 56px);
  }

  >>> .site-content--tabs {
    padding: calc(56px + 5px) 0 0;
  }

  >>> .site-content > .el-card {
    border: none;
    box-shadow: none;
    background: transparent;
  }

  >>> .site-content > .el-card > .el-card__body {
    padding: 0;
  }

  >>> .site-content--tabs > .el-tabs > .el-tabs__header {
    top: 56px;
    left: 230px;
    background: var(--nf-navbar-bg);
    border-bottom: 1px solid var(--nf-border);
    box-shadow: var(--nf-shadow-navbar);
  }

  &.site-sidebar--fold >>> .site-content--tabs > .el-tabs > .el-tabs__header {
    left: 64px;
  }

  >>> .site-content--tabs > .el-tabs > .el-tabs__content > .site-tabs__tools {
    top: 56px;
  }

  >>> .el-loading-mask {
    background-color: rgba(244, 246, 250, 0.88);
  }

  >>> .el-loading-spinner .el-loading-text {
    color: $nf-brand;
    font-size: 14px;
    letter-spacing: 0.5px;
  }

  >>> .el-loading-spinner .circular .path {
    stroke: $nf-brand;
  }

  >>> .el-loading-spinner i {
    color: $nf-brand;
    font-size: 32px;
  }
}
</style>
