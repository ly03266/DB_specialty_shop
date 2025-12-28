/**
 * 主配置文件
 */
const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
        }
    },
    getProjectName(){
        return {
            projectName: "基于协同过滤算法的东北特产销售系统"
        } 
    }
}
export default config
