package com.lui.cars.service;

import com.lui.cars.model.Car;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class CarService {

    private List<Car> cars;
    private final String FILE_NAME = "cars.csv";

    public CarService() {
        cars = new ArrayList<>();
        readFromDisk();  // Load cars from CSV file on startup
    }

    // Return all cars
    public List<Car> getAllCars() {
        return cars;
    }

    // Add a new car (auto-increment carID)
    public void addCar(Car car) {
        car.setCarID(getNextId());
        cars.add(car);
        writeToDisk();
    }

    // Delete a car by ID
    public void deleteCar(int carID) {
        cars.removeIf(car -> car.getCarID() == carID);
        writeToDisk();
    }

    // Get a car by ID
    public Car getCar(int carID) {
        return cars.stream()
                .filter(car -> car.getCarID() == carID)
                .findFirst()
                .orElse(null);
    }

    // Update a car by ID
    public void updateCar(int carID, Car updatedCar) {
        for (int i = 0; i < cars.size(); i++) {
            if (cars.get(i).getCarID() == carID) {
                updatedCar.setCarID(carID); // Keep original ID
                cars.set(i, updatedCar);
                writeToDisk();
                return;
            }
        }
    }

    // Get the next auto-increment ID
    private int getNextId() {
        if (cars.isEmpty()) {
            return 1;
        }
        return cars.get(cars.size() - 1).getCarID() + 1;
    }

    // Write cars to CSV file
    private void writeToDisk() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Car car : cars) {
                writer.write(car.getCarID() + ","
                        + escapeCsv(car.getLicensePlateNumber()) + ","
                        + escapeCsv(car.getMake()) + ","
                        + escapeCsv(car.getModel()) + ","
                        + car.getYear() + ","
                        + escapeCsv(car.getColor()) + ","
                        + escapeCsv(car.getBodyType()) + ","
                        + escapeCsv(car.getEngineType()) + ","
                        + escapeCsv(car.getTransmission()));
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Read cars from CSV file
    private void readFromDisk() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("Car CSV file not found, starting fresh.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            cars.clear();
            while ((line = reader.readLine()) != null) {
                String[] data = splitCsvLine(line);
                if (data.length != 9) {
                    System.out.println("Skipping malformed line: " + line);
                    continue;
                }
                Car car = new Car();
                car.setCarID(Integer.parseInt(data[0]));
                car.setLicensePlateNumber(data[1]);
                car.setMake(data[2]);
                car.setModel(data[3]);
                car.setYear(Integer.parseInt(data[4]));
                car.setColor(data[5]);
                car.setBodyType(data[6]);
                car.setEngineType(data[7]);
                car.setTransmission(data[8]);
                cars.add(car);
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading cars CSV: " + e.getMessage());
        }
    }

    // Simple CSV escape for commas or quotes in values
    private String escapeCsv(String input) {
        if (input == null) return "";
        if (input.contains(",") || input.contains("\"")) {
            input = input.replace("\"", "\"\"");
            return "\"" + input + "\"";
        }
        return input;
    }

    // Basic CSV splitting handling quoted commas
    private String[] splitCsvLine(String line) {
        List<String> tokens = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder sb = new StringBuilder();

        for (char c : line.toCharArray()) {
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                tokens.add(sb.toString().trim());
                sb = new StringBuilder();
            } else {
                sb.append(c);
            }
        }
        tokens.add(sb.toString().trim());
        return tokens.toArray(new String[0]);
    }
}
