package p163s2;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC1547i;
import p007B2.C0073g;
import p010C1.AbstractC0087a;
import p070S2.AbstractC0730a;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0931k;
import p092a.AbstractC0979a;
import p126i2.C1495g;
import p152p2.C1949a;
import p152p2.C1951c;
import p160r2.AbstractC2005i;
import p160r2.C2008l;

/* renamed from: s2.j */
/* loaded from: classes.dex */
public abstract class AbstractC2049j extends AbstractC2057r {
    /* renamed from: G0 */
    public static boolean m4276G0(CharSequence charSequence, CharSequence charSequence2, boolean z2) {
        AbstractC1547i.m3505e("<this>", charSequence);
        AbstractC1547i.m3505e("other", charSequence2);
        if (charSequence2 instanceof String) {
            if (m4284O0(charSequence, (String) charSequence2, 0, z2, 2) < 0) {
                return false;
            }
        } else if (m4282M0(charSequence, charSequence2, 0, charSequence.length(), z2, false) < 0) {
            return false;
        }
        return true;
    }

    /* renamed from: H0 */
    public static boolean m4277H0(CharSequence charSequence, char c3) {
        AbstractC1547i.m3505e("<this>", charSequence);
        return m4283N0(charSequence, c3, 0, false, 2) >= 0;
    }

    /* renamed from: J0 */
    public static boolean m4279J0(CharSequence charSequence, String str) {
        AbstractC1547i.m3505e("<this>", charSequence);
        return charSequence instanceof String ? AbstractC2057r.m4315y0((String) charSequence, str) : m4291V0(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    /* renamed from: K0 */
    public static final int m4280K0(CharSequence charSequence) {
        AbstractC1547i.m3505e("<this>", charSequence);
        return charSequence.length() - 1;
    }

    /* renamed from: L0 */
    public static final int m4281L0(CharSequence charSequence, String str, int i, boolean z2) {
        AbstractC1547i.m3505e("<this>", charSequence);
        AbstractC1547i.m3505e("string", str);
        return (z2 || !(charSequence instanceof String)) ? m4282M0(charSequence, str, i, charSequence.length(), z2, false) : ((String) charSequence).indexOf(str, i);
    }

    /* renamed from: M0 */
    public static final int m4282M0(CharSequence charSequence, CharSequence charSequence2, int i, int i3, boolean z2, boolean z3) {
        C1949a c1949a;
        if (z3) {
            int m4280K0 = m4280K0(charSequence);
            if (i > m4280K0) {
                i = m4280K0;
            }
            if (i3 < 0) {
                i3 = 0;
            }
            c1949a = new C1949a(i, i3, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i3 > length) {
                i3 = length;
            }
            c1949a = new C1951c(i, i3, 1);
        }
        boolean z4 = charSequence instanceof String;
        int i4 = c1949a.f6615d;
        int i5 = c1949a.f6614c;
        int i6 = c1949a.f6613b;
        if (z4 && (charSequence2 instanceof String)) {
            if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
                while (!AbstractC2057r.m4309A0(0, i6, ((String) charSequence2).length(), (String) charSequence2, (String) charSequence, z2)) {
                    if (i6 != i5) {
                        i6 += i4;
                    }
                }
                return i6;
            }
        } else if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
            while (!m4291V0(charSequence2, 0, charSequence, i6, charSequence2.length(), z2)) {
                if (i6 != i5) {
                    i6 += i4;
                }
            }
            return i6;
        }
        return -1;
    }

    /* renamed from: N0 */
    public static int m4283N0(CharSequence charSequence, char c3, int i, boolean z2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        AbstractC1547i.m3505e("<this>", charSequence);
        return (z2 || !(charSequence instanceof String)) ? m4285P0(charSequence, new char[]{c3}, i, z2) : ((String) charSequence).indexOf(c3, i);
    }

    /* renamed from: O0 */
    public static /* synthetic */ int m4284O0(CharSequence charSequence, String str, int i, boolean z2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return m4281L0(charSequence, str, i, z2);
    }

