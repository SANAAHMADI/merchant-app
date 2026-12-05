package com.sana.datasource.merchant;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import com.sana.enums.merchant.Status;
import com.sana.model.merchant.Registration;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.io.File;

import com.opencsv.CSVWriter;

public class RegistrationCsvDataSource implements RegistrationDataSource{

    private static final String FILE_PATH = "C:/Users/Snapp pay/Documents/Merchant_Registration_Activation/src/main/java/com/sana/data/merchant/registrations.csv";
    private static final String[] HEADERS = {"id", "merchantName", "ownerName", "approved"};
    private static final int HEADERS_SIZE = HEADERS.length;

    @Override
    public void save(Registration registration) {

        File file = new File(FILE_PATH);

        if (registration == null) {
            return;
        }

        boolean writeHeader = !file.exists() || file.length() == 0;

        try (CSVWriter writer = new CSVWriter(new FileWriter(file, true))) {
            if (writeHeader) {
                writer.writeNext(HEADERS);
            }
            String[] record = {
                    String.valueOf(registration.getId()),
                    registration.getMerchantName(),
                    registration.getOwnerName(),
                    String.valueOf(registration.getStatus())
            };
            writer.writeNext(record);
        } catch (IOException e) {
            throw new RuntimeException("Error saving registration to CSV", e);
        }
    }

    @Override
    public void update(Registration updatedRegistration) {

        List<Registration> registrations = findAll();

        try (CSVWriter writer = new CSVWriter(
                new FileWriter(FILE_PATH, false)
        )) {

            writer.writeNext(HEADERS);

            for (Registration registration : registrations) {

                if (registration.getId().equals(updatedRegistration.getId())) {
                    registration = updatedRegistration;
                }

                writer.writeNext(new String[]{
                        String.valueOf(registration.getId()),
                        registration.getMerchantName(),
                        registration.getOwnerName(),
                        String.valueOf(Status.APPROVED)
                });
            }

        } catch (IOException e) {
            throw new RuntimeException("Error updating registration", e);
        }
    }

    @Override
    public List<Registration> findAll() {
        Path path = Path.of(FILE_PATH);
        if (!Files.exists(path)) {
            return List.of();
        }

        List<Registration> registrations = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader(FILE_PATH))) {
            reader.readNext();
            String[] line;
            while ((line = reader.readNext()) != null) {
                if (line.length < HEADERS_SIZE) {
                    continue;
                }
                Long id = Long.parseLong(line[0].trim());
                String merchantName = line[1].trim();
                String ownerName = line[2].trim();
                Status status = Status.valueOf(line[3].trim());

                registrations.add(new Registration(id,merchantName,ownerName,status));
            }
        } catch (IOException | CsvValidationException e) {
            throw new RuntimeException("Error reading registrations from CSV", e);
        }

        return registrations;
    }

    @Override
    public void deleteById(Long registrationId) {
        List<Registration> registrations = findAll();

        try (CSVWriter writer = new CSVWriter(
                new FileWriter(FILE_PATH, false)
        )) {
            writer.writeNext(HEADERS);

            for (Registration registration : registrations) {
                if (!registration.getId().equals(registrationId)) {
                    writer.writeNext(new String[]{
                            registration.getId().toString(),
                            registration.getMerchantName(),
                            registration.getOwnerName(),
                            registration.getStatus().toString()
                    });
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Error deleting registration from CSV", e);
        }
    }
}
