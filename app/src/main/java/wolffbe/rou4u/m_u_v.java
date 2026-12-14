package wolffbe.rou4u;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

import static android.content.Context.MODE_PRIVATE;
import static java.lang.Long.valueOf;

//Diese Klasse beinhaltet globale Variablen und Funktionen.
//SharedPreferences sorgen dafür, dass Variablen persistent gespeichert werden können.

public class m_u_v {

    //Deklaration und Initialisierung globaler Variablen

    private static int cachedpokerstop;

    private static SimpleDateFormat format = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");

    private static String s_currenttime;
    private static long s_unlocktimesec;
    private static long s_unlocktimemin;
    private static long diffSeconds;
    private static long diffMinutes;
    private static boolean lockon = false;

    private static int currentcoins;

    private static String cardset;
    private static int cardnumber;
    private static boolean g_lock;
    private static int cachedcoins;

    private static boolean cheatLock = false;

    //Check First Start

    public static void checkFirstStart(Context context){

        if(context.getSharedPreferences("PREFERENCE", MODE_PRIVATE).getBoolean("isfirstrun", true)){

            m_u_v.setCachedCoins(context, "0");
            m_u_v.setCoins(context, "500");
            m_u_v.setHighestAmountCoinsOwned(context, "0");
            m_u_v.setHighestAmountCorrectHighLow(context, "0");
            m_u_v.setHighestAmountCorrectRedBlack(context, "0");
            m_u_v.setHighestAmountCorrectSuits(context, "0");
            m_u_v.setAmountTurnsRoulette(context, "0");

            context.getSharedPreferences("PREFERENCE", MODE_PRIVATE).edit()
                    .putBoolean("isfirstrun", false).commit();
        }
    }

    //Coins (Getter und Setter des "Kontostands")

    public static void setCoins(Context context, String value){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("Coins", value);
        editor.commit();
    }

    public static String getCoins(Context context){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        return sharedPreferences.getString("Coins", "");
    }

    //Cached Coins (Getter und Setter des "Kontostands" während des Minigames)

    public static void setCachedCoins(Context context, String value){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("CachedCoins", value);
        editor.commit();
    }

    public static String getCachedCoins(Context context){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        return sharedPreferences.getString("CachedCoins", "");
    }

    //Pokerstop (Getter und Setter für den Pokerstop, "setPokerstopBackground()" setzt den Hintergrund)

    public static int getCachedpokerstop() {
        return cachedpokerstop;
    }

    public static void setCachedpokerstop(int pokerstop) {
        m_u_v.cachedpokerstop = pokerstop;
    }

    public static void setPokerstopBackground(RelativeLayout layout){
        if(m_u_v.getCachedpokerstop()==1){
            layout.setBackgroundResource(R.drawable.bg__coin_map_pokerstop_1_bg);
        }
        else if(m_u_v.getCachedpokerstop()==2){
            layout.setBackgroundResource(R.drawable.bg__coin_map_pokerstop_2_bg);
        }
        else if(m_u_v.getCachedpokerstop()==3){
            layout.setBackgroundResource(R.drawable.bg__coin_map_pokerstop_3_bg);
        }
        else if(m_u_v.getCachedpokerstop()==4){
            layout.setBackgroundResource(R.drawable.bg__coin_map_pokerstop_4_bg);
        }
        else if(m_u_v.getCachedpokerstop()==5){
            layout.setBackgroundResource(R.drawable.bg__coin_map_pokerstop_5_bg);
        }
        else if(m_u_v.getCachedpokerstop()==6){
            layout.setBackgroundResource(R.drawable.bg__coin_map_pokerstop_6_bg);
        }
        else if(m_u_v.getCachedpokerstop()==7){
            layout.setBackgroundResource(R.drawable.bg__coin_map_pokerstop_7_bg);
        }
        else if(m_u_v.getCachedpokerstop()==8){
            layout.setBackgroundResource(R.drawable.bg__coin_map_pokerstop_8_bg);
        }
        else if(m_u_v.getCachedpokerstop()==9){
            layout.setBackgroundResource(R.drawable.bg__coin_map_pokerstop_9_bg);
        }
        else if(m_u_v.getCachedpokerstop()==10){
            layout.setBackgroundResource(R.drawable.bg__coin_map_pokerstop_10_bg);
        }
        else{
            layout.setBackgroundResource(R.drawable.bg__main_bg);
        }

    }

