package p031H2;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Iterator;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0040j;
import p010C1.AbstractC0087a;
import p011C2.C0114a;
import p011C2.C0115b;
import p011C2.C0118e;
import p011C2.C0126m;
import p011C2.C0127n;
import p011C2.C0128o;
import p011C2.C0129p;
import p011C2.C0133t;
import p011C2.C0135v;
import p011C2.C0136w;
import p011C2.C0137x;
import p011C2.C0138y;
import p011C2.InterfaceC0130q;
import p015D2.AbstractC0170c;
import p017E0.C0178e;
import p027G2.C0253e;
import p027G2.C0254f;
import p027G2.C0258j;
import p027G2.C0261m;
import p027G2.C0262n;
import p027G2.C0263o;
import p027G2.C0264p;
import p034I1.C0338g;
import p039J2.C0378a;
import p040K2.AbstractC0415l;
import p054O2.C0504c;
import p062Q2.C0691m;
import p062Q2.C0696r;
import p070S2.AbstractC0730a;
import p088Y1.C0938r;

/* renamed from: H2.a */
/* loaded from: classes.dex */
public final class C0320a implements InterfaceC0130q {

    /* renamed from: a */
    public final /* synthetic */ int f1118a = 0;

    /* renamed from: b */
    public final Object f1119b;

    public C0320a(C0115b c0115b) {
        AbstractC1547i.m3505e("cookieJar", c0115b);
        this.f1119b = c0115b;
    }

