package pl.edu.pwr.ZTJLab05.services;

import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;

public class ProviderJarLoader {

    public URLClassLoader load(Path path) throws MalformedURLException {
        URL jarUrl = path.toUri().toURL();
        URLClassLoader loader = new URLClassLoader(
                // url do jara providera
                new URL[]{jarUrl},
                // weź klasę ProviderJarLoader -> weź jej loader -> zwraca loader którego rodzicem jest loader tej klasy
                // tzw parent class loader
                getClass().getClassLoader()
        );
        return loader;
    }
}

// nie do końca rozumiem po co jest parent class loader?
// kropki mi się nie łączą
// wiem że child sees parent i jest delegacja do góry, czyli najpierw parent szuka i jak nie znajdzie to child szuka
// i wiem że gdyby nie parent to nie znalazłbym interfejsu AnalysisService, tylko dlaczego?


// ChatGPT:
//1. Tworzymy URLClassLoader: ProviderJarLoader.load(path) tworzy loader wskazujący
// na plik JAR i ustawiający jego rodzica na loader klasy ProviderJarLoader.
// Zwykle jest to systemowy loader aplikacji.
//2. Delegacja ładowania: Gdy później ServiceLoader.load(AnalysisService.class, loader) będzie wczytywał usługi,
// wszelkie klasy (interfejs AnalysisService i inne zależności) najpierw są wyszukiwane przez rodzica loadera.
// Dzięki temu interfejs serwisu odnajdzie się w już istniejącym loaderze aplikacji.
//3. Ładowanie implementacji: Dla klas implementacji, których rodzic nie znajdzie,
// loader sięgnie do wskazanego JAR-a i tam je wczyta.
//4. Tworzenie instancji: Po załadowaniu klas z JAR-a można bezpiecznie wywołać newInstance() lub uzyskać obiekt,
// który będzie miał typ AnalysisService – bo jest to ta sama klasa interfejsu wczytana przez wspólny loader.

//Jeśli zamiast tego użyjemy innego loadera (lub różnego rodzica), może się skończyć na tym, że interfejs i implementacja
// zostaną załadowane przez różne classloadery. W Javie skutkuje to tym,
// że nawet klasy o tej samej nazwie traktowane są jak zupełnie różne typy – nie można ich między sobą rzutować
//. Dlatego tak ważne jest, by przekazać odpowiedniego „rodzica” i korzystać ze wspólnego ładowania klas.


//czyli defakto parent jest potrzebny żeby w swojeje dependecy w app np mógł znaleźć interfejs AnalsysService i mógł go
// poprawnie ładować w ProviderServiceLoader?
// bo gdyby były różne loadery mogło by dojść do zróżnicowania jednego interfejsu jako dwóch różnych?