    //Scoreboard (Getter und Setter für die Highscore-Werte)

    public static void setAmountTurnsRoulette(Context context, String value){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("AmountTurnsRoulette", value);
        editor.commit();
    }

    public static String getAmountTurnsRoulette(Context context){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        return sharedPreferences.getString("AmountTurnsRoulette", "");
    }

    public static void setHighestAmountCoinsOwned(Context context, String value){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("HighestAmountCoinsOwned", value);
        editor.commit();
    }

    public static String getHighestAmountCoinsOwned(Context context){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        return sharedPreferences.getString("HighestAmountCoinsOwned", "");
    }

    public static void setHighestAmountCorrectHighLow(Context context, String value){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("HighestAmountCorrectHighLow", value);
        editor.commit();
    }

    public static String getHighestAmountCorrectHighLow(Context context){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        return sharedPreferences.getString("HighestAmountCorrectHighLow", "");
    }

    public static void setHighestAmountCorrectRedBlack(Context context, String value){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("HighestAmountCorrectRedBlack", value);
        editor.commit();
    }

    public static String getHighestAmountCorrectRedBlack(Context context){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        return sharedPreferences.getString("HighestAmountCorrectRedBlack", "");
    }

    public static void setHighestAmountCorrectSuits(Context context, String value){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("HighestAmountCorrectSuits", value);
        editor.commit();
    }

    public static String getHighestAmountCorrectSuits(Context context){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        return sharedPreferences.getString("HighestAmountCorrectSuits", "");
    }

    //Lock (für Coin Map)

        //Getter und Setter für die Zeitsperre

    public static void setLock(Context context){
        setTimeLocked(context, format.format(new Date()));
        lockon = true;
    }

    public static void setTimeLocked(Context context, String value){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("TimeLocked", value);
        editor.commit();
    }

    public static String getTimeLocked(Context context){
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        return sharedPreferences.getString("TimeLocked", "");
    }

        //"isLockon()" prüft, ob die Coin Map verfügbar ist oder nicht