    /* renamed from: d */
    public static int m707d(C0136w c0136w, int i) {
        String m297a = C0136w.m297a(c0136w, "Retry-After");
        if (m297a == null) {
            return i;
        }
        if (!AbstractC0087a.m224B("\\d+", "compile(...)", m297a)) {
            return Integer.MAX_VALUE;
        }
        Integer valueOf = Integer.valueOf(m297a);
        AbstractC1547i.m3504d("valueOf(header)", valueOf);
        return valueOf.intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p011C2.InterfaceC0130q
    /* renamed from: a */
    public final C0136w mo291a(C0326g c0326g) {
        C0137x c0137x;
        C0938r c0938r;
        int i;
        SSLSocketFactory sSLSocketFactory;
        C0504c c0504c;
        C0118e c0118e;
        switch (this.f1118a) {
            case 0:
                C0338g c0338g = c0326g.f1127e;
                C0040j m717a = c0338g.m717a();
                boolean z2 = false;
                C0127n c0127n = (C0127n) c0338g.f1173e;
                String m277f = c0127n.m277f("Host");
                C0129p c0129p = (C0129p) c0338g.f1171c;
                if (m277f == null) {
                    m717a.m154t("Host", AbstractC0170c.m386w(c0129p, false));
                }
                if (c0127n.m277f("Connection") == null) {
                    m717a.m154t("Connection", "Keep-Alive");
                }
                if (c0127n.m277f("Accept-Encoding") == null && c0127n.m277f("Range") == null) {
                    m717a.m154t("Accept-Encoding", "gzip");
                    z2 = true;
                }
                C0115b c0115b = (C0115b) this.f1119b;
                c0115b.getClass();
                AbstractC1547i.m3505e("url", c0129p);
                if (c0127n.m277f("User-Agent") == null) {
                    m717a.m154t("User-Agent", "okhttp/4.12.0");
                }
                C0136w m713b = c0326g.m713b(m717a.m139c());
                C0127n c0127n2 = m713b.f576g;
                AbstractC0325f.m711b(c0115b, c0129p, c0127n2);
                C0135v m299f = m713b.m299f();
                m299f.f558a = c0338g;
                if (z2 && "gzip".equalsIgnoreCase(C0136w.m297a(m713b, "Content-Encoding")) && AbstractC0325f.m710a(m713b) && (c0137x = m713b.f577h) != null) {
                    C0691m c0691m = new C0691m(c0137x.m301b());
                    C0126m m279h = c0127n2.m279h();
                    m279h.m275c("Content-Encoding");
                    m279h.m275c("Content-Length");
                    m299f.f563f = m279h.m274b().m279h();
                    m299f.f564g = new C0137x(C0136w.m297a(m713b, "Content-Type"), -1L, new C0696r(c0691m), 1);
                }
                return m299f.m296a();
            default:
                C0338g c0338g2 = c0326g.f1127e;
                C0258j c0258j = c0326g.f1123a;
                C0938r c0938r2 = C0938r.f3124b;
                C0136w c0136w = null;
                int i3 = 0;
                C0338g c0338g3 = c0338g2;
                while (true) {
                    boolean z3 = true;
                    while (true) {
                        c0258j.getClass();
                        if (c0258j.f938l != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        synchronized (c0258j) {
                            try {
                                if (c0258j.f940n) {
                                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                }
                                if (c0258j.f939m) {
                                    throw new IllegalStateException("Check failed.");
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z3) {
                            C0262n c0262n = c0258j.f931e;
                            C0129p c0129p2 = (C0129p) c0338g3.f1171c;
                            boolean z4 = c0129p2.f489i;
                            C0133t c0133t = c0258j.f928b;
                            if (z4) {
                                SSLSocketFactory sSLSocketFactory2 = c0133t.f539p;
                                if (sSLSocketFactory2 == null) {
                                    throw new IllegalStateException("CLEARTEXT-only client");
                                }
                                C0504c c0504c2 = c0133t.f543t;
                                c0118e = c0133t.f544u;
                                sSLSocketFactory = sSLSocketFactory2;
                                c0504c = c0504c2;
                            } else {
                                sSLSocketFactory = null;
                                c0504c = null;
                                c0118e = null;
                            }
                            c0938r = c0938r2;
                            i = i3;
                            c0258j.f935i = new C0254f(c0262n, new C0114a(c0129p2.f484d, c0129p2.f485e, c0133t.f535l, c0133t.f538o, sSLSocketFactory, c0504c, c0118e, c0133t.f537n, c0133t.f542s, c0133t.f541r, c0133t.f536m), c0258j);
                        } else {
                            c0938r = c0938r2;
                            i = i3;
                        }
                        try {
                            if (c0258j.f942p) {
                                throw new IOException("Canceled");
                            }
                            try {
                                C0136w m713b2 = c0326g.m713b(c0338g3);
                                if (c0136w != null) {
                                    C0135v m299f2 = m713b2.m299f();
                                    C0135v m299f3 = c0136w.m299f();
                                    m299f3.f564g = null;
                                    C0136w m296a = m299f3.m296a();
                                    if (m296a.f577h != null) {
                                        throw new IllegalArgumentException("priorResponse.body != null");
                                    }
                                    m299f2.f567j = m296a;
                                    m713b2 = m299f2.m296a();
                                }
                                c0136w = m713b2;
                                c0338g3 = m708b(c0136w, c0258j.f938l);
                                if (c0338g3 == null) {
                                    c0258j.m638f(false);
                                    return c0136w;
                                }
                                C0137x c0137x2 = c0136w.f577h;
                                if (c0137x2 != null) {
                                    AbstractC0170c.m366c(c0137x2);
                                }
                                i3 = i + 1;
                                if (i3 > 20) {
                                    throw new ProtocolException("Too many follow-up requests: " + i3);
                                }
                                c0258j.m638f(true);
                                c0938r2 = c0938r;
                            } catch (C0263o e) {
                                C0938r c0938r3 = c0938r;
                                if (!m709c(e.f970c, c0258j, c0338g3, false)) {
                                    IOException iOException = e.f969b;
                                    AbstractC1547i.m3505e("<this>", iOException);
                                    Iterator it = c0938r3.iterator();
                                    while (it.hasNext()) {
                                        AbstractC0415l.m956a(iOException, (Exception) it.next());
                                    }
                                    throw iOException;
                                }
                                IOException iOException2 = e.f969b;
                                ArrayList arrayList = new ArrayList(c0938r3.size() + 1);
                                arrayList.addAll(c0938r3);
                                arrayList.add(iOException2);
                                c0258j.m638f(true);
                                c0938r2 = arrayList;
                                z3 = false;
                                i3 = i;
                            } catch (IOException e3) {
                                if (!m709c(e3, c0258j, c0338g3, !(e3 instanceof C0378a))) {
                                    Iterator it2 = c0938r.iterator();
                                    while (it2.hasNext()) {
                                        AbstractC0415l.m956a(e3, (Exception) it2.next());
                                    }
                                    throw e3;
                                }
                                ArrayList arrayList2 = new ArrayList(c0938r.size() + 1);
                                arrayList2.addAll(c0938r);
                                arrayList2.add(e3);
                                c0258j.m638f(true);
                                c0938r2 = arrayList2;
                                i3 = i;
                                z3 = false;
                            }
                        } catch (Throwable th2) {
                            c0258j.m638f(true);
                            throw th2;
                        }
                    }
                }
        }
    }

    /* renamed from: b */
    public C0338g m708b(C0136w c0136w, C0253e c0253e) {
        String m297a;
        C0128o c0128o;
        C0261m c0261m;
        C0138y c0138y = (c0253e == null || (c0261m = c0253e.f913e) == null) ? null : c0261m.f949b;
        int i = c0136w.f574e;
        String str = (String) c0136w.f571b.f1172d;
        if (i != 307 && i != 308) {
            if (i == 401) {
                ((C0133t) this.f1119b).f531h.getClass();
                return null;
            }
            if (i == 421) {
                if (c0253e == null || AbstractC1547i.m3501a(c0253e.f910b.f915b.f394h.f484d, c0253e.f913e.f949b.f588a.f394h.f484d)) {
                    return null;
                }
                C0261m c0261m2 = c0253e.f913e;
                synchronized (c0261m2) {
                    c0261m2.f958k = true;
                }
                return c0136w.f571b;
            }
            if (i == 503) {
                C0136w c0136w2 = c0136w.f580k;
                if ((c0136w2 == null || c0136w2.f574e != 503) && m707d(c0136w, Integer.MAX_VALUE) == 0) {
                    return c0136w.f571b;
                }
                return null;
            }
            if (i == 407) {
                AbstractC1547i.m3502b(c0138y);
                if (c0138y.f589b.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                ((C0133t) this.f1119b).f537n.getClass();
                return null;
            }
            if (i == 408) {
                if (!((C0133t) this.f1119b).f530g) {
                    return null;
                }
                C0136w c0136w3 = c0136w.f580k;
                if ((c0136w3 == null || c0136w3.f574e != 408) && m707d(c0136w, 0) <= 0) {
                    return c0136w.f571b;
                }
                return null;
            }
            switch (i) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        C0133t c0133t = (C0133t) this.f1119b;
        if (!c0133t.f532i || (m297a = C0136w.m297a(c0136w, "Location")) == null) {
            return null;
        }
        C0338g c0338g = c0136w.f571b;
        C0129p c0129p = (C0129p) c0338g.f1171c;
        c0129p.getClass();
        try {
            c0128o = new C0128o();
            c0128o.m283c(c0129p, m297a);
        } catch (IllegalArgumentException unused) {
            c0128o = null;
        }
        C0129p m281a = c0128o != null ? c0128o.m281a() : null;
        if (m281a == null) {
            return null;
        }
        if (!AbstractC1547i.m3501a(m281a.f481a, ((C0129p) c0338g.f1171c).f481a) && !c0133t.f533j) {
            return null;
        }
        C0040j m717a = c0338g.m717a();
        if (AbstractC0730a.m1565L(str)) {
            boolean equals = str.equals("PROPFIND");
            int i3 = c0136w.f574e;
            boolean z2 = equals || i3 == 308 || i3 == 307;
            if (str.equals("PROPFIND") || i3 == 308 || i3 == 307) {
                m717a.m158x(str, null);
            } else {
                m717a.m158x("GET", null);
            }
            if (!z2) {
                ((C0126m) m717a.f119d).m275c("Transfer-Encoding");
                ((C0126m) m717a.f119d).m275c("Content-Length");
                ((C0126m) m717a.f119d).m275c("Content-Type");
            }
        }
        if (!AbstractC0170c.m364a((C0129p) c0338g.f1171c, m281a)) {
            ((C0126m) m717a.f119d).m275c("Authorization");
        }
        m717a.f117b = m281a;
        return m717a.m139c();
    }

    /* renamed from: c */
    public boolean m709c(IOException iOException, C0258j c0258j, C0338g c0338g, boolean z2) {
        C0264p c0264p;
        boolean m665i;
        C0261m c0261m;
        if (!((C0133t) this.f1119b).f530g) {
            return false;
        }
        if ((z2 && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !(((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) : (iOException instanceof SocketTimeoutException) && !z2)) {
            return false;
        }
        C0254f c0254f = c0258j.f935i;
        AbstractC1547i.m3502b(c0254f);
        int i = c0254f.f919f;
        if (i == 0 && c0254f.f920g == 0 && c0254f.f921h == 0) {
            m665i = false;
        } else {
            if (c0254f.f922i == null) {
                C0138y c0138y = null;
                if (i <= 1 && c0254f.f920g <= 1 && c0254f.f921h <= 0 && (c0261m = c0254f.f916c.f936j) != null) {
                    synchronized (c0261m) {
                        if (c0261m.f959l == 0) {
                            if (AbstractC0170c.m364a(c0261m.f949b.f588a.f394h, c0254f.f915b.f394h)) {
                                c0138y = c0261m.f949b;
                            }
                        }
                    }
                }
                if (c0138y != null) {
                    c0254f.f922i = c0138y;
                } else {
                    C0178e c0178e = c0254f.f917d;
                    if ((c0178e == null || !c0178e.m422b()) && (c0264p = c0254f.f918e) != null) {
                        m665i = c0264p.m665i();
                    }
                }
            }
            m665i = true;
        }
        return m665i;
    }

    public C0320a(C0133t c0133t) {
        AbstractC1547i.m3505e("client", c0133t);
        this.f1119b = c0133t;
    }
}
