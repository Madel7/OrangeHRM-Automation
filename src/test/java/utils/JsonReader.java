package utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class JsonReader {
    public static Object[][] read(String path) throws IOException {
        List<Map<String, String>> rows = new ObjectMapper().readValue(
                new File(path), new TypeReference<List<Map<String, String>>>() {});

        return rows.stream().map(r -> new Object[]{r}).toArray(Object[][]::new);
    }


}