# AGENTS.md

Notes for coding agents that work on this repository. The README is for
people; this file holds what is easy to get wrong.

## What this is

Rou4U is a roulette game for Android with location-based mini games, a
student project from 2016. In 2026 it was ported to build and run with
current Android tooling, with the game itself left as it was. Keep changes
small and in the style of the 2016 code unless the owner asks for more.

The GitHub repository is archived. Ask the owner before adding commits,
rewriting history or unarchiving it.

## Layout

* `app/src/main/java/wolffbe/rou4u/`: one class per screen, each with its
  layout in `res/layout/activity_<class>.xml`: `launch` (splash screen),
  `main` (menu), `game` and `game_roulette_table` (roulette and the betting
  table), `coin_map`, `coin_map_pokerstop` and `coin_map_g1_high_low` /
  `_g2_red_black` / `_g3_suits` (Coin Map and mini games), `scoreboard`,
  `settings`, `help`.
* `m_u_v`: the shared game state as static helpers, stored as strings in the
  `SharedPreferences` file `PREFERENCE` (`Coins`, `CachedCoins`,
  `AmountTurnsRoulette`, `HighestAmountCoinsOwned`, ...). A first run starts
  with 500 coins.
* Comments and many names are German (`befuelleActivityGame`: fill the game
  screen; `Einsatz`: stake; `zahl`: number). Keep comments in existing
  classes in German.
* Each class ends with a `Quellen` comment: the web pages its code came
  from in 2016. The README's Credits section collects them.

## Building

