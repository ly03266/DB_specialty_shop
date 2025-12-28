import toolUtil from '@/utils/toolUtil'
/**
 * 存储用户菜单信息
 */
const menu = {
	list() {
		if(toolUtil.storageGet("menus")) {
		    return eval('(' + toolUtil.storageGet("menus")+ ')');
		} else {
		    return null;
		}
	}
}
export default menu;