package wolffbe.rou4u;

import androidx.fragment.app.FragmentActivity;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.RelativeLayout;

//Die Klasse "coin_map_pokerstop" beinhaltet die Logik hinter der Activity "activity_coin_map_pokerstop.xml".

public class coin_map_pokerstop extends FragmentActivity {

    //Die Funktion "onCreate()" beschreibt das Verhalten der Klasse "coin_map_g3_suits" unmittelbar nach ihrem Aufruf.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Titelleiste und Statusleiste werden deaktiviert.

        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);

        //"setContentView()" verknüpft die Klasse "coin_map_pokerstop" mit der "activity_coin_map_pokerstop.xml".

        setContentView(R.layout.activity_coin_map_pokerstop);

        //Der Hintergrund wird abhängig vom Pokerstop eingestellt.

        RelativeLayout layout =(RelativeLayout)findViewById(R.id.coin_map_pokerstop_relative_layout);
        m_u_v.setPokerstopBackground(layout);


        //--------------------Buttons------------------------//

        //Nach Betätigen des Buttons "coin_map_pokerstop_to_g1" wird die Klasse "coin_map_g1_high_low" geöffnet.

        final Button coin_map_pokerstop_to_g1 = (Button) findViewById(R.id.coin_map_pokerstop_button_Game_1);
        coin_map_pokerstop_to_g1.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                Intent act2 = new Intent(view.getContext(), coin_map_g1_high_low.class);
                startActivity(act2);
            }
        });

        //Nach Betätigen des Buttons "coin_map_pokerstop_to_g2" wird die Klasse "coin_map_g2_red_black" geöffnet.

        final Button coin_map_pokerstop_to_g2 = (Button) findViewById(R.id.coin_map_pokerstop_button_Game_2);
        coin_map_pokerstop_to_g2.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                Intent act2 = new Intent(view.getContext(), coin_map_g2_red_black.class);
                startActivity(act2);
            }
        });

        //Nach Betätigen des Buttons "coin_map_pokerstop_to_g3" wird die Klasse "coin_map_g3_suits" geöffnet.

        final Button coin_map_pokerstop_to_g3 = (Button) findViewById(R.id.coin_map_pokerstop_button_Game_3);
        coin_map_pokerstop_to_g3.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                Intent act2 = new Intent(view.getContext(), coin_map_g3_suits.class);
                startActivity(act2);

            }
        });

        //Manche Pokerstops bieten nur ein Spiel an; die anderen Buttons werden dann ausgeblendet.

        int spiel = m_u_v.getPokerstopSpiel();
        if (spiel != 0) {
            coin_map_pokerstop_to_g1.setVisibility(spiel == 1 ? View.VISIBLE : View.GONE);
            coin_map_pokerstop_to_g2.setVisibility(spiel == 2 ? View.VISIBLE : View.GONE);
            coin_map_pokerstop_to_g3.setVisibility(spiel == 3 ? View.VISIBLE : View.GONE);
        }

        //Nach Betätigen des Buttons "coin_map_pokerstop_to_main" wird die Klasse "main" geöffnet.

        final Button coin_map_pokerstop_to_main = (Button) findViewById(R.id.coin_map_pokerstop_button_back);
        coin_map_pokerstop_to_main.setOnClickListener(new View.OnClickListener() {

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

    //Während der Laufzeit der App soll die native Zurück-Taste des Endgeräts nicht benutzt werden.
    //Sie wird zu diesem Zweck daher mittels "onBackPressed()" überschrieben.

    @Override
    public void onBackPressed() {

    }
}

//Quellen (erstmalige Verwendung):
//
