package wolffbe.rou4u;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import static wolffbe.rou4u.game_roulette_table.b1;
import static wolffbe.rou4u.game_roulette_table.b2;
import static wolffbe.rou4u.game_roulette_table.xx;


public class game extends Activity {

    //Deklarierung der Buttons und Texfelder

    boolean richtigezahl;

    int betrag;
    int betrag1;
    int betrag2;
    int betrag3;
    int betrag4;
    int betrag5;
    int betrag6;
    int gesamtbetrag;
    //Beträge zur Berechnung der Gewinne von RED, Black, Passe, Manque, Pair, Impair
    //mehrere Variablen sind notwendig, da 2 der Kriterien auf einmal zutreffen können und der Übergabewert aus Betragbestimmen()
    //einer Variable zugeordnet werden muss um eine Überschreibung zu verhindern

    //Deklarierung der Variablen für den Einsatz und den Gewinns
    int einsatz; //berechnet sich aus b1 +b2 aus game_roulette_table
    int gewinne; //Gewinne, bei exakt getippter Zufallszahl

    //Deklarierung der Merkmale der Zufallszahl
    boolean zufallszahlrot;
    boolean zufallszahlgerade;
    boolean zufallszahlmanque;
    boolean zufallszahlschwarz;
    boolean zufallszahlpasse;
    boolean zufallszahlungerade;

