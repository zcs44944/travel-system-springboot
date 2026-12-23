import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Board from '@/views/board'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
    import news from '@/views/modules/news/list'
    import aboutus from '@/views/modules/aboutus/list'
    import gonglvefenlei from '@/views/modules/gonglvefenlei/list'
    import jingdianxinxi from '@/views/modules/jingdianxinxi/list'
    import discussjiudianxinxi from '@/views/modules/discussjiudianxinxi/list'
    import jiudianxinxi from '@/views/modules/jiudianxinxi/list'
    import jiudiandingdan from '@/views/modules/jiudiandingdan/list'
    import luxianfenlei from '@/views/modules/luxianfenlei/list'
    import friendlink from '@/views/modules/friendlink/list'
    import meishifenlei from '@/views/modules/meishifenlei/list'
    import discusscantingxinxi from '@/views/modules/discusscantingxinxi/list'
    import cantingxinxi from '@/views/modules/cantingxinxi/list'
    import systemintro from '@/views/modules/systemintro/list'
    import jingdianfenlei from '@/views/modules/jingdianfenlei/list'
    import yonghu from '@/views/modules/yonghu/list'
    import lvyoujihua from '@/views/modules/lvyoujihua/list'
    import lvyougonglve from '@/views/modules/lvyougonglve/list'
    import menpiaodingdan from '@/views/modules/menpiaodingdan/list'
    import luxianguihua from '@/views/modules/luxianguihua/list'
    import pingfenxinxi from '@/views/modules/pingfenxinxi/list'
    import discussluxianguihua from '@/views/modules/discussluxianguihua/list'
    import config from '@/views/modules/config/list'
    import meishidingdan from '@/views/modules/meishidingdan/list'
    import newstype from '@/views/modules/newstype/list'


//2.配置路由   注意：名字
export const routes = [{
    path: '/',
    name: '系统首页',
    component: Index,
    children: [{
      // 这里不设置值，是把main作为默认页面
      path: '/',
      name: '系统首页',
      component: Home,
      meta: {icon:'', title:'center', affix: true}
    }, {
      path: '/updatePassword',
      name: '修改密码',
      component: UpdatePassword,
      meta: {icon:'', title:'updatePassword'}
    }, {
      path: '/pay',
      name: '支付',
      component: pay,
      meta: {icon:'', title:'pay'}
    }, {
      path: '/center',
      name: '个人信息',
      component: center,
      meta: {icon:'', title:'center'}
    }
      ,{
	path: '/news',
        name: '旅游活动',
        component: news
      }
      ,{
	path: '/aboutus',
        name: '关于我们',
        component: aboutus
      }
      ,{
	path: '/gonglvefenlei',
        name: '攻略分类',
        component: gonglvefenlei
      }
      ,{
	path: '/jingdianxinxi',
        name: '景点信息',
        component: jingdianxinxi
      }
      ,{
	path: '/discussjiudianxinxi',
        name: '酒店信息评论',
        component: discussjiudianxinxi
      }
      ,{
	path: '/jiudianxinxi',
        name: '酒店信息',
        component: jiudianxinxi
      }
      ,{
	path: '/jiudiandingdan',
        name: '酒店订单',
        component: jiudiandingdan
      }
      ,{
	path: '/luxianfenlei',
        name: '路线分类',
        component: luxianfenlei
      }
      ,{
	path: '/friendlink',
        name: '友情链接',
        component: friendlink
      }
      ,{
	path: '/meishifenlei',
        name: '美食分类',
        component: meishifenlei
      }
      ,{
	path: '/discusscantingxinxi',
        name: '餐厅信息评论',
        component: discusscantingxinxi
      }
      ,{
	path: '/cantingxinxi',
        name: '餐厅信息',
        component: cantingxinxi
      }
      ,{
	path: '/systemintro',
        name: '系统简介',
        component: systemintro
      }
      ,{
	path: '/jingdianfenlei',
        name: '景点分类',
        component: jingdianfenlei
      }
      ,{
	path: '/yonghu',
        name: '用户',
        component: yonghu
      }
      ,{
	path: '/lvyoujihua',
        name: '旅游计划',
        component: lvyoujihua
      }
      ,{
	path: '/lvyougonglve',
        name: '旅游攻略',
        component: lvyougonglve
      }
      ,{
	path: '/menpiaodingdan',
        name: '门票订单',
        component: menpiaodingdan
      }
      ,{
	path: '/luxianguihua',
        name: '路线规划',
        component: luxianguihua
      }
      ,{
	path: '/pingfenxinxi',
        name: '评分信息',
        component: pingfenxinxi
      }
      ,{
	path: '/discussluxianguihua',
        name: '路线规划评论',
        component: discussluxianguihua
      }
      ,{
	path: '/config',
        name: '轮播图管理',
        component: config
      }
      ,{
	path: '/meishidingdan',
        name: '美食订单',
        component: meishidingdan
      }
      ,{
	path: '/newstype',
        name: '旅游活动分类',
        component: newstype
      }
    ]
  },
  {
    path: '/login',
    name: 'login',
    component: Login,
    meta: {icon:'', title:'login'}
  },
  {
    path: '/board',
    name: 'board',
    component: Board,
    meta: {icon:'', title:'board'}
  },
  {
    path: '/register',
    name: 'register',
    component: register,
    meta: {icon:'', title:'register'}
  },
  {
    path: '*',
    component: NotFound
  }
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
  mode: 'hash',
  /*hash模式改为history*/
  routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
   return originalPush.call(this, location).catch(err => err)
}
export default router;
