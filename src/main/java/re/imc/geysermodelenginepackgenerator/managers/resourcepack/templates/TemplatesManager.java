package re.imc.geysermodelenginepackgenerator.managers.resourcepack.templates;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import re.imc.geysermodelenginepackgenerator.GeyserModelEnginePackGenerator;
import re.imc.geysermodelenginepackgenerator.util.FileConfiguration;
import re.imc.geysermodelenginepackgenerator.util.FileUtils;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

public class TemplatesManager {

    private final GeyserModelEnginePackGenerator extension;

    private final HashMap<String, JsonObject> templatesCache = new HashMap<>();

    public TemplatesManager(GeyserModelEnginePackGenerator extension) {
        this.extension = extension;

        loadTemplates();

        FileUtils.createFiles(extension,"ResourcePack/Templates/material.json");
        FileUtils.createFiles(extension,"ResourcePack/Templates/packmanifest.json");
    }

    private void loadTemplates() {
        for (File file : FileUtils.getAllFiles(new File(extension.dataFolder().toFile(), "ResourcePack/Templates"), "json")) {
            try (FileReader reader = new FileReader(file)) {
                JsonObject templateObject = JsonParser.parseReader(reader).getAsJsonObject();
                String templateName = file.getName().replace(".json", "");
                templatesCache.put(templateName.toLowerCase(), templateObject);
            } catch (IOException | JsonSyntaxException err) {
                throw new RuntimeException(err);
            }
        }
    }

    public HashMap<String, JsonObject> getTemplatesCache() {
        return templatesCache;
    }
}
