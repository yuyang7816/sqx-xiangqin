<template>
  <div class="site-wrapper site-page--login login-page">
    <div class="login-page__bg" aria-hidden="true">
      <div class="login-page__gradient"></div>
      <div class="login-page__mesh"></div>
      <span class="login-page__orb login-page__orb--1"></span>
      <span class="login-page__orb login-page__orb--2"></span>
      <span class="login-page__orb login-page__orb--3"></span>
      <span class="login-page__orb login-page__orb--4"></span>
      <span class="login-page__orb login-page__orb--5"></span>
      <div class="login-page__rings">
        <span class="login-page__ring login-page__ring--1"></span>
        <span class="login-page__ring login-page__ring--2"></span>
        <span class="login-page__ring login-page__ring--3"></span>
      </div>
      <div class="login-page__dots"></div>
      <div class="login-page__grid"></div>
      <div class="login-page__wave"></div>
      <div class="login-page__shimmer"></div>
    </div>
    <div class="login-layout-wrap">
      <div class="login-layout__glow" aria-hidden="true"></div>
      <div class="login-layout">
      <div class="login-brand">
        <div class="login-brand__decor" aria-hidden="true">
          <span class="login-brand__orb login-brand__orb--1"></span>
          <span class="login-brand__orb login-brand__orb--2"></span>
          <span class="login-brand__orb login-brand__orb--3"></span>
          <span class="login-brand__line login-brand__line--1"></span>
          <span class="login-brand__line login-brand__line--2"></span>
        </div>
        <div class="login-brand__inner">
          <div class="login-brand__logo-wrap">
            <span class="login-brand__logo-ring"></span>
            <img class="login-brand__logo" src="~@/assets/img/avatar.png" alt="logo">
          </div>
          <span class="login-brand__badge">管理后台</span>
          <h1 class="login-brand__title">{{ entryName }}</h1>
          <p class="login-brand__desc">安全、高效的管理后台，助力业务运营</p>
          <ul class="login-brand__features">
            <li><i class="el-icon-lock"></i><span>安全鉴权登录</span></li>
            <li><i class="el-icon-data-analysis"></i><span>数据可视化运营</span></li>
            <li><i class="el-icon-setting"></i><span>灵活业务配置</span></li>
          </ul>
        </div>
      </div>
      <div class="login-panel">
        <div class="login-card">
          <div class="login-card__accent"></div>
          <div class="login-card__corner login-card__corner--tl"></div>
          <div class="login-card__corner login-card__corner--br"></div>
          <div class="login-card__head">
            <h2 class="login-card__title">账号登录</h2>
            <p class="login-card__subtitle">请输入您的账号信息</p>
            <div class="login-card__title-line"></div>
          </div>
          <el-form
            :model="dataForm"
            :rules="dataRule"
            ref="dataForm"
            @keyup.enter.native="dataFormSubmit()"
            status-icon
            class="login-form">
            <el-form-item prop="userName">
              <el-input v-model="dataForm.userName" placeholder="帐号" prefix-icon="el-icon-user"></el-input>
            </el-form-item>
            <el-form-item prop="password">
              <el-input v-model="dataForm.password" type="password" placeholder="密码" prefix-icon="el-icon-lock"></el-input>
            </el-form-item>
            <el-form-item prop="captcha">
              <el-row :gutter="12">
                <el-col :span="13">
                  <el-input v-model="dataForm.captcha" placeholder="验证码" prefix-icon="el-icon-key"></el-input>
                </el-col>
                <el-col :span="11" class="login-captcha">
                  <img :src="captchaPath" @click="getCaptcha()" alt="验证码" title="点击刷新验证码">
                </el-col>
              </el-row>
              <p class="login-captcha__hint">点击图片可刷新验证码</p>
            </el-form-item>
            <el-form-item>
              <el-button class="login-btn-submit nf-login-submit" type="primary" @click="dataFormSubmit()">登 录</el-button>
            </el-form-item>
          </el-form>
        </div>
        <p class="login-panel__footer">{{ entryName }}</p>
      </div>
    </div>
    </div>
  </div>
</template>

