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


@Mojo(name = "collect")
public class JavaCollectorMojo extends AbstractMojo {

    @Parameter(defaultValue = "${project.basedir}/src", readonly = true)
    private File sourceDir;

    @Parameter(defaultValue = "${project.build.directory}/all-sources.java")
    private File outputFile;

    public void execute() throws MojoExecutionException {
        getLog().info("Collecting Java sources from: " + sourceDir);
        try {
            outputFile.getParentFile().mkdirs();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
                Files.walk(sourceDir.toPath())
                        .filter(p -> p.toString().endsWith(".java"))
                        .forEach(p -> {
                            try {
                                writer.write("// ========== " + p.getFileName() + " ==========");
                                writer.newLine();
                                writer.write(Files.readString(p));
                                writer.newLine();
                            } catch (IOException e) {
                                getLog().warn("Could not read: " + p);
                            }
                        });
            }
            getLog().info("Done! Output: " + outputFile);
        } catch (IOException e) {
            throw new MojoExecutionException("Failed to collect sources", e);
        }
    }
}