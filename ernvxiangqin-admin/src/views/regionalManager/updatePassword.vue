<template>
  <div class="nf-list-page">
    <div class="nf-page-hero">
      <span class="nf-page-hero__badge">区域经理</span>
      <h2 class="nf-page-hero__title">修改密码</h2>
      <p class="nf-page-hero__desc">更新当前账号登录密码，请填写原密码与新密码并确认</p>
    </div>

    <div class="nf-table-card nf-form-card">
      <div class="nf-filter-card__head">
        <i class="el-icon-lock"></i>
        <span>密码信息</span>
      </div>

      <div class="nf-form-row">
        <span class="nf-form-label">原密码：</span>
        <div class="nf-form-control nf-form-control--wide">
          <el-input v-model="password" type="password" placeholder="请输入原密码"></el-input>
        </div>
      </div>
      <div class="nf-form-row">
        <span class="nf-form-label">新密码：</span>
        <div class="nf-form-control nf-form-control--wide">
          <el-input v-model="newPassword" type="password" placeholder="请输入新密码"></el-input>
        </div>
      </div>
      <div class="nf-form-row">
        <span class="nf-form-label">确认密码：</span>
        <div class="nf-form-control nf-form-control--wide">
          <el-input v-model="qurrenPassword" type="password" placeholder="请输入确认密码"></el-input>
        </div>
      </div>

      <div class="nf-form-footer">
        <el-button type="primary" @click="releasNoticeTo()" :disabled="!isAuth('updatePasswordRm:update')">确 定</el-button>
      </div>
    </div>
  </div>
</template>

<script>
  export default {
    data() {
      return {
        password:'',
		newPassword:'',
		qurrenPassword:'',
      }
    },
    methods: {

      //添加会员配置
      releasNoticeTo() {

        if (this.password == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入原密码',
            type: 'warning'
          });
          return
        }

        if (this.newPassword == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入新密码',
            type: 'warning'
          });
          return
        }
		if(this.qurrenPassword==''){
			this.$notify({
			  title: '提示',
			  duration: 1800,
			  message: '请输入确认密码',
			  type: 'warning'
			});
			return
		}else{
			if (this.newPassword != this.qurrenPassword) {
			  this.$notify({
			    title: '提示',
			    duration: 1800,
			    message: '新密码与确认密码不一致，请重新输入',
			    type: 'warning'
			  });
			  return
			}
		}

        this.$http({
          url: this.$http.adornUrl('sys/user/password'),
          method: 'post',
          data: this.$http.adornData({
            'password': this.password,
            'newPassword': this.newPassword
          })
        }).then(({
          data
        }) => {
          if(data.code==0){
			  var that  = this
			  that.$message({
			    message: '操作成功',
			    type: 'success',
			    duration: 1500,
			    onClose: () => {
			      that.password = ''
			      that.newPassword = ''
				  that.qurrenPassword = ''
			    }
			  })
		  }else{
			  this.$message({
			    message: data.msg,
			    type: 'warning',
			    duration: 1500,
			    onClose: () => {
			    }
			  })
		  }

        })
      },

    },
    mounted() {
    }
  }
</script>

<style scoped="scoped">
  .nf-list-page {
    padding: 0;
    overflow-x: hidden;
  }

  .nf-form-card {
    margin-bottom: 0;
  }

  .nf-form-row {
    display: flex;
    align-items: center;
    margin-bottom: 12px;
    gap: 12px;
  }

  .nf-form-label {
    flex-shrink: 0;
    width: 200px;
    text-align: right;
    font-size: 13px;
    color: var(--nf-text-regular, #303133);
    line-height: 32px;
  }

  .nf-form-control {
    flex: 1;
    min-width: 0;
  }

  .nf-form-control--wide {
    max-width: 45%;
  }

  .nf-form-control--wide >>> .el-input {
    width: 100%;
  }

  .nf-form-footer {
    margin-top: 24px;
    padding-top: 16px;
    text-align: center;
    border-top: 1px solid var(--nf-border, #e8eaed);
    display: flex;
    justify-content: center;
    gap: 12px;
  }
</style>
