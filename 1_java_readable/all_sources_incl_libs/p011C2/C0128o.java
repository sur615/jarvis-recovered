package p011C2;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC1547i;
import p015D2.AbstractC0170c;
import p040K2.AbstractC0407d;
import p088Y1.AbstractC0931k;
import p092a.AbstractC0979a;
import p152p2.C1949a;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p164t.AbstractC2059a;

/* renamed from: C2.o */
/* loaded from: classes.dex */
public final class C0128o {

    /* renamed from: a */
    public String f472a;

    /* renamed from: d */
    public String f475d;

    /* renamed from: f */
    public final ArrayList f477f;

    /* renamed from: g */
    public ArrayList f478g;

    /* renamed from: h */
    public String f479h;

    /* renamed from: b */
    public String f473b = GeminiConstants.RELEASE_API_KEY;

    /* renamed from: c */
    public String f474c = GeminiConstants.RELEASE_API_KEY;

    /* renamed from: e */
    public int f476e = -1;

    public C0128o() {
        ArrayList arrayList = new ArrayList();
        this.f477f = arrayList;
        arrayList.add(GeminiConstants.RELEASE_API_KEY);
    }

    /* renamed from: a */
    public final C0129p m281a() {
        ArrayList arrayList;
        String str = this.f472a;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        String m260e = C0115b.m260e(this.f473b, 0, 0, false, 7);
        String m260e2 = C0115b.m260e(this.f474c, 0, 0, false, 7);
        String str2 = this.f475d;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int m282b = m282b();
        ArrayList arrayList2 = this.f477f;
        ArrayList arrayList3 = new ArrayList(AbstractC0931k.m1935k0(arrayList2));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(C0115b.m260e((String) it.next(), 0, 0, false, 7));
        }
        ArrayList<String> arrayList4 = this.f478g;
        if (arrayList4 != null) {
            arrayList = new ArrayList(AbstractC0931k.m1935k0(arrayList4));
            for (String str3 : arrayList4) {
                arrayList.add(str3 != null ? C0115b.m260e(str3, 0, 0, true, 3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.f479h;
        return new C0129p(str, m260e, m260e2, str2, m282b, arrayList3, arrayList, str4 != null ? C0115b.m260e(str4, 0, 0, false, 7) : null, toString());
    }

    /* renamed from: b */
    public final int m282b() {
        int i = this.f476e;
        if (i != -1) {
            return i;
        }
        String str = this.f472a;
        AbstractC1547i.m3502b(str);
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x0273, code lost:
    
        if (r1 < 65536) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0079, code lost:
    
        if (r7 == ':') goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x023e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0146  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m283c(C0129p c0129p, String str) {
        int i;
        int i3;
        int i4;
        char c3;
        char c4;
        int i5;
        int m368e;
        char charAt;
        ArrayList arrayList;
        int i6;
        int i7;
        int i8;
        String str2;
        boolean z2;
        int i9;
        int i10;
        String str3;
        String str4;
        String str5;
        ArrayList arrayList2;
        int m368e2;
        ArrayList arrayList3;
        char charAt2;
        byte[] bArr = AbstractC0170c.f640a;
        int m377n = AbstractC0170c.m377n(str, 0, str.length());
        int m378o = AbstractC0170c.m378o(str, m377n, str.length());
        char c5 = 65535;
        if (m378o - m377n >= 2) {
            char charAt3 = str.charAt(m377n);
            char c6 = 'a';
            if ((AbstractC1547i.m3506f(charAt3, 97) >= 0 && AbstractC1547i.m3506f(charAt3, 122) <= 0) || (AbstractC1547i.m3506f(charAt3, 65) >= 0 && AbstractC1547i.m3506f(charAt3, 90) <= 0)) {
                i = m377n + 1;
                while (true) {
                    if (i >= m378o) {
                        break;
                    }
                    char charAt4 = str.charAt(i);
                    if ((c6 <= charAt4 && charAt4 < '{') || (('A' <= charAt4 && charAt4 < '[') || (('0' <= charAt4 && charAt4 < ':') || charAt4 == '+' || charAt4 == '-' || charAt4 == '.'))) {
                        i++;
                        c6 = 'a';
                    }
                }
                String str6 = "http";
                String str7 = "https";
                String str8 = "this as java.lang.String…ing(startIndex, endIndex)";
                if (i == -1) {
                    if (AbstractC2057r.m4313E0(str, "https:", true, m377n)) {
                        this.f472a = "https";
                        m377n += 6;
                    } else {
                        if (!AbstractC2057r.m4313E0(str, "http:", true, m377n)) {
                            StringBuilder sb = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                            String substring = str.substring(0, i);
                            AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
                            sb.append(substring);
                            sb.append('\'');
                            throw new IllegalArgumentException(sb.toString());
                        }
                        this.f472a = "http";
                        m377n += 5;
                    }
                } else {
                    if (c0129p == null) {
                        throw new IllegalArgumentException(AbstractC2059a.m4321e("Expected URL scheme 'http' or 'https' but no scheme was found for ", str.length() > 6 ? AbstractC2049j.m4302g1(6, str).concat("...") : str));
                    }
                    this.f472a = c0129p.f481a;
                }
                i3 = m377n;
                i4 = 0;
                while (true) {
                    c3 = '/';
                    c4 = '\\';
                    if (i3 >= m378o || !((charAt2 = str.charAt(i3)) == '\\' || charAt2 == '/')) {
                        break;
                    }
                    i4++;
                    i3++;
                }
                ArrayList arrayList4 = this.f477f;
                char c7 = '#';
                if (i4 < 2 && c0129p != null) {
                    if (AbstractC1547i.m3501a(c0129p.f481a, this.f472a)) {
                        this.f473b = c0129p.m288e();
                        this.f474c = c0129p.m284a();
                        this.f475d = c0129p.f484d;
                        this.f476e = c0129p.f485e;
                        arrayList4.clear();
                        arrayList4.addAll(c0129p.m286c());
                        if (m377n == m378o || str.charAt(m377n) == '#') {
                            String m287d = c0129p.m287d();
                            this.f478g = m287d != null ? C0115b.m261f(C0115b.m258b(m287d, 0, 0, " \"'<>#", true, false, true, false, 211)) : null;
                        }
                        arrayList = arrayList4;
                        z2 = false;
                        m368e2 = AbstractC0170c.m368e(m377n, m378o, str, "?#");
                        if (m377n != m368e2) {
                            char charAt5 = str.charAt(m377n);
                            if (charAt5 == '/' || charAt5 == '\\') {
                                arrayList3 = arrayList;
                                arrayList3.clear();
                                arrayList3.add(GeminiConstants.RELEASE_API_KEY);
                                m377n++;
                            } else {
                                arrayList3 = arrayList;
                                arrayList3.set(arrayList.size() - 1, GeminiConstants.RELEASE_API_KEY);
                            }
                            int i11 = m377n;
                            while (i11 < m368e2) {
                                int m368e3 = AbstractC0170c.m368e(i11, m368e2, str, "/\\");
                                boolean z3 = m368e3 < m368e2 ? true : z2;
                                String m258b = C0115b.m258b(str, i11, m368e3, " \"<>^`{}|/\\?#", true, false, false, false, 240);
                                if (!m258b.equals(".") && !m258b.equalsIgnoreCase("%2e")) {
                                    if (m258b.equals("..") || m258b.equalsIgnoreCase("%2e.") || m258b.equalsIgnoreCase(".%2e") || m258b.equalsIgnoreCase("%2e%2e")) {
                                        if (((String) arrayList3.remove(arrayList3.size() - 1)).length() != 0 || arrayList3.isEmpty()) {
                                            arrayList3.add(GeminiConstants.RELEASE_API_KEY);
                                        } else {
                                            arrayList3.set(arrayList3.size() - 1, GeminiConstants.RELEASE_API_KEY);
                                        }
                                        i11 = !z3 ? m368e3 + 1 : m368e3;
                                    } else {
                                        if (((CharSequence) arrayList3.get(arrayList3.size() - 1)).length() == 0) {
                                            arrayList3.set(arrayList3.size() - 1, m258b);
                                        } else {
                                            arrayList3.add(m258b);
                                        }
                                        if (z3) {
                                            arrayList3.add(GeminiConstants.RELEASE_API_KEY);
                                        }
                                    }
                                }
                                if (!z3) {
                                }
                            }
                        }
                        if (m368e2 < m378o && str.charAt(m368e2) == '?') {
                            int m369f = AbstractC0170c.m369f(str, '#', m368e2, m378o);
                            this.f478g = C0115b.m261f(C0115b.m258b(str, m368e2 + 1, m369f, " \"'<>#", true, false, true, false, 208));
                            m368e2 = m369f;
                        }
                        if (m368e2 < m378o || str.charAt(m368e2) != '#') {
                            return;
                        }
                        this.f479h = C0115b.m258b(str, m368e2 + 1, m378o, GeminiConstants.RELEASE_API_KEY, true, false, false, true, 176);
                        return;
                    }
                }
                i5 = m377n + i4;
                boolean z4 = false;
                boolean z5 = false;
                while (true) {
                    m368e = AbstractC0170c.m368e(i5, m378o, str, "@/\\?#");
                    charAt = m368e == m378o ? str.charAt(m368e) : c5;
                    if (charAt == c5 || charAt == c7 || charAt == c3 || charAt == c4 || charAt == '?') {
                        break;
                    }
                    if (charAt == '@') {
                        if (z4) {
                            i10 = m368e;
                            str3 = str8;
                            str4 = str7;
                            str5 = str6;
                            arrayList2 = arrayList4;
                            this.f474c += "%40" + C0115b.m258b(str, i5, i10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                        } else {
                            int m369f2 = AbstractC0170c.m369f(str, ':', i5, m368e);
                            i10 = m368e;
                            str3 = str8;
                            str4 = str7;
                            str5 = str6;
                            arrayList2 = arrayList4;
                            String m258b2 = C0115b.m258b(str, i5, m369f2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                            if (z5) {
                                m258b2 = this.f473b + "%40" + m258b2;
                            }
                            this.f473b = m258b2;
                            if (m369f2 != i10) {
                                this.f474c = C0115b.m258b(str, m369f2 + 1, i10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                                z4 = true;
                            }
                            z5 = true;
                        }
                        i5 = i10 + 1;
                        arrayList4 = arrayList2;
                        str8 = str3;
                        str7 = str4;
                        str6 = str5;
                        c7 = '#';
                        c4 = '\\';
                        c5 = 65535;
                        c3 = '/';
                    }
                }
                String str9 = str8;
                String str10 = str7;
                String str11 = str6;
                arrayList = arrayList4;
                i6 = i5;
                while (true) {
                    if (i6 >= m368e) {
                        i7 = m368e;
                        break;
                    }
                    char charAt6 = str.charAt(i6);
                    if (charAt6 == '[') {
                        do {
                            i6++;
                            if (i6 >= m368e) {
                                break;
                            }
                        } while (str.charAt(i6) != ']');
                    } else if (charAt6 == ':') {
                        i7 = i6;
                        break;
                    }
                    i6++;
                }
                i8 = i7 + 1;
                if (i8 >= m368e) {
                    this.f475d = AbstractC0407d.m887p0(C0115b.m260e(str, i5, i7, false, 4));
                    int i12 = i5;
                    try {
                        i9 = Integer.parseInt(C0115b.m258b(str, i8, m368e, GeminiConstants.RELEASE_API_KEY, false, false, false, false, 248));
                        if (1 <= i9) {
                        }
                    } catch (NumberFormatException unused) {
                    }
                    i9 = -1;
                    this.f476e = i9;
                    if (i9 == -1) {
                        StringBuilder sb2 = new StringBuilder("Invalid URL port: \"");
                        String substring2 = str.substring(i8, m368e);
                        AbstractC1547i.m3504d(str9, substring2);
                        sb2.append(substring2);
                        sb2.append('\"');
                        throw new IllegalArgumentException(sb2.toString().toString());
                    }
                    str2 = str9;
                    i5 = i12;
                    z2 = false;
                } else {
                    str2 = str9;
                    z2 = false;
                    this.f475d = AbstractC0407d.m887p0(C0115b.m260e(str, i5, i7, false, 4));
                    String str12 = this.f472a;
                    AbstractC1547i.m3502b(str12);
                    this.f476e = str12.equals(str11) ? 80 : str12.equals(str10) ? 443 : -1;
                }
                if (this.f475d != null) {
                    StringBuilder sb3 = new StringBuilder("Invalid URL host: \"");
                    String substring3 = str.substring(i5, i7);
                    AbstractC1547i.m3504d(str2, substring3);
                    sb3.append(substring3);
                    sb3.append('\"');
                    throw new IllegalArgumentException(sb3.toString().toString());
                }
                m377n = m368e;
                m368e2 = AbstractC0170c.m368e(m377n, m378o, str, "?#");
                if (m377n != m368e2) {
                }
                if (m368e2 < m378o) {
                    int m369f3 = AbstractC0170c.m369f(str, '#', m368e2, m378o);
                    this.f478g = C0115b.m261f(C0115b.m258b(str, m368e2 + 1, m369f3, " \"'<>#", true, false, true, false, 208));
                    m368e2 = m369f3;
                }
                if (m368e2 < m378o) {
                    return;
                } else {
                    return;
                }
            }
        }
        i = -1;
        String str62 = "http";
        String str72 = "https";
        String str82 = "this as java.lang.String…ing(startIndex, endIndex)";
        if (i == -1) {
        }
        i3 = m377n;
        i4 = 0;
        while (true) {
            c3 = '/';
            c4 = '\\';
            if (i3 >= m378o) {
                break;
            } else {
                break;
            }
            i4++;
            i3++;
        }
        ArrayList arrayList42 = this.f477f;
        char c72 = '#';
        if (i4 < 2) {
            if (AbstractC1547i.m3501a(c0129p.f481a, this.f472a)) {
            }
        }
        i5 = m377n + i4;
        boolean z42 = false;
        boolean z52 = false;
        while (true) {
            m368e = AbstractC0170c.m368e(i5, m378o, str, "@/\\?#");
            if (m368e == m378o) {
            }
            if (charAt == c5) {
                break;
            } else {
                break;
            }
        }
        String str92 = str82;
        String str102 = str72;
        String str112 = str62;
        arrayList = arrayList42;
        i6 = i5;
        while (true) {
            if (i6 >= m368e) {
            }
            i6++;
        }
        i8 = i7 + 1;
        if (i8 >= m368e) {
        }
        if (this.f475d != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0089, code lost:
    
        if (r1 != r3) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f472a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.f473b.length() > 0 || this.f474c.length() > 0) {
            sb.append(this.f473b);
            if (this.f474c.length() > 0) {
                sb.append(':');
                sb.append(this.f474c);
            }
            sb.append('@');
        }
        String str2 = this.f475d;
        if (str2 != null) {
            if (AbstractC2049j.m4277H0(str2, ':')) {
                sb.append('[');
                sb.append(this.f475d);
                sb.append(']');
            } else {
                sb.append(this.f475d);
            }
        }
        int i = -1;
        if (this.f476e != -1 || this.f472a != null) {
            int m282b = m282b();
            String str3 = this.f472a;
            if (str3 != null) {
                if (str3.equals("http")) {
                    i = 80;
                } else if (str3.equals("https")) {
                    i = 443;
                }
            }
            sb.append(':');
            sb.append(m282b);
        }
        ArrayList arrayList = this.f477f;
        AbstractC1547i.m3505e("<this>", arrayList);
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            sb.append('/');
            sb.append((String) arrayList.get(i3));
        }
        if (this.f478g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.f478g;
            AbstractC1547i.m3502b(arrayList2);
            C1949a m2036Y = AbstractC0979a.m2036Y(AbstractC0979a.m2039b0(0, arrayList2.size()), 2);
            int i4 = m2036Y.f6613b;
            int i5 = m2036Y.f6614c;
            int i6 = m2036Y.f6615d;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    String str4 = (String) arrayList2.get(i4);
                    String str5 = (String) arrayList2.get(i4 + 1);
                    if (i4 > 0) {
                        sb.append('&');
                    }
                    sb.append(str4);
                    if (str5 != null) {
                        sb.append('=');
                        sb.append(str5);
                    }
                    if (i4 == i5) {
                        break;
                    }
                    i4 += i6;
                }
            }
        }
        if (this.f479h != null) {
            sb.append('#');
            sb.append(this.f479h);
        }
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("StringBuilder().apply(builderAction).toString()", sb2);
        return sb2;
    }
}
