package p163s2;

import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: s2.r */
/* loaded from: classes.dex */
public abstract class AbstractC2057r extends AbstractC2056q {
    /* renamed from: A0 */
    public static final boolean m4309A0(int i, int i3, int i4, String str, String str2, boolean z2) {
        AbstractC1547i.m3505e("<this>", str);
        AbstractC1547i.m3505e("other", str2);
        return !z2 ? str.regionMatches(i, str2, i3, i4) : str.regionMatches(z2, i, str2, i3, i4);
    }

    /* renamed from: B0 */
    public static String m4310B0(String str, char c3, char c4) {
        AbstractC1547i.m3505e("<this>", str);
        String replace = str.replace(c3, c4);
        AbstractC1547i.m3504d("replace(...)", replace);
        return replace;
    }

    /* renamed from: C0 */
    public static String m4311C0(String str, String str2, String str3) {
        AbstractC1547i.m3505e("<this>", str);
        int m4281L0 = AbstractC2049j.m4281L0(str, str2, 0, false);
        if (m4281L0 < 0) {
            return str;
        }
        int length = str2.length();
        int i = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i3 = 0;
        do {
            sb.append((CharSequence) str, i3, m4281L0);
            sb.append(str3);
            i3 = m4281L0 + length;
            if (m4281L0 >= str.length()) {
                break;
            }
            m4281L0 = AbstractC2049j.m4281L0(str, str2, m4281L0 + i, false);
        } while (m4281L0 > 0);
        sb.append((CharSequence) str, i3, str.length());
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("toString(...)", sb2);
        return sb2;
    }

    /* renamed from: D0 */
    public static boolean m4312D0(String str, String str2, boolean z2) {
        AbstractC1547i.m3505e("<this>", str);
        AbstractC1547i.m3505e("prefix", str2);
        return !z2 ? str.startsWith(str2) : m4309A0(0, 0, str2.length(), str, str2, z2);
    }

    /* renamed from: E0 */
    public static boolean m4313E0(String str, String str2, boolean z2, int i) {
        AbstractC1547i.m3505e("<this>", str);
        return !z2 ? str.startsWith(str2, i) : m4309A0(i, 0, str2.length(), str, str2, z2);
    }

    /* renamed from: y0 */
    public static boolean m4315y0(String str, String str2) {
        AbstractC1547i.m3505e("<this>", str);
        AbstractC1547i.m3505e("suffix", str2);
        return str.endsWith(str2);
    }

    /* renamed from: z0 */
    public static boolean m4316z0(String str, String str2) {
        return str == null ? str2 == null : str.equalsIgnoreCase(str2);
    }
}
