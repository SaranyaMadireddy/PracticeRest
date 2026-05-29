package api.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.Storeendpoints;
import api.payload.store;
import io.restassured.response.Response;

public class Test1 {
	Faker faker;
	store storePayload;
	
@BeforeClass
public void setup() {
	
	faker=new Faker();
	storePayload=new store();
	
	storePayload.setId(faker.number().numberBetween(5, 50));
	storePayload.setPetId(faker.number().randomDigitNotZero());
	storePayload.setQuantity(faker.number().randomDigit());
	storePayload.setShipDate("2026-05-28T04:30:59.055Z");
	storePayload.setStatus("placed");
	storePayload.setComplete(true);
	
}

@Test(priority=1)
public void testCreateStoreOrder() {
	Response response=Storeendpoints.createStoreOrder(storePayload);
	response.then().log().all();
	
	Assert.assertEquals(response.statusCode(), 200);
}

@Test(priority=2)
public void testGetStoreOrder() {
	Response response=Storeendpoints.getStoreOrder(this.storePayload.getId());
	response.then().log().all();
	
	Assert.assertEquals(response.statusCode(), 200);
}

@Test(priority=3)
public void testDeleteStoreOrder() {
	Response response=Storeendpoints.deleteStoreOrder(this.storePayload.getId());
	response.then().log().all();
	
	Assert.assertEquals(response.statusCode(), 200);
}

}
