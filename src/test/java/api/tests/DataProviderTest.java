package api.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.ITestListener;
import org.testng.annotations.Test;
import api.endpoints.Storeendpoints;
import api.payload.store;
import api.utilities.DataProviders1;
import io.restassured.response.Response;

public class DataProviderTest {
    store storePayload;
    public Logger logger= LogManager.getLogger(this.getClass());
    
	@Test(priority=1,dataProvider= "Data1",dataProviderClass = DataProviders1.class)
	public void createTest(String id,String petId,String quantity,String shipDate,String status,String complete) {
		storePayload=new store();

		storePayload.setId(Integer.parseInt(id));
		storePayload.setPetId(Integer.parseInt(petId));
		storePayload.setQuantity(Integer.parseInt(quantity));
		storePayload.setShipDate(shipDate);
		storePayload.setStatus(status);
		storePayload.setComplete(Boolean.parseBoolean(complete));
		
	Response response=	Storeendpoints.createStoreOrder(storePayload);
		Assert.assertEquals(response.getStatusCode(), 200);
		
		logger.info("Created Store Order Successfully");
//		Assert.assertEquals(response.jsonPath().getInt("id"), 1);
	}
	
	@Test(priority=2,dataProvider= "userid",dataProviderClass = DataProviders1.class)
	public void getTest(String id) {		
	Response response=	Storeendpoints.getStoreOrder(Integer.parseInt(id));
	Assert.assertEquals(response.getStatusCode(), 200);
	logger.info("Order details are retrieved Successfully");
	}
	
	
	
	@Test(priority=3,dataProvider= "userid",dataProviderClass = DataProviders1.class)
	public void deleteTest(String id) {	
	Response response=	Storeendpoints.deleteStoreOrder(Integer.parseInt(id));
	Assert.assertEquals(response.getStatusCode(), 200);
	logger.info("Order is deleted Successfully");
	}
	
}
