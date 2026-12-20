package webservice_07;

import java.util.List;

public class EmpController implements Servlet {

	@Override
	public String doGet() {
		
		EmpService empService = new EmpServiceImpl();
		List list = empService.getEmp();
		
		Jsp jsp = new Jsp();
		
		String html = jsp.view(list);
		return html;
	}

	@Override
	public String doPost() {
		return null;
	}

	@Override
	public String doPut() {
		return null;
	}

	@Override
	public String doDelete() {
		return null;
	}
}
