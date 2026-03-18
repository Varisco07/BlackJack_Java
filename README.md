## Progetto Blackjack – Relazione
Questo progetto implementa un **gioco didattico di Blackjack** eseguibile da terminale. L'obiettivo è mostrare in modo semplice:
- come funzionano le regole del Blackjack,
- come gestire punteggi, Asso, banco e puntate,
- quali sono i rischi del gioco d'azzardo (messaggi educativi).

La struttura è suddivisa in pacchetti:
- `gioco`: logica principale del gioco (`Blackjack`, `RegoleGioco`).
- `giocatori`: modelli dei giocatori e delle statistiche (`Giocatore`, `GiocatoreUmano`, `Banco`).
- `modello`: modello delle carte e del mazzo (`Carta`, `MazzoCarte`).

---

## Struttura delle classi
```
Blackjack_Java
      ├───.idea
      ├───out
      │   └───production
      │       └───blackjack
      │           ├───giocatori
      │           ├───gioco
      │           └───modello
      └───src
          ├───giocatori
          ├───gioco
          └───modello
```

### Pacchetto `modello`

#### `Carta`

Rappresenta una singola carta da gioco.

- Attributi principali:
  - `String seme` – "Cuori", "Quadri", "Fiori", "Picche".
  - `String nome` – "Asso", "2", ..., "10", "Jack", "Queen", "King".
  - `int valore` – valore numerico (Asso = 11 inizialmente).

- Metodi importanti:
  - `getNome()`, `getSeme()`, `getValore()`: getter standard.
  - `boolean isAsso()`  
    Restituisce `true` se la carta è un Asso. Questo metodo è fondamentale per la gestione speciale del valore dell'Asso nel calcolo del punteggio.
  - `String toString()`  
    Restituisce una rappresentazione compatta, ad esempio:
    - `3♥` per il 3 di Cuori,
    - `K♣` per il Re di Fiori,
    usando i simboli Unicode `♥ ♦ ♣ ♠` al posto del testo del seme.

#### `MazzoCarte`

Rappresenta un mazzo di 52 carte standard.

- Responsabilità:
  - Creare il mazzo completo (`creaMazzo()`):
    - usa tre array (`semi`, `nomi`, `valori`) e due cicli annidati per generare tutte le combinazioni seme/valore.
  - Mescolare il mazzo (`mescola()`):
    - usa l'algoritmo di Fisher–Yates (scambi casuali di carte).
  - Pescare carte (`pescaCarta()`):
    - rimuove e restituisce la carta in cima (indice 0).
  - Ricreare e rimescolare il mazzo quando sta per finire (`ricreaMazzo()`).

Questa classe incapsula tutta la logica relativa al mazzo, lasciando il resto del codice pulito.

---

## Pacchetto `giocatori`

### `Giocatore`

Classe base per un giocatore generico (sia umano sia banco).

- Attributi:
  - `String nome`
  - `ArrayList<Carta> manoCarte`

- Metodi principali:
  - `void aggiungiCarta(Carta c)` – aggiunge una carta alla mano.
  - `void svuotaMano()` – pulisce la mano a inizio di ogni mano di gioco.
  - `int numeroCarte()` – numero di carte in mano.
  - `Carta getCarta(int indice)` – accesso diretto a una carta in mano.

#### Metodo critico: `int valoreMano()`

Questo è uno dei punti più delicati del progetto.

1. Somma tutti i valori delle carte (`getValore()`).
2. Conta quanti Assi ci sono usando `isAsso()`.
3. Se il totale supera 21 e ci sono uno o più Assi:
   - riduce il valore di ogni Asso da 11 a 1 (sottraendo 10 dal totale) finché:
     - il punteggio non scende a 21 o meno, oppure
     - non ci sono più Assi da "ridurre".

In questo modo si modella correttamente la regola del Blackjack in cui l'Asso può valere 11 o 1 a seconda della mano.

Altri metodi:
- `boolean haSballato()` – ritorna `true` se `valoreMano() > 21`.
- `boolean haBlackjack()` – ritorna `true` se:
  - la mano ha esattamente 2 carte
  - e il valore totale è 21 (Blackjack naturale).
