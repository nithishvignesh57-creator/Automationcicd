package Vicky.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Datareader {
	
	public List<HashMap<String, String>> getjsondata(String path) throws IOException {
		
		String jsonContent = FileUtils.readFileToString(new File(path), StandardCharsets.UTF_8);

		ObjectMapper mapper = new ObjectMapper();//which is used to convert parse json data into java objects
		List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {});

		return data;
	}

}
