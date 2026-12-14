package wolffbe.rou4u;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.CustomZoomButtonsController;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.infowindow.InfoWindow;
import org.osmdroid.views.overlay.infowindow.MarkerInfoWindow;
import org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider;
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay;

import java.io.File;

import static wolffbe.rou4u.R.drawable.logo__coin_map_marker;

//Die Klasse "coin_map" beinhaltet die Logik hinter der Activity "activity_coin_map.xml" und
//der darin befindlichen Karte, welche im Spiel dann die Coin Map darstellt.
//2016 war das eine GoogleMap, die einen API-Key brauchte. Seit 2026 ist es eine
//OpenStreetMap-Karte (osmdroid), die ohne Key auskommt.

public class coin_map extends FragmentActivity {

    //Zunächst wird eine Karte deklariert.

    private MapView mMap;
    private MyLocationNewOverlay mLocation;

    //Anschließend werden die Pokerstops mit entsprechenden Geo-Koordinaten erzeugt.
    //Diese werden nachfolgend auf die Karte übertragen. Die Nummer eines Pokerstops
    //(Position in der Liste + 1) bestimmt den Hintergrund in "coin_map_pokerstop".

    static final GeoPoint[] pokerstops = {
            new GeoPoint(48.7881453,9.233981999999969), //1 Mercedes-Benz-Museum
            new GeoPoint(48.7557502260978,9.190181493759155), //2 Fernsehturm Stuttgart
            new GeoPoint(48.83434140000001,9.152287900000033), //3 Porsche-Museum
            new GeoPoint(48.8059,9.20307189999994), //4 Wilhema
            new GeoPoint(48.7779266,9.18037019999997), //5 Schlossplatz
            new GeoPoint(48.77350259774808,9.17103186249733), //6 DHBW Rotebühlplatz
            new GeoPoint(48.775875957307235,9.251076355576515), //7 Studierendenwohnheim In der Au
            new GeoPoint(48.8584,2.2945), //8 Eiffelturm, Paris
            new GeoPoint(40.6892,-74.0445), //9 Freiheitsstatue, New York
            new GeoPoint(-33.8568,151.2153), //10 Opernhaus Sydney
            new GeoPoint(48.7745527,9.1720254), //11 Netto Rotebühlplatz (Rotebühlplatz 21)
            new GeoPoint(48.7730126,9.1754411), //12 Enchilada (Eberhardstraße 69-71)
    };

    static final String[] titles = {
            "Mercedes-Benz-Museum",
            "Fernsehturm Stuttgart",
            "Porsche-Museum",
            "Wilhema",
            "Schlossplatz",
            "DHBW Rotebühlplatz",
            "Studierendenwohnheim In der Au",
            "Eiffel Tower",
            "Statue of Liberty",
            "Sydney Opera House",
            "Netto Rotebühlplatz",
            "Enchilada",
    };

    //Die Funktion "onCreate()" beschreibt das Verhalten der Klasse "coin_map" unmittelbar nach ihrem Aufruf.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);

        //osmdroid braucht einen User-Agent für die OpenStreetMap-Server und einen Ort für den
        //Kachel-Cache. Der Cache liegt im App-eigenen Ordner, dafür ist keine Berechtigung nötig.

        Configuration.getInstance().load(this, getSharedPreferences("osmdroid", Context.MODE_PRIVATE));
        Configuration.getInstance().setUserAgentValue(getPackageName());
        File cache = new File(getCacheDir(), "osmdroid");
        Configuration.getInstance().setOsmdroidBasePath(cache);
        Configuration.getInstance().setOsmdroidTileCache(new File(cache, "tiles"));

        //"setContentView()" verknüpft die Klasse "coin_map" mit der "activity_coin_map.xml".

        setContentView(R.layout.activity_coin_map);


        //Die Karte wird wie 2016 eingestellt: Zoomen und Verschieben sind nicht möglich,
        //der Spieler muss also selbst zu den Pokerstops gehen.