- `void mostraMano()` – stampa tutte le carte in mano e il punteggio totale.

### `GiocatoreUmano`

Estende `Giocatore` aggiungendo:

- **Crediti**:
  - `int creditiAttuali`
  - `void aggiungiCrediti(int q)`
  - `void rimuoviCrediti(int q)`
  - `boolean puoPuntare(int puntata)` – controlla se la puntata è compatibile con i crediti.
  - `boolean haFinitoCrediti()` – controlla se i crediti sono esauriti.

- **Statistiche**:
  - conteggio mani vinte, perse, pareggiate;
  - totale crediti vinti/persi.
  - `void stampaStatistiche()` – stampa un riepilogo con numeri e percentuali.

La parte leggermente più tecnica è il calcolo delle percentuali di vittoria/sconfitta, evitando la divisione per zero quando il numero di mani giocate è 0.

### `Banco`

Estende `Giocatore` e modella il croupier.

- Comportamento:
  - `boolean devePescare()` – il banco pesca finché il suo punteggio è inferiore a 17 (regola standard del Blackjack).
  - `void mostraManoConCartaCoperta()` – mostra solo la prima carta, mentre le altre sono visualizzate come "[Carta coperta]" durante il turno del giocatore.

Questa classe incapsula la "strategia fissa" del banco, diversa da quella del giocatore umano.

---

## Pacchetto `gioco`

### `RegoleGioco`

Classe di utilità con metodi statici:

