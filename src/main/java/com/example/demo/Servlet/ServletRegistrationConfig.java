package com.example.demo.Servlet;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.raonsecure.transkey.servlet.TranskeyServlet;

@Configuration
public class ServletRegistrationConfig {
	@Bean
	public ServletRegistrationBean getServletRegistrationBean() {
		ServletRegistrationBean registrationBean = new ServletRegistrationBean(new TranskeyServlet());
		registrationBean.addInitParameter("isRealPath", "false");
		registrationBean.addInitParameter("isClassPath", "true");
		registrationBean.addInitParameter("iniFilePath", "/static/raon_config/config.ini");
		registrationBean.addInitParameter("licenseIniPath", "/static/raon_config/transkey_license.ini");
		registrationBean.addUrlMappings("/transkeyServlet");
		registrationBean.setLoadOnStartup(1);
		return registrationBean;
	}

}
