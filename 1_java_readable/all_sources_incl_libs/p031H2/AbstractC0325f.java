package p031H2;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import p011C2.C0115b;
import p011C2.C0123j;
import p011C2.C0127n;
import p011C2.C0129p;
import p011C2.C0136w;
import p015D2.AbstractC0170c;
import p040K2.AbstractC0407d;
import p062Q2.C0689k;
import p075U0.C0752e;
import p088Y1.C0938r;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p163s2.C2047h;

/* renamed from: H2.f */
/* loaded from: classes.dex */
public abstract class AbstractC0325f {
    static {
        C0689k c0689k = C0689k.f2307e;
        C0752e.m1616k("\"\\");
        C0752e.m1616k("\t ,=");
    }

    /* renamed from: a */
    public static final boolean m710a(C0136w c0136w) {
        if (AbstractC1547i.m3501a((String) c0136w.f571b.f1172d, "HEAD")) {
            return false;
        }
        int i = c0136w.f574e;
        return (((i >= 100 && i < 200) || i == 204 || i == 304) && AbstractC0170c.m374k(c0136w) == -1 && !"chunked".equalsIgnoreCase(C0136w.m297a(c0136w, "Transfer-Encoding"))) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x01e4, code lost:
    
        if (r3.f6872b.matcher(r0).matches() == false) goto L109;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0234  */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m711b(C0115b c0115b, C0129p c0129p, C0127n c0127n) {
        int i;
        List list;
        C0123j c0123j;
        String str;
        int i3 = 1;
        AbstractC1547i.m3505e("<this>", c0115b);
        AbstractC1547i.m3505e("url", c0129p);
        AbstractC1547i.m3505e("headers", c0127n);
        if (c0115b == C0115b.f398b) {
            return;
        }
        Pattern pattern = C0123j.f451j;
        int size = c0127n.size();
        int i4 = 0;
        int i5 = 0;
        ArrayList arrayList = null;
        while (true) {
            i = 2;
            if (i5 >= size) {
                break;
            }
            if ("Set-Cookie".equalsIgnoreCase(c0127n.m278g(i5))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(c0127n.m280i(i5));
            }
            i5++;
        }
        List list2 = C0938r.f3124b;
        if (arrayList != null) {
            List unmodifiableList = Collections.unmodifiableList(arrayList);
            AbstractC1547i.m3504d("{\n      Collections.unmodifiableList(result)\n    }", unmodifiableList);
            list = unmodifiableList;
        } else {
            list = list2;
        }
        int size2 = list.size();
        int i6 = 0;
        ArrayList arrayList2 = null;
        while (i6 < size2) {
            String str2 = (String) list.get(i6);
            AbstractC1547i.m3505e("setCookie", str2);
            long currentTimeMillis = System.currentTimeMillis();
            char c3 = ';';
            int m370g = AbstractC0170c.m370g(str2, ';', i4, i4, 6);
            char c4 = '=';
            int m370g2 = AbstractC0170c.m370g(str2, '=', i4, m370g, i);
            if (m370g2 != m370g) {
                String m389z = AbstractC0170c.m389z(str2, i4, m370g2);
                if (m389z.length() != 0 && AbstractC0170c.m376m(m389z) == -1) {
                    String m389z2 = AbstractC0170c.m389z(str2, m370g2 + i3, m370g);
                    if (AbstractC0170c.m376m(m389z2) == -1) {
                        int i7 = m370g + i3;
                        int length = str2.length();
                        long j = 253402300799999L;
                        boolean z2 = i3;
                        long j3 = 253402300799999L;
                        String str3 = null;
                        long j4 = -1;
                        boolean z3 = false;
                        boolean z4 = false;
                        boolean z5 = 0;
                        String str4 = null;
                        while (true) {
                            if (i7 < length) {
                                int m369f = AbstractC0170c.m369f(str2, c3, i7, length);
                                int m369f2 = AbstractC0170c.m369f(str2, c4, i7, m369f);
                                String m389z3 = AbstractC0170c.m389z(str2, i7, m369f2);
                                String m389z4 = m369f2 < m369f ? AbstractC0170c.m389z(str2, m369f2 + i3, m369f) : GeminiConstants.RELEASE_API_KEY;
                                if (m389z3.equalsIgnoreCase("expires")) {
                                    try {
                                        j3 = AbstractC0407d.m872f0(m389z4.length(), m389z4);
                                        z5 = i3;
                                    } catch (NumberFormatException | IllegalArgumentException unused) {
                                    }
                                } else if (m389z3.equalsIgnoreCase("max-age")) {
                                    try {
                                        long parseLong = Long.parseLong(m389z4);
                                        j4 = parseLong > 0 ? parseLong : Long.MIN_VALUE;
                                    } catch (NumberFormatException e) {
                                        Pattern compile = Pattern.compile("-?\\d+");
                                        AbstractC1547i.m3504d("compile(...)", compile);
                                        if (!compile.matcher(m389z4).matches()) {
                                            throw e;
                                        }
                                        j4 = AbstractC2057r.m4312D0(m389z4, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                    }
                                    i3 = 1;
                                    z5 = 1;
                                } else if (!m389z3.equalsIgnoreCase("domain")) {
                                    if (m389z3.equalsIgnoreCase("path")) {
                                        str4 = m389z4;
                                    } else if (m389z3.equalsIgnoreCase("secure")) {
                                        i3 = 1;
                                        z3 = true;
                                    } else if (m389z3.equalsIgnoreCase("httponly")) {
                                        i3 = 1;
                                        z4 = true;
                                    }
                                    i3 = 1;
                                } else {
                                    if (AbstractC2057r.m4315y0(m389z4, ".")) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    String m887p0 = AbstractC0407d.m887p0(AbstractC2049j.m4292W0(m389z4, "."));
                                    if (m887p0 == null) {
                                        throw new IllegalArgumentException();
                                    }
                                    str3 = m887p0;
                                    i3 = 1;
                                    z2 = 0;
                                }
                                i7 = m369f + 1;
                                c4 = '=';
                                c3 = ';';
                                z5 = z5;
                                z2 = z2;
                            } else {
                                if (j4 == Long.MIN_VALUE) {
                                    j = Long.MIN_VALUE;
                                } else if (j4 != -1) {
                                    long j5 = currentTimeMillis + (j4 <= 9223372036854775L ? j4 * 1000 : Long.MAX_VALUE);
                                    if (j5 >= currentTimeMillis && j5 <= 253402300799999L) {
                                        j = j5;
                                    }
                                } else {
                                    j = j3;
                                }
                                String str5 = c0129p.f484d;
                                if (str3 == null) {
                                    str3 = str5;
                                } else if (!AbstractC1547i.m3501a(str5, str3)) {
                                    if (AbstractC2057r.m4315y0(str5, str3) && str5.charAt((str5.length() - str3.length()) - 1) == '.') {
                                        C2047h c2047h = AbstractC0170c.f645f;
                                        c2047h.getClass();
                                    }
                                    i4 = 0;
                                }
                                if (str5.length() == str3.length() || PublicSuffixDatabase.f6534g.m4158a(str3) != null) {
                                    String str6 = "/";
                                    String str7 = str4;
                                    i4 = 0;
                                    if (str7 == null || !AbstractC2057r.m4312D0(str7, "/", false)) {
                                        String m285b = c0129p.m285b();
                                        int m4288S0 = AbstractC2049j.m4288S0(m285b, '/', 0, 6);
                                        if (m4288S0 != 0) {
                                            str6 = m285b.substring(0, m4288S0);
                                            AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", str6);
                                        }
                                        str = str6;
                                    } else {
                                        str = str7;
                                    }
                                    c0123j = new C0123j(m389z, m389z2, j, str3, str, z3, z4, z5, z2);
                                }
                            }
                        }
                    }
                }
                c0123j = null;
                i4 = 0;
                if (c0123j != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(c0123j);
                }
                i3 = 1;
                i6++;
                i = 2;
            }
            c0123j = null;
            if (c0123j != null) {
            }
            i3 = 1;
            i6++;
            i = 2;
        }
        if (arrayList2 != null) {
            list2 = Collections.unmodifiableList(arrayList2);
            AbstractC1547i.m3504d("{\n        Collections.un…ableList(cookies)\n      }", list2);
        }
        list2.isEmpty();
    }
}
