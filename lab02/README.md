# Lab02 – Przeglądarka danych osobowych z wykorzystaniem Weak References

## Cel zadania

Celem zadania jest stworzenie aplikacji umożliwiającej
przeglądanie sztucznie wygenerowanych danych osobowych zapisanych w plikach CSV.
Dane są przechowywane w strukturze katalogów odpowiadającej miesiącom rejestracji
w urzędach stanu cywilnego.

Aplikacja powinna umożliwiać nawigację po folderach i plikach, podgląd fragmentu
zawartości wybranego pliku oraz prezentację wyników przetwarzania danych.

Istotnym elementem projektu jest wykorzystanie **słabych referencji
(Weak References)** w celu ograniczenia konieczności ponownego wczytywania
i przetwarzania danych przy wielokrotnym przeglądaniu tych samych plików.

---

# Struktura danych

Pliki z danymi są przechowywane w katalogach 
odpowiadających miesiącom rejestracji.

Przykładowa struktura katalogów:

```
data/
 ├── 03.2023/
 │    ├── WRO_01.csv
 │    ├── WRO_02.csv
 │
 ├── 04.2023/
 │    ├── WRO_01.csv
 │    └── WRO_02.csv
```

Nazwy katalogów:

```
MM.RRRR
```

Nazwy plików:

```
IDENTYFIKATOR_URZĘDU_DZIEŃ.csv
```

Przykład:

```
WRO_01.csv
```

---

# Format danych w plikach

Każdy plik CSV zawiera dane w następującym formacie:

```
# imie1, imie2, ...; nazwisko; nazwisko rodowe; data urodzenia
Jan, Adam; Nowak; Nowak; 20-01-2009
Anna, ; Kowalska; 05-03-2010
...
```

Opis pól:

| Pole | Opis |
|-----|-----|
| imię / imiona | jedno lub więcej imion |
| nazwisko | aktualne nazwisko |
| nazwisko rodowe | nazwisko rodowe |
| data urodzenia | data w formacie DD-MM-RRRR |

---

# Interfejs aplikacji

Interfejs graficzny składa się z dwóch paneli.

## Panel nawigacji

Panel po lewej stronie umożliwia:

- przeglądanie katalogów z miesiącami
- wybór pliku z danymi


## Panel podglądu

Panel po prawej stronie wyświetla:

1. fragment zawartości wybranego pliku (np. pierwsze kilka linii)
2. wyniki przetwarzania danych

Przykładowe statystyki:

- najczęściej występujące imię
- najczęściej występujące nazwisko
- liczba rekordów w pliku

Dodatkowo aplikacja powinna wskazywać:

- czy dane zostały **załadowane z pliku**
- czy zostały **pobrane z pamięci (cache)**

---

# Wykorzystanie Weak References

Aplikacja wykorzystuje **WeakReference** do przechowywania
przetworzonych danych plików.

Mechanizm działania:

1. Po wybraniu pliku dane są wczytywane z dysku.
2. Dane są przetwarzane i zapisywane w strukturze cache.
3. Cache przechowuje dane jako `WeakReference`.

Przykładowy schemat:

```
Map<Path, WeakReference<FileData>>
```

Dzięki temu:

- jeśli pamięć JVM jest dostępna → dane pozostają w pamięci
- jeśli JVM potrzebuje pamięci → garbage collector może usunąć obiekty

W efekcie:

- ponowne otwarcie pliku może być szybkie (dane z pamięci)
- w przypadku braku pamięci dane zostaną ponownie wczytane z dysku

---

# Uruchamianie aplikacji z ograniczeniem pamięci

Aplikację należy uruchamiać z parametrami JVM ograniczającymi pamięć.

Przykład:

```
-Xms512m
-Xmx1024m
```

Znaczenie:

| parametr | znaczenie |
|--------|--------|
| -Xms | minimalna pamięć JVM |
| -Xmx | maksymalna pamięć JVM |

---

# Testowanie Garbage Collectora

Do testów można używać różnych algorytmów GC.

### Serial GC

```
-XX:+UseSerialGC
```

### Parallel GC

```
-XX:+UseParallelGC
```

### G1 GC

```
-XX:+UseG1GC
```

---

# Opcje związane z zarządzaniem pamięcią

Możliwe jest również sterowanie sposobem zwalniania pamięci:

```
-XX:+ShrinkHeapInSteps
```

lub

```
-XX:-ShrinkHeapInSteps
```

Opcje te wpływają na sposób zmniejszania sterty przez JVM.

---

# Wnioski

## -Xms32m -Xmx64m -XX:+UseG1GC

### obserwacje 

100% hit przy ponownym odczytaniu wszystkich plików w krótkim odstępnie czasu,  
po odczekaniu chwili wszystkie pliki oznaczone jako MISS

### wnioski
GB musi działać dynamicznie, obserwując i analizując reuse na bazie czasu ostatniego dostępu.



---