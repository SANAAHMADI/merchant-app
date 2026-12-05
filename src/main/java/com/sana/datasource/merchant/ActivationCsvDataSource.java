package com.sana.datasource.merchant;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvValidationException;
import com.sana.enums.merchant.Status;
import com.sana.model.merchant.Activation;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ActivationCsvDataSource implements ActivationDataSource{

    private static final String FILE_PATH = "C:/Users/Snapp pay/Documents/Merchant_Registration_Activation/src/main/java/com/sana/data/merchant/activations.csv";
    private static final String[] HEADERS = {"id", "merchantName", "ownerName", "approved"};
    private static final int HEADERS_SIZE = HEADERS.length;

    @Override
    public void save(Activation activation) {

        File file = new File(FILE_PATH);

        if (activation == null) {
            return;
        }

        boolean writeHeader = !file.exists() || file.length() == 0;

        try (CSVWriter writer = new CSVWriter(new FileWriter(file, true))) {
            if (writeHeader) {
                writer.writeNext(HEADERS);
            }
            String[] record = {
                    String.valueOf(activation.getId()),
                    activation.getMerchantName(),
                    activation.getOwnerName(),
                    String.valueOf(activation.getStatus())
            };
            writer.writeNext(record);
        } catch (IOException e) {
            throw new RuntimeException("Error saving activation to CSV", e);
        }
    }

    @Override
    public void update(Activation updateActivation) {

        List<Activation> activations = findAll();

        try (CSVWriter writer = new CSVWriter(
                new FileWriter(FILE_PATH, false)
        )) {

            writer.writeNext(HEADERS);

            for (Activation activation : activations) {

                if (activation.getId().equals(updateActivation.getId())) {
                    activation = updateActivation;
                }

                writer.writeNext(new String[]{
                        String.valueOf(activation.getId()),
                        activation.getMerchantName(),
                        activation.getOwnerName(),
                        String.valueOf(Status.APPROVED)
                });
            }

        } catch (IOException e) {
            throw new RuntimeException("Error updating activation", e);
        }
    }

    @Override
    public List<Activation> findAll() {
        Path path = Path.of(FILE_PATH);
        if (!Files.exists(path)) {
            return List.of();
        }

        List<Activation> activations = new ArrayList<>();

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

                activations.add(new Activation(id,merchantName,ownerName,status));
            }
        } catch (IOException | CsvValidationException e) {
            throw new RuntimeException("Error reading activations from CSV", e);
        }

        return activations;
    }

    @Override
    public void deleteById(Long activationId) {
        List<Activation> activations = findAll();

        try (CSVWriter writer = new CSVWriter(
                new FileWriter(FILE_PATH, false)
        )) {
            writer.writeNext(HEADERS);

            for (Activation activation : activations) {
                if (!activation.getId().equals(activationId)) {
                    writer.writeNext(new String[]{
                            activation.getId().toString(),
                            activation.getMerchantName(),
                            activation.getOwnerName(),
                            activation.getStatus().toString()
                    });
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Error deleting registration from CSV", e);
        }
    }
}
