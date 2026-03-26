package reel.ru.CatalogService.service.json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.springframework.stereotype.Component;

public class GsonFactory {
    private static final Gson gson = new GsonBuilder().create();

    public static Gson get() {
        return gson;
    }
}
