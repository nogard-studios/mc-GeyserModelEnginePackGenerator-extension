package re.imc.geysermodelenginepackgenerator.util;

import java.io.File;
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
}
