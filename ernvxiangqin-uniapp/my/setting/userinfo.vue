<template>
	<view>
		<view class="usermain">
			<view class="padding-lr padding-top  title flex align-center justify-between">
				个人形象展示
			</view>
			<view class="flex flex-wrap padding-lr padding-tb-sm">
				<view class="margin-right-sm margin-bottom-sm flex flex-wrap " v-if="userImglist.length>0"
					v-for="(item,index) in userImglist" :key="index">
					<view style="position: relative;">
						<image :src="item?item:'../../static/logo.png'" mode="aspectFill" class=""
							style="width: 190rpx;height:190rpx;border-radius: 16rpx;"></image>
						<view style="z-index: 9;position: absolute;top: -15rpx;right: -15rpx;"
							@click="removeImg(index,1)">
							<u-icon name="close-circle-fill" color="#AC75FE" size="50rpx"></u-icon>
						</view>
					</view>
				</view>
				<button @click="uploadImg" v-if="userImglist.length<=8">
					<view class="huibox">
						<u-icon name="plus" color="#CCCCCC" size="60"></u-icon>
					</view>
				</button>
			</view>
			<view class="padding-lr flex align-center" style="font-weight: 400;font-size: 24rpx;padding-bottom: 20rpx;">
				<u-checkbox style="" v-model="checked" label-size="24">是否对外可见</u-checkbox>

			</view>

		</view>
		<view class="usermain">
			<view class="padding-lr padding-top  title">基本信息</view>
			<view class="usermain-item item-padding ">
				<view>姓名</view>
				<view>
					<view class="cu-form-group">
						<input type="nickname" v-model="formData.realName" placeholder="请填写姓名" />
					</view>
				</view>
			</view>

			<view class="usermain-item item-padding ">
				<view>年龄</view>
				<view>
					<view class="cu-form-group">
						<input type="number" v-model="formData.age" placeholder="请填写年龄" />
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>性别</view>
				<view>
					<view class="cu-form-group">
						<u-radio-group v-model="formData.sex">
							<u-radio shape="circle" active-color="#7075FE" :name="1">男</u-radio>
							<u-radio shape="circle" active-color="#7075FE" :name="2">女</u-radio>
						</u-radio-group>
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>生日</view>
				<view>

					<view class="cu-form-group">
						<u-input v-model="formData.birthday" disabled placeholder="请选择生日" inputAlign="right"
							@click="birthdayShow = true" />
						<image src="../../static/images/my/right_icon.png" style="width: 12rpx;height: 25rpx;">
						</image>
					</view>

				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>身高(CM)</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="formData.userHeight" placeholder="请输入身高" />
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>体重(kg)</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="formData.userWeight" placeholder="请输入体重" />
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>体型</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="formData.somatotype" :disabled="true"
							@click="bodytypeShow = true" placeholder="请选择" />
						<image src="../../static/images/my/right_icon.png" style="width: 12rpx;height: 25rpx;">
						</image>
					</view>
				</view>
			</view>

			<view class="usermain-item item-padding ">
				<view>学历</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="formData.education" placeholder="请选择学历" :disabled="true"
							@click="openXl(1)" />
						<image src="../../static/images/my/right_icon.png" style="width: 12rpx;height: 25rpx;">
						</image>
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>职业</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="formData.career" placeholder="请填写职业(选填)" />
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>公司</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="formData.corporateName" placeholder="请填写公司(选填)" />
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>户籍地</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="home" placeholder="请选择家乡地址" :disabled="true"
							@click="showhome = true" />
						<image src="../../static/images/my/right_icon.png" style="width: 12rpx;height: 25rpx;">
						</image>
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>所在地</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="location" placeholder="请选择所在地" :disabled="true"
							@click="openlocation(1)" />
						<image src="../../static/images/my/right_icon.png" style="width: 12rpx;height: 25rpx;">
						</image>
					</view>
				</view>
			</view>


		</view>

		<view class="usermain">
			<view class="usermain-item item-padding ">
				<view>年收入</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="formData.income" placeholder="请选择年收入(选填)" :disabled="true"
							@click="openIncome(1)" />
						<image src="../../static/images/my/right_icon.png" style="width: 12rpx;height: 25rpx;">
						</image>
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>婚姻状况</view>
				<view>
					<view class="cu-form-group">
						<u-radio-group v-model="formData.marriageStatus">
							<u-radio shape="circle" active-color="#7075FE" :name="1">未婚</u-radio>
							<u-radio shape="circle" active-color="#7075FE" :name="2">离异</u-radio>
							<u-radio shape="circle" active-color="#7075FE" :name="3">丧偶</u-radio>
						</u-radio-group>
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>有无房产</view>
				<view class="cu-form-group">
					<u-radio-group v-model="formData.hasHouse">
						<u-radio shape="circle" active-color="#7075FE" :name="1">有</u-radio>
						<u-radio shape="circle" active-color="#7075FE" :name="0">无</u-radio>
					</u-radio-group>
				</view>
			</view>
			<view class="usermain-item item-padding " style="border-bottom:none;">
				<view>购车情况</view>
				<view class="cu-form-group">
					<u-radio-group v-model="formData.vehicle">
						<u-radio shape="circle" active-color="#7075FE" :name="1">有</u-radio>
						<u-radio shape="circle" active-color="#7075FE" :name="0">无</u-radio>
					</u-radio-group>
				</view>
			</view>
		</view>

		<view class="usermain">
			<view class="padding-lr padding-top  title">关于我</view>
			<view class="padding-lr-xs padding-bottom-xs">
				<u-input v-model="formData.myIntro" type="textarea" :auto-height="true" placeholder="自我介绍"
					:clearable="false" />
			</view>
		</view>

		<view class="usermain">
			<view class="padding-lr padding-top  title">兴趣爱好</view>
			<view class="padding-lr-xs padding-bottom-xs">
				<u-input v-model="formData.interest" type="textarea" :auto-height="true" placeholder="多说几点，让TA更了解你！"
					:clearable="false" />
			</view>
		</view>

		<view class="usermain">
			<view class="padding-lr padding-top  title">择偶要求</view>
			<view class="usermain-item item-padding ">
				<view>年龄要求</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="formData.ageCond" placeholder="请填写" />
					</view>
				</view>
			</view>

			<view class="usermain-item item-padding ">
				<view>身高要求(CM)</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="formData.heightCond" placeholder="请填写" />
					</view>
				</view>
			</view>

			<view class="usermain-item item-padding ">
				<view>学历要求</view>
				<view>
					<view class="cu-form-group">
						<u-input v-model="formData.educationCond" :disabled="true" placeholder="请选择" inputAlign="right"
							@click="openXl(2)" />
						<image src="../../static/images/my/right_icon.png" style="width: 12rpx;height: 25rpx;">
						</image>
					</view>

				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>年收入要求</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="formData.yearIncomeCond" placeholder="请填写" :disabled="true"
							@click="openIncome(2)" />
						<image src="../../static/images/my/right_icon.png" style="width: 12rpx;height: 25rpx;">
						</image>
					</view>
				</view>
			</view>

			<view class="usermain-item item-padding ">
				<view>居住地要求</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="locationCond" placeholder="请选择" :disabled="true"
							@click="openlocation(2)" />
						<image src="../../static/images/my/right_icon.png" style="width: 12rpx;height: 25rpx;">
						</image>
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>婚况要求</view>
				<view>
					<view class="cu-form-group">
						<u-checkbox-group>
							<u-checkbox @change="checkboxChange" v-model="item.check" v-for="(item, index) in hklist"
								:key="index" :name="item.name" shape="circle"
								active-color="#7075FE">{{item.name}}</u-checkbox>
						</u-checkbox-group>

						<!-- <u-radio-group v-model="formData.marriageCond">
							<u-radio shape="circle" active-color="#7075FE" :name="1">未婚</u-radio>
							<u-radio shape="circle" active-color="#7075FE" :name="2">离异</u-radio>
							<u-radio shape="circle" active-color="#7075FE" :name="3">丧偶</u-radio>
						</u-radio-group> -->
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>购房要求</view>
				<view>
					<view class="cu-form-group">
						<u-radio-group v-model="formData.houseCond">
							<u-radio shape="circle" active-color="#7075FE" :name="1">有</u-radio>
							<u-radio shape="circle" active-color="#7075FE" :name="0">无</u-radio>
						</u-radio-group>
					</view>
				</view>
			</view>

			<view class="usermain-item item-padding ">
				<view>购车要求</view>
				<view>
					<view class="cu-form-group">
						<u-radio-group v-model="formData.carCond">
							<u-radio shape="circle" active-color="#7075FE" :name="1">有</u-radio>
							<u-radio shape="circle" active-color="#7075FE" :name="0">无</u-radio>
						</u-radio-group>
					</view>
				</view>
			</view>

		</view>

		<view class="usermain">
			<view class="padding-lr padding-top  title">父母信息</view>
			<view class="usermain-item item-padding ">
				<view>家长居住地</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" :disabled="true" v-model="patriarchCity" placeholder="请选择"
							@click="openlocation(3)" />
						<image src="../../static/images/my/right_icon.png" style="width: 12rpx;height: 25rpx;">
						</image>
					</view>
				</view>
			</view>

			<view class="usermain-item item-padding ">
				<view>父母年收入</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="formData.patriarchYearIncome" :disabled="true"
							@click="openIncome(3)" placeholder="请选择(选填)" />
						<image src="../../static/images/my/right_icon.png" style="width: 12rpx;height: 25rpx;">
						</image>
					</view>
				</view>
			</view>

			<view class="usermain-item item-padding ">
				<view>父母学历</view>
				<view>
					<view class="cu-form-group">
						<u-input v-model="formData.patriarchEdu" :disabled="true" placeholder="请选择" inputAlign="right"
							@click="openXl(3)" />
						<image src="../../static/images/my/right_icon.png" style="width: 12rpx;height: 25rpx;">
						</image>
					</view>

				</view>
			</view>

			<view class="usermain-item item-padding ">
				<view>父亲职业</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="formData.fatherCareer" placeholder="请填写(选填)" />
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding ">
				<view>母亲职业</view>
				<view>
					<view class="cu-form-group">
						<u-input inputAlign="right" v-model="formData.montherCareer" placeholder="请填写(选填)" />
					</view>
				</view>
			</view>

		</view>


		<view class="usermain">
			<view class="padding-lr padding-top  title">联系方式</view>
			<view class="padding-lr-xs padding-bottom-xs">
				<u-input v-model="formData.wxNumber" type="textarea" :auto-height="true" placeholder="作为对方获取联系你的方式"
					:clearable="false" />
			</view>
		</view>

		<view class="footer-btn">
			<view class="usermain-btn" @click="messagebtn()">保存</view>
		</view>
		<!-- modal弹窗 -->
		<u-modal v-model="meShowModel" :content="meContent" :title="meTitle" :show-cancel-button='meShowCancel'
			@cancel="meHandleClose" @confirm="meHandleBtn" :confirm-text='meConfirmText'
			:cancel-text='meCancelText'></u-modal>

		<!-- 选择生日 -->
		<u-picker v-model="birthdayShow" mode="time" @confirm="confirmbirth"></u-picker>

		<!-- 学历 -->
		<u-select v-model="xlshow" :list="xllist" mode="single-column" @confirm="confirmxl"></u-select>

		<!-- 家乡 -->
		<u-picker mode="region" v-model="showhome" @confirm="confirmhome"></u-picker>

		<!-- 所在的 -->
		<u-picker mode="region" v-model="showlocation" @confirm="confirmlocation"></u-picker>
		<!-- 婚姻状况 -->
		<!-- <u-select v-model="marriageStatusshow" :list="marriageStatuslist" @confirm="confirmmarriageStatus"></u-select> -->

		<!-- 月收入 -->
		<u-select v-model="incomeshow" :list="incomelist" mode="single-column" @confirm="confirmincome"></u-select>

		<!-- 星座 -->
		<u-select v-model="starSignshow" :list="starSignlist" mode="single-column"
			@confirm="confirmstarSign"></u-select>

		<!-- 体型 -->
		<u-select v-model="bodytypeShow" :list="bodytypelist" mode="single-column"
			@confirm="confirmbodytype"></u-select>
	</view>
