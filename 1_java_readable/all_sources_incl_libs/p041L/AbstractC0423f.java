package p041L;

import java.util.Locale;
import p049N.AbstractC0474c;

/* renamed from: L.f */
/* loaded from: classes.dex */
public abstract class AbstractC0423f {

    /* renamed from: a */
    public static final Locale[] f1494a = {new Locale("en", "XA"), new Locale("ar", "XB")};

    /* renamed from: a */
    public static Locale m1017a(String str) {
        return Locale.forLanguageTag(str);
    }

    /* renamed from: b */
    public static boolean m1018b(Locale locale, Locale locale2) {
        if (locale.equals(locale2)) {
            return true;
        }
        if (!locale.getLanguage().equals(locale2.getLanguage())) {
            return false;
        }
        Locale[] localeArr = f1494a;
        int length = localeArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                for (Locale locale3 : localeArr) {
                    if (!locale3.equals(locale2)) {
                    }
                }
                String m1059c = AbstractC0474c.m1059c(AbstractC0474c.m1057a(AbstractC0474c.m1058b(locale)));
                if (!m1059c.isEmpty()) {
                    return m1059c.equals(AbstractC0474c.m1059c(AbstractC0474c.m1057a(AbstractC0474c.m1058b(locale2))));
                }
                String country = locale.getCountry();
                return country.isEmpty() || country.equals(locale2.getCountry());
            }
            if (localeArr[i].equals(locale)) {
                break;
            }
            i++;
        }
        return false;
    }
}
