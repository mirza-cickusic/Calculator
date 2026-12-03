import javax.swing.*; // Uvozi Swing komponente koje koristimo za prozor, dugmad i tekstualna polja.
import java.awt.*; // Uvozi klase za raspored elemenata, boje, fontove i izgled prozora.
import java.text.DecimalFormat; // Omogućava formatiranje brojeva i uklanjanje nepotrebnih decimala.
import java.text.DecimalFormatSymbols; // Omogućava podešavanje decimalnog separatora.
import java.util.Locale; // Koristi se za određivanje načina formatiranja brojeva.

public class Calculator extends JFrame { // Klasa Calculator predstavlja glavni prozor kalkulatora.

    private JTextField ResultTextField; // Polje u kojem se prikazuje trenutni broj i rezultat.

    private double firstNumber = 0; // Čuva prvi broj koji korisnik unese za računanje.
    private String operator = ""; // Čuva odabranu matematičku operaciju.
    private boolean isNewOperation = true; // Označava da li se unosi novi broj ili nastavlja unos postojećeg.

    public Calculator() { // Konstruktor koji podešava izgled i funkcionalnosti kalkulatora.
        setTitle("Calculator"); // Postavlja naziv prozora.
        setSize(360, 520); // Postavlja širinu i visinu prozora.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Zatvara aplikaciju kada se zatvori prozor.
        setLocationRelativeTo(null); // Postavlja prozor na sredinu ekrana.
        setResizable(false); // Onemogućava promjenu veličine prozora.

        setLayout(new BorderLayout(12, 12)); // Postavlja raspored elemenata sa razmakom od 12 piksela.
        getContentPane().setBackground(new Color(23, 28, 39)); // Postavlja tamnu pozadinu prozora.

        ResultTextField = new JTextField("0"); // Kreira polje u kojem se na početku prikazuje nula.
        ResultTextField.setEditable(false); // Onemogućava ručno upisivanje teksta u polje.
        ResultTextField.setHorizontalAlignment(JTextField.RIGHT); // Poravnava prikaz brojeva na desnu stranu.
        ResultTextField.setFont(new Font("Arial", Font.BOLD, 36)); // Postavlja font i veličinu brojeva.
        ResultTextField.setForeground(Color.WHITE); // Postavlja bijelu boju teksta.
        ResultTextField.setBackground(new Color(23, 28, 39)); // Postavlja pozadinu polja u tamnu boju.
        ResultTextField.setBorder(BorderFactory.createEmptyBorder(20, 15, 15, 15)); // Dodaje unutrašnji razmak oko teksta.

        add(ResultTextField, BorderLayout.NORTH); // Dodaje polje za prikaz rezultata na vrh prozora.

        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 10, 10)); // Kreira panel sa pet redova i četiri kolone dugmadi.
        buttonPanel.setBackground(new Color(23, 28, 39)); // Postavlja tamnu pozadinu panela.
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15)); // Dodaje razmak oko panela sa dugmadima.

        String[] buttons = { // Niz sadrži tekst svih dugmadi koja se prikazuju na kalkulatoru.
                "AC", "±", "%", "/",
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "0", ",", "=", " "
        };

        for (String text : buttons) { // Prolazi kroz svaki tekst iz niza i kreira odgovarajuće dugme.
            JButton button = new JButton(text); // Kreira dugme sa tekstom iz trenutnog prolaza.

            button.setFont(new Font("Arial", Font.BOLD, 23)); // Postavlja font i veličinu teksta na dugmetu.
            button.setFocusPainted(false); // Uklanja okvir koji se pojavljuje kada dugme dobije fokus.
            button.setBorderPainted(false); // Uklanja okvir dugmeta.
            button.setOpaque(true); // Omogućava da se pozadina dugmeta prikaže.
            button.setForeground(Color.WHITE); // Postavlja bijelu boju teksta na dugmetu.
            button.setBackground(new Color(40, 49, 65)); // Postavlja osnovnu boju dugmadi.
            button.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Mijenja pokazivač miša u oblik ruke kada pređe preko dugmeta.

            if (text.equals("AC") || text.equals("±") || text.equals("%")) { // Provjerava da li je dugme jedna od posebnih matematičkih funkcija.
                button.setBackground(new Color(57, 67, 84)); // Postavlja posebnu boju za ova dugmad.
            }

            if (text.matches("[/*+=-]")) { // Provjerava da li je dugme neka od osnovnih matematičkih operacija.
                button.setBackground(new Color(217, 145, 54)); // Postavlja narandžastu boju za operacije.
            }

            if (text.equals(" ")) { // Provjerava da li je dugme prazno.
                button.setEnabled(false); // Onemogućava korištenje praznog dugmeta.
                button.setVisible(false); // Sakriva prazno dugme iz prikaza.
            }

            button.addActionListener(e -> handleButton(text)); // Poziva metodu handleButton kada korisnik klikne na dugme.
            buttonPanel.add(button); // Dodaje trenutno dugme na panel.
        }

        add(buttonPanel, BorderLayout.CENTER); // Dodaje panel sa dugmadima u sredinu prozora.
    }

    private void handleButton(String value) { // Metoda obrađuje klik na dugme i određuje šta treba uraditi.

        if (value.matches("[0-9]")) { // Provjerava da li je pritisnuta cifra od 0 do 9.
            if (isNewOperation || ResultTextField.getText().equals("0")) { // Provjerava da li počinje unos novog broja ili je trenutno prikazana nula.
                ResultTextField.setText(value); // Prikazuje pritisnutu cifru.
                isNewOperation = false; // Označava da je unos broja započeo.
            } else {
                ResultTextField.setText(ResultTextField.getText() + value); // Dodaje novu cifru na postojeći broj.
            }
        }

        else if (value.equals(",")) { // Provjerava da li je pritisnut zarez za unos decimalnog broja.
            if (isNewOperation) { // Provjerava da li se započinje unos novog decimalnog broja.
                ResultTextField.setText("0,"); // Postavlja početak decimalnog broja.
                isNewOperation = false; // Označava da je unos novog broja započeo.
            } else if (!ResultTextField.getText().contains(",")) { // Provjerava da li broj već sadrži decimalni zarez.
                ResultTextField.setText(ResultTextField.getText() + ","); // Dodaje decimalni zarez na kraj broja.
            }
        }

        else if (value.equals("AC")) { // Provjerava da li je pritisnuto dugme za brisanje.
            ResultTextField.setText("0"); // Vraća prikaz na nulu.
            firstNumber = 0; // Briše sačuvani prvi broj.
            operator = ""; // Briše odabranu matematičku operaciju.
            isNewOperation = true; // Omogućava unos novog broja.
        }

        else if (value.equals("±")) { // Provjerava da li je pritisnuto dugme za promjenu predznaka broja.
            double number = getCurrentNumber(); // Preuzima broj koji je trenutno prikazan.
            ResultTextField.setText(formatNumber(-number)); // Mijenja predznak broja i prikazuje ga u odgovarajućem formatu.
        }

        else if (value.equals("%")) { // Provjerava da li je pritisnuto dugme za procenat.
            double number = getCurrentNumber(); // Preuzima trenutno prikazani broj.
            ResultTextField.setText(formatNumber(number / 100)); // Dijeli broj sa 100 i prikazuje dobijeni rezultat.
            isNewOperation = true; // Označava da se nakon procenta može započeti novi unos.
        }

        else if (value.matches("[+\\-*/]")) { // Provjerava da li je pritisnuta operacija sabiranja, oduzimanja, množenja ili dijeljenja.
            firstNumber = getCurrentNumber(); // Čuva trenutno prikazani broj kao prvi broj za računanje.
            operator = value; // Čuva odabranu matematičku operaciju.
            isNewOperation = true; // Omogućava unos drugog broja.
        }

        else if (value.equals("=")) { // Provjerava da li je pritisnuto dugme za izračunavanje.
            calculateResult(); // Poziva metodu koja obavlja matematički proračun.
        }
    }

    private double getCurrentNumber() { // Metoda pretvara trenutno prikazani tekst u decimalni broj.
        return Double.parseDouble( // Pretvara tekst u broj tipa double.
                ResultTextField.getText().replace(",", ".") // Zamjenjuje decimalni zarez tačkom jer Java tako prepoznaje decimalne brojeve.
        );
    }

    private void calculateResult() { // Metoda izvršava odabranu matematičku operaciju.
        if (operator.isEmpty()) { // Provjerava da li je uopšte odabrana neka operacija.
            return; // Prekida metodu ako nema odabrane operacije.
        }

        double secondNumber = getCurrentNumber(); // Preuzima drugi broj koji je korisnik unio.
        double result; // Priprema promjenljivu u koju će se smjestiti rezultat računanja.

        switch (operator) { // Provjerava koja je matematička operacija odabrana.
            case "+": // Ako je odabrano sabiranje.
                result = firstNumber + secondNumber; // Sabira prvi i drugi broj.
                break; // Završava ovaj slučaj.
            case "-": // Ako je odabrano oduzimanje.
                result = firstNumber - secondNumber; // Oduzima drugi broj od prvog.
                break; // Završava ovaj slučaj.
            case "*": // Ako je odabrano množenje.
                result = firstNumber * secondNumber; // Množi prvi i drugi broj.
                break; // Završava ovaj slučaj.
            case "/": // Ako je odabrano dijeljenje.
                if (secondNumber == 0) { // Provjerava da li je drugi broj nula.
                    ResultTextField.setText("Greška"); // Prikazuje poruku o grešci jer dijeljenje nulom nije dozvoljeno.
                    operator = ""; // Briše prethodno odabranu operaciju.
                    isNewOperation = true; // Omogućava početak novog računanja.
                    return; // Prekida računanje zbog greške.
                }
                result = firstNumber / secondNumber; // Dijeli prvi broj sa drugim.
                break; // Završava ovaj slučaj.
            default: // Izvršava se ako nije prepoznata nijedna operacija.
                result = 0; // Postavlja rezultat na nulu.
        }

        ResultTextField.setText(formatNumber(result)); // Prikazuje rezultat u odgovarajućem formatu.
        firstNumber = result; // Čuva rezultat kao prvi broj za naredno računanje.
        operator = ""; // Briše odabranu operaciju nakon računanja.
        isNewOperation = true; // Omogućava unos novog broja.
    }

    private String formatNumber(double number) { // Metoda priprema broj za prikaz na ekranu kalkulatora.
        if (Double.isNaN(number) || Double.isInfinite(number)) { // Provjerava da li je rezultat nevažeći ili beskonačan.
            return "Greška"; // Vraća poruku o grešci ako broj nije moguće normalno prikazati.
        }

        DecimalFormatSymbols symbols = // Kreira postavke za način prikazivanja decimalnih brojeva.
                new DecimalFormatSymbols(Locale.US); // Koristi američke postavke kao osnovu za formatiranje.
        symbols.setDecimalSeparator(','); // Postavlja zarez kao decimalni separator.

        DecimalFormat format = new DecimalFormat("0.##########", symbols); // Određuje prikaz broja bez nepotrebnih nula na kraju.
        return format.format(number); // Vraća formatirani broj kao tekst.
    }

    public static void main(String[] args) { // Glavna metoda od koje počinje pokretanje programa.
        SwingUtilities.invokeLater(() -> { // Pokreće kreiranje prozora na odgovarajućoj Swing niti.
            Calculator calculator = new Calculator(); // Kreira novi objekat kalkulatora.
            calculator.setVisible(true); // Prikazuje prozor kalkulatora na ekranu.
        });
    }
}
