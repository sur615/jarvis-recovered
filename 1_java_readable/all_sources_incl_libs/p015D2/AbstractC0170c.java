package p015D2;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1561w;
import p010C1.AbstractC0087a;
import p011C2.C0127n;
import p011C2.C0129p;
import p011C2.C0133t;
import p011C2.C0136w;
import p011C2.C0137x;
import p039J2.C0379b;
import p055P.C0526V;
import p062Q2.AbstractC0680b;
import p062Q2.C0686h;
import p062Q2.C0689k;
import p062Q2.C0694p;
import p062Q2.C0696r;
import p062Q2.InterfaceC0688j;
import p062Q2.InterfaceC0702x;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p088Y1.C0926f;
import p092a.AbstractC0979a;
import p163s2.AbstractC2040a;
import p163s2.AbstractC2049j;
import p163s2.C2047h;

/* renamed from: D2.c */
/* loaded from: classes.dex */
public abstract class AbstractC0170c {

    /* renamed from: a */
    public static final byte[] f640a;

    /* renamed from: b */
    public static final C0127n f641b = AbstractC0730a.m1563J(new String[0]);

    /* renamed from: c */
    public static final C0137x f642c;

    /* renamed from: d */
    public static final C0694p f643d;

    /* renamed from: e */
    public static final TimeZone f644e;

    /* renamed from: f */
    public static final C2047h f645f;

    /* renamed from: g */
    public static final String f646g;

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0186, code lost:
    
