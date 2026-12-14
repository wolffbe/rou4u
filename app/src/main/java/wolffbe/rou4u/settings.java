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

//Die Klasse "settings" beinhaltet die Logik hinter der Activity "activity_settings.xml".

public class settings extends Activity {

    //Die Funktion "onCreate()" beschreibt das Verhalten der Klasse "settings" unmittelbar nach ihrem Aufruf.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Titelleiste und Statusleiste werden deaktiviert.

        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);

        //"setContentView()" verknüpft die Klasse "settings" mit der "activity_settings.xml".

        setContentView(R.layout.activity_settings);

        //--------------------Buttons------------------------//

        //Nach Betätigen des Buttons "reset_all" werden alle Highscores und Kontostände
        //zurückgesetzt sowie entsprechende Toasts ausgegeben.

        final Button reset_all = (Button) findViewById(R.id.settings_button_resetall);
        reset_all.setOnClickListener(new View.OnClickListener() {
            int i = 2;

            @Override
            public void onClick(View view) {
                if (i == 1) {

                    m_u_v.setCoins(getApplicationContext(), "0");
                    m_u_v.setCachedCoins(getApplicationContext(), "0");
                    m_u_v.setAmountTurnsRoulette(getApplicationContext(), "0");
                    m_u_v.setHighestAmountCoinsOwned(getApplicationContext(), "0");
                    m_u_v.setHighestAmountCorrectHighLow(getApplicationContext(), "0");
                    m_u_v.setHighestAmountCorrectRedBlack(getApplicationContext(), "0");
                    m_u_v.setHighestAmountCorrectSuits(getApplicationContext(), "0");

                    Toast.makeText(settings.this, "Reset Status: Done!",
                            Toast.LENGTH_SHORT).show();
                }
                if (i == 2) {
                    Toast.makeText(settings.this, "WARNING: ALL HIGHSCORES WILL BE RESET!",
                            Toast.LENGTH_SHORT).show();
                    i--;
                }
            }
        });

        //(Cheat) Nach Betätigen des Textfelds "cheat" werden 100 Coins gutgeschrieben

        final TextView cheat = (TextView) findViewById(R.id.settings_textview_title);
        cheat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int coins = Integer.parseInt(m_u_v.getCoins(getApplicationContext()));
                coins = coins + 100;
                m_u_v.setCoins(getApplicationContext(), Integer.toString(coins));
            }
        });

        //Nach Betätigen des Buttons "settings_to_main" wird die Klasse "main"

        final Button settings_to_main = (Button) findViewById(R.id.settings_button_back);
        settings_to_main.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                Intent act2 = new Intent(view.getContext(), main.class);
                //Kehrt zur vorhandenen Activity "main" zurück, statt eine weitere Kopie zu öffnen;
                //sonst wächst der Back-Stack (samt Hintergrundbildern) mit jedem Wechsel weiter.
                act2.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(act2);
                finish();
            }
        });
    }
}

//Quellen (erstmalige Verwendung):
//https://developer.android.com/studio/run/index.html
