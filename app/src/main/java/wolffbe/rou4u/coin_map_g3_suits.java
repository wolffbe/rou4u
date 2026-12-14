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
import android.widget.Toast;

//Die Klasse "coin_map_g3_suits" beinhaltet die Logik hinter der Activity "activity_coin_map_g3_suits.xml".

public class coin_map_g3_suits extends Activity {

    int i = 2;

    //Die Funktion "onCreate()" beschreibt das Verhalten der Klasse "coin_map_g3_suits" unmittelbar nach ihrem Aufruf.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Titelleiste und Statusleiste werden deaktiviert.

        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);

        //"setContentView()" verknüpft die Klasse "coin_map_g3_suits" mit der "activity_coin_map_g3_suits.xml".

        setContentView(R.layout.activity_coin_map_g3_suits);

        //Der Hintergrund wird abhängig vom Pokerstop eingestellt.

        RelativeLayout layout =(RelativeLayout)findViewById(R.id.g3_relative_layout);
        m_u_v.setPokerstopBackground(layout);

        //Toasts ermöglichen einfache Text-Pop-Ups auf dem Bildschirm.

        Toast.makeText(coin_map_g3_suits.this,"Three out of four options mean failure, so choose wisely!",
                Toast.LENGTH_SHORT).show();

        //Im Folgenden werden nun inital einige Parameter gesetzt. Dazu gehören:
        //das Kartenset, die Kartennumme und die Karte.

        final ImageView card = (ImageView)findViewById(R.id.g3_imageview_card);
        final TextView win = (TextView) findViewById(R.id.g3_textview_win);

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

        //Bach Betätigen des Buttons "diamonds" wird die erste Kartennummer in einer Variable gespeichert.
        //Anschließend wird eine neue Karte erzeugt und mit der alten Karte verglichen.
        //Ist die neue Karte Karo werden 500 Coins gutgeschrieben.
        //Ist dies nicht der Fall wird der Gewinn auf 0 gesetzt und die Buttons können nicht mehr geklickt werden.
        //Der Nutzer wird dann dazu aufgefordert, den Button "suits_to_main" zu klicken.
        //Klickt der Nutzer trotzdem auf den Button "diamonds" wird das Layout der Karte geändert.

        final Button diamonds  = (Button) findViewById(R.id.g3_button_diamonds);
        diamonds.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                if(m_u_v.getMinigameLock()==false){

                    m_u_v.cardAnimation(card);
                    m_u_v.setCardSet();
                    m_u_v.setCardNumber();
                    m_u_v.setCard(card);

                    if(m_u_v.getCardset().equals("Diamonds")){
                        Toast.makeText(coin_map_g3_suits.this,"WIN! +500.",
                                Toast.LENGTH_SHORT).show();
                        m_u_v.setSessionWin(500,getApplicationContext());
                        win.setText("WIN: " + m_u_v.getCachedCoins(getApplicationContext()));
                    }
                    else{
                        Toast.makeText(coin_map_g3_suits.this, "LOSE! Please click 'CASH AND BACK'.",
                                Toast.LENGTH_SHORT).show();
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
                    Toast.makeText(coin_map_g3_suits.this, "You've lost! Please click 'CASH AND BACK'.",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        //Bach Betätigen des Buttons "clubs" wird die erste Kartennummer in einer Variable gespeichert.
        //Anschließend wird eine neue Karte erzeugt und mit der alten Karte verglichen.
        //Ist die neue Karte Kreuz werden 500 Coins gutgeschrieben.
        //Ist dies nicht der Fall wird der Gewinn auf 0 gesetzt und die Buttons können nicht mehr geklickt werden.
        //Der Nutzer wird dann dazu aufgefordert, den Button "suits_to_main" zu klicken.
        //Klickt der Nutzer trotzdem auf den Button "diamonds" wird das Layout der Karte geändert.

        final Button clubs  = (Button) findViewById(R.id.g3_button_clubs);
        clubs.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                if(m_u_v.getMinigameLock()==false){

                    m_u_v.cardAnimation(card);
                    m_u_v.setCardSet();
                    m_u_v.setCardNumber();
                    m_u_v.setCard(card);

                    if(m_u_v.getCardset().equals("Clubs")){
                        Toast.makeText(coin_map_g3_suits.this,"WIN! +500.",
                                Toast.LENGTH_SHORT).show();
                        m_u_v.setSessionWin(500,getApplicationContext());
                        win.setText("WIN: " + m_u_v.getCachedCoins(getApplicationContext()));
                    }
                    else{
                        Toast.makeText(coin_map_g3_suits.this, "LOSE! Please click 'CASH AND BACK'.",
                                Toast.LENGTH_SHORT).show();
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
                    Toast.makeText(coin_map_g3_suits.this, "You've lost! Please click 'CASH AND BACK'.",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        //Bach Betätigen des Buttons "spades" wird die erste Kartennummer in einer Variable gespeichert.
        //Anschließend wird eine neue Karte erzeugt und mit der alten Karte verglichen.
        //Ist die neue Karte Pik werden 500 Coins gutgeschrieben.
        //Ist dies nicht der Fall wird der Gewinn auf 0 gesetzt und die Buttons können nicht mehr geklickt werden.
        //Der Nutzer wird dann dazu aufgefordert, den Button "suits_to_main" zu klicken.
        //Klickt der Nutzer trotzdem auf den Button "spades" wird das Layout der Karte geändert.

        final Button spades  = (Button) findViewById(R.id.g3_button_spades);
        spades.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                if(m_u_v.getMinigameLock()==false){

                    m_u_v.cardAnimation(card);
                    m_u_v.setCardSet();
                    m_u_v.setCardNumber();
                    m_u_v.setCard(card);

                    if(m_u_v.getCardset().equals("Spades")){
                        Toast.makeText(coin_map_g3_suits.this,"WIN! +500.",
                                Toast.LENGTH_SHORT).show();
                        m_u_v.setSessionWin(500,getApplicationContext());
                        win.setText("WIN: " + m_u_v.getCachedCoins(getApplicationContext()));
                    }
                    else{
                        Toast.makeText(coin_map_g3_suits.this, "LOSE! Please click 'CASH AND BACK'.",
                                Toast.LENGTH_SHORT).show();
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
                    Toast.makeText(coin_map_g3_suits.this, "You've lost! Please click 'CASH AND BACK'.",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        //Bach Betätigen des Buttons "hearts" wird die erste Kartennummer in einer Variable gespeichert.
        //Anschließend wird eine neue Karte erzeugt und mit der alten Karte verglichen.
        //Ist die neue Karte Herz werden 500 Coins gutgeschrieben.
        //Ist dies nicht der Fall wird der Gewinn auf 0 gesetzt und die Buttons können nicht mehr geklickt werden.
        //Der Nutzer wird dann dazu aufgefordert, den Button "suits_to_main" zu klicken.
        //Klickt der Nutzer trotzdem auf den Button "spades" wird das Layout der Karte geändert.

        final Button hearts  = (Button) findViewById(R.id.g3_button_hearts);
        hearts.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                if(m_u_v.getMinigameLock()==false){

                    m_u_v.cardAnimation(card);
                    m_u_v.setCardSet();
                    m_u_v.setCardNumber();
                    m_u_v.setCard(card);

                    if(m_u_v.getCardset().equals("Hearts")){
                        Toast.makeText(coin_map_g3_suits.this,"WIN! +500.",
                                Toast.LENGTH_SHORT).show();
                        m_u_v.setSessionWin(500,getApplicationContext());
                        win.setText("WIN: " + m_u_v.getCachedCoins(getApplicationContext()));
                    }
                    else{
                        Toast.makeText(coin_map_g3_suits.this, "LOSE! Please click 'CASH AND BACK'.",
                                Toast.LENGTH_SHORT).show();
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
                    Toast.makeText(coin_map_g3_suits.this, "You've lost! Please click 'CASH AND BACK'.",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        //Nach Betätigen des Buttons "suits_to_main" wird der Gewinn mit dem Highscore verglichen und ggf. überschrieben.
        //Weiterhin wird die Sperre der Coin Map aktiviert und der Gewinn des Minigames gutgeschrieben.
        //Abschließend wird die Klasse "main.class" geöffnet und ein Toast ausgegeben.

        final Button suits_to_main  = (Button) findViewById(R.id.g3_button_cash_and_back);
        suits_to_main.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {

                if(Integer.parseInt(m_u_v.getCachedCoins(getApplicationContext()))/500>Integer.parseInt(m_u_v.getHighestAmountCorrectSuits(getApplicationContext()))){
                    m_u_v.setHighestAmountCorrectSuits(getApplicationContext(),Integer.toString(Integer.parseInt(m_u_v.getCachedCoins(getApplicationContext()))/500));
                }

                m_u_v.setLock(getApplicationContext());
                m_u_v.setWinFinal(getApplicationContext());

                Intent act2 = new Intent(view.getContext(), main.class);
                //Kehrt zur vorhandenen Activity "main" zurück, statt eine weitere Kopie zu öffnen;
                //sonst wächst der Back-Stack (samt Hintergrundbildern) mit jedem Wechsel weiter.
                act2.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(act2);
                Toast.makeText(coin_map_g3_suits.this,"Coin Map locked!",
                        Toast.LENGTH_SHORT).show();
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