    @Override


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Titelleiste und Statusleiste werden deaktiviert.
        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);

        //Layout wird auf Activity_game gesetzt
        setContentView(R.layout.activity_game);

        //Deklarierung des TextViews "game_textview_coins"
        TextView tv1 = (TextView) findViewById(R.id.game_textview_coins);

        //Anzahl der Coins werden aus m_u_v in die Variable xx importiert
        xx = Integer.parseInt(m_u_v.getCoins(getApplicationContext()));

        //im tv1 wird die aktuelle Anzahl der Coins angezeigt
        tv1.setText("Coins: " + xx);

        //Deklarierung des TextView game_textview_tips
        TextView Tips = (TextView) findViewById(R.id.game_textview_tips);
        //TextView Tips wird bei Start leer gesetzt
        Tips.setText("");

        //Deklarierung des TextView game_textview_einsatz
        TextView Einsatz = (TextView) findViewById(R.id.game_textview_einsatz);
        //TextView Einsatz wird bei Start leer gesetzt
        Einsatz.setText("");

        //Deklarierung des TextView game_textview_gewinn
        TextView Gewinn = (TextView) findViewById(R.id.game_textview_gewinn);
        //TextView Gewinn wird auf "Win :" gesetzt
        Gewinn.setText("Win :");

        //wenn input1 =true ist
        if (game_roulette_table.input1) {
            //zeigt das TextView Einsatz den Inhalt der String-Variable 'Input1' an
            Einsatz.setText(game_roulette_table.Input1);


            //wenn input2=true ist
        } else if (game_roulette_table.input2) {
            //zeigt das TextView Einsatz den Inhalt der String-Variable 'Input2' an
            Einsatz.setText(game_roulette_table.Input2);


            //andernfalls
        } else {
            //wird das TextView auf "Input: " gesetzt
            Einsatz.setText("Input: ");


        }
        //input1 wird wieder auf false gesetzt
        game_roulette_table.input1 = false;
        //input2 wird wieder auf false gesetzt
        game_roulette_table.input2 = false;


        //wenn die Variable tip2Zahlen true ist, also 2 Zahlen getippt wurden
        if (game_roulette_table.tip2Zahlen) {
            //zeigt das TextView Tips den Inhalt der String-Variable 'Tip2Zahle' an
            Tips.setText(game_roulette_table.Tip2Zahlen);

            //wenn die Variable tip1Zahlen true ist, also 1 Zahlen getippt wurden
        } else if (game_roulette_table.tip1Zahl) {
            //zeigt das TextView Tips den Inhalt der String-Variable 'Tip1Zahle' an
            Tips.setText(game_roulette_table.Tip1Zahl);

            //wenn die Variable tip0Zahlen true ist, also 0 Zahlen getippt wurden
        } else if (game_roulette_table.tip0Zahlen) {
            //zeigt das TextView Tips den Inhalt der String-Variable 'Tip0Zahle' an
            Tips.setText(game_roulette_table.Tip0Zahlen);
        }

        //die 3 boolschen Variablen werden auf false gesetzt
        game_roulette_table.tip0Zahlen = false;
        game_roulette_table.tip1Zahl = false;
        game_roulette_table.tip2Zahlen = false;


        //Button game_to_game_roulette_table wird deklariert
        final Button game_to_game_roulette_table = (Button) findViewById(R.id.game_button_set);
        game_to_game_roulette_table.setOnClickListener(new View.OnClickListener() {

            public void onClick(View view) {

                //Merkmale der getippten Zahl aus game_roulette_table werden alle auf false gestellt
                //so wird bei wiederholtem Setzen immer von einer Zahl ohne Merkmale ausgegangen
                game_roulette_table.red = false;
                game_roulette_table.schwarz = false;
                game_roulette_table.passe = false;
                game_roulette_table.manque = false;
                game_roulette_table.gerade = false;
                game_roulette_table.ungerade = false;


                //TV Einsatz wird deklariert
                TextView Einsatz = (TextView) findViewById(R.id.game_textview_einsatz);
                //Einsatz wird geleert
                Einsatz.setText("Input: ");

                //TextView Tips wird deklariert
                TextView Tips = (TextView) findViewById(R.id.game_textview_tips);
                //Ausgabefeld der geschätzten Zahlen wird geleert
                Tips.setText("");

                //Betragsvariablen b1 & b2 werden auf 0 gesetzt
                game_roulette_table.b1 = 0;
                game_roulette_table.b2 = 0;

                //zahl und zahl2 werden auf "100" gesetzt, um sie als Vergleichswerte zu nutzen --> wenn keine Initialisierung stattfindet
                //werden sie als 0 angenommen --> darf nicht sein da 0 tippbar ist
                game_roulette_table.zahl = "100";
                game_roulette_table.zahl2 = "100";

                //Coins werden in der m_u_v überschrieben
                m_u_v.setCoins(getApplicationContext(), Integer.toString(xx));

                //game_roulette_table wird geöffnet
                Intent act2 = new Intent(view.getContext(), game_roulette_table.class);
                startActivity(act2);
            }
        });

        //game to main button wird deklariert
        final Button game_to_main = (Button) findViewById(R.id.game_button_back);
        game_to_main.setOnClickListener(new View.OnClickListener() {

            public void onClick(View view) {
                //Betragsvariablen b1 & b2 werden auf 0 gesetzt
                game_roulette_table.b1 = 0;
                game_roulette_table.b2 = 0;
                //Zahlen werden erneut auf "100" gesetzt
                game_roulette_table.zahl = "100";
                game_roulette_table.zahl2 = "100";
                //input1 und input2 variable, sowie tip0Zahlen tip1Zahl tip2Zahlen werden auf false gesetzt
                game_roulette_table.input1 = false;
                game_roulette_table.input2 = false;
                game_roulette_table.tip0Zahlen = false;
                game_roulette_table.tip1Zahl = false;
                game_roulette_table.tip2Zahlen = false;
                //coins werden an m_u_v übertragen
                m_u_v.setCoins(getApplicationContext(), Integer.toString(xx));

                //main.class wird geöffnet
                Intent act2 = new Intent(view.getContext(), main.class);
                //Kehrt zur vorhandenen Activity "main" zurück, statt eine weitere Kopie zu öffnen;
                //sonst wächst der Back-Stack (samt Hintergrundbildern) mit jedem Wechsel weiter.
                act2.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(act2);
                finish();
            }
        });

