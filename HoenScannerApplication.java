package com.skyscanner.hoenscanner;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.skyscanner.hoenscanner.api.SearchResult;
import com.skyscanner.hoenscanner.resources.SearchResource;
import io.dropwizard.Application;
import io.dropwizard.setup.Environment;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class HoenScannerApplication extends Application<HoenScannerConfiguration> {

    public static void main(String[] args) throws Exception {
        new HoenScannerApplication().run(args);
    }

    @Override
    public void run(HoenScannerConfiguration configuration, Environment environment) throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        List<SearchResult> searchResults = new ArrayList<>();

        // Load hotels.json
        InputStream hotelsStream = getClass()
                .getClassLoader()
                .getResourceAsStream("hotels.json");

        List<SearchResult> hotels = mapper.readValue(
                hotelsStream,
                new TypeReference<List<SearchResult>>() {}
        );

        // Load rental_cars.json
        InputStream carsStream = getClass()
                .getClassLoader()
                .getResourceAsStream("rental_cars.json");

        List<SearchResult> rentalCars = mapper.readValue(
                carsStream,
                new TypeReference<List<SearchResult>>() {}
        );

        // Combine results
        searchResults.addAll(hotels);
        searchResults.addAll(rentalCars);

        // Register resource
        environment.jersey().register(new SearchResource(searchResults));

        System.out.println("Welcome to Hoen Scanner!");
    }
}
