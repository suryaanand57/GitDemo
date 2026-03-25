package jsonFile.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import net.bytebuddy.asm.Advice.Return;


// ******************* MOVING THIS METHOD TO BASE SO THAT IT WILL BE USED IN ALL TESTS ********************************
public class DataReader {
	
	public List<HashMap<String, String>> getJsonDataToMap() throws IOException {
		// READ JSON TO STRING\
		
		String jsonContent = FileUtils.readFileToString
		(new File(System.getProperty
				("user.dir")+"\\src\\test\\java\\jsonFile\\data\\PurchaseOrder.json"), StandardCharsets.UTF_8);
		
		//String to Hashmap - Jackson Databind
		ObjectMapper mapper = new ObjectMapper();
		// Just remember these steps
		List<HashMap<String, String>> data = 
				mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {

		});
		return data;
		
	}

}
