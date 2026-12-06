
package com.sana.service.merchant;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicLong;

public class CsvIdGenerator {

    private final Path filePath;
    private final AtomicLong count;

    public CsvIdGenerator(String filePath) throws IOException {
        this.filePath = Path.of(filePath);
        this.count = new AtomicLong(readPreviousEntryID());
    }

    private long readPreviousEntryID() throws IOException {

        if (!Files.exists(filePath)) {
            return 0L;
        }

        long maxId = 0L;

        try (FileReader fr = new FileReader(filePath.toFile());
             BufferedReader br = new BufferedReader(fr)) {

            br.readLine();

            String line;

            while ((line = br.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }

                String[] values = line.split(",");
                if (values.length == 0) {
                    continue;
                }

                String id = values[0].trim().replace("\"", "");
                if (!id.isBlank()) {
                    long currentId = Long.parseLong(id);
                    maxId = Math.max(maxId, currentId);
                }
            }
        }
        return maxId;
    }

    public Long nextId() {
        return count.incrementAndGet();
    }
}
