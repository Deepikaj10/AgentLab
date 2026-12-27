package com.deepika.AgentLab;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

import java.nio.file.Files;
import java.nio.file.Path;

public class FileTools {

    private static final Path WORKSPACE = Path.of("..", "AgentLab")
            .toAbsolutePath()
            .normalize();

    @Tool(description = "Create or overwrite a file in the external workspace folder. You can include subfolders for new projects, e.g., 'my-new-app/src/Main.java'.")
    public String writeFile(
            @ToolParam(description = "Relative path including project folder, like 'my-new-app/Main.java'") String filePath,
            @ToolParam(description = "Full text content of the file") String content) {
        try {
            Files.createDirectories(WORKSPACE);

            // Resolve and normalize the target path
            Path target = WORKSPACE.resolve(filePath).normalize();

            // Security check: prevents the agent from using '../' to escape your external workspace
            if (!target.startsWith(WORKSPACE)) {
                return "Refused: file must stay inside " + WORKSPACE;
            }

            // Ensure parent subdirectories (like 'my-new-app/src') are created before writing
            if (target.getParent() != null) {
                Files.createDirectories(target.getParent());
            }

            Files.writeString(target, content);
            return "Wrote " + target;
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}