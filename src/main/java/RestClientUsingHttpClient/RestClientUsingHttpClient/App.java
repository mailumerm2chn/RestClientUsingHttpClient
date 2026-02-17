package RestClientUsingHttpClient.RestClientUsingHttpClient;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Hello world!
 */
public class App {
	public static void main(String[] args) throws IOException, InterruptedException {

		HttpClient httpClient = HttpClient.newHttpClient();

		HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create("http://localhost:8081/movies/101"))
				.header("Accept", "application/json").GET().build();
		HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

		HttpHeaders headers = httpRequest.headers();
		System.out.println(response.statusCode());
		System.out.println(response.body());
		System.out.println("headers = " + headers);

		System.out.println("Hello World!");
	}
}
