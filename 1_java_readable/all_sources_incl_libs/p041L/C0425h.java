package p041L;

import java.util.Locale;

/* renamed from: L.h */
/* loaded from: classes.dex */
public final class C0425h {

    /* renamed from: b */
    public static final C0425h f1495b = new C0425h(new C0426i(AbstractC0424g.m1019a(new Locale[0])));

    /* renamed from: a */
    public final C0426i f1496a;

    public C0425h(C0426i c0426i) {
        this.f1496a = c0426i;
    }

    /* renamed from: a */
    public static C0425h m1022a(String str) {
        if (str == null || str.isEmpty()) {
            return f1495b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = AbstractC0423f.m1017a(split[i]);
        }
        return new C0425h(new C0426i(AbstractC0424g.m1019a(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0425h) {
            if (this.f1496a.equals(((C0425h) obj).f1496a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1496a.f1497a.hashCode();
    }

    public final String toString() {
        return this.f1496a.f1497a.toString();
    }
}
