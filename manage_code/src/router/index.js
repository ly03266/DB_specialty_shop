	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import news from '@/views/news/list'
	import address from '@/views/address/list'
	import storeup from '@/views/storeup/list'
	import users from '@/views/users/list'
	import cart from '@/views/cart/list'
	import systemintro from '@/views/systemintro/list'
	import chat from '@/views/chat/list'
	import yonghu from '@/views/yonghu/list'
	import techanshangcheng from '@/views/techanshangcheng/list'
	import techanfenlei from '@/views/techanfenlei/list'
	import orders from '@/views/orders/list'
	import config from '@/views/config/list'
	import discusstechanshangcheng from '@/views/discusstechanshangcheng/list'
	import usersCenter from '@/views/users/center'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/usersCenter',
			name: '管理员个人中心',
			component: usersCenter
		}
		,{
			path: '/news',
			name: '新闻公告',
			component: news
		}
		,{
			path: '/address',
			name: '地址',
			component: address
		}
		,{
			path: '/storeup',
			name: '我的收藏',
			component: storeup
		}
		,{
			path: '/users',
			name: '管理员',
			component: users
		}
		,{
			path: '/cart',
			name: '购物车',
			component: cart
		}
		,{
			path: '/systemintro',
			name: '网站介绍',
			component: systemintro
		}
		,{
			path: '/chat',
			name: '客服聊天',
			component: chat
		}
		,{
			path: '/yonghu',
			name: '用户',
			component: yonghu
		}
		,{
			path: '/techanshangcheng',
			name: '特产商城',
			component: techanshangcheng
		}
		,{
			path: '/techanfenlei',
			name: '特产分类',
			component: techanfenlei
		}
		,{
			path: '/orders',
			name: '订单管理',
			component: orders
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		,{
			path: '/discusstechanshangcheng',
			name: '特产商城评论-评论',
			component: discusstechanshangcheng
		}
		]
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
