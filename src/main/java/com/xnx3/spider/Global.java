package com.xnx3.spider;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import com.xnx3.StringUtil;
import com.xnx3.SystemUtil;
import com.xnx3.spider.ui.MainUI;
import com.xnx3.swing.LogFrame;

/** 
 * 数据缓存
 * @author 管雷鸣
 */
public class Global {
	public static MainUI mainUI;
	
	/**
	 * v3.0 增加
	 * 用于windows系统的chrome进行网络拦截，所有的请求都会存入这里
	 * key： 请求的url，绝对路径
	 * value: 
	 * 		[0] 来源页面，是通过那个页面加载的这个key
	 * 		[1] url的内容
	 */
	public static Map<String, String[]> networkRequestUrlMap;
	
	static{
		mainUI = new MainUI();
		networkRequestUrlMap = new HashMap<String, String[]>();
	}
	
	/**
	 * 软件打开后，自动将此文字赋予URL文本框内
	 */
	public static final String TEXTAREA_REMIND = "请将要抓取的目标url地址(网址)粘贴（ctrl+v）到此处。"
			+ "\n注意事项："
			+ "\n1.如果有多个url，每个url一行"
			+ "\n2.url必须是绝对路径"
			+ "\n3.url的格式如  http://qiye1.wscso.com/index.html";
	
	public static int delayTime = 100;	//下载的时间间隔，mainUI界面的延迟时间，在点击启动按钮后会将ui界面的输入框中的值赋予此
	
	private static String localTemplatePath;
	public static String templateDomain;	//当前提取的网站模版的域名
	/**
	 * 获取当前应用的目录所在。返回如 /Users/apple/Desktop/MyEclipseWork/templaete/bin/wang.market/
	 */
	public static String getLocalTemplatePath(){
		if(localTemplatePath == null){
			//判断当前系统是否是mac
			if(SystemUtil.isMacOS()){
				//是mac，如果mac放到应用程序文件夹下，是没法自动创建文件夹的，所以要创建到别的地方
				localTemplatePath = System.getProperty("user.home")+File.separator+"templatespider"+File.separator;	//拔下来的文件存放的文件夹
				
				//如果配置文件目录不存在，那么自动创建
				File file = new File(localTemplatePath);
				if(!file.exists()){
					file.mkdirs();
				}
			}else {
				//windows系统或其他
				
				try {
					localTemplatePath = Global.class.getResource("/").getPath();
				} catch (Exception e) {
					//如果jar包变成exe，那么会走cache，所以下面要判断是否为null
					e.printStackTrace();
				}
				
				if(localTemplatePath == null){
					localTemplatePath = SystemUtil.getCurrentDir()+"/";
				}
				if(localTemplatePath.indexOf("%") > -1){
					//判断路径中是否有URL编码，若有，进行转码为正常汉字
					localTemplatePath = StringUtil.urlToString(localTemplatePath);
				}
			}
		}
		
		String fieldDomainName = templateDomain; //文件名，域名转换来的
		if(templateDomain.indexOf(":") > -1) {
			fieldDomainName = templateDomain.replace(":", "_");
		}
		
		return localTemplatePath+fieldDomainName+File.separator;
	}
	
	public static void main(String[] args) {
		System.out.println(getLocalTemplatePath());
	}
	
	
	public static LogFrame logUI;
	/**
	 * 写出日志
	 * @param text
	 */
	public static void log(String text){
		if(logUI == null){
			logUI = new LogFrame();
			logUI.setTitle("运行日志");
		}
		System.out.println("log--"+text);
		logUI.appendLineForLastAndPositionLast(text);
	}
}
