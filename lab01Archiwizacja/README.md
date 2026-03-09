# Lab01 – Archiwizacja i weryfikacja SHA-256 (Java Modules + jlink)

## Opis projektu

Aplikacja umożliwia:

- archiwizowanie wskazanych plików i katalogów w formacie ZIP,
- generowanie funkcji skrótu SHA-256 dla wskazanego pliku (w szczególności archiwum),
- weryfikowanie plików względem podanej lub zapisanej funkcji skrótu SHA-256.

Projekt wykorzystuje system modułów Java (JPMS, od JDK 9).  
Składa się z modułu bibliotecznego oraz modułu aplikacji.  
Minimalne środowisko uruchomieniowe zostało przygotowane przy użyciu `jlink`.

>Linkowanie aplikacji można wykonać za pomocą następującej komendy:  
>     `jlink --module-path "%JAVA_HOME%/jmods;mods" --add-modules archiveApp --output runtime`

>Aplikację można uruchomić z linii komend przy użyciu wygenerowanego runtime.  
>Komenda uruchamiająca runtime:
>    `runtime/bin/java --module-path mods --module archiveApp/pl.edu.pwr.archive.app.App`

---

## Funkcjonalności

### 1. Archiwizacja ZIP

- Obsługa pojedynczych plików
- Obsługa katalogów
- Wynikiem operacji jest plik `.zip`

---

### 2. Generowanie SHA-256

- Obliczanie skrótu dla dowolnego pliku
- Szczególne zastosowanie: archiwa ZIP
- Wynik zapisywany jako plik `.sha256`

---

Przykład:

- archiwum.zip
- archiwum.zip.sha256

---

### 3. Weryfikacja integralności

- Porównanie wyliczonego skrótu z podaną wartością
- Możliwość weryfikacji względem pliku `.sha256`
- Obsługa wielu plików
- Wynik:
  - `OK` – zgodność
  - `ERROR` – brak zgodności

---