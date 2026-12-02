package p120h;

import android.content.res.Configuration;
import android.os.LocaleList;
import p041L.C0425h;

/* renamed from: h.u */
/* loaded from: classes.dex */
public abstract class AbstractC1442u {
    /* renamed from: a */
    public static void m3400a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    /* renamed from: b */
    public static C0425h m3401b(Configuration configuration) {
        return C0425h.m1022a(configuration.getLocales().toLanguageTags());
    }

    /* renamed from: c */
    public static void m3402c(C0425h c0425h) {
        LocaleList.setDefault(LocaleList.forLanguageTags(c0425h.f1496a.f1497a.toLanguageTags()));
    }

    /* renamed from: d */
    public static void m3403d(Configuration configuration, C0425h c0425h) {
        configuration.setLocales(LocaleList.forLanguageTags(c0425h.f1496a.f1497a.toLanguageTags()));
    }
}
