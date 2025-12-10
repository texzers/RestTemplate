package com.rest.demo.service;


import com.rest.demo.config.RestConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RestServices {

    @Autowired
    private RestTemplate restConfig;

    @Value("${open_book_api_key}")
    private String apikey;

    private Logger logger = LoggerFactory.getLogger(RestServices.class);

    private String baseUrl = "https://newsapi.org/v2/top-headlines";

    public String getTopHeadings(String country)
    {
        logger.info("Reached  Services");
        String url = baseUrl + "?country=" + country + "&apiKey=" + apikey;
        return restConfig.getForObject(url, String.class);
    }

}
