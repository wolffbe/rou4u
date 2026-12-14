package wolffbe.rou4u;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.text.Html;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

//Die Klasse "help" beinhaltet die Logik hinter der Activity "activity_help.xml".

public class help extends Activity {

    //Die Funktion "onCreate()" beschreibt das Verhalten der Klasse "help" unmittelbar nach ihrem Aufruf.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Titelleiste und Statusleiste werden deaktiviert.

        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);

        //"setContentView()" verknüpft die Klasse "help" mit der "activity_help.xml".

        setContentView(R.layout.activity_help);

        //Toasts ermöglichen einfache Text-Pop-Ups auf dem Bildschirm.

        Toast.makeText(help.this,"HINT: Scroll down to find out more about the games features.",
                Toast.LENGTH_SHORT).show();

        //Der Help-Text wird mittels HTML in das Objekt geschrieben.

        TextView view =(TextView) findViewById(R.id.textView3);
        view.setText(Html.fromHtml(
                "    <center>\n" +
                "    <p>The roulette table has 31 fields. Numbers from 0 to 24 are variantly colored in red and black, while the single zero is colored in green. The main goal is to predict which number or color the spin wheel is going to take.</p>\n" +
                "    <h1>BETTING</h1>" +
                "    <p>There are four possibilities to bet, but you have to choose two out of them or you can choose one but you can bet once or twice:</p>\n" +
                "    <p>You can bet on a number in a range from 0 to 24</p>" +
                "    <p>You can bet if the number is going to be even or odd</p>" +
                "    <p>You can bet on the color of the number – red or black</p>" +
                "    <p>You can bet on Manque (range from 1-12) or on Passe (13-24)</p>" +
                "    " +
                "    <p>You have to bet bet with casino chips. There are 5 different casino chips which you are abtle to select – 10, 50, 100, 250, 500.</p>" +
                "    <p>The payout for the right number is 1:24. The payout for the right manque/passe, pair/impair and color is 1:2.</p>" +
                "    <h1>MINI GAMES</h1>\n" +
                "    <p>The Mini Games are structured into different levels of difficulty.</p>" +
                "    <p>The easiest mini game is High/Low because the probability to win is higher than 50%.</p>" +
                "    <p>The mini game Red/Black belongs to the second level of difficulty because the probability to win is 50%.</p>" +
                "    <p>The most difficult mini game is Suits, because the probability to win is only 25%.</p>" +
                "    " +
                "    <h2>High/Low</h2>\n" +
                "    <p>The aim of the game is to predict if the number of the playing card is higher or lower. If you predict the right answer you will get an amount of money.  Otherwise you will lose your whole money.</p>\n" +
                "    \n" +
                "    <h2>Red/Black</h2>\n" +
                "    <p>The aim of the game is to guess which color (red or black) the playing card is going to have. If you guess right you will get an amount of 200 coins. Otherwise you will lose your whole money.</p>\n" +
                "    \n" +
                "    <h2>Suits</h2>\n" +
                "    <p>The aim of the game is to guess which symbol (clubs, spades, hearts or diamonds) the playing card is going to have. If you guess right you will get an amount of 500 coins.  Otherwise you will lose your whole money.</p>\n" +
                "    \n" +
                "    <h1>COIN MAP</h1>\n" +
                "    <p>There will be a moment where you will lose all your coins that you have bet. Therefor the coin map is created. The coin map shows you the location where the coins can be collected. You walk to a location and can receive coins for your effort. The condition for this purpose is to walk to the right location and collect your coins.</p>\n" +
                "    \n" +
                "    <h1>CREDITS</h1>\n" +
                "    <p>This application was created by a team of five students as part of a case study which took place during their dual studies at the  Baden-Wuerttemberg Cooperative State University Stuttgart. (November 2016)</p>" +
                "    </center>"));

        //(Cheat) Nach Betätigen des Textfelds "cheat" kann die Coin Map wieder aufgerufen werden

        final TextView cheat = (TextView) findViewById(R.id.help_title);
        cheat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                m_u_v.unlockLock();
            }
        });

        //--------------------Buttons------------------------//

        //Nach Betätigen des Buttons "help_to_main" wird die Klasse "main" geöffnet.

        final Button help_to_main = (Button) findViewById(R.id.help_button_back);
        help_to_main.setOnClickListener(new View.OnClickListener() {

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
//https://stackoverflow.com/questions/2116162/how-to-display-html-in-textview