</template>

<script>
	import configdata from '../../common/config.js';
	import {
		showLoading
	} from '../../common/queue.js';
	export default {
		data() {
			return {
				checked: true, //是否对外显示
				//弹窗
				meShowModel: false, //是否显示弹框
				meShowCancel: true, //是否显示取消按钮
				meTitle: '提示', //弹框标题
				meContent: '', //弹框内容
				meConfirmText: '确认', //确认按钮的文字
				meCancelText: '取消', //关闭按钮的文字
				meIndex: '', //弹窗的key
				phone: '',
				formData: {
					dataId: '',
					age: '', //年龄
					userImg: [], //个人形象照
					realName: '', //昵称
					sex: 1, //性别
					birthday: '', //生日
					userHeight: '', //身高
					userWeight: '', //体重
					somatotype: '', //体型
					education: '', //学历
					career: '', //职业
					corporateName: '', //公司名称
					homeProvince: '', //家乡省
					homeCity: '', //家乡市
					homeCounty: '', //家乡区
					// starSign: '', //星座
					locationProvince: '', //所在地省
					locationCity: '', //所在地市
					locationCounty: '', //所在地区
					income: '', //年收入
					marriageStatus: 1, //婚姻状况
					hasHouse: 1, //有无房产
					vehicle: 1, //购车情况
					// feelingAngle: '', //感情观
					interest: '', //兴趣爱好
					// idealAspect: '', //心仪的ta
					myIntro: '', //关于我
					wxNumber: '', //微信号
					ageCond: '', //年龄要求
					heightCond: '', //身高要求
					marriageCond: 1, //婚姻状况要求
					educationCond: '', //学历要求
					yearIncomeCond: '', //年收入要求
					// locationCond: '', //居住地要求
					locationProvinceCond: '', //（居住地要求-省）
					locationCityCond: '', //（居住地要求-市）
					locationCountyCond: '', //（居住地要求-县）

					houseCond: 1, //房产要求
					carCond: 1, //购车要求
					// patriarchCity: '', //家长居住地
					patriarchProvince: '', //（家长居住地-省）
					patriarchCity: '', //（家长居住地-市）
					patriarchCounty: '', //（家长居住地-县）
					patriarchYearIncome: '', //父母年收入
					patriarchEdu: '', //父母学历
					fatherCareer: '', //父亲职业
					montherCareer: '', //母亲职业
				},
				userImglist: [], //个人形象照
				// sex: 1,
				birthdayShow: false, //生日 
				showhome: false, //家乡
				home: '', //家乡
				location: '', //所在地
				showlocation: false, //所在的
				locationIndex: 0,
				locationCond: '', //择偶居住地
				patriarchCity: '', //父母居住地
				count: 1,
				xlshow: false, //家乡
				xlIndex: 0, //下标  1自身学历  2择偶学历  3父母学历
				xllist: [],
				// marriageStatuslist: [{
				// 	value: 1,
				// 	label: '未婚'
				// }, {
				// 	value: 2,
				// 	label: '离异',
				// }],
				// marriageStatusshow: false,
				incomelist: [],
				incomeshow: false, //收入
				incomeIndex: 0, //1 自身收入  2 择偶收入
				starSignshow: false, //星座
				starSignlist: [],
				disabled: false,
				disableds: false,
				bodytypeShow: false, //体型
				bodytypelist: [],
				hklist: [{
					name: '未婚',
					check: false
				}, {
					name: '离异',
					check: false
				}, {
					name: '丧偶',
					check: false
				}]




			};
		},
		onLoad(e) {
			uni.showLoading({
				title: '加载中...'
			})

			// this.getUserInfos()
			this.getUserInfo()
			this.getxllist()
			this.getincomelist()
			// this.getstarSign()
			this.getbodytype()

			// this.avatar = uni.getStorageSync('avatar')
		},
		methods: {
			// 选择婚况要求
			checkboxChange(e) {
				console.log(e)
			},
			getUserInfos() {
				let userId = uni.getStorageSync('userId')
				this.$Request.get("/app/user/selectUserById").then(res => {
					if (res.code == 0) {
						this.formData.realName = res.data.realName
						this.formData.age = res.data.age
						this.formData.sex = res.data.sex
						this.formData.birthday = res.data.birthday
					}
					uni.hideLoading();
				});


			},
			// 选择体型
			confirmbodytype(e) {
				this.formData.somatotype = e[0].label
			},
			//获取体型
			getbodytype() {
				this.$Request.getT('/app/dict/getDictList?name=体型').then(res => {
					if (res.code == 0) {
						let arr = [{
							label: '不限'
						}]
						res.data.map(item => {
							let data = {}
							data.label = item.value
							arr.push(data)
						})
						this.bodytypelist = arr

					}
				});
			},
			// 选择星座
			confirmstarSign(e) {
				this.formData.starSign = e[0].label
			},
			//获取星座
			getstarSign() {
				this.$Request.getT('/app/dict/getDictList?name=星座').then(res => {
					if (res.code == 0) {
						res.data.map(item => {
							item.label = item.value
						})
						this.starSignlist = res.data

					}
				});
			},
			openIncome(index) {
				this.incomeIndex = index
				this.incomeshow = true
			},
			//选择月收入
			confirmincome(e) {
				console.log(e)
				if (this.incomeIndex == 1) {
					this.formData.income = e[0].label
				} else if (this.incomeIndex == 2) {
					this.formData.yearIncomeCond = e[0].label
				} else if (this.incomeIndex == 3) {
					this.formData.patriarchYearIncome = e[0].label
				}

			},
			getincomelist() { //月收入
				this.$Request.getT('/app/dict/getDictList?name=月收入').then(res => {
					if (res.code == 0) {
						let arr = [{
							label: '不限'
						}]
						res.data.map(item => {
							let data = {}
							data.label = item.value
							arr.push(data)
						})
						this.incomelist = arr

					}
				});
			},
			//选择婚姻状况
			confirmmarriageStatus(e) {
				this.formData.marriageStatus = e[0].label
			},
			// 选择所在地弹框
			openlocation(index) {
				this.locationIndex = index
				this.showlocation = true
			},
			//选择所在的
			confirmlocation(e) {

				console.log(e)
				if (this.locationIndex == 1) {
					this.formData.locationProvince = e.province.label
					this.formData.locationCity = e.city.label
					this.formData.locationCounty = e.area.label
					this.location = e.province.label + ' ' + e.city.label + ' ' + e.area.label
				} else if (this.locationIndex == 2) {
					this.formData.locationProvinceCond = e.province.label
					this.formData.locationCityCond = e.city.label
					this.formData.locationCountyCond = e.area.label
					this.locationCond = e.province.label + ' ' + e.city.label + ' ' + e.area.label
				} else if (this.locationIndex == 3) {
					this.formData.patriarchProvince = e.province.label
					this.formData.patriarchCity = e.city.label
					this.formData.patriarchCounty = e.area.label
					this.patriarchCity = e.province.label + ' ' + e.city.label + ' ' + e.area.label
				}

			},

			//选择家乡
			confirmhome(e) {
				console.log(e)
				this.formData.homeProvince = e.province.label
				this.formData.homeCity = e.city.label
				this.formData.homeCounty = e.area.label
				this.home = e.province.label + ' ' + e.city.label + ' ' + e.area.label
			},
			// 学历弹框
			openXl(index) {
				this.xlIndex = index
				this.xlshow = true
			},
			//选择学历
			confirmxl(e) {
				console.log(e)
				if (this.xlIndex == 1) {
					this.formData.education = e[0].label
				} else if (this.xlIndex == 2) {
					this.formData.educationCond = e[0].label
				} else if (this.xlIndex == 3) {
					this.formData.patriarchEdu = e[0].label
				}

			},
			getxllist() { //学历
				this.$Request.getT('/app/dict/getDictList?name=学历').then(res => {
					if (res.code == 0) {
						let arr = [{
							label: '不限'
						}]
						res.data.map(item => {
							let data = {}
							data.label = item.value
							arr.push(data)
						})
						this.xllist = arr

					}
				});
			},
			confirmbirth(e) {
				this.formData.birthday = e.year + '-' + e.month + '-' + e.day
			},
			uploadImg() {
				let that = this;
				that.count = 9 - that.userImglist.length
				console.log(that.count, '====')
				uni.chooseImage({
					count: that.count,
					sourceType: ['album', 'camera'],
					success: res => {
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							that.$queue.showLoading("上传中...");
							uni.uploadFile({ // 上传接口
								// url: this.config("APIHOST1") + '/alioss/upload', //真实的接口地址
								url: 'https://ernvxiangqin.xianmaxiong.com/sqx_fast/alioss/upload', //真实的接口地址
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									that.userImglist.push(JSON.parse(uploadFileRes.data).data)
									uni.hideLoading();
								}
							});
						}
					}
				})
			},
			config: function(name) {
				var info = null;
				if (name) {
					var name2 = name.split("."); //字符分割
					if (name2.length > 1) {
						info = configdata[name2[0]][name2[1]] || null;
					} else {
						info = configdata[name] || null;
					}
					if (info == null) {
						let web_config = cache.get("web_config");
						if (web_config) {
							if (name2.length > 1) {
								info = web_config[name2[0]][name2[1]] || null;
							} else {
								info = web_config[name] || null;
							}
						}
					}
				}
				return info;
			},
			getUserInfo() {

				let userId = uni.getStorageSync('userId')
				this.$Request.get("/app/userData/getUserDataInfo?userId=" + userId).then(res => {
					if (res.code == 0 && res.data) {
						this.formData = res.data
						if (this.formData.userImg) {
							this.userImglist = this.formData.userImg.split(',')
						}
						console.log(Number(res.data.isShow))
						if (Number(res.data.isShow) == 0 || Number(res.data.isShow) == 1) {
							if (Number(res.data.isShow) == 1) {
								this.checked = true
							} else {
								this.checked = false
							}
						}

						if (this.formData.marriageCond) {
							let marriageCond = this.hklist
							let Things = this.formData.marriageCond.split(',')
							for (var i = 0; i < marriageCond.length; i++) {
								for (var a = 0; a < Things.length; a++) {
									console.log(Things[a].name, marriageCond[i])
									if (Things[a] == marriageCond[i].name) {
										marriageCond[a].check = true
									}
								}
							}

						}
						this.location = res.data.locationProvince + ' ' + res.data.locationCity + ' ' + res.data
							.locationCounty

						this.home = res.data.homeProvince + ' ' + res.data.homeCity + ' ' + res.data.homeCounty

						this.patriarchCity = res.data.patriarchProvince + ' ' + res.data.patriarchCity + ' ' + res
							.data.patriarchCounty

						this.locationCond = res.data.locationProvinceCond + ' ' + res.data.locationCityCond + ' ' +
							res.data.locationCountyCond

					}
					uni.hideLoading();
				});


			},
			//确认
			meHandleBtn() {
				let that = this
				if (that.meIndex == 'm1') {
					uni.showLoading({
						title: '提交中...',
					})
					if (this.checked) {
						that.formData.isShow = 1
					} else {
						that.formData.isShow = 0
					}
					that.$Request.postJson("/app/userData/saveUserData", that.formData).then(res => {
						if (res.code === 0) {
							uni.showToast({
								title: '保存成功',
								icon: "none"
							})
							setTimeout(function() {
								uni.navigateBack()
							}, 1000)
						} else {
							uni.showToast({
								title: res.msg,
								icon: "none"
							})
						}
						uni.hideLoading()
					})
				}
			},
			//取消
			meHandleClose() {
				let that = this
				if (that.meIndex == 'm1') {

				}
			},
			// 保存
			messagebtn() {
				this.formData.userImg = this.userImglist
				this.formData.userImg = this.formData.userImg.toString()
				if (!this.formData.userImg) {
					// this.$queue.showToast('用户名不能为空');
					uni.showToast({
						title: "请上传个人形象展示图",
						icon: "none"
					})
					return
				}

				if (!this.formData.realName) {
					uni.showToast({
						title: "请填写姓名",
						icon: "none"
					})
					return
				}

				if (!this.formData.age) {
					uni.showToast({
						title: "请填写年龄",
						icon: "none"
					})
					return
				}
				if (!this.formData.sex) {
					uni.showToast({
						title: "请选择性别",
						icon: "none"
					})
					return
				}
				if (!this.formData.birthday) {
					uni.showToast({
						title: "请选择生日",
						icon: "none"
					})
					return
				}
				if (!this.formData.userHeight) {
					uni.showToast({
						title: "请输入身高",
						icon: "none"
					})
					return
				}
				if (!this.formData.userWeight) {
					uni.showToast({
						title: "请输入体重",
						icon: "none"
					})
					return
				}
				if (!this.formData.somatotype) {
					uni.showToast({
						title: "请输入体型",
						icon: "none"
					})
					return
				}

				// if (!this.formData.starSign) {
				// 	uni.showToast({
				// 		title: "请选择星座",
				// 		icon: "none"
				// 	})
				// 	return
				// }
				if (!this.formData.education) {
					uni.showToast({
						title: "请选择学历",
						icon: "none"
					})
					return
				}
				// if (!this.formData.career) {
				// 	uni.showToast({
				// 		title: "请填写职业",
				// 		icon: "none"
				// 	})
				// 	return
				// }
				// if (!this.formData.corporateName) {
				// 	uni.showToast({
				// 		title: "请填写公司",
				// 		icon: "none"
				// 	})
				// 	return
				// }
				if (!this.home) {
					uni.showToast({
						title: "请选择户籍地",
						icon: "none"
					})
					return
				}
				if (!this.location) {
					uni.showToast({
						title: "请选择所在地",
						icon: "none"
					})
					return
				}
				// if (!this.formData.income) {
				// 	uni.showToast({
				// 		title: "请选择月收入",
				// 		icon: "none"
				// 	})
				// 	return
				// }
				if (!this.formData.myIntro) {
					uni.showToast({
						title: "请填写关于我",
						icon: "none"
					})
					return
				}
				if (!this.formData.interest) {
					uni.showToast({
						title: "请填写兴趣爱好",
						icon: "none"
					})
					return
				}

				if (!this.formData.ageCond) {
					uni.showToast({
						title: "请填写年龄要求",
						icon: "none"
					})
					return
				}

				if (!this.formData.heightCond) {
					uni.showToast({
						title: "请填写身高要求",
						icon: "none"
					})
					return
				}
				if (!this.formData.marriageCond) {
					uni.showToast({
						title: "请填写婚况要求",
						icon: "none"
					})
					return
				}
				if (!this.formData.educationCond) {
					uni.showToast({
						title: "请填写学历要求",
						icon: "none"
					})
					return
				}
				if (!this.formData.yearIncomeCond) {
					uni.showToast({
						title: "请填写年收入要求",
						icon: "none"
					})
					return
				}
				if (!this.locationCond) {
					uni.showToast({
						title: "请填写居住地要求",
						icon: "none"
					})
					return
				}

				let arr = []
				this.hklist.forEach(d => {
					if (d.check) {
						arr.push(d.name)
					}
				})

				this.formData.marriageCond = arr.toString()
				console.log(this.formData.marriageCond)
				if (!this.formData.marriageCond) {
					uni.showToast({
						title: "请选择婚况要求",
						icon: "none"
					})
					return
				}
				// console.log(this.formData.houseCond)
				// if (!this.formData.houseCond) {
				// 	uni.showToast({
				// 		title: "请填写房产要求",
				// 		icon: "none"
				// 	})
				// 	return
				// }
				// if (!this.formData.carCond) {
				// 	uni.showToast({
				// 		title: "请填写购车要求",
				// 		icon: "none"
				// 	})
				// 	return
				// }
				if (!this.patriarchCity) {
					uni.showToast({
						title: "请填写家长居住地",
						icon: "none"
					})
					return
				}
				// if (!this.formData.patriarchYearIncome) {
				// 	uni.showToast({
				// 		title: "请填写父母年收入",
				// 		icon: "none"
				// 	})
				// 	return
				// }
				if (!this.formData.patriarchEdu) {
					uni.showToast({
						title: "请填写父母学历",
						icon: "none"
					})
					return
				}
				// if (!this.formData.fatherCareer) {
				// 	uni.showToast({
				// 		title: "请填写父亲职业",
				// 		icon: "none"
				// 	})
				// 	return
				// }
				// if (!this.formData.montherCareer) {
				// 	uni.showToast({
				// 		title: "请填写母亲职业",
				// 		icon: "none"
				// 	})
				// 	return
				// }



				// if (!this.formData.feelingAngle) {
				// 	uni.showToast({
				// 		title: "请填写感情观",
				// 		icon: "none"
				// 	})
				// 	return
				// }
				// if (!this.formData.idealAspect) {
				// 	uni.showToast({
				// 		title: "请填写心仪的TA",
				// 		icon: "none"
				// 	})
				// 	return
				// }
				if (!this.formData.wxNumber) {
					uni.showToast({
						title: "请填写联系方式",
						icon: "none"
					})
					return
				}

				this.meShowModel = true
				this.meTitle = '温馨提示'
				this.meContent = '确定保存信息？'
				this.meIndex = 'm1'
				this.meShowCancel = true
			},
			// 上传主页图删除
			removeImg(index, ind) {
				this.userImglist.splice(index, 1)
			},
		}

	};
