package p011C2;

import java.net.ProtocolException;
import java.net.ProxySelector;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0031a;
import p004B.C0040j;
import p015D2.AbstractC0170c;
import p015D2.C0168a;
import p019E2.C0197c;
import p023F2.C0225d;
import p027G2.C0258j;
import p027G2.RunnableC0255g;
import p034I1.C0338g;
import p040K2.C0417n;
import p048M2.C0471a;
import p054O2.C0504c;
import p058P2.C0607f;
import p070S2.AbstractC0730a;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0935o;

/* renamed from: C2.t */
/* loaded from: classes.dex */
public final class C0133t implements Cloneable {

    /* renamed from: C */
    public static final List f521C = AbstractC0170c.m375l(EnumC0134u.f553f, EnumC0134u.f551d);

    /* renamed from: D */
    public static final List f522D = AbstractC0170c.m375l(C0122i.f445e, C0122i.f446f);

    /* renamed from: A */
    public final long f523A;

    /* renamed from: B */
    public final C0031a f524B;

    /* renamed from: b */
    public final C0040j f525b;

    /* renamed from: c */
    public final C0031a f526c;

    /* renamed from: d */
    public final List f527d;

    /* renamed from: e */
    public final List f528e;

    /* renamed from: f */
    public final C0168a f529f;

    /* renamed from: g */
    public final boolean f530g;

    /* renamed from: h */
    public final C0115b f531h;

    /* renamed from: i */
    public final boolean f532i;

    /* renamed from: j */
    public final boolean f533j;

    /* renamed from: k */
    public final C0115b f534k;

    /* renamed from: l */
    public final C0115b f535l;

    /* renamed from: m */
    public final ProxySelector f536m;

    /* renamed from: n */
    public final C0115b f537n;

    /* renamed from: o */
    public final SocketFactory f538o;

    /* renamed from: p */
    public final SSLSocketFactory f539p;

    /* renamed from: q */
    public final X509TrustManager f540q;

    /* renamed from: r */
    public final List f541r;

    /* renamed from: s */
    public final List f542s;

    /* renamed from: t */
    public final C0504c f543t;

    /* renamed from: u */
    public final C0118e f544u;

    /* renamed from: v */
    public final AbstractC0730a f545v;

    /* renamed from: w */
    public final int f546w;

    /* renamed from: x */
    public final int f547x;

    /* renamed from: y */
    public final int f548y;

    /* renamed from: z */
    public final int f549z;

