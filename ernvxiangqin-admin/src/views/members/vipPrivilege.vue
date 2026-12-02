<template>
  <div class="nf-list-page">
    <div class="nf-page-hero">
      <span class="nf-page-hero__badge">超级推荐</span>
      <h2 class="nf-page-hero__title">超级推荐特权</h2>
      <p class="nf-page-hero__desc">管理超级推荐特权展示项，支持添加、修改与删除，配置特权图片、名称、副标题与排序</p>
    </div>

    <div class="nf-filter-card">
      <div class="nf-filter-card__head">
        <i class="el-icon-setting"></i>
        <span>操作</span>
      </div>
      <div class="nf-filter-row">
        <div class="nf-filter-actions">
          <el-button type="primary" icon="el-icon-refresh" @click="select">刷新</el-button>
          <el-button type="primary" icon="el-icon-plus" :disabled="!isAuth('vipPrivilegeTj:add')"
            @click="addNotice">添加</el-button>
        </div>
      </div>
    </div>

    <div class="nf-table-card">
      <el-table v-loading="tableDataLoading" :data="tableData.records" class="nf-data-table">
        <el-table-column prop="id" label="编号" width="80">
        </el-table-column>
        <el-table-column prop="privilegeImg" label="图片">
          <template slot-scope="scope">
            <img :src="scope.row.privilegeImg" class="nf-table-thumb" width="60" height="60" />
          </template>
        </el-table-column>
        <el-table-column prop="privilegeName" label="特权名称">
        </el-table-column>
        <el-table-column prop="privilegeContent" label="副标题">
        </el-table-column>
        <el-table-column prop="sort" label="排序">
        </el-table-column>
        <el-table-column label="操作" width="180">
          <template slot-scope="scope">
            <el-button type="primary" :disabled="!isAuth('vipPrivilegeTj:update')"
              @click="amendBanner(scope.row)">修改
            </el-button>
            <el-button type="danger" :disabled="!isAuth('vipPrivilegeTj:delete')" @click="deletes(scope.row)">删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="nf-table-card__footer">
        <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
          :page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
          layout="total,sizes, prev, pager, next,jumper" :total="tableData.total">
        </el-pagination>
      </div>
    </div>

    <el-dialog :title="title" :visible.sync="dialogFormVisible" center>
      <div style="margin-bottom: 10px;display: flex;">
        <span style="width: 200px;display: inline-block;text-align: right;">图片：</span>
        <div style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
          <el-upload
            class="avatar-uploader"
            v-model="privilegeImg"
            :action="$http.adornUrlUp('alioss/upload')"
            :show-file-list="false"
            :on-success="handleAvatarSuccess"
            >
            <img v-if="privilegeImg" :src="privilegeImg" class="avatar" style="border-radius: 6px;width: 148px;height: 148px;"/>
            <i v-else class="el-icon-plus avatar-uploader-icon"></i>
          </el-upload>
        </div>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
        <el-input style="width:50%;" v-model="privilegeName" placeholder="请输入名称"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">副标题：</span>
        <el-input style="width:50%;" v-model="describes" placeholder="请输入副标题"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
        <el-input style="width:50%;" v-model="sort" placeholder="请输入排序" onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')"></el-input>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="addNoticeTo()">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  export default {
    data() {
      return {
        page:1,
        limit:10,
        tableDataLoading: true,
        dialogFormVisible:false,
        tableData: [],
        privilegeName:'',
        privilegeImg:'',
        id:'',
        describes:'',
        sort:'',
        title:'添加',
        state:'',
        openValue: 1,
        closeValue: 2,
      }
    },
    methods: {
      select(){
        this.page = 1
        this.dataSelect()
      },
      // 获取数据列表
      dataSelect() {
        this.tableDataLoading = true
        this.$http({
         url: this.$http.adornUrl('admin/recommendPrivilege/page'),
         method: 'get',
         params: this.$http.adornParams({
          'page':this.page,
          'limit':this.limit,
         })
        }).then(({
          data
        }) => {
          if (data && data.code === 0) {
            console.log('会员列表',data)
            this.tableDataLoading = false
            let returnData = data.data;
            this.tableData = returnData;
          }

        })
      },
      //上传成功
      handleAvatarSuccess(file) {
        this.privilegeImg= file.data
      },
      addNotice(){
        this.privilegeImg = ''
        this.id = ''
        this.privilegeName=''
        this.describes = ''
        this.sort = ''
        this.title ='添加'
        this.dialogFormVisible = true
      },
      handleCurrentChange(val){
        this.page = val
        this.dataSelect()
      },
      handleSizeChange(val){
        this.limit = val
        this.dataSelect()
      },
      // 添加banner图
      addNoticeTo(){
        if (this.privilegeImg == '') {
            this.$notify({
                title: '提示',
                duration: 1800,
                message: '请上传图片',
                type: 'warning'
            });
            return
        }
        if (this.privilegeName == '') {
            this.$notify({
                title: '提示',
                duration: 1800,
                message: '请输入名称',
                type: 'warning'
            });
            return
        }
        if(this.describes==''||this.describes==null){
          this.$notify({
              title: '提示',
              duration: 1800,
              message: '请输入副标题',
              type: 'warning'
          });
          return
        }

        if(this.title=='添加'){
          var url = 'admin/recommendPrivilege/save'
          this.$http({

            url: this.$http.adornUrl(url),
            method: 'get',
            params: this.$http.adornParams({
              'privilegeImg': this.privilegeImg,
              'privilegeName': this.privilegeName,
              'sort': this.sort,
              'id':this.id,
              'privilegeContent':this.describes
            })
          }).then(({data}) => {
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
        }else{
          var url = 'admin/recommendPrivilege/update'
          this.$http({

            url: this.$http.adornUrl(url),
            method: 'post',
            data: this.$http.adornData({
              'privilegeImg': this.privilegeImg,
              'privilegeName': this.privilegeName,
              'sort': this.sort,
              'id':this.id,
              'privilegeContent':this.describes
            })
          }).then(({data}) => {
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
        }

      },
      // 修改
      amendBanner(rows){

        this.dialogFormVisible = true
        this.privilegeImg = rows.privilegeImg
        this.id = rows.id
        this.sort = rows.sort
        this.privilegeName = rows.privilegeName
        this.describes = rows.privilegeContent
        this.title = '修改'
      },
      //删除一级
      deletes(row) {
        let delid = row.id
        this.$confirm(`确定删除此条信息?`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.$http({
           url: this.$http.adornUrl('admin/recommendPrivilege/delete'),
           method: 'get',
           params: this.$http.adornParams({
             'id':row.id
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
      // 是否启用
      change(val, row) {
        this.$http({
          url: this.$http.adornUrl(`banner/updateBannerStateById?id=${row.id}`),
          method: 'post',
          params: this.$http.adornParams({})
        }).then(({
          data
        }) => {
          if(data.code==0){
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
                this.dataSelect()
              }
            })
          }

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

  .nf-table-thumb {
    border-radius: 6px;
    object-fit: cover;
    vertical-align: middle;
  }

  .avatar-uploader {
    border: 1px dashed #d9d9d9;
    border-radius: 6px;
    cursor: pointer;
    position: relative;
    overflow: hidden;
    border-color: #ff76a1;
    width: 148px;
    height: 148px;
  }

  .el-upload:hover {
    border-color: #ff76a1;
  }

  .avatar-uploader-icon {
    font-size: 28px;
    color: #8c939d;
    width: 148px;
    height: 148px;
    line-height: 148px;
    text-align: center;
  }

  .avatar {
    width: 148px;
    height: 148px;
    display: block;
  }
</style>
