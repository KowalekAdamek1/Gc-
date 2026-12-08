# GenCash Rebuild — Paper 1.21.11

**Status: alpha / fundament projektu, nie kompletna rekonstrukcja paczki HexCode.**

## Wymagania
- Java 21
- Paper 1.21.11
- Gradle 8.10+

## Budowanie
Uruchom w katalogu projektu:
```bash
gradle build
```
JAR znajdziesz w `build/libs/`.

## Aktualnie zaimplementowane
- nowy projekt Java/Paper od zera
- podstawowy portfel PLN + vPLN
- zapis sald w `plugins/GenCash/players.yml`
- `/portfel`
- `/gencash reload`
- `/gencash set <gracz> <pln|vpln> <kwota>`
- `/gencash add <gracz> <pln|vpln> <kwota>`

## Ważne ograniczenia
To jest działający szkielet ekonomii, a nie gotowa paczka 1:1. Nie zawiera jeszcze oryginalnej mapy, farm, NPC, sklepów, ulepszeń ani wszystkich mechanik z filmu. Do wiernej rekonstrukcji potrzebne są pliki paczki HexCode lub szczegółowe nagrania interfejsów i zachowań. Nie uruchamiano tu kompilacji, więc sprawdź build przed instalacją na serwerze.
