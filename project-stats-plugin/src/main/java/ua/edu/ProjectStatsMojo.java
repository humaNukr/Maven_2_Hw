package ua.edu;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Mojo(name = "stats")
public class ProjectStatsMojo extends AbstractMojo {

    @Parameter(defaultValue = "${project.basedir}/src", readonly = true)
    private File sourceDir;

    @Parameter(defaultValue = "${project.build.directory}/stats.txt")
    private File outputFile;

    public void execute() throws MojoExecutionException {
        getLog().info("Collecting project stats from: " + sourceDir);

        AtomicInteger fileCount = new AtomicInteger();
        AtomicInteger lineCount = new AtomicInteger();
        AtomicInteger classCount = new AtomicInteger();
        AtomicInteger ifaceCount = new AtomicInteger();
        AtomicInteger todoCount = new AtomicInteger();

        try {
            List<Path> javaFiles = Files.walk(sourceDir.toPath())
                    .filter(p -> p.toString().endsWith(".java"))
                    .toList();

            for (Path file : javaFiles) {
                fileCount.incrementAndGet();
                List<String> lines = Files.readAllLines(file);
                lineCount.addAndGet(lines.size());

                for (String line : lines) {
                    String trimmed = line.trim();
                    if (trimmed.contains("TODO")) todoCount.incrementAndGet();
                    if (trimmed.contains("class ")) classCount.incrementAndGet();
                    if (trimmed.contains("interface ")) ifaceCount.incrementAndGet();
                }
            }

            outputFile.getParentFile().mkdirs();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
                writer.write("=== Project Stats ===");
                writer.newLine();
                writer.write("Java files:   " + fileCount);
                writer.newLine();
                writer.write("Total lines:  " + lineCount);
                writer.newLine();
                writer.write("Classes:      " + classCount);
                writer.newLine();
                writer.write("Interfaces:   " + ifaceCount);
                writer.newLine();
                writer.write("TODO count:   " + todoCount);
                writer.newLine();
            }

            getLog().info("Stats written to: " + outputFile);

        } catch (IOException e) {
            throw new MojoExecutionException("Failed to collect stats", e);
        }
    }
}