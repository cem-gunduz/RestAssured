package baseUrl;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeMethod;

public class HerokuApp_BaseUrl {

    protected RequestSpecification specHeroku;

    @BeforeMethod
    public void setup(){
        specHeroku=new RequestSpecBuilder()
                .setAccept(ContentType.JSON)
                .setBaseUri("https://restful-booker.herokuapp.com") //burada abse ur tanımladık url hep değiştiği için devamında onu sorgu ile çağırıcaz ama base kısım hep aynı
                .build();
    }

}
