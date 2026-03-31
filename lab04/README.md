# Aplikacja do dynamicznego ładowania i wykonywania zadań (Java Reflection, JDK 25)

## Opis zadania
Celem projektu było stworzenie aplikacji desktopowej w języku Java, wykorzystującej mechanizm refleksji (Java Reflection API) oraz własny ładowacz klas (`ClassLoader`), umożliwiającej dynamiczne ładowanie i wykonywanie zadań przez zewnętrzne klasy.

Aplikacja nie posiada w czasie kompilacji dostępu do klas wykonujących zadania — są one ładowane w czasie działania z wybranego katalogu.

---

## Główne funkcjonalności aplikacji

Aplikacja udostępnia graficzny interfejs użytkownika (GUI), który pozwala na:

### 1. Definiowanie zadania
- Zadanie jest reprezentowane jako ciąg znaków wprowadzany przez użytkownika.
- Format danych zależy od wybranego procesora.

### 2. Dynamiczne ładowanie klas
- Klasy implementujące interfejs `Processor` są ładowane z wybranego katalogu.
- Możliwe jest ładowanie wielu klas jednocześnie.
- Aplikacja umożliwia odświeżenie katalogu (np. po dodaniu nowych klas).

### 3. Wykonywanie zadań
- Użytkownik wybiera klasę (algorytm) oraz definiuje dane wejściowe.
- Aplikacja:
    - tworzy instancję klasy przez refleksję,
    - wywołuje odpowiednie metody,
    - monitoruje przebieg wykonania,
    - wyświetla wynik.

### 4. Wyładowywanie klas
- Umożliwia usunięcie wcześniej załadowanych klas z kontekstu aplikacji.

---

## Architektura rozwiązania

W projekcie wykorzystano:
- Java Reflection API (tworzenie instancji, wywoływanie metod)
- własny `ClassLoader`

