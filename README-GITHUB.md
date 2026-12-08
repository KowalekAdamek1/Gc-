# GenCash — GitHub build (Paper 1.21.11)

Ten projekt zawiera workflow GitHub Actions, który kompiluje plugin do pliku `.jar`.

## Jak wrzucić projekt na GitHub

1. Rozpakuj ZIP na komputerze.
2. Wejdź na https://github.com/new i utwórz nowe repozytorium (np. `GenCash`).
3. Ustaw repozytorium jako **Public** lub **Private** — obie opcje działają.
4. Wybierz **Add file → Upload files**.
5. Przeciągnij do repozytorium wszystkie pliki i foldery z rozpakowanego projektu, w tym ukryty folder `.github`.
6. Kliknij **Commit changes**.

Ważne: plik `build.yml` musi znaleźć się dokładnie w `.github/workflows/build.yml`.

## Jak pobrać JAR

1. Otwórz zakładkę **Actions** w repozytorium.
2. Wybierz workflow **Build GenCash JAR**.
3. Poczekaj, aż zadanie zakończy się zielonym znacznikiem.
4. Otwórz zakończone uruchomienie workflow.
5. Na dole strony, w sekcji **Artifacts**, pobierz `GenCash-Paper-1.21.11`.
6. Rozpakuj pobrany artifact ZIP — w środku będzie plugin `.jar`.
7. Wgraj JAR do folderu `plugins` serwera Paper 1.21.11 i uruchom serwer ponownie.

Workflow uruchamia się automatycznie po każdym pushu do `main`/`master`. Można go też uruchomić ręcznie przez **Actions → Build GenCash JAR → Run workflow**.

## Uwaga o obecnym stanie projektu

To jest wczesny fundament projektu: podstawowy portfel PLN/vPLN, zapis sald i komendy administracyjne. Nie jest to jeszcze kompletna rekonstrukcja paczki HexCode. Mapa, farmy i pozostałe mechaniki wymagają dalszej implementacji oraz materiałów źródłowych. Kompilacja w Actions jest właściwym testem, czy aktualny kod przechodzi build.
