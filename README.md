Student Management System
Sistem za upravljanje studentima
Opis projekta
Student Management System je desktop aplikacija razvijena u programskom jeziku Java, uz korištenje Swing biblioteke za izradu grafičkog korisničkog interfejsa i MongoDB baze podataka za pohranjivanje informacija.

Cilj projekta je izrada sistema koji omogućava jednostavno i organizovano upravljanje studentima, njihovim ličnim podacima, godinom studija i akademskim ocjenama.

Aplikacija omogućava dodavanje, pregled, izmjenu i brisanje studenata, pretraživanje evidencije, upravljanje ocjenama po predmetima te izračunavanje prosječne ocjene.

Podaci se pohranjuju u MongoDB bazu podataka, čime se omogućava njihovo trajno čuvanje i ponovno učitavanje prilikom pokretanja aplikacije.
Funkcionalnosti programa
- Dodavanje novih studenata u evidenciju.
- Prikaz svih registrovanih studenata u tabelarnom prikazu.
- Izmjena postojećih podataka o studentima.
- Brisanje odabranih studenata uz potvrdu korisnika.
- Evidentiranje imena, prezimena i e-mail adrese studenta.
- Evidentiranje godine studija.
- Dodavanje i izmjena ocjena po predmetima.
- Izračunavanje prosječne ocjene studenta.
- Pretraživanje studenata prema imenu, prezimenu ili e-mail adresi.
- Prikaz osnovnih statističkih podataka na početnoj stranici.
- Povezivanje aplikacije s MongoDB bazom podataka.
- Trajno pohranjivanje i učitavanje podataka.
Korištene tehnologije
- Java 11 – glavni programski jezik korišten za razvoj aplikacije.
- Java Swing – korišten za izradu grafičkog korisničkog interfejsa.
- MongoDB – NoSQL baza podataka za pohranjivanje informacija o studentima.
- MongoDB Java Sync Driver 4.11.3 – omogućava povezivanje Java aplikacije s MongoDB bazom.
- IntelliJ IDEA – razvojno okruženje korišteno za izradu i testiranje programa.
Primijenjeni koncepti programiranja
U okviru projekta primijenjeni su sljedeći koncepti:
- Objektno orijentisano programiranje (OOP) – organizacija aplikacije kroz klase i objekte.
- Enkapsulacija – zaštita atributa klase i kontrolisan pristup podacima putem metoda.
- Kolekcije – korištenje Java kolekcija za organizaciju i obradu podataka.
- CRUD operacije – kreiranje, čitanje, izmjena i brisanje podataka.
- Model-Repository struktura – odvajanje modela podataka od logike za pristup bazi.
- Grafički korisnički interfejs (GUI) – izrada interaktivnog okruženja pomoću Java Swing biblioteke.
- Rad s bazom podataka – povezivanje, slanje upita i obrada podataka iz MongoDB baze.
- Obrada izuzetaka (Exception Handling) – prepoznavanje i obrada grešaka tokom rada aplikacije.
- Validacija podataka – provjera korisničkog unosa prije pohranjivanja podataka.
Struktura projekta
Student/

│
├── src/
│   ├── Main.java
│   │
│   ├── database/
│   │   └── DatabaseConnection.java
│   │
│   ├── models/
│   │   └── Student.java
│   │
│   ├── repository/
│   │   └── StudentRepository.java
│   │
│   └── gui/
│       └── MainFrame.java
│
├── lib/
│   ├── mongodb-driver-sync-4.11.3.jar
│   ├── mongodb-driver-core-4.11.3.jar
│   └── bson-4.11.3.jar
│
└── README.md
Konfiguracija baze podataka
Aplikacija koristi lokalnu MongoDB instancu.

Connection String: mongodb://localhost:27017

Naziv baze podataka: StudentManagementDB

Naziv kolekcije: students

Svaki dokument studenta sadrži sljedeće podatke:
- Jedinstveni identifikacijski broj.
- Ime.
- Prezime.
- E-mail adresu.
- Godinu studija.
- Ocjene iz predmeta.
Ocjene se pohranjuju u obliku parova predmet–ocjena, što omogućava evidentiranje više predmeta i pripadajućih ocjena za svakog studenta.
Pokretanje programa
1. Preuzeti ili klonirati repozitorij s GitHuba.
2. Instalirati JDK 11 ili noviju verziju.
3. Instalirati i pokrenuti MongoDB Community Server.
4. Otvoriti projekat u razvojnom okruženju IntelliJ IDEA.
5. Provjeriti da su MongoDB JAR biblioteke dodane u projektni classpath.
6. Pokrenuti datoteku Main.java.
Nakon pokretanja aplikacija uspostavlja vezu s MongoDB bazom podataka i prikazuje grafički korisnički interfejs.
Način rada aplikacije
Aplikacija omogućava korisniku upravljanje studentskom evidencijom kroz grafički interfejs.

Na početnoj stranici prikazuju se osnovne statističke informacije, dok se u sekciji za upravljanje studentima nalazi tabela sa registrovanim studentima.

Korisnik može dodavati nove studente, pregledati njihove podatke, mijenjati postojeće informacije i brisati odabrane zapise.

Prilikom dodavanja ili izmjene studenta moguće je evidentirati ocjene iz različitih predmeta. Podaci se nakon izvršene operacije pohranjuju u MongoDB bazu podataka, a prikaz tabele se osvježava kako bi prikazivao ažurno stanje evidencije.
Ograničenja programa
Projekat predstavlja desktop aplikaciju edukativnog karaktera namijenjenu demonstraciji rada s Java programskim jezikom, grafičkim korisničkim interfejsom i MongoDB bazom podataka.

Aplikacija koristi lokalnu MongoDB instancu i trenutno nije namijenjena istovremenom radu više korisnika putem mreže. Također ne sadrži sistem korisničkih naloga i naprednu kontrolu pristupa.

Student: Mirza Čičkušić
Broj indeksa> I-0430/26

Student računarstva i informatike
IPI Akademija Tuzla

Projekat iz programiranja u Javi – Sistem za upravljanje studentima.