- `stampaRegole()` – spiega le regole del Blackjack all'inizio del gioco.
- `stampaDisclaimer()` – messaggio educazionale (rischi del gioco d'azzardo) prima di ogni mano.
- `stampaMessaggioFinale()` – messaggio conclusivo sui pericoli del gioco con soldi reali.

Non contiene logica di gioco, ma gestisce la parte "testuale" e didattica.

### `Blackjack`

È la classe principale che coordina:

- il mazzo (`MazzoCarte`),
- il giocatore umano (`GiocatoreUmano`),
- il banco (`Banco`),
- l'interazione con l'utente via `Scanner`.

#### Costruttore

Inizializza gli oggetti principali:

- `mazzo = new MazzoCarte();`
- `giocatore = new GiocatoreUmano(...);`
- `banco = new Banco();`
- `tastiera = new Scanner(System.in);`

#### `avviaGioco()`

Gestisce l'intero ciclo della partita:

1. Mostra il messaggio di benvenuto (`stampaBenvenuto()`).
2. Stampa le regole (`RegoleGioco.stampaRegole()`).
3. Chiede il nome del giocatore e ricrea l'oggetto `GiocatoreUmano` con quel nome.
4. Ciclo principale:
   - mostra il disclaimer educativo,
   - gioca una mano (`giocaUnaMano()`),
   - stampa le statistiche del giocatore,
   - chiede se vuole continuare (`chiediSeVuoleContinuare()`),
   - termina se non ci sono più crediti o se il giocatore decide di uscire.
5. Alla fine:
   - stampa le statistiche finali,
   - stampa il messaggio educativo finale sulle conseguenze del gioco d'azzardo.

#### Metodo critico: `giocaUnaMano()`

È il punto più complesso del progetto: gestisce una singola mano di Blackjack.

Passi principali:

1. **Controllo del mazzo**
   - Se le carte rimaste sono sotto una soglia (`SOGLIA_CARTE_MAZZO`), il mazzo viene ricreato e mescolato (`ricreaMazzo()`).

2. **Pulizia mani**
   - `giocatore.svuotaMano();`
   - `banco.svuotaMano();`

3. **Richiesta puntata**
   - `chiediPuntata()` legge l'input come stringa, controlla che contenga solo cifre, lo converte in `int` con `Integer.parseInt`, verifica che:
     - sia > 0
     - il giocatore abbia abbastanza crediti (`puoPuntare`).

4. **Distribuzione iniziale**
   - 2 carte al giocatore, 2 carte al banco:
     - vengono stampate con i simboli dei semi (es. `Q♦`).
     - sono presenti piccole pause (`aspetta(...)` con `Thread.sleep`) per permettere al giocatore di seguire ogni pescata.
   - La mano del giocatore è completamente visibile, mentre quella del banco è parzialmente coperta (`mostraManoConCartaCoperta()`).

5. **Controllo del Blackjack naturale**
   - Usa `haBlackjack()` per giocatore e banco.
   - Gestisce tre casi:
     - entrambi hanno Blackjack → pareggio;
     - solo il giocatore ha Blackjack → vittoria immediata con pagamento **3:2** (puntata + metà puntata);
     - solo il banco ha Blackjack → sconfitta immediata del giocatore.

6. **Turno del giocatore**

Il giocatore vede un menu:

- `1 - Pescare (Hit)`
- `2 - Stare (Stand)`
- `3 - Raddoppiare (Double)`

Le azioni sono:

- **Hit**:
  - pesca una carta, viene mostrata la nuova mano, con una breve pausa;
  - se sballa (> 21), il turno termina;
  - se arriva esattamente a 21, viene fermato automaticamente.

- **Stand**:
  - il giocatore si ferma con il punteggio attuale.

- **Double (funzione "double")**:
  - può essere usata solo se il giocatore ha esattamente 2 carte;
  - il sistema controlla se ha abbastanza crediti per raddoppiare la puntata;
  - la puntata viene raddoppiata;
  - il giocatore pesca **una sola** carta aggiuntiva;
  - la nuova mano viene mostrata e il turno del giocatore termina.

Nota importante: la variabile `puntata` viene aggiornata, e viene usata successivamente per calcolare vincite e perdite. In questo modo, raddoppiare la puntata con `double` raddoppia anche la vincita o la sconfitta.

7. **Giocatore sballato**
   - Se alla fine del turno il giocatore ha sballato:
     - si mostra la mano del banco,
     - si sottrae la puntata dai crediti,
     - si registra una sconfitta,
     - la mano termina.

8. **Turno del banco**

Se il giocatore non ha sballato:

- si mostra la mano completa del banco;
- finché `devePescare()` è vero (punteggio < 17):
  - il banco pesca una carta,
  - si mostra la mano,
  - è inserita una piccola pausa (`aspetta(1000)`) per simulare il "tempo di pensiero" del banco.

9. **Determinazione del vincitore**

Si confrontano i punteggi di giocatore e banco:

- Se il banco sballa → vince il giocatore, che guadagna l'importo della puntata.
- Se il giocatore ha un punteggio più alto → vince il giocatore (guadagna la puntata).
- Se il banco ha un punteggio più alto → il giocatore perde la puntata.
- Se i punteggi sono uguali → pareggio: la puntata viene restituita (nessuna variazione di crediti).

---

## Parti più difficili dal punto di vista logico

- **Gestione dell'Asso** in `valoreMano()`:
  - trattare l'Asso come 11 o 1 a seconda del totale è essenziale per avere un punteggio realistico.

- **Gestione del Blackjack naturale**:
  - distinguere tra 21 con due carte (Blackjack) e 21 con più carte,
  - applicare il pagamento speciale 3:2.

- **Implementazione della mossa Double**:
  - restrizione alle prime due carte,
  - controllo dei crediti disponibili,
  - raddoppio reale della puntata e quindi di vincita/perdita.

- **Logica del banco**:
  - applicazione corretta della regola "pescare fino a 17",
  - presentazione grafica con una carta coperta finché il turno del giocatore non è finito.

- **Gestione input e interfaccia testuale**:
  - validazione robusta dell'input numerico per la puntata,
  - uso di `Thread.sleep` (tramite `aspetta`) per rendere più leggibile la sequenza delle operazioni nel terminale,
  - visualizzazione compatta delle carte con i simboli dei semi.

Queste parti, combinate, permettono di simulare in modo fedele e leggibile una partita di Blackjack, mettendo in evidenza sia gli aspetti tecnici di programmazione (classi, ereditarietà, cicli, gestione errori) sia gli aspetti concettuali del gioco (regole, probabilità, gestione del rischio).

