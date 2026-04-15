# 🌤️ Weather App Java

Una semplice applicazione console in Java che utilizza l'API di Open-Meteo per recuperare e visualizzare le previsioni meteo per una o più città.

---

## 🚀 Funzionalità

* Inserimento di una o più città
* Previsioni meteo per 3–5 giorni
* Visualizzazione di:

  * 🌡️ Temperature minime e massime
  * 🌧️ Precipitazioni
  * 💧 Umidità
  * 🌬️ Velocità del vento
* Output formattato in tabella (CLI)

---

## 🛠️ Tecnologie utilizzate

* Java (versione 11+)
* API Open-Meteo
* Gson (per parsing JSON)
* VS Code

---

## 📁 Struttura del progetto

```
weather-app/
├── lib/
│   └── gson-2.10.1.jar
├── src/
│   └── weatherapp/
│       ├── Main.java
│       ├── WeatherService.java
│       ├── WeatherData.java
│       └── WeatherServiceTest.java
├── out/
└── .vscode/
    └── settings.json
```

---

## ⚙️ Setup

### 1. Clona o scarica il progetto

### 2. Scarica Gson

Scarica il file:

```
gson-2.10.1.jar
```

e inseriscilo nella cartella:

```
lib/
```

---

## ▶️ Compilazione

Da terminale (nella root del progetto):

### Windows:

```
javac -cp "lib/gson-2.10.1.jar" -d out src/weatherapp/*.java
```

### Mac/Linux:

```
javac -cp "lib/gson-2.10.1.jar" -d out src/weatherapp/*.java
```

---

## ▶️ Esecuzione

### Windows:

```
java -cp "out;lib/gson-2.10.1.jar" weatherapp.Main
```

### Mac/Linux:

```
java -cp "out:lib/gson-2.10.1.jar" weatherapp.Main
```

---

## 🧪 Esecuzione test

```
java -cp "out;lib/gson-2.10.1.jar" weatherapp.WeatherServiceTest
```

---

## 🧾 Esempio utilizzo

Input:

```
Milano, Roma
```

Output:

```
=== METEO ===

Data        Temp (Min/Max)     Pioggia
2026-04-15  10.2 / 18.5°C      2.3 mm
2026-04-16  9.8 / 17.9°C       0.0 mm

💧 Umidità: 65 %
🌬️ Vento: 12.5 km/h
```

---
## 🔐 Sicurezza ed Etica

### 🛡️ Programmazione sicura

Durante lo sviluppo dell'app sono state considerate alcune buone pratiche di sicurezza:

* **Gestione degli errori**

  * Le eccezioni vengono catturate per evitare crash dell'applicazione
  * I messaggi di errore non espongono informazioni sensibili

* **Chiamate API sicure**

  * Utilizzo di `HttpClient` standard (Java 11+)
  * Possibile estensione: gestione timeout e retry controllati

* **Protezione da abuso API**

  * Considerazione dei limiti di richiesta (HTTP 429)
  * Possibile miglioramento: caching delle risposte

---

## ⚠️ Note

* L'app utilizza l'API gratuita di Open-Meteo
* Potrebbero verificarsi limiti di richieste (HTTP 429)
* È necessaria una connessione internet

---

## Etica e responsabilità
* L'app non raccoglie dati personali degli utenti
* Non memorizza informazioni sensibili
* I dati meteo sono pubblici e non critici

---

## 📄 Licenza

Progetto a scopo didattico
