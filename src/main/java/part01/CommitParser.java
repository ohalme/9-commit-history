package part01;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CommitParser {

    // TEHDÄÄN METODI, JOKA PARSII KAIKEN GITHUB HISTORIAN TIEDOSTOSTA COMMIT
    // RECORDEIKIS
    // TAVOITTEENA OLISI LOPUKSI TEHDÄ SAMAT ASIAT MYÄS YKSINKERTAISEMMIN

    public static List<Commit> parseMany(String commitHistoria) {

        if (commitHistoria.isEmpty()) {
            return List.of();
        }

        String[] commits = commitHistoria.split("\n\n");

        // LISTA COMMITEISTÄ STREAMIN AVULLA

        return Stream.of(commits)
                .map(textCommit -> parseOne(textCommit))
                .toList();

    }

    public static Commit parseOne(String commitText) {
        String firstLine = commitText.lines().findFirst().get();
        String message = commitText.lines()
                .skip(1)
                .collect(Collectors.joining("\n"));

        String[] chunks = firstLine.split(" ");
        String id = chunks[1];
        String contributor = chunks[3];
        String parentId = chunks[5].replaceAll("[^a-zA-Z0-9]", "");

        return new Commit(id, contributor);
    }

}
