package wolffbe.rou4u;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class game_roulette_table extends Activity {

    //Deklarierung von Button confirm und den TextViews x & y, in welchen die Koordinaten des Touchevents gespeichert werden
    Button confirm;
    TextView x;
    TextView y;

    //String Felder werden deklariert --> notwendig zur Bestimmung von Red, Black, Pair, Impair, Manque, Passe
    String Feld1;
    String Feld2;

    //weitere notwendige Variablen werden deklariert, und die boolschen auf false gesetzt
    static String Input1;
    static String Input2;
    static String Tip0Zahlen = "Please choose a Field!";
    static String Tip1Zahl;
    static String Tip2Zahlen;
    static boolean input1 = false;
    static boolean input2 = false;
    static boolean tip0Zahlen = false;
    static boolean tip1Zahl = false;
    static boolean tip2Zahlen = false;

    //Wert X und Wert Y als Koordinaten werden deklariert
    double WertX;
    double WertY;
    //Stringvariablen zahl und zahl2 werden auf "100" gesetzt
    static String zahl = "100";
    static String zahl2 = "100";

    //Deklarierung der Variablen für die 2 unterschiedlichen Einsätze und des Gewinns
    static int b1;
    static int b2;

    //Festsetzung der Variablen für die Bildschirmauflösung
    int l;
    int z;

    //Festsetzung der Coinzahl
    static int xx = 0;

    //Deklarierung der Merkmale der getippten Zahlen
    static boolean red;
    static boolean schwarz;
    static boolean gerade;
    static boolean ungerade;
    static boolean manque;
    static boolean passe;

    public boolean onTouchEvent(MotionEvent event) {
        //Textfeld X wird deklariert
        x = (TextView) findViewById(R.id.game_roulette_table_textview_x);
        // notwendiges Textfeld X ausblenden
        x.setVisibility(View.GONE);

        //Textfeld Y wird deklariert
        y = (TextView) findViewById(R.id.game_roulette_table_textview_y);
        //notwendiges TextFeld y ausblenden
        y.setVisibility(View.GONE);

        //x und y werden mit den jeweiligen Koordinaten befüllt
        x.setText(Float.toString(event.getX()));
        y.setText(Float.toString(event.getY()));
        return super.onTouchEvent(event);
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Titelleiste und Statusleiste werden deaktiviert.

        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);

        //Layout wird auf game_roulette_table gesetzt
        setContentView(R.layout.activity_game_roulette_table);
        //Coinzahl wird aus m_u_v importiert
        xx = Integer.parseInt(m_u_v.getCoins(getApplicationContext()));

    }

    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        //z gibt die Breite des Displays in Pixeln an
        z = getResources().getDisplayMetrics().widthPixels;
        //l gibt die Höhe des Display in Pixeln an
        l = getResources().getDisplayMetrics().heightPixels;

    }

    public void confirm(View view) {

        try {
            //Versuch den normalen Ablauf zu gehen, andernfalls springe zu Catch-Zweig
            //WertX und WertY werden in den Datentyp Double konvertiert
            WertX = Double.parseDouble(x.getText().toString());
            WertY = Double.parseDouble(y.getText().toString());

            //wenn die Koordinaten den bestimmten prozentualen Koordinaten des Bildschirms entsprechen
            if (WertX > (0.01944 * z) && WertX < (0.1944 * z) && WertY > (0.1289 * l) && WertY < (0.3984 * l)) {
                //zahlausgeben("Zahl", "Feld"); wird aufgerufen
                zahlausgeben("25", "Passe");
                //Eigenschaft der getippten Zahl anpassen
                passe = true;
//Feld Passe
                //wenn die Koordinaten den bestimmten prozentualen Koordinaten des Bildschirms entsprechen
            } else if (WertX > (0.01944 * z) && WertX < (0.1944 * z) && WertY > (0.6641 * l) && WertY < (0.8789 * l)) {
                //zahlausgeben("Zahl", "Feld"); wird aufgerufen
                zahlausgeben("26", "Black");
                //Eigenschaft der getippten Zahl anpassen
                schwarz = true;
//Feld Black
                //wenn die Koordinaten den bestimmten prozentualen Koordinaten des Bildschirms entsprechen
            } else if ((WertX > (0.7986 * z) && WertX < (0.9375 * z) && WertY > (0.6641 * l) && WertY < (0.8789 * l))) {
                //zahlausgeben("Zahl", "Feld"); wird aufgerufen
                zahlausgeben("27", "Red");
                //Eigenschaft der getippten Zahl anpassen
                red = true;
//Feld Red
                //wenn die Koordinaten den bestimmten prozentualen Koordinaten des Bildschirms entsprechen
            } else if ((WertX > (0.7986 * z) && WertX < (0.9375 * z) && WertY > (0.1289 * l) && WertY < (0.3984 * l))) {
                //zahlausgeben("Zahl", "Feld"); wird aufgerufen
                zahlausgeben("28", "Manque");
                //Eigenschaft der getippten Zahl anpassen
                manque = true;
//Feld Manque
            } else if ((WertX > (0.01944 * z) && WertX < (0.1944 * z) && WertY > (0.3984 * l) && WertY < (0.6641 * l))) {
                //zahlausgeben("Zahl", "Feld"); wird aufgerufen
                zahlausgeben("29", "Pair");
                //Eigenschaft der getippten Zahl anpassen
                gerade = true;
//Feld gerade
            } else if ((WertX > (0.7986 * z) && WertX < (0.9375 * z) && WertY > (0.3984 * l) && WertY < (0.6641 * l))) {
                //zahlausgeben("Zahl", "Feld"); wird aufgerufen
                zahlausgeben("30", "Impair");
                //Eigenschaft der getippten Zahl anpassen
                ungerade = true;
//Feld ungerade
            } else if ((WertX > (0.19444 * z) && WertX < (0.764 * z) && WertY > (0.043 * l) && WertY < (0.1289 * l)))
            {   //zahlausgeben("Zahl", "Feld"); wird aufgerufen
                zahlausgeben("0", "0");
//Feld 0

            } else if (WertX > (0.19444 * z) && WertX < (0.4027 * z) && WertY > (0.1289 * l) && WertY < (0.207 * l)) {
                zahlausgeben("1", "1");
// Feld 1
            } else if ((WertX > (0.4027 * z) && WertX < (0.5903 * z) && WertY > (0.1289 * l) && WertY < (0.207 * l))) {
                zahlausgeben("2", "2");
//2

            } else if ((WertX > (0.5903 * z) && WertX < (0.764 * z) && WertY > (0.1289 * l) && WertY < (0.207 * l))) {
                zahlausgeben("3", "3");
//3

            } else if ((WertX > (0.19444 * z) && WertX < (0.4027 * z) && WertY > (0.207 * l) && WertY < (0.3164 * l))) {
                zahlausgeben("4", "4");
//4

            } else if ((WertX > (0.4027 * z) && WertX < (0.5903 * z) && WertY > (0.207 * l) && WertY < (0.3164 * l))) {
                zahlausgeben("5", "5");
//5

            } else if ((WertX > (0.5903 * z) && WertX < (0.764 * z) && WertY > (0.207 * l) && WertY < (0.3164 * l))) {
                zahlausgeben("6", "6");
//6
            } else if ((WertX > (0.19444 * z) && WertX < (0.4027 * z) && WertY > (0.3164 * l) && WertY < (0.3984 * l))) {
                zahlausgeben("7", "7");
//7
            } else if ((WertX > (0.4027 * z) && WertX < (0.5903 * z) && WertY > (0.3164 * l) && WertY < (0.3984 * l))) {
                zahlausgeben("8", "8");
//8
            } else if ((WertX > (0.5903 * z) && WertX < (0.764 * z) && WertY > (0.3164 * l) && WertY < (0.3984 * l))) {
                zahlausgeben("9", "9");
//9
            } else if ((WertX > (0.19444 * z) && WertX < (0.4027 * z) && WertY > (0.3984 * l) && WertY < (0.4922 * l))) {
                zahlausgeben("10", "10");
//10
            } else if ((WertX > (0.4027 * z) && WertX < (0.5903 * z) && WertY > (0.3984 * l) && WertY < (0.4922 * l))) {
                zahlausgeben("11", "11");
//11
            } else if ((WertX > (0.5903 * z) && WertX < (0.764 * z) && WertY > (0.3984 * l) && WertY < (0.4922 * l))) {
                zahlausgeben("12", "12");
//12
            } else if ((WertX > (0.19444 * z) && WertX < (0.4027 * z) && WertY > (0.4922 * l) && WertY < (0.5938 * l))) {
                zahlausgeben("13", "13");
//13
            } else if (WertX > (0.4027 * z) && WertX < (0.5903 * z) && WertY > (0.4922 * l) && WertY < (0.5938 * l)) {
                zahlausgeben("14", "14");
//14

            } else if (WertX > (0.5903 * z) && WertX < (0.764 * z) && WertY > (0.4922 * l) && WertY < (0.5938 * l)) {
                zahlausgeben("15", "15");
//15
            } else if (WertX > (0.19444 * z) && WertX < (0.4027 * z) && WertY > (0.5938 * l) && WertY < (0.6641 * l)) {
                zahlausgeben("16", "16");
//16
            } else if (WertX > (0.4027 * z) && WertX < (0.5903 * z) && WertY > (0.5938 * l) && WertY < (0.6641 * l)) {
                zahlausgeben("17", "17");
//17
            } else if (WertX > (0.5903 * z) && WertX < (0.764 * z) && WertY > (0.5938 * l) && WertY < (0.6641 * l)) {
                zahlausgeben("18", "18");

//18
            } else if (WertX > (0.19444 * z) && WertX < (0.4027 * z) && WertY > (0.6641 * l) && WertY < (0.7891 * l)) {
                zahlausgeben("19", "19");
//19
            } else if (WertX > (0.4027 * z) && WertX < (0.5903 * z) && WertY > (0.6641 * l) && WertY < (0.7891 * l)) {
                zahlausgeben("20", "20");
//20
            } else if (WertX > (0.5903 * z) && WertX < (0.764 * z) && WertY > (0.6641 * l) && WertY < (0.7891 * l)) {
                zahlausgeben("21", "21");
//21
            } else if (WertX > (0.19444 * z) && WertX < (0.4027 * z) && WertY > (0.7891 * l) && WertY < (0.8789 * l)) {
                zahlausgeben("22", "22");
//22
            } else if (WertX > (0.4027 * z) && WertX < (0.5903 * z) && WertY > (0.7891 * l) && WertY < (0.8789 * l)) {
                zahlausgeben("23", "23");
//23
            } else if ((WertX > (0.5903 * z) && WertX < (0.764 * z) && WertY > (0.7891 * l) && WertY < (0.8789 * l))) {
                zahlausgeben("24", "24");
//24

            }

            //Wenn der Einsatz größer ist als die Coinzahl
            if (b1 + b2 > xx
                    )
            {
//b1 und b2 werden dann auf 0 gesetzt
                b1 = 0;
                b2 = 0;

//und es kommt eine Ausgabe dass das Guthaben nicht ausreicht
                Toast.makeText(game_roulette_table.this, "Your amount of Coins is too low, please choose less Coins",
                        Toast.LENGTH_SHORT).show();

                //Classe Game wird geöffnet
                Intent act2 = new Intent(view.getContext(), game.class);
                //Kehrt zur vorhandenen Activity "game" zurück, statt eine weitere Kopie zu öffnen;
                //sonst wächst der Back-Stack (samt Hintergrundbildern) mit jedem Wechsel weiter.
                act2.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(act2);
                finish();
            }
        } catch (Exception e) {
            Toast.makeText(game_roulette_table.this, "Please first choose your amount, then the numbers",
                    Toast.LENGTH_SHORT).show();
            //Textausgabe bei Fehlermeldung oder Error
        }


    }

    public void zahlausgeben(String x, String y) {
        //wenn zahl="100"
        if (zahl.equals("100")) {
            //wird zahl auf übergebenen Wert x, und Feld1 auf übergebenen Wert y gesetzt
            zahl = x;
            Feld1 = y;
            //Feld beinhaltet auch Passe, MAnque.... so dass auch dies in der Ausgabe erscheint
            Toast.makeText(game_roulette_table.this, b1 + " Coins for " + Feld1,
                    Toast.LENGTH_SHORT).show();
            //Ausgabe in einem Textfeld, wenn nur eine Zahl angegeben wird: *Betrag* Coins auf y
            ;
        }
        //wenn zahl 2 =100 und zahl 1 dem Übergabewert ist (man kann nicht 2x auf die selbe Zahl setzen)
        else if (zahl2.equals("100") && !zahl.equals(x)) {
            //wird zahl2 auf übergebenen Wert x, und Feld2 auf übergebenen Wert y gesetzt
            zahl2 = x;
            Feld2 = y;
            Toast.makeText(game_roulette_table.this, b1 + " Coins for " + Feld1 + "\n" + b2 + " Coins for " + Feld2,
                    Toast.LENGTH_LONG).show();
            Toast.makeText(game_roulette_table.this, "You placed your amount on 2 Fields. Please visit the table to spin the weel now",
                    Toast.LENGTH_LONG).show();
            //Ausgabe in einem Textfeld, wenn 2 Zahlen angegeben werden in Form von *Betrag* Coins auf y
        } else {
            //andernfalls kommt eine Meldung dass 2 unterschiedliche Felder gewählt werden sollen
            Toast.makeText(game_roulette_table.this, "Please choose two individual fields!",
                    Toast.LENGTH_SHORT).show();
        }
        //nach erstem klicken auf den "confirm Field 1"-Button wird dieser in "confirm Field 2" umbenannt
        confirm = (Button) findViewById(R.id.game_roulette_table_button_confirm);
        confirm.setText("confirm Field 2");
    }


    public void betrag10(View view) {
        betragbutton(10);
        //Funktion betragbutton() wird mit Übergabewert 10 aufgerufen
    }

    public void betrag50(View view) {
        betragbutton(50);
        //Funktion betragbutton() wird mit Übergabewert 50 aufgerufen

    }

    public void betrag100(View view) {
        betragbutton(100);
        //Funktion betragbutton() wird mit Übergabewert 100 aufgerufen

    }

    public void betrag250(View view) {
        betragbutton(250);
        //Funktion betragbutton() wird mit Übergabewert 250 aufgerufen

    }

    public void betrag500(View view) {
        betragbutton(500);
    }


    public void betragbutton(int t) {
        if (zahl.equals("100")) {
            //Wenn die Zahl den Ursprungswert enthält, wird b1 erhöht --> es handelt sich um den ersten Tipp
            b1 = b1 + t;
        } else
        //wenn die Variable zahl schon abgeändert wurde, wird b2 erhöht --> es handelt sich um den zweiten Tipp
        {
            b2 = b2 + t;
        }
    }


    public void befuelleActivityGame(View view) {
        //alle boolschen Variablen werden auf false gesetzt
        input1 = false;
        input2 = false;
        tip0Zahlen = false;
        tip1Zahl = false;
        tip2Zahlen = false;
        //class wird geöffnet
        Intent act2 = new Intent(view.getContext(), game.class);
        //Kehrt zur vorhandenen Activity "game" zurück, statt eine weitere Kopie zu öffnen;
        //sonst wächst der Back-Stack (samt Hintergrundbildern) mit jedem Wechsel weiter.
        act2.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(act2);

        //wenn zahl != 100 und zahl2!= 100
        if (!zahl.equals("100") && !zahl2.equals("100")) {
            Input1 = "Input: " + Integer.toString(b1 + b2);
            input1 = true;
            //wird input auf true gesetzt und der Integer von b1+b2 in die Stringvariable 'Input1' gespeichert

            //wenn zahl !=100 und zahl2 =100
        } else if (!zahl.equals("100") && zahl2.equals("100")) {
            Input2 = "Input: " + Integer.toString(b1);
            input2 = true;
            //wird input2 auf true gesetzt und der Integer von b1in die Stringvariable 'Input2' gespeichert

        }

        //wenn beide Zahlen != 100 sind (beide getippt wurden)
        if (!zahl.equals("100") && !zahl2.equals("100"))
        {
            //tip2Zahlen wird auf true geändert
            tip2Zahlen = true;
            //In Tip2Zahlen werden beträge sowie Felder gespeichert
            Tip2Zahlen = "Tip 1: " + game_roulette_table.b1 + "\n" + " for " + Feld1 + "\n" + "\n" + "Tip 2: " + game_roulette_table.b2 + "\n" + " for " + Feld2;
        }

        else if (!zahl.equals("100"))
//wird nur eine Zahl getippt
        {
            tip1Zahl = true;
            Tip1Zahl = "Tip 1: " + game_roulette_table.b1 + " for " + Feld1;
            //so wird nur ein Tipp angezeigt
        } else if (zahl.equals("100") && zahl2.equals("100")) {
            tip0Zahlen = true;
        }


    }

    @Override
    public void onBackPressed() {

    }
}

//Quellen (erstmalige Verwendung):
//

