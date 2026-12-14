package wolffbe.rou4u;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.Toast;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

import static wolffbe.rou4u.R.drawable.logo__coin_map_marker;

//Die Klasse "coin_map" beinhaltet die Logik hinter der Activity "activity_coin_map.xml" und
//der darin befindlichen GoogleMap, welche im Spiel dann die Coin Map darstellt.

public class coin_map extends FragmentActivity implements OnMapReadyCallback {

    //Zunächst wird eine GoogleMap erzeugt.

    private GoogleMap mMap;

    //Anschließend werden 7 LatLng-Objekte mit entsprechenden Geo-Koordinaten erzeugt.
    //Diese werden nachfolgend auf die GoogleMap übertragen.

    LatLng pokerstop_1 = new LatLng(48.7881453,9.233981999999969); //Mercedes-Benz-Museum
    LatLng pokerstop_2 = new LatLng(48.7557502260978,9.190181493759155); //Fernsehturm Stuttgart
    LatLng pokerstop_3 = new LatLng(48.83434140000001,9.152287900000033); //Porsche-Museum
    LatLng pokerstop_4 = new LatLng(48.8059,9.20307189999994); //Wilhema
    LatLng pokerstop_5 = new LatLng(48.7779266,9.18037019999997); //Schlossplatz
    LatLng pokerstop_6 = new LatLng(48.77350259774808,9.17103186249733); //DHBW Rotebühlplatz
    LatLng pokerstop_7 = new LatLng(48.775875957307235,9.251076355576515); //Studierendenwohnheim In der Au
    LatLng pokerstop_8 = new LatLng(48.8584,2.2945); //Eiffelturm, Paris
    LatLng pokerstop_9 = new LatLng(40.6892,-74.0445); //Freiheitsstatue, New York
    LatLng pokerstop_10 = new LatLng(-33.8568,151.2153); //Opernhaus Sydney

    //Die Funktion "onCreate()" beschreibt das Verhalten der Klasse "coin_map" unmittelbar nach ihrem Aufruf.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);

        //"setContentView()" verknüpft die Klasse "coin_map" mit der "activity_coin_map.xml".

        setContentView(R.layout.activity_coin_map);

        //Toasts ermöglichen einfache Text-Pop-Ups auf dem Bildschirm.

        Toast.makeText(coin_map.this,"Press the button in the top right hand corner to set your location!",
                Toast.LENGTH_SHORT).show();

