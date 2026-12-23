import VueRouter from 'vue-router'

//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Storeup from '../pages/storeup/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import payList from '../pages/pay'

import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import jingdianfenleiList from '../pages/jingdianfenlei/list'
import jingdianfenleiDetail from '../pages/jingdianfenlei/detail'
import jingdianfenleiAdd from '../pages/jingdianfenlei/add'
import luxianfenleiList from '../pages/luxianfenlei/list'
import luxianfenleiDetail from '../pages/luxianfenlei/detail'
import luxianfenleiAdd from '../pages/luxianfenlei/add'
import meishifenleiList from '../pages/meishifenlei/list'
import meishifenleiDetail from '../pages/meishifenlei/detail'
import meishifenleiAdd from '../pages/meishifenlei/add'
import gonglvefenleiList from '../pages/gonglvefenlei/list'
import gonglvefenleiDetail from '../pages/gonglvefenlei/detail'
import gonglvefenleiAdd from '../pages/gonglvefenlei/add'
import jingdianxinxiList from '../pages/jingdianxinxi/list'
import jingdianxinxiDetail from '../pages/jingdianxinxi/detail'
import jingdianxinxiAdd from '../pages/jingdianxinxi/add'
import luxianguihuaList from '../pages/luxianguihua/list'
import luxianguihuaDetail from '../pages/luxianguihua/detail'
import luxianguihuaAdd from '../pages/luxianguihua/add'
import jiudianxinxiList from '../pages/jiudianxinxi/list'
import jiudianxinxiDetail from '../pages/jiudianxinxi/detail'
import jiudianxinxiAdd from '../pages/jiudianxinxi/add'
import cantingxinxiList from '../pages/cantingxinxi/list'
import cantingxinxiDetail from '../pages/cantingxinxi/detail'
import cantingxinxiAdd from '../pages/cantingxinxi/add'
import lvyoujihuaList from '../pages/lvyoujihua/list'
import lvyoujihuaDetail from '../pages/lvyoujihua/detail'
import lvyoujihuaAdd from '../pages/lvyoujihua/add'
import lvyougonglveList from '../pages/lvyougonglve/list'
import lvyougonglveDetail from '../pages/lvyougonglve/detail'
import lvyougonglveAdd from '../pages/lvyougonglve/add'
import menpiaodingdanList from '../pages/menpiaodingdan/list'
import menpiaodingdanDetail from '../pages/menpiaodingdan/detail'
import menpiaodingdanAdd from '../pages/menpiaodingdan/add'
import jiudiandingdanList from '../pages/jiudiandingdan/list'
import jiudiandingdanDetail from '../pages/jiudiandingdan/detail'
import jiudiandingdanAdd from '../pages/jiudiandingdan/add'
import meishidingdanList from '../pages/meishidingdan/list'
import meishidingdanDetail from '../pages/meishidingdan/detail'
import meishidingdanAdd from '../pages/meishidingdan/add'
import pingfenxinxiList from '../pages/pingfenxinxi/list'
import pingfenxinxiDetail from '../pages/pingfenxinxi/detail'
import pingfenxinxiAdd from '../pages/pingfenxinxi/add'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'
import aboutusList from '../pages/aboutus/list'
import aboutusDetail from '../pages/aboutus/detail'
import aboutusAdd from '../pages/aboutus/add'
import systemintroList from '../pages/systemintro/list'
import systemintroDetail from '../pages/systemintro/detail'
import systemintroAdd from '../pages/systemintro/add'
import friendlinkList from '../pages/friendlink/list'
import friendlinkDetail from '../pages/friendlink/detail'
import friendlinkAdd from '../pages/friendlink/add'
import discussluxianguihuaList from '../pages/discussluxianguihua/list'
import discussluxianguihuaDetail from '../pages/discussluxianguihua/detail'
import discussluxianguihuaAdd from '../pages/discussluxianguihua/add'
import discussjiudianxinxiList from '../pages/discussjiudianxinxi/list'
import discussjiudianxinxiDetail from '../pages/discussjiudianxinxi/detail'
import discussjiudianxinxiAdd from '../pages/discussjiudianxinxi/add'
import discusscantingxinxiList from '../pages/discusscantingxinxi/list'
import discusscantingxinxiDetail from '../pages/discusscantingxinxi/detail'
import discusscantingxinxiAdd from '../pages/discusscantingxinxi/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'yonghu',
					component: yonghuList
				},
				{
					path: 'yonghuDetail',
					component: yonghuDetail
				},
				{
					path: 'yonghuAdd',
					component: yonghuAdd
				},
				{
					path: 'jingdianfenlei',
					component: jingdianfenleiList
				},
				{
					path: 'jingdianfenleiDetail',
					component: jingdianfenleiDetail
				},
				{
					path: 'jingdianfenleiAdd',
					component: jingdianfenleiAdd
				},
				{
					path: 'luxianfenlei',
					component: luxianfenleiList
				},
				{
					path: 'luxianfenleiDetail',
					component: luxianfenleiDetail
				},
				{
					path: 'luxianfenleiAdd',
					component: luxianfenleiAdd
				},
				{
					path: 'meishifenlei',
					component: meishifenleiList
				},
				{
					path: 'meishifenleiDetail',
					component: meishifenleiDetail
				},
				{
					path: 'meishifenleiAdd',
					component: meishifenleiAdd
				},
				{
					path: 'gonglvefenlei',
					component: gonglvefenleiList
				},
				{
					path: 'gonglvefenleiDetail',
					component: gonglvefenleiDetail
				},
				{
					path: 'gonglvefenleiAdd',
					component: gonglvefenleiAdd
				},
				{
					path: 'jingdianxinxi',
					component: jingdianxinxiList
				},
				{
					path: 'jingdianxinxiDetail',
					component: jingdianxinxiDetail
				},
				{
					path: 'jingdianxinxiAdd',
					component: jingdianxinxiAdd
				},
				{
					path: 'luxianguihua',
					component: luxianguihuaList
				},
				{
					path: 'luxianguihuaDetail',
					component: luxianguihuaDetail
				},
				{
					path: 'luxianguihuaAdd',
					component: luxianguihuaAdd
				},
				{
					path: 'jiudianxinxi',
					component: jiudianxinxiList
				},
				{
					path: 'jiudianxinxiDetail',
					component: jiudianxinxiDetail
				},
				{
					path: 'jiudianxinxiAdd',
					component: jiudianxinxiAdd
				},
				{
					path: 'cantingxinxi',
					component: cantingxinxiList
				},
				{
					path: 'cantingxinxiDetail',
					component: cantingxinxiDetail
				},
				{
					path: 'cantingxinxiAdd',
					component: cantingxinxiAdd
				},
				{
					path: 'lvyoujihua',
					component: lvyoujihuaList
				},
				{
					path: 'lvyoujihuaDetail',
					component: lvyoujihuaDetail
				},
				{
					path: 'lvyoujihuaAdd',
					component: lvyoujihuaAdd
				},
				{
					path: 'lvyougonglve',
					component: lvyougonglveList
				},
				{
					path: 'lvyougonglveDetail',
					component: lvyougonglveDetail
				},
				{
					path: 'lvyougonglveAdd',
					component: lvyougonglveAdd
				},
				{
					path: 'menpiaodingdan',
					component: menpiaodingdanList
				},
				{
					path: 'menpiaodingdanDetail',
					component: menpiaodingdanDetail
				},
				{
					path: 'menpiaodingdanAdd',
					component: menpiaodingdanAdd
				},
				{
					path: 'jiudiandingdan',
					component: jiudiandingdanList
				},
				{
					path: 'jiudiandingdanDetail',
					component: jiudiandingdanDetail
				},
				{
					path: 'jiudiandingdanAdd',
					component: jiudiandingdanAdd
				},
				{
					path: 'meishidingdan',
					component: meishidingdanList
				},
				{
					path: 'meishidingdanDetail',
					component: meishidingdanDetail
				},
				{
					path: 'meishidingdanAdd',
					component: meishidingdanAdd
				},
				{
					path: 'pingfenxinxi',
					component: pingfenxinxiList
				},
				{
					path: 'pingfenxinxiDetail',
					component: pingfenxinxiDetail
				},
				{
					path: 'pingfenxinxiAdd',
					component: pingfenxinxiAdd
				},
				{
					path: 'newstype',
					component: newstypeList
				},
				{
					path: 'newstypeDetail',
					component: newstypeDetail
				},
				{
					path: 'newstypeAdd',
					component: newstypeAdd
				},
				{
					path: 'aboutus',
					component: aboutusList
				},
				{
					path: 'aboutusDetail',
					component: aboutusDetail
				},
				{
					path: 'aboutusAdd',
					component: aboutusAdd
				},
				{
					path: 'systemintro',
					component: systemintroList
				},
				{
					path: 'systemintroDetail',
					component: systemintroDetail
				},
				{
					path: 'systemintroAdd',
					component: systemintroAdd
				},
				{
					path: 'friendlink',
					component: friendlinkList
				},
				{
					path: 'friendlinkDetail',
					component: friendlinkDetail
				},
				{
					path: 'friendlinkAdd',
					component: friendlinkAdd
				},
				{
					path: 'discussluxianguihua',
					component: discussluxianguihuaList
				},
				{
					path: 'discussluxianguihuaDetail',
					component: discussluxianguihuaDetail
				},
				{
					path: 'discussluxianguihuaAdd',
					component: discussluxianguihuaAdd
				},
				{
					path: 'discussjiudianxinxi',
					component: discussjiudianxinxiList
				},
				{
					path: 'discussjiudianxinxiDetail',
					component: discussjiudianxinxiDetail
				},
				{
					path: 'discussjiudianxinxiAdd',
					component: discussjiudianxinxiAdd
				},
				{
					path: 'discusscantingxinxi',
					component: discusscantingxinxiList
				},
				{
					path: 'discusscantingxinxiDetail',
					component: discusscantingxinxiDetail
				},
				{
					path: 'discusscantingxinxiAdd',
					component: discusscantingxinxiAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
