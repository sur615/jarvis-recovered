package p120h;

import android.app.LocaleManager;
import android.os.LocaleList;

/* renamed from: h.m */
/* loaded from: classes.dex */
public abstract class AbstractC1434m {
    /* renamed from: a */
    public static LocaleList m3391a(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }

    /* renamed from: b */
    public static void m3392b(Object obj, LocaleList localeList) {
        ((LocaleManager) obj).setApplicationLocales(localeList);
    }
}
