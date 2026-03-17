package in.edu.vpt.activity;

import android.content.Context;
import android.content.SharedPreferences;

public class UserSession {
    private static final String PREF_NAME = "UserSession";
    private static final String KEY_EMAIL = "email";
    private static SharedPreferences pref;
    private static SharedPreferences.Editor editor;

    public static void init(Context context) {
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    public static void login(String email) {
        editor.putString(KEY_EMAIL, email);
        editor.commit();
    }

    public static String getEmail() {
        return pref.getString(KEY_EMAIL, "");
    }

    public static void logout() {
        editor.clear();
        editor.commit();
    }

    public static boolean isLoggedIn() {
        return !getEmail().isEmpty();
    }
}