    /* JADX WARN: Removed duplicated region for block: B:16:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0133t(C0132s c0132s) {
        List list;
        this.f525b = c0132s.f495a;
        this.f526c = c0132s.f496b;
        this.f527d = AbstractC0170c.m387x(c0132s.f497c);
        this.f528e = AbstractC0170c.m387x(c0132s.f498d);
        this.f529f = c0132s.f499e;
        this.f530g = c0132s.f500f;
        this.f531h = c0132s.f501g;
        this.f532i = c0132s.f502h;
        this.f533j = c0132s.f503i;
        this.f534k = c0132s.f504j;
        this.f535l = c0132s.f505k;
        ProxySelector proxySelector = c0132s.f506l;
        proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
        this.f536m = proxySelector == null ? C0471a.f1749a : proxySelector;
        this.f537n = c0132s.f507m;
        this.f538o = c0132s.f508n;
        List list2 = c0132s.f511q;
        this.f541r = list2;
        this.f542s = c0132s.f512r;
        this.f543t = c0132s.f513s;
        this.f546w = c0132s.f516v;
        this.f547x = c0132s.f517w;
        this.f548y = c0132s.f518x;
        this.f549z = c0132s.f519y;
        this.f523A = c0132s.f520z;
        C0031a c0031a = c0132s.f494A;
        this.f524B = c0031a == null ? new C0031a(7) : c0031a;
        if (list2 == null || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((C0122i) it.next()).f447a) {
                    SSLSocketFactory sSLSocketFactory = c0132s.f509o;
                    if (sSLSocketFactory != null) {
                        this.f539p = sSLSocketFactory;
                        AbstractC0730a abstractC0730a = c0132s.f515u;
                        AbstractC1547i.m3502b(abstractC0730a);
                        this.f545v = abstractC0730a;
                        X509TrustManager x509TrustManager = c0132s.f510p;
                        AbstractC1547i.m3502b(x509TrustManager);
                        this.f540q = x509TrustManager;
                        C0118e c0118e = c0132s.f514t;
                        c0118e.getClass();
                        this.f544u = AbstractC1547i.m3501a(c0118e.f420b, abstractC0730a) ? c0118e : new C0118e(c0118e.f419a, abstractC0730a);
                    } else {
                        C0417n c0417n = C0417n.f1487a;
                        X509TrustManager mo921m = C0417n.f1487a.mo921m();
                        this.f540q = mo921m;
                        this.f539p = C0417n.f1487a.mo924l(mo921m);
                        AbstractC0730a mo849b = C0417n.f1487a.mo849b(mo921m);
                        this.f545v = mo849b;
                        C0118e c0118e2 = c0132s.f514t;
                        c0118e2.getClass();
                        this.f544u = AbstractC1547i.m3501a(c0118e2.f420b, mo849b) ? c0118e2 : new C0118e(c0118e2.f419a, mo849b);
                    }
                    list = this.f527d;
                    AbstractC1547i.m3503c("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>", list);
                    if (!list.contains(null)) {
                        throw new IllegalStateException(("Null interceptor: " + list).toString());
                    }
                    List list3 = this.f528e;
                    AbstractC1547i.m3503c("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>", list3);
                    if (list3.contains(null)) {
                        throw new IllegalStateException(("Null network interceptor: " + list3).toString());
                    }
                    X509TrustManager x509TrustManager2 = this.f540q;
                    AbstractC0730a abstractC0730a2 = this.f545v;
                    SSLSocketFactory sSLSocketFactory2 = this.f539p;
                    List list4 = this.f541r;
                    if (list4 == null || !list4.isEmpty()) {
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            if (((C0122i) it2.next()).f447a) {
                                if (sSLSocketFactory2 == null) {
                                    throw new IllegalStateException("sslSocketFactory == null");
                                }
                                if (abstractC0730a2 == null) {
                                    throw new IllegalStateException("certificateChainCleaner == null");
                                }
                                if (x509TrustManager2 == null) {
                                    throw new IllegalStateException("x509TrustManager == null");
                                }
                                return;
                            }
                        }
                    }
                    if (sSLSocketFactory2 != null) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (abstractC0730a2 != null) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (x509TrustManager2 != null) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (!AbstractC1547i.m3501a(this.f544u, C0118e.f418c)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    return;
                }
            }
        }
        this.f539p = null;
        this.f545v = null;
        this.f540q = null;
        this.f544u = C0118e.f418c;
        list = this.f527d;
        AbstractC1547i.m3503c("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>", list);
        if (!list.contains(null)) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final C0607f m294a(C0338g c0338g, C0031a c0031a) {
        int i = 0;
        Object[] objArr = 0;
        C0607f c0607f = new C0607f(C0225d.f810i, c0338g, c0031a, new Random(), this.f549z, this.f523A);
        if (((C0127n) c0338g.f1173e).m277f("Sec-WebSocket-Extensions") != null) {
            c0607f.m1386c(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
        } else {
            C0132s c0132s = new C0132s();
            c0132s.f495a = this.f525b;
            c0132s.f496b = this.f526c;
            AbstractC0935o.m1936l0(c0132s.f497c, this.f527d);
            AbstractC0935o.m1936l0(c0132s.f498d, this.f528e);
            c0132s.f500f = this.f530g;
            c0132s.f501g = this.f531h;
            c0132s.f502h = this.f532i;
            c0132s.f503i = this.f533j;
            c0132s.f504j = this.f534k;
            c0132s.f505k = this.f535l;
            c0132s.f506l = this.f536m;
            c0132s.f507m = this.f537n;
            c0132s.f508n = this.f538o;
            c0132s.f509o = this.f539p;
            c0132s.f510p = this.f540q;
            c0132s.f511q = this.f541r;
            c0132s.f512r = this.f542s;
            c0132s.f513s = this.f543t;
            c0132s.f514t = this.f544u;
            c0132s.f515u = this.f545v;
            c0132s.f516v = this.f546w;
            c0132s.f517w = this.f547x;
            c0132s.f518x = this.f548y;
            c0132s.f519y = this.f549z;
            c0132s.f520z = this.f523A;
            c0132s.f494A = this.f524B;
            c0132s.f499e = new C0168a(i);
            List list = C0607f.f2077w;
            AbstractC1547i.m3505e("protocols", list);
            ArrayList m1914F0 = AbstractC0929i.m1914F0(list);
            EnumC0134u enumC0134u = EnumC0134u.f554g;
            if (!m1914F0.contains(enumC0134u) && !m1914F0.contains(EnumC0134u.f551d)) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + m1914F0).toString());
            }
            if (m1914F0.contains(enumC0134u) && m1914F0.size() > 1) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + m1914F0).toString());
            }
            if (m1914F0.contains(EnumC0134u.f550c)) {
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + m1914F0).toString());
            }
            if (m1914F0.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            m1914F0.remove(EnumC0134u.f552e);
            if (!m1914F0.equals(c0132s.f512r)) {
                c0132s.f494A = null;
            }
            List unmodifiableList = Collections.unmodifiableList(m1914F0);
            AbstractC1547i.m3504d("unmodifiableList(protocolsCopy)", unmodifiableList);
            c0132s.f512r = unmodifiableList;
            C0133t c0133t = new C0133t(c0132s);
            C0040j m717a = c0338g.m717a();
            m717a.m154t("Upgrade", "websocket");
            m717a.m154t("Connection", "Upgrade");
            m717a.m154t("Sec-WebSocket-Key", c0607f.f2083f);
            m717a.m154t("Sec-WebSocket-Version", "13");
            m717a.m154t("Sec-WebSocket-Extensions", "permessage-deflate");
            C0338g m139c = m717a.m139c();
            C0258j c0258j = new C0258j(c0133t, m139c, true);
            c0607f.f2084g = c0258j;
            C0197c c0197c = new C0197c(c0607f, m139c, 7, objArr == true ? 1 : 0);
            if (!c0258j.f933g.compareAndSet(false, true)) {
                throw new IllegalStateException("Already Executed");
            }
            C0417n c0417n = C0417n.f1487a;
            c0258j.f934h = C0417n.f1487a.mo856g();
            C0040j c0040j = c0133t.f525b;
            RunnableC0255g runnableC0255g = new RunnableC0255g(c0258j, c0197c);
            c0040j.getClass();
            synchronized (c0040j) {
                ((ArrayDeque) c0040j.f118c).add(runnableC0255g);
            }
            c0040j.m128B();
        }
        return c0607f;
    }

    public final Object clone() {
        return super.clone();
    }
}
