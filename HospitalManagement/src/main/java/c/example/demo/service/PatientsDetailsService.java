package c.example.demo.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.client.RestTemplate;

public class PatientsDetailsService {
	
public static List<Object> getDummy(){
	
		String url = "https://jsonplaceholder.typicode.com/posts/";
		
		RestTemplate dummyTemplate = new RestTemplate();
		
		Object[] dummyValues = dummyTemplate.getForObject(url, Object[].class);
		
		return Arrays.asList(dummyValues);
		
	}

}
