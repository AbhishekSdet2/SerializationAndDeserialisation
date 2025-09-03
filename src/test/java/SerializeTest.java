import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class SerializeTest {
	public static void main(String[] args) {
		RestAssured.baseURI = "https://rahulshettyacademy.com/";
        MapSampleBody mapSampleBody=new MapSampleBody();
        Location l=new Location();
        mapSampleBody.setAccuracy(50);
        mapSampleBody.setAddress("29, kk layout, dijdd 09");
        mapSampleBody.setLanguage("French-IN");
        mapSampleBody.setName("Darbhanga house");
        mapSampleBody.setPhone_number("(+91) 983 893 3937");
        mapSampleBody.setWebsite("http://google.com");
        List<String> typevalue=new ArrayList<String>();
        typevalue.add("shoe park");
        typevalue.add("shop");
        mapSampleBody.setTypes(typevalue);
        l.setLat(-38.383494);
        l.setLng(33.427362);
        mapSampleBody.setLocation(l);
		Response response = given().queryParam("key", "qaclick123").body(mapSampleBody).when().post("/maps/api/place/add/json")
				.then().assertThat().statusCode(200).extract().response();

		String responsevalue = response.asString();
		System.out.println(responsevalue);

	}

}
