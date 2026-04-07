Aplikacja powinna:
- dynamicznie generować pytania na podstawie danych z API,
- umożliwiać użytkownikowi udzielanie odpowiedzi,
- weryfikować poprawność odpowiedzi poprzez zapytanie API,
- obsługiwać lokalizację (polski i angielski) przy użyciu ResourceBundle.

---

## Wymagania funkcjonalne

### Przykład (TransStatAPI)

Pytanie:

Ile statków [typ] wpłynęło do portu [port] w roku [rok]?


Parametry:
- typ statku (lista z API),
- port (lista z API),
- rok.

---

### Generowanie pytań

- Pytania muszą być dynamiczne (template + parametry).
- Parametry pobierane z API (np. ComboBox).
- Obsługiwane typy pytań:
    - otwarte (tekst),
    - zamknięte (lista wyboru).

---

### 3. Weryfikacja odpowiedzi

Po udzieleniu odpowiedzi aplikacja:
1. wysyła zapytanie do API,
2. porównuje wynik z odpowiedzią użytkownika,
3. wyświetla wynik:

Poprawna:

Tak, masz rację. Do portu Gdańsk wpłynęło 147 statków.


Niepoprawna:

Niepoprawna odpowiedź. Poprawna wartość to 147.


---

### 4. Obsługa lokalizacji

Aplikacja musi wspierać:
- język polski,
- język angielski.

#### Wymagania:
- użycie `ResourceBundle`,
- dwa warianty:
    - pliki `.properties`,
    - klasy (`ListResourceBundle`),
- możliwość zmiany języka w UI.

#### Przykład:

question.template=Ile statków {0} wpłynęło do portu {1}?
answer.correct=Tak, masz rację. Wynik to {0}.
answer.incorrect=Niepoprawna odpowiedź. Poprawna wartość to {0}.


---

### 5. Formatowanie i odmiana (ChoiceFormat)

Wymagane użycie:
- `MessageFormat`,
- `ChoiceFormat`.

#### Przykład:

0#statków|1#statek|2#statki|5#statków


---

## Wymagania techniczne

### GUI
- JavaFX,
- komponenty:
    - ComboBox (parametry),
    - TextField / ChoiceBox (odpowiedź),
    - Button (sprawdzenie),
    - Label (wynik).

---



### Przykładowe scenariusze pytań
#### TransStatAPI
Ile statków pasażerskich wpłynęło do portu Gdańsk w 2022?  
Który port miał największą liczbę statków?  
#### Star Wars API  
Kto wyreżyserował film „A New Hope”?  
Jaka jest planeta domowa danej rasy?  

Projekt obejmuje:

GUI (JavaFX),  
komunikację z API,  
internacjonalizację (i18n),  
dynamiczne generowanie treści,  
walidację odpowiedzi.  

Kluczowe elementy:

parametryzacja zapytań,  
separacja logiki od UI,  
poprawna obsługa lokalizacji.