        //Im Folgenden wird dann ein "mapFragment" erzeugt, also ein Container für unsere GoogleMap.

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.coin_map_map);
        mapFragment.getMapAsync(this);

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
    }

    //In der Funktion "onMapReady()" besteht die Möglichkeit, die verwendete GoogleMap anzupassen.

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        //Die oben deklarierten und initalisierten LatLng-Objekte werden dazu
        //auf die Karte übertragen und mit einem Titel, Snippet und Icon
        //ausgestattet.

        mMap.addMarker(new MarkerOptions()
                .position(pokerstop_1)
                .title("Mercedes-Benz-Museum")
                .snippet("Click this box to enter Pokerstop!")
                .icon(BitmapDescriptorFactory.fromResource(logo__coin_map_marker)));
        mMap.addMarker(new MarkerOptions()
                .position(pokerstop_2)
                .title("Fernsehturm Stuttgart")
                .snippet("Click this box to enter Pokerstop!")
                .icon(BitmapDescriptorFactory.fromResource(logo__coin_map_marker)));
        mMap.addMarker(new MarkerOptions()
                .position(pokerstop_3)
                .title("Porsche-Museum")
                .snippet("Click this box to enter Pokerstop!")
                .icon(BitmapDescriptorFactory.fromResource(logo__coin_map_marker)));
        mMap.addMarker(new MarkerOptions()
                .position(pokerstop_4)
                .title("Wilhema")
                .snippet("Click this box to enter Pokerstop!")
                .icon(BitmapDescriptorFactory.fromResource(logo__coin_map_marker)));
        mMap.addMarker(new MarkerOptions()
                .position(pokerstop_5)
                .title("Schlossplatz")
                .snippet("Click this box to enter Pokerstop!")
                .icon(BitmapDescriptorFactory.fromResource(logo__coin_map_marker)));
        mMap.addMarker(new MarkerOptions()
                .position(pokerstop_6)
                .title("DHBW Rotebühlplatz")
                .snippet("Click this box to enter Pokerstop!")
                .icon(BitmapDescriptorFactory.fromResource(logo__coin_map_marker)));
        mMap.addMarker(new MarkerOptions()
                .position(pokerstop_7)
                .title("Studierendenwohnheim In der Au")
                .snippet("Click this box to enter Pokerstop!")
                .icon(BitmapDescriptorFactory.fromResource(logo__coin_map_marker)));
        mMap.addMarker(new MarkerOptions()
                .position(pokerstop_8)
                .title("Eiffel Tower")
                .snippet("Click this box to enter Pokerstop!")
                .icon(BitmapDescriptorFactory.fromResource(logo__coin_map_marker)));
        mMap.addMarker(new MarkerOptions()
                .position(pokerstop_9)
                .title("Statue of Liberty")
                .snippet("Click this box to enter Pokerstop!")
                .icon(BitmapDescriptorFactory.fromResource(logo__coin_map_marker)));
        mMap.addMarker(new MarkerOptions()
                .position(pokerstop_10)
                .title("Sydney Opera House")
                .snippet("Click this box to enter Pokerstop!")
                .icon(BitmapDescriptorFactory.fromResource(logo__coin_map_marker)));

        //Weiterhin wird die initiale Kamerausrichtung der GoogleMap definiert und eingestellt.

        CameraPosition pos = CameraPosition.builder()
                .target(new LatLng(0,0))
                .zoom(16)
                .bearing(0)
                .tilt(0)
                .build();

        mMap.moveCamera(CameraUpdateFactory.newCameraPosition(pos));

        //Des Weiteren wird ermöglicht, dass der Nutzer seine aktuelle Position abrufen kann.
        //Dazu wird hier geprüft, ob die Berechtigung erteilt wurde, dass die App auf die
        //Position des Endgeräts zugreifen darf.

        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        //"setMyLocationEnabled()" wirft ohne erteilte Berechtigung eine SecurityException
        //und wird daher erst nach der Prüfung aufgerufen.

        mMap.setMyLocationEnabled(true);

        //Nach einem Klick auf einen Marker öffnet sich darüber ein kleines Fenster.
        //Die Funktion "setOnInfowWindowClickListener()" ermöglicht, dass auch auf dieses Fenster
        //geklickt werden kann.

        mMap.setOnInfoWindowClickListener(new GoogleMap.OnInfoWindowClickListener() {

            @Override
            public void onInfoWindowClick(Marker marker) {

                //Um, abhängig von der aktuellen Position, den Hintergrund der nachfolgenden
                //Pokerstop-Activity anzupassen, wird hier der aktuelle Pokerstop gecached.

                LatLng pos = marker.getPosition();

                if(pos.equals(pokerstop_1)){
                    m_u_v.setCachedpokerstop(1);
                }
                else if(pos.equals(pokerstop_2)){
                    m_u_v.setCachedpokerstop(2);
                }
                else if(pos.equals(pokerstop_3)){
                    m_u_v.setCachedpokerstop(3);
                }
                else if(pos.equals(pokerstop_4)){
                    m_u_v.setCachedpokerstop(4);
                }
                else if(pos.equals(pokerstop_5)){
                    m_u_v.setCachedpokerstop(5);
                }
                else if(pos.equals(pokerstop_6)){
                    m_u_v.setCachedpokerstop(6);
                }
                else if(pos.equals(pokerstop_7)){
                    m_u_v.setCachedpokerstop(7);
                }
                else if(pos.equals(pokerstop_8)){
                    m_u_v.setCachedpokerstop(8);
                }
                else if(pos.equals(pokerstop_9)){
                    m_u_v.setCachedpokerstop(9);
                }
                else if(pos.equals(pokerstop_10)){
                    m_u_v.setCachedpokerstop(10);
                }

                //Anschließend wird die Klasse "coin_map_pokerstop.class" aufgerufen.

                Intent i = new Intent(coin_map.this, coin_map_pokerstop.class);
                startActivity(i);
                finish();
            }
        });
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
