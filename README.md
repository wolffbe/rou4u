# Rou4U

A roulette game for Android with location-based mini games.

> **This is a slightly improved version of the original app** from the case study
> *Fallstudie Systemanalyse* (3rd semester, business informatics, DHBW Stuttgart, handed in on
> 9 November 2016), written by a team of five students.

> The game is played with virtual coins only. No real money is involved.

## The game

* **Roulette.** A table with the numbers 0 to 24. Place up to two bets per
  spin with chips of 10, 50, 100, 250 or 500 coins: on a single number, on
  even/odd, on red/black, or on manque (1–12) / passe (13–24). A correct
  number pays 1:24, the other bets 1:2.
* **Coin Map.** When the coins run out, more can be earned by walking: a
  map shows *Pokerstops*, most of them in Stuttgart (Mercedes-Benz
  Museum, TV tower, Schlossplatz, ...). At a Pokerstop one of
  three card mini games can be played for coins. Three stops in the city
  centre, a few minutes' walk apart, offer one game each: DHBW
  Rotebühlplatz (Suits), the Netto at Rotebühlplatz (High/Low) and the
  Enchilada restaurant (Red/Black).
* **Mini games.** *High/Low* (is the next card higher or lower?),
  *Red/Black* (guess the colour) and *Suits* (guess the suit), in rising
  order of difficulty.
* **Scoreboard** with the player's records (roulette turns, most coins owned,
  most correct guesses in each mini game), **Settings** to reset them, and a
  **Help** screen with the rules.
* **Cheat.** Tapping the "Settings" title on the settings screen adds 100
  coins, as often as you like.

## Screenshots

Taken on a phone in November 2016.

| Main menu | Roulette table | A spin |
| :---: | :---: | :---: |
| <img src="docs/screenshots/main-menu.jpg" width="220" alt="Main menu"> | <img src="docs/screenshots/roulette-table.jpg" width="220" alt="Roulette table with the chips"> | <img src="docs/screenshots/roulette-spin.jpg" width="220" alt="Roulette result with the bets placed"> |

| Coin Map | Pokerstop | High/Low |
| :---: | :---: | :---: |
| <img src="docs/screenshots/coin-map.jpg" width="220" alt="Coin Map with a Pokerstop marker"> | <img src="docs/screenshots/pokerstop.jpg" width="220" alt="Pokerstop with the three mini games"> | <img src="docs/screenshots/high-low.jpg" width="220" alt="High/Low mini game"> |

## Code

The app lives in `app/` (Java, package `wolffbe.rou4u`); its images are in
`app/src/main/res/drawable`, the full-screen backgrounds in
`app/src/main/res/drawable-nodpi`. The code is commented in German. Each activity
has one class and one layout:
`launch` (splash screen), `main` (menu), `game` and `game_roulette_table`
(roulette), `coin_map`, `coin_map_pokerstop` and `coin_map_g1_high_low` /
`_g2_red_black` / `_g3_suits` (Coin Map and mini games), `scoreboard`,
`settings`, `help`. `m_u_v` holds the shared game state and stores it in
`SharedPreferences`.

## Building and running

Requirements:

* JDK 17 or newer. The one bundled with Android Studio works
  (`C:\Program Files\Android\Android Studio\jbr` on Windows).
* Android SDK with platform 37 (`compileSdk`).
* A device or emulator with Android 7.0 (API 24) or newer and Google Play
  services, which the menu's "switch on location" dialog uses.

**Android Studio:** open this folder and run the `app` configuration.

**Command line** (PowerShell):

```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
.\gradlew.bat assembleDebug
adb install -r app\build\outputs\apk\debug\app-debug.apk
adb shell am start -n wolffbe.rou4u/.launch
```

Gradle finds the SDK through `ANDROID_HOME` or a `local.properties` file in
this folder (Android Studio writes it on first open):

```properties
sdk.dir=C\:\\Users\\<you>\\AppData\\Local\\Android\\Sdk
```

### Map