* JDK 17 (Android Studio's bundled `jbr` works), then `gradlew assembleDebug`.
  Gradle 9.9.4, Android Gradle Plugin 9.4.1, `compileSdk` 37, `minSdk` 24.
* `targetSdk` stays at 34. From 35 on Android draws apps edge to edge, and
  the 2016 layouts would end up under the status and navigation bars.
* The Coin Map is osmdroid (OpenStreetMap), no API key. osmdroid needs a
  User-Agent (the package name) and keeps its tile cache in the app's cache
  folder; both are set in `coin_map.onCreate` before `setContentView`.
* `gradlew testDebugUnitTest` runs the only unit test, the template
  `ExampleUnitTest`.
* `gradlew lintDebug` fails with 6 errors that date from 2016 and do no
  harm: the `android:onClick` names in `activity_game.xml` and
  `activity_main.xml` point to methods that do not exist, but the code sets
  a click listener on those buttons, which takes precedence;
  `coin_map_pokerstop.onBackPressed` leaves out the `super` call on purpose,
  so that back does nothing there; and one `RtlCompat`. Do not "fix" these
  by changing behaviour unless asked.
* The build is memory hungry; on a machine with little free memory run
  `gradlew --stop` afterwards.

## Things that look wrong but are deliberate

* **Pokerstops** are numbered by their place in `coin_map.pokerstops` (1 to
  12); the number picks the background in `m_u_v.setPokerstopBackground`
  (stops without their own image get the menu background) and, through
  `m_u_v.getPokerstopSpiel`, which games a stop offers. Stops 6 (DHBW
  Rotebühlplatz), 11 (Netto Rotebühlplatz) and 12 (Enchilada) are a few
  minutes apart and offer one game each on purpose. Append new stops at
  the end so the numbers stay.
* **The map cannot be dragged or zoomed** on purpose (as in 2016): the
  touch listener drops `ACTION_MOVE`. Players walk to stops.
* **No Toasts and no Coin Map lock.** The 2016 pop-up messages and the
  five-minute lock after a Pokerstop were removed at the owner's request;
  do not bring them back. The one cheat left is tapping the settings
  title for 100 coins (`settings.java`).
* **Pokerstops 8 to 10** stand at the Eiffel Tower, the Statue of Liberty
  and the Sydney Opera House. In 2016 they were at private addresses and
  were moved for privacy. Do not move them back and do not add places that
  belong to private people.
* **No personal data.** The README, the help screen and the code comments
  name no team members. Do not add people's names, course codes, addresses,
  email addresses or paths from someone's computer.
* **Full-screen backgrounds are in `res/drawable-nodpi`** (`bg__*`,
  `game__roulette_table`). In `res/drawable` Android takes them for mdpi and
  enlarges them for the screen's density: on a 420 dpi phone a 720x1282
  background then takes about 24 MB instead of 3.5 MB. Put new full-screen
  backgrounds there too.
* **Cards and chips stay in `res/drawable`.** They are `ImageView` and
  `ImageButton` images whose on-screen size depends on that scaling; moving
  them would make them smaller. A card takes about 9.5 MB on a 420 dpi phone, but only a few are
  shown at a time.
* **Going back to the menu or the roulette screen uses
  `FLAG_ACTIVITY_CLEAR_TOP`.** Without it every trip opened another copy of
  the screen with its background, and memory grew until the phone froze.
  `game.onCreate` reads static fields (`input1`/`Input1`,
  `input2`/`Input2`) that `game_roulette_table` sets right after
  `startActivity`. That works because the start is asynchronous and
  `CLEAR_TOP` without `SINGLE_TOP` creates `game` anew. Adding
  `FLAG_ACTIVITY_SINGLE_TOP` or `launchMode="singleTop"` would skip
  `onCreate` and the stake would no longer show, unless that code moves to
  `onNewIntent`.
* `main` registers its location receiver in `onResume` and releases it in
  `onDestroy`. Since `CLEAR_TOP` creates a new `main` each time, that pairs
  up.
* Exit (`main_button_exit`) calls `finishAffinity()` and then
  `System.exit`.

## Running and testing on a device

* The Coin Map needs location and internet; the menu's location dialog needs Google Play services. To put the emulator next to the three city-centre stops: `adb emu geo fix 9.1730 48.7740` (longitude first). Grant location
  without the dialog:
  `adb shell pm grant wolffbe.rou4u android.permission.ACCESS_FINE_LOCATION`
  (and `ACCESS_COARSE_LOCATION`). When location accuracy is off, the menu
  shows Google's "Location Accuracy" dialog; "No thanks" closes it.
* Start: `adb shell am start -n wolffbe.rou4u/.launch` (3 s splash screen).
* Button IDs for driving the app with `adb exec-out uiautomator dump
  /dev/tty` and `adb shell input tap`: `main_button_play`, `_coin_map`,
  `_scoreboard`, `_help`, `_settings`, `_exit`; `game_button_set` (to the
  betting table), `game_button_spin_it`, `game_button_back`;
  `game_roulette_table_button_confirm`, `_back` and the chips `_zehn`,
  `_fuenfzig`, `_hundert`, `_fuenfhundert`; `help_button_back`;
  `scoreboard_button_back`.
* To check memory: count the app's entries in
  `adb shell dumpsys activity activities` and read
  `adb shell dumpsys meminfo wolffbe.rou4u`. With the fix, on a 420 dpi
  emulator: the menu alone is 1 screen and about 49 MB; after 6 trips
  between roulette and the betting table, 2 screens and about 58 MB; back
  in the menu after trips to Help and Scoreboard, 1 screen and about 59 MB;
  no crashes. If the number of screens grows with each trip, the
  `CLEAR_TOP` flags are gone.
* An emulator that shows a white screen while adb stays `offline` is usually
  short of memory on the computer. Restoring a quick-boot snapshot then
  freezes; free memory and cold-boot it.

## Credits and licences

The README's Credits section lists the image sources and the code links of
2016. Some 2016 images have no clear licence: two Pokerstop backgrounds come
from websites, and stops 3 and 6 have no listed source. Do not add images
without noting their source and licence there; to replace a doubtful one,
use a freely licensed image (Wikimedia Commons, CC0), as was done for
stops 8 to 10.

## Line endings

Text files are stored with LF. On Windows git checks them out with CRLF.
`gradlew` must stay LF and `*.bat` CRLF (see `.gitattributes`). Do not mix
line endings within a file.
