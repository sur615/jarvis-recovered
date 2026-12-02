package p011C2;

import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p015D2.AbstractC0170c;
import p040K2.AbstractC0407d;

/* renamed from: C2.a */
/* loaded from: classes.dex */
public final class C0114a {

    /* renamed from: a */
    public final C0115b f387a;

    /* renamed from: b */
    public final SocketFactory f388b;

    /* renamed from: c */
    public final SSLSocketFactory f389c;

    /* renamed from: d */
    public final HostnameVerifier f390d;

    /* renamed from: e */
    public final C0118e f391e;

    /* renamed from: f */
    public final C0115b f392f;

    /* renamed from: g */
    public final ProxySelector f393g;

    /* renamed from: h */
    public final C0129p f394h;

    /* renamed from: i */
    public final List f395i;

    /* renamed from: j */
    public final List f396j;

    public C0114a(String str, int i, C0115b c0115b, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C0118e c0118e, C0115b c0115b2, List list, List list2, ProxySelector proxySelector) {
        AbstractC1547i.m3505e("uriHost", str);
        AbstractC1547i.m3505e("dns", c0115b);
        AbstractC1547i.m3505e("socketFactory", socketFactory);
        AbstractC1547i.m3505e("proxyAuthenticator", c0115b2);
        AbstractC1547i.m3505e("protocols", list);
        AbstractC1547i.m3505e("connectionSpecs", list2);
        AbstractC1547i.m3505e("proxySelector", proxySelector);
        this.f387a = c0115b;
        this.f388b = socketFactory;
        this.f389c = sSLSocketFactory;
        this.f390d = hostnameVerifier;
        this.f391e = c0118e;
        this.f392f = c0115b2;
        this.f393g = proxySelector;
        C0128o c0128o = new C0128o();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            c0128o.f472a = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
            }
            c0128o.f472a = "https";
        }
        String m887p0 = AbstractC0407d.m887p0(C0115b.m260e(str, 0, 0, false, 7));
        if (m887p0 == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        c0128o.f475d = m887p0;
        if (1 > i || i >= 65536) {
            throw new IllegalArgumentException(AbstractC0087a.m237j(i, "unexpected port: ").toString());
        }
        c0128o.f476e = i;
        this.f394h = c0128o.m281a();
        this.f395i = AbstractC0170c.m387x(list);
        this.f396j = AbstractC0170c.m387x(list2);
    }

    /* renamed from: a */
    public final boolean m256a(C0114a c0114a) {
        AbstractC1547i.m3505e("that", c0114a);
        return AbstractC1547i.m3501a(this.f387a, c0114a.f387a) && AbstractC1547i.m3501a(this.f392f, c0114a.f392f) && AbstractC1547i.m3501a(this.f395i, c0114a.f395i) && AbstractC1547i.m3501a(this.f396j, c0114a.f396j) && AbstractC1547i.m3501a(this.f393g, c0114a.f393g) && AbstractC1547i.m3501a(null, null) && AbstractC1547i.m3501a(this.f389c, c0114a.f389c) && AbstractC1547i.m3501a(this.f390d, c0114a.f390d) && AbstractC1547i.m3501a(this.f391e, c0114a.f391e) && this.f394h.f485e == c0114a.f394h.f485e;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0114a) {
            C0114a c0114a = (C0114a) obj;
            if (AbstractC1547i.m3501a(this.f394h, c0114a.f394h) && m256a(c0114a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f391e) + ((Objects.hashCode(this.f390d) + ((Objects.hashCode(this.f389c) + ((this.f393g.hashCode() + ((this.f396j.hashCode() + ((this.f395i.hashCode() + ((this.f392f.hashCode() + ((this.f387a.hashCode() + AbstractC0087a.m234g(this.f394h.f488h, 527, 31)) * 31)) * 31)) * 31)) * 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        C0129p c0129p = this.f394h;
        sb.append(c0129p.f484d);
        sb.append(':');
        sb.append(c0129p.f485e);
        sb.append(", ");
        sb.append("proxySelector=" + this.f393g);
        sb.append('}');
        return sb.toString();
    }
}
