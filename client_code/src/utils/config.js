const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '新闻资讯管理',
					icon: '',
					child:[

						{
							name:'新闻公告',
							url:'/index/newsList'
						},
					]
				},
				{
					name: '水果信息管理',
					icon: '',
					child:[

						{
							name:'特产商城',
							url:'/index/techanshangchengList'
						},
					]
				},
			]
        }
    },
    getProjectName(){
        return {
            projectName: "基于协同过滤算法的东北特产销售系统"
        } 
    }
}
export default config
