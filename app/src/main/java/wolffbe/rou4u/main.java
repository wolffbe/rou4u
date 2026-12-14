package wolffbe.rou4u;

import android.*;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.content.Intent;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsStatusCodes;
import com.google.android.gms.location.Priority;
import com.google.android.gms.location.SettingsClient;
import com.google.android.gms.tasks.OnFailureListener;

//Die Klasse "main" beinhaltet die Logik hinter der Activity "activity_main.xml".

public class main extends Activity {

    //Die Funktion "onCreate()" beschreibt das Verhalten der Klasse "main" unmittelbar nach ihrem Aufruf.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Titelleiste und Statusleiste werden deaktiviert.

        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);

        //"setContentView()" verknüpft die Klasse "main" mit der "activity_main.xml".

        setContentView(R.layout.activity_main);

        //Prüfung, ob App bereits gestartet wurde

        m_u_v.checkFirstStart(getApplicationContext());

        //Highscore-Abgleich Gesamtanzahl Coins

        if(Integer.parseInt(m_u_v.getCoins(getApplicationContext()))>Integer.parseInt(m_u_v.getHighestAmountCoinsOwned(getApplicationContext()))){
            m_u_v.setHighestAmountCoinsOwned(getApplicationContext(),Integer.toString(Integer.parseInt(m_u_v.getCoins(getApplicationContext()))));
        }

        //Diese zwei Funktionen prüfen, ob die App auf die GPS-Daten des Endgeräts zugreifen darf.

        initGoogleAPIClient();//Init Google API Client
        checkPermissions();//Check Permission

        //Setzen des TextViews "main_textview_coins"

        TextView tv1 = (TextView)findViewById(R.id.main_textview_coins);
        tv1.setText("Coins: " + m_u_v.getCoins(getApplicationContext()));

        //--------------------Buttons------------------------//

        //Nach Betätigen des Buttons "main_to_game" wird die Klasse "game" geöffnet.

        final Button main_to_game = (Button) findViewById(R.id.main_button_play);
        main_to_game.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                Intent act2 = new Intent(view.getContext(), game.class);
                startActivity(act2);
            }
        });

        //Nach Betätigen des Buttons "main_to_coin_map" wird geprüft, ob die Coin Map geöffnet werden darf.
        //Ist dies der Fall, wird die Klasse "coin_map" geöffnet.
        //Ist dies nicht der Fall wird die Zeit augegeben, bis dies möglich ist.

        final Button main_to_coin_map = (Button) findViewById(R.id.main_button_coin_map);
        main_to_coin_map.setOnClickListener(new View.OnClickListener() {

            public void onClick(View view) {

                if(m_u_v.isLockon(getApplicationContext())==false){
                    Intent act2 = new Intent(view.getContext(), coin_map.class);
                    startActivity(act2);
                }
                else{
                    if(m_u_v.getDiffSeconds()>=0) {
                        Toast.makeText(main.this, "Coin Map locked for " + m_u_v.getTimeUntilUnlock(),
                                Toast.LENGTH_SHORT).show();
                    }
                }

            }
        });

        //Nach Betätigen des Buttons "main_to_help" wird die Klasse "help" geöffnet.

        final Button main_to_help = (Button) findViewById(R.id.main_button_help);
        main_to_help.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                Intent act2 = new Intent(view.getContext(), help.class);
                startActivity(act2);

            }
        });

        //Nach Betätigen des Buttons "main_to_scoreboard" wird die Klasse "scoreboard" geöffnet.

        final Button main_to_scoreboard = (Button) findViewById(R.id.main_button_scoreboard);
        main_to_scoreboard.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                Intent act2 = new Intent(view.getContext(), scoreboard.class);
                startActivity(act2);

            }
        });

        //Nach Betätigen des Buttons "main_to_settings" wird die Klasse "settings" geöffnet.

        final Button main_to_settings = (Button) findViewById(R.id.main_button_settings);
        main_to_settings.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                Intent act2 = new Intent(view.getContext(), settings.class);
                startActivity(act2);
            }
        });

        //Nach Betätigen des Buttons "exit" werden alle Acitivites und die App geschlossen.

        final Button exit = (Button) findViewById(R.id.main_button_exit);
        exit.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                finishAffinity();
                android.os.Process.killProcess(android.os.Process.myPid());
                System.exit(1);
            }
        });
    }

    //Während der Laufzeit der App soll die native Zurück-Taste des Endgeräts nicht benutzt werden.
    //Sie wird zu diesem Zweck daher mittels "onBackPressed()" überschrieben.

    @Override
    public void onBackPressed() {

    }

    /////////////////////////////////

    //Die folgenden Methoden und Variablen dienen zur Ermittlung und Anpassung
    //der GPS-Zugriffsberechtigung
    //Quelle: http://www.androhub.com/show-location-setting-dialog-using-google-api-client/

    private static final int REQUEST_CHECK_SETTINGS = 0x1;
    private SettingsClient mSettingsClient;
    private static final int ACCESS_FINE_LOCATION_INTENT_ID = 3;
    private static final String BROADCAST_ACTION = "android.location.PROVIDERS_CHANGED";
    private TextView gps_status;

        /* Initiate Google API Client  */
    private void initGoogleAPIClient() {
        //Without Google API Client Auto Location Dialog will not work
        //(GoogleApiClient/SettingsApi no longer exist in current Play Services; SettingsClient replaces them)
        mSettingsClient = LocationServices.getSettingsClient(main.this);
    }

        /* Check Location Permission for Marshmallow Devices */
    private void checkPermissions() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (ContextCompat.checkSelfPermission(main.this,
                    android.Manifest.permission.ACCESS_FINE_LOCATION)
                    != PackageManager.PERMISSION_GRANTED)
                requestLocationPermission();
            else
                showSettingDialog();
        } else
            showSettingDialog();

    }

        /*  Show Popup to access User Permission  */
    private void requestLocationPermission() {
        if (ActivityCompat.shouldShowRequestPermissionRationale(main.this, android.Manifest.permission.ACCESS_FINE_LOCATION)) {
            ActivityCompat.requestPermissions(main.this,
                    new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION, android.Manifest.permission.ACCESS_COARSE_LOCATION},
                    ACCESS_FINE_LOCATION_INTENT_ID);

        } else {
            ActivityCompat.requestPermissions(main.this,
                    new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION, android.Manifest.permission.ACCESS_COARSE_LOCATION},
                    ACCESS_FINE_LOCATION_INTENT_ID);
        }
    }

        /* Show Location Access Dialog */
    private void showSettingDialog() {
        LocationRequest locationRequest = new LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 30 * 1000)//Setting priotity of Location request to high
                .setMinUpdateIntervalMillis(5 * 1000)//5 sec Time interval for location update
                .build();
        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder()
                .addLocationRequest(locationRequest);
        builder.setAlwaysShow(true); //this is the key ingredient to show dialog always when GPS is off

        // If all location settings are satisfied the task succeeds and nothing has to be done.
        // Otherwise the failure listener is called with the reason.
        mSettingsClient.checkLocationSettings(builder.build())
                .addOnFailureListener(main.this, new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        if (!(e instanceof ApiException)) {
                            return;
                        }
                        switch (((ApiException) e).getStatusCode()) {
                            case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:
                                // Location settings are not satisfied. But could be fixed by showing the user
                                // a dialog.
                                if (e instanceof ResolvableApiException) {
                                    try {
                                        // Show the dialog by calling startResolutionForResult(),
                                        // and check the result in onActivityResult().
                                        ((ResolvableApiException) e).startResolutionForResult(main.this, REQUEST_CHECK_SETTINGS);
                                    } catch (IntentSender.SendIntentException sendEx) {
                                        sendEx.printStackTrace();
                                        // Ignore the error.
                                    }
                                }
                                break;
                            case LocationSettingsStatusCodes.SETTINGS_CHANGE_UNAVAILABLE:
                                // Location settings are not satisfied. However, we have no way to fix the
                                // settings so we won't show the dialog.
                                break;
                        }
                    }
                });
    }

        ///

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        switch (requestCode) {
            // Check for the integer request code originally supplied to startResolutionForResult().
            case REQUEST_CHECK_SETTINGS:
                switch (resultCode) {
                    case RESULT_OK:
                        Log.e("Settings", "Result OK");
                        //startLocationUpdates();
                        break;
                    case RESULT_CANCELED:
                        Log.e("Settings", "Result Cancel");
                        break;
                }
                break;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        ContextCompat.registerReceiver(this, gpsLocationReceiver, new IntentFilter(BROADCAST_ACTION), ContextCompat.RECEIVER_NOT_EXPORTED);//Register broadcast receiver to check the status of GPS
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        //Unregister receiver on destroy
        if (gpsLocationReceiver != null)
            unregisterReceiver(gpsLocationReceiver);
    }

        //Run on UI
    private Runnable sendUpdatesToUI = new Runnable() {
        public void run() {
            showSettingDialog();
        }
    };

        /* Broadcast receiver to check status of GPS */
    private BroadcastReceiver gpsLocationReceiver = new BroadcastReceiver() {

        @Override
        public void onReceive(Context context, Intent intent) {

            //If Action is Location
            if (intent.getAction().matches(BROADCAST_ACTION)) {
                LocationManager locationManager = (LocationManager) context.getSystemService(Context.LOCATION_SERVICE);
                //Check if GPS is turned ON or OFF
                if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
                    Log.e("About GPS", "GPS is Enabled in your device");
                } else {
                    //If GPS turned OFF show Location Dialog
                    new Handler().postDelayed(sendUpdatesToUI, 10);
                    // showSettingDialog();
                    Log.e("About GPS", "GPS is Disabled in your device");
                }

            }
        }
    };

        /* On Request permission method to check the permisison is granted or not for Marshmallow+ Devices  */
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {
            case ACCESS_FINE_LOCATION_INTENT_ID: {
                // If request is cancelled, the result arrays are empty.
                // Fine and coarse location are requested together (required since Android 12);
                // the user may grant only one of them.
                boolean granted = false;
                for (int grantResult : grantResults) {
                    if (grantResult == PackageManager.PERMISSION_GRANTED) {
                        granted = true;
                    }
                }

                if (granted) {

                    //If permission granted show location dialog if APIClient is not null
                    if (mSettingsClient == null) {
                        initGoogleAPIClient();
                        showSettingDialog();
                    } else
                        showSettingDialog();

                } else {
                    Toast.makeText(main.this, "Location Permission denied.", Toast.LENGTH_SHORT).show();
                    // permission denied, boo! Disable the
                    // functionality that depends on this permission.
                }
                return;
            }
        }
    }
}

//Quellen (erstmalige Verwendung):
//https://stackoverflow.com/questions/20210691/how-to-finish-all-activities-and-close-the-application-in-android
//https://stackoverflow.com/questions/9974792/how-to-close-an-android-application
//https://developers.google.com/maps/documentation/android-api/?hl=de
//https://www.learn2crack.com/2013/09/android-switching-between-activities-example.html\
//https://www.mkyong.com/android/android-toast-example/
//https://www.youtube.com/watch?v=eXpjGOEQktA
//https://www.youtube.com/watch?v=5eepaAPmGpc
//http://stackoverflow.com/questions/32798816/unexpected-top-level-exception-com-android-dex-dexexception-multiple-dex-files
