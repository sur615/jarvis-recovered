package p120h;

import android.os.PowerManager;
import java.util.Locale;

/* renamed from: h.t */
/* loaded from: classes.dex */
public abstract class AbstractC1441t {
    /* renamed from: a */
    public static boolean m3398a(PowerManager powerManager) {
        return powerManager.isPowerSaveMode();
    }

    /* renamed from: b */
    public static String m3399b(Locale locale) {
        return locale.toLanguageTag();
    }
}
