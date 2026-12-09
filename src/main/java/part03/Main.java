package part03;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    private record Commit(String id, String parentId, String text) {}

    private static final Pattern COMMIT_HEADER =
            Pattern.compile("^Commit\\s+(\\S+)\\s+by\\s+.*\\(Parent:\\s*(\\S+)\\)");

    public static void main(String[] args) throws IOException {
        Path logFile = Path.of("pizza-commits.txt");
        String fileContents = Files.readString(logFile, StandardCharsets.UTF_8);

        List<Commit> commits = parseCommits(fileContents);

        Commit current = commits.stream()
                .filter(commit -> "None".equalsIgnoreCase(commit.parentId()))
                .findFirst()
                .orElse(null);

        boolean first = true;
        while (current != null) {
            if (!first) {
                System.out.println();
            }
            System.out.println(current.text());
            first = false;
            String currentId = current.id();
            current = commits.stream()
                    .filter(commit -> commit.parentId().equals(currentId))
                    .findFirst()
                    .orElse(null);
        }
    }

    private static List<Commit> parseCommits(String fileContents) {
        List<Commit> commits = new ArrayList<>();
        if (fileContents == null || fileContents.trim().isEmpty()) {
            return commits;
        }

        for (String block : fileContents.trim().split("\\R\\s*\\R")) {
            String text = block.strip();
            String header = text.lines().findFirst().orElse("");
            Matcher matcher = COMMIT_HEADER.matcher(header);
            if (matcher.matches()) {
                commits.add(new Commit(matcher.group(1), matcher.group(2), text));
            }
        }
        return commits;
    }
}
