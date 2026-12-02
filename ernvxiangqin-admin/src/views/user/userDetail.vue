<template>
	<div class="nf-list-page">
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">用户管理</span>
			<h2 class="nf-page-hero__title">用户详情</h2>
			<p class="nf-page-hero__desc">查看用户基本信息、资料、财务明细与社交记录，支持修改状态与关键字段</p>
		</div>

		<div class="nf-filter-card">
			<div class="nf-filter-card__head">
				<i class="el-icon-arrow-left"></i>
				<span>导航</span>
			</div>
			<div class="nf-filter-row">
				<div class="nf-filter-actions">
					<el-button type="primary" icon="el-icon-arrow-left" @click="prev">返回</el-button>
				</div>
			</div>
		</div>

		<el-tabs v-model="activeName" class="nf-tabs-bar" @tab-click="handleClick">
			<el-tab-pane label="用户详情" name="first">
				<div class="nf-table-card nf-detail-card">
					<div class="nf-filter-card__head">
						<i class="el-icon-user"></i>
						<span>基本信息</span>
					</div>
					<div class="nf-detail-table-wrap">
						<table class="nf-detail-table">
							<tbody>
								<tr>
									<th>邀请人邀请码</th>
									<td>
										{{ tableData.inviterCode }}
										<el-button size="mini" class="nf-text-btn"
											@click="ageChangeU(tableData)">修改</el-button>
									</td>
									<th>钥匙数量</th>
									<td>
										<span>{{tableData.loveKeyNum?tableData.loveKeyNum:'0'}}</span>
										<el-button size="mini" :disabled="!isAuth('userList:updatejf')"
											class="nf-text-btn"
											@click="rechargenoneYs(tableData.userId)">修改数量</el-button>
									</td>
									<!-- <th>钱包余额</th>
									<td style="color: rgb(245, 108, 108)">
										{{ tablemoney.money ? `${tablemoney.money}元` : '0元' }}
										<el-button size="mini" :disabled="!isAuth('userList:updatejf')"
											class="nf-text-btn"
											@click="rechargenone(tableData.userId)">修改金额</el-button>
									</td> -->
									<th>总收入</th>
									<td class="border-rt">{{tableData.balance?tableData.balance:'0元'}}</td>
								</tr>
								<tr>
									<th>openId</th>
									<td>
										{{ tableData.openId ? tableData.openId : '未绑定' }}
									</td>
									<th>直属佣金比例</th>
									<td>{{ tableData.zhiRate ? `${tableData.zhiRate}` : '0' }}
										<el-button size="mini" class="nf-text-btn"
											@click="ageChangeYj(tableData.zhiRate,4)">修改</el-button>
									</td>
									<th>非直属佣金比例</th>
									<td class="border-rt">{{ tableData.feiRate ? tableData.feiRate : '0' }}
										<el-button size="mini" class="nf-text-btn"
											@click="ageChangeYj(tableData.feiRate,5)">修改</el-button>
									</td>
								</tr>
								<tr>
									<th>创建时间</th>
									<td>{{ tableData.createTime }}</td>
									<th>收款二维码</th>
									<td>
										<div v-if="tableData.wxImg == null || tableData.wxImg == ''">
											暂无收款二维码
										</div>
										<div v-else style="display:flex;flex-wrap: wrap;">
											<div style="margin: 2px;">
												<el-popover placement="top-start" title="" trigger="hover">
													<img style="width: 50px; height: 50px" :src="tableData.wxImg" alt=""
														slot="reference">
													<img style="width: 300px; height: 300px" :src="tableData.wxImg"
														alt="">
												</el-popover>
											</div>
										</div>
									</td>
									<th>图像</th>
									<td class="border-rt">
										<img v-if="tableData.avatar==null" src="~@/assets/img/avatar.png" alt=""
											width="80" height="80">
										<img v-else :src="tableData.avatar" width="80" height="80" />
										<el-button size="mini" class="nf-text-btn"
											@click="ageChangeU(tableData)">修改</el-button>
									</td>
								</tr>
								<tr>
									<th>微信名称</th>
									<td>
										{{ tableData.userName }}
										<el-button size="mini" class="nf-text-btn"
											@click="ageChangeU(tableData)">修改</el-button>
									</td>
									<th>手机号</th>
									<td>
										{{ tableData.phone ? tableData.phone : '未绑定' }}
										<el-button size="mini" class="nf-text-btn"
											@click="ageChangeU(tableData)">修改</el-button>
									</td>
									<th>支付宝姓名</th>
									<td class="border-rt">{{ tableData.zhiFuBaoName ? tableData.zhiFuBaoName : '未绑定' }}
									</td>
								</tr>
								<tr>
									<th>邀请码</th>
									<td>
										{{ tableData.invitationCode }}
										<el-button size="mini" class="nf-text-btn"
											@click="ageChangeU(tableData)">修改</el-button>
									</td>
									<th>支付宝账号</th>
									<td>{{ tableData.zhiFuBao ? tableData.zhiFuBao : '未绑定' }}</td>
									<th>用户状态</th>
									<td class=" border-rt">
										<span v-if="tableData.status == 1 ">正常</span>
										<span v-if="tableData.status == 2 " class="nf-status nf-status--danger">禁用</span>
										<el-button size="mini" :disabled="!isAuth('userList:updateStatus')"
											class="nf-text-btn"
											@click="stateChange(tableData.userId)">更改状态</el-button>
									</td>
								</tr>
								<tr>
									<th>是否实名</th>
									<td>
										<span v-if="tableData.userType==1">已认证</span>
										<span v-else>未认证</span>
									</td>
									<th>性别</th>
									<td>
										<span v-if="tableData.sex==0">未设置</span>
										<span v-if="tableData.sex==1">男</span>
										<span v-if="tableData.sex==2">女</span>
										<el-button size="mini" class="nf-text-btn"
											@click="sexChange(tableData.userId,tableData.sex)">修改</el-button>
									</td>
									<th>年龄</th>
									<td class="border-rt">
										<span v-if="tableData.age">{{tableData.age}}</span>
										<span v-else>未设置</span>
										<el-button size="mini" class="nf-text-btn"
											@click="ageChange(tableData.userId,tableData.age)">修改</el-button>
									</td>
								</tr>
								<tr>
									<th>自动回复</th>
									<td>
										<span>{{tableData.msg?tableData.msg:'暂无'}}</span>
										<el-button size="mini" class="nf-text-btn"
											@click="msgChange(tableData.userId,tableData.msg)">修改</el-button>
									</td>
									<th>是否是会员</th>
									<td>
										<span v-if="tableData.isVip==1">是</span>
										<span v-else>否</span>
									</td>
									<th>会员到期时间</th>
									<td class="border-rt">
										{{tableData.vipEndTime}}
									</td>
								</tr>
								<tr>
									<th>超级推荐截止时间</th>
									<td>
										{{tableData.superRecommendEndTime}}
									</td>
									<th>是否启用超级推荐</th>
									<td>
										<span v-if="tableData.superRecommend==1">启用</span>
										<span v-else>关闭</span>
									</td>
									<th></th>
									<td class="border-rt">
										
									</td>
								</tr>
								<tr>
									<th class="border-bt"></th>
									<td class="border-bt">
									</td>
									<th class="border-bt"></th>
									<td class="border-bt">
									</td>
									<th class="border-bt"></th>
									<td class="border-bt border-rt">
									</td>
								</tr>
							</tbody>
						</table>
					</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="用户资料" name="ziliao">
				<div class="nf-table-card nf-detail-card">
					<div class="nf-filter-card__head">
						<i class="el-icon-document"></i>
						<span>用户资料</span>
					</div>
					<div class="nf-detail-table-wrap">
						<table class="nf-detail-table">
							<tbody>
								<tr>
									<th>姓名</th>
									<td>
										{{ tableDataZl.realName }}
									</td>
									<th>性别</th>
									<td>
										<span v-if="tableDataZl.sex==0">未设置</span>
										<span v-if="tableDataZl.sex==1">男</span>
										<span v-if="tableDataZl.sex==2">女</span>
									</td>
									<th>年龄</th>
									<td class="border-rt">
										<span v-if="tableDataZl.age">{{tableDataZl.age}}</span>
										<span v-else>未设置</span>
									</td>
								</tr>
								<tr>
									<th>生日</th>
									<td>
										{{ tableDataZl.birthday }}
									</td>
									<th>身高</th>
									<td>
										{{tableDataZl.userHeight}}
									</td>
									<th>体重</th>
									<td class="border-rt">
										<span>{{tableDataZl.userWeight}}</span>
									</td>
								</tr>
								<tr>
									<th>职业</th>
									<td>
										{{ tableDataZl.career }}
									</td>
									<th>公司名称</th>
									<td>{{ tableDataZl.corporateName }}
									</td>
									<th>户籍地</th>
									<td class="border-rt">
										{{ tableDataZl.homeProvince }}{{ tableDataZl.homeCity }}{{ tableDataZl.homeCounty }}
									</td>
								</tr>
								<tr>
									<th>月收入</th>
									<td>
										{{ tableDataZl.income }}
									</td>
									<th>所在地</th>
									<td>{{ tableDataZl.locationProvince }}{{ tableDataZl.locationCity }}{{ tableDataZl.locationCounty }}
									</td>
									<th>婚姻状态</th>
									<td class="border-rt">
										<span v-if="tableDataZl.marriageStatus==1">未婚</span>
										<span v-if="tableDataZl.marriageStatus==2">离异</span>
										<span v-if="tableDataZl.marriageStatus==3">丧偶</span>
									</td>
								</tr>
								<tr>
									<th>有无房产</th>
									<td>
										<span v-if="tableDataZl.hasHouse == 1 ">有</span>
										<span v-else>无</span>
									</td>
									<th>购车情况</th>
									<td>
										<span v-if="tableDataZl.vehicle == 1 ">有</span>
										<span v-else>无</span>
									</td>
									<th>兴趣爱好</th>
									<td class=" border-rt">
										{{tableDataZl.interest}}
									</td>
								</tr>
								<tr>
									<th>编号</th>
									<td>
										{{tableDataZl.dataId}}
									</td>
									<th>微信号</th>
									<td>
										{{tableDataZl.wxNumber}}
									</td>
									<th>关于我</th>
									<td class="border-rt">
										{{tableDataZl.myIntro}}
									</td>
								</tr>
								<tr>
									<th>形象照</th>
									<td>
										<div v-if="tableDataZl.userImg == null || tableDataZl.userImg == ''">
											暂无图片
										</div>
										<div v-if="tableDataZl.userImg">
											<el-popover v-for="(item,index) in tableDataZl.userImg.split(',')"
												:key="index" placement="top-start" style="margin-right: 5px" title=""
												trigger="hover">
												<img slot="reference" :src="item" alt=""
													style="width: 50px; height: 50px;margin: 3px;">
												<img :src="item" alt="" style="width: 200px; height: 200px">
											</el-popover>
										</div>
									</td>
									<th>资料状态</th>
									<td>
										<span v-if="tableDataZl.dataStatus==1">正常</span>
										<span v-else>下架</span>
									</td>
									<th>是否对外可见</th>
									<td class="border-rt">
										<span v-if="tableDataZl.isShow==1">是</span>
										<span v-else>否</span>
									</td>
								</tr>
								<tr>
									<th>择偶年龄要求</th>
									<td>{{tableDataZl.ageCond}}</td>
									<th>择偶身高要求</th>
									<td>{{tableDataZl.heightCond}}</td>
									<th>择偶学历要求</th>
									<td class="border-rt">{{tableDataZl.educationCond}}</td>
								</tr>
								<tr>
									<th>择偶年收入要求</th>
									<td>{{tableDataZl.yearIncomeCond}}</td>
									<th>择偶居住地</th>
									<td>{{tableDataZl.locationProvinceCond}}{{tableDataZl.locationCityCond}}{{tableDataZl.locationCountyCond}}</td>
									<th>择偶婚姻要求</th>
									<td class="border-rt"> 
										<span v-if="tableDataZl.marriageCond==1">未婚</span>
										<span v-if="tableDataZl.marriageCond==2">离异</span>
										<span v-if="tableDataZl.marriageCond==3">丧偶</span>
									</td>
								</tr>
								<tr>
									<th>择偶购房要求</th>
									<td>
										<span v-if="tableDataZl.houseCond==1">有</span>
										<span v-else>无</span>
									</td>
									<th>择偶购房要求</th>
									<td>
										<span v-if="tableDataZl.carCond==1">有</span>
										<span v-else>无</span>
									</td>
									<th></th>
									<td class="border-rt"></td>
								</tr>
								<tr>
									<th>父母居住地</th>
									<td>{{tableDataZl.patriarchProvince}}{{tableDataZl.patriarchCity}}{{tableDataZl.patriarchCounty}}</td>
									<th>父母年收入</th>
									<td>{{tableDataZl.patriarchYearIncome}}</td>
									<th>父母学历</th>
									<td class="border-rt">{{tableDataZl.patriarchEdu}}</td>
								</tr>
								<tr>
									<th>父亲职业</th>
									<td>{{tableDataZl.fatherCareer}}</td>
									<th>母亲职业</th>
									<td>{{tableDataZl.montherCareer}}</td>
									<th></th>
									<td class="border-rt"></td>
								</tr>
								<tr>
									<th class="border-bt"></th>
									<td class="border-bt"></td>
									<th class="border-bt"></th>
									<td class="border-bt"></td>
									<th class="border-bt"></th>
									<td class="border-bt border-rt">
									</td>
								</tr>
							</tbody>
						</table>
					</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="提现记录" name="sixth">
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" class="nf-data-table" :data="withdrawData.list">
					<el-table-column fixed prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="zhifubao" label="支付宝账号">
						<template slot-scope="scope">
							<span class="nf-link"
								@click="updates(scope.row.userId)">{{scope.row.zhifubao ? scope.row.zhifubao : 'null'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhifubaoName" label="支付宝名称">
						<template slot-scope="scope">
							<span>{{scope.row.zhifubaoName ? scope.row.zhifubaoName : 'null'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="classify" label="提现方式" width="100">
						<template slot-scope="scope">
							<span v-if="scope.row.classify == 1">支付宝</span>
							<span v-if="scope.row.classify == 2">微信小程序</span>
							<span v-if="scope.row.classify == 3">微信公众号</span>
						</template>
					</el-table-column>
					<el-table-column prop="money" label="提现金额" width="100">
					</el-table-column>
					<el-table-column prop="state" label="状态" width="100" fixed="right">
						<template slot-scope="scope">
							<span class="nf-link" v-if="scope.row.state == 0">待转账</span>
							<span v-if="scope.row.state == 1">已转账</span>
							<span v-if="scope.row.state == -1">已退款</span>
						</template>
					</el-table-column>
					<el-table-column prop="refund" label="退款原因" width="220">
					</el-table-column>
					<el-table-column prop="createAt" label="申请时间" width="170">
					</el-table-column>
					<el-table-column prop="outAt" label="转账/退款时间" width="180">
					</el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeTx" @current-change="handleCurrentChangeTx"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="withdrawData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<!-- <el-tab-pane label="钱包明细" name="eighth">
				<el-table v-loading="tableDataLoading" class="nf-data-table" :data="walletData.records">
					<el-table-column prop="id" label="编号" width="100"></el-table-column>
					<el-table-column prop="title" label="标题"></el-table-column>
					<el-table-column prop="content" label="内容"></el-table-column>
					<el-table-column prop="money" label="金额" width="100">
						<template slot-scope="scope">
							<span class="nf-status nf-status--danger" v-if="scope.row.type==2">- {{ scope.row.money }}</span>
							<span class="nf-status nf-status--success" v-if="scope.row.type==1">+ {{ scope.row.money }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeQbmx" @current-change="handleCurrentChangeQbmx"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="walletData.total">
					</el-pagination>
				</div>
			</el-tab-pane> -->
			<el-tab-pane label="钥匙明细" name="eighthYs">
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" class="nf-data-table" :data="walletData.records">
					<el-table-column prop="id" label="编号" width="100"></el-table-column>
					<el-table-column prop="remark" label="内容"></el-table-column>
					<el-table-column prop="money" label="数量" width="100">
						<template slot-scope="scope">
							<span class="nf-status nf-status--danger" v-if="scope.row.type==2">- {{ scope.row.num }}</span>
							<span class="nf-status nf-status--success" v-if="scope.row.type==1">+ {{ scope.row.num }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeYs" @current-change="handleCurrentChangeYs"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="walletData.total">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="支付明细" name="seventh">
				<div class="nf-filter-card nf-filter-card--in-tab">
					<div class="nf-filter-card__head">
						<i class="el-icon-search"></i>
						<span>筛选条件</span>
					</div>
					<div class="nf-filter-row nf-filter-row--actions">
						<div class="nf-filter-item">
							<span class="nf-filter-item__label">开始时间</span>
							<el-date-picker class="nf-filter-item__control" v-model="startTime" align="right"
								type="date" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
							</el-date-picker>
						</div>
						<div class="nf-filter-item">
							<span class="nf-filter-item__label">截止时间</span>
							<el-date-picker class="nf-filter-item__control" v-model="endTime" align="right" type="date"
								format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
							</el-date-picker>
						</div>
						<div class="nf-filter-actions">
							<el-button type="primary" icon="el-icon-search" @click="timeDate2">查询</el-button>
						</div>
					</div>
				</div>
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" class="nf-data-table" :data="rechargeData.list">
					<el-table-column prop="id" label="编号" width="50"></el-table-column>
					<el-table-column prop="orderId" label="支付订单号" width="200"></el-table-column>
					<el-table-column prop="money" label="支付金额"></el-table-column>
					<el-table-column prop="userId" label="会员编号"></el-table-column>
					<!-- <el-table-column label="支付类型" width="120">
						<template slot-scope="scope">
							<span class="nf-link" v-if="scope.row.type == 1">充值余额</span>  
							<span class="nf-link" v-if="scope.row.type == 2">购买会员</span>
							<span class="nf-link" v-if="scope.row.type == 3">购买强力推荐</span>
							<span class="nf-link" v-if="scope.row.type == 4">获取手机号</span>
							<span class="nf-link" v-if="scope.row.type == 5">购买钥匙</span>
							<span class="nf-link" v-if="scope.row.type == 6">购买超级推荐</span>
						</template>
					</el-table-column> -->
					<el-table-column label="支付方式" width="120">
						<template slot-scope="scope">
							<!-- <span class="nf-link" v-if="scope.row.classify == 1">微信</span>   
							<span class="nf-link" v-if="scope.row.classify == 2">支付宝</span> -->
							<span class="nf-link" v-if="scope.row.classify == 1">app微信</span>
							<span class="nf-link" v-else-if="scope.row.classify == 2">微信二维码</span>
							<span class="nf-link" v-else-if="scope.row.classify == 3">微信小程序/公众号</span>
							<span class="nf-link" v-else-if="scope.row.classify == 4">app支付宝</span>
							<span class="nf-link" v-else-if="scope.row.classify == 5">支付宝H5</span>
							<span class="nf-link" v-else>暂无</span>
						</template>
					</el-table-column>
					<el-table-column label="状态">
						<template slot-scope="scope">
							<span class="nf-status nf-status--brand" v-if="scope.row.state == 0">待支付</span>
							<span class="nf-status nf-status--brand" v-if="scope.row.state == 1">支付成功</span>
							<span class="nf-status nf-status--brand" v-if="scope.row.state == 2">支付失败</span>
							<span class="nf-status nf-status--brand" v-if="scope.row.state == 3">已退款</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="170">
					</el-table-column>
					<el-table-column prop="payTime" label="支付时间" width="170">
					</el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeCzmx" @current-change="handleCurrentChangeCzmx"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="rechargeData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的团队" name="tuandui">
				<div class="nf-filter-card nf-filter-card--in-tab">
					<div class="nf-filter-card__head">
						<i class="el-icon-search"></i>
						<span>筛选条件</span>
					</div>
					<div class="nf-filter-row">
						<div class="nf-filter-item">
							<span class="nf-filter-item__label">等级</span>
							<el-select v-model="types" class="nf-filter-item__control" @change="animeDat(types)">
								<el-option v-for="item in typesList" :key="item.type" :label="item.name" :value="item.type">
								</el-option>
							</el-select>
						</div>
					</div>
				</div>
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" class="nf-data-table" :data="tuanduiData.records">
					<el-table-column fixed prop="userId" label="id" width="80">
					</el-table-column>
					<el-table-column prop="userName" label="用户昵称" width="150">
						<template slot-scope="scope">
							<div class="nf-link" @click="updates(scope.row.userId)">
								{{scope.row.userName ? scope.row.userName : '未绑定'}}
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="avatar" label="用户头像">
						<template slot-scope="scope">
							<div style="margin-top: 5px;" v-if="scope.row.avatar">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="scope.row.avatar" alt=""
										slot="reference">
									<img style="width: 200px; height: 200px" :src="scope.row.avatar" alt="">
								</el-popover>
							</div>
							<div v-else><img style="width: 50px; height: 50px" src="~@/assets/img/avatar.png" alt=""
									slot="reference"></div>
						</template>
					</el-table-column>
					<el-table-column prop="money" label="收益(单位:元)">
					</el-table-column>
					<!-- <el-table-column prop="createTime" label="创建时间" width="160">
					</el-table-column> -->
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeTd" @current-change="handleCurrentChangeTd"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="tuanduiData.total">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="浏览记录" name="messageDp">
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" class="nf-data-table" :data="userDataLl.records">
					<el-table-column prop="browseId" label="编号" fixed="left" width="80"></el-table-column>
					<el-table-column label="真实姓名" prop="realName">
						<template slot-scope="scope">

							<span class="nf-link" @click="updates(scope.row.byUserId)">{{
									scope.row.userData ? scope.row.userData.realName : '未绑定'
								}}</span>
						</template>
					</el-table-column>
					<el-table-column label="性别" prop="sex">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.sex==1">男</span>
								<span v-if="scope.row.userData.sex==2">女</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="年龄" prop="userData.age">
					</el-table-column>
					<el-table-column label="生日" prop="userData.birthday">
					</el-table-column>
					<el-table-column label="身高" prop="userData.userHeight">
					</el-table-column>
					<el-table-column label="体重" prop="userData.userWeight">
					</el-table-column>
					<el-table-column label="学历" prop="userData.education">
					</el-table-column>
					<el-table-column label="职业" prop="userData.career">
					</el-table-column>
					<el-table-column label="公司名称" prop="userData.corporateName">
					</el-table-column>
					<el-table-column label="家乡地址" prop="userData.homeProvince">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span>{{ scope.row.userData.homeProvince + '' + scope.row.userData.homeCity + '' + scope.row.userData.homeCounty }}</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="所在地地址" prop="userData.locationProvince">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span>{{ scope.row.userData.locationProvince + '' + scope.row.userData.locationCity + '' + scope.row.userData.locationCounty }}</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="月收入" prop="userData.income">
					</el-table-column>
					<el-table-column label="兴趣爱好" prop="userData.interest">
					</el-table-column>
					<!-- <el-table-column label="感情观" prop="userData.feelingAngle">
					</el-table-column>
					<el-table-column label="心仪的TA" prop="userData.idealAspect">
					</el-table-column> -->
					<el-table-column label="微信号" prop="userData.wxNumber">
					</el-table-column>
					<!-- <el-table-column label="曝光值" prop="userData.fraction">
					</el-table-column> -->
					<el-table-column label="婚姻状况" prop="marriageStatus">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.marriageStatus==1">未婚</span>
								<span v-if="scope.row.userData.marriageStatus==2">离异</span>
								<span v-if="scope.row.userData.marriageStatus==3">丧偶</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="有无房产" prop="hasHouse">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.hasHouse==1">有</span>
								<span v-if="scope.row.userData.hasHouse==0">无</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="购车情况" prop="vehicle">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.vehicle==1">有</span>
								<span v-if="scope.row.userData.vehicle==0">无</span>
							</div>

						</template>
					</el-table-column>
					<el-table-column label="形象照" prop="userImg" width="230">
						<template slot-scope="scope">
							<div v-if="scope.row.userData == null || scope.row.userData.userImg == ''">
								暂无图片
							</div>
							<div v-if="scope.row.userData">
								<el-popover v-for="(item,index) in scope.row.userData.userImg.split(',')" :key="index"
									placement="top-start" style="margin-right: 5px" title="" trigger="hover">
									<img slot="reference" :src="item" alt=""
										style="width: 50px; height: 50px;margin: 3px;">
									<img :src="item" alt="" style="width: 200px; height: 200px">
								</el-popover>
							</div>
						</template>
					</el-table-column>
					<el-table-column fixed="right" prop="status" label="操作" width="100">
						<template slot-scope="scope">
							<!-- <el-button size="mini" type="danger" :disabled="!isAuth('userList:delete')"
								@click="deleteuserGz(scope.row)">取消关注</el-button> -->
							<el-button size="mini" type="danger" :disabled="!isAuth('userList:delete')"
								@click="deleteuser(scope.row)">删除</el-button>
						</template>
					</el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeLl" @current-change="handleCurrentChangeLl"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="userDataLl.total">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="联系我的" name="fans">
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" class="nf-data-table" :data="fensiData.records">
					<el-table-column prop="chatConversationId" label="编号" fixed="left" width="80"></el-table-column>
					<el-table-column label="真实姓名" prop="realName">
						<template slot-scope="scope">

							<span class="nf-link" @click="updates(scope.row.byUserId)">{{
									scope.row.userData ? scope.row.userData.realName : '未绑定'
								}}</span>
						</template>
					</el-table-column>
					<el-table-column label="性别" prop="sex">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.sex==1">男</span>
								<span v-if="scope.row.userData.sex==2">女</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="年龄" prop="userData.age">
					</el-table-column>
					<el-table-column label="生日" prop="userData.birthday">
					</el-table-column>
					<el-table-column label="身高" prop="userData.userHeight">
					</el-table-column>
					<el-table-column label="体重" prop="userData.userWeight">
					</el-table-column>
					<el-table-column label="学历" prop="userData.education">
					</el-table-column>
					<el-table-column label="职业" prop="userData.career">
					</el-table-column>
					<el-table-column label="公司名称" prop="userData.corporateName">
					</el-table-column>
					<el-table-column label="家乡地址" prop="userData.homeProvince">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span>{{ scope.row.userData.homeProvince + '' + scope.row.userData.homeCity + '' + scope.row.userData.homeCounty }}</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="所在地地址" prop="userData.locationProvince">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span>{{ scope.row.userData.locationProvince + '' + scope.row.userData.locationCity + '' + scope.row.userData.locationCounty }}</span>
							</div>

						</template>
					</el-table-column>
					<el-table-column label="月收入" prop="userData.income">
					</el-table-column>
					<el-table-column label="兴趣爱好" prop="userData.interest">
					</el-table-column>
					<!-- <el-table-column label="感情观" prop="userData.feelingAngle">
					</el-table-column>
					<el-table-column label="心仪的TA" prop="userData.idealAspect">
					</el-table-column> -->
					<el-table-column label="微信号" prop="userData.wxNumber">
					</el-table-column>
					<!-- <el-table-column label="曝光值" prop="userData.fraction">
					</el-table-column> -->
					<el-table-column label="婚姻状况" prop="marriageStatus">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.marriageStatus==1">未婚</span>
								<span v-if="scope.row.userData.marriageStatus==2">离异</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="有无房产" prop="hasHouse">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.hasHouse==1">有</span>
								<span v-if="scope.row.userData.hasHouse==0">无</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="购车情况" prop="vehicle">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.vehicle==1">有</span>
								<span v-if="scope.row.userData.vehicle==0">无</span>
							</div>

						</template>
					</el-table-column>
					<el-table-column label="形象照" prop="userImg" width="230">
						<template slot-scope="scope">
							<div v-if="scope.row.userData == null || scope.row.userData.userImg == ''">
								暂无图片
							</div>
							<div v-if="scope.row.userData">
								<el-popover v-for="(item,index) in scope.row.userData.userImg.split(',')" :key="index"
									placement="top-start" style="margin-right: 5px" title="" trigger="hover">
									<img slot="reference" :src="item" alt=""
										style="width: 50px; height: 50px;margin: 3px;">
									<img :src="item" alt="" style="width: 200px; height: 200px">
								</el-popover>
							</div>
						</template>
					</el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeFs" @current-change="handleCurrentChangeFs"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="fensiData.total">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的收藏" name="guanzhu">
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" class="nf-data-table" :data="guanzhuData.records">
					<el-table-column prop="followId" label="编号" fixed="left" width="80"></el-table-column>
					<el-table-column label="用户昵称" prop="byUserName">
						<template slot-scope="scope">

							<span class="nf-link" @click="updates(scope.row.byUserId)">{{
									scope.row.byUserName ? scope.row.byUserName : '未绑定'
								}}</span>
						</template>
					</el-table-column>
					<el-table-column label="头像" prop="byAvatar" width="230">
						<template slot-scope="scope">
							<div v-if="scope.row.byAvatar == null || scope.row.byAvatar == ''">
								暂无图片
							</div>
							<div v-if="scope.row.byAvatar">
								<el-popover v-for="(item,index) in scope.row.byAvatar.split(',')" :key="index"
									placement="top-start" style="margin-right: 5px" title="" trigger="hover">
									<img slot="reference" :src="item" alt=""
										style="width: 50px; height: 50px;margin: 3px;">
									<img :src="item" alt="" style="width: 200px; height: 200px">
								</el-popover>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="性别" prop="bySex">
						<template slot-scope="scope">
							<span v-if="scope.row.bySex==1">男</span>
							<span v-if="scope.row.bySex==2">女</span>
						</template>
					</el-table-column>
					<el-table-column label="真实姓名" prop="realName">
						<template slot-scope="scope">
					
							<span class="nf-link" @click="updates(scope.row.byUserId)">{{
									scope.row.userData ? scope.row.userData.realName : '未绑定'
								}}</span>
						</template>
					</el-table-column>
					<el-table-column label="性别" prop="sex">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.sex==1">男</span>
								<span v-if="scope.row.userData.sex==2">女</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="年龄" prop="userData.age">
					</el-table-column>
					<el-table-column label="生日" prop="userData.birthday">
					</el-table-column>
					<el-table-column label="身高" prop="userData.userHeight">
					</el-table-column>
					<el-table-column label="体重" prop="userData.userWeight">
					</el-table-column>
					<el-table-column label="学历" prop="userData.education">
					</el-table-column>
					<el-table-column label="职业" prop="userData.career">
					</el-table-column>
					<el-table-column label="公司名称" prop="userData.corporateName">
					</el-table-column>
					<el-table-column label="家乡地址" prop="userData.homeProvince">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span>{{ scope.row.userData.homeProvince + '' + scope.row.userData.homeCity + '' + scope.row.userData.homeCounty }}</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="所在地地址" prop="userData.locationProvince">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span>{{ scope.row.userData.locationProvince + '' + scope.row.userData.locationCity + '' + scope.row.userData.locationCounty }}</span>
							</div>
					
						</template>
					</el-table-column>
					<el-table-column label="月收入" prop="userData.income">
					</el-table-column>
					<el-table-column label="兴趣爱好" prop="userData.interest">
					</el-table-column>
					<!-- <el-table-column label="感情观" prop="userData.feelingAngle">
					</el-table-column>
					<el-table-column label="心仪的TA" prop="userData.idealAspect">
					</el-table-column> -->
					<el-table-column label="微信号" prop="userData.wxNumber">
					</el-table-column>
					<!-- <el-table-column label="曝光值" prop="userData.fraction">
					</el-table-column> -->
					<el-table-column label="婚姻状况" prop="marriageStatus">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.marriageStatus==1">未婚</span>
								<span v-if="scope.row.userData.marriageStatus==2">离异</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="有无房产" prop="hasHouse">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.hasHouse==1">有</span>
								<span v-if="scope.row.userData.hasHouse==0">无</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="购车情况" prop="vehicle">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.vehicle==1">有</span>
								<span v-if="scope.row.userData.vehicle==0">无</span>
							</div>
					
						</template>
					</el-table-column>
					<el-table-column label="形象照" prop="userImg" width="230">
						<template slot-scope="scope">
							<div v-if="scope.row.userData == null || scope.row.userData.userImg == ''">
								暂无图片
							</div>
							<div v-if="scope.row.userData">
								<el-popover v-for="(item,index) in scope.row.userData.userImg.split(',')" :key="index"
									placement="top-start" style="margin-right: 5px" title="" trigger="hover">
									<img slot="reference" :src="item" alt=""
										style="width: 50px; height: 50px;margin: 3px;">
									<img :src="item" alt="" style="width: 200px; height: 200px">
								</el-popover>
							</div>
						</template>
					</el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeGz" @current-change="handleCurrentChangeGz"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="guanzhuData.total">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="浏览过我的" name="xihuan">
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" class="nf-data-table" :data="dianzanData.records">
					<el-table-column prop="browseId" label="编号" fixed="left" width="80"></el-table-column>
					<el-table-column label="真实姓名" prop="realName">
						<template slot-scope="scope">

							<span class="nf-link" @click="updates(scope.row.byUserId)">{{
									scope.row.userData ? scope.row.userData.realName : '未绑定'
								}}</span>
						</template>
					</el-table-column>
					<el-table-column label="性别" prop="sex">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.sex==1">男</span>
								<span v-if="scope.row.userData.sex==2">女</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="年龄" prop="userData.age">
					</el-table-column>
					<el-table-column label="生日" prop="userData.birthday">
					</el-table-column>
					<el-table-column label="身高" prop="userData.userHeight">
					</el-table-column>
					<el-table-column label="体重" prop="userData.userWeight">
					</el-table-column>
					<el-table-column label="学历" prop="userData.education">
					</el-table-column>
					<el-table-column label="职业" prop="userData.career">
					</el-table-column>
					<el-table-column label="公司名称" prop="userData.corporateName">
					</el-table-column>
					<el-table-column label="家乡地址" prop="userData.homeProvince">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span>{{ scope.row.userData.homeProvince + '' + scope.row.userData.homeCity + '' + scope.row.userData.homeCounty }}</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="所在地地址" prop="userData.locationProvince">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span>{{ scope.row.userData.locationProvince + '' + scope.row.userData.locationCity + '' + scope.row.userData.locationCounty }}</span>
							</div>

						</template>
					</el-table-column>
					<el-table-column label="月收入" prop="userData.income">
					</el-table-column>
					<el-table-column label="兴趣爱好" prop="userData.interest">
					</el-table-column>
					<!-- <el-table-column label="感情观" prop="userData.feelingAngle">
					</el-table-column>
					<el-table-column label="心仪的TA" prop="userData.idealAspect">
					</el-table-column> -->
					<el-table-column label="微信号" prop="userData.wxNumber">
					</el-table-column>
					<!-- <el-table-column label="曝光值" prop="userData.fraction">
					</el-table-column> -->
					<el-table-column label="婚姻状况" prop="marriageStatus">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.marriageStatus==1">未婚</span>
								<span v-if="scope.row.userData.marriageStatus==2">离异</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="有无房产" prop="hasHouse">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.hasHouse==1">有</span>
								<span v-if="scope.row.userData.hasHouse==0">无</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="购车情况" prop="vehicle">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.vehicle==1">有</span>
								<span v-if="scope.row.userData.vehicle==0">无</span>
							</div>

						</template>
					</el-table-column>
					<el-table-column label="形象照" prop="userImg" width="230">
						<template slot-scope="scope">
							<div v-if="scope.row.userData == null || scope.row.userData.userImg == ''">
								暂无图片
							</div>
							<div v-if="scope.row.userData">
								<el-popover v-for="(item,index) in scope.row.userData.userImg.split(',')" :key="index"
									placement="top-start" style="margin-right: 5px" title="" trigger="hover">
									<img slot="reference" :src="item" alt=""
										style="width: 50px; height: 50px;margin: 3px;">
									<img :src="item" alt="" style="width: 200px; height: 200px">
								</el-popover>
							</div>
						</template>
					</el-table-column>
					<!-- <el-table-column fixed="right" prop="status" label="操作" width="100">
						<template slot-scope="scope">
							<el-button size="mini" type="danger" :disabled="!isAuth('userList:delete')"
								@click="selectShop(scope.row,2)">取消喜欢</el-button>
						</template>
					</el-table-column> -->
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeDz1" @current-change="handleCurrentChangeDz1"
						:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="dianzanData.total">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<!-- <el-tab-pane label="喜欢我的" name="xihuanwo">
				<el-table v-loading="tableDataLoading" class="nf-data-table" :data="dianzanData.records">
					<el-table-column prop="followId" label="编号" fixed="left" width="80"></el-table-column>
					<el-table-column label="真实姓名" prop="realName">
						<template slot-scope="scope">

							<span class="nf-link" @click="updates(scope.row.byUserId)">{{
									scope.row.userData ? scope.row.userData.realName : '未绑定'
								}}</span>
						</template>
					</el-table-column>
					<el-table-column label="性别" prop="sex">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.sex==1">男</span>
								<span v-if="scope.row.userData.sex==2">女</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="年龄" prop="userData.age">
					</el-table-column>
					<el-table-column label="生日" prop="userData.birthday">
					</el-table-column>
					<el-table-column label="身高" prop="userData.userHeight">
					</el-table-column>
					<el-table-column label="体重" prop="userData.userWeight">
					</el-table-column>
					<el-table-column label="学历" prop="userData.education">
					</el-table-column>
					<el-table-column label="职业" prop="userData.career">
					</el-table-column>
					<el-table-column label="公司名称" prop="userData.corporateName">
					</el-table-column>
					<el-table-column label="家乡地址" prop="userData.homeProvince">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span>{{ scope.row.userData.homeProvince + '' + scope.row.userData.homeCity + '' + scope.row.userData.homeCounty }}</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="所在地地址" prop="userData.locationProvince">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span>{{ scope.row.userData.locationProvince + '' + scope.row.userData.locationCity + '' + scope.row.userData.locationCounty }}</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="月收入" prop="userData.income">
					</el-table-column>
					<el-table-column label="兴趣爱好" prop="userData.interest">
					</el-table-column>
					<el-table-column label="感情观" prop="userData.feelingAngle">
					</el-table-column>
					<el-table-column label="心仪的TA" prop="userData.idealAspect">
					</el-table-column>
					<el-table-column label="微信号" prop="userData.wxNumber">
					</el-table-column>
					<el-table-column label="曝光值" prop="userData.fraction">
					</el-table-column>
					<el-table-column label="婚姻状况" prop="marriageStatus">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.marriageStatus==1">未婚</span>
								<span v-if="scope.row.userData.marriageStatus==2">离异</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="有无房产" prop="hasHouse">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.hasHouse==1">有</span>
								<span v-if="scope.row.userData.hasHouse==0">无</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="购车情况" prop="vehicle">
						<template slot-scope="scope">
							<div v-if="scope.row.userData">
								<span v-if="scope.row.userData.vehicle==1">有</span>
								<span v-if="scope.row.userData.vehicle==0">无</span>
							</div>

						</template>
					</el-table-column>
					<el-table-column label="形象照" prop="userImg" width="230">
						<template slot-scope="scope">
							<div v-if="scope.row.userData == null || scope.row.userData.userImg == ''">
								暂无图片
							</div>
							<div v-if="scope.row.userData">
								<el-popover v-for="(item,index) in scope.row.userData.userImg.split(',')" :key="index"
									placement="top-start" style="margin-right: 5px" title="" trigger="hover">
									<img slot="reference" :src="item" alt=""
										style="width: 50px; height: 50px;margin: 3px;">
									<img :src="item" alt="" style="width: 200px; height: 200px">
								</el-popover>
							</div>
						</template>
					</el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeDz2" @current-change="handleCurrentChangeDz2"
						:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="dianzanData.total">
					</el-pagination>
				</div>
			</el-tab-pane> -->
			<!-- <el-tab-pane label="曝光值明细" name="shoucang">
				<el-table v-loading="tableDataLoading" class="nf-data-table" :data="userDataCp.records">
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
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeCp" @current-change="handleCurrentChangeCp"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="userDataCp.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的动态" name="dongtai">
				<el-table v-loading="tableDataLoading" class="nf-data-table" :data="dongtaiData.records">
					<el-table-column fixed prop="talkId" label="编号" width="80"></el-table-column>
					<el-table-column prop="content" label="发布内容">
					</el-table-column>
					<el-table-column prop="imgUrl" label="发布图片" width="210">
						<template slot-scope="scope">
							<div v-for="(item,index) in scope.row.img.split(',')"
								style="display: inline-block;width: 60px;">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px;margin-bottom: 10px;" :src="item" alt=""
										slot="reference">
									<img style="width: 300px; height: auto" :src="item" alt="">
								</el-popover>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="videoUrl" label="发布视频" width="210">
						<template slot-scope="scope">
							<div>
								<video style="width: 100px;height: 100px;" v-if="scope.row.videoUrl"
									:src="scope.row.videoUrl" type="audio/wav" controls="controls"></video>
								<span v-else>暂无视频</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="commentCount" label="评论次数" width="80"></el-table-column>
					<el-table-column prop="goodTalkCount" label="点赞次数" width="80"></el-table-column>
					<el-table-column prop="shareNum" label="转发次数" width="80"></el-table-column>
					<el-table-column prop="auditContent" label="审核/下架理由" width="180"></el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
					<el-table-column prop="status" label="状态" width="80" fixed="right">
						<template slot-scope="scope">
							<span v-if="scope.row.status=='1'">待审核</span>
							<span v-if="scope.row.status=='2'">已发布</span>
							<span v-if="scope.row.status=='3'">已下架</span>
						</template>
					</el-table-column>
					<el-table-column label="操作" width="150" align="center" fixed="right">
						<template slot-scope="scope">
							<el-button size="mini" type="primary" @click="talkAbout(scope.row)" style="margin: 5px;">
								留言列表</el-button>
							<el-button size="mini" type="danger" :disabled="!isAuth('dynamic:delete')"
								style="margin: 5px;" @click="advertdeletes(scope.row)">删除动态</el-button>
						</template>
					</el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeDt" @current-change="handleCurrentChangeDt"
						:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="dongtaiData.total">
					</el-pagination>
				</div>
			</el-tab-pane> -->

			<!-- <el-tab-pane label="购买记录" name="dingdan">
				<el-table v-loading="tableDataLoading" class="nf-data-table" :data="dingdanData.records">
					<el-table-column prop="recordId" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="type" label="获取类型">
						<template slot-scope="scope">
							<span v-if="scope.row.type==1">免费次数</span>
							<span v-if="scope.row.type==2">支付购买</span>
						</template>
					</el-table-column>
					<el-table-column prop="money" label="购买金额">
					</el-table-column>
					<el-table-column prop="userPhone" label="购买的手机号">
						<template slot-scope="scope">
							<span style="color: #008000;cursor: pointer;"
								@click="updates(scope.row.buyUserId)">{{ scope.row.userPhone }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="avatar" label="头像" width="100">
						<template slot-scope="scope">
							<img v-if="scope.row.avatar" :src="scope.row.avatar" width="40" height="40" />
							<span v-else>暂无图片</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160">
					</el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeDd" @current-change="handleCurrentChangeDd"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="dingdanData.total">
					</el-pagination>
				</div>
			</el-tab-pane> -->

			<el-tab-pane label="我的消息" name="xiaoxi">
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" class="nf-data-table" :data="tousuData.records">
					<el-table-column prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="title" label="消息标题">
					</el-table-column>
					<el-table-column prop="content" label="消息内容">
					</el-table-column>
					<el-table-column prop="createAt" label="创建时间">
					</el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeWdxx" @current-change="handleCurrentChangeWdxx"
						:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="tousuData.total">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<!-- <el-tab-pane label="点赞消息" name="dianzan">
				<el-table v-loading="tableDataLoading" class="nf-data-table" :data="tousuData.records">
					<el-table-column prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="byUserName" label="点赞用户">
						<template slot-scope="scope">
							<span style="color: #008000;cursor: pointer;"
								@click="updates(scope.row.byUserId)">{{ scope.row.byUserName }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="content" label="消息内容">
					</el-table-column>
					<el-table-column prop="createAt" label="创建时间">
					</el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeWdxx" @current-change="handleCurrentChangeWdxx"
						:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="tousuData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="评论消息" name="pinglunxx">
				<el-table v-loading="tableDataLoading" class="nf-data-table" :data="tousuData.records">
					<el-table-column prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="byUserName" label="评论用户">
						<template slot-scope="scope">
							<span style="color: #008000;cursor: pointer;"
								@click="updates(scope.row.byUserId)">{{ scope.row.byUserName }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="content" label="消息内容">
					</el-table-column>
					<el-table-column prop="createAt" label="创建时间">
					</el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeWdxx" @current-change="handleCurrentChangeWdxx"
						:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="tousuData.total">
					</el-pagination>
				</div>
			</el-tab-pane> -->
			<!-- <el-tab-pane label="过滤用户" name="guolv">
				<el-table v-loading="tableDataLoading" class="nf-data-table" :data="guolvData.records">
					<el-table-column prop="filterId" label="编号" fixed="left" width="80"></el-table-column>
					<el-table-column label="用户昵称" prop="filterName">
						<template slot-scope="scope">
							<span class="nf-link" @click="updates(scope.row.filterUserId)">{{
        					scope.row.filterName ? scope.row.filterName : '未绑定'
        				}}</span>
						</template>
					</el-table-column>
					<el-table-column label="手机号" prop="filterPhone">
					</el-table-column>
					<el-table-column label="创建时间" prop="createTime">
					</el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeGl" @current-change="handleCurrentChangeGl"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="guolvData.total">
					</el-pagination>
				</div>
			</el-tab-pane> -->
			<!-- 不可提现添加金额 -->
			<el-dialog title="修改金额" :visible.sync="dialogFormVisible1" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">修改类型：</span>
					<el-radio-group v-model="type">
						<el-radio :label="1">添加</el-radio>
						<el-radio :label="2">减少</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">金额：</span>
					<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
						placeholder="请输入金额"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible1 = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeTo1()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 修改年龄 -->
			<el-dialog title="修改信息" :visible.sync="dialogFormVisible2" center>
				<div style="margin-bottom: 10px;" v-if="indexType!=4&&indexType!=5">
					<span style="width: 200px;display: inline-block;text-align: right;">年龄：</span>
					<el-input style="width:50%;" v-model="age" type="number" :min="0" :controls="false"
						placeholder="请输入年龄"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="indexType==4||indexType==5">
					<span style="width: 200px;display: inline-block;text-align: right;">佣金比例：</span>
					<el-input style="width:50%;" v-model="age" type="number" :min="0" :controls="false"
						placeholder="输入佣金比例"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible2 = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeTo2()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 修改年龄 -->
			<el-dialog title="修改自动回复" :visible.sync="dialogFormVisible5" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">自动回复：</span>
					<el-input style="width:50%;" v-model="msg" type="text" placeholder="请输入自动回复"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible5 = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeTo3()">确 定</el-button>
				</div>
			</el-dialog>

			<!-- 聊天内容 -->
			<el-dialog title="聊天内容" :visible.sync="dialogFormVisible4" center>
				<el-table v-loading="tableDataLoading1" class="nf-data-table" :data="pinglunDatas.records">
					<el-table-column prop="commentId" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="nickName" label="用户昵称">
						<template slot-scope="scope">
							<div class="nf-link" @click="updates(scope.row.userId)">
								{{scope.row.nickName ? scope.row.nickName : '未绑定'}}
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="imageUrl" label="用户头像">
						<template slot-scope="scope">
							<div v-if="scope.row.imageUrl == null || scope.row.imageUrl == ''">
								暂无图片
							</div>
							<div v-else>
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="scope.row.imageUrl" alt=""
										slot="reference">
									<img style="width: 200px; height: 200px" :src="scope.row.imageUrl" alt="">
								</el-popover>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="content" label="信息内容" width="280">
						<template slot-scope="scope">
							<div>{{scope.row.content}}</div>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="150">
					</el-table-column>
				</el-table>
				<div class="nf-table-card__footer">
					<el-pagination @size-change="handleSizeChangeLtnr" @current-change="handleCurrentChangeLtnr"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit1" :current-page="page1"
						layout="total,sizes, prev, pager, next" :total="pinglunDatas.total">
					</el-pagination>
				</div>
			</el-dialog>
			<!-- 添加/修改常用语 -->
			<el-dialog :title="title2" :visible.sync="dialogFormVisible3" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">常用语：</span>
					<el-input style="width:50%;" v-model="contents" type="text" placeholder="请输入常用语"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible3 = false">取 消</el-button>
					<el-button type="primary" @click="addGuanjianci()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 修改信息 -->
			<el-dialog title="修改信息" :visible.sync="dialogFormVisibleU" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">微信名称：</span>
					<el-input style="width:50%;" v-model="userNameU" type="text" placeholder="请输入微信名称"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">手机号：</span>
					<el-input style="width:50%;" v-model="phoneU" type="text" placeholder="请输入手机号"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">邀请人邀请码：</span>
					<el-input style="width:50%;" v-model="inviterCodeU" type="text" placeholder="请输入邀请人邀请码"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">邀请码：</span>
					<el-input style="width:50%;" v-model="invitationCodeU" type="text" placeholder="请输入邀请码"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">真实姓名：</span>
					<el-input style="width:50%;" v-model="realNameU" type="text" placeholder="请输入真实姓名"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">生日：</span>
					<el-date-picker style="width: 50%;" v-model="birthdayU" align="right" type="date"
						format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="请选择生日">
					</el-date-picker>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">图像：</span>
					<div style="display: inline-block;">
						<el-upload class="avatar-uploader" v-model="avatarU" :action="$http.adornUrl('alioss/upload')"
							:show-file-list="false" :on-success="handleAvatarSuccess1">
							<img v-if="avatarU" :src="avatarU" class="avatar" style="width: 148px;height: 148px;" />
							<i v-else class="el-icon-plus avatar-uploader-icon"
								style="font-size: 28px;color: #8c939d"></i>
						</el-upload>
					</div>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisibleU = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeToU()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 修改钥匙数量 -->
			<el-dialog title="修改钥匙数量" :visible.sync="dialogFormVisibleYs" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">修改类型：</span>
					<el-radio-group v-model="type">
						<el-radio :label="1">添加</el-radio>
						<el-radio :label="2">减少</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">数量：</span>
					<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
						placeholder="请输入数量"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisibleYs = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeToYs()">确 定</el-button>
				</div>
			</el-dialog>
		</el-tabs>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				openValue: 1,
				closeValue: 0,
				state: 0,
				limit: 10,
				page: 1,
				limit1: 10,
				page1: 1,
				size: 10,
				userId: '',
				money: '',
				title: '',
				content: '',
				phone: '',
				startTime: '',
				endTime: '',
				invitationCode: '',
				feiDatamin: '',
				info: {
					stockDate: this.getNowTime(), //日期
				},
				info2: {
					stockDate2: this.getNowTime2(), //日期
				},
				tablejifen: '',
				autonymData: {},
				tablemoney: {},
				tablenum: {},
				tableData: {},
				userData: {},
				userDataLl: {},
				userDataCp: {},
				userDataJp: {},
				fangkeData: {},
				tableDatamin: [],
				withdrawData: {},
				walletData: {},
				rechargeData: {},
				sendData: [],
				takeData: {},
				jiedanData: {},
				dingdanData: {},
				fensiData: {},
				guanzhuData: {},
				tableDataZz: {},
				activeName: 'first',
				dialogFormVisible: false,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				dialogFormVisible3: false,
				dialogFormVisible4: false,
				dialogFormVisible5: false,
				dialogFormVisibleYs:false,
				tableDataLoading: true,
				tableDataLoading1: true,
				relation_id: '',
				relationId: '',
				tkstatus: '',
				invitation: '',
				nowMonthOver: '',
				lastMonthOver: '',
				nowMonthPaid: '',
				lastMonthPaid: '',
				nowMonthOrderNumber: '',
				nowDayOrderNumber: '',
				hasCash: '',
				search: 0,
				classifyIds: 0,
				statusId: -1,
				myPhone: '',
				type: '',
				age: '',
				msg: '',
				chatConversationId: '',
				contents: '',
				guanjianciId: '',
				title2: '添加关键词',
				liaotianData: {},
				huihuaData: {},
				guanjianciData: {},
				tuanduiData: {},
				userId: '',
				tousuData: {},
				dongtaiData: {},
				dianzanData: {},
				pinglunData: {},
				pinglunDatas: {},
				dashangData: {},
				types: 1,
				typesList: [{
						type: 1,
						name: '一级'
					},
					{
						type: 2,
						name: '二级'
					}
				],
				states: 3,
				statesnum: [{
					value: 0,
					label: '投保'
				}, {
					value: 1,
					label: '竞拍中'
				}, {
					value: 2,
					label: '已结束'
				}],
				typeLl: 1,
				// 修改信息
				dialogFormVisibleU: false,
				inviterCodeU: '',
				avatarU: '',
				userNameU: '',
				phoneU: '',
				realNameU: '',
				birthdayU: '',
				invitationCodeU: '',
				indexType: '',
				guolvData: {},
				tableDataZl: {},

			}
		},
		// watch:{
		// 	userId(name){
		// 		this.userId = this.$route.query.userId
		// 		console.log('this.userId',this.userId)
		// 	}
		// },
		methods: {
			// 返回上一级
			prev() {
				this.$router.back()
			},
			// 详情跳转
			updates(userId) {
				this.$router.push({
					path: '/userDetail1',
					query: {
						userId: userId
					}
				})
			},
			// 详情跳转
			updates1(userId) {
				this.$router.push({
					path: '/userDetail1',
					query: {
						userId: userId
					}
				})
			},
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() //得到月份
				var date = now.getDate() //得到日期
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
			},
			//处理默认选中当前日期
			getNowTime2() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() - now.getMonth() //得到月份
				var date = now.getDate() - now.getDate() + 1 //得到日期
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
			},
			// tabs切换
			handleClick(tab, event) {
				if (tab._props.label == '用户详情') {
					this.dataSelect()
				}

				if (tab._props.label == '提现记录') {
					this.limit = 10,
						this.page = 1,
						this.withdrawSelect()
				}
				if (tab._props.label == '钱包明细') {
					this.limit = 10
					this.page = 1
					this.walletSelect()
				}
				if (tab._props.label == '钥匙明细') {
					this.limit = 10
					this.page = 1
					this.yaoshiSelect()
				}
				
				if (tab._props.label == '支付明细') {
					this.limit = 10
					this.page = 1
					this.rechargeSelect()
				}

				if (tab._props.label == '曝光值明细') {
					this.limit = 10
					this.page = 1
					this.InformationSelect()
				}
				if (tab._props.label == '购买记录') {
					this.limit = 10
					this.page = 1
					this.types = 2
					this.dingdanSelect()
				}

				if (tab._props.label == '浏览记录') {
					this.limit = 10
					this.page = 1
					this.typeLl = 1
					this.userSelect()
				}

				if (tab._props.label == '联系我的') {
					this.limit = 10
					this.page = 1
					this.state = 0
					this.fensiSelect()
				}
				if (tab._props.label == '我的收藏') {
					this.limit = 10
					this.page = 1
					this.state = 0
					this.guanzhuSelect()
				}
				if (tab._props.label == '浏览过我的') {
					this.limit = 10
					this.page = 1
					this.dianzanSelect(1)
				}
				if (tab._props.label == '喜欢我的') {
					this.limit = 10
					this.page = 1
					this.dianzanSelect(2)
				}


				if (tab._props.label == '我的消息') {
					this.limit = 10
					this.page = 1
					this.states = 6
					this.tousuSelect()
				}
				if (tab._props.label == '点赞消息') {
					this.limit = 10
					this.page = 1
					this.states = 7
					this.tousuSelect()
				}
				if (tab._props.label == '评论消息') {
					this.limit = 10
					this.page = 1
					this.states = 9
					this.tousuSelect()
				}

				if (tab._props.label == '我的动态') {
					this.limit = 10
					this.page = 1
					this.dongtaiSelect()
				}


				if (tab._props.label == '我的打赏') {
					this.limit = 10
					this.page = 1
					this.dashangSelect()
				}

				if (tab._props.label == '我的团队') {
					this.limit = 10
					this.page = 1
					this.types = 1
					this.tuanduiSelect1()
				}
				if (tab._props.label == '过滤用户') {
					this.limit = 10
					this.page = 1
					this.guolvSelect()
				}
				if (tab._props.label == '用户资料') {
					this.dataSelectZl()
				}

			},
			handleSizeChange(val) {
				this.limit = val
				this.teamSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.teamSelect()
			},
			handleSizeChangeTx(val) {
				this.limit = val
				this.withdrawSelect()
			},
			handleCurrentChangeTx(val) {
				this.page = val
				this.withdrawSelect()
			},
			handleSizeChangeQbmx(val) {
				this.limit = val
				this.walletSelect()
			},
			handleCurrentChangeQbmx(val) {
				this.page = val
				this.walletSelect()
			},
			handleSizeChangeYs(val) {
				this.limit = val
				this.yaoshiSelect()
			},
			handleCurrentChangeYs(val) {
				this.page = val
				this.yaoshiSelect()
			},
			
			handleSizeChangeCzmx(val) {
				this.limit = val
				this.rechargeSelect()
			},
			handleCurrentChangeCzmx(val) {
				this.page = val
				this.rechargeSelect()
			},
			handleSizeChangeDd(val) {
				this.limit = val
				this.dingdanSelect()
			},
			handleCurrentChangeDd(val) {
				this.page = val
				this.dingdanSelect()
			},
			handleSizeChangeLtnr(val) {
				this.limit1 = val
				this.pinglunSelects(this.talkId)
			},
			handleCurrentChangeLtnr(val) {
				this.page1 = val
				this.pinglunSelects(this.talkId)
			},
			handleSizeChangeWdxx(val) {
				this.limit = val
				this.tousuSelect()
			},
			handleCurrentChangeWdxx(val) {
				this.page = val
				this.tousuSelect()
			},
			handleSizeChangeLl(val) {
				this.limit = val
				this.userSelect()
			},
			handleCurrentChangeLl(val) {
				this.page = val
				this.userSelect()
			},
			handleSizeChangeCp(val) {
				this.limit = val
				this.InformationSelect()
			},
			handleCurrentChangeCp(val) {
				this.page = val
				this.InformationSelect()
			},

			handleSizeChangeZz(val) {
				this.limit = val
				this.sendSelect()
			},
			handleCurrentChangeZz(val) {
				this.page = val
				this.sendSelect()
			},


			handleSizeChange7(val) {
				this.limit = val
				this.feiSelect()
			},
			handleCurrentChange7(val) {
				this.page = val
				this.feiSelect()
			},
			handleSizeChangeFs(val) {
				this.limit = val
				this.fensiSelect()
			},
			handleCurrentChangeFs(val) {
				this.page = val
				this.fensiSelect()
			},
			handleSizeChangeGz(val) {
				this.limit = val
				this.guanzhuSelect()
			},
			handleCurrentChangeGz(val) {
				this.page = val
				this.guanzhuSelect()
			},
			handleSizeChangeLtjl(val) {
				this.limit = val
				this.liaotianSelect()
			},
			handleCurrentChangeLtjl(val) {
				this.page = val
				this.liaotianSelect()
			},

			handleSizeChangeJp(val) {
				this.limit = val
				this.jingpaiSelect()
			},
			handleCurrentChangeJp(val) {
				this.page = val
				this.jingpaiSelect()
			},
			handleSizeChangeZuanzeng(val) {
				this.limit = val
				this.tuanduiSelect()
			},
			handleCurrentChangeZuanzeng(val) {
				this.page = val
				this.tuanduiSelect()
			},
			handleSizeChangeKtjl(val) {
				this.limit = val
				this.yhqSelect()
			},
			handleCurrentChangeKtjl(val) {
				this.page = val
				this.yhqSelect()
			},


			handleSizeChangeDt(val) {
				this.limit = val
				this.dongtaiSelect()
			},
			handleCurrentChangeDt(val) {
				this.page = val
				this.dongtaiSelect()
			},
			handleSizeChangeDz1(val) {
				this.limit = val
				this.dianzanSelect(1)
			},
			handleCurrentChangeDz1(val) {
				this.page = val
				this.dianzanSelect(1)
			},
			handleSizeChangeDz2(val) {
				this.limit = val
				this.dianzanSelect(2)
			},
			handleCurrentChangeDz2(val) {
				this.page = val
				this.dianzanSelect(2)
			},

			handleSizeChange19(val) {
				this.limit = val
				this.dashangSelect()
			},
			handleCurrentChange19(val) {
				this.page = val
				this.dashangSelect()
			},
			handleSizeChangeTd(val) {
				this.limit = val
				this.tuanduiSelect1()
			},
			handleCurrentChangeTd(val) {
				this.page = val
				this.tuanduiSelect1()
			},
			handleSizeChangeGl(val) {
				this.limit = val
				this.guolvSelect()
			},
			handleCurrentChangeGl(val) {
				this.page = val
				this.guolvSelect()
			},
			timeDate2() {
				this.rechargeSelect()
			},
			// 可提现金额
			withdraw(id, val) {
				if (val == 0) {
					this.$message({
						message: '可提现金额为0元',
						type: 'error',
						duration: 1500,
						onClose: () => {
							this.dataSelect()
						}
					})
				} else {
					this.$confirm(`确定要推送提现消息吗?`, '提示', {
						confirmButtonText: '确定',
						cancelButtonText: '取消',
						type: 'warning'
					}).then(() => {
						this.$http({
							url: this.$http.adornUrl(`user/notification/${id}`),
							method: 'post',
							data: this.$http.adornData({})
						}).then(({
							data
						}) => {
							this.$message({
								message: '推送成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						})
					}).catch(() => {})
				}

			},
			// 不可提现金额充值
			rechargenone() {
				this.dialogFormVisible1 = true
			},
			StairNoticeTo1() {
				let userId = this.$route.query.userId
				if (this.type == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择修改类型',
						type: 'warning'
					})
					return
				}
				if (this.money == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入金额',
						type: 'warning'
					})
					return
				}
				this.$http({
					url: this.$http.adornUrl(`user/addCannotMoney/${userId}/${this.money}/${this.type}`),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.type = ''
								this.money = ''
								this.dataSelect()
							}
						})
						this.dialogFormVisible1 = false
					} else {
						this.$message.error(data.msg)
					}

				})
			},
			StairNoticeTo2() {
				let userId = this.$route.query.userId
				let datas = {}
				datas.userId = userId
				if (this.indexType == 4) {
					datas.zhiRate = this.age
				} else if (this.indexType == 5) {
					datas.feiRate = this.age
				} else {
					datas.age = this.age
				}
				this.$http({
					url: this.$http.adornUrl('user/updateUserByUserId'),
					method: 'post',
					data: this.$http.adornData(datas)
				}).then(({
					data
				}) => {
					console.log('data', data)
					this.$message({
						message: '修改成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dialogFormVisible2 = false
							this.dataSelect()
						}
					})
				})
			},
			// 更改状态
			stateChange(userId) {
				this.$confirm(`确定要更改用户状态吗?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`user/updateUserStatusByUserId?userId=${userId}`),
						method: 'get',
						data: this.$http.adornData({})
					}).then(({
						data
					}) => {
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					})
				}).catch(() => {})
			},
			// 修改性别
			sexChange(userId, sex) {
				var sexs = 1;
				if (sex == 1) {
					sexs = 2
				}
				if (sex == 2) {
					sexs = 1
				}
				this.$confirm(`确定要更改用户性别吗?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('user/updateUserByUserId'),
						method: 'post',
						data: this.$http.adornData({
							'userId': userId,
							'sex': sexs
						})
					}).then(({
						data
					}) => {
						console.log('data', data)
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					})
				}).catch(() => {})
			},
			ageChange(userId, age) {
				this.indexType = ''
				this.age = age
				this.dialogFormVisible2 = true
			},
			// 获取数据列表
			dataSelect() {
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl(`user/${userId}`),
					method: 'get',
					params: this.$http.adornParams({
						// 'userId': userId
					})
				}).then(({
					data
				}) => {
					if (data.code === 0) {
						let returnData = data.data
						this.tablenum = returnData
						this.tablemoney = returnData
						this.tableData = returnData.userEntity
						this.phone = returnData.userEntity.phone
						this.invitationCode = returnData.userEntity.invitationCode
					}
				})
			},
			// 获取团队成员
			teamSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('user/selectInviteByUserIdLists'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableDatamin = returnData
				})
			},
			// 非直属
			feiSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('user/selectInvitationCodeByUserIdLists'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'invitationCode': this.invitationCode
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.feiDatamin = returnData
				})
			},
			// 浏览记录
			userSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/scBrowse/getMyBrowse'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						// 'type': this.typeLl

					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					for (var i in data.data.list) {
						if (data.data.list[i].orderTaking.homepageImg != '') {
							data.data.list[i].homepageImgs = data.data.list[i].orderTaking.homepageImg.split(',')
						}

					}
					let returnData = data.data
					this.userDataLl = returnData
				})
			},
			// 获取用户提现记录
			withdrawSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('/cash/selectPayDetails'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.withdrawData = returnData
				})
			},
			// 获取钱包明细
			walletSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('Details/queryUserMoneyDetails'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.walletData = returnData
				})
			},
			// 钥匙明细
			yaoshiSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/loveKeyBuyRecord/page'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						'type':'',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.walletData = returnData
				})
			},
			// 获取支付明细
			rechargeSelect() {
				// if (this.endTime == '') {
				// 	this.endTime = this.info.stockDate
				// }
				// if (this.startTime == '') {
				// 	this.startTime = this.info2.stockDate2
				// }
				let userId = this.$route.query.userId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('cash/selectUserRechargeByUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'endTime': this.endTime,
						'startTime': this.startTime,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if (data.code == 0) {

						let returnData = data.data
						this.rechargeData = returnData
					}
					if (data.code == 500) {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 2500,
							onClose: () => {
								this.tableDataLoading = false
							}
						})
					}
				})
			},
			// 我的铸造
			sendSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/nftCollection/getMyCastingNftList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'status': '',
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableDataZz = returnData
				})
			},

			// 购买记录 订单数据
			dingdanSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/userGetPhoneRecord/getByPhoneList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						'type': '',
						'status': ''
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.dingdanData = returnData
				})
			},
			// 实名认证
			autonymSelect() {
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('student/selectStudentByUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.autonymData = returnData
				})
			},
			// 曝光值明细
			InformationSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/fractionDetail/getFractionDetailList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						'type': '',
						'classify': '',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.userDataCp = returnData
				})
			},
			// 我的竞拍
			jingpaiSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/nftBranch/getAuctionList'),
					method: 'get',
					params: this.$http.adornParams({
						'userId': userId,
						'page': this.page,
						'limit': this.limit,
						'type': this.search,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					for (var i in data.data.records) {
						if (data.data.records[i].img) {
							data.data.records[i].imgs = data.data.records[i].img.split(',')
						}
					}
					let returnData = data.data
					this.userDataJp = returnData
				})
			},
			selectJp() {
				this.page = 1
				this.jingpaiSelect()
			},
			// 查询
			phoneSelect() {
				this.page = 1
				this.InformationSelect()
			},
			// 我的访客
			fangkeSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('userBrowse/myVisitor'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.fangkeData = returnData
				})
			},
			// 联系我的
			fensiSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				let datas = {

				}
				this.$http({
					url: this.$http.adornUrl('chat/charMeList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						// 'type': 1
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.fensiData = returnData
				})
			},
			// 我的收藏
			guanzhuSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/scFollow/getMyScFollowList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						// 'type': 1
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.guanzhuData = returnData
				})
			},
			// 状态
			change(val, userId) {
				this.$http({
					url: this.$http.adornUrl(`user/updateUserStateById?userId=${userId}`),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.fangkeSelect()
						}
					})
				})
			},
			//删除浏览记录
			deleteuser(row) {
				let delid = row.byUserId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/scBrowse/deleteBrowse?userId=' + delid),
						method: 'get',
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.userSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				})
			},
			// 取消关注店铺
			deleteuserGz(row) {
				let delid = row.browseId
				let userId = this.$route.query.userId
				this.$confirm(`确定取消关注该店铺?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/scBrowse/deleteBrowse'),
						method: 'get',
						params: this.$http.adornParams({
							'type': this.typeLl,
							'shopId': row.shopId,
							'userId': userId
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
									this.userSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				})
			},
			// 删除我的访客
			deleteuser1(row) {
				let delid = row.id
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('userBrowse/deleteMyVisitor?id=' + delid),
						method: 'post',
						params: this.$http.adornData({
							'id': delid
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.fangkeSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				})
			},
			// 关注/取关
			select(row) {
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/user/insert?userId=' + userId + '&followUserId=' + row.userId),
					method: 'post',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.fensiSelect()
								this.guanzhuSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {}
						})
					}
				})
			},
			// 取消关注、收藏
			selectShop(row, index) {
				// var dataId = ''
				// var shopId = ''
				// if(index==1){
				// 	dataId = row.dataId
				// 	shopId = ''
				// }else{
				// 	dataId = ''
				// 	shopId = row.shopId
				// }
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/scFollow/saveScFollow'),
					method: 'post',
					params: this.$http.adornParams({
						'type': index,
						'byUserId': row.byUserId,
						// 'shopId':shopId,
						'userId': userId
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
								if (index == 1) {
									this.guanzhuSelect()
								} else {
									this.InformationSelect()
								}
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {}
						})
					}
				})
			},
			// 我的聊天会话
			liaotianSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('chat/selectChatConversationPage'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.liaotianData = returnData;
				})
			},
			// 聊天内容
			complainDetails(row) {
				this.chatConversationId = row.chatConversationId
				this.neirongSelect(this.chatConversationId)
				this.dialogFormVisible4 = true
			},
			// 获取聊天内容列表
			neirongSelect(chatConversationId) {
				this.tableDataLoading1 = true
				this.$http({
					url: this.$http.adornUrl('chat/selectChatContent'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1,
						'limit': this.limit1,
						'chatConversationId': this.chatConversationId
						// 'content': this.content
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading1 = false
					let returnData = data.data;
					this.huihuaData = returnData
				})
			},
			// 我的常用语
			guanjianciSelect() {

				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('message/page/20/' + this.page + '/' + this.limit),
					method: 'get',
					params: this.$http.adornParams({
						// 'page': this.page,
						// 'limit': this.limit,
						// 'chatConversationId': this.chatConversationId
						// 'content': this.content
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.guanjianciData = returnData
				})
			},
			// 添加关键词
			add() {
				this.title2 = '添加关键词'
				this.contents = ''
				this.guanjianciId = ''
				this.dialogFormVisible3 = true
			},
			// 修改关键词
			updateGjc(row) {
				this.title2 = '修改关键词'
				this.contents = row.content
				this.guanjianciId = row.id
				this.dialogFormVisible3 = true
			},
			addGuanjianci() {
				var datas = {}
				let userId = this.$route.query.userId
				if (this.guanjianciId == '') {
					var url = 'message/add'
					datas.state = 20
					datas.userId = userId
					datas.content = this.contents
				}
				if (this.guanjianciId != '') {
					var url = 'message/update'
					datas.state = 20
					datas.userId = userId
					datas.content = this.contents
					datas.id = this.guanjianciId
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData(datas)
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisible3 = false
								this.guanjianciSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {}
						})
					}
				})
			},
			deletes(row) {
				let userId = this.$route.query.userId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`message/delete/${row.id}`),
						method: 'get',
						params: this.$http.adornParams({})
					}).then(({
						data
					}) => {
						this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.guanjianciSelect()
							}
						})
					})
				})
			},
			// 修改自动回复
			msgChange(userId, msg) {
				this.msg = msg
				this.dialogFormVisible5 = true
			},
			// 更改自动回复
			StairNoticeTo3() {
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('user/updateUserByUserId'),
					method: 'post',
					data: this.$http.adornData({
						'userId': userId,
						'msg': this.msg
					})
				}).then(({
					data
				}) => {
					console.log('data', data)
					this.$message({
						message: '修改成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dialogFormVisible5 = false
							this.dataSelect()
						}
					})
				})
			},
			// 我的转增/我收到的转增
			tuanduiSelect() {
				let userId = this.$route.query.userId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/nftCollection/giftGiftTransferList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						'type': this.types
						// 'chatConversationId': this.chatConversationId
						// 'content': this.content
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tuanduiData = returnData
				})
			},
			// 等级选择事件
			animeDat(state) {
				this.page = 1
				this.tuanduiSelect1()
			},
			// 我的团队收入
			tuanduiSelect1() {
				let userId = this.$route.query.userId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/invite/getUserIncomeList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						'type': this.types
						// 'chatConversationId': this.chatConversationId
						// 'content': this.content
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tuanduiData = returnData
				})
			},
			// 我的投诉
			tousuSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('message/selectMessageByUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'state': this.states,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					for (var i in data.data.list) {
						if (data.data.list[i].image) {
							data.data.list[i].image = data.data.list[i].image.split(',')
						}

					}
					let returnData = data.data;
					this.tousuData = returnData;
				})
			},
			// 我的动态
			dongtaiSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/trends/getTrendsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.dongtaiData = returnData;
				})
			},
			// 谈论列表
			talkAbout(row) {
				this.talkId = row.talkId
				this.pinglunSelects(row.talkId)
				this.dialogFormVisible4 = true
			},
			// 获取动态评论数据
			pinglunSelects(talkId) {
				let gambitId = this.$route.query.gambitId
				this.tableDataLoading1 = true
				this.$http({
					url: this.$http.adornUrl('gambit/selectCommentPage'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page - 1,
						'size': this.limit,
						'talkId': talkId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading1 = false
					let returnData = data.data
					this.pinglunDatas = returnData
				})
			},
			// 删除动态
			advertdeletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`gambit/deleteTalkById`),
						method: 'post',
						params: this.$http.adornParams({
							'talkId': row.talkId
						})
					}).then(({
						data
					}) => {
						this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dongtaiSelect()
							}
						})
					})
				})
			},
			// 删除评论
			pldeletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`gambit/deleteCommentById`),
						method: 'post',
						params: this.$http.adornParams({
							'commentId': row.commentId
						})
					}).then(({
						data
					}) => {
						this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.pinglunSelects(this.talkId)
							}
						})
					})
				})
			},
			// 浏览过我的
			dianzanSelect(index) {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				let datas = {
					'page': this.page,
					'limit': this.limit,
					'userId':userId
					// 'type': 2,
				}
				// if (index == 1) {
				// 	datas.userId = userId
				// }
				// if (index == 2) {
				// 	datas.byUserId = userId
				// }
				this.$http({
					url: this.$http.adornUrl('admin/scBrowse/getBrowseMe'),
					method: 'get',
					params: this.$http.adornParams(datas)
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.dianzanData = returnData;
				})
			},
			// 我的卖出
			pinglunSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/nftCollection/getMyBusinessNftList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						'type': this.types,
						'status': ''
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.pinglunData = returnData;
				})
			},
			// 我的打赏
			dashangSelect() {
				this.tableDataLoading1 = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('chat/selectChatConversationPage'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1 - 1,
						'limit': this.limit1,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading1 = false
					let returnData = data.data;
					this.dashangData = returnData;
				})
			},
			// 空投记录
			yhqSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/nftAirdropRecord/getUserReceiveList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.dashangData = returnData;
				})
			},
			// 消息推送
			magNotice() {
				this.dialogFormVisible = true
			},
			// 消息推送
			magNoticeTo() {
				if (this.title == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入标题',
						type: 'warning'
					});
					return
				}
				if (this.content == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入内容',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl('cash/sendMsg'),
					method: 'get',
					params: this.$http.adornParams({
						'title': this.title,
						'content': this.content,
						'phone': this.phone,
						'flag': this.flag
					})
				}).then(({
					data
				}) => {
					this.dialogFormVisible = false
					if (data.status == -100) {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.title = ''
								this.content = ''
								this.userSelect()
							}
						})
					}
					if (data.status == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.title = ''
								this.content = ''
								this.userSelect()
							}
						})
					}
				})
			},
			ageChangeU(row) {
				this.inviterCodeU = row.inviterCode
				this.avatarU = row.avatar
				this.userNameU = row.userName
				this.phoneU = row.phone
				this.invitationCodeU = row.invitationCode
				this.realNameU = row.realName
				this.birthdayU = row.birthday
				this.dialogFormVisibleU = true
			},
			handleAvatarSuccess1(file, fileList) {
				this.avatarU = file.data
			},
			StairNoticeToU() {
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('user/updateUserByUserId'),
					method: 'post',
					data: this.$http.adornData({
						'userId': userId,
						'inviterCode': this.inviterCodeU,
						'avatar': this.avatarU,
						'userName': this.userNameU,
						'phone': this.phoneU,
						'invitationCode': this.invitationCodeU,
						'realName': this.realNameU,
						'birthday': this.birthdayU,
					})
				}).then(({
					data
				}) => {
					console.log('data', data)
					this.$message({
						message: '修改成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dialogFormVisibleU = false
							this.dataSelect()
						}
					})
				})
			},
			ageChangeYj(age, index) {
				this.indexType = index
				this.age = age
				this.dialogFormVisible2 = true
			},
			// 过滤用户
			guolvSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/userFilter/getUserFilterList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.guolvData = returnData
				})
			},
			// 获取用户资料
			dataSelectZl() {
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/userData/selectUserDataByUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'userId': userId
					})
				}).then(({
					data
				}) => {
					if (data.code === 0) {
						if(data.data){
							let returnData = data.data
							this.tableDataZl = returnData
						}
						
					}
				})
			},
			// 修改 钥匙 数量
			rechargenoneYs() {
				this.type = ''
				this.money = ''
				this.dialogFormVisibleYs = true
			},
			StairNoticeToYs() {
				let userId = this.$route.query.userId
				if (this.type == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择修改类型',
						type: 'warning'
					})
					return
				}
				if (this.money == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入数量',
						type: 'warning'
					})
					return
				}
				this.$http({
					url: this.$http.adornUrl(`admin/loveKey/updateUserLoveKeyNum`),
					method: 'post',
					// data: this.$http.adornData({
					params: this.$http.adornParams({
						'userId':userId,
						'num':this.money,
						'type':this.type,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.type = ''
								this.money = ''
								this.dataSelect()
							}
						})
						this.dialogFormVisibleYs = false
					} else {
						this.$message.error(data.msg)
					}
			
				})
			},
		},
		mounted() {
			this.dataSelect()
		},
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

	.nf-filter-actions {
		display: inline-flex;
		align-items: center;
		flex-wrap: wrap;
		gap: 8px;
	}

	.nf-filter-card--in-tab {
		margin-bottom: 12px;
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
		padding-top: 12px;
	}

	.nf-detail-card {
		margin-bottom: 0;
	}

	.nf-detail-table-wrap {
		overflow-x: auto;
	}

	.nf-detail-table {
		width: 100%;
		border-collapse: collapse;
		border: 1px solid var(--nf-border, #e8eaed);
	}

	.nf-detail-table tr {
		border-bottom: 1px solid var(--nf-border, #e8eaed);
	}

	.nf-detail-table th {
		background: var(--nf-sidebar-bg-alt, #f7f8fa);
		padding: 12px 16px;
		border-right: 1px solid var(--nf-border, #e8eaed);
		border-bottom: 1px solid var(--nf-border, #e8eaed);
		color: var(--nf-text-primary, #1a2433);
		font-weight: 500;
		font-size: 13px;
		line-height: 1.5;
		white-space: nowrap;
	}

	.nf-detail-table td {
		padding: 12px 16px;
		border-right: 1px solid var(--nf-border, #e8eaed);
		border-bottom: 1px solid var(--nf-border, #e8eaed);
		color: var(--nf-text-regular, #303133);
		font-size: 13px;
		line-height: 1.5;
		word-break: break-word;
	}

	.border-rt {
		border-right: none !important;
	}

	.border-bt {
		border-bottom: none !important;
	}

	.nf-table-card {
		border-radius: 8px;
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

	.nf-text-btn {
		color: var(--nf-brand, #ff76a1) !important;
		background: transparent !important;
		border: none !important;
	}

	.nf-status {
		font-size: 13px;
	}

	.nf-status--brand {
		color: var(--nf-brand, #ff76a1);
	}

	.nf-status--danger {
		color: #f56c6c;
	}

	.nf-status--success {
		color: #006600;
	}

	.el-upload {
		border: 1px dashed #d9d9d9;
		border-radius: 6px;
		cursor: pointer;
		position: relative;
		overflow: hidden;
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

	.el-button+.el-button {
		margin-left: 0 !important;
		margin-top: 5px !important;
	}
</style>