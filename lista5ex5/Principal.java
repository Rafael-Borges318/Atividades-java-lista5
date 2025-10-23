package lista5ex5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        List<Midia> feed = new ArrayList<>();

        feed.add(new Video("Introdução ao Java", "Rafael Lima", "videos.com/java", 420));
        feed.add(new Podcast("Tecnologia em Debate", "Maria Souza", "podcast.com/tech", 1800));
        feed.add(new ArtigoNarrado("A História da IA", "João Pereira", "artigos.com/ia", 600));

        Collections.sort(feed, Comparator.comparing(Midia::duracao));

        System.out.println("feed");
        for (Midia midia : feed) {
            midia.reproduzir();
            System.out.println("Duração: " + midia.duracao() + " segundos");
        }
    }
}