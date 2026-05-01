# Lab06 – System zarządzania kateringiem

## Opis projektu

Zaimplementowano aplikację wspierającą zarządzanie usługą
kateringu z wykorzystaniem relacyjnej bazy danych.
W projekcie zastosowano mapowanie ORM (JPA/Hibernate)
oraz wzorzec architektoniczny oparty na warstwach
**serwisów i repozytoriów**.

Do przechowywania danych wykorzystano lokalną 
bazę danych (**H2** ), niewymagającą
zewnętrznego serwera.

---

## Funkcjonalności

Aplikacja umożliwia:

* ręczną edycję danych,
* naliczanie należności,
* generowanie monitów o płatnościach (zapisywanych do logów),
* rejestrowanie wpłat i dostaw,
* wprowadzanie korekt,
* generowanie zestawień podsumowujących.

Dla celów testowych zaimplementowano mechanizm symulacji upływu czasu.

---
