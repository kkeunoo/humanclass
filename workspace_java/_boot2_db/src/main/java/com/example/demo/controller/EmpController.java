package com.example.demo.controller;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.dto.EmpDTO;
import com.example.demo.service.EmpService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class EmpController {

	private static final Logger logger = LoggerFactory.getLogger(EmpController.class);
	
	@Autowired
	// EmpService empService = new EmpServiceImpl();
	EmpService empService;  
	
//	@Autowired
//	SqlSession sqlSession;
	
	// ResponseBody는 파일을 찾아가지 않고 바로 나오게 됨 (ViewResolver를 안 탐)
//	@ResponseBody
	@RequestMapping(value="/", method=RequestMethod.GET)
	public String hello() {
		EmpDTO dto = new EmpDTO();
		System.out.println(dto);
		
		return "hello";
	}
	
	// 강사님주석 : "/list"로 접근하면 조회하고 결과를 "list"로 담아서 result.jsp로 보낸다
	// 사원 목록 조회
	
	// GetMapping으로 /list 경로에 들어왔을 때 empService에서 getEmpList함수를 실행해 돌려받은 값을
	// EmpDTO제네릭을 가진 List에 넣어주고 그 list를 model에 추가하여 result.jsp에서 사용할 수 있도록 하며 리턴
	@GetMapping("/list")
	public String list(Model model) {
		System.out.println("/list 실행");
		
//		List<EmpDTO> list = sqlSession.selectList("mapper.emp.selectEmp");
		List<EmpDTO> list = empService.getEmpList();
		System.out.println("/list: list: "+ list);
		
		// model처럼 기본 int, char등 이 아니라면 얕은복사로 값이 바뀜
		model.addAttribute("list", list);
		return "result";
	}

	@RequestMapping("/getEmpno")
	public String getEmpno(Model model,
		@RequestParam(value="empno", required=false)
		int empno
	) {
		System.out.println("/getEmpno 실행");
		
		System.out.println("empno: "+ empno);
		EmpDTO empDTO = empService.getEmpno(empno);

		model.addAttribute("empDTO", empDTO);
		
		return "result";
	}

}





