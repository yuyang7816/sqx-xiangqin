<script>
	export default {
		onLaunch: function() {
			let that = this;
			setInterval(d => { //定时器，定时去调取聊天未读消息
				let userId = uni.getStorageSync('userId')
				if (userId) {
					this.$Request.getMsg('/app/message/getMessageCount').then(res => {
						if (res.code === 0) {
							if (res.data == 0) {
								this.$Request.getT('/app/chat/selectChatCount').then(ret => {
									if (ret.code == 0) {
										if (ret.data.chatCount != 0) {
											uni.setStorageSync('chatMsgNum', ret.data
												.chatCount)
											uni.setTabBarBadge({
												index: 1,
												text: ret.data.chatCount + ""
											})
										} else {
											uni.setStorageSync('msgNum', 0)
											uni.removeTabBarBadge({
												index: 1
											})
										}
									}
								})

							} else {
								this.$Request.getT('/app/chat/selectChatCount').then(ret => {
									if (ret.code == 0) {
										if (ret.data.chatCount != 0) {
											uni.setStorageSync('msgNum', res.data)
											uni.setStorageSync('chatMsgNum', ret.data
												.chatCount)
											uni.setTabBarBadge({
												index: 1,
												text: Number(res.data) + Number(ret
													.data.chatCount) + ""
											})
										} else {
											uni.setStorageSync('msgNum', res.data)
											uni.setStorageSync('chatMsgNum', 0)
											uni.setTabBarBadge({
												index: 1,
												text: Number(res.data) + ""
											})
										}
									}
								})

							}
						} else {
							uni.setStorageSync('msgNum', 0)
							uni.setStorageSync('chatMsgNum', 0)
							uni.removeTabBarBadge({
								index: 1
							})
						}
					});
				} else {
					uni.setStorageSync('msgNum', 0)
					uni.setStorageSync('chatMsgNum', 0)
					uni.removeTabBarBadge({
						index: 1
					})
					console.log('走了')
				}
			}, 4000);

			// #ifdef MP-WEIXIN
			// 小程序更新
			const updateManager = uni.getUpdateManager();
			// 请求完新版本信息的回调
			updateManager.onCheckForUpdate(function(res) {
				if (res.hasUpdate) {
					updateManager.onUpdateReady(function(data) {
						// 新版本下载好，重启小程序
						updateManager.applyUpdate();
					})
				}
			})

			// 新版本下载失败
			updateManager.onUpdateFailed(function(res) {
				uni.showModal({
					title: '提示',
					content: '检查到有新版本，但下载失败，请检查网络设置',
					showCancel: false,
					complete(ret) {
						if (ret.confirm) {
							updateManager.applyUpdate();
						}
					}
				})
			})

			// #endif

			//#ifdef APP-PLUS
			// APP检测更新 具体打包流程可以参考：https://ask.dcloud.net.cn/article/35667
			plus.screen.lockOrientation('portrait-primary'); //竖屏正方向锁定
			//获取是否热更新过
			const updated = uni.getStorageSync('updated'); // 尝试读取storage

			if (updated.completed === true) {
				// 如果上次刚更新过
				// 删除安装包及安装记录
				console.log('安装记录被删除，更新成功');
				uni.removeSavedFile({
					filePath: updated.packgePath,
					success: res => {
						uni.removeStorageSync('updated');
					}
				});
			} else if (updated.completed === false) {
				uni.removeStorageSync('updated');
				plus.runtime.install(updated.packgePath, {
					force: true
				});
				uni.setStorage({
					key: 'updated',
					data: {
						completed: true,
						packgePath: updated.packgePath
					},
					success: res => {
						console.log('成功安装上次的更新，应用需要重启才能继续完成');
					}
				});
				uni.showModal({
					title: '温馨提示',
					content: '应用将重启以完成更新',
					showCancel: false,
					complete(ret) {
						if (ret.confirm) {
							plus.runtime.restart();
						}
					}
				})
			} else {
				//获取当前系统版本信息
				plus.runtime.getProperty(plus.runtime.appid, widgetInfo => {
					//请求后台接口 解析数据 对比版本
					that.$Request.getT('/app/user/selectNewApp').then(res => {
						console.log("/app/user/selectNewApp___:" + JSON.stringify(res));
						res = res.data[0];
						if (res.wgtUrl && widgetInfo.version < res.version) {
							let downloadLink = '';
							let androidLink = res.androidWgtUrl;
							let iosLink = res.iosWgtUrl;
							let ready = false;
							//校验是是不是热更新
							if (res.wgtUrl.match(RegExp(/.wgt/))) {
								// 判断系统类型
								if (plus.os.name.toLowerCase() === 'android') {
									console.log('安卓系统');
									if (androidLink && androidLink !== '#') {
										// 我这里默认#也是没有地址，请根据业务自行修改
										console.log('发现下载地址');
										// 安卓：创建下载任务
										if (androidLink.match(RegExp(/.wgt/))) {
											console.log('确认wgt热更新包');
											downloadLink = androidLink;
											ready = true;
										} else {
											console.log('安卓推荐.wgt强制更新，.apk的强制更新请您自行修改程序');
										}
									} else {
										console.log('下载地址是空的，无法继续');
									}
								} else {
									console.log('苹果系统');
									if (iosLink && iosLink !== '#') {
										// 我这里默认#也是没有地址，请根据业务自行修改
										console.log('发现下载地址');
										// 苹果(A)：进行热更新（如果iosLink是wgt更新包的下载地址）判断文件名中是否含有.wgt
										if (iosLink.match(RegExp(/.wgt/))) {
											console.log('确认wgt热更新包');
											downloadLink = iosLink;
											ready = true;
										} else {
											console.log('苹果只支持.wgt强制更新');
										}
									} else {
										console.log('下载地址是空的，无法继续');
									}
								}
								if (ready) {
									console.log('任务开始');
									let downloadTask = uni.downloadFile({
										url: downloadLink,
										success: res => {
											if (res.statusCode === 200) {
												// 保存下载的安装包
												console.log('保存安装包');
												uni.saveFile({
													tempFilePath: res.tempFilePath,
													success: res => {
														const packgePath = res
															.savedFilePath;
														// 保存更新记录到stroage，下次启动app时安装更新
														uni.setStorage({
															key: 'updated',
															data: {
																completed: false,
																packgePath: packgePath
															},
															success: () => {
																console
																	.log(
																		'成功保存记录'
																	);
															}
														});
														// 任务完成，关闭下载任务
														console.log(
															'任务完成，关闭下载任务，下一次启动应用时将安装更新'
														);
														downloadTask.abort();
														downloadTask = null;
													}
												});
											}
										}
									});
								} else {
									console.log('下载地址未准备，无法开启下载任务');
								}
							} else {
								//不是热更新是在线更新 校验是否强制升级
								if (res.method == 'true') {
									uni.showModal({
										title: '立即更新',
										content: '应用将重启以完成更新',
										showCancel: false,
										complete(ret) {
											if (ret.confirm) {
												that.$queue.showLoading('下载中...');
												if (uni.getSystemInfoSync().platform ==
													'android') {
													uni.downloadFile({
														url: androidLink,
														success: downloadResult => {
															if (downloadResult
																.statusCode ===
																200) {
																plus.runtime
																	.install(
																		downloadResult
																		.tempFilePath, {
																			force: false
																		},
																		d => {
																			console
																				.log(
																					'install success...'
																				);
																			plus.runtime
																				.restart();
																		},
																		e => {
																			console
																				.error(
																					'install fail...'
																				);
																		}
																	);
															}
														}
													});
												}
												if (uni.getSystemInfoSync().platform ==
													'ios') {
													plus.runtime.openURL(iosLink, function(
														res) {});
												}
											}
										}
									})
								} else {
									uni.showModal({
										title: '发现新版本',
										content: res.des,
										confirmText: '立即更新',
										cancelText: '下次更新',
										complete(ret) {
											if (ret.confirm) {
												that.$queue.showLoading('下载中...');
												if (uni.getSystemInfoSync().platform ==
													'android') {
													uni.downloadFile({
														url: androidLink,
														success: downloadResult => {
															if (downloadResult
																.statusCode ===
																200) {
																plus.runtime
																	.install(
																		downloadResult
																		.tempFilePath, {
																			force: false
																		},
																		d => {
																			console
																				.log(
																					'install success...'
																				);
																			plus.runtime
																				.restart();
																		},
																		e => {
																			console
																				.error(
																					'install fail...'
																				);
																		}
																	);
															}
														}
													});
												}
												if (uni.getSystemInfoSync().platform ==
													'ios') {
													plus.runtime.openURL(iosLink, function(
														res) {});
												}
											}
										}
									})
								}
							}
						}
					});
				});
			}

			//#endif
		},
		onShow: function() {
			let that = this;

			//年龄筛选最大值  326
			that.$Request.getT('/app/common/type/326').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.$queue.setData('maxAge', res.data.value)
					}
				}
			});
			//年龄筛选最小值  325
			that.$Request.getT('/app/common/type/325').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.$queue.setData('minAge', res.data.value)
					}
				}
			});
			//身高排序最小值  327
			that.$Request.getT('/app/common/type/327').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.$queue.setData('mixHeight', res.data.value)
					}
				}
			});
			//身高排序最大值  328
			that.$Request.getT('/app/common/type/328').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.$queue.setData('maxHeight', res.data.value)
					}
				}
			});













			// //关键词过滤  602
			// that.$Request.getT('/app/common/type/602').then(res => {
			// 	if (res.code == 0) {
			// 		if (res.data && res.data.value) {
			// 			that.$queue.setData('chatSearchKeys', res.data.value)
			// 		}
			// 	}
			// });
			// //是否显示我的团队
			// that.$Request.getT('/app/common/type/209').then(res => {
			// 	if (res.code == 0) {
			// 		if (res.data && res.data.value) {
			// 			// #ifdef MP-WEIXIN
			// 			that.$queue.setData('teamSelect', res.data.value)
			// 			// #endif
			// 		}
			// 	}
			// });

			// 客服类型(1:电话，2:企业微信，3:客服二维码)  296
			that.$Request.getT('/app/common/type/296').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.$queue.setData('SelKeFu', res.data.value)
					}
				}
			});

			//客服AppId 297
			that.$Request.getT('/app/common/type/297').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.$queue.setData('SelKeFuAppId', res.data.value)
					}
				}
			});
			//客服链接 300
			that.$Request.getT('/app/common/type/300').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.$queue.setData('SelKeFuLink', res.data.value)
					}
				}
			});
			//客服电话 298
			that.$Request.getT('/app/common/type/298').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.$queue.setData('SelKePhone', res.data.value)
					}
				}
			});
			//客服二维码 1
			that.$Request.getT('/app/common/type/1').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.$queue.setData('SelKeImage', res.data.value)
					}
				}
			});
			// 客服微信号  44
			that.$Request.getT('/app/common/type/44').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.$queue.setData('SelKewxh', res.data.value)
					}
				}
			});


			// // //小程序是否上线审核
			that.$Request.getT('/app/common/type/262').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						// #ifdef MP-WEIXIN
						that.$queue.setData('shangxianSelect', res.data.value)
						// #endif
						// #ifndef MP-WEIXIN
						that.$queue.setData('shangxianSelect', '是')
						// #endif
					}
				}
			});
			// that.$Request.getT('/app/common/type/301').then(res => {
			// 	if (res.code == 0) {
			// 		if (res.data && res.data.value) {
			// 			// #ifdef MP-WEIXIN
			// 			that.$queue.setData('shangxianSelect', res.data.value)
			// 			// #endif
			// 			// #ifndef MP-WEIXIN
			// 			that.$queue.setData('shangxianSelect', '是')
			// 			// #endif
			// 		}
			// 	}
			// });
			// that.$Request.getT('/app/common/type/302').then(res => {
			// 	if (res.code == 0) {
			// 		if (res.data && res.data.value) {
			// 			// #ifdef MP-WEIXIN
			// 			that.$queue.setData('shangxianSelect', res.data.value)
			// 			// #endif
			// 			// #ifndef MP-WEIXIN
			// 			that.$queue.setData('shangxianSelect', '是')
			// 			// #endif
			// 		}
			// 	}
			// });

			// // 是否开启用户端会员
			// that.$Request.getT('/app/common/type/310').then(res => {
			// 	if (res.code == 0) {
			// 		if (res.data && res.data.value) {
			// 			// #ifdef MP-WEIXIN
			// 			that.$queue.setData('huiyuanSelect', res.data.value)
			// 			// #endif
			// 			// #ifndef MP-WEIXIN
			// 			that.$queue.setData('huiyuanSelect', '是')
			// 			// #endif
			// 		}
			// 	}
			// });
			// // 余额开关
			// that.$Request.getT('/app/common/type/311').then(res => {
			// 	if (res.code == 0) {
			// 		if (res.data && res.data.value) {
			// 			// #ifdef MP-WEIXIN
			// 			that.$queue.setData('yueSelect', res.data.value)
			// 			// #endif
			// 			// #ifndef MP-WEIXIN
			// 			that.$queue.setData('yueSelect', '是')
			// 			// #endif
			// 		}
			// 	}
			// });


			// #ifdef APP-PLUS
			let sysPhone = 1;
			if (plus.os.name.toLowerCase() === 'android') {
				sysPhone = 1;
			} else {
				sysPhone = 2;
			}
			let clientid = plus.push.getClientInfo().clientid;

			let userId = this.$queue.getData('userId');
			if (userId) {
				this.$Request.postT('/app/user/updateClientId?clientId=' + clientid + '&userId=' + userId +
					'&sysPhone=' + sysPhone).then(
					res => {});
			}

			//#endif
			// //#ifdef H5
			// let ua = navigator.userAgent.toLowerCase();
			// if (ua.indexOf('micromessenger') !== -1) {
			// 	let openid = uni.getStorageSync('openid');
			// 	let userId = uni.getStorageSync('userId');
			// 	let that = this;
			// 	if (!openid) {
			// 		if (window.location.href.indexOf('?code=') !== -1 || window.location.href.indexOf('&code=') !==
			// 			-1) {
			// 			let code;
			// 			if (window.location.href.indexOf('?code=') !== -1) {
			// 				code = window.location.href.split('?code=')[1].split('&')[0];
			// 			} else {
			// 				code = window.location.href.split('&code=')[1].split('&')[0];
			// 			}
			// 			this.$Request.get('/app/Login/getOpenId?code=' + code).then(ret => {
			// 				uni.setStorageSync('openId', ret.data)

			// 				this.$Request.get('/app/Login/openid/login?openId=' + ret.data).then(res => {

			// 					this.$queue.setData("userId", res.user.userId);
			// 					this.$queue.setData("token", res.token);
			// 					this.$queue.setData("phone", res.user.phone);
			// 					this.$queue.setData("userName", res.user.userName);
			// 					this.$queue.setData("avatar", res.user.avatar);
			// 					this.$queue.setData("invitationCode", res.user.invitationCode);
			// 					this.$queue.setData("inviterCode", res.user.inviterCode);
			// 				});
			// 			});
			// 		} else {
			// 			this.$Request.get('/app/common/type/108').then(res => {
			// 				if (res.data.value == '是') {
			// 					window.location.href =
			// 						'https://open.weixin.qq.com/connect/oauth2/authorize?appid=' +
			// 						that.$queue.getWxAppid() +
			// 						'&redirect_uri=' +
			// 						window.location.href.split('#')[0] +
			// 						'&response_type=code&scope=snsapi_userinfo#wechat_redirect';
			// 				}
			// 			});
			// 		}
			// 	}
			// 	if (userId && openid) {
			// 		this.$Request.get('/app/Login/bindOpenId?userId=' + userId + '&openId=' + openid).then(res => {});
			// 	}
			// }
			// //#endif
		},
		onHide: function() {
			console.log('App Hide')
		}
	}
</script>

<style lang="scss">
	/*每个页面公共css */
	@import "uview-ui/index.scss";
	@import 'components/colorui/main.css';
	@import 'components/colorui/icon.css';

	page {
		background-color: #F5F5F5;
		// color: #FFFFFF;
	}

	.bg {
		background-color: #FFFFFF;
	}
</style>