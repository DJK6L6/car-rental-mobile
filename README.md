# Car Rental Mobile App

Aplikacja mobilna na system Android umożliwiająca wyszukiwanie, rezerwowanie oraz wynajem samochodów.

Aplikacja pozwala użytkownikowi na przeglądanie dostępnych pojazdów, wyszukiwanie i filtrowanie samochodów, korzystanie z interaktywnej mapy oraz przeprowadzenie całego procesu wynajmu — od rezerwacji aż do zakończenia wynajmu.

## Funkcjonalności

### Rejestracja i logowanie

* Rejestracja nowego użytkownika
* Logowanie do aplikacji
* Uwierzytelnianie za pomocą tokenów JWT
* Obsługa błędnych danych logowania
* Zapisywanie danych sesji użytkownika

### Wyszukiwanie pojazdów

Użytkownik może wyszukiwać samochody na podstawie:

* marki
* modelu
* nazwy pojazdu

Aplikacja umożliwia również przeglądanie:

* wszystkich marek
* wszystkich dostępnych pojazdów
* pojazdów należących do wybranej marki

### Filtrowanie pojazdów

Aplikacja umożliwia filtrowanie dostępnych pojazdów według:

* typu pojazdu
* marki
* roku produkcji
* ceny wynajmu

### Mapa pojazdów

Aplikacja posiada interaktywną mapę pokazującą lokalizację dostępnych samochodów.

Użytkownik może:

* wyświetlić swoją lokalizację
* zobaczyć dostępne samochody na mapie
* wybrać konkretny pojazd
* wyświetlić informacje o pojeździe
* przejść do szczegółów wybranego samochodu

### Rezerwacja i wynajem

Proces wynajmu obejmuje:

1. Wybór samochodu.
2. Wyświetlenie szczegółów pojazdu.
3. Wybór sposobu płatności.
4. Potwierdzenie rezerwacji.
5. Tymczasową blokadę pojazdu.
6. Odblokowanie samochodu po znalezieniu się w jego pobliżu.
7. Rozpoczęcie aktywnego wynajmu.
8. Zakończenie wynajmu w wyznaczonym miejscu.

Po dokonaniu rezerwacji samochód zostaje zablokowany na 10 minut.

Odblokowanie pojazdu jest możliwe, gdy użytkownik znajduje się w odległości około 10 metrów od samochodu.

### Powiadomienia

Aplikacja posiada ekran powiadomień, na którym użytkownik może sprawdzić informacje dotyczące:

* rezerwacji
* potwierdzenia rezerwacji
* rozpoczęcia wynajmu
* zakończenia wynajmu

Powiadomienia są również przechowywane lokalnie na urządzeniu.

### Konto użytkownika

Ekran profilu umożliwia zarządzanie kontem oraz dostęp do:

* danych użytkownika
* ustawień
* usług
* pomocy i wsparcia

## Technologie

### Język i framework

* Kotlin
* Jetpack Compose
* Material Design 3

### Android

* AndroidX Lifecycle
* AndroidX Navigation
* Accompanist

### Dane lokalne

* Room — lokalna baza danych
* DataStore — przechowywanie preferencji i konfiguracji użytkownika

### Komunikacja z API

* Retrofit — komunikacja z REST API
* OkHttp — obsługa połączeń HTTP
* Gson Converter — konwersja danych JSON

### Lokalizacja i mapa

* Google Maps Compose
* Google Play Services Location

### Narzędzia

* Android Studio
* Gradle
* Git

## Architektura aplikacji

Aplikacja została zaprojektowana z podziałem na warstwy odpowiedzialne za interfejs użytkownika, logikę aplikacji, dane lokalne oraz komunikację z serwerem.

```text
┌─────────────────────────────┐
│        Jetpack Compose      │
│      User Interface         │
└──────────────┬──────────────┘
               │
┌──────────────▼──────────────┐
│       Application Logic     │
│       Navigation / State    │
└──────────────┬──────────────┘
               │
       ┌───────┴────────┐
       ▼                ▼
┌─────────────┐  ┌─────────────┐
│ Local Data  │  │  REST API   │
│ Room        │  │  Retrofit   │
│ DataStore   │  │  OkHttp     │
└─────────────┘  └─────────────┘
```

## Komunikacja z serwerem

Aplikacja komunikuje się z backendem poprzez REST API.

Do obsługi komunikacji wykorzystano Retrofit oraz OkHttp. Dane przesyłane pomiędzy aplikacją a serwerem są reprezentowane w formacie JSON.

Uwierzytelnianie użytkownika realizowane jest za pomocą tokenów JWT (JSON Web Token).

## Przechowywanie danych

Aplikacja wykorzystuje lokalne mechanizmy przechowywania danych.

Room odpowiada za przechowywanie danych wymagających lokalnej bazy danych, między innymi powiadomień.

DataStore wykorzystywany jest do przechowywania preferencji oraz konfiguracji użytkownika.

## Lokalizacja

Aplikacja wykorzystuje usługi lokalizacyjne urządzenia do określania pozycji użytkownika.

Funkcja ta jest wykorzystywana między innymi podczas:

* wyświetlania użytkownika na mapie
* prezentowania lokalizacji samochodów
* weryfikacji odległości od zarezerwowanego pojazdu
* odblokowania samochodu

## Główne ekrany

Aplikacja zawiera między innymi następujące ekrany:

* ekran startowy
* rejestracja
* logowanie
* ekran główny
* wyszukiwanie pojazdów
* lista wszystkich pojazdów
* lista marek
* filtrowanie pojazdów
* szczegóły pojazdu
* mapa
* powiadomienia
* profil użytkownika
* wybór płatności
* aktywny wynajem

## Cel projektu

Celem projektu było stworzenie funkcjonalnej aplikacji mobilnej umożliwiającej użytkownikowi szybkie i wygodne wynajmowanie samochodów.

Aplikacja integruje wyszukiwanie i filtrowanie pojazdów, mapę z lokalizacją samochodów, system rezerwacji, obsługę wynajmu, powiadomienia oraz zarządzanie kontem użytkownika.

## Status

**Completed**

Aplikacja mobilna została zaimplementowana wraz z obsługą logowania, wyszukiwania i filtrowania pojazdów, map, rezerwacji, wynajmu, powiadomień oraz profilu użytkownika.
