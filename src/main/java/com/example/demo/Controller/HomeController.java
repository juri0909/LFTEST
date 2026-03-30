package com.example.demo.Controller;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.raonsecure.transkey.TKException;
import com.raonsecure.transkey.TransKey;
import com.raonsecure.transkey.XSSValueException;



//컨트럴러 어노테이션
@Controller
public class HomeController {
	@RequestMapping(value = {"/"})
	public String index(Model model) {
		 // 템플릿에 전달할 데이터
		 model.addAttribute("data", "hello world");
		 // 템플릿 파일명
		 return "Home/index";
	}
	
	@RequestMapping(value = {"/2"})
	public String index2(Model model) {
		 // 템플릿에 전달할 데이터
		 model.addAttribute("data", "hello world");
		 // 템플릿 파일명
		 return "Home/index2";
	}
	
	@RequestMapping(value = {"/ajax", "/ajax.html"})
	public String ajax(Model model, HttpServletRequest httpServletRequest) {
		try {
			model.addAttribute("decode",TransKey.withoutSessionDecode("pwd1", httpServletRequest));
			model.addAttribute("decode",TransKey.withoutSessionDecode("pwd2", httpServletRequest));
			model.addAttribute("decode",TransKey.withoutSessionDecode("pwd3", httpServletRequest));
			model.addAttribute("decode",TransKey.withoutSessionDecode("pwd4", httpServletRequest));
			

		} catch (XSSValueException e) {
			e.printStackTrace();
		} catch (TKException e) {
			e.printStackTrace();
		}
		return "Home/ajax";
	}
	
	@PostMapping(value = {"/ajaxJson", "/ajax.html"})
	public String ajaxJson(Model model, HttpServletRequest httpServletRequest, @RequestBody Map<String, Object> requestData) {
		try {
			//System.out.println("requestData : " + requestData.toString());
			
			//System.out.println("### : " + (String) requestData.get("value"));
			//model.addAttribute("decode", (String) requestData.get("value"));
			
			String id = (String) requestData.get("id");
			//encoded
	        String hidden = (String) requestData.get("hidden");
	        //HMencoded
	        String hmac = (String) requestData.get("hmac");
	        String keyboardType = (String) requestData.get("keyboardType");
	        String keyIndex = (String) requestData.get("keyIndex");
	        String fieldType = (String) requestData.get("fieldType");
	        String seedKey = (String) requestData.get("seedKey");
	        String ExE2E = (String) requestData.get("ExE2E");
	        String hidfrmId = (String) requestData.get("hidfrmId");
	        //initTime
	        String encInitTime = (String) requestData.get("encInitTime");
	        
	        System.out.println("id: " + id);
			System.out.println("hidden: " + hidden);
			System.out.println("hmac: " + hmac);
			System.out.println("keyboardType: " + keyboardType);
			System.out.println("keyIndex: " + keyIndex);
			System.out.println("fieldType: " + fieldType);
			System.out.println("seedKey: " + seedKey);
			System.out.println("ExE2E: " + ExE2E);
			System.out.println("hidfrmId: " + hidfrmId);
			System.out.println("encInitTime: " + encInitTime);

	        model.addAttribute("decode", TransKey.withoutSessionDecode(id, encInitTime, keyboardType, keyIndex, fieldType, seedKey, hidden, hmac, ""));
		} catch (TKException e) {
			e.printStackTrace();
		} catch (XSSValueException e) {
			e.printStackTrace();
		}
		return "Home/ajax";
	}
	
	@RequestMapping(value = {"/result", "/result.html"})
	public String result(Model model, HttpServletRequest httpServletRequest) {
		//model.addAttribute("request",httpServletRequest);
		
		try {
			model.addAttribute("pwd1", TransKey.withoutSessionDecode("pwd1", httpServletRequest));
			model.addAttribute("pwd2", TransKey.withoutSessionDecode("pwd2", httpServletRequest));
			model.addAttribute("pwd3", TransKey.withoutSessionDecode("pwd3", httpServletRequest));
			model.addAttribute("pwd4", TransKey.withoutSessionDecode("pwd4", httpServletRequest));
		} catch (TKException e) {
			e.printStackTrace();	
		} catch (XSSValueException e) {
			e.printStackTrace();
		}
		
		return "Home/result";
	}
}