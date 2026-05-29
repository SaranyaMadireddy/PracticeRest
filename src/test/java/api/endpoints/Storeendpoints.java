package api.endpoints;
import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import api.payload.store;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Storeendpoints {
	protected static Properties prop;
		
	static {
	
			try {
				File file=new File("src/test/resources/config.properties");
				FileInputStream fis = new FileInputStream(file);
				prop =new Properties();
				prop.load(fis);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	
	}

	public static Response createStoreOrder(store payload) {
		
	Response response=	given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payload)
		
		.when()
		.post(prop.getProperty("post_url"));
		
		return response;
	}
	
	public static Response getStoreOrder(int id) {
		
		Response response=given()
			.pathParam("id", id)	
			
			.when()
			.get(prop.getProperty("get_url"));
			
			return response;
		}
	
	public static Response deleteStoreOrder(int id) {
		
		Response response=	given()
				.pathParam("id", id)	
				
			.when()
			.delete(prop.getProperty("delete_url"));
			
			return response;
		}

}