        continue;
     */
    static {
        int i;
        int i3 = 0;
        byte[] bArr = new byte[0];
        f640a = bArr;
        C0686h c0686h = new C0686h();
        c0686h.m1484x(bArr);
        long j = 0;
        f642c = new C0137x(null, j, c0686h, 0);
        if (j < 0 || j > j || 0 < j) {
            throw new ArrayIndexOutOfBoundsException();
        }
        C0689k c0689k = C0689k.f2307e;
        C0689k[] c0689kArr = {C0752e.m1615j("efbbbf"), C0752e.m1615j("feff"), C0752e.m1615j("fffe"), C0752e.m1615j("0000ffff"), C0752e.m1615j("ffff0000")};
        ArrayList arrayList = new ArrayList(new C0926f(c0689kArr, false));
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(5);
        for (int i4 = 0; i4 < 5; i4++) {
            C0689k c0689k2 = c0689kArr[i4];
            arrayList2.add(-1);
        }
        Integer[] numArr = (Integer[]) arrayList2.toArray(new Integer[0]);
        Object[] copyOf = Arrays.copyOf(numArr, numArr.length);
        AbstractC1547i.m3505e("elements", copyOf);
        ArrayList arrayList3 = copyOf.length == 0 ? new ArrayList() : new ArrayList(new C0926f(copyOf, true));
        int i5 = 0;
        int i6 = 0;
        while (i5 < 5) {
            C0689k c0689k3 = c0689kArr[i5];
            int i7 = i6 + 1;
            int size = arrayList.size();
            int size2 = arrayList.size();
            if (size < 0) {
                throw new IllegalArgumentException(AbstractC0087a.m238k(size, "fromIndex (0) is greater than toIndex (", ")."));
            }
            if (size > size2) {
                throw new IndexOutOfBoundsException("toIndex (" + size + ") is greater than size (" + size2 + ").");
            }
            int i8 = size - 1;
            int i9 = 0;
            while (true) {
                if (i9 > i8) {
                    i = -(i9 + 1);
                    break;
                }
                i = (i9 + i8) >>> 1;
                int m2051n = AbstractC0979a.m2051n((Comparable) arrayList.get(i), c0689k3);
                if (m2051n < 0) {
                    i9 = i + 1;
                } else if (m2051n > 0) {
                    i8 = i - 1;
                }
            }
            arrayList3.set(i, Integer.valueOf(i6));
            i5++;
            i6 = i7;
        }
        if (((C0689k) arrayList.get(0)).mo1489c() <= 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i10 = 0;
        while (i10 < arrayList.size()) {
            C0689k c0689k4 = (C0689k) arrayList.get(i10);
            int i11 = i10 + 1;
            int i12 = i11;
            while (i12 < arrayList.size()) {
                C0689k c0689k5 = (C0689k) arrayList.get(i12);
                c0689k5.getClass();
                AbstractC1547i.m3505e("prefix", c0689k4);
                if (c0689k5.mo1493g(c0689k4.mo1489c(), c0689k4)) {
                    if (c0689k5.mo1489c() == c0689k4.mo1489c()) {
                        throw new IllegalArgumentException(("duplicate option: " + c0689k5).toString());
                    }
                    if (((Number) arrayList3.get(i12)).intValue() > ((Number) arrayList3.get(i10)).intValue()) {
                        arrayList.remove(i12);
                        arrayList3.remove(i12);
                    } else {
                        i12++;
                    }
                }
            }
            i10 = i11;
        }
        C0686h c0686h2 = new C0686h();
        AbstractC0680b.m1449c(0L, c0686h2, 0, arrayList, 0, arrayList.size(), arrayList3);
        int[] iArr = new int[(int) (c0686h2.f2306c / 4)];
        while (!c0686h2.m1464a()) {
            iArr[i3] = c0686h2.m1475o();
            i3++;
        }
        Object[] copyOf2 = Arrays.copyOf(c0689kArr, 5);
        AbstractC1547i.m3504d("copyOf(this, size)", copyOf2);
        f643d = new C0694p((C0689k[]) copyOf2, iArr);
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        AbstractC1547i.m3502b(timeZone);
        f644e = timeZone;
        f645f = new C2047h("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f646g = AbstractC2049j.m4293X0(AbstractC2049j.m4292W0(C0133t.class.getName(), "okhttp3."), "Client");
    }

    /* renamed from: a */
    public static final boolean m364a(C0129p c0129p, C0129p c0129p2) {
        AbstractC1547i.m3505e("<this>", c0129p);
        AbstractC1547i.m3505e("other", c0129p2);
        return AbstractC1547i.m3501a(c0129p.f484d, c0129p2.f484d) && c0129p.f485e == c0129p2.f485e && AbstractC1547i.m3501a(c0129p.f481a, c0129p2.f481a);
    }

    /* renamed from: b */
    public static final int m365b(String str, long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalStateException(str.concat(" < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException(str.concat(" too large.").toString());
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(str.concat(" too small.").toString());
    }

    /* renamed from: c */
    public static final void m366c(Closeable closeable) {
        AbstractC1547i.m3505e("<this>", closeable);
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    public static final void m367d(Socket socket) {
        AbstractC1547i.m3505e("<this>", socket);
        try {
            socket.close();
        } catch (AssertionError e) {
            throw e;
        } catch (RuntimeException e3) {
            if (!AbstractC1547i.m3501a(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: e */
    public static final int m368e(int i, int i3, String str, String str2) {
        while (i < i3) {
            if (AbstractC2049j.m4277H0(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i3;
    }

    /* renamed from: f */
    public static final int m369f(String str, char c3, int i, int i3) {
        while (i < i3) {
            if (str.charAt(i) == c3) {
                return i;
            }
            i++;
        }
        return i3;
    }

    /* renamed from: g */
    public static /* synthetic */ int m370g(String str, char c3, int i, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = str.length();
        }
        return m369f(str, c3, i, i3);
    }

    /* renamed from: h */
    public static final boolean m371h(InterfaceC0702x interfaceC0702x, TimeUnit timeUnit) {
        AbstractC1547i.m3505e("timeUnit", timeUnit);
        try {
            return m384u(interfaceC0702x, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: i */
    public static final String m372i(String str, Object... objArr) {
        AbstractC1547i.m3505e("format", str);
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
    }

    /* renamed from: j */
    public static final boolean m373j(String[] strArr, String[] strArr2, Comparator comparator) {
        AbstractC1547i.m3505e("<this>", strArr);
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                C0526V m3515c = AbstractC1561w.m3515c(strArr2);
                while (m3515c.hasNext()) {
                    if (comparator.compare(str, (String) m3515c.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: k */
    public static final long m374k(C0136w c0136w) {
        String m277f = c0136w.f576g.m277f("Content-Length");
        if (m277f == null) {
            return -1L;
        }
        try {
            return Long.parseLong(m277f);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* renamed from: l */
    public static final List m375l(Object... objArr) {
        AbstractC1547i.m3505e("elements", objArr);
        Object[] objArr2 = (Object[]) objArr.clone();
        List unmodifiableList = Collections.unmodifiableList(AbstractC0930j.m1931g0(Arrays.copyOf(objArr2, objArr2.length)));
        AbstractC1547i.m3504d("unmodifiableList(listOf(*elements.clone()))", unmodifiableList);
        return unmodifiableList;
    }

    /* renamed from: m */
    public static final int m376m(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (AbstractC1547i.m3506f(charAt, 31) <= 0 || AbstractC1547i.m3506f(charAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: n */
    public static final int m377n(String str, int i, int i3) {
        while (i < i3) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i;
            }
            i++;
        }
        return i3;
    }

    /* renamed from: o */
    public static final int m378o(String str, int i, int i3) {
        int i4 = i3 - 1;
        if (i <= i4) {
            while (true) {
                char charAt = str.charAt(i4);
                if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                    return i4 + 1;
                }
                if (i4 == i) {
                    break;
                }
                i4--;
            }
        }
        return i;
    }

    /* renamed from: p */
    public static final String[] m379p(String[] strArr, String[] strArr2, Comparator comparator) {
        AbstractC1547i.m3505e("other", strArr2);
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: q */
    public static final boolean m380q(String str) {
        AbstractC1547i.m3505e("name", str);
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    /* renamed from: r */
    public static final int m381r(char c3) {
        if ('0' <= c3 && c3 < ':') {
            return c3 - '0';
        }
        if ('a' <= c3 && c3 < 'g') {
            return c3 - 'W';
        }
        if ('A' > c3 || c3 >= 'G') {
            return -1;
        }
        return c3 - '7';
    }

    /* renamed from: s */
    public static final Charset m382s(InterfaceC0688j interfaceC0688j, Charset charset) {
        Charset charset2;
        AbstractC1547i.m3505e("<this>", interfaceC0688j);
        AbstractC1547i.m3505e("default", charset);
        int mo1468h = interfaceC0688j.mo1468h(f643d);
        if (mo1468h == -1) {
            return charset;
        }
        if (mo1468h == 0) {
            Charset charset3 = StandardCharsets.UTF_8;
            AbstractC1547i.m3504d("UTF_8", charset3);
            return charset3;
        }
        if (mo1468h == 1) {
            Charset charset4 = StandardCharsets.UTF_16BE;
            AbstractC1547i.m3504d("UTF_16BE", charset4);
            return charset4;
        }
        if (mo1468h == 2) {
            Charset charset5 = StandardCharsets.UTF_16LE;
            AbstractC1547i.m3504d("UTF_16LE", charset5);
            return charset5;
        }
        if (mo1468h == 3) {
            Charset charset6 = AbstractC2040a.f6851a;
            charset2 = AbstractC2040a.f6853c;
            if (charset2 == null) {
                charset2 = Charset.forName("UTF-32BE");
                AbstractC1547i.m3504d("forName(...)", charset2);
                AbstractC2040a.f6853c = charset2;
            }
        } else {
            if (mo1468h != 4) {
                throw new AssertionError();
            }
            Charset charset7 = AbstractC2040a.f6851a;
            charset2 = AbstractC2040a.f6852b;
            if (charset2 == null) {
                charset2 = Charset.forName("UTF-32LE");
                AbstractC1547i.m3504d("forName(...)", charset2);
                AbstractC2040a.f6852b = charset2;
            }
        }
        return charset2;
    }

    /* renamed from: t */
    public static final int m383t(C0696r c0696r) {
        AbstractC1547i.m3505e("<this>", c0696r);
        return (c0696r.m1515f() & 255) | ((c0696r.m1515f() & 255) << 16) | ((c0696r.m1515f() & 255) << 8);
    }

    /* renamed from: u */
    public static final boolean m384u(InterfaceC0702x interfaceC0702x, int i, TimeUnit timeUnit) {
        AbstractC1547i.m3505e("timeUnit", timeUnit);
        long nanoTime = System.nanoTime();
        long mo1500c = interfaceC0702x.mo622c().mo1502e() ? interfaceC0702x.mo622c().mo1500c() - nanoTime : Long.MAX_VALUE;
        interfaceC0702x.mo622c().mo1501d(Math.min(mo1500c, timeUnit.toNanos(i)) + nanoTime);
        try {
            C0686h c0686h = new C0686h();
            while (interfaceC0702x.mo623e(c0686h, 8192L) != -1) {
                c0686h.m1479s(c0686h.f2306c);
            }
            if (mo1500c == Long.MAX_VALUE) {
                interfaceC0702x.mo622c().mo1498a();
            } else {
                interfaceC0702x.mo622c().mo1501d(nanoTime + mo1500c);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (mo1500c == Long.MAX_VALUE) {
                interfaceC0702x.mo622c().mo1498a();
            } else {
                interfaceC0702x.mo622c().mo1501d(nanoTime + mo1500c);
            }
            return false;
        } catch (Throwable th) {
            if (mo1500c == Long.MAX_VALUE) {
                interfaceC0702x.mo622c().mo1498a();
            } else {
                interfaceC0702x.mo622c().mo1501d(nanoTime + mo1500c);
            }
            throw th;
        }
    }

    /* renamed from: v */
    public static final C0127n m385v(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0379b c0379b = (C0379b) it.next();
            String m1496j = c0379b.f1330a.m1496j();
            String m1496j2 = c0379b.f1331b.m1496j();
            arrayList.add(m1496j);
            arrayList.add(AbstractC2049j.m4303h1(m1496j2).toString());
        }
        return new C0127n((String[]) arrayList.toArray(new String[0]));
    }

    /* renamed from: w */
    public static final String m386w(C0129p c0129p, boolean z2) {
        AbstractC1547i.m3505e("<this>", c0129p);
        String str = c0129p.f484d;
        if (AbstractC2049j.m4276G0(str, ":", false)) {
            str = "[" + str + ']';
        }
        int i = c0129p.f485e;
        if (!z2) {
            String str2 = c0129p.f481a;
            AbstractC1547i.m3505e("scheme", str2);
            if (i == (str2.equals("http") ? 80 : str2.equals("https") ? 443 : -1)) {
                return str;
            }
        }
        return str + ':' + i;
    }

    /* renamed from: x */
    public static final List m387x(List list) {
        AbstractC1547i.m3505e("<this>", list);
        List unmodifiableList = Collections.unmodifiableList(AbstractC0929i.m1914F0(list));
        AbstractC1547i.m3504d("unmodifiableList(toMutableList())", unmodifiableList);
        return unmodifiableList;
    }

    /* renamed from: y */
    public static final int m388y(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    /* renamed from: z */
    public static final String m389z(String str, int i, int i3) {
        int m377n = m377n(str, i, i3);
        String substring = str.substring(m377n, m378o(str, m377n, i3));
        AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
        return substring;
    }
}
