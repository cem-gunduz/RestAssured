package get;

import baseUrl.HerokuApp_BaseUrl;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.Matchers.lessThan;

public class Get_01 extends HerokuApp_BaseUrl {

    @Test
    public void first() {
        //burada get driver yok çünkü bir siteyi test etmiyoruz.
        //https://restful-booker.herokuapp.com/booking/:id id kafamıza göre

        //set the url
        String url="https://restful-booker.herokuapp.com/booking/2";

        //set the expected data


        //send the request and get the response
        Response response=given()
                .header("Accept", "application/json")
                .when()
                .get(url);
        response.prettyPrint();


        //do assertion
        response.then()
                .statusCode(200)
                .contentType("application/json; charset=utf-8")
                .statusLine("HTTP/1.1 200 OK")
                .statusLine(containsString("OK"))
                .header("Server","Heroku")
                //.header("Connection","keep-alive")
                .time(lessThan(3000L));

    }

    @Test
    public void second() {
        //set the url
        specHeroku.pathParams("first", "booking", "second",5);

        //send the request and get the response
        Response response = given()
                .spec(specHeroku)
                .header("Accept", "application/json")
                .when()
                .get("{first}/{second}"); //yukarda tamamı vardı burda ikiye böldüğümüz için böyle yaızlır
        response.prettyPrint();

        //do assertion


    }
}
