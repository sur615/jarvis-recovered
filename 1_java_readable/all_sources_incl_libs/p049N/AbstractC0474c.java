package p049N;

import android.icu.util.ULocale;
import java.util.Locale;

/* renamed from: N.c */
/* loaded from: classes.dex */
public abstract class AbstractC0474c {
    /* renamed from: a */
    public static ULocale m1057a(Object obj) {
        return ULocale.addLikelySubtags((ULocale) obj);
    }

    /* renamed from: b */
    public static ULocale m1058b(Locale locale) {
        return ULocale.forLocale(locale);
    }

    /* renamed from: c */
    public static String m1059c(Object obj) {
        return ((ULocale) obj).getScript();
    }
}
