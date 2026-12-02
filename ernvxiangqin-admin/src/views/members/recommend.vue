<template>
  <div class="nf-list-page">
    <div class="nf-page-hero">
      <span class="nf-page-hero__badge">会员管理</span>
      <h2 class="nf-page-hero__title">超级推荐配置</h2>
      <p class="nf-page-hero__desc">管理超级推荐次数与价格方案，支持添加、编辑、删除与刷新列表</p>
    </div>

    <div class="nf-filter-card">
      <div class="nf-filter-card__head">
        <i class="el-icon-setting"></i>
        <span>操作</span>
      </div>
      <div class="nf-filter-row">
        <div class="nf-filter-actions">
          <el-button type="primary" icon="el-icon-refresh" @click="shuaxin">刷新</el-button>
          <el-button type="primary" icon="el-icon-plus" :disabled="!isAuth('recommend:add')" @click="addNotice">添加</el-button>
        </div>
      </div>
    </div>

    <div class="nf-table-card">
      <el-table v-loading="tableDataLoading" :data="configData.records" class="nf-data-table">
        <el-table-column prop="id" label="编号" width="80">
        </el-table-column>
        <el-table-column prop="num" label="次数">
        </el-table-column>
        <el-table-column prop="price" label="现价">
        </el-table-column>
        <el-table-column prop="originalPrice" label="原价">
        </el-table-column>
        <el-table-column label="操作" fixed="right" width="200">
          <template slot-scope="scope">
            <el-button type="primary" :disabled="!isAuth('recommend:update')" @click="amendone(scope.$index, scope.row)">编辑
            </el-button>
            <el-button type="danger" :disabled="!isAuth('recommend:delete')" @click="deletes(scope.row)">删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="nf-table-card__footer">
        <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange" :page-sizes="[5, 10, 15, 20]"
          :page-size="size" :current-page="page" layout="total,sizes, prev, pager, next,jumper" :total="configData.total">
        </el-pagination>
      </div>
    </div>

    <el-dialog title="添加" :visible.sync="dialogFormVisible" center>
      <div style="margin-bottom: 20px;">
        <span style="width: 200px;display: inline-block;text-align: right;">次数：</span>
        <el-input style="width:50%;" v-model="num" placeholder="请输入次数"></el-input>
      </div>
      <div style="margin-bottom: 20px;">
        <span style="width: 200px;display: inline-block;text-align: right;">现价：</span>
        <el-input style="width:50%;" v-model="price" type="number" placeholder="请输入现价" min="0"></el-input>
      </div>
      <div style="margin-bottom: 20px;">
        <span style="width: 200px;display: inline-block;text-align: right;">原价：</span>
        <el-input style="width:50%;" v-model="originalPrice" type="number" placeholder="请输入原价" min="0"></el-input>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="releasNoticeTo()">确 定</el-button>
      </div>
    </el-dialog>
    <!-- 修改配置弹框 -->
    <el-dialog title="修改" :visible.sync="dialogFormVisible1" center>
      <el-form :model="form">
        <el-form-item label="名称：" :label-width="formLabelWidth">
          <el-input v-model="form.num" style="width:65%;"></el-input>
        </el-form-item>
        <el-form-item label="现价：" :label-width="formLabelWidth">
          <el-input v-model="form.price" type="number" style="width:65%;" min="0"></el-input>
        </el-form-item>
        <el-form-item label="原价：" :label-width="formLabelWidth">
          <el-input v-model="form.originalPrice" type="number" style="width:65%;" min="0"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible1 = false">取 消</el-button>
        <el-button type="primary" @click="amendoneNoticeTo()">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  export default {
    data() {
      return {
        size: 10,
        page: 1,
        totalnum: 0,
        totalnum2: 0,
        ids: '',
        content: '',
        activeName: 'first',
        tableDataLoading: false,
        dialogFormVisible: false,
        dialogFormVisible1: false,
        dialogFormVisible2: false,
        dialogFormVisible3: false,
        memberGrade: '',
        num: '',
        price: '',
        originalPrice: '',
        vipNameType: 0,
        formLabelWidth: '200px',
        checkBoxData: [], //多选框选择的值
        tableData: [],
        configData: {},
        form: {
          id: '',
          num: '',
          price: 0.00,
          originalPrice: 0.00,
          vipNameType: 0,
        },
        form2: {
          picture: '',
        },
      }
    },
    methods: {
      changeInput() {
        var pattern = /^[1-9][1-9]*$/ // 正整数的正则表达式
        // 不符合正整数时
        if (!pattern.test(this.memberGrade)) {
          // input 框绑定的内容为空
          this.memberGrade = ''
        }
      },
      deletes(row) {
        this.$confirm(`确定删除此条信息?`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.$http({
            url: this.$http.adornUrl('admin/recommend/delete'),
            method: 'get',
            params: this.$http.adornParams({
              'id': row.id
            })
          }).then(({
            data
          }) => {
			  if(data.code==0){
				  this.$message({
				    message: '删除成功',
				    type: 'success',
				    duration: 1500,
				    onClose: () => {
				      this.dataSelect()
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
        }).catch(() => {})
      },
      handleAvatarSuccess1(file) {
        this.memberIcon = file.data;
      },
      handleAvatarSuccess2(file) {
        this.memberImg = file.data;
      },
      handleAvatarSuccess3(file) {
        this.form.memberIcon = file.data;
      },
      handleAvatarSuccess4(file) {
        this.form.memberImg = file.data;
      },
      handleSizeChange(val) {
        this.size = val
        this.dataSelect()
      },
      handleCurrentChange(val) {
        this.page = val
        this.dataSelect()
      },
      // 图片预览
      lookMember(rows) {
        this.dialogFormVisible2 = true
        this.form2.picture = rows.picture
      },
      selectTrigger() {
        this.page = 1
        this.size = 5
        this.dataSelect()
      },
      addNotice() {
		  this.num = ''
		  this.price = ''
			this.originalPrice = ''
        this.dialogFormVisible = true
      },
      //添加会员配置
      releasNoticeTo() {

        if (this.num === '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入次数',
            type: 'warning'
          });
          return
        }

        if (this.price === '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入价格',
            type: 'warning'
          });
          return
        }
        this.$http({
          url: this.$http.adornUrl('admin/recommend/save'),
          method: 'get',
          // data: this.$http.adornData({
			params: this.$http.adornParams({
            'num': this.num,
            'price': this.price,
						'originalPrice':this.originalPrice,
          })
        }).then(({
          data
        }) => {
			if(data.code==0){
				this.dialogFormVisible = false
				this.$message({
				  message: '操作成功',
				  type: 'success',
				  duration: 1500,
				  onClose: () => {
				    
				    this.dataSelect()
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
      // 修改配置弹框
      amendone(index, rows) {
        this.dialogFormVisible1 = true
        this.form.id = rows.id
        this.form.num = rows.num
        this.form.price = rows.price
				this.form.originalPrice = rows.originalPrice

      },
      // 修改配置
      amendoneNoticeTo() {

        if (this.form.num == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入会员名称',
            type: 'warning'
          });
          return
        }
        if (this.form.price == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入价格',
            type: 'warning'
          });
          return
        }


        this.$http({
          url: this.$http.adornUrl('admin/recommend/update'),
          method: 'post',
          data: this.$http.adornData({
            'id': this.form.id,
            'num': this.form.num,
            'price': this.form.price,
						'originalPrice':this.form.originalPrice,
          })
        }).then(({
          data
        }) => {
          if (data && data.code === 0) {
            this.dialogFormVisible1 = false
            this.$message({
              message: '操作成功',
              type: 'success',
              duration: 1500,
              onClose: () => {
                this.dataSelect()
              }
            })
          } else {
            this.$message.error(data.msg)
          }
        })
      },
	  shuaxin(){
		  this.dataSelect()
	  },
      // 获取数据列表
      dataSelect() {
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl('admin/recommend/page'),
          method: 'get',
          params: this.$http.adornParams({
            'page': this.page,
            'limit': this.size,
          })
        }).then(({
          data
        }) => {
          this.tableDataLoading = false
          let returnData = data.data
          this.configData = returnData
          this.totalnum2 = returnData.totalElements
        })
      },
    },
    mounted() {
      this.dataSelect()
    }
  }
</script>

<style scoped="scoped">
  .nf-list-page {
    padding: 0;
    overflow-x: hidden;
  }

  .nf-filter-row {
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    gap: 12px;
  }

  .nf-filter-actions {
    display: inline-flex;
    align-items: center;
    flex-wrap: wrap;
    gap: 8px;
  }

  .nf-table-card__footer {
    display: flex;
    justify-content: center;
    padding-top: 12px;
    margin-top: 4px;
  }

  .nf-data-table >>> .el-table__header th {
    background: var(--nf-sidebar-bg-alt, #f7f8fa);
    color: var(--nf-text-primary, #1a2433);
    font-weight: 500;
  }
</style>
