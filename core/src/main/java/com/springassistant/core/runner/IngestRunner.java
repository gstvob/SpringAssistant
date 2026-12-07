package com.springassistant.core.runner;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("ingest")
public class IngestRunner implements ApplicationRunner {

    private final VectorStore vectorStore;
    private final TokenTextSplitter splitter;

    public IngestRunner(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
        this.splitter = TokenTextSplitter.builder()
                                        .withChunkSize(500)
                                        .withMinChunkSizeChars(350)
                                        .withMinChunkLengthToEmbed(5)
                                        .withMaxNumChunks(10000)
                                        .withKeepSeparator(true)
                                        .build();
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        Path docsFolder = Path.of("../rag-docs/spring-ai/").toAbsolutePath().normalize();

        // find all .md files
        List<Path> files;
        try (var stream = Files.walk(docsFolder)) {
            files = stream.filter(p -> p.toString().endsWith(".md")).toList();
        }

        for (Path file : files) {
            // Removing \r to work within windows
            String content = Files.readString(file).replace("\r", "");
            String filename = docsFolder.relativize(file).toString();
            String source = filename;
            String title = filename;
            
            // strip front matter and extract metadata
            if (content.startsWith("---\n")) {
                int end = content.indexOf("\n---\n", 4);
                if (end > 0) {
                    String frontMatter = content.substring(4, end);
                    for (String line : frontMatter.split("\n")) {
                        if (line.startsWith("title:")) title = line.substring(6).strip().replaceAll("^\"|\"$", "");
                        if (line.startsWith("source:")) source = line.substring(7).strip();
                    }
                    content = content.substring(end + 5);
                }
            }
            Document doc = new Document(content, Map.of("source", source, "title", title));
            List<Document> chunks = splitter.apply(List.of(doc));
            vectorStore.add(chunks);
            System.out.println(file.getFileName() + " → " + chunks.size() + " chunks");
        }
    }
}