        mMap = (MapView) findViewById(R.id.coin_map_map);
        mMap.setTileSource(TileSourceFactory.MAPNIK);
        mMap.setMultiTouchControls(false);
        mMap.setFlingEnabled(false);
        mMap.getZoomController().setVisibility(CustomZoomButtonsController.Visibility.NEVER);
        mMap.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                //Bewegungen werden verworfen, Antippen (für die Marker) bleibt möglich.
                return event.getAction() == MotionEvent.ACTION_MOVE;
            }
        });
        //2016 begann die Karte bei 0,0 im Atlantik, bis der Spieler den Standort-Button drückte.
        //Jetzt beginnt sie in der Stuttgarter Innenstadt (bei DHBW, Netto und Enchilada) und
        //springt zum eigenen Standort, sobald dieser bekannt ist.
        mMap.getController().setZoom(16.0);
        mMap.getController().setCenter(new GeoPoint(48.7740, 9.1735));

        befuelleKarte();

        //Nach Betätigen des Buttons "map_to_main" wird die Klasse "main" ausgeführt.

        final Button map_to_main = (Button) findViewById(R.id.coin_map_button_back);
        map_to_main.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                Intent i = new Intent(view.getContext(), main.class);
                //Kehrt zur vorhandenen Activity "main" zurück, statt eine weitere Kopie zu öffnen;
                //sonst wächst der Back-Stack (samt Hintergrundbildern) mit jedem Wechsel weiter.
                i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(i);
            }
        });

        //Der Button oben rechts zeigt, wie früher bei der GoogleMap, den eigenen Standort.

        final ImageButton my_location = (ImageButton) findViewById(R.id.coin_map_button_my_location);
        my_location.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                GeoPoint position = mLocation == null ? null : mLocation.getMyLocation();
                if (position == null) {
                    return;
                }
                mMap.getController().setZoom(16.0);
                mMap.getController().animateTo(position);
            }
        });
    }

    //In der Funktion "befuelleKarte()" werden die Pokerstops und der eigene Standort auf die Karte gesetzt.

    private void befuelleKarte() {

        //Die oben deklarierten Pokerstops werden auf die Karte übertragen und mit einem Titel,
        //Snippet und Icon ausgestattet.

        for (int i = 0; i < pokerstops.length; i++) {
            final int nummer = i + 1;
            Marker marker = new Marker(mMap);
            marker.setPosition(pokerstops[i]);
            marker.setTitle(titles[i]);
            marker.setSnippet("Click this box to enter Pokerstop!");
            marker.setIcon(ContextCompat.getDrawable(this, logo__coin_map_marker));
            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_CENTER);

            //Nach einem Klick auf einen Marker öffnet sich darüber ein kleines Fenster.
            //Ein Klick auf dieses Fenster öffnet den Pokerstop.

            marker.setInfoWindow(new MarkerInfoWindow(org.osmdroid.library.R.layout.bonuspack_bubble, mMap) {
                @Override
                public void onOpen(Object item) {
                    super.onOpen(item);
                    //Das Fenster schließt sich von sich aus bei Berührung; dieser Listener ersetzt das.
                    getView().setOnTouchListener(new View.OnTouchListener() {
                        @Override
                        public boolean onTouch(View view, MotionEvent event) {
                            if (event.getAction() == MotionEvent.ACTION_UP) {
                                betretePokerstop(nummer);
                            }
                            return true;
                        }
                    });
                }
            });

            //Es ist immer nur ein Fenster offen: ein Klick auf einen Marker schließt die anderen.

            marker.setOnMarkerClickListener(new Marker.OnMarkerClickListener() {
                @Override
                public boolean onMarkerClick(Marker marker, MapView mapView) {
                    InfoWindow.closeAllInfoWindowsOn(mapView);
                    marker.showInfoWindow();
                    return true;
                }
            });
            mMap.getOverlays().add(marker);
        }

        //Des Weiteren wird ermöglicht, dass der Nutzer seine aktuelle Position abrufen kann.
        //Dazu wird hier geprüft, ob die Berechtigung erteilt wurde, dass die App auf die
        //Position des Endgeräts zugreifen darf.

        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        mLocation = new MyLocationNewOverlay(new GpsMyLocationProvider(this), mMap);
        mLocation.enableMyLocation();
        mLocation.runOnFirstFix(new Runnable() {
            @Override
            public void run() {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        GeoPoint position = mLocation.getMyLocation();
                        if (position != null) {
                            mMap.getController().animateTo(position);
                        }
                    }
                });
            }
        });
        mMap.getOverlays().add(mLocation);
    }

    //Um, abhängig vom gewählten Pokerstop, den Hintergrund der nachfolgenden
    //Pokerstop-Activity anzupassen, wird hier der aktuelle Pokerstop gecached.
    //Anschließend wird die Klasse "coin_map_pokerstop.class" aufgerufen.

    private void betretePokerstop(int nummer) {
        m_u_v.setCachedpokerstop(nummer);
        Intent i = new Intent(coin_map.this, coin_map_pokerstop.class);
        startActivity(i);
        finish();
    }

    //osmdroid muss über Pausieren und Fortsetzen der Activity informiert werden.

    @Override
    protected void onResume() {
        super.onResume();
        mMap.onResume();
        if (mLocation != null) {
            mLocation.enableMyLocation();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        mMap.onPause();
        if (mLocation != null) {
            mLocation.disableMyLocation();
        }
    }
}

//Quellen (erstmalige Verwendung):
//https://developer.android.com/training/location/retrieve-current.html
//https://www.youtube.com/watch?v=h7LUNCC0U1U
//http://www.indragni.com/android/GetGPSLocation.rar
//https://developers.google.com/maps/documentation/android-api/marker?hl=d
//https://stackoverflow.com/questions/30589498/how-to-call-getmapasync-in-android-studio
//https://console.developers.google.com/apis/credentials
//https://www.sitepoint.com/adding-maps-to-an-android-app-with-google-play-services/
//http://www.latlong.net/
//http://www.codeproject.com/Articles/1113633/Google-Map-Tutorial-in-Android-Studio-How-to-get-c
//https://stackoverflow.com/questions/21892743/package-com-google-android-maps-does-not-exist-android-studio
//https://stackoverflow.com/questions/19096040/android-map-infowindow-on-click-marker
//http://iconhandbook.co.uk/reference/chart/android/
//https://www.youtube.com/watch?v=awX5T-EwLPc