//button spin_it wird deklariert
        final Button spin_it = (Button) findViewById(R.id.game_button_spin_it);
        spin_it.setOnClickListener(new View.OnClickListener() {

            public void onClick(View view) {

                //Anzahl der Roulettedrehungen wird importiert, um eins erhöht, und ins scoreboard exportiert
                int amountturns = Integer.valueOf(m_u_v.getAmountTurnsRoulette(getApplicationContext()));
                amountturns++;
                m_u_v.setAmountTurnsRoulette(getApplicationContext(), Integer.toString(amountturns));

                //Eine Zufallszahl von 0-24 wird ausgegeben
                int zufallszahl = (int) ((Math.random() * (0 - 24)) + 24);

                //Check ob Coinzahl - Einsatz >=0 ist
                if (xx - einsatz >= 0) {

                    //Check ob zahl noch auf dem Anfangsstring "100" steht
                    if (game_roulette_table.zahl.equals("100")) {

                        //dann wird ein Popup angezeigt "Please set your bet first"
                        Toast.makeText(game.this, "Please set your bet first!",
                                Toast.LENGTH_SHORT).show();
                        //Abbruchbedingung: wenn nichts gewählt wurde kann auch nicht gedreht werden

                        //andernfalls
                    } else {
                        //TextView Coins wird deklariert
                        TextView Coins = (TextView) findViewById(R.id.game_textview_coins);

                        //einsatz berechnet sich aus Integervariablen b1 & b2 aus game_roulette_table
                        einsatz = game_roulette_table.b1 + game_roulette_table.b2;

                        //TV Gewinn wird deklariert
                        TextView Gewinn = (TextView) findViewById(R.id.game_textview_gewinn);


                        {
                            //Gewinn und alle Variablen werden vorerst auf 0 bzw false gesetzt --> Ursprungswerte
                            Gewinn.setText("Win: ");
                            gewinne = 0;
                            gesamtbetrag = 0;
                            betrag = 0;
                            betrag1 = 0;
                            betrag2 = 0;
                            betrag3 = 0;
                            betrag4 = 0;
                            betrag5 = 0;
                            betrag6 = 0;
                            richtigezahl = false;
                            zufallszahlschwarz = false;
                            zufallszahlpasse = false;
                            zufallszahlungerade = false;
                            zufallszahlmanque = false;
                            zufallszahlrot = false;
                            zufallszahlgerade = false;

                            //wenn die Zahl ein rotes Roulettfeld besitzt (1,3,5,7,9,12.....)
                            if (zufallszahl == 1 || zufallszahl == 3 || zufallszahl == 5 || zufallszahl == 7 || zufallszahl == 9 || zufallszahl == 12 || zufallszahl == 14 ||
                                    zufallszahl == 16 || zufallszahl == 18 || zufallszahl == 19 || zufallszahl == 21 || zufallszahl == 23
                                    )
                            {
                                //wird das Merkmal auf rot geändert
                                zufallszahlrot = true;
                            } else if (zufallszahl == 0) {
                                //Zahl 0 ist weder rot noch schwarz
                                zufallszahlrot = false;
                                zufallszahlschwarz = false;
                            } else {
                                //andernfalls wird das Merkmal auf schwarz geändert
                                zufallszahlschwarz = true;
                            }

                            //Wenn die Zufallszahl eine von 1-12 ist
                            if (zufallszahl < 13 && zufallszahl > 0)
                            {
                                //wird das Merkmal auf Manque geändert
                                zufallszahlmanque = true;
                            } else if (zufallszahl == 0)
                            {   //Zahl 0 ist weder manque noch passe
                                zufallszahlmanque = false;
                                zufallszahlpasse = false;
                            } else
                            //für den Rest der Werte
                            {
                                //wird das Merkmal auf Passe geändert
                                zufallszahlpasse = true;
                            }

                            //wenn die Zahl durch 2 teilbar ist
                            if (zufallszahl % 2 == 0 && zufallszahl != 0)
                            {  //wird das Merkmal auf Gerade geändert
                                zufallszahlgerade = true;
                            } else if (zufallszahl == 0)
                            {//Zahl 0 ist weder gerade noch ungerade
                                zufallszahlgerade = false;
                                zufallszahlungerade = false;
                            } else
                            {   //andernfalls wird das Merkmal auf ungerade geändert
                                zufallszahlungerade = true;
                            }

                            //TV spin wird deklariert
                            TextView spin = (TextView) findViewById(R.id.game_textview_spin_it);
                            spin.setText(Integer.toString(zufallszahl));

                            //der Coinbestand "xx" wird um den Einsatz verringert
                            xx = xx - einsatz;

                            //und die neue Coinzahl wird angezeigt
                            Coins.setText("Coins: " + xx);

                            // wenn die generierte Zufallszahl der ersten geschätzten Zahl entspricht
                            if (zufallszahl == Integer.parseInt(game_roulette_table.zahl)) {
                                //wird der gewinn aus dem ersten Betrag errechnet
                                gewinne = game_roulette_table.b1 * 24;

                                //wenn die generierte Zufallszahl der zweiten geschätzten Zahl entspricht
                            } else if (zufallszahl == Integer.parseInt(game_roulette_table.zahl2)) {
                                //wird der gewinn aus dem zweiten Betrag erreichnet
                                gewinne = b2 * 24;
                            }

                            //wenn die Merkmale der Zufallsgerade, sowie das Merkmal der getippten Zahl "gerade" ist
                            if (zufallszahlgerade && game_roulette_table.gerade)
                            {
                                //BetragBestimmen wird mit dem Übergabewert Zahl aufgerufen.
                                //betrag wird an Variable betrag1 übergeben
                                //so kann Variable betrag in weiterer Abfrage nach Merkmalen neu belegt werden
                                BetragBestimmen(29);
                                betrag1 = betrag;

                                //wenn Zufallszahl und auf "ungerade" getippt wurde
                            } else if (zufallszahlungerade && game_roulette_table.ungerade)
                            {   //BetragBestimmen wird mit dem ÜBergabewert der Zahl aufgerufen.
                                //betrag wird an Variable betrag2 übergeben
                                //so kann Variable betrag in weiterer Abfrage nach Merkmalen neu belegt werden
                                BetragBestimmen(30);
                                betrag2 = betrag;

                            }
                            if (zufallszahlmanque && game_roulette_table.manque)
                            //wenn die Zufallszahl unter 13 liegt und auf Manque gesetzt wurde
                            {   //BetragBestimmen wird aufgerufen.
                                //betrag wird an Variable betrag3 übergeben
                                //so kann Variable betrag in weiterer Abfrage nach Merkmalen neu belegt werden
                                BetragBestimmen(28);
                                betrag3 = betrag;

                            } else if (zufallszahlpasse && game_roulette_table.passe) {
                                //BetragBestimmen wird aufgerufen.
                                //betrag wird an Variable betrag4 übergeben
                                //so kann Variable betrag in weiterer Abfrage nach Merkmalen neu belegt werden
                                BetragBestimmen(25);
                                betrag4 = betrag;
                            }
                            if (zufallszahlrot && game_roulette_table.red) {
                                //BetragBestimmen wird mit dem Übergabewert der Zahl aufgerufen.
                                //betrag wird an Variable betrag5 übergeben
                                //so kann Variable betrag in weiterer Abfrage nach Merkmalen neu belegt werden
                                BetragBestimmen(27);
                                betrag5 = betrag;
                            } else if (zufallszahlschwarz && game_roulette_table.schwarz) {
                                //BetragBestimmen wird mit dem Übergabwert der Zahl aufgerufen.
                                //betrag wird an Variable betrag6 übergeben
                                //so kann Variable betrag in weiterer Abfrage nach Merkmalen neu belegt werden
                                BetragBestimmen(26);
                                betrag6 = betrag;
                            }
                            //gesamtbetrag erreichnet sich aus der Summe aller Beträge *2
                            gesamtbetrag = (betrag1 + betrag2 + betrag3 + betrag4 + betrag5 + betrag6) * 2;

                            //TextView Gewinn zeit den Einsatz als Gewinn an
                            Gewinn.setText("Win : " + (gewinne + gesamtbetrag));

                            //Coinzahl wird der Einsatz wieder hinzugerechnet und um den Gewinn, in Höhe des Einsatzes erhöht
                            xx = xx + gewinne + gesamtbetrag;

                            //TextView Coins zeigt die aktuelle Coinzahl an
                            Coins.setText("Coins: " + xx);

                        }
                    }
                } else {
                    //wenn die Coinzahl - Einsatz < 0 wäre kommt eine Meldung dass das Guthaben nicht ausreicht
                    Toast.makeText(game.this, "Your amount of Coins is too low, please choose less Coins",
                            Toast.LENGTH_SHORT).show();
                }
                //
            }
        });
    }

    //Funktion Betragbestimmen mit Übergabewert ()
    public void BetragBestimmen(int x) {
        //Wenn die erste Zahl dem richtigen Tipp entspricht
        if (Integer.parseInt(game_roulette_table.zahl) == x)
        {   //wird Betrag 1 genommen
            betrag = game_roulette_table.b1;
        } else {
            //andernfalls wird Betrag 2 genommen
            betrag = b2;
        }


    }
}

//Quellen (erstmalige Verwendung):
//

