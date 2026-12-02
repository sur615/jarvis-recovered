package p011C2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import p015D2.AbstractC0170c;
import p070S2.AbstractC0730a;
import p088Y1.AbstractC0929i;
import p095a2.C0999b;

/* renamed from: C2.i */
/* loaded from: classes.dex */
public final class C0122i {

    /* renamed from: e */
    public static final C0122i f445e;

    /* renamed from: f */
    public static final C0122i f446f;

    /* renamed from: a */
    public final boolean f447a;

    /* renamed from: b */
    public final boolean f448b;

    /* renamed from: c */
    public final String[] f449c;

    /* renamed from: d */
    public final String[] f450d;

    static {
        C0120g c0120g = C0120g.f437r;
        C0120g c0120g2 = C0120g.f438s;
        C0120g c0120g3 = C0120g.f439t;
        C0120g c0120g4 = C0120g.f431l;
        C0120g c0120g5 = C0120g.f433n;
        C0120g c0120g6 = C0120g.f432m;
        C0120g c0120g7 = C0120g.f434o;
        C0120g c0120g8 = C0120g.f436q;
        C0120g c0120g9 = C0120g.f435p;
        C0120g[] c0120gArr = {c0120g, c0120g2, c0120g3, c0120g4, c0120g5, c0120g6, c0120g7, c0120g8, c0120g9, C0120g.f429j, C0120g.f430k, C0120g.f427h, C0120g.f428i, C0120g.f425f, C0120g.f426g, C0120g.f424e};
        C0121h c0121h = new C0121h();
        c0121h.m265b((C0120g[]) Arrays.copyOf(new C0120g[]{c0120g, c0120g2, c0120g3, c0120g4, c0120g5, c0120g6, c0120g7, c0120g8, c0120g9}, 9));
        EnumC0139z enumC0139z = EnumC0139z.f591c;
        EnumC0139z enumC0139z2 = EnumC0139z.f592d;
        c0121h.m267d(enumC0139z, enumC0139z2);
        if (!c0121h.f441a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        c0121h.f442b = true;
        c0121h.m264a();
        C0121h c0121h2 = new C0121h();
        c0121h2.m265b((C0120g[]) Arrays.copyOf(c0120gArr, 16));
        c0121h2.m267d(enumC0139z, enumC0139z2);
        if (!c0121h2.f441a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        c0121h2.f442b = true;
        f445e = c0121h2.m264a();
        C0121h c0121h3 = new C0121h();
        c0121h3.m265b((C0120g[]) Arrays.copyOf(c0120gArr, 16));
        c0121h3.m267d(enumC0139z, enumC0139z2, EnumC0139z.f593e, EnumC0139z.f594f);
        if (!c0121h3.f441a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        c0121h3.f442b = true;
        c0121h3.m264a();
        f446f = new C0122i(false, false, null, null);
    }

    public C0122i(boolean z2, boolean z3, String[] strArr, String[] strArr2) {
        this.f447a = z2;
        this.f448b = z3;
        this.f449c = strArr;
        this.f450d = strArr2;
    }

    /* renamed from: a */
    public final List m269a() {
        String[] strArr = this.f449c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C0120g.f421b.m262c(str));
        }
        return AbstractC0929i.m1913E0(arrayList);
    }

    /* renamed from: b */
    public final boolean m270b(SSLSocket sSLSocket) {
        if (!this.f447a) {
            return false;
        }
        String[] strArr = this.f450d;
        if (strArr != null && !AbstractC0170c.m373j(strArr, sSLSocket.getEnabledProtocols(), C0999b.f3260b)) {
            return false;
        }
        String[] strArr2 = this.f449c;
        return strArr2 == null || AbstractC0170c.m373j(strArr2, sSLSocket.getEnabledCipherSuites(), C0120g.f422c);
    }

    /* renamed from: c */
    public final List m271c() {
        String[] strArr = this.f450d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(AbstractC0730a.m1593u(str));
        }
        return AbstractC0929i.m1913E0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0122i)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C0122i c0122i = (C0122i) obj;
        boolean z2 = c0122i.f447a;
        boolean z3 = this.f447a;
        if (z3 != z2) {
            return false;
        }
        return !z3 || (Arrays.equals(this.f449c, c0122i.f449c) && Arrays.equals(this.f450d, c0122i.f450d) && this.f448b == c0122i.f448b);
    }

    public final int hashCode() {
        if (!this.f447a) {
            return 17;
        }
        String[] strArr = this.f449c;
        int hashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f450d;
        return ((hashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f448b ? 1 : 0);
    }

    public final String toString() {
        if (!this.f447a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(m269a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(m271c(), "[all enabled]") + ", supportsTlsExtensions=" + this.f448b + ')';
    }
}