</script>

<style>
	page {
		background: #F2F2F7;
	}

	button {
		padding: 0;
		margin: 0
	}

	button::after {
		border: none;
		padding: 0 !important;
	}

	.title {
		font-size: 32rpx;
		font-family: PingFang SC;
		font-weight: bold;
		color: #000000;
	}

	.usermain {
		background: #FFFFFF;
		/* color: #333333; */
		border-radius: 24rpx;
		margin: 30rpx;
	}

	.usermain-item {
		display: flex;
		align-items: center;
		margin: 0 40rpx;
		padding: 10rpx 0;
		justify-content: space-between;
		border-bottom: 1rpx solid #e8e8e8;
		/* border-bottom: 2rpx solid #f2f2f2; */
	}

	.huibox {
		width: 190rpx;
		height: 190rpx;
		background: #F0F1F5;
		border-radius: 16rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		position: relative;
		z-index: 9999;
	}


	.usermain-item.item-padding {
		/* padding: 0; */
	}

	.cu-form-group {
		padding: 0;
		background: #FFFFFF;
		text-align: right;
	}

	.cu-form-group input {
		background: #FFFFFF;
		font-size: 28rpx;
		color: #000000;

	}

	.footer-btn {
		padding: 30rpx;
	}

	.footer-btn .usermain-btn {
		width: 100%;
		height: 100rpx;
		background: #FE6D88;
		border-radius: 24rpx;
		font-size: 32rpx;
		font-family: PingFang SC;
		font-weight: bold;
		color: #FFFFFF;
		display: flex;
		align-items: center;
		justify-content: center;
	}
</style>