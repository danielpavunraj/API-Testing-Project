package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class tc1_getRequest {
	private static final String BASE_URL="https://jsonplaceholder.typicode.com/posts/1";
	Response response;
	RequestSpecification request;
	String output;
	@Given("the user in the url https:\\/\\/jsonplaceholder.typicode.com\\/posts\\/{int}")
	public void the_user_in_the_url_https_jsonplaceholder_typicode_com_posts(Integer int1) {
		System.out.println("User is in the URL page");
	    RestAssured.baseURI=BASE_URL;
	}

	@When("he sends the  get request")
	public void he_sends_the_get_request() {
		 request=RestAssured.given();
		 response=request.get(BASE_URL);
	}

	@Then("he gets the reponse of {int}")
	public void he_gets_the_reponse_of(Integer int1) {
		output=response.asString();
		System.out.println(output);
		int statuscode=response.getStatusCode();
		System.out.println(statuscode);
	}


}
