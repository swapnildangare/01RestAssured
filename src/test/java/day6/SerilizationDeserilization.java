package day6;

import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

public class SerilizationDeserilization {
	
	@Test
	public void convertPojoToJson() throws Exception {
	    
	    // Creating java object using Pojo class
	    Student stuPojo = new Student();
	    
	    stuPojo.setName("Scott");
	    stuPojo.setLocation("France");
	    stuPojo.setPhone("123456");
	    
	    String coursesArr[] = {"C", "C++"};
	    stuPojo.setCourses(coursesArr);
	    
	    // Convert Java Object to JSON Object (Serialization)
	    ObjectMapper objMapper = new ObjectMapper(); // Import from com.fasterxml.jackson.databind
	    
	    String jsonData = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(stuPojo);
	    
	    System.out.println(jsonData);
	}
	
	@Test
	public void convertJsonToPojo() throws Exception {
	    
	    // Raw JSON data inside a String variable
	    String jsonData = "{\n" +
	            "  \"name\" : \"Scott\",\n" +
	            "  \"location\" : \"France\",\n" +
	            "  \"phone\" : \"123456\",\n" +
	            "  \"courses\" : [ \"C\", \"C++\" ]\n" +
	            "}";
	            
	    // Convert JSON data back into Pojo Class Object (Deserialization)
	    ObjectMapper objMapper = new ObjectMapper();
	    
	    Student studentPojo = objMapper.readValue(jsonData, Student.class);
	    
	    // Extracting data from the Java Object using Getter methods
	    System.out.println("Name: " + studentPojo.getName());
	    System.out.println("Location: " + studentPojo.getLocation());
	    System.out.println("Phone: " + studentPojo.getPhone());
	    System.out.println("Course 1: " + studentPojo.getCourses()[0]);
	    System.out.println("Course 2: " + studentPojo.getCourses()[1]);
	}

}
