<template>
	<view style="font-size: 14px;line-height: 26px;padding: 32upx;color: #000000;" class="home1">
		<view style="color: #000000;font-size: 28upx;" v-html="content" ></view>
	</view>
</template>

<script>
	export default {
	    data() {
	        return {
				content:''
			}
	    },
		onLoad() {
			this.getGuize();
		},
	    methods: {
			getGuize(){
				this.$Request.getT('/app/common/type/176').then(res =>{
					if(res.code === 0){
						this.content = res.data.value;
					}
				});
			}
		}
	}
</script>

<style>
	page {
		background: #ffffff;
	}
</style>