<script>
  import { getUUID } from '@/utils'
	import { entryName } from '@/utils/httpRequest'
  export default {
    data () {
      return {
        dataForm: {
          userName: '',
          password: '',
          uuid: '',
          captcha: ''
        },
        dataRule: {
          userName: [
            { required: true, message: '帐号不能为空', trigger: 'blur' }
          ],
          password: [
            { required: true, message: '密码不能为空', trigger: 'blur' }
          ],
          captcha: [
            { required: true, message: '验证码不能为空', trigger: 'blur' }
          ]
        },
        captchaPath: '',
		show: false,
		entryName:'',
      }
    },
    created () {
			this.entryName = entryName
      this.getCaptcha()
    },
    methods: {
      dataFormSubmit () {
        this.$refs['dataForm'].validate((valid) => {
          if (valid) {
            this.$http({
              url: this.$http.adornUrl('sys/login'),
              method: 'post',
              data: this.$http.adornData({
                'username': this.dataForm.userName,
                'password': this.dataForm.password,
                'uuid': this.dataForm.uuid,
                'captcha': this.dataForm.captcha
              })
            }).then(({data}) => {
              if (data && data.code === 0) {
                this.$cookie.set('token', data.token)
				this.getRouter()
              } else {
                this.getCaptcha()
                this.$message.error(data.msg)
              }
            })
          }
        })
      },
      getCaptcha () {
        this.dataForm.uuid = getUUID()
        this.captchaPath = this.$http.adornUrl(`/captcha.jpg?uuid=${this.dataForm.uuid}`)
      },
	  getRouter(userId) {
	  	this.$http({
	  		url: this.$http.adornUrl(`sys/menu/nav`),
	  		method: 'get',
	  		params: this.$http.adornData()
	  	}).then(({
	  		data
	  	}) => {
	  		if (data && data.code === 0) {
	  			sessionStorage.setItem('menuList', JSON.stringify(data.menuList || '[]'))
	  			sessionStorage.setItem('permissions', JSON.stringify(data.permissions || '[]'))
	  			this.$router.replace({
	  				name: 'home'
	  			})
	  		} else {
	  			sessionStorage.setItem('menuList', '[]')
	  			sessionStorage.setItem('permissions', '[]')
	  		}
	  	})
	  },
    }
  }
</script>

