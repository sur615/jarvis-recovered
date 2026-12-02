package p051O;

import java.util.Locale;

/* renamed from: O.e */
/* loaded from: classes.dex */
public abstract class AbstractC0485e {

    /* renamed from: a */
    public static final Object f1780a = new Object();

    /* renamed from: b */
    public static char[] f1781b = new char[24];

    /* renamed from: a */
    public static void m1092a(String str, boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: b */
    public static void m1093b(int i, int i3, int i4, String str) {
        if (i < i3) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i3 + ", " + i4 + "] (too low)");
        }
        if (i <= i4) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i3 + ", " + i4 + "] (too high)");
    }

    /* renamed from: c */
    public static void m1094c(int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: d */
    public static void m1095d(String str, Object obj) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: e */
    public static void m1096e(long j, StringBuilder sb) {
        synchronized (f1780a) {
            sb.append(f1781b, 0, m1097f(j));
        }
    }

    /* renamed from: f */
    public static int m1097f(long j) {
        char c3;
        int i;
        int i3;
        int i4;
        int i5;
        if (f1781b.length < 0) {
            f1781b = new char[0];
        }
        char[] cArr = f1781b;
        if (j == 0) {
            cArr[0] = '0';
            return 1;
        }
        if (j > 0) {
            c3 = '+';
        } else {
            j = -j;
            c3 = '-';
        }
        int i6 = (int) (j % 1000);
        int floor = (int) Math.floor(j / 1000);
        if (floor > 86400) {
            i = floor / 86400;
            floor -= 86400 * i;
        } else {
            i = 0;
        }
        if (floor > 3600) {
            i3 = floor / 3600;
            floor -= i3 * 3600;
        } else {
            i3 = 0;
        }
        if (floor > 60) {
            int i7 = floor / 60;
            i4 = floor - (i7 * 60);
            i5 = i7;
        } else {
            i4 = floor;
            i5 = 0;
        }
        cArr[0] = c3;
        int m1098g = m1098g(cArr, i, 'd', 1, false, 0);
        int m1098g2 = m1098g(cArr, i3, 'h', m1098g, m1098g != 1, 0);
        int m1098g3 = m1098g(cArr, i5, 'm', m1098g2, m1098g2 != 1, 0);
        int m1098g4 = m1098g(cArr, i6, 'm', m1098g(cArr, i4, 's', m1098g3, m1098g3 != 1, 0), true, 0);
        cArr[m1098g4] = 's';
        return m1098g4 + 1;
    }

    /* renamed from: g */
    public static int m1098g(char[] cArr, int i, char c3, int i3, boolean z2, int i4) {
        int i5;
        if (!z2 && i <= 0) {
            return i3;
        }
        if ((!z2 || i4 < 3) && i <= 99) {
            i5 = i3;
        } else {
            int i6 = i / 100;
            cArr[i3] = (char) (i6 + 48);
            i5 = i3 + 1;
            i -= i6 * 100;
        }
        if ((z2 && i4 >= 2) || i > 9 || i3 != i5) {
            int i7 = i / 10;
            cArr[i5] = (char) (i7 + 48);
            i5++;
            i -= i7 * 10;
        }
        cArr[i5] = (char) (i + 48);
        cArr[i5 + 1] = c3;
        return i5 + 2;
    }
}
