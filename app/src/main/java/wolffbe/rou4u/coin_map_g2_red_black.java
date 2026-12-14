package wolffbe.rou4u;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

//Die Klasse "coin_map_g2_red_black" beinhaltet die Logik hinter der Activity "activity_coin_map_g2_red_black.xml".

public class coin_map_g2_red_black extends Activity {

    int i = 2;

    //Die Funktion "onCreate()" beschreibt das Verhalten der Klasse "coin_map_g2_red_black" unmittelbar nach ihrem Aufruf.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Titelleiste und Statusleiste werden deaktiviert.

        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);

        //"setContentView()" verknüpft die Klasse "coin_map_g2_red_black" mit der "activity_coin_map_g2_red_black.xml".

        setContentView(R.layout.activity_coin_map_g2_red_black);

        //Der Hintergrund wird abhängig vom Pokerstop eingestellt.

        RelativeLayout layout =(RelativeLayout)findViewById(R.id.g2_relative_layout);
        m_u_v.setPokerstopBackground(layout);


        //Im Folgenden werden nun inital einige Parameter gesetzt. Dazu gehören:
        //das Kartenset, die Kartennumme und die Karte.

        final ImageView card = (ImageView)findViewById(R.id.g2_imageview_card);
        final TextView win = (TextView) findViewById(R.id.g2_textview_win_amount);

        m_u_v.setCardSet();
        m_u_v.setCardNumber();
        m_u_v.setCard(card);

        //Außerdem werden der Minigame-Gewinn auf 0 gesetzt und die Eingabesperre deaktiviert.

        m_u_v.setSessionWin(0);
        m_u_v.setSessionWin(0, getApplicationContext());
        m_u_v.setMinigameLock(false);
        m_u_v.setCachedCoins(getApplicationContext(), "0");
        win.setText("WIN: " + m_u_v.getCachedCoins(getApplicationContext()));

        //--------------------Buttons------------------------//

        //Bach Betätigen des Buttons "black" wird die erste Kartennummer in einer Variable gespeichert.
        //Anschließend wird eine neue Karte erzeugt und mit der alten Karte verglichen.
        //Ist die neue Karte schwarz werden 200 Coins gutgeschrieben.
        //Ist dies nicht der Fall wird der Gewinn auf 0 gesetzt und die Buttons können nicht mehr geklickt werden.
        //Der Nutzer wird dann dazu aufgefordert, den Button "red_black_to_main" zu klicken.
        //Klickt der Nutzer trotzdem auf den Button "black" wird das Layout der Karte geändert.

        final Button black = (Button) findViewById(R.id.g2_button_black);
        black.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                if(m_u_v.getMinigameLock()==false){

                    m_u_v.cardAnimation(card);
                    m_u_v.setCardSet();
                    m_u_v.setCardNumber();
                    m_u_v.setCard(card);

                    if(m_u_v.getCardset().equals("Spades")|| m_u_v.getCardset().equals("Clubs")){
                        m_u_v.setSessionWin(200,getApplicationContext());
                        win.setText("WIN: " + m_u_v.getCachedCoins(getApplicationContext()));
                    }
                    else{
                        m_u_v.setMinigameLock(true);
                        m_u_v.setSessionWin(0);
                        m_u_v.setSessionWin(0, getApplicationContext());
                        m_u_v.setCachedCoins(getApplicationContext(), "0");
                        win.setText("WIN: " + m_u_v.getCachedCoins(getApplicationContext()));
                    }
                }
                else{
                    if(i==2){
                        m_u_v.cardAnimation(card);
                        card.setImageResource(R.drawable.cards__back);
                        i--;
                    }
                }
            }
        });

        //Bach Betätigen des Buttons "red" wird die erste Kartennummer in einer Variable gespeichert.
        //Anschließend wird eine neue Karte erzeugt und mit der alten Karte verglichen.
        //Ist die neue Karte rot werden 200 Coins gutgeschrieben.
        //Ist dies nicht der Fall wird der Gewinn auf 0 gesetzt und die Buttons können nicht mehr geklickt werden.
        //Der Nutzer wird dann dazu aufgefordert, den Button "red_black_to_main" zu klicken.
        //Klickt der Nutzer trotzdem auf den Button "rot" wird das Layout der Karte geändert.

        final Button red = (Button) findViewById(R.id.g2_button_red);
        red.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                if(m_u_v.getMinigameLock()==false){

                    m_u_v.cardAnimation(card);
                    m_u_v.setCardSet();
                    m_u_v.setCardNumber();
                    m_u_v.setCard(card);

                    if (m_u_v.getCardset().equals("Hearts") || m_u_v.getCardset().equals("Diamonds")) {
                        m_u_v.setSessionWin(200, getApplicationContext());
                        win.setText("WIN: " + m_u_v.getCachedCoins(getApplicationContext()));

                    } else {
                        m_u_v.setMinigameLock(true);
                        m_u_v.setSessionWin(0);
                        m_u_v.setSessionWin(0, getApplicationContext());
                        m_u_v.setCachedCoins(getApplicationContext(), "0");
                        win.setText("WIN: " + m_u_v.getCachedCoins(getApplicationContext()));
                    }
                }
                else{
                    if(i==2){
                        m_u_v.cardAnimation(card);
                        card.setImageResource(R.drawable.cards__back);
                        i--;
                    }
                }
            }
        });

        //Nach Betätigen des Buttons "red_black_to_main" wird der Gewinn mit dem Highscore verglichen und ggf. überschrieben.
        //Weiterhin wird der Gewinn des Minigames gutgeschrieben.
        //Abschließend wird die Klasse "main.class" geöffnet.

        final Button red_black_to_main = (Button) findViewById(R.id.g2_button_cash_and_back);
        red_black_to_main.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {

                if(Integer.parseInt(m_u_v.getCachedCoins(getApplicationContext()))/200>Integer.parseInt(m_u_v.getHighestAmountCorrectRedBlack(getApplicationContext()))){
                    m_u_v.setHighestAmountCorrectRedBlack(getApplicationContext(),Integer.toString(Integer.parseInt(m_u_v.getCachedCoins(getApplicationContext()))/200));
                }

                m_u_v.setWinFinal(getApplicationContext());

                Intent act2 = new Intent(view.getContext(), main.class);
                //Kehrt zur vorhandenen Activity "main" zurück, statt eine weitere Kopie zu öffnen;
                //sonst wächst der Back-Stack (samt Hintergrundbildern) mit jedem Wechsel weiter.
                act2.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(act2);
                finish();
            }
        });
    }

    //Während der Laufzeit der App soll die native Zurück-Taste des Endgeräts nicht benutzt werden.
    //Sie wird zu diesem Zweck daher mittels "onBackPressed()" überschrieben.

    @Override
    public void onBackPressed() {

    }
}

//Quellen (erstmalige Verwendung):
//