<style lang="scss">
  .site-wrapper.site-page--login.login-page {
    --login-bg-deep: #d4a0b8;
    --login-bg-mid: #e2b8ca;
    --login-bg-soft: #efd0dc;
    --login-bg-light: #f8e8ef;

    position: fixed;
    inset: 0;
    min-width: 960px;
    overflow: auto;
    display: flex;
    align-items: center;
    justify-content: center;
    padding: 40px 24px;
    background: linear-gradient(
      145deg,
      var(--login-bg-deep) 0%,
      var(--login-bg-mid) 42%,
      var(--login-bg-soft) 72%,
      var(--login-bg-light) 100%
    );

    &::before {
      content: '';
      position: fixed;
      inset: 0;
      background:
        radial-gradient(circle at 20% 30%, rgba(255, 255, 255, 0.35) 0%, transparent 28%),
        radial-gradient(circle at 78% 68%, rgba(var(--nf-brand-rgb, 255, 118, 161), 0.12) 0%, transparent 32%);
      pointer-events: none;
      z-index: 0;
    }
  }

  .login-page__bg {
    position: fixed;
    inset: 0;
    overflow: hidden;
    pointer-events: none;
    z-index: 0;
  }

  .login-page__gradient {
    position: absolute;
    inset: 0;
    background:
      radial-gradient(ellipse 80% 60% at 15% 20%, rgba(var(--nf-brand-deep-rgb, 255, 67, 126), 0.26) 0%, transparent 55%),
      radial-gradient(ellipse 70% 55% at 85% 75%, rgba(var(--nf-brand-rgb, 255, 118, 161), 0.22) 0%, transparent 50%),
      radial-gradient(ellipse 50% 40% at 50% 100%, rgba(var(--nf-brand-lite-rgb, 255, 239, 244), 0.28) 0%, transparent 60%),
      radial-gradient(circle at 62% 18%, rgba(255, 255, 255, 0.2) 0%, transparent 22%);
  }

  .login-page__mesh {
    position: absolute;
    inset: 0;
    opacity: 0.28;
    background:
      linear-gradient(125deg, transparent 40%, rgba(255, 255, 255, 0.08) 50%, transparent 60%),
      linear-gradient(235deg, transparent 35%, rgba(var(--nf-brand-deep-rgb, 255, 67, 126), 0.12) 48%, transparent 62%);
  }

  .login-page__orb {
    position: absolute;
    border-radius: 50%;
    filter: blur(1px);
  }

  .login-page__orb--1 {
    width: 480px;
    height: 480px;
    top: -140px;
    right: -100px;
    background: radial-gradient(circle, rgba(var(--nf-brand-rgb, 255, 118, 161), 0.24) 0%, transparent 68%);
    animation: login-float 18s ease-in-out infinite;
  }

  .login-page__orb--2 {
    width: 360px;
    height: 360px;
    bottom: -120px;
    left: -80px;
    background: radial-gradient(circle, rgba(var(--nf-brand-deep-rgb, 255, 67, 126), 0.2) 0%, transparent 70%);
    animation: login-float 22s ease-in-out infinite reverse;
  }

  .login-page__orb--3 {
    width: 200px;
    height: 200px;
    top: 18%;
    left: 8%;
    background: radial-gradient(circle, rgba(255, 255, 255, 0.28) 0%, transparent 72%);
    animation: login-float 14s ease-in-out infinite 2s;
  }

  .login-page__orb--4 {
    width: 140px;
    height: 140px;
    bottom: 22%;
    right: 12%;
    background: radial-gradient(circle, rgba(var(--nf-brand-lite-rgb, 255, 239, 244), 0.45) 0%, transparent 70%);
    animation: login-float 16s ease-in-out infinite 1s;
  }

  .login-page__orb--5 {
    width: 80px;
    height: 80px;
    top: 55%;
    right: 28%;
    background: radial-gradient(circle, rgba(255, 255, 255, 0.5) 0%, transparent 72%);
    animation: login-float 12s ease-in-out infinite 3s;
  }

  .login-page__rings {
    position: absolute;
    inset: 0;
  }

  .login-page__ring {
    position: absolute;
    border-radius: 50%;
    border: 1px solid rgba(255, 255, 255, 0.35);
    box-shadow: 0 0 0 1px rgba(var(--nf-brand-rgb, 255, 118, 161), 0.08);
  }

  .login-page__ring--1 {
    width: 320px;
    height: 320px;
    top: -80px;
    left: -60px;
    animation: login-ring-pulse 8s ease-in-out infinite;
  }

  .login-page__ring--2 {
    width: 200px;
    height: 200px;
    bottom: 10%;
    right: 6%;
    border-color: rgba(var(--nf-brand-deep-rgb, 255, 67, 126), 0.22);
    animation: login-ring-pulse 10s ease-in-out infinite 2s;
  }

  .login-page__ring--3 {
    width: 120px;
    height: 120px;
    top: 12%;
    right: 18%;
    border-style: dashed;
    border-color: rgba(255, 255, 255, 0.4);
    animation: login-float 20s linear infinite;
  }

  .login-page__dots {
    position: absolute;
    inset: 0;
    opacity: 0.45;
    background-image: radial-gradient(rgba(255, 255, 255, 0.55) 1px, transparent 1px);
    background-size: 28px 28px;
    mask-image: radial-gradient(ellipse 90% 80% at 50% 50%, #000 15%, transparent 72%);
  }

  .login-page__grid {
    position: absolute;
    inset: 0;
    opacity: 0.14;
    background-image:
      linear-gradient(rgba(255, 255, 255, 0.12) 1px, transparent 1px),
      linear-gradient(90deg, rgba(255, 255, 255, 0.12) 1px, transparent 1px);
    background-size: 48px 48px;
    mask-image: radial-gradient(ellipse 85% 75% at 50% 45%, #000 20%, transparent 75%);
  }

  .login-page__wave {
    position: absolute;
    left: 0;
    right: 0;
    bottom: 0;
    height: 220px;
    background:
      radial-gradient(ellipse 120% 100% at 50% 100%, rgba(var(--nf-brand-deep-rgb, 255, 67, 126), 0.16) 0%, transparent 65%);
  }

  .login-page__shimmer {
    position: absolute;
    inset: -50% -20%;
    background: linear-gradient(
      105deg,
      transparent 42%,
      rgba(255, 255, 255, 0.14) 48%,
      rgba(255, 255, 255, 0.22) 50%,
      rgba(255, 255, 255, 0.14) 52%,
      transparent 58%
    );
    animation: login-shimmer 12s ease-in-out infinite;
    pointer-events: none;
  }

  @keyframes login-ring-pulse {
    0%, 100% { transform: scale(1); opacity: 0.7; }
    50% { transform: scale(1.06); opacity: 1; }
  }

  @keyframes login-shimmer {
    0%, 100% { transform: translateX(-8%) rotate(0deg); opacity: 0.4; }
    50% { transform: translateX(8%) rotate(0deg); opacity: 0.85; }
  }

  @keyframes login-float {
    0%, 100% { transform: translate(0, 0) scale(1); }
    33% { transform: translate(12px, -16px) scale(1.03); }
    66% { transform: translate(-10px, 10px) scale(0.98); }
  }

  .login-layout-wrap {
    position: relative;
    z-index: 1;
    width: 100%;
    max-width: 920px;
  }

  .login-layout__glow {
    position: absolute;
    inset: -48px;
    z-index: 0;
    background: radial-gradient(
      ellipse 70% 60% at 50% 50%,
      rgba(var(--nf-brand-rgb, 255, 118, 161), 0.22) 0%,
      transparent 70%
    );
    filter: blur(28px);
    pointer-events: none;
  }

  .login-layout {
    position: relative;
    z-index: 1;
    display: flex;
    width: 100%;
    max-width: 920px;
    min-height: 520px;
    border-radius: 16px;
    overflow: hidden;
    box-shadow:
      0 32px 80px rgba(var(--nf-brand-deep-rgb, 255, 67, 126), 0.12),
      0 16px 40px rgba(0, 0, 0, 0.08),
      0 0 0 1px rgba(255, 255, 255, 0.65);
    border: 1px solid rgba(255, 255, 255, 0.75);
    backdrop-filter: blur(2px);
  }

  .login-brand {
    flex: 1;
    min-width: 0;
    display: flex;
    align-items: center;
    justify-content: center;
    background: linear-gradient(
      160deg,
      rgba(var(--nf-brand-deep-rgb, 255, 67, 126), 0.88) 0%,
      rgba(var(--nf-brand-rgb, 255, 118, 161), 0.82) 50%,
      rgba(var(--nf-brand-rgb, 255, 118, 161), 0.72) 100%
    );
    padding: 48px 40px;
    position: relative;
    overflow: hidden;

    &::before {
      content: '';
      position: absolute;
      inset: 0;
      background:
        repeating-linear-gradient(
          -35deg,
          transparent,
          transparent 18px,
          rgba(255, 255, 255, 0.04) 18px,
          rgba(255, 255, 255, 0.04) 19px
        );
      pointer-events: none;
    }

    &::after {
      content: '';
      position: absolute;
      top: 0;
      right: 0;
      width: 1px;
      height: 100%;
      background: linear-gradient(
        180deg,
        transparent,
        rgba(255, 255, 255, 0.35) 30%,
        rgba(255, 255, 255, 0.35) 70%,
        transparent
      );
    }
  }

  .login-brand__decor {
    position: absolute;
    inset: 0;
    pointer-events: none;
  }

  .login-brand__orb {
    position: absolute;
    border-radius: 50%;
    background: rgba(255, 255, 255, 0.08);
  }

  .login-brand__orb--1 {
    width: 360px;
    height: 360px;
    top: -100px;
    right: -80px;
    background: rgba(255, 255, 255, 0.1);
  }

  .login-brand__orb--2 {
    width: 220px;
    height: 220px;
    bottom: -60px;
    left: -50px;
    background: rgba(0, 0, 0, 0.08);
  }

  .login-brand__orb--3 {
    width: 120px;
    height: 120px;
    top: 40%;
    left: 12%;
    background: rgba(255, 255, 255, 0.15);
    animation: login-float 16s ease-in-out infinite 1.5s;
  }

  .login-brand__line {
    position: absolute;
    height: 1px;
    background: linear-gradient(90deg, transparent, rgba(255, 255, 255, 0.45), transparent);
  }

  .login-brand__line--1 {
    width: 60%;
    top: 28%;
    left: 20%;
    transform: rotate(-8deg);
  }

  .login-brand__line--2 {
    width: 45%;
    bottom: 22%;
    right: 10%;
    transform: rotate(6deg);
  }

  .login-brand__inner {
    position: relative;
    z-index: 1;
    max-width: 420px;
    text-align: center;
  }

  .login-brand__logo-wrap {
    position: relative;
    display: inline-block;
    margin-bottom: 20px;
  }

  .login-brand__logo-ring {
    position: absolute;
    inset: -10px;
    border-radius: 22px;
    border: 2px solid rgba(255, 255, 255, 0.35);
    animation: login-ring-pulse 4s ease-in-out infinite;
  }

  .login-brand__logo {
    width: 72px;
    height: 72px;
    border-radius: 16px;
    object-fit: cover;
    box-shadow: 0 8px 24px rgba(0, 0, 0, 0.18);
    border: 2px solid rgba(255, 255, 255, 0.45);
    position: relative;
    z-index: 1;
  }

  .login-brand__badge {
    display: inline-block;
    padding: 4px 12px;
    font-size: 12px;
    font-weight: 500;
    color: var(--nf-brand-deep, #ff437e);
    background: rgba(255, 255, 255, 0.88);
    border: 1px solid rgba(255, 255, 255, 0.6);
    border-radius: 20px;
    margin-bottom: 16px;
    letter-spacing: 0.5px;
  }

  .login-brand__title {
    font-size: 28px;
    font-weight: 600;
    color: #fff;
    margin: 0 0 12px;
    line-height: 1.3;
    text-shadow: 0 2px 8px rgba(0, 0, 0, 0.12);
  }

  .login-brand__desc {
    font-size: 15px;
    color: rgba(255, 255, 255, 0.88);
    margin: 0 0 28px;
    line-height: 1.6;
  }

  .login-brand__features {
    list-style: none;
    margin: 0;
    padding: 0;
    text-align: left;
    display: inline-block;
  }

  .login-brand__features li {
    display: flex;
    align-items: center;
    gap: 10px;
    font-size: 14px;
    color: rgba(255, 255, 255, 0.92);
    margin-bottom: 12px;
    padding: 10px 16px;
    background: rgba(255, 255, 255, 0.14);
    border-radius: 8px;
    border: 1px solid rgba(255, 255, 255, 0.22);
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
    backdrop-filter: blur(4px);
    transition: transform 0.2s, background 0.2s, box-shadow 0.2s;
  }

  .login-brand__features li:hover {
    transform: translateX(4px);
    background: rgba(255, 255, 255, 0.2);
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  }

  .login-brand__features li:last-child {
    margin-bottom: 0;
  }

  .login-brand__features i {
    font-size: 16px;
    color: #fff;
    flex-shrink: 0;
  }

  .login-panel {
    width: 420px;
    flex-shrink: 0;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    padding: 48px 36px;
    background:
      linear-gradient(180deg, rgba(255, 255, 255, 0.98) 0%, rgba(255, 252, 254, 0.96) 100%);
    backdrop-filter: blur(12px);
    border-left: 1px solid rgba(255, 255, 255, 0.5);
    position: relative;

    &::before {
      content: '';
      position: absolute;
      inset: 0;
      background-image: radial-gradient(rgba(var(--nf-brand-rgb, 255, 118, 161), 0.06) 1px, transparent 1px);
      background-size: 20px 20px;
      opacity: 0.6;
      pointer-events: none;
    }
  }

  .login-card {
    width: 100%;
    max-width: 380px;
    position: relative;
    z-index: 1;
    padding: 32px 28px 28px;
    background: var(--nf-card-bg, #fff);
    border-radius: 12px;
    border: 1px solid var(--nf-border, #e8eaed);
    box-shadow:
      0 8px 32px rgba(var(--nf-brand-rgb, 255, 118, 161), 0.08),
      0 2px 8px rgba(0, 0, 0, 0.04);
  }

  .login-card__corner {
    position: absolute;
    width: 16px;
    height: 16px;
    pointer-events: none;
  }

  .login-card__corner--tl {
    top: 10px;
    left: 10px;
    border-top: 2px solid rgba(var(--nf-brand-rgb, 255, 118, 161), 0.35);
    border-left: 2px solid rgba(var(--nf-brand-rgb, 255, 118, 161), 0.35);
    border-radius: 4px 0 0 0;
  }

  .login-card__corner--br {
    bottom: 10px;
    right: 10px;
    border-bottom: 2px solid rgba(var(--nf-brand-rgb, 255, 118, 161), 0.2);
    border-right: 2px solid rgba(var(--nf-brand-rgb, 255, 118, 161), 0.2);
    border-radius: 0 0 4px 0;
  }

  .login-card__accent {
    position: absolute;
    top: 0;
    left: 0;
    right: 0;
    height: 3px;
    background: linear-gradient(90deg, var(--nf-brand-deep, #ff437e), var(--nf-brand, #ff76a1), var(--nf-brand-lite2, #ffb3cb));
    border-radius: 12px 12px 0 0;
  }

  .login-card__head {
    margin-bottom: 24px;
    position: relative;
  }

  .login-card__title-line {
    width: 40px;
    height: 3px;
    margin-top: 12px;
    border-radius: 2px;
    background: linear-gradient(90deg, var(--nf-brand, #ff76a1), transparent);
  }

  .login-card__title {
    font-size: 22px;
    font-weight: 600;
    color: var(--nf-text-primary, #1a2433);
    margin: 0 0 8px;
  }

  .login-card__subtitle {
    font-size: 14px;
    color: var(--nf-text-secondary, #909399);
    margin: 0;
  }

  .login-form .el-input__inner {
    height: 44px;
    line-height: 44px;
    border-radius: 8px;
    border-color: var(--nf-border, #e8eaed);
    transition: border-color 0.2s, box-shadow 0.2s;
  }

  .login-form .el-input__inner:focus {
    border-color: var(--nf-brand, #ff76a1);
    box-shadow: 0 0 0 2px rgba(var(--nf-brand-rgb, 255, 118, 161), 0.12);
  }

  .login-form .el-form-item {
    margin-bottom: 20px;
  }

  .login-form .el-form-item:last-child {
    margin-bottom: 0;
  }

  .login-captcha {
    display: flex;
    align-items: center;
    justify-content: center;
    height: 44px;
    border-radius: 8px;
    border: 1px solid var(--nf-border, #e8eaed);
    background: var(--nf-sidebar-bg-alt, #f7f8fa);
    transition: border-color 0.2s;
    overflow: hidden;
  }

  .login-captcha:hover {
    border-color: var(--nf-brand, #ff76a1);
  }

  .login-captcha > img {
    max-width: 100%;
    max-height: 100%;
    width: auto;
    height: auto;
    object-fit: contain;
    cursor: pointer;
    display: block;
  }

  .login-captcha__hint {
    margin: 6px 0 0;
    font-size: 12px;
    color: var(--nf-text-secondary, #909399);
    line-height: 1.4;
  }

  .login-btn-submit {
    width: 100%;
    height: 44px;
    margin-top: 8px;
    font-size: 15px;
    border-radius: 8px;
    letter-spacing: 2px;
    box-shadow: 0 4px 12px rgba(var(--nf-brand-rgb, 255, 118, 161), 0.3);
    transition: box-shadow 0.2s, transform 0.15s;
  }

  .login-btn-submit:hover {
    box-shadow: 0 6px 16px rgba(var(--nf-brand-rgb, 255, 118, 161), 0.38);
    transform: translateY(-1px);
  }

  .login-btn-submit:active {
    transform: translateY(0);
    box-shadow: 0 2px 8px rgba(var(--nf-brand-rgb, 255, 118, 161), 0.25);
  }

  .login-panel__footer {
    margin: 24px 0 0;
    font-size: 12px;
    color: var(--nf-text-secondary, #909399);
    text-align: center;
    position: relative;
    z-index: 1;
  }

  @media (max-width: 900px) {
    .site-wrapper.site-page--login.login-page {
      min-width: 0;
      padding: 24px 16px;
    }

    .login-layout-wrap {
      max-width: 420px;
    }

    .login-layout__glow {
      inset: -24px;
    }

    .login-layout {
      max-width: 420px;
      min-height: auto;
      box-shadow:
        0 16px 48px rgba(var(--nf-brand-deep-rgb, 255, 67, 126), 0.25),
        0 4px 16px rgba(0, 0, 0, 0.1);
    }

    .login-brand {
      display: none;
    }

    .login-panel {
      width: 100%;
      padding: 32px 24px;
      border-left: none;
    }

    .login-card {
      max-width: 100%;
      border: none;
      box-shadow: none;
      padding: 0;
      background: transparent;
    }

    .login-card__accent {
      display: none;
    }
  }
</style>
