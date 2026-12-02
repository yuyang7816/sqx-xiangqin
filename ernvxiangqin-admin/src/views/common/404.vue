<template>
  <div class="site-wrapper site-page--not-found nf-not-found">
    <div class="nf-not-found__decor" aria-hidden="true">
      <span class="nf-not-found__orb nf-not-found__orb--1"></span>
      <span class="nf-not-found__orb nf-not-found__orb--2"></span>
      <span class="nf-not-found__orb nf-not-found__orb--3"></span>
    </div>
    <div class="nf-not-found__wrapper">
      <div class="nf-not-found-card">
        <div class="nf-not-found-card__accent"></div>
        <span class="nf-not-found-card__badge">页面异常</span>
        <h1 class="nf-not-found-card__code">404</h1>
        <p class="nf-not-found-card__desc">抱歉！您访问的页面<em>失联</em>啦 ...</p>
        <div class="nf-not-found-card__line" aria-hidden="true"></div>
        <div class="nf-not-found-card__actions">
          <el-button @click="$router.go(-1)">返回上一页</el-button>
          <el-button type="primary" @click="$router.push({ name: 'home' })">进入首页</el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
  export default {
  }
</script>

<style lang="scss">
  .site-wrapper.site-page--not-found.nf-not-found {
    position: absolute;
    top: 0;
    right: 0;
    bottom: 0;
    left: 0;
    overflow: hidden;
    background: var(--nf-page-bg, #f4f6fa);
  }

  .nf-not-found__decor {
    position: absolute;
    inset: 0;
    overflow: hidden;
    pointer-events: none;
  }

  .nf-not-found__orb {
    position: absolute;
    border-radius: 50%;
    opacity: 0.45;
  }

  .nf-not-found__orb--1 {
    width: 320px;
    height: 320px;
    top: -80px;
    right: -60px;
    background: radial-gradient(circle, rgba(255, 118, 161, 0.18) 0%, transparent 70%);
  }

  .nf-not-found__orb--2 {
    width: 240px;
    height: 240px;
    bottom: 10%;
    left: -40px;
    background: radial-gradient(circle, rgba(255, 67, 126, 0.12) 0%, transparent 70%);
  }

  .nf-not-found__orb--3 {
    width: 180px;
    height: 180px;
    top: 35%;
    left: 18%;
    background: radial-gradient(circle, rgba(255, 239, 244, 0.9) 0%, transparent 70%);
  }

  .nf-not-found__wrapper {
    position: relative;
    z-index: 2;
    display: flex;
    align-items: center;
    justify-content: center;
    min-height: 100%;
    padding: 16px;
  }

  .nf-not-found-card {
    position: relative;
    width: 100%;
    max-width: 480px;
    padding: 36px 32px 32px;
    text-align: center;
    background: #fff;
    border-radius: 10px;
    border: 1px solid var(--nf-border, #e8eaed);
    box-shadow: var(--nf-shadow-card, 0 1px 4px rgba(0, 0, 0, 0.06));
  }

  .nf-not-found-card__accent {
    position: absolute;
    top: 0;
    left: 0;
    right: 0;
    height: 3px;
    background: var(--nf-brand, #ff76a1);
    border-radius: 10px 10px 0 0;
  }

  .nf-not-found-card__badge {
    display: inline-flex;
    padding: 2px 10px;
    font-size: 12px;
    color: var(--nf-brand, #ff76a1);
    background: var(--nf-brand-lite, #ffeff4);
    border-radius: 4px;
    margin-bottom: 16px;
  }

  .nf-not-found-card__code {
    margin: 0 0 12px;
    font-size: 96px;
    font-weight: 600;
    line-height: 1;
    letter-spacing: -2px;
    color: var(--nf-brand, #ff76a1);
  }

  .nf-not-found-card__desc {
    margin: 0 0 20px;
    font-size: 16px;
    line-height: 1.6;
    color: var(--nf-text-secondary, #909399);

    > em {
      font-style: normal;
      font-weight: 500;
      color: var(--nf-brand-deep, #ff437e);
    }
  }

  .nf-not-found-card__line {
    width: 64px;
    height: 3px;
    margin: 0 auto 24px;
    background: linear-gradient(90deg, var(--nf-brand, #ff76a1), transparent);
    border-radius: 1px;
  }

  .nf-not-found-card__actions {
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    justify-content: center;
    gap: 12px;
  }

  .nf-not-found-card__actions .el-button + .el-button {
    margin-left: 0;
  }

  @media (max-width: 480px) {
    .nf-not-found-card {
      padding: 28px 20px 24px;
    }

    .nf-not-found-card__code {
      font-size: 72px;
    }

    .nf-not-found-card__desc {
      font-size: 15px;
    }

    .nf-not-found-card__actions {
      flex-direction: column;
      width: 100%;
    }

    .nf-not-found-card__actions .el-button {
      width: 100%;
      margin: 0;
    }
  }
</style>
