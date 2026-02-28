package udayaprojects.data;

import java.nio.file.Path;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException
	{
		
		String jsonContent= FileUtils.readFileToString(new File(System.getProperty("user.dir")+"/src/test/java/udayaprojects/data/PurchaseOrder.json"),StandardCharsets.UTF_8);
	    //String jsonContent = Files.readString(Path.of(filePath));

	    ObjectMapper mapper = new ObjectMapper();

	    List<HashMap<String, String>> data =  mapper.readValue(jsonContent,
	            new TypeReference<List<HashMap<String, String>>>() {});
	    return data;
	}
	
	

}
