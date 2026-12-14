package wolffbe.rou4u;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;

//Die Klasse "launch" beinhaltet die Logik hinter der Activity "activity_launch.xml".

public class launch extends Activity {

    //Die Funktion "onCreate()" beschreibt das Verhalten der Klasse "launch" unmittelbar nach ihrem Aufruf.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Titelleiste und Statusleiste werden deaktiviert.

        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);

        //"setContentView()" verknüpft die Klasse "launch" mit der "activity_launch.xml".

        setContentView(R.layout.activity_launch);

        //Im Folgenden wird ein Thread erzeugt. Nach seiner Ausführung wird ein Sleep-Befehl
        //ausgeführt, wodurch der Thread für 3 Sekunden pausiert. Anschließend wird die Klasse "main"
        //aufgerufen

        Thread welcomeThread = new Thread() {

            @Override
            public void run() {
                try {
                    super.run();
                    sleep(3000);
                } catch (Exception e) {

                } finally {

                    //Aufrufen der Klasse "main"

                    Intent i = new Intent(launch.this,main.class);
                    startActivity(i);
                    finish();
                }
            }
        };
        welcomeThread.start();

        //Toasts ermöglichen einfache Text-Pop-Ups auf dem Bildschirm.

        Toast.makeText(launch.this, "Gamble responsibly and in moderation. Do not consider gambling as a way of earning money, and only play with money that you can afford to lose.",
                Toast.LENGTH_LONG).show();

    }
}

//Quellen (erstmalige Verwendung):
//https://stackoverflow.com/questions/14941643/sleep-in-java-android
//https://stackoverflow.com/questions/5442183/using-the-animated-circle-in-an-imageview-while-loading-stuff
//https://stackoverflow.com/questions/17357226/add-the-loading-screen-in-starting-of-the-android-application
//https://stackoverflow.com/questions/18940392/how-to-remove-the-white-screen-while-my-app-loads
//https://stackoverflow.com/questions/20546703/how-to-fix-white-screen-on-app-start-up
//https://stackoverflow.com/questions/1520887/how-to-pause-sleep-thread-or-process-in-android
//https://stackoverflow.com/questions/3226495/how-to-exit-from-the-application-and-show-the-home-screen
//http://www.androhub.com/show-location-setting-dialog-using-google-api-client/

//Bildquellen
//http://opengameart.org/content/playing-cards-vector-png
//https://www.studierendenwerk-stuttgart.de/system/files/imagecache/field_dorm_image_lightbox_max/field-dorm-image/1408405_9_1541.jpg
//https://upload.wikimedia.org/wikipedia/commons/1/1a/Mercedes-Benz_Museum_201312_02_sunset.jpg
//https://upload.wikimedia.org/wikipedia/commons/e/e0/Fernsehturm_Stuttgart.JPG
//https://upload.wikimedia.org/wikipedia/commons/8/86/Wilhelma-1900.jpg
//http://cdn1.stuttgarter-zeitung.de/media.media.560175d0-4b8a-43a2-b994-f9f4c1ee25a0.normalized.jpeg
//https://pixabay.com/static/uploads/photo/2015/10/23/15/14/roulette-1003120_960_720.jpg
