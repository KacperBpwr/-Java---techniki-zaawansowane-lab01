# Lab05 – SPI

## Opis projektu

Zaimplementowano aplikację z graficznym interfejsem użytkownika umożliwiającą przeprowadzanie analizy skupień na danych tabelarycznych. W trakcie realizacji wykorzystano wzorzec **SPI (Service Provider Interface)**, co pozwala na dynamiczne ładowanie implementacji algorytmów analizy po zbudowaniu aplikacji.

---

## Funkcjonalności

Aplikacja umożliwia:

* wyświetlanie i edycję danych tabelarycznych,
* wybór algorytmu analizy skupień,
* przetwarzanie danych,
* prezentację wyników (wyznaczonych skupień).

Każdy wiersz tabeli traktowany jest jako wektor cech podlegający grupowaniu.

---

## Algorytmy

Zaimplementowano co najmniej dwa algorytmy analizy skupień, np.:

* k-średnich (k-means),
* k-mediana (k-median).

Algorytmy te są dostarczane jako niezależne implementacje ładowane dynamicznie.

---

## Wzorzec SPI

Zastosowano wzorzec **Service Provider Interface**, który umożliwia:

* definiowanie interfejsu usług (np. algorytmu analizy),
* dostarczanie implementacji w zewnętrznych plikach `.jar`,
* dynamiczne ładowanie implementacji w czasie działania aplikacji.

Implementacje algorytmów umieszczane są w określonej ścieżce i wykrywane przez mechanizm `ServiceLoader`.

---

## Wykorzystane API

W projekcie wykorzystano klasy z biblioteki:

* `AnalysisException`
* `AnalysisService`
* `DataSet`

pochodzące z pakietu `ex.api` (biblioteka `serviceloader-example`).

---

## Wersje projektu

Zrealizowano dwie wersje aplikacji:

* standardową,
* modularną (z wykorzystaniem systemu modułów Javy).

---

