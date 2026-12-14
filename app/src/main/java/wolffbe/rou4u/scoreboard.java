package wolffbe.rou4u;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Die Klasse "scoreboard" beinhaltet die Logik hinter der Activity "activity_scoreboard.xml".

public class scoreboard extends Activity {

    //Die Funktion "onCreate()" beschreibt das Verhalten der Klasse "scoreboard" unmittelbar nach ihrem Aufruf.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Titelleiste und Statusleiste werden deaktiviert.

        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);

        //"setContentView()" verknüpft die Klasse "scoreboard" mit der "activity_scoreboard.xml".

        setContentView(R.layout.activity_scoreboard);

        // Erzeugen einer Referenz vom XML

        final ListView listView = (ListView) findViewById(R.id.scoreboard_listview_scores);

        // Initialisieren eines String-Arrays

        String[] scores = new String[] {
                "Amount of Roulette Turns:\n" + m_u_v.getAmountTurnsRoulette(getApplicationContext()) + "\n",
                "Highest Amount of Coins owned:\n" + m_u_v.getHighestAmountCoinsOwned(getApplicationContext()) + "\n",
                "Highest Amount of Correct High-Low Guesses:\n" + m_u_v.getHighestAmountCorrectHighLow(getApplicationContext()) + "\n",
                "Highest Amount of Correct Red-Black Guesses:\n" + m_u_v.getHighestAmountCorrectRedBlack(getApplicationContext()) + "\n",
                "Highest Amount of Correct Suit Guesses:\n" + m_u_v.getHighestAmountCorrectSuits(getApplicationContext()) + "\n"
        };

        // Erzeugen einer Liste aus String-Array

        final List<String> score_list = new ArrayList<String>(Arrays.asList(scores));

        // Erzeugen eines ArrayAdapters aus der Liste

        final ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>
                (this, android.R.layout.simple_list_item_1, score_list){
            @Override
            public View getView(int position, View convertView, ViewGroup parent){
                /// Get the Item from ListView
                View view = super.getView(position, convertView, parent);

                TextView tv = (TextView) view.findViewById(android.R.id.text1);

                // Set the text size 25 dip for ListView each item
                tv.setTextSize(TypedValue.COMPLEX_UNIT_DIP,19);

                // Return the view
                return view;
            }
        };

        // Übertragen der ArrayAdapters auf XML-Referenz

        listView.setAdapter(arrayAdapter);

        //--------------------Buttons------------------------//

        //Nach Betätigen des Buttons "scoreboard_to_main" wird die Klasse "main" geöffnet.

        final Button scoreboard_to_main = (Button) findViewById(R.id.scoreboard_button_back);
        scoreboard_to_main.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                Intent act1 = new Intent(view.getContext(), main.class);
                //Kehrt zur vorhandenen Activity "main" zurück, statt eine weitere Kopie zu öffnen;
                //sonst wächst der Back-Stack (samt Hintergrundbildern) mit jedem Wechsel weiter.
                act1.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(act1);
                finish();
            }
        });
    }
}

//Quellen (erstmalige Verwendung):
//https://www.youtube.com/watch?v=vPnqfhQPZe0
//https://android--code.blogspot.de/2015/08/android-listview-text-size.html