    /* renamed from: P0 */
    public static final int m4285P0(CharSequence charSequence, char[] cArr, int i, boolean z2) {
        AbstractC1547i.m3505e("<this>", charSequence);
        if (!z2 && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i);
        }
        if (i < 0) {
            i = 0;
        }
        int m4280K0 = m4280K0(charSequence);
        if (i > m4280K0) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(i);
            for (char c3 : cArr) {
                if (AbstractC0730a.m1592t(c3, charAt, z2)) {
                    return i;
                }
            }
            if (i == m4280K0) {
                return -1;
            }
            i++;
        }
    }

    /* renamed from: Q0 */
    public static boolean m4286Q0(CharSequence charSequence) {
        AbstractC1547i.m3505e("<this>", charSequence);
        for (int i = 0; i < charSequence.length(); i++) {
            if (!AbstractC0730a.m1558E(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: R0 */
    public static char m4287R0(CharSequence charSequence) {
        AbstractC1547i.m3505e("<this>", charSequence);
        if (charSequence.length() != 0) {
            return charSequence.charAt(m4280K0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* renamed from: S0 */
    public static int m4288S0(String str, char c3, int i, int i3) {
        if ((i3 & 2) != 0) {
            i = m4280K0(str);
        }
        AbstractC1547i.m3505e("<this>", str);
        return str.lastIndexOf(c3, i);
    }

    /* renamed from: T0 */
    public static final List m4289T0(String str) {
        AbstractC1547i.m3505e("<this>", str);
        return AbstractC2005i.m4232v0(new C1495g(m4290U0(str, new String[]{"\r\n", "\n", "\r"}, false, 0), new C0073g(2, str), 3));
    }

    /* renamed from: U0 */
    public static C2042c m4290U0(String str, String[] strArr, boolean z2, int i) {
        m4294Y0(i);
        return new C2042c(str, 0, i, new C2058s(AbstractC0928h.m1899U(strArr), z2, 1));
    }

    /* renamed from: V0 */
    public static final boolean m4291V0(CharSequence charSequence, int i, CharSequence charSequence2, int i3, int i4, boolean z2) {
        AbstractC1547i.m3505e("<this>", charSequence);
        AbstractC1547i.m3505e("other", charSequence2);
        if (i3 < 0 || i < 0 || i > charSequence.length() - i4 || i3 > charSequence2.length() - i4) {
            return false;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            if (!AbstractC0730a.m1592t(charSequence.charAt(i + i5), charSequence2.charAt(i3 + i5), z2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: W0 */
    public static String m4292W0(String str, String str2) {
        AbstractC1547i.m3505e("prefix", str2);
        if (!AbstractC2057r.m4312D0(str, str2, false)) {
            return str;
        }
        String substring = str.substring(str2.length());
        AbstractC1547i.m3504d("substring(...)", substring);
        return substring;
    }

    /* renamed from: X0 */
    public static String m4293X0(String str, String str2) {
        if (!m4279J0(str, str2)) {
            return str;
        }
        String substring = str.substring(0, str.length() - str2.length());
        AbstractC1547i.m3504d("substring(...)", substring);
        return substring;
    }

    /* renamed from: Y0 */
    public static final void m4294Y0(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC0087a.m237j(i, "Limit must be non-negative, but was ").toString());
        }
    }

    /* renamed from: Z0 */
    public static final List m4295Z0(String str, String str2, boolean z2, int i) {
        m4294Y0(i);
        int i3 = 0;
        int m4281L0 = m4281L0(str, str2, 0, z2);
        if (m4281L0 == -1 || i == 1) {
            return AbstractC0979a.m2020C(str.toString());
        }
        boolean z3 = i > 0;
        int i4 = 10;
        if (z3 && i <= 10) {
            i4 = i;
        }
        ArrayList arrayList = new ArrayList(i4);
        do {
            arrayList.add(str.subSequence(i3, m4281L0).toString());
            i3 = str2.length() + m4281L0;
            if (z3 && arrayList.size() == i - 1) {
                break;
            }
            m4281L0 = m4281L0(str, str2, i3, z2);
        } while (m4281L0 != -1);
        AbstractC0087a.m223A(str, i3, arrayList);
        return arrayList;
    }

    /* renamed from: a1 */
    public static List m4296a1(String str, char[] cArr) {
        AbstractC1547i.m3505e("<this>", str);
        boolean z2 = false;
        if (cArr.length == 1) {
            return m4295Z0(str, String.valueOf(cArr[0]), false, 0);
        }
        m4294Y0(0);
        C2008l c2008l = new C2008l(new C2042c(str, 0, 0, new C2058s(cArr, z2, 0)));
        ArrayList arrayList = new ArrayList(AbstractC0931k.m1935k0(c2008l));
        Iterator it = c2008l.iterator();
        while (true) {
            C2041b c2041b = (C2041b) it;
            if (!c2041b.hasNext()) {
                return arrayList;
            }
            arrayList.add(m4298c1(str, (C1951c) c2041b.next()));
        }
    }

    /* renamed from: b1 */
    public static List m4297b1(String str, String[] strArr) {
        AbstractC1547i.m3505e("<this>", str);
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() != 0) {
                return m4295Z0(str, str2, false, 0);
            }
        }
        C2008l c2008l = new C2008l(m4290U0(str, strArr, false, 0));
        ArrayList arrayList = new ArrayList(AbstractC0931k.m1935k0(c2008l));
        Iterator it = c2008l.iterator();
        while (true) {
            C2041b c2041b = (C2041b) it;
            if (!c2041b.hasNext()) {
                return arrayList;
            }
            arrayList.add(m4298c1(str, (C1951c) c2041b.next()));
        }
    }

    /* renamed from: c1 */
    public static final String m4298c1(String str, C1951c c1951c) {
        AbstractC1547i.m3505e("<this>", str);
        AbstractC1547i.m3505e("range", c1951c);
        return str.subSequence(c1951c.f6613b, c1951c.f6614c + 1).toString();
    }

    /* renamed from: d1 */
    public static String m4299d1(String str, String str2) {
        AbstractC1547i.m3505e("delimiter", str2);
        int m4284O0 = m4284O0(str, str2, 0, false, 6);
        if (m4284O0 == -1) {
            return str;
        }
        String substring = str.substring(str2.length() + m4284O0, str.length());
        AbstractC1547i.m3504d("substring(...)", substring);
        return substring;
    }

    /* renamed from: e1 */
    public static String m4300e1(String str) {
        AbstractC1547i.m3505e("<this>", str);
        AbstractC1547i.m3505e("missingDelimiterValue", str);
        int m4288S0 = m4288S0(str, '.', 0, 6);
        if (m4288S0 == -1) {
            return str;
        }
        String substring = str.substring(m4288S0 + 1, str.length());
        AbstractC1547i.m3504d("substring(...)", substring);
        return substring;
    }

    /* renamed from: f1 */
    public static String m4301f1(String str, String str2) {
        int m4280K0 = (6 & 2) != 0 ? m4280K0(str) : 0;
        AbstractC1547i.m3505e("<this>", str);
        AbstractC1547i.m3505e("string", str2);
        int lastIndexOf = str.lastIndexOf(str2, m4280K0);
        if (lastIndexOf == -1) {
            return str;
        }
        String substring = str.substring(str2.length() + lastIndexOf, str.length());
        AbstractC1547i.m3504d("substring(...)", substring);
        return substring;
    }

    /* renamed from: g1 */
    public static String m4302g1(int i, String str) {
        AbstractC1547i.m3505e("<this>", str);
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC0087a.m238k(i, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        String substring = str.substring(0, i);
        AbstractC1547i.m3504d("substring(...)", substring);
        return substring;
    }

    /* renamed from: h1 */
    public static CharSequence m4303h1(CharSequence charSequence) {
        AbstractC1547i.m3505e("<this>", charSequence);
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z2 = false;
        while (i <= length) {
            boolean m1558E = AbstractC0730a.m1558E(charSequence.charAt(!z2 ? i : length));
            if (z2) {
                if (!m1558E) {
                    break;
                }
                length--;
            } else if (m1558E) {
                i++;
            } else {
                z2 = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    /* renamed from: i1 */
    public static String m4304i1(String str, char... cArr) {
        CharSequence charSequence;
        AbstractC1547i.m3505e("<this>", str);
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                char charAt = str.charAt(length);
                int length2 = cArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (charAt == cArr[i3]) {
                        break;
                    }
                    i3++;
                }
                if (!(i3 >= 0)) {
                    charSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        charSequence = GeminiConstants.RELEASE_API_KEY;
        return charSequence.toString();
    }
}
