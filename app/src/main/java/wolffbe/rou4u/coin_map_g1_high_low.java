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

//Die Klasse "coin_map_g1_high_low" beinhaltet die Logik hinter der Activity "activity_coin_map_g1_high_low.xml".

public class coin_map_g1_high_low extends Activity {

    int i = 2;

    //Die Funktion "onCreate()" beschreibt das Verhalten der Klasse "coin_map_g1_high_low" unmittelbar nach ihrem Aufruf.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Titelleiste und Statusleiste werden deaktiviert.

        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);

        //"setContentView()" verknüpft die Klasse "coin_map_g1_high_low" mit der "activity_coin_map_g1_high_low.xml".

        setContentView(R.layout.activity_coin_map_g1_high_low);
        //Der Hintergrund wird abhängig vom Pokerstop eingestellt.

        RelativeLayout layout = (RelativeLayout)findViewById(R.id.g1_relative_layout);
        m_u_v.setPokerstopBackground(layout);

        //Toasts ermöglichen einfache Text-Pop-Ups auf dem Bildschirm.

        Toast.makeText(coin_map_g1_high_low.this,"Higher or lower, there are only two options! Which one will it be?",
                Toast.LENGTH_SHORT).show();

        //Im Folgenden werden nun inital einige Parameter gesetzt. Dazu gehören:
        //das Kartenset, die Kartennumme und die Karte.

        final ImageView card = (ImageView)findViewById(R.id.g1_imageview_card);
        final TextView win = (TextView) findViewById(R.id.g1_textview_win_amount);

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

        //Bach Betätigen des Buttons "higher" wird die erste Kartennummer in einer Variable gespeichert.
        //Anschließend wird eine neue Karte erzeugt und mit der alten Karte verglichen.
        //Ist die neue Karte höher bzw. größer als die alte werden 100 Coins gutgeschrieben.
        //Ist dies nicht der Fall wird der Gewinn auf 0 gesetzt und die Buttons können nicht mehr geklickt werden.
        //Der Nutzer wird dann dazu aufgefordert, den Button "high_low_to_main" zu klicken.
        //Klickt der Nutzer trotzdem auf den Button "higher" wird das Layout der Karte geändert.

        final Button higher = (Button) findViewById(R.id.g1_button_higher);
        higher.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                if(m_u_v.getMinigameLock()==false){

                    int oldcardnumber = m_u_v.getCardnumber();

                    m_u_v.cardAnimation(card);
                    m_u_v.setCardSet();
                    m_u_v.setCardNumber();
                    m_u_v.setCard(card);

                    int newcardnumber = m_u_v.getCardnumber();

                    if(newcardnumber>=oldcardnumber){
                        Toast.makeText(coin_map_g1_high_low.this,"WIN! +100.",
                                Toast.LENGTH_SHORT).show();
                        m_u_v.setSessionWin(100,getApplicationContext());
                        win.setText("WIN: " + m_u_v.getCachedCoins(getApplicationContext()));
                    }
                    else{
                        Toast.makeText(coin_map_g1_high_low.this, "LOSE! Please click 'CASH AND BACK'.",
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
                    Toast.makeText(coin_map_g1_high_low.this, "You've lost! Please click 'CASH AND BACK'.",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        //Bach Betätigen des Buttons "lower" wird die erste Kartennummer in einer Variable gespeichert.
        //Anschließend wird eine neue Karte erzeugt und mit der alten Karte verglichen.
        //Ist die neue Karte niedriger bzw. kleiner als die alte werden 100 Coins gutgeschrieben.
        //Ist dies nicht der Fall wird der Gewinn auf 0 gesetzt und die Buttons können nicht mehr geklickt werden.
        //Der Nutzer wird dann dazu aufgefordert, den Button "high_low_to_main" zu klicken.
        //Klickt der Nutzer auf den Button "lower" wird das Layout der Karte geändert.

        final Button lower = (Button) findViewById(R.id.g1_button_lower);
        lower.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                if(m_u_v.getMinigameLock()==false){

                    int oldcardnumber = m_u_v.getCardnumber();

                    m_u_v.cardAnimation(card);
                    m_u_v.setCardSet();
                    m_u_v.setCardNumber();
                    m_u_v.setCard(card);

                    int newcardnumber = m_u_v.getCardnumber();

                    if(newcardnumber<=oldcardnumber){
                        Toast.makeText(coin_map_g1_high_low.this, "WIN! +100.",
                                Toast.LENGTH_SHORT).show();
                        m_u_v.setSessionWin(100, getApplicationContext());
                        win.setText("WIN: " + m_u_v.getCachedCoins(getApplicationContext()));
                    } else {
                        Toast.makeText(coin_map_g1_high_low.this, "LOSE! Please click 'CASH AND BACK'.",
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
                    Toast.makeText(coin_map_g1_high_low.this, "You've lost! Please click 'CASH AND BACK'.",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        //Nach Betätigen des Buttons "high_low_to_main" wird der Gewinn mit dem Highscore verglichen und ggf. überschrieben.
        //Weiterhin wird die Sperre der Coin Map aktiviert und der Gewinn des Minigames gutgeschrieben.
        //Abschließend wird die Klasse "main.class" geöffnet und ein Toast ausgegeben.

        final Button high_low_to_main = (Button) findViewById(R.id.g1_button_cash_and_back);
        high_low_to_main.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {

                if(Integer.parseInt(m_u_v.getCachedCoins(getApplicationContext()))/100>Integer.parseInt(m_u_v.getHighestAmountCorrectHighLow(getApplicationContext()))){
                    m_u_v.setHighestAmountCorrectHighLow(getApplicationContext(),Integer.toString(Integer.parseInt(m_u_v.getCachedCoins(getApplicationContext()))/100));
                }

                m_u_v.setLock(getApplicationContext());
                m_u_v.setWinFinal(getApplicationContext());

                Intent act2 = new Intent(view.getContext(), main.class);
                //Kehrt zur vorhandenen Activity "main" zurück, statt eine weitere Kopie zu öffnen;
                //sonst wächst der Back-Stack (samt Hintergrundbildern) mit jedem Wechsel weiter.
                act2.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(act2);
                Toast.makeText(coin_map_g1_high_low.this,"Coin Map locked!",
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
//https://android-coding.blogspot.de/2015/10/interactive-flip-imageview-using.html
//https://www.youtube.com/watch?v=UD3y1rFXcf4
//https://stackoverflow.com/questions/13452991/change-textview-text