    public static boolean isLockon(Context context){
        s_currenttime = format.format(new Date());

        Date d1 = null;
        Date d2 = null;

        try {
            d1 = format.parse(getTimeLocked(context));
            d2 = format.parse(s_currenttime);

            long diff = d2.getTime() - d1.getTime();

            //Setzen der Minuten und Sekunden bis Coin Map verfügbar
            diffSeconds = 59 - diff / 1000 % 60;
            diffMinutes = 4 - diff / (60 * 1000) % 60;

            s_unlocktimemin = valueOf(diffMinutes);
            s_unlocktimesec = valueOf(diffSeconds);

            if(diffMinutes>=0&&diffSeconds>-2.5){
                lockon = true;
            }
            else{
                lockon = false;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        if(cheatLock==true){
            lockon=false;
            cheatLock=false;
        }

        return lockon;
    }

    public static void unlockLock(){
        cheatLock = true;
    }

    public static String getTimeUntilUnlock(){
        return Long.toString(s_unlocktimemin) + " minutes and " + Long.toString(s_unlocktimesec) + " seconds!";
    }

    public static long getDiffSeconds(){
        return diffSeconds;
    }

    //Minigames

        //Getter und Setter für das Kartenset

    public static void setCardSet(){
        Random r = new Random();
        int value = r.nextInt(5 - 1) + 1;

        if(value==1){
            cardset = "Hearts";
        }
        else if(value==2){
            cardset = "Spades";
        }
        else if(value==3){
            cardset = "Clubs";
        }
        else if(value==4){
            cardset = "Diamonds";
        }
    }

    public static String getCardset(){
        return cardset;
    }

        //Getter und Setter für die Kartennummer

    public static void setCardNumber(){
        Random r = new Random();
        cardnumber = r.nextInt(14 - 1) + 1;
    }

    public static int getCardnumber(){
        return cardnumber;
    }

        //Setzen des Kartenbildes

    public static void setCard(ImageView card){
        if(m_u_v.getCardset().equals("Hearts")&& m_u_v.getCardnumber()==1){
            card.setImageResource(R.drawable.cards__2_of_hearts);
        }
        else if(m_u_v.getCardset().equals("Hearts")&& m_u_v.getCardnumber()==2){
            card.setImageResource(R.drawable.cards__3_of_hearts);
        }
        else if(m_u_v.getCardset().equals("Hearts")&& m_u_v.getCardnumber()==3){
            card.setImageResource(R.drawable.cards__4_of_hearts);
        }
        else if(m_u_v.getCardset().equals("Hearts")&& m_u_v.getCardnumber()==4){
            card.setImageResource(R.drawable.cards__5_of_hearts);
        }
        else if(m_u_v.getCardset().equals("Hearts")&& m_u_v.getCardnumber()==5){
            card.setImageResource(R.drawable.cards__6_of_hearts);
        }
        else if(m_u_v.getCardset().equals("Hearts")&& m_u_v.getCardnumber()==6){
            card.setImageResource(R.drawable.cards__7_of_hearts);
        }
        else if(m_u_v.getCardset().equals("Hearts")&& m_u_v.getCardnumber()==7){
            card.setImageResource(R.drawable.cards__8_of_hearts);
        }
        else if(m_u_v.getCardset().equals("Hearts")&& m_u_v.getCardnumber()==8){
            card.setImageResource(R.drawable.cards__9_of_hearts);
        }
        else if(m_u_v.getCardset().equals("Hearts")&& m_u_v.getCardnumber()==9){
            card.setImageResource(R.drawable.cards__10_of_hearts);
        }
        else if(m_u_v.getCardset().equals("Hearts")&& m_u_v.getCardnumber()==10){
            card.setImageResource(R.drawable.cards__jack_of_hearts);
        }
        else if(m_u_v.getCardset().equals("Hearts")&& m_u_v.getCardnumber()==11){
            card.setImageResource(R.drawable.cards__queen_of_hearts);
        }
        else if(m_u_v.getCardset().equals("Hearts")&& m_u_v.getCardnumber()==12){
            card.setImageResource(R.drawable.cards__king_of_hearts);
        }
        else if(m_u_v.getCardset().equals("Hearts")&& m_u_v.getCardnumber()==13){
            card.setImageResource(R.drawable.cards__ace_of_hearts);
        }

        else if(m_u_v.getCardset().equals("Spades")&& m_u_v.getCardnumber()==1){
            card.setImageResource(R.drawable.cards__2_of_spades);
        }
        else if(m_u_v.getCardset().equals("Spades")&& m_u_v.getCardnumber()==2){
            card.setImageResource(R.drawable.cards__3_of_spades);
        }
        else if(m_u_v.getCardset().equals("Spades")&& m_u_v.getCardnumber()==3){
            card.setImageResource(R.drawable.cards__4_of_spades);
        }
        else if(m_u_v.getCardset().equals("Spades")&& m_u_v.getCardnumber()==4){
            card.setImageResource(R.drawable.cards__5_of_spades);
        }
        else if(m_u_v.getCardset().equals("Spades")&& m_u_v.getCardnumber()==5){
            card.setImageResource(R.drawable.cards__6_of_spades);
        }
        else if(m_u_v.getCardset().equals("Spades")&& m_u_v.getCardnumber()==6){
            card.setImageResource(R.drawable.cards__7_of_spades);
        }
        else if(m_u_v.getCardset().equals("Spades")&& m_u_v.getCardnumber()==7){
            card.setImageResource(R.drawable.cards__8_of_spades);
        }
        else if(m_u_v.getCardset().equals("Spades")&& m_u_v.getCardnumber()==8){
            card.setImageResource(R.drawable.cards__9_of_spades);
        }
        else if(m_u_v.getCardset().equals("Spades")&& m_u_v.getCardnumber()==9){
            card.setImageResource(R.drawable.cards__10_of_spades);
        }
        else if(m_u_v.getCardset().equals("Spades")&& m_u_v.getCardnumber()==10){
            card.setImageResource(R.drawable.cards__jack_of_spades);
        }
        else if(m_u_v.getCardset().equals("Spades")&& m_u_v.getCardnumber()==11){
            card.setImageResource(R.drawable.cards__queen_of_spades);
        }
        else if(m_u_v.getCardset().equals("Spades")&& m_u_v.getCardnumber()==12){
            card.setImageResource(R.drawable.cards__king_of_spades);
        }
        else if(m_u_v.getCardset().equals("Spades")&& m_u_v.getCardnumber()==13){
            card.setImageResource(R.drawable.cards__ace_of_spades);
        }

        else if(m_u_v.getCardset().equals("Clubs")&& m_u_v.getCardnumber()==1){
            card.setImageResource(R.drawable.cards__2_of_clubs);
        }
        else if(m_u_v.getCardset().equals("Clubs")&& m_u_v.getCardnumber()==2){
            card.setImageResource(R.drawable.cards__3_of_clubs);
        }
        else if(m_u_v.getCardset().equals("Clubs")&& m_u_v.getCardnumber()==3){
            card.setImageResource(R.drawable.cards__4_of_clubs);
        }
        else if(m_u_v.getCardset().equals("Clubs")&& m_u_v.getCardnumber()==4){
            card.setImageResource(R.drawable.cards__5_of_clubs);
        }
        else if(m_u_v.getCardset().equals("Clubs")&& m_u_v.getCardnumber()==5){
            card.setImageResource(R.drawable.cards__6_of_clubs);
        }
        else if(m_u_v.getCardset().equals("Clubs")&& m_u_v.getCardnumber()==6){
            card.setImageResource(R.drawable.cards__7_of_clubs);
        }
        else if(m_u_v.getCardset().equals("Clubs")&& m_u_v.getCardnumber()==7){
            card.setImageResource(R.drawable.cards__8_of_clubs);
        }
        else if(m_u_v.getCardset().equals("Clubs")&& m_u_v.getCardnumber()==8){
            card.setImageResource(R.drawable.cards__9_of_clubs);
        }
        else if(m_u_v.getCardset().equals("Clubs")&& m_u_v.getCardnumber()==9){
            card.setImageResource(R.drawable.cards__10_of_clubs);
        }
        else if(m_u_v.getCardset().equals("Clubs")&& m_u_v.getCardnumber()==10){
            card.setImageResource(R.drawable.cards__jack_of_clubs);
        }
        else if(m_u_v.getCardset().equals("Clubs")&& m_u_v.getCardnumber()==11){
            card.setImageResource(R.drawable.cards__queen_of_clubs);
        }
        else if(m_u_v.getCardset().equals("Clubs")&& m_u_v.getCardnumber()==12){
            card.setImageResource(R.drawable.cards__king_of_clubs);
        }
        else if(m_u_v.getCardset().equals("Clubs")&& m_u_v.getCardnumber()==13){
            card.setImageResource(R.drawable.cards__ace_of_clubs);
        }

        else if(m_u_v.getCardset().equals("Diamonds")&& m_u_v.getCardnumber()==1){
            card.setImageResource(R.drawable.cards__2_of_diamonds);
        }
        else if(m_u_v.getCardset().equals("Diamonds")&& m_u_v.getCardnumber()==2){
            card.setImageResource(R.drawable.cards__3_of_diamonds);
        }
        else if(m_u_v.getCardset().equals("Diamonds")&& m_u_v.getCardnumber()==3){
            card.setImageResource(R.drawable.cards__4_of_diamonds);
        }
        else if(m_u_v.getCardset().equals("Diamonds")&& m_u_v.getCardnumber()==4){
            card.setImageResource(R.drawable.cards__5_of_diamonds);
        }
        else if(m_u_v.getCardset().equals("Diamonds")&& m_u_v.getCardnumber()==5){
            card.setImageResource(R.drawable.cards__6_of_diamonds);
        }
        else if(m_u_v.getCardset().equals("Diamonds")&& m_u_v.getCardnumber()==6){
            card.setImageResource(R.drawable.cards__7_of_diamonds);
        }
        else if(m_u_v.getCardset().equals("Diamonds")&& m_u_v.getCardnumber()==7){
            card.setImageResource(R.drawable.cards__8_of_diamonds);
        }
        else if(m_u_v.getCardset().equals("Diamonds")&& m_u_v.getCardnumber()==8){
            card.setImageResource(R.drawable.cards__9_of_diamonds);
        }
        else if(m_u_v.getCardset().equals("Diamonds")&& m_u_v.getCardnumber()==9){
            card.setImageResource(R.drawable.cards__10_of_diamonds);
        }
        else if(m_u_v.getCardset().equals("Diamonds")&& m_u_v.getCardnumber()==10){
            card.setImageResource(R.drawable.cards__jack_of_diamonds);
        }
        else if(m_u_v.getCardset().equals("Diamonds")&& m_u_v.getCardnumber()==11){
            card.setImageResource(R.drawable.cards__queen_of_diamonds);
        }
        else if(m_u_v.getCardset().equals("Diamonds")&& m_u_v.getCardnumber()==12){
            card.setImageResource(R.drawable.cards__king_of_diamonds);
        }
        else if(m_u_v.getCardset().equals("Diamonds")&& m_u_v.getCardnumber()==13){
            card.setImageResource(R.drawable.cards__ace_of_diamonds);
        }
        else{
            card.setImageResource(R.drawable.cards__back);
        }
    }

        //Getter und Setter der Minigame-Sperre

    public static void setMinigameLock(boolean lock){
        g_lock = lock;
    }

    public static boolean getMinigameLock(){
        return g_lock;
    }

        //Getter und Setter des Minigame-Gewinns

    public static void setSessionWin(int win){
        cachedcoins = win;
    }

    public static void setSessionWin(int win, Context context){
        cachedcoins = cachedcoins + win;
        setCachedCoins(context, Integer.toString(cachedcoins));
    }

        //Setter des endgültigen Gewinns und Übertragung auf Spielstand

    public static void setWinFinal(Context context){
        currentcoins = Integer.valueOf(getCoins(context));
        cachedcoins = Integer.valueOf(getCachedCoins(context));
        currentcoins = currentcoins + cachedcoins;
        m_u_v.setCoins(context, Integer.toString(currentcoins));
    }

        //Animation des Kartenwechsels

    public static void cardAnimation(ImageView card){
        ObjectAnimator flipfront = ObjectAnimator.ofFloat(card, "rotationY", 0f, 180f);
        flipfront.setDuration(200);
        flipfront.start();
        ObjectAnimator flipback = ObjectAnimator.ofFloat(card, "rotationY", 180f, 0f);
        flipback.setDuration(200);
        flipback.start();
    }
}

//Quellen (erstmalige Verwendung):
//https://stackoverflow.com/questions/23024831/android-shared-preferences-example
//https://stackoverflow.com/questions/7913264/compare-two-timestamp-in-java
//https://stackoverflow.com/questions/1854924/how-to-convert-cast-long-to-string
//https://www.mkyong.com/java/how-to-calculate-date-time-difference-in-java/
//https://mega.nz/#!Jc5FRDLJ!1UlMbrHGi9j3vfwJ5mNpmvxeAnLdeFqCdO7D-2tA7W8
//https://www.sitepoint.com/store-user-data-using-simple-text-files-and-apis-in-android/
//https://stackoverflow.com/questions/8077530/android-get-current-timestamp
//http://www.journaldev.com/9383/android-internal-storage-example-tutorial
//https://stackoverflow.com/questions/1944656/android-global-variable
//https://www.youtube.com/watch?v=wc_v3edv3TA
