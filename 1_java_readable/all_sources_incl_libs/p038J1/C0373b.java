package p038J1;

import android.content.SharedPreferences;
import android.util.Log;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC1547i;
import p020F.C0201d;
import p142n0.SharedPreferencesC1873b;
import p142n0.SharedPreferencesEditorC1872a;
import p151p1.C1935d;
import p163s2.AbstractC2049j;

/* renamed from: J1.b */
/* loaded from: classes.dex */
public final class C0373b {

    /* renamed from: a */
    public final SharedPreferences f1314a;

    /* renamed from: b */
    public final SharedPreferencesC1873b f1315b;

    /* renamed from: c */
    public final C1935d f1316c;

    public C0373b(JarvisApp jarvisApp) {
        SharedPreferencesC1873b sharedPreferencesC1873b;
        String string;
        SharedPreferences sharedPreferences = jarvisApp.getSharedPreferences("jarvis_prefs", 0);
        AbstractC1547i.m3504d("getSharedPreferences(...)", sharedPreferences);
        this.f1314a = sharedPreferences;
        try {
            C0201d c0201d = new C0201d(jarvisApp.getApplicationContext());
            c0201d.m515f();
            sharedPreferencesC1873b = SharedPreferencesC1873b.m4132a(jarvisApp.getApplicationContext(), "jarvis_secure_api_prefs", c0201d.m512b());
        } catch (Exception e) {
            Log.e("AppPreferences", "Secure API-key storage could not be initialized", e);
            sharedPreferencesC1873b = null;
        }
        this.f1315b = sharedPreferencesC1873b;
        this.f1316c = new C1935d();
        SharedPreferences sharedPreferences2 = this.f1314a;
        String string2 = sharedPreferences2.getString("key_api_key", null);
        String obj = string2 != null ? AbstractC2049j.m4303h1(string2).toString() : null;
        obj = obj == null ? GeminiConstants.RELEASE_API_KEY : obj;
        if (obj.length() != 0) {
            if (sharedPreferencesC1873b == null) {
                sharedPreferences2.edit().remove("key_api_key").commit();
            } else {
                try {
                    String string3 = sharedPreferencesC1873b.getString("key_api_key", null);
                    if (string3 != null) {
                        if (string3.length() == 0) {
                        }
                        string = sharedPreferencesC1873b.getString("key_api_key", null);
                        if (string != null && string.length() != 0) {
                            sharedPreferences2.edit().remove("key_api_key").commit();
                        }
                    }
                    SharedPreferencesEditorC1872a sharedPreferencesEditorC1872a = (SharedPreferencesEditorC1872a) sharedPreferencesC1873b.edit();
                    sharedPreferencesEditorC1872a.putString("key_api_key", obj);
                    if (!sharedPreferencesEditorC1872a.commit()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    string = sharedPreferencesC1873b.getString("key_api_key", null);
                    if (string != null) {
                        sharedPreferences2.edit().remove("key_api_key").commit();
                    }
                } catch (Exception e3) {
                    Log.e("AppPreferences", "Legacy API-key migration to encrypted storage failed", e3);
                }
            }
        }
        String string4 = this.f1314a.getString("key_model", null);
        if (string4 == null || !GeminiConstants.INSTANCE.getSUPPORTED_MODELS().contains(string4)) {
            this.f1314a.edit().putString("key_model", "models/gemini-3.1-flash-live-preview").apply();
        }
    }

    /* renamed from: a */
    public final String m778a() {
        SharedPreferences sharedPreferences = this.f1314a;
        String string = sharedPreferences.getString("key_model", "models/gemini-3.1-flash-live-preview");
        if (string == null) {
            string = "models/gemini-3.1-flash-live-preview";
        }
        if (GeminiConstants.INSTANCE.getSUPPORTED_MODELS().contains(string)) {
            return string;
        }
        sharedPreferences.edit().putString("key_model", "models/gemini-3.1-flash-live-preview").apply();
        return "models/gemini-3.1-flash-live-preview";
    }

    /* renamed from: b */
    public final String m779b() {
        String string;
        String obj;
        SharedPreferencesC1873b sharedPreferencesC1873b = this.f1315b;
        return (sharedPreferencesC1873b == null || (string = sharedPreferencesC1873b.getString("key_api_key", GeminiConstants.RELEASE_API_KEY)) == null || (obj = AbstractC2049j.m4303h1(string).toString()) == null) ? GeminiConstants.RELEASE_API_KEY : obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        if (r0.equals("dark") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (r0.equals("emerald_obsidian") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r0.equals("midnight_onyx") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001f, code lost:
    
        if (r0.equals("cyberpunk_neon") == false) goto L34;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m780c() {
        String string = this.f1314a.getString("key_app_theme", "sunset");
        if (string == null) {
            string = "sunset";
        }
        switch (string.hashCode()) {
            case -2041761456:
                if (string.equals("rose_gold")) {
                    return "sunset";
                }
                return "light";
            case -1349088399:
                if (string.equals("custom")) {
                    return "custom";
                }
                return "light";
            case -1155616435:
                break;
            case -891172202:
                if (string.equals("sunset")) {
                    return "sunset";
                }
                return "light";
            case -710160874:
                break;
            case -281604368:
                string.equals("pearl_white");
                return "light";
            case 112785:
                if (string.equals("red")) {
                    return "red";
                }
                return "light";
            case 3075958:
                break;
            case 102970646:
                string.equals("light");
                return "light";
            case 1550816570:
                break;
            default:
                return "light";
        }
        return "dark";
    }

    /* renamed from: d */
    public final String m781d() {
        String string = this.f1314a.getString("key_custom_theme_color", "#FFFFFF");
        return string == null ? "#FFFFFF" : string;
    }

    /* renamed from: e */
    public final String m782e() {
        String string = this.f1314a.getString("key_daily_routine", GeminiConstants.RELEASE_API_KEY);
        return string == null ? GeminiConstants.RELEASE_API_KEY : string;
    }

    /* renamed from: f */
    public final String m783f() {
        String string = this.f1314a.getString("key_favorite_song", GeminiConstants.RELEASE_API_KEY);
        return string == null ? GeminiConstants.RELEASE_API_KEY : string;
    }

    /* renamed from: g */
    public final String m784g() {
        String string = this.f1314a.getString("key_language", GeminiConstants.DEFAULT_LANGUAGE);
        if (string == null) {
            string = GeminiConstants.DEFAULT_LANGUAGE;
        }
        return AbstractC2049j.m4276G0(string, GeminiConstants.DEFAULT_LANGUAGE, true) ? GeminiConstants.DEFAULT_LANGUAGE : string;
    }

    /* renamed from: h */
    public final float m785h() {
        float f3 = this.f1314a.getFloat("key_owner_voice_threshold", 0.7f);
        if (f3 < 0.6f) {
            return 0.7f;
        }
        return f3;
    }

    /* renamed from: i */
    public final String m786i() {
        String string = this.f1314a.getString("key_personality", GeminiConstants.PERSONALITY_ASSISTANT);
        return string == null ? GeminiConstants.PERSONALITY_ASSISTANT : string;
    }

    /* renamed from: j */
    public final Map m787j() {
        String string = this.f1314a.getString("key_song_counts", null);
        if (string == null) {
            return new LinkedHashMap();
        }
        try {
            Map map = (Map) this.f1316c.m4186b(string, new C0372a().f7514b);
            return map == null ? new LinkedHashMap() : map;
        } catch (Exception unused) {
            return new LinkedHashMap();
        }
    }

    /* renamed from: k */
    public final String m788k() {
        String string = this.f1314a.getString("key_task_overlay_avatar", "ghost");
        return string == null ? "ghost" : string;
    }

    /* renamed from: l */
    public final String m789l() {
        String string = this.f1314a.getString("key_task_overlay_edge", "right");
        return string == null ? "right" : string;
    }

    /* renamed from: m */
    public final String m790m() {
        String string = this.f1314a.getString("key_task_overlay_mode", "always");
        return string == null ? "always" : string;
    }

    /* renamed from: n */
    public final String m791n() {
        SharedPreferences sharedPreferences = this.f1314a;
        String str = GeminiConstants.RELEASE_API_KEY;
        String string = sharedPreferences.getString("key_user_name", GeminiConstants.RELEASE_API_KEY);
        if (string != null) {
            str = string;
        }
        return (AbstractC2049j.m4286Q0(str) || str.equals("Salaam")) ? "jarvisxali" : str;
    }

    /* renamed from: o */
    public final boolean m792o() {
        String string = this.f1314a.getString("key_owner_voice_profile", null);
        return !(string == null || AbstractC2049j.m4286Q0(string));
    }

    /* renamed from: p */
    public final boolean m793p() {
        return this.f1314a.getBoolean("key_owner_voice_enabled", false);
    }

    /* renamed from: q */
    public final boolean m794q() {
        return this.f1314a.getBoolean("key_silent_execution_mode", false);
    }

    /* renamed from: r */
    public final boolean m795r() {
        return this.f1314a.getBoolean("key_task_overlay_enabled", true);
    }

    /* renamed from: s */
    public final void m796s(String str) {
        boolean commit;
        SharedPreferencesC1873b sharedPreferencesC1873b = this.f1315b;
        if (sharedPreferencesC1873b == null) {
            throw new IllegalStateException("Secure API-key storage is unavailable on this device.");
        }
        String obj = AbstractC2049j.m4303h1(str).toString();
        if (obj.length() == 0) {
            SharedPreferencesEditorC1872a sharedPreferencesEditorC1872a = (SharedPreferencesEditorC1872a) sharedPreferencesC1873b.edit();
            sharedPreferencesEditorC1872a.remove("key_api_key");
            commit = sharedPreferencesEditorC1872a.commit();
        } else {
            SharedPreferencesEditorC1872a sharedPreferencesEditorC1872a2 = (SharedPreferencesEditorC1872a) sharedPreferencesC1873b.edit();
            sharedPreferencesEditorC1872a2.putString("key_api_key", obj);
            commit = sharedPreferencesEditorC1872a2.commit();
        }
        if (!commit) {
            throw new IllegalStateException("Could not save API key to encrypted storage.");
        }
    }

    /* renamed from: t */
    public final void m797t(String str) {
        AbstractC1547i.m3505e("value", str);
        String str2 = GeminiConstants.DEFAULT_LANGUAGE;
        if (!AbstractC2049j.m4276G0(str, GeminiConstants.DEFAULT_LANGUAGE, true)) {
            str2 = AbstractC2049j.m4303h1(str).toString();
        }
        this.f1314a.edit().putString("key_language", str2).apply();
    }

    /* renamed from: u */
    public final void m798u(String str) {
        AbstractC1547i.m3505e("value", str);
        this.f1314a.edit().putString("key_user_name", AbstractC2049j.m4303h1(str).toString()).commit();
    }
}
