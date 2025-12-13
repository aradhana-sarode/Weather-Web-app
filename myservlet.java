package com.weather_app;


import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.module.ModuleDescriptor.Requires;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Scanner;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;


@WebServlet("/myservlet")
public class myservlet extends HttpServlet {
   
    public myservlet() {
        super();

    
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String inputData=request.getParameter("userinput");
		
		//API
		String apiKey ="674b9f539cee93e40414f37db47168d7";
		
//		Read city
		String city= request.getParameter("city");
		if (city == null || city.trim().isEmpty()) {
            response.getWriter().println("City name is required");
            return;
        }
		
		String apiUrl ="https://api.openweathermap.org/data/2.5/weather?q=" + city + "&appid=" + apiKey + "&units=metric";
		
		//API Integeration
		URL url= new URL(apiUrl);
		HttpURLConnection connection=(HttpURLConnection) url.openConnection();
		connection.setRequestMethod("GET");
		
		//Reading the data from network
		InputStream inputStream= connection.getInputStream();
		InputStreamReader reader= new InputStreamReader(inputStream);
		
		StringBuilder responseContent =new StringBuilder();
		
		Scanner scanner =new Scanner(reader);
		
		while(scanner.hasNext()) {
			responseContent.append(scanner.nextLine());
			
		}
		scanner.close();
		
		//Type casting the data
		
		Gson gson = new Gson();
		JsonObject jsonObject = gson.fromJson(responseContent.toString(), JsonObject.class);
//		System.out.println(jsonObject);
		
//		long dateTimestamp = jsonObject.get("dt").getAsLong()  *1000;
//		String date = new Date(dateTimestamp).toString();
		
		
		long dateTimetamp= jsonObject.get("dt").getAsLong();
		String dateTime=Instant.ofEpochSecond(dateTimetamp).atZone(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"));

		double temperatureKelvin= jsonObject.getAsJsonObject("main").get("temp").getAsDouble();
//		int temperatureCelsius =(int) (temperatureKelvin - 273.15);
		
		int humidity = jsonObject.getAsJsonObject("main").get("humidity").getAsInt();
		
		double windSpeed = jsonObject.getAsJsonObject("wind").get("speed").getAsDouble();
		String weatherCondition = jsonObject.getAsJsonArray("weather").get(0).getAsJsonObject().get("main").getAsString();
//		temperatureCelsius
		request.setAttribute("date", dateTime);
		request.setAttribute("city", city);
		request.setAttribute("temperature", temperatureKelvin );
		request.setAttribute("weatherCondition", weatherCondition);
		request.setAttribute("humidity", humidity);
		request.setAttribute("windSpeed", windSpeed);
		request.setAttribute("weatherData", responseContent.toString());

		connection.disconnect();
		
		request.getRequestDispatcher("index.jsp").forward(request,response);

	}
	
	
}
