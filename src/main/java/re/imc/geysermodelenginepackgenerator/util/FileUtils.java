package re.imc.geysermodelenginepackgenerator.util;

import re.imc.geysermodelenginepackgenerator.GeyserModelEnginePackGenerator;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileUtils {

    public static List<File> getAllFiles(File folder, String fileType) {
        List<File> files = new ArrayList<>();
        if (folder == null || !folder.exists()) return files;

        for (File file : folder.listFiles()) {
            if (file.isDirectory()) {
                files.addAll(getAllFiles(file, fileType));
            } else if (file.getName().endsWith(fileType)) {
                files.add(file);
            }
        }

        return files;
    }

    public static void createFiles(GeyserModelEnginePackGenerator extension, String fileName) {
        Path config = extension.dataFolder().resolve(fileName);
        extension.logger().warning(config.toString());
        if (Files.exists(config)) return;

        try {
            Path parentDirectory = config.getParent();
            if (parentDirectory != null && !Files.exists(parentDirectory)) Files.createDirectories(parentDirectory);

            try (InputStream resourceAsStream = extension.getClass().getClassLoader().getResourceAsStream("Extension/" + fileName)) {
                Files.copy(resourceAsStream, config);
            } catch (IOException err) {
                throw new RuntimeException(err);
            }
        } catch (IOException err) {
            throw new RuntimeException(err);
        }
    }
}
