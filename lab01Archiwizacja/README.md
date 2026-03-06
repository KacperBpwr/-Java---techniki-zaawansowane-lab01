# Lab01 – Archiwizacja i weryfikacja SHA-256 (Java Modules + jlink)

## Opis projektu

Aplikacja umożliwia:

- archiwizowanie wskazanych plików i katalogów w formacie ZIP,
- generowanie funkcji skrótu SHA-256 dla wskazanego pliku (w szczególności archiwum),
- weryfikowanie plików względem podanej lub zapisanej funkcji skrótu SHA-256.

Projekt wykorzystuje system modułów Java (JPMS, od JDK 9).  
Składa się z modułu bibliotecznego oraz modułu aplikacji.  
Minimalne środowisko uruchomieniowe zostało przygotowane przy użyciu `jlink`.

Aplikację można uruchomić z linii komend przy użyciu wygenerowanego runtime (bez instalacji systemowego JDK).

---

## Funkcjonalności

### 1. Archiwizacja ZIP

- Obsługa pojedynczych plików
- Obsługa katalogów (rekurencyjnie)
- Możliwość archiwizacji wielu elementów do jednego archiwum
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

Przykładowa zawartość pliku `.sha256`:

- <hash_hex> archiwum.zip


---

### 3. Weryfikacja integralności

- Porównanie wyliczonego skrótu z podaną wartością
- Możliwość weryfikacji względem pliku `.sha256`
- Obsługa wielu plików
- Wynik:
    - `OK` – zgodność
    - `ERROR` – brak zgodności

---


