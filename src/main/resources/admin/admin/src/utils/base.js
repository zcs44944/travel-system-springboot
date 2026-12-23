const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot3y0sa1ey/",
            name: "springboot3y0sa1ey",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot3y0sa1ey/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于SpringBoot的旅游系统设计与实现"
        } 
    }
}
export default base
