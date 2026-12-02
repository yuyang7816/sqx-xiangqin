<template>
	<div class="nf-list-page">
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">用户资料</span>
			<h2 class="nf-page-hero__title">用户资料列表</h2>
			<p class="nf-page-hero__desc">管理用户提交的相亲资料信息，支持多维度筛选、添加、修改、导出与展示状态控制</p>
		</div>

		<div class="nf-filter-card">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>
				<span>筛选条件</span>
			</div>
			<div class="nf-filter-row">
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">状态</span>
					<el-select v-model="status" class="nf-filter-item__control" @change="select()">
						<el-option v-for="(item,index) in statesnum" :key="index" :label="item.label"
							:value="item.value">
						</el-option>
					</el-select>
				</div>
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">是否展示</span>
					<el-select v-model="IsShowT" class="nf-filter-item__control" @change="select()">
						<el-option v-for="(item,index) in statesnumz" :key="index" :label="item.label"
							:value="item.value">
						</el-option>
					</el-select>
				</div>
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">真实姓名</span>
					<el-input v-model="dataTitleT" class="nf-filter-item__control" placeholder="请输入真实姓名"
						@keydown.enter.native="select">
					</el-input>
				</div>
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">公司名称</span>
					<el-input v-model="corporateNameT" class="nf-filter-item__control" placeholder="请输入公司名称"
						@keydown.enter.native="select">
					</el-input>
				</div>
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">职业</span>
					<el-input v-model="careerT" class="nf-filter-item__control" placeholder="请输入职业"
						@keydown.enter.native="select">
					</el-input>
				</div>
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">学历</span>
					<el-select v-model="educationT" class="nf-filter-item__control" @change="select()">
						<el-option v-for="item in xlData" :key="item.value" :label="item.value" :value="item.value">
						</el-option>
					</el-select>
				</div>
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">月收入</span>
					<el-select v-model="incomeT" class="nf-filter-item__control" @change="select()">
						<el-option v-for="item in ysrData" :key="item.value" :label="item.value" :value="item.value">
						</el-option>
					</el-select>
				</div>
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">所在城市</span>
					<el-input class="nf-filter-item__control" @keydown.enter.native="select" clearable
						placeholder="请输入所在城市" v-model="cityT"></el-input>
				</div>
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">婚姻状态</span>
					<el-select v-model="marriageStatusT" class="nf-filter-item__control" @change="select()">
						<el-option v-for="(item,index) in marriageStatusnum" :key="index" :label="item.label"
							:value="item.value">
						</el-option>
					</el-select>
				</div>
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">购车情况</span>
					<el-select v-model="vehicleT" class="nf-filter-item__control" @change="select()">
						<el-option v-for="(item,index) in hasHousenum" :key="index" :label="item.label"
							:value="item.value">
						</el-option>
					</el-select>
				</div>
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">有无房产</span>
					<el-select v-model="hasHouseT" class="nf-filter-item__control" @change="select()">
						<el-option v-for="(item,index) in hasHousenum" :key="index" :label="item.label"
							:value="item.value">
						</el-option>
					</el-select>
				</div>
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">性别</span>
					<el-select v-model="sexT" class="nf-filter-item__control" @change="select()">
						<el-option v-for="(item,index) in sexum" :key="index" :label="item.label" :value="item.value">
						</el-option>
					</el-select>
				</div>
				<div class="nf-filter-item nf-filter-item--age">
					<span class="nf-filter-item__label">年龄</span>
					<el-input class="nf-filter-item__control nf-filter-item__control--short" @keydown.enter.native="select"
						clearable placeholder="最小年龄" v-model="minAge"></el-input>
					<span class="nf-filter-item__sep">~</span>
					<el-input class="nf-filter-item__control nf-filter-item__control--short" @keydown.enter.native="select"
						clearable placeholder="最大年龄" v-model="maxAge"></el-input>
				</div>
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">开始时间</span>
					<el-date-picker class="nf-filter-item__control nf-filter-item__control--date" v-model="startTime"
						align="right" type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd"
						placeholder="选择开始时间">
					</el-date-picker>
				</div>
				<div class="nf-filter-item">
					<span class="nf-filter-item__label">截止时间</span>
					<el-date-picker class="nf-filter-item__control nf-filter-item__control--date" v-model="endTime"
						align="right" type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd"
						placeholder="选择截止时间">
					</el-date-picker>
				</div>
			</div>
			<div class="nf-filter-row nf-filter-row--actions">
				<div class="nf-filter-actions">
					<el-button type="primary" icon="el-icon-search" @click="select">查询</el-button>
					<el-button type="primary" icon="el-icon-refresh" @click="cleans">重置</el-button>
					<el-button type="primary" icon="el-icon-plus" :disabled="!isAuth('autonym:add')"
						@click="addBtn(1)">添加</el-button>
					<el-button type="warning" icon="el-icon-download" @click="exportBtn"
						:disabled="!isAuth('autonym:daochu')">导出Excel</el-button>
				</div>
			</div>
			<p class="nf-export-tip">* 导出提示：导出数据前请进行时间或者状态等筛选，否则导出数据量过多易出现卡顿或系统崩溃</p>
		</div>

		<el-tabs v-model="activeName" class="nf-tabs-bar" @tab-click="handleClick">
			<el-tab-pane label="资料列表" name="first">
				<div class="nf-table-card">
				<el-table v-loading="tableDataLoading" :data="tableData.records" class="nf-data-table">
					<el-table-column label="编号" prop="dataId" width="80" fixed="left">
					</el-table-column>
					<!-- <el-table-column label="推荐状态" prop="createTime" fixed="left">
						<template slot-scope="scope">
							<el-switch :disabled="scope.row.status===3" v-model="scope.row.isRecommend"
								active-color="#13ce66" inactive-color="#ff4949" :active-value="1" inactive-value="0"
								@change="change(e,scope.row.dataId)">
							</el-switch>
						</template>
					</el-table-column> -->
					<el-table-column label="真实姓名" prop="realName" width="160">
						<template slot-scope="scope">
							<span class="nf-link" @click="updates(scope.row)">{{
									scope.row.realName ? scope.row.realName : '未绑定'
								}}</span>
						</template>
					</el-table-column>
					<el-table-column label="性别" prop="sex">
						<template slot-scope="scope">
							<span v-if="scope.row.sex==1">男</span>
							<span v-if="scope.row.sex==2">女</span>
						</template>
					</el-table-column>
					<el-table-column label="年龄" prop="age">
					</el-table-column>
					<el-table-column label="生日" prop="birthday" width="160">
					</el-table-column>
					<el-table-column label="身高" prop="userHeight">
					</el-table-column>
					<el-table-column label="体重" prop="userWeight">
					</el-table-column>
					<el-table-column label="体型" prop="somatotype">
					</el-table-column>
					<el-table-column label="学历" prop="education">
					</el-table-column>
					<el-table-column label="职业" prop="career">
					</el-table-column>
					<el-table-column label="公司名称" prop="corporateName" width="160">
					</el-table-column>
					<el-table-column label="户籍地" prop="homeProvince" width="200">
						<template slot-scope="scope">
							<span>{{ scope.row.homeProvince + '' + scope.row.homeCity + '' + scope.row.homeCounty }}</span>
						</template>
					</el-table-column>
					<el-table-column label="所在地" prop="locationProvince" width="200">
						<template slot-scope="scope">
							<span>{{ scope.row.locationProvince + '' + scope.row.locationCity + '' + scope.row.locationCounty }}</span>
						</template>
					</el-table-column>
					<el-table-column label="年收入" prop="income">
					</el-table-column>
					<el-table-column label="婚姻状态" prop="marriageStatus">
						<template slot-scope="scope">
							<span v-if="scope.row.marriageStatus==1">未婚</span>
							<span v-if="scope.row.marriageStatus==2">离异</span>
							<span v-if="scope.row.marriageStatus==3">丧偶</span>
						</template>
					</el-table-column>
					<el-table-column label="有无房产" prop="hasHouse">
						<template slot-scope="scope">
							<span v-if="scope.row.hasHouse==1">有</span>
							<span v-else>无</span>
						</template>
					</el-table-column>
					<el-table-column label="购车情况" prop="vehicle">
						<template slot-scope="scope">
							<span v-if="scope.row.vehicle==1">有</span>
							<span v-else>无</span>
						</template>
					</el-table-column>
					<el-table-column label="关于我" prop="myIntro" width="200">
					</el-table-column>
					<el-table-column label="兴趣爱好" prop="interest" width="200">
					</el-table-column>
					<el-table-column label="择偶年龄要求" prop="ageCond">
					</el-table-column>
					<el-table-column label="择偶身高要求" prop="heightCond">
					</el-table-column>
					<el-table-column label="择偶学历要求" prop="educationCond">
					</el-table-column>
					<el-table-column label="择偶年收入要求" prop="yearIncomeCond">
					</el-table-column>
					<el-table-column label="择偶居住地要求" prop="locationProvinceCond" width="200">
						<template slot-scope="scope">
							<span>{{ scope.row.locationProvinceCond + '' + scope.row.locationCityCond + '' + scope.row.locationCountyCond }}</span>
						</template>
					</el-table-column>
					<el-table-column label="择偶婚姻要求" prop="marriageCond">
						<template slot-scope="scope">
							<span>{{scope.row.marriageCond}}</span>
						<!-- 	<span v-if="scope.row.marriageCond==2">离异</span>
							<span v-if="scope.row.marriageCond==3">丧偶</span> -->
						</template>
					</el-table-column>
					<el-table-column label="择偶购房要求" prop="houseCond">
						<template slot-scope="scope">
							<span v-if="scope.row.houseCond==1">有</span>
							<span v-else>无</span>
						</template>
					</el-table-column>
					<el-table-column label="择偶购车要求" prop="carCond">
						<template slot-scope="scope">
							<span v-if="scope.row.carCond==1">有</span>
							<span v-else>无</span>
						</template>
					</el-table-column>
					<el-table-column label="父母居住地" prop="patriarchProvince" width="200">
						<template slot-scope="scope">
							<span>{{ scope.row.patriarchProvince + '' + scope.row.patriarchCity + '' + scope.row.patriarchCounty }}</span>
						</template>
					</el-table-column>
					<el-table-column label="父母年收入" prop="patriarchYearIncome">
					</el-table-column>
					<el-table-column label="父母学历" prop="patriarchEdu">
					</el-table-column>
					<el-table-column label="父亲职业" prop="fatherCareer">
					</el-table-column>
					<el-table-column label="母亲职业" prop="montherCareer">
					</el-table-column>
					<el-table-column label="联系方式" prop="wxNumber" width="160">
					</el-table-column>
					<!-- <el-table-column label="曝光值" prop="fraction">
					</el-table-column> -->
					<el-table-column label="形象照" prop="userImg" width="230">
						<template slot-scope="scope">
							<div v-if="scope.row.userImg == null || scope.row.userImg == ''">
								暂无图片
							</div>
							<div v-if="scope.row.userImg">
								<el-popover v-for="(item,index) in scope.row.userImg.split(',')" :key="index"
									placement="top-start" style="margin-right: 5px" title="" trigger="hover">
									<img slot="reference" :src="item" alt=""
										style="width: 50px; height: 50px;margin: 3px;">
									<img :src="item" alt="" style="width: 300px; height: auto">
								</el-popover>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="创建时间" prop="createTime" width="160">
					</el-table-column>
					<el-table-column label="是否展示" prop="isShow" fixed="right">
						<template slot-scope="scope">
							<el-switch v-model="scope.row.isShow" @change="changeZs(scope.row.isShow,scope.row)"
								:active-value="openValue" :inactive-value="closeValue" active-color="#13ce66"
								inactive-color="#ff4949">
							</el-switch>
						</template>
					</el-table-column>
					<el-table-column label="状态" prop="dataStatus" fixed="right">
						<template slot-scope="scope">
							<el-switch v-model="scope.row.dataStatus" @change="changeTj(scope.row.dataStatus,scope.row)"
								:active-value="openValue" :inactive-value="closeValue" active-color="#13ce66"
								inactive-color="#ff4949">
							</el-switch>
						</template>
					</el-table-column>
					<!-- <el-table-column fixed='right' label="状态" prop="dataStatus" width="80">
						<template slot-scope="scope">
							<span v-if="scope.row.dataStatus == 0">下架</span>
							<span v-if="scope.row.dataStatus == 1">正常</span>

						</template>
					</el-table-column> -->

					<el-table-column fixed='right' label="操作" width="200">
						<template slot-scope="scope">
							<!-- <el-button :disabled="scope.row.status !== 1 || !isAuth('autonym:jujue')" size="mini"
								style='margin:5px;' type="primary" @click="refuseClick(scope.row)">
								拒绝
							</el-button>
							<el-button :disabled="scope.row.status !== 1 || !isAuth('autonym:tongguo')" size="mini"
								style='margin:5px;' type="primary" @click="passClicks(scope.row)">通过
							</el-button> -->


							<!-- <el-button size="mini" type="primary" plain style='margin:5px;'
								:disabled="!isAuth('autonym:fengjin')" @click="updateBans(scope.row)">修改曝光值</el-button> -->
							<el-button size="mini" type="primary" style='margin:5px;'
								@click="addBtn(2,scope.row)" :disabled="!isAuth('autonym:update')">修改
							</el-button>
							<!-- <el-button size="mini" type="primary" plain style='margin:5px;'
								:disabled="!isAuth('autonym:fengjin')"
								@click="baoguangzhiBans(scope.row)">曝光值明细</el-button> -->
							<el-button size="mini" plain style='margin:5px;' type="danger"
								@click="deleteBtn(scope.row)" :disabled="!isAuth('autonym:delete')">删除
							</el-button>
							<!-- <el-button size="mini" type="danger" style='margin:5px;'  v-if="scope.row.status == 2"
								:disabled="!isAuth('autonym:fengjin')" @click="updateBans(scope.row)">封禁</el-button>
							<el-button size="mini" type="danger" style='margin:5px;' plain v-if="scope.row.status == 4"
								:disabled="!isAuth('autonym:fengjin')" @click="updateBansJ(scope.row)">解封</el-button> -->
						</template>
					</el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination :current-page="page" :page-size="limit" :page-sizes="[10, 20, 30, 50, 100]"
						:total="tableData.total" layout="total,sizes, prev, pager, next,jumper"
						@size-change="handleSizeChange" @current-change="handleCurrentChange">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
		</el-tabs>
			<!-- 审核拒绝弹框 -->
			<el-dialog :visible.sync="dialogFormVisible" center title="审核拒绝">
				<div style="margin-bottom: 10px;">
					<span
						style="width: 200px;display: inline-block;text-align: right;position: relative;top: -70px;">拒绝理由：</span>
					<el-input v-model="content" :rows="4" placeholder="请输入拒绝理由" style="width:50%;" type="textarea">
					</el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible = false">取 消</el-button>
					<el-button type="primary" @click="refuseto()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 添加、修改弹框 -->
			<el-dialog :title="titles" :visible.sync="dialogFormVisibleR" center width="80%">
				<div style="margin-bottom: 10px;" v-if="dataId==''">
					<span style="width: 200px;display: inline-block;text-align: right;">发布人：</span>
					<el-input v-model="nickName1" @focus="userselect" style="width:50%;" placeholder="请选择发布人">
					</el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">真实姓名：</span>
					<el-input style="width:50%;" v-model="realName" type="text" placeholder="请输入真实姓名"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">性别：</span>
					<el-radio-group v-model="sex">
						<el-radio :label="1">男</el-radio>
						<el-radio :label="2">女</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">有无房产：</span>
					<el-radio-group v-model="hasHouse">
						<el-radio :label="0">无</el-radio>
						<el-radio :label="1">有</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">购车情况：</span>
					<el-radio-group v-model="vehicle">
						<el-radio :label="0">无</el-radio>
						<el-radio :label="1">有</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">婚姻状况：</span>
					<el-radio-group v-model="marriageStatus">
						<el-radio :label="1">未婚</el-radio>
						<el-radio :label="2">离异</el-radio>
						<el-radio :label="3">丧偶</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">生日：</span>
					<el-date-picker style="width: 50%;" v-model="birthday" align="right" type="date" format="yyyy-MM-dd"
						value-format="yyyy-MM-dd" placeholder="选择日期">
					</el-date-picker>
				</div>

				<!-- <div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">星座：</span>
					<el-select v-model="starSign" style="width:50%;">
						<el-option v-for="item in xmlxData" :key="item.value" :label="item.value" :value="item.value">
						</el-option>
					</el-select>&nbsp;&nbsp;
				</div> -->
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">年龄：</span>
					<el-input style="width:50%;" v-model="age" type="number" placeholder="请输入年龄"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">身高：</span>
					<el-input style="width:50%;" v-model="userHeight" type="number" placeholder="请输入身高"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">体重：</span>
					<el-input style="width:50%;" v-model="userWeight" type="number" placeholder="请输入体重"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">体型：</span>
					<el-select v-model="somatotype" style="width:50%;">
						<el-option v-for="item in xmlxData" :key="item.value" :label="item.value" :value="item.value">
						</el-option>
					</el-select>
				</div>
				
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">学历：</span>
					<el-select v-model="education" style="width:50%;">
						<el-option v-for="item in xlData" :key="item.value" :label="item.value" :value="item.value">
						</el-option>
					</el-select>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">职业：</span>
					<el-input style="width:50%;" v-model="career" type="text" placeholder="请输入职业"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">公司名称：</span>
					<el-input style="width:50%;" v-model="corporateName" type="text" placeholder="请输入公司名称"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">家乡省市区：</span>
					<el-cascader style="width:50%" size="large" :options="options" ref="cascaderAddrJx" filterable
						remote v-model="storeAddressJx" :placeholder="storeAddreJx" @change="handleChangeJx"
						:value="storeAddressJx">
					</el-cascader>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">所在地省市区：</span>
					<el-cascader style="width:50%" size="large" :options="options" ref="cascaderAddr" filterable remote
						v-model="storeAddress" :placeholder="storeAddre" @change="handleChangeSzd"
						:value="storeAddress">
					</el-cascader>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">月收入：</span>
					<el-select v-model="income" style="width:50%;">
						<el-option v-for="item in ysrData" :key="item.value" :label="item.value" :value="item.value">
						</el-option>
					</el-select>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">联系方式：</span>
					<el-input style="width:50%;" v-model="wxNumber" type="text" placeholder="请输入联系方式"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">关于我：</span>
					<el-input style="width:50%;" v-model="myIntro" type="textarea" :rows="3"
						placeholder="请输入关于我的"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">兴趣爱好：</span>
					<el-input style="width:50%;" v-model="interest" type="textarea" :rows="3" placeholder="请输入兴趣爱好"></el-input>
				</div>
				<div style="margin-bottom: 10px;display: flex;align-items: center;">
					<span style="width: 200px;display: inline-block;text-align: right;">个人形象：</span>
					<div style="display: flex;flex-wrap: wrap;">
						<div class="imgs" v-for="(item,index) in userImg" :key="index">
							<img width="100%" class="images" height="100%" :src="item" alt="">
							<span class="dels">
								<i class="el-icon-delete" @click="clear1(index)"></i>
							</span>
						</div>
						<div class="imgs">
							<el-upload :action="$http.adornUrl('alioss/upload')" list-type="picture-card"
								:show-file-list="false" :on-success="handleUploadSuccess3" :on-progress="onprogress1">
								<el-progress v-if="percentage1>0 && percentage1<100" type="circle"
									:percentage="percentage1"></el-progress>
								<i v-else class="el-icon-plus"></i>
							</el-upload>
						</div>
					</div>
				</div>

				<div style="font-size: 18px;margin-left: 100px;font-weight: 600;line-height: 40px;color: #999;">择偶要求
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">年龄要求：</span>
					<el-input style="width:50%;" v-model="ageCond" placeholder="请输入年龄"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">身高要求：</span>
					<el-input style="width:50%;" v-model="heightCond" placeholder="请输入身高"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">婚姻要求：</span>
					<!-- <el-radio-group v-model="marriageCond">
						<el-radio :label="1">未婚</el-radio>
						<el-radio :label="2">离异</el-radio>
						<el-radio :label="3">丧偶</el-radio>
					</el-radio-group> -->
					<el-checkbox-group v-model="marriageCond" style="display: inline-block;">
						<el-checkbox label="未婚">未婚</el-checkbox>
						<el-checkbox label="离异">离异</el-checkbox>
						<el-checkbox label="丧偶">丧偶</el-checkbox>
					    <!-- <el-checkbox v-for="item in xmlxData" :key="item.value"  :label="item.value">{{item.value}}</el-checkbox> -->
					  </el-checkbox-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">学历要求：</span>
					<el-select v-model="educationCond" style="width:50%;">
						<el-option v-for="item in xlData" :key="item.value" :label="item.value" :value="item.value">
						</el-option>
					</el-select>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">年收入要求：</span>
					<el-select v-model="yearIncomeCond" style="width:50%;">
						<el-option v-for="item in ysrData" :key="item.value" :label="item.value" :value="item.value">
						</el-option>
					</el-select>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">居住地要求：</span>
					<el-cascader style="width:50%" size="large" :options="options" ref="cascaderAddrJzd" filterable remote
						v-model="storeAddressJzd" :placeholder="storeAddreJzd" @change="handleChangeJzd"
						:value="storeAddressJzd">
					</el-cascader>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">购房要求：</span>
					<el-radio-group v-model="houseCond">
						<el-radio :label="0">无</el-radio>
						<el-radio :label="1">有</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">购车要求：</span>
					<el-radio-group v-model="carCond">
						<el-radio :label="0">无</el-radio>
						<el-radio :label="1">有</el-radio>
					</el-radio-group>
				</div>
				<div style="font-size: 18px;margin-left: 100px;font-weight: 600;line-height: 40px;color: #999;">父母信息
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">家长居住地：</span>
					<el-cascader style="width:50%" size="large" :options="options" ref="cascaderAddrFm" filterable remote
						v-model="storeAddressFm" :placeholder="storeAddreFm" @change="handleChangeFm"
						:value="storeAddressFm">
					</el-cascader>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">父母年收入：</span>
					<el-select v-model="patriarchYearIncome" style="width:50%;">
						<el-option v-for="item in ysrData" :key="item.value" :label="item.value" :value="item.value">
						</el-option>
					</el-select>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">父母学历：</span>
					<el-select v-model="patriarchEdu" style="width:50%;">
						<el-option v-for="item in xlData" :key="item.value" :label="item.value" :value="item.value">
						</el-option>
					</el-select>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">父亲职业：</span>
					<el-input style="width:50%;" v-model="fatherCareer" type="text" placeholder="请输入父亲职业"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">母亲职业：</span>
					<el-input style="width:50%;" v-model="montherCareer" type="text" placeholder="请输入母亲职业"></el-input>
				</div>
				
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisibleR = false">取 消</el-button>
					<el-button type="primary" @click="refusetoUp()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 用户列表 -->
			<el-dialog title="用户列表" :visible.sync="dialogFormVisible3" center>
				<div style="margin:2% 0;display: inline-block;">
					<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入手机号"
						v-model="phone1"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
					<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入昵称"
						v-model="nickName2"></el-input>
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclick">
						查询
					</el-button>
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclose">
						重置
					</el-button>
				</div>
				<el-table width="780px" v-loading="tableDataLoading4" :data="userIds.records">
					<el-table-column fixed prop="nickName" width="220" label="昵称">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{scope.row.userName ? scope.row.userName : '未设置'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="phone" width="220" label="手机号">
						<template slot-scope="scope">
							<span>{{scope.row.phone ? scope.row.phone : '未绑定'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" width="220" label="创建时间">
					</el-table-column>
					<el-table-column label="操作" fixed='right' width="120">
						<template slot-scope="scope">
							<el-button size="mini" type="primary" @click="confirm(scope.row)">确定
							</el-button>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
						:page-sizes="[5, 10, 15, 20]" :page-size="limitU" :current-page="pageU"
						layout="total,sizes, prev, pager, next,jumper" :total="userIds.total">
					</el-pagination>
				</div>
			</el-dialog>
			<el-dialog title="修改曝光值" :visible.sync="dialogVisibleBan" width="70%" center>
				<el-form ref="form" label-width="80px">
					<el-form-item label="类型">
						<el-radio-group v-model="types">
							<el-radio :label="1">添加</el-radio>
							<el-radio :label="2">减少</el-radio>
						</el-radio-group>
					</el-form-item>
					<el-form-item label="曝光值">
						<el-input v-model="banRemark" type="number" :min="0" placeholder="请输入曝光值"></el-input>
					</el-form-item>
				</el-form>
				<span slot="footer" class="dialog-footer">
					<el-button @click="dialogVisibleBan = false">取 消</el-button>
					<el-button type="primary" @click="updateBan()">确 定</el-button>
				</span>
			</el-dialog>
			<!-- 用户列表 -->
			<el-dialog title="曝光值明细" :visible.sync="dialogFormVisiblebgz" center width="80%">
				<div style="margin:2% 0;display: inline-block;">
					<div style="display: inline-block;margin:5px">
						<span>类型：</span>
						<el-select v-model="classify" style="width:150px;margin-left: 10px;" @change="userclickB()">
							<el-option v-for="(item,index) in classifyList" :key="index" :label="item.label"
								:value="item.value">
							</el-option>
						</el-select>&nbsp;&nbsp;
					</div>
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclickB">
						查询
					</el-button>
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="usercloseB">
						重置
					</el-button>
				</div>
				<el-table width="780px" v-loading="tableDataLoading4" :data="userIds.records">
					<el-table-column prop="detailId" width="80" label="编号">
					</el-table-column>
					<el-table-column prop="type" label="动态内容">
					</el-table-column>
					<el-table-column prop="classify" label="类型">
						<template slot-scope="scope">
							<span v-if="scope.row.classify==1">关注</span>
							<span v-if="scope.row.classify==2">取消关注</span>
							<span v-if="scope.row.classify==3">喜欢</span>
							<span v-if="scope.row.classify==4">取消喜欢</span>
							<span v-if="scope.row.classify==5">发布动态</span>
							<span v-if="scope.row.classify==6">删除动态</span>
							<span v-if="scope.row.classify==7">浏览增加</span>
							<span v-if="scope.row.classify==8">管理员增加</span>
							<span v-if="scope.row.classify==9">管理员减少</span>
						</template>
					</el-table-column>
					<el-table-column prop="sysUserName" label="管理员昵称">
					</el-table-column>
					<el-table-column prop="lastScore" label="上次曝光值">
					</el-table-column>
					<el-table-column prop="updateScore" label="修改数值">
					</el-table-column>
					<el-table-column prop="nextScore" label="修改后的曝光值">
					</el-table-column>
					<el-table-column prop="createTime" width="220" label="创建时间">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChange3" @current-change="handleCurrentChange3"
						:page-sizes="[5, 10, 15, 20]" :page-size="limitU" :current-page="pageU"
						layout="total,sizes, prev, pager, next,jumper" :total="userIds.total">
					</el-pagination>
				</div>
			</el-dialog>
	</div>
</template>

<script>
	import {
		provinceAndCityData,
		regionData,
		provinceAndCityDataPlus,
		regionDataPlus,
		CodeToText,
		TextToCode
	} from 'element-china-area-data'
	import {
		jsonp
	} from 'vue-jsonp'
	var geocoder, map, markersArray = [];
	export default {
		data() {
			return {
				limit: 10,
				page: 1,
				dataTitleT: '',
				starSignT: '',
				userNameT: '',
				phoneT: '',
				educationT: '',
				incomeT: '',
				corporateNameT: '',
				careerT: '',
				content: '',
				status: '',
				cityT: '',
				startTime: '',
				endTime: '',
				screen: 1,
				statesnum2: [{
						value: 1,
						label: '发布时间'
					},
					{
						value: 2,
						label: '浏览次数'
					}
				],
				statesnum: [{
						value: '',
						label: '全部'
					},
					{
						value: 0,
						label: '下架'
					},
					{
						value: 1,
						label: '正常'
					},
					// {
					// 	value: 2,
					// 	label: '上架中'
					// }, {
					// 	value: 3,
					// 	label: '已拒绝'
					// }, {
					// 	value: 4,
					// 	label: '已封禁'
					// }
				],
				IsShowT: '',
				statesnumz: [{
						value: '',
						label: '全部'
					},

					{
						value: 1,
						label: '是'
					},
					{
						value: 0,
						label: '否'
					},
				],
				vehicleT: '',
				hasHouseT: '',
				marriageStatusT: '',
				minAge: '',
				maxAge: '',
				sexT: '',
				marriageStatusnum: [{
					value: '',
					label: '全部'
				}, {
					value: 1,
					label: '未婚'
				}, {
					value: 2,
					label: '离异'
				}, {
					value: 3,
					label: '丧偶'
				}],

				hasHousenum: [{
					value: '',
					label: '全部'
				}, {
					value: 1,
					label: '有'
				}, {
					value: 0,
					label: '无'
				}],
				sexum: [{
					value: '',
					label: '全部'
				}, {
					value: 1,
					label: '男'
				}, {
					value: 2,
					label: '女'
				}],

				classIdT: '',
				classList: [{
					classId: '',
					className: '全部'
				}],

				nickName: '',
				activeName: 'first',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: {},
				checkBoxData: [], //多选框选择的值
				activeName: 'first',
				openValue: 1,
				closeValue: 0,
				// 添加、修改
				classListA: [],
				titles: '添加服务',
				dialogFormVisibleR: false,
				
				realName: '', //姓名
				userImg: [], //个人形象
				dataId: '',
				userId: '', //用户id
				sex: '', //性别 1男 2女
				age: '', //年龄
				birthday: "", //生日
				userHeight: '', //身高
				userWeight: '', //体重
				somatotype:'',//体型
				education: "", //学历
				career: "", //职业
				corporateName: "", //公司名称
				homeProvince: "", //户籍地-省
				homeCity: "", //户籍地-市
				homeCounty: "", //户籍地-县
				locationProvince: "", //所在地-省
				locationCity: "", //所在地-市
				locationCounty: "", //所在地-县
				income: "", //月收入
				marriageStatus: '', //婚姻状况 1未婚 2离异
				hasHouse: '', //有无房产 1有 0无
				vehicle: '', //购车情况 1有 0无
				myIntro: '', //关于我
				interest: "", //兴趣爱好
				wxNumber: "", //联系方式
				ageCond:'',//择偶年龄要求
				heightCond:'',//择偶身高要求
				educationCond:'',//择偶学历要求
				yearIncomeCond:'',//择偶年收入要求
				locationProvinceCond:'',//择偶居住地-省
				locationCityCond: "", //择偶居住地-市
				locationCountyCond: "", //择偶居住地-县
				marriageCond:[],//择偶婚姻要求 1未婚 2离异 3丧偶
				houseCond:'',//择偶购房要求 1有 0无
				carCond:'',//择偶购房要求 1有 0无
				patriarchProvince:'',//父母居住地-省
				patriarchCity:'',//父母居住地-市
				patriarchCounty:'',//父母居住地-县
				patriarchYearIncome:'',//父母年收入
				patriarchEdu:'',//父母学历
				fatherCareer:'',//父亲职业
				montherCareer:'',//母亲职业
				
				storeAddress: [],
				storeAddressJzd: [],
				storeAddressJx: [],
				storeAddressFm: [],
				storeAddre: '请选择城市',
				storeAddreJx: '请选择城市',
				storeAddreFm: '请选择城市',
				storeAddreJzd: '请选择城市',
				options: regionData,
				
				
				feelingAngle: "", //感情观
				idealAspect: "", //心仪的TA
				
				dataStatus: '', //资料状态 0下架 1正常
				fraction: '', //权重分数
				lng: '', //经度
				lat: '', //纬度
				longitude: '', //维度
				latitude: '', //经度


				classId: '', //分类id
				phone: '', //联系方式
				label: [], //标签
				province: '', //省
				city: '', //市
				county: '', //县
				percentage1: 0,
				
				bq: '',
				dialogFormVisible3: false,
				tableDataLoading4: false,
				phone1: '',
				nickName2: '',
				limitU: 10,
				pageU: 1,
				userIds: {},
				nickName1: '',
				userIdss: '',
				dialogVisibleBan: false,
				banRemark: '',
				shopId: '',
				types: 1,
				xmlxData: [],
				xlData: [],
				ysrData: [],
				dialogFormVisiblebgz: false,
				classify: '', //操作类型 1关注 2取消关注 3喜欢 4取消喜欢 5发布动态 6删除动态 7浏览增加  8管理员增加 9管理员减少
				classifyList: [{
					value: '',
					label: '全部'
				}, {
					value: 1,
					label: '关注'
				}, {
					value: 2,
					label: '取消关注'
				}, {
					value: 3,
					label: '喜欢'
				}, {
					value: 4,
					label: '取消喜欢'
				}, {
					value: 5,
					label: '发布动态'
				}, {
					value: 6,
					label: '删除动态'
				}, {
					value: 7,
					label: '浏览增加'
				}, {
					value: 8,
					label: '管理员增加'
				}, {
					value: 9,
					label: '管理员减少'
				}],

			}
		},
		methods: {
			change(e, dataId) {
				this.$http({
					url: this.$http.adornUrl('admin/ScTableData/recommend'),
					method: 'get',
					params: this.$http.adornParams({
						'dataId': dataId,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					}

				})
			},
			handleClick(tab, event) {
				if (tab._props.label === '资料列表') {
					this.page = 1
					this.limit = 10
					this.status = ''
					this.dataSelect()
				}
			},

			// 详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChange2(val) {
				this.limitU = val
				this.userClass()
			},
			handleCurrentChange2(val) {
				this.pageU = val
				this.userClass()
			},
			handleSizeChange3(val) {
				this.limitU = val
				this.baoguangzhiClass()
			},
			handleCurrentChange3(val) {
				this.pageU = val
				this.baoguangzhiClass()
			},
			//单条任务通过
			passClicks(row) {
				this.status = 1
				this.content = '同意'
				this.$http({
					url: this.$http.adornUrl('admin/ScTableData/examine'),
					method: 'get',
					params: this.$http.adornParams({
						'res': this.status,
						'dataId': row.dataId,
						'refuseReason': ''
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.content = ''
								this.status = ''
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.content = ''
								this.status = ''
								this.dataSelect()
							}
						})
					}
				})
			},
			//审核拒绝
			refuseClick(rows) {
				this.status = 2
				this.helpTakeId = rows.dataId
				this.content = ''
				this.dialogFormVisible = true
			},
			refuseto() {
				if (this.content == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入拒绝理由',
						type: 'warning'
					})
					return
				}
				this.$http({
					url: this.$http.adornUrl('admin/ScTableData/examine'),
					method: 'get',
					params: this.$http.adornParams({
						'res': this.status,
						'dataId': this.helpTakeId,
						'refuseReason': this.content
					})
				}).then(({
					data
				}) => {
					this.dialogFormVisible = false
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.content = ''
							this.status = ''
							this.dataSelect()
						}
					})
				})
			},
			// 查询
			select() {
				this.page = 1
				this.limit = 10
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.status = ''
				this.dataTitleT = ''
				this.cityT = ''
				this.vehicleT = ''
				this.hasHouseT = ''
				this.sexT = ''
				this.minAge = ''
				this.maxAge = ''


				this.marriageStatusT = ''
				this.screen = 1
				this.starSignT = ''
				this.educationT = ''
				this.incomeT = ''
				this.corporateNameT = ''
				this.careerT = ''
				this.startTime = ''
				this.endTime = ''
				this.IsShowT = ''

				this.dataSelect()
			},
			//获取分类列表
			getClassList() {
				this.$http({
					url: this.$http.adornUrl('admin/scTableClass/getClassList'),
					method: 'get',
					params: this.$http.adornParams({
						'className': '',
						'isEnable': 1
					})
				}).then(({
					data
				}) => {
					let returnData = data.data.records
					this.classList = [...this.classList, ...returnData]
					this.classListA = data.data.records
				})
			},
			// 获取数据列表
			dataSelect() {
				if (this.minAge != '' || this.maxAge != '') {
					if (this.minAge === '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '最小年龄不能为空',
							type: 'warning'
						})
						return
					}
					if (this.maxAge === '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '最大年龄不能为空',
							type: 'warning'
						})
						return
					}
				}
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/userData/getUserDataList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'realName': this.dataTitleT,
						'dataStatus': this.status,
						'province': '',
						'locationCity': this.cityT,
						'county': '',
						'vehicle': this.vehicleT,
						'hasHouse': this.hasHouseT,
						'marriageStatus': this.marriageStatusT,
						'sex': this.sexT,
						'minAge': this.minAge,
						'maxAge': this.maxAge,
						'starSign': this.starSignT,
						'education': this.educationT,
						'income': this.incomeT,
						'corporateName': this.corporateNameT,
						'career': this.careerT,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'isShow': this.IsShowT,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData
				})
			},

			// 是否推荐
			changeTj(val, row) {
				this.$http({
					url: this.$http.adornUrl('admin/userData/saveUserData'),
					method: 'post',
					data: this.$http.adornData({
						// 'dataId': row.dataId,
						// 'dataStatus': row.dataStatus,
						'userImg': row.userImg,
						'realName': row.realName,
						'dataId': row.dataId,
						'userId': row.userId,
						'sex': row.sex,
						'age': row.age,
						'birthday': row.birthday,
						'starSign': row.starSign,
						'userHeight': row.userHeight,
						'userWeight': row.userWeight,
						'somatotype':row.somatotype,
						'education': row.education,
						'career': row.career,
						'corporateName': row.corporateName,
						'homeProvince': row.homeProvince,
						'homeCity': row.homeCity,
						'homeCounty': row.homeCounty,
						'locationProvince': row.locationProvince,
						'locationCity': row.locationCity,
						'locationCounty': row.locationCounty,
						'income': row.income,
						'marriageStatus': row.marriageStatus,
						'hasHouse': row.hasHouse,
						'vehicle': row.vehicle,
						'interest': row.interest,
						'feelingAngle': row.feelingAngle,
						'myIntro': row.myIntro,
						'idealAspect': row.idealAspect,
						'wxNumber': row.wxNumber,
						'dataStatus': row.dataStatus,
						'fraction': row.fraction,
						'lng': row.lng,
						'lat': row.lat,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					} else {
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
			// 是否展示
			changeZs(val, row) {
				this.$http({
					url: this.$http.adornUrl('admin/userData/saveUserData'),
					method: 'post',
					data: this.$http.adornData({
						// 'dataId': row.dataId,
						// 'dataStatus': row.dataStatus,
						'userImg': row.userImg,
						'realName': row.realName,
						'dataId': row.dataId,
						'userId': row.userId,
						'sex': row.sex,
						'age': row.age,
						'birthday': row.birthday,
						'starSign': row.starSign,
						'userHeight': row.userHeight,
						'userWeight': row.userWeight,
						'somatotype':row.somatotype,
						'education': row.education,
						'career': row.career,
						'corporateName': row.corporateName,
						'homeProvince': row.homeProvince,
						'homeCity': row.homeCity,
						'homeCounty': row.homeCounty,
						'locationProvince': row.locationProvince,
						'locationCity': row.locationCity,
						'locationCounty': row.locationCounty,
						'income': row.income,
						'marriageStatus': row.marriageStatus,
						'hasHouse': row.hasHouse,
						'vehicle': row.vehicle,
						'interest': row.interest,
						'feelingAngle': row.feelingAngle,
						'myIntro': row.myIntro,
						'idealAspect': row.idealAspect,
						'wxNumber': row.wxNumber,
						'dataStatus': row.dataStatus,
						'fraction': row.fraction,
						'lng': row.lng,
						'lat': row.lat,
						'isShow': row.isShow,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					} else {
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
			// 添加、修改 服务
			addBtn(index, row) {
				if (index == 1) {
					this.titles = '添加资料'
					
					this.realName = ''
					this.userImg = []
					this.dataId = ''
					this.userId = ''
					this.sex = 1
					this.age = ''
					this.birthday = ''
					this.userHeight = ''
					this.userWeight = ''
					this.somatotype = ''
					this.education = ''
					this.career = ''
					this.corporateName = ''
					this.homeProvince = ''
					this.homeCity = ''
					this.homeCounty = ''
					this.locationProvince = ''
					this.locationCity = ''
					this.locationCounty = ''
					this.income = ''
					this.marriageStatus = 1
					this.hasHouse = 1
					this.vehicle = 1
					this.myIntro = ''
					this.interest = ''
					this.wxNumber = ''
					this.ageCond = ''
					this.heightCond = ''
					this.educationCond = ''
					this.yearIncomeCond = ''
					this.locationProvinceCond = ''
					this.locationCityCond = ''
					this.locationCountyCond = ''
					this.marriageCond = []
					this.houseCond = 1
					this.carCond = 1
					this.patriarchProvince = ''
					this.patriarchCity = ''
					this.patriarchCounty = ''
					this.patriarchYearIncome = ''
					this.patriarchEdu = ''
					this.fatherCareer = ''
					this.montherCareer = ''
					
					this.storeAddress = []
					this.storeAddressJzd = []
					this.storeAddressJx = []
					this.storeAddressFm = []
					this.storeAddre = '请选择城市'
					this.storeAddreJx = '请选择城市'
					this.storeAddreJzd = '请选择城市' 
					this.storeAddreFm = '请选择城市' 
					this.userIdss = ''
					this.nickName1 = ''
					
				} else {
					this.titles = '修改资料'
					
					this.realName = row.realName
					if (row.userImg) {
						this.userImg = row.userImg.split(',')
					} else {
						this.userImg = []
					}
					this.dataId = row.dataId
					this.userId = row.userId
					this.sex = row.sex
					this.age = row.age
					this.birthday = row.birthday
					this.userHeight = row.userHeight
					this.userWeight = row.userWeight
					this.somatotype = row.somatotype
					
					
					this.education = row.education
					this.career = row.career
					this.corporateName = row.corporateName
					this.homeProvince = row.homeProvince
					this.homeCity = row.homeCity
					this.homeCounty = row.homeCounty
					this.locationProvince = row.locationProvince
					this.locationCity = row.locationCity
					this.locationCounty = row.locationCounty
					this.income = row.income
					this.marriageStatus = row.marriageStatus
					this.hasHouse = row.hasHouse
					this.vehicle = row.vehicle
					this.myIntro = row.myIntro
					this.interest = row.interest
					this.wxNumber = row.wxNumber
					this.ageCond = row.ageCond
					this.heightCond = row.heightCond
					this.educationCond = row.educationCond
					this.yearIncomeCond = row.yearIncomeCond
					this.locationProvinceCond = row.locationProvinceCond
					this.locationCityCond = row.locationCityCond
					this.locationCountyCond = row.locationCountyCond
					if(row.marriageCond){
						this.marriageCond = row.marriageCond.split(',')
					}else{
						this.marriageCond = []
					}
					// this.marriageCond = Number(row.marriageCond) 
					this.houseCond = Number(row.houseCond)
					this.carCond = Number(row.carCond)
					this.patriarchProvince = row.patriarchProvince
					this.patriarchCity = row.patriarchCity
					this.patriarchCounty = row.patriarchCounty
					this.patriarchYearIncome = row.patriarchYearIncome
					this.patriarchEdu = row.patriarchEdu
					this.fatherCareer = row.fatherCareer
					this.montherCareer = row.montherCareer
					
					this.storeAddress = [this.locationProvince,this.locationCity,this.locationCounty]
					this.storeAddressJzd = [this.locationProvinceCond,this.locationCityCond,this.locationCountyCond]
					this.storeAddressJx = [this.homeProvince,this.homeCity,this.homeCounty]
					this.storeAddressFm = [this.patriarchProvince,this.patriarchCity,this.patriarchCounty]
					
					this.storeAddre = this.locationProvince + '/' + this.locationCity + '/' + this.locationCounty
					this.storeAddreJx = this.homeProvince + '/' + this.homeCity + '/' + this.homeCounty
					this.storeAddreJzd = this.locationProvinceCond + '/' + this.locationCityCond + '/' + this.locationCountyCond
					this.storeAddreFm = this.patriarchProvince + '/' + this.patriarchCity + '/' + this.patriarchCounty
					this.userIdss = row.userId
					this.nickName1 = row.userName
					
					
				}
				this.xmlxSelect()
				// this.getMyLocation();
				this.dialogFormVisibleR = true
			},
			// 确认 添加、修改
			refusetoUp() {
				if (this.userIdss == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择发布人',
						type: 'warning'
					})
					return
				}
				if (this.sex === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择性别',
						type: 'warning'
					})
					return
				}

				if (this.hasHouse === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择有无房产',
						type: 'warning'
					})
					return
				}

				if (this.userImg.length == 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请上传个人形象图',
						type: 'warning'
					})
					return
				}
				if (this.vehicle === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择购车情况',
						type: 'warning'
					})
					return
				}
				if (this.marriageStatus === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择婚姻状况',
						type: 'warning'
					})
					return
				}
				// if (this.province == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请选择服务地区',
				// 		type: 'warning'
				// 	})
				// 	return
				// }
				// if (this.details == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请输入描述信息',
				// 		type: 'warning'
				// 	})
				// 	return
				// }
				console.log(this.homeProvince, '--', this.homeCity, '---', this.homeCounty)
				this.$http({
					url: this.$http.adornUrl('admin/userData/saveUserData'),
					method: 'post',
					data: this.$http.adornData({
						// params: this.$http.adornParams({
						
						'realName': this.realName,
						'userImg': this.userImg.toString(),
						'dataId': this.dataId,
						'userId': this.userId,
						'sex': this.sex,
						'age': this.age,
						'birthday': this.birthday,
						'userHeight': this.userHeight,
						'userWeight': this.userWeight,
						'somatotype':this.somatotype,
						'education': this.education,
						'career': this.career,
						'corporateName': this.corporateName,
						'homeProvince': this.homeProvince,
						'homeCity': this.homeCity,
						'homeCounty': this.homeCounty,
						'locationProvince': this.locationProvince,
						'locationCity': this.locationCity,
						'locationCounty': this.locationCounty,
						'income': this.income,
						'marriageStatus': this.marriageStatus,
						'hasHouse': this.hasHouse,
						'vehicle': this.vehicle,
						'myIntro': this.myIntro,
						'interest': this.interest,
						'wxNumber': this.wxNumber,
						'ageCond': this.ageCond,
						'heightCond': this.heightCond,
						'educationCond': this.educationCond,
						'yearIncomeCond': this.yearIncomeCond,
						'locationProvinceCond': this.locationProvinceCond,
						'locationCityCond': this.locationCityCond,
						'locationCountyCond': this.locationCountyCond,
						'marriageCond': this.marriageCond.toString(),
						'houseCond': this.houseCond,
						'carCond': this.carCond,
						'patriarchProvince': this.patriarchProvince,
						'patriarchCity': this.patriarchCity,
						'patriarchCounty': this.patriarchCounty,
						'patriarchYearIncome': this.patriarchYearIncome,
						'patriarchEdu': this.patriarchEdu,
						'fatherCareer': this.fatherCareer,
						'montherCareer': this.montherCareer,
						
					})
				}).then(({
					data
				}) => {
					if (data.code === 0) {
						this.$message({
							type: 'success',
							message: '操作成功'
						})
						this.dataSelect()
						this.dialogFormVisibleR = false
					} else {
						this.$message({
							type: 'error',
							message: data.msg
						})
					}
				});
			},

			//上传个人形象
			handleUploadSuccess3(file, fileList) {
				this.userImg.push(file.data)
				console.log('this.contentImg', this.userImg)
			},
			onprogress1(event, file, fileList) {
				this.percentage1 = parseInt(event.percent)
			},
			// 删除个人形象
			clear1(index) {
				this.userImg.splice(index, 1);
			},

			// 家乡省市区
			handleChangeJx(value) {
				console.log(this.$refs['cascaderAddrJx'], '---', value)
				var value = this.$refs['cascaderAddrJx'].currentLabels
				this.homeProvince = value[0]
				this.homeCity = value[1]
				this.homeCounty = value[2]
				if (this.homeCity == '市辖区') {
					this.homeCity = this.homeProvince
				}
				console.log(this.homeProvince, '--', this.homeCity, '---', this.homeCounty)
			},
			// 家乡省市区
			handleChangeSzd(value) {
				var value = this.$refs['cascaderAddr'].currentLabels
				this.locationProvince = value[0]
				this.locationCity = value[1]
				this.locationCounty = value[2]
				if (this.locationCity == '市辖区') {
					this.locationCity = this.locationProvince
				}
				console.log(this.$refs['cascaderAddr'].currentLabels)
			},
			// 居住地
			handleChangeJzd(value) {
				var value = this.$refs['cascaderAddrJzd'].currentLabels
				this.locationProvinceCond = value[0]
				this.locationCityCond = value[1]
				this.locationCountyCond = value[2]
				if (this.locationCityCond == '市辖区') {
					this.locationCityCond = this.locationProvinceCond
				}
				console.log(this.$refs['cascaderAddr'].currentLabels)
			},
			
			// 居住地
			handleChangeFm(value) {
				var value = this.$refs['cascaderAddrFm'].currentLabels
				this.patriarchProvince = value[0]
				this.patriarchCity = value[1]
				this.patriarchCounty = value[2]
				if (this.patriarchCity == '市辖区') {
					this.patriarchCity = this.patriarchProvince
				}
				console.log(this.$refs['cascaderAddr'].currentLabels)
			},
			// 获取省市区
			handleChange55(value) {
				var value = this.$refs['cascaderAddr'].currentLabels
				this.province = value[0]
				this.city = value[1]
				this.county = value[2]

				if (this.city == '市辖区') {
					this.city = this.province
				}
				console.log(this.$refs['cascaderAddr'].currentLabels)
			},

			// 获取用户列表弹框
			userselect() {
				this.dialogFormVisible3 = true
				this.pageU = 1
				this.nickName2 = ''
				this.phone1 = ''
				this.userClass()
			},
			// 获取用户列表
			userClass() {

				this.tableDataLoading4 = true
				this.$http({
					url: this.$http.adornUrl('user/selectUserList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageU,
						'limit': this.limitU,
						'isVip': '',
						'userName': this.nickName2,
						'phone': this.phone1,
						'platform': '',
						'userType': '',
						'inviterCode': '',
					})

				}).then(({
					data
				}) => {
					this.tableDataLoading4 = false
					let returnData = data.data
					this.userIds = returnData
				})
			},
			// 查询用户列表
			userclick() {
				this.pageU = 1
				this.tableDataLoading4 = true
				this.userClass()
			},
			// 重置用户列表数据
			userclose() {
				this.pageU = 1
				this.phone1 = ''
				this.nickName2 = ''
				this.tableDataLoading4 = true
				this.userClass()
			},
			// 确定用户
			confirm(row) {
				this.userIdss = row.userId
				this.userId = row.userId
				this.nickName1 = row.userName
				this.phone = row.phone
				this.dialogFormVisible3 = false
			},
			//修改曝光值弹窗
			updateBans(row) {
				this.shopId = row.dataId
				this.banRemark = ''
				this.types = 1
				this.dialogVisibleBan = true

			},
			//修改曝光值
			updateBan() {
				if (!this.banRemark) {
					this.$message({
						message: '请输入曝光值',
						type: 'warning'
					});
					return
				}
				if (this.banRemark <= 0) {
					this.$message({
						message: '曝光值必须大于0',
						type: 'warning'
					});
					return
				}
				let that = this
				that.$http({
					url: that.$http.adornUrl('admin/userData/updateUserDataFraction'),
					method: 'post',
					params: that.$http.adornParams({
						'dataId': that.shopId,
						'num': that.banRemark,
						'type': that.types
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						that.$message({
							message: '操作成功',
							type: 'success'
						});
						that.dialogVisibleBan = false
						that.dataSelect()
					} else {
						that.$message.error(data.msg);
					}
				})
			},
			// 解封服务
			updateBansJ(row) {
				this.$confirm('确定解禁该服务吗？', '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/ScTableData/banData'),
						method: 'post',
						params: this.$http.adornParams({
							'dataId': row.dataId,
							'refuseReason': '解禁服务'
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '操作成功',
								type: 'success'
							});
							this.dataSelect()
						} else {
							this.$message.error(data.msg);
						}
					})
				}).catch(() => {
					this.$message({
						type: 'info',
						message: '已取消'
					});
				});
			},
			dataSelect1() {
				if (this.$route.query.status) {
					this.status = Number(this.$route.query.status)
				} else {
					this.status = ''
				}
				this.dataSelect()
			},
			// 删除
			deleteBtn(row) {
				this.$confirm('确定删除该信息吗？', '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/userData/deleteUserData'),
						method: 'post',
						params: this.$http.adornParams({
							'dataId': row.dataId
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '操作成功',
								type: 'success'
							});
							this.dataSelect()
						} else {
							this.$message.error(data.msg);
						}
					})
				}).catch(() => {
					that.$message({
						type: 'info',
						message: '已取消'
					});
				});
			},
			//定位获得当前位置信息
			getMyLocation() {
				if (this.longitude == '' || this.latitude == '') {
					let data = {
						key: "ZBABZ-ZWECU-UQTVV-4LYDR-COK3F-5SF75", //申请的密钥
						output: "jsonp",
					};
					let url = "https://apis.map.qq.com/ws/location/v1/ip"
					this.$jsonp(url, data).then(res => {
						console.log('获取Ip定位成功----', res.result)
						this.longitude = res.result.location.lng
						this.latitude = res.result.location.lat
						this.province = res.result.ad_info.province
						this.city = res.result.ad_info.city
						this.district = res.result.ad_info.district

					}).catch(err => {
						this.$toast('获取Ip定位失败--', err.message)
					})
				}

				// this.setMap();
				var geolocation = new qq.maps.Geolocation("ZBABZ-ZWECU-UQTVV-4LYDR-COK3F-5SF75", "来点小收入");
				geolocation.getIpLocation(this.showPosition, this.showErr);
			},
			showPosition(position) {
				console.log(position);
				// this.latitude = position.lat;
				// this.longitude = position.lng;
				// this.city = position.city;
				this.setMap();
			},
			showErr(e) {
				console.log("定位失败", e);
				this.getMyLocation(); //定位失败再请求定位，测试使用
			},
			//位置信息在地图上展示
			setMap() {
				//步骤：定义map变量 调用 qq.maps.Map() 构造函数   获取地图显示容器
				//设置地图中心点
				var myLatlng = new qq.maps.LatLng(this.latitude, this.longitude);
				//定义工厂模式函数
				var myOptions = {
					zoom: 13, //设置地图缩放级别
					center: myLatlng, //设置中心点样式
					mapTypeId: qq.maps.MapTypeId.ROADMAP //设置地图样式详情参见MapType
				}
				// //获取dom元素添加地图信息
				var map = new qq.maps.Map(document.getElementById("container1"), myOptions);
				//给地图添加点击事件

				//给定位的位置添加图片标注
				var marker = new qq.maps.Marker({
					position: myLatlng,
					map: map
				});
				// `````````````
				var that = this;
				if (that.longitude == '') {
					var center = new qq.maps.LatLng(34.34281541842994, 108.93970884382725);
				} else {
					var center = new qq.maps.LatLng(that.latitude, that.longitude);
				}

				var map = new qq.maps.Map(document.getElementById("container1"), {
					center: center,
					zoom: 13
				});
				var marker = new qq.maps.Marker({
					position: center,
					map: map
				});
				var latlngBounds = new qq.maps.LatLngBounds();
				qq.maps.event.addListener(map, "click", function(event) {
					console.log(event, qq.maps);
					that.longitude = event.latLng.getLng(); // 经度
					that.latitude = event.latLng.getLat(); // 纬度
					jsonp('https://apis.map.qq.com/ws/geocoder/v1/?location=' + event.latLng.getLat() + ',' + event
						.latLng
						.getLng() + '&key=ZBABZ-ZWECU-UQTVV-4LYDR-COK3F-5SF75&get_poi=1&output=jsonp', {
							myCustomUrlParam: 'veryNice'
						}).then(response => {
						console.log('response', response, response.result.formatted_addresses.recommend)
						that.detailedAddress = response.result.formatted_addresses.recommend

					}).catch(error => {
						// handle error
					}).then(() => {
						// always executed
					});
					if (markersArray) {
						for (let i in markersArray) {
							markersArray[i].setMap(null);
						}
					}
					var marker = new qq.maps.Marker({
						map: map,
						position: event.latLng
					});
					markersArray.push(marker);

				});
				geocoder = new qq.maps.Geocoder({
					complete: function(result) {
						console.log(result);
						that.longitude = result.detail.location.lng;
						that.latitude = result.detail.location.lat;
						map.setCenter(result.detail.location);
						var marker = new qq.maps.Marker({
							map: map,
							position: result.detail.location
						});
						markersArray.push(marker);
					}
				});
			},
			// 地图定位
			phoneSelect() {
				console.log(this.address)
				// this.address = this.province+ this.city+this.district+this.address
				var addr = this.province + this.city + this.district + this.address
				let that = this
				jsonp('https://apis.map.qq.com/ws/geocoder/v1/?address==' + addr +
					'&key=ZBABZ-ZWECU-UQTVV-4LYDR-COK3F-5SF75&get_poi=1&output=jsonp', {
						myCustomUrlParam: 'veryNice'
					}).then(response => {
					// handle success
					console.log('response', response)
					that.longitude = response.result.location.lng; // 经度
					that.latitude = response.result.location.lat; // 纬度
					// that.address = response.result.title
					that.setMap()
				}).catch(error => {
					// handle error
				}).then(() => {
					// always executed
				});
			},
			// 星座
			xmlxSelect() {
				// 体型
				this.$http({
					url: this.$http.adornUrl('sys/dict/getDictList'),
					method: 'get',
					params: this.$http.adornParams({
						'name': '体型'
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.xmlxData = returnData
				})
				// 学历
				this.$http({
					url: this.$http.adornUrl('sys/dict/getDictList'),
					method: 'get',
					params: this.$http.adornParams({
						'name': '学历'
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.xlData = returnData
				})
				// 月收入
				this.$http({
					url: this.$http.adornUrl('sys/dict/getDictList'),
					method: 'get',
					params: this.$http.adornParams({
						'name': '月收入'
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.ysrData = returnData
				})
			},
			// 曝光值弹框
			baoguangzhiBans(row) {
				this.pageU = 1
				this.userIdss = row.userId
				this.dialogFormVisiblebgz = true
				this.baoguangzhiClass()
			},
			baoguangzhiClass() {
				this.tableDataLoading4 = true
				this.$http({
					url: this.$http.adornUrl('admin/fractionDetail/getFractionDetailList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageU,
						'limit': this.limitU,
						'userId': this.userIdss,
						'type': '',
						'classify': this.classify,
					})

				}).then(({
					data
				}) => {
					this.tableDataLoading4 = false
					let returnData = data.data
					this.userIds = returnData
				})
			},
			// 查询用户列表
			userclickB() {
				this.pageU = 1
				this.baoguangzhiClass()
			},
			// 重置用户列表数据
			usercloseB() {
				this.pageU = 1
				this.classify = ''
				this.baoguangzhiClass()
			},
			// 导出
			exportBtn() {

				this.$http({
					url: this.$http.adornUrl('admin/userData/exportExcel'),
					method: 'get',
					responseType: 'blob',
					params: this.$http.adornParams({
						// 'page': page,
						// 'size': this.size,
						'realName': this.dataTitleT,
						'dataStatus': this.status,
						'province': '',
						'locationCity': this.cityT,
						'county': '',
						'vehicle': this.vehicleT,
						'hasHouse': this.hasHouseT,
						'marriageStatus': this.marriageStatusT,
						'sex': this.sexT,
						'minAge': this.minAge,
						'maxAge': this.maxAge,
						'starSign': this.starSignT,
						'education': this.educationT,
						'income': this.incomeT,
						'corporateName': this.corporateNameT,
						'career': this.careerT,
						'startTime': this.startTime,
						'endTime': this.endTime,
					})
				}).then(({
					data
				}) => {
					let blob = new Blob([data], {
						type: 'application/vnd.ms-excel,application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'
					})
					if (window.navigator.msSaveOrOpenBlob) {
						navigator.msSaveBlob(blob)
					} else {
						let url = window.URL.createObjectURL(blob)
						let elink = document.createElement('a')
						elink.download = '资料列表.xlsx'
						elink.style.display = 'none'
						elink.href = url
						document.body.appendChild(elink)
						elink.click()
						document.body.removeChild(elink)
					}
				})
			},
		},
		mounted() {
			if (this.$route.query.status) {
				this.status = Number(this.$route.query.status)
			} else {
				this.status = ''
			}
			//资料列表

			this.dataSelect()
			this.xmlxSelect()

		},
		watch: {
			'$route': 'dataSelect1'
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

	.nf-filter-row--actions {
		margin-top: 12px;
		padding-top: 12px;
		border-top: 1px solid var(--nf-border, #e8eaed);
	}

	.nf-filter-item {
		display: inline-flex;
		align-items: center;
		gap: 8px;
	}

	.nf-filter-item__label {
		font-size: 13px;
		color: var(--nf-text-regular, #303133);
		white-space: nowrap;
	}

	.nf-filter-item__control {
		width: 160px;
	}

	.nf-filter-item__control--short {
		width: 100px;
	}

	.nf-filter-item__control--date {
		width: 160px;
	}

	.nf-filter-item >>> .el-date-editor.nf-filter-item__control--date {
		width: 160px;
	}

	.nf-filter-item__sep {
		color: var(--nf-text-secondary, #909399);
		font-size: 13px;
	}

	.nf-filter-actions {
		display: inline-flex;
		align-items: center;
		flex-wrap: wrap;
		gap: 8px;
	}

	.nf-export-tip {
		margin: 12px 0 0;
		font-size: 12px;
		color: #e6a23c;
		line-height: 1.5;
	}

	.nf-tabs-bar {
		margin-bottom: 0;
	}

	.nf-tabs-bar >>> .el-tabs__header {
		margin-bottom: 0;
		background: #fff;
		border-radius: 8px 8px 0 0;
		padding: 0 16px;
		box-shadow: var(--nf-shadow-card, 0 1px 4px rgba(0, 0, 0, 0.06));
		border: 1px solid var(--nf-border, #e8eaed);
		border-bottom: none;
	}

	.nf-tabs-bar >>> .el-tabs__content {
		overflow: visible;
	}

	.nf-table-card {
		border-radius: 0 0 8px 8px;
		margin-bottom: 0;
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

	.nf-link {
		color: var(--nf-brand, #ff76a1);
		cursor: pointer;
	}

	.nf-link:hover {
		color: var(--nf-brand-deep, #ff437e);
	}
</style>

<style>
	.imgs {
		position: relative;
		border-radius: 6px;
		width: 148px;
		height: 148px;
		margin-right: 10px;
		display: inline-block;
	}

	.dels {
		position: absolute;
		top: 0;
		left: 0;
		display: none;
	}

	.dels .el-icon-delete {
		line-height: 148px;
		padding-left: 58px;
		font-size: 25px;
		color: #fff;
	}

	.imgs:hover .dels {
		width: 100%;
		height: 100%;
		background: #000;
		display: block;
		opacity: 0.5;
	}

	.bqList {
		padding: 4px 14px;
		margin: 4px;
		border: 1px solid #efefef;
		font-size: 12px;
		color: #999;
		border-radius: 4px;
		margin-right: 15px;
	}

	.delss {
		display: none;
		position: relative;
	}

	.delss .el-icon-delete {
		position: absolute;
		top: 0;
	}

	.bqList:hover .delss {
		display: initial;
		opacity: 0.5;

	}

	.tj {
		padding: 6px !important;
		margin: 4px;
		font-size: 12px;
		border: 1px solid #ccc;
		border-radius: 4px;
	}
</style>