The Coin Map uses [osmdroid](https://github.com/osmdroid/osmdroid) with
map tiles from [OpenStreetMap](https://www.openstreetmap.org/copyright). It
needs no API key, only an internet connection.

## Changes from the 2016 original

The game itself is unchanged, apart from the Pokerstops (three moved, two
added, three with one game each), the Coin Map lock and the pop-up
messages, which are gone, and the help screen's credits, which no longer
name the team. To build with current
tools and run on current Android versions, the following was updated:

* Build: Gradle 2.14.1 → 9.9.4, Android Gradle Plugin 2.2.2 → 9.4.1,
  `compileSdk` 24 → 37, `targetSdk` 24 → 34, `minSdk` 14 → 24.
* The Java package and application ID are now `wolffbe.rou4u`.
* Libraries: Android Support Library → AndroidX; the all-in-one
  `play-services` 9.8.0 → `play-services-location`.
* Map: Google Maps, which needs an API key, → OpenStreetMap through
  osmdroid, which needs none. As in 2016 the map cannot be moved or zoomed:
  the button at the top right jumps to the player's location, and only the
  Pokerstops nearby are in view. It opens on central Stuttgart and
  jumps to the player once the location is known.
* Pokerstops: the Netto at Rotebühlplatz and the Enchilada restaurant were
  added next to DHBW Rotebühlplatz. These three offer one game each, so
  playing all three games means walking between them.
* Coin Map lock: in 2016 the map was locked for five minutes after leaving a
  Pokerstop (tapping the "Help" title lifted it). The lock and that cheat are
  gone; the map can be opened at any time.
* Pop-up messages: the short messages at the bottom of the screen (tips,
  "WIN! +100.", "Coin Map locked!", the gambling warning on start and so on)
  are gone.
* `main`: the "switch on location" dialog uses `SettingsClient` in place of
  `GoogleApiClient` / `SettingsApi`, which no longer exist. Fine and coarse
  location are requested together, as Android 12 and newer require.
* `coin_map`: the "my location" layer is switched on only after the location
  permission check, since it threw without the permission. Three Pokerstops
  that were at private addresses now stand at unrelated landmarks (Eiffel
  Tower, Statue of Liberty, Sydney Opera House), with backgrounds made from
  photos on Wikimedia Commons (see Credits).
* Manifest: the launcher activity is marked `exported`, the reference to the
  old Maps v1 library and the Maps API key are gone. The unused
  `google_maps_api.xml` template files are gone.
* Memory: going back to the menu or to the roulette screen now returns to the
  screen that is already open (`FLAG_ACTIVITY_CLEAR_TOP`) instead of opening
  another copy, so screens no longer pile up while playing. The full-screen
  backgrounds moved to `drawable-nodpi`, so Android no longer enlarges them
  for high-density screens (about 24 MB each on a 420 dpi phone, now about
  3.5 MB).

`targetSdk` stays at 34 on purpose: from 35 on Android draws apps behind the
system bars, which the 2016 layouts do not account for.

## Credits

The team listed these sources in 2016. Each class also names the ones it
used in the comments at its end.

### Images

* Playing cards: [Playing Cards (Vector & PNG)](https://opengameart.org/content/playing-cards-vector-png)
  by Byron Knoll, [CC0](https://creativecommons.org/publicdomain/zero/1.0/).
* Mercedes-Benz Museum: [Mercedes-Benz Museum 201312 02 sunset.jpg](https://commons.wikimedia.org/wiki/File:Mercedes-Benz_Museum_201312_02_sunset.jpg)
  by Julian Herzog, [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
* Fernsehturm Stuttgart: [Fernsehturm Stuttgart.JPG](https://commons.wikimedia.org/wiki/File:Fernsehturm_Stuttgart.JPG)
  by Wladyslaw, edited by Karlo,
  [CC BY-SA 3.0](https://creativecommons.org/licenses/by-sa/3.0/). The
  background made from it (`bg__coin_map_pokerstop_2_bg.png`) is under the
  same licence.
* Wilhelma: [Wilhelma-1900.jpg](https://commons.wikimedia.org/wiki/File:Wilhelma-1900.jpg),
  unknown author, public domain.
* Roulette wheel:
  <https://pixabay.com/static/uploads/photo/2015/10/23/15/14/roulette-1003120_960_720.jpg>
  (Pixabay).
* Student residence:
  <https://www.studierendenwerk-stuttgart.de/system/files/imagecache/field_dorm_image_lightbox_max/field-dorm-image/1408405_9_1541.jpg>
* <http://cdn1.stuttgarter-zeitung.de/media.media.560175d0-4b8a-43a2-b994-f9f4c1ee25a0.normalized.jpeg>

The backgrounds of Pokerstops 8 to 10 were added later. Each is a cropped,
lightened copy of a photo from Wikimedia Commons:

* Eiffel Tower: [Tour Eiffel Wikimedia Commons.jpg](https://commons.wikimedia.org/wiki/File:Tour_Eiffel_Wikimedia_Commons.jpg)
  by Benh LIEU SONG, public domain.
* Statue of Liberty: [Statue of Liberty frontal 2.jpg](https://commons.wikimedia.org/wiki/File:Statue_of_Liberty_frontal_2.jpg)
  by Daniel Schwen, public domain.
* Sydney Opera House: [Sydneyoperahouse at night.jpg](https://commons.wikimedia.org/wiki/File:Sydneyoperahouse_at_night.jpg)
  by Thomas Adams, licensed under
  [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/). The
  background made from it (`bg__coin_map_pokerstop_10_bg.jpg`) is under the
  same licence.

### Map

Map data © [OpenStreetMap](https://www.openstreetmap.org/copyright)
contributors, shown with [osmdroid](https://github.com/osmdroid/osmdroid)
(Apache 2.0).

### Code and documentation

<details>
<summary>48 tutorials, answers and reference pages</summary>

* <https://developer.android.com/training/location/retrieve-current.html>
* <https://www.youtube.com/watch?v=h7LUNCC0U1U>
* <http://www.indragni.com/android/GetGPSLocation.rar>
* <https://developers.google.com/maps/documentation/android-api/marker?hl=de>
* <https://stackoverflow.com/questions/30589498/how-to-call-getmapasync-in-android-studio>
* <https://console.developers.google.com/apis/credentials>
* <https://www.sitepoint.com/adding-maps-to-an-android-app-with-google-play-services/>
* <http://www.latlong.net/>
* <http://www.codeproject.com/Articles/1113633/Google-Map-Tutorial-in-Android-Studio-How-to-get-c>
* <https://stackoverflow.com/questions/21892743/package-com-google-android-maps-does-not-exist-android-studio>
* <https://stackoverflow.com/questions/19096040/android-map-infowindow-on-click-marker>
* <http://iconhandbook.co.uk/reference/chart/android/>
* <https://www.youtube.com/watch?v=awX5T-EwLPc>
* <https://android-coding.blogspot.de/2015/10/interactive-flip-imageview-using.html>
* <https://www.youtube.com/watch?v=UD3y1rFXcf4>
* <https://stackoverflow.com/questions/13452991/change-textview-text>
* <https://stackoverflow.com/questions/2116162/how-to-display-html-in-textview>
* <https://stackoverflow.com/questions/14941643/sleep-in-java-android>
* <https://stackoverflow.com/questions/5442183/using-the-animated-circle-in-an-imageview-while-loading-stuff>
* <https://stackoverflow.com/questions/17357226/add-the-loading-screen-in-starting-of-the-android-application>
* <https://stackoverflow.com/questions/18940392/how-to-remove-the-white-screen-while-my-app-loads>
* <https://stackoverflow.com/questions/20546703/how-to-fix-white-screen-on-app-start-up>
* <https://stackoverflow.com/questions/1520887/how-to-pause-sleep-thread-or-process-in-android>
* <https://stackoverflow.com/questions/3226495/how-to-exit-from-the-application-and-show-the-home-screen>
* <http://www.androhub.com/show-location-setting-dialog-using-google-api-client/>
* <https://stackoverflow.com/questions/23024831/android-shared-preferences-example>
* <https://stackoverflow.com/questions/7913264/compare-two-timestamp-in-java>
* <https://stackoverflow.com/questions/1854924/how-to-convert-cast-long-to-string>
* <https://www.mkyong.com/java/how-to-calculate-date-time-difference-in-java/>
* <https://mega.nz/#!Jc5FRDLJ!1UlMbrHGi9j3vfwJ5mNpmvxeAnLdeFqCdO7D-2tA7W8>
* <https://www.sitepoint.com/store-user-data-using-simple-text-files-and-apis-in-android/>
* <https://stackoverflow.com/questions/8077530/android-get-current-timestamp>
* <http://www.journaldev.com/9383/android-internal-storage-example-tutorial>
* <https://stackoverflow.com/questions/1944656/android-global-variable>
* <https://www.youtube.com/watch?v=wc_v3edv3TA>
* <https://stackoverflow.com/questions/20210691/how-to-finish-all-activities-and-close-the-application-in-android>
* <https://stackoverflow.com/questions/9974792/how-to-close-an-android-application>
* <https://developers.google.com/maps/documentation/android-api/?hl=de>
* <https://www.learn2crack.com/2013/09/android-switching-between-activities-example.html>
* <https://www.mkyong.com/android/android-toast-example/>
* <https://www.youtube.com/watch?v=eXpjGOEQktA>
* <https://www.youtube.com/watch?v=5eepaAPmGpc>
* <http://stackoverflow.com/questions/32798816/unexpected-top-level-exception-com-android-dex-dexexception-multiple-dex-files>
* <https://www.youtube.com/watch?v=vPnqfhQPZe0>
* <https://android--code.blogspot.de/2015/08/android-listview-text-size.html>
* <https://developer.android.com/studio/run/index.html>
* <https://developer.android.com/studio/index.html>
* <https://stackoverflow.com/questions/5186786/textview-bold-via-xml-file>

</details>
