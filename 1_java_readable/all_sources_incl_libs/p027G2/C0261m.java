package p027G2;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0031a;
import p004B.C0040j;
import p010C1.AbstractC0087a;
import p011C2.C0114a;
import p011C2.C0117d;
import p011C2.C0118e;
import p011C2.C0122i;
import p011C2.C0124k;
import p011C2.C0125l;
import p011C2.C0126m;
import p011C2.C0127n;
import p011C2.C0129p;
import p011C2.C0133t;
import p011C2.C0135v;
import p011C2.C0136w;
import p011C2.C0138y;
import p011C2.EnumC0134u;
import p015D2.AbstractC0170c;
import p023F2.C0223b;
import p023F2.C0225d;
import p031H2.C0326g;
import p031H2.InterfaceC0324e;
import p034I1.C0338g;
import p035I2.C0356e;
import p039J2.AbstractC0383f;
import p039J2.AbstractC0385h;
import p039J2.C0376C;
import p039J2.C0393p;
import p039J2.C0394q;
import p039J2.C0401x;
import p039J2.C0402y;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p040K2.C0417n;
import p054O2.C0504c;
import p062Q2.AbstractC0680b;
import p062Q2.C0689k;
import p062Q2.C0695q;
import p062Q2.C0696r;
import p062Q2.C0704z;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p088Y1.AbstractC0929i;
import p163s2.AbstractC2050k;

/* renamed from: G2.m */
/* loaded from: classes.dex */
public final class C0261m extends AbstractC0385h {

    /* renamed from: b */
    public final C0138y f949b;

    /* renamed from: c */
    public Socket f950c;

    /* renamed from: d */
    public Socket f951d;

    /* renamed from: e */
    public C0125l f952e;

    /* renamed from: f */
    public EnumC0134u f953f;

    /* renamed from: g */
    public C0393p f954g;

    /* renamed from: h */
    public C0696r f955h;

    /* renamed from: i */
    public C0695q f956i;

    /* renamed from: j */
    public boolean f957j;

    /* renamed from: k */
    public boolean f958k;

    /* renamed from: l */
    public int f959l;

    /* renamed from: m */
    public int f960m;

    /* renamed from: n */
    public int f961n;

    /* renamed from: o */
    public int f962o;

    /* renamed from: p */
    public final ArrayList f963p;

    /* renamed from: q */
    public long f964q;

    public C0261m(C0262n c0262n, C0138y c0138y) {
        AbstractC1547i.m3505e("connectionPool", c0262n);
        AbstractC1547i.m3505e("route", c0138y);
        this.f949b = c0138y;
        this.f962o = 1;
        this.f963p = new ArrayList();
        this.f964q = Long.MAX_VALUE;
    }

    /* renamed from: d */
    public static void m643d(C0133t c0133t, C0138y c0138y, IOException iOException) {
        AbstractC1547i.m3505e("client", c0133t);
        AbstractC1547i.m3505e("failedRoute", c0138y);
        AbstractC1547i.m3505e("failure", iOException);
        if (c0138y.f589b.type() != Proxy.Type.DIRECT) {
            C0114a c0114a = c0138y.f588a;
            c0114a.f393g.connectFailed(c0114a.f394h.m290g(), c0138y.f589b.address(), iOException);
        }
        C0031a c0031a = c0133t.f524B;
        synchronized (c0031a) {
            ((LinkedHashSet) c0031a.f95c).add(c0138y);
        }
    }

    @Override // p039J2.AbstractC0385h
    /* renamed from: a */
    public final synchronized void mo644a(C0393p c0393p, C0376C c0376c) {
        AbstractC1547i.m3505e("connection", c0393p);
        AbstractC1547i.m3505e("settings", c0376c);
        this.f962o = (c0376c.f1321a & 16) != 0 ? c0376c.f1322b[4] : Integer.MAX_VALUE;
    }

    @Override // p039J2.AbstractC0385h
    /* renamed from: b */
    public final void mo645b(C0401x c0401x) {
        c0401x.m832c(8, null);
    }

    /* renamed from: c */
    public final void m646c(int i, int i3, int i4, int i5, boolean z2, C0258j c0258j) {
        C0138y c0138y;
        AbstractC1547i.m3505e("call", c0258j);
        if (this.f953f != null) {
            throw new IllegalStateException("already connected");
        }
        List list = this.f949b.f588a.f396j;
        C0250b c0250b = new C0250b(list);
        C0114a c0114a = this.f949b.f588a;
        if (c0114a.f389c == null) {
            if (!list.contains(C0122i.f446f)) {
                throw new C0263o(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f949b.f588a.f394h.f484d;
            C0417n c0417n = C0417n.f1487a;
            if (!C0417n.f1487a.mo852h(str)) {
                throw new C0263o(new UnknownServiceException(AbstractC0087a.m241n("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (c0114a.f395i.contains(EnumC0134u.f554g)) {
            throw new C0263o(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        C0263o c0263o = null;
        do {
            try {
                C0138y c0138y2 = this.f949b;
                if (c0138y2.f588a.f389c != null && c0138y2.f589b.type() == Proxy.Type.HTTP) {
                    m648f(i, i3, i4, c0258j);
                    if (this.f950c == null) {
                        c0138y = this.f949b;
                        if (c0138y.f588a.f389c == null && c0138y.f589b.type() == Proxy.Type.HTTP && this.f950c == null) {
                            throw new C0263o(new ProtocolException("Too many tunnel connections attempted: 21"));
                        }
                        this.f964q = System.nanoTime();
                        return;
                    }
                } else {
                    m647e(i, i3, c0258j);
                }
                m649g(c0250b, i5, c0258j);
                AbstractC1547i.m3505e("inetSocketAddress", this.f949b.f590c);
                c0138y = this.f949b;
                if (c0138y.f588a.f389c == null) {
                }
                this.f964q = System.nanoTime();
                return;
            } catch (IOException e) {
                Socket socket = this.f951d;
                if (socket != null) {
                    AbstractC0170c.m367d(socket);
                }
                Socket socket2 = this.f950c;
                if (socket2 != null) {
                    AbstractC0170c.m367d(socket2);
                }
                this.f951d = null;
                this.f950c = null;
                this.f955h = null;
                this.f956i = null;
                this.f952e = null;
                this.f953f = null;
                this.f954g = null;
                this.f962o = 1;
                AbstractC1547i.m3505e("inetSocketAddress", this.f949b.f590c);
                if (c0263o == null) {
                    c0263o = new C0263o(e);
                } else {
                    AbstractC0415l.m956a(c0263o.f969b, e);
                    c0263o.f970c = e;
                }
                if (!z2) {
                    throw c0263o;
                }
                c0250b.f895d = true;
                if (!c0250b.f894c) {
                    throw c0263o;
                }
                if (e instanceof ProtocolException) {
                    throw c0263o;
                }
                if (e instanceof InterruptedIOException) {
                    throw c0263o;
                }
                if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                    throw c0263o;
                }
                if (e instanceof SSLPeerUnverifiedException) {
                    throw c0263o;
                }
            }
        } while (e instanceof SSLException);
        throw c0263o;
    }

    /* renamed from: e */
    public final void m647e(int i, int i3, C0258j c0258j) {
        Socket createSocket;
        C0138y c0138y = this.f949b;
        Proxy proxy = c0138y.f589b;
        C0114a c0114a = c0138y.f588a;
        Proxy.Type type = proxy.type();
        int i4 = type == null ? -1 : AbstractC0259k.f945a[type.ordinal()];
        if (i4 == 1 || i4 == 2) {
            createSocket = c0114a.f388b.createSocket();
            AbstractC1547i.m3502b(createSocket);
        } else {
            createSocket = new Socket(proxy);
        }
        this.f950c = createSocket;
        InetSocketAddress inetSocketAddress = this.f949b.f590c;
        AbstractC1547i.m3505e("call", c0258j);
        AbstractC1547i.m3505e("inetSocketAddress", inetSocketAddress);
        createSocket.setSoTimeout(i3);
        try {
            C0417n c0417n = C0417n.f1487a;
            C0417n.f1487a.mo855e(createSocket, this.f949b.f590c, i);
            try {
                this.f955h = new C0696r(AbstractC0680b.m1453g(createSocket));
                this.f956i = new C0695q(AbstractC0680b.m1452f(createSocket));
            } catch (NullPointerException e) {
                if (AbstractC1547i.m3501a(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e3) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f949b.f590c);
            connectException.initCause(e3);
            throw connectException;
        }
    }

    /* renamed from: f */
    public final void m648f(int i, int i3, int i4, C0258j c0258j) {
        C0040j c0040j = new C0040j(3);
        C0138y c0138y = this.f949b;
        C0129p c0129p = c0138y.f588a.f394h;
        AbstractC1547i.m3505e("url", c0129p);
        c0040j.f117b = c0129p;
        c0040j.m158x("CONNECT", null);
        C0114a c0114a = c0138y.f588a;
        c0040j.m154t("Host", AbstractC0170c.m386w(c0114a.f394h, true));
        c0040j.m154t("Proxy-Connection", "Keep-Alive");
        c0040j.m154t("User-Agent", "okhttp/4.12.0");
        C0338g m139c = c0040j.m139c();
        C0126m c0126m = new C0126m();
        AbstractC0730a.m1580g("Proxy-Authenticate");
        AbstractC0730a.m1583j("OkHttp-Preemptive", "Proxy-Authenticate");
        c0126m.m275c("Proxy-Authenticate");
        c0126m.m273a("Proxy-Authenticate", "OkHttp-Preemptive");
        c0126m.m274b();
        c0114a.f392f.getClass();
        m647e(i, i3, c0258j);
        String str = "CONNECT " + AbstractC0170c.m386w((C0129p) m139c.f1171c, true) + " HTTP/1.1";
        C0696r c0696r = this.f955h;
        AbstractC1547i.m3502b(c0696r);
        C0695q c0695q = this.f956i;
        AbstractC1547i.m3502b(c0695q);
        C0264p c0264p = new C0264p(null, this, c0696r, c0695q);
        C0704z mo622c = c0696r.f2327b.mo622c();
        long j = i3;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        mo622c.mo1504g(j, timeUnit);
        c0695q.f2324b.mo617c().mo1504g(i4, timeUnit);
        c0264p.m667k((C0127n) m139c.f1173e, str);
        c0264p.mo660d();
        C0135v mo663g = c0264p.mo663g(false);
        AbstractC1547i.m3502b(mo663g);
        mo663g.f558a = m139c;
        C0136w m296a = mo663g.m296a();
        long m374k = AbstractC0170c.m374k(m296a);
        if (m374k != -1) {
            C0356e m666j = c0264p.m666j(m374k);
            AbstractC0170c.m384u(m666j, Integer.MAX_VALUE, timeUnit);
            m666j.close();
        }
        int i5 = m296a.f574e;
        if (i5 != 200) {
            if (i5 != 407) {
                throw new IOException(AbstractC0087a.m237j(i5, "Unexpected response code for CONNECT: "));
            }
            c0114a.f392f.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!c0696r.f2328c.m1464a() || !c0695q.f2325c.m1464a()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    /* renamed from: g */
    public final void m649g(C0250b c0250b, int i, C0258j c0258j) {
        SSLSocket sSLSocket;
        int i3 = 1;
        C0114a c0114a = this.f949b.f588a;
        SSLSocketFactory sSLSocketFactory = c0114a.f389c;
        EnumC0134u enumC0134u = EnumC0134u.f551d;
        if (sSLSocketFactory == null) {
            List list = c0114a.f395i;
            EnumC0134u enumC0134u2 = EnumC0134u.f554g;
            if (!list.contains(enumC0134u2)) {
                this.f951d = this.f950c;
                this.f953f = enumC0134u;
                return;
            } else {
                this.f951d = this.f950c;
                this.f953f = enumC0134u2;
                m654l(i);
                return;
            }
        }
        AbstractC1547i.m3505e("call", c0258j);
        C0114a c0114a2 = this.f949b.f588a;
        SSLSocketFactory sSLSocketFactory2 = c0114a2.f389c;
        SSLSocket sSLSocket2 = null;
        String str = null;
        try {
            AbstractC1547i.m3502b(sSLSocketFactory2);
            Socket socket = this.f950c;
            C0129p c0129p = c0114a2.f394h;
            Socket createSocket = sSLSocketFactory2.createSocket(socket, c0129p.f484d, c0129p.f485e, true);
            AbstractC1547i.m3503c("null cannot be cast to non-null type javax.net.ssl.SSLSocket", createSocket);
            sSLSocket = (SSLSocket) createSocket;
        } catch (Throwable th) {
            th = th;
        }
        try {
            C0122i m614a = c0250b.m614a(sSLSocket);
            if (m614a.f448b) {
                C0417n c0417n = C0417n.f1487a;
                C0417n.f1487a.mo850d(sSLSocket, c0114a2.f394h.f484d, c0114a2.f395i);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            AbstractC1547i.m3504d("sslSocketSession", session);
            C0125l m959b0 = AbstractC0415l.m959b0(session);
            HostnameVerifier hostnameVerifier = c0114a2.f390d;
            AbstractC1547i.m3502b(hostnameVerifier);
            if (hostnameVerifier.verify(c0114a2.f394h.f484d, session)) {
                C0118e c0118e = c0114a2.f391e;
                AbstractC1547i.m3502b(c0118e);
                this.f952e = new C0125l(m959b0.f466a, m959b0.f467b, m959b0.f468c, new C0117d(c0118e, m959b0, c0114a2, i3));
                c0118e.m263a(c0114a2.f394h.f484d, new C0124k(2, this));
                if (m614a.f448b) {
                    C0417n c0417n2 = C0417n.f1487a;
                    str = C0417n.f1487a.mo851f(sSLSocket);
                }
                this.f951d = sSLSocket;
                this.f955h = new C0696r(AbstractC0680b.m1453g(sSLSocket));
                this.f956i = new C0695q(AbstractC0680b.m1452f(sSLSocket));
                if (str != null) {
                    enumC0134u = AbstractC0407d.m896y(str);
                }
                this.f953f = enumC0134u;
                C0417n c0417n3 = C0417n.f1487a;
                C0417n.f1487a.mo925a(sSLSocket);
                if (this.f953f == EnumC0134u.f553f) {
                    m654l(i);
                    return;
                }
                return;
            }
            List m272a = m959b0.m272a();
            if (m272a.isEmpty()) {
                throw new SSLPeerUnverifiedException("Hostname " + c0114a2.f394h.f484d + " not verified (no certificates)");
            }
            Object obj = m272a.get(0);
            AbstractC1547i.m3503c("null cannot be cast to non-null type java.security.cert.X509Certificate", obj);
            X509Certificate x509Certificate = (X509Certificate) obj;
            StringBuilder sb = new StringBuilder("\n              |Hostname ");
            sb.append(c0114a2.f394h.f484d);
            sb.append(" not verified:\n              |    certificate: ");
            C0118e c0118e2 = C0118e.f418c;
            StringBuilder sb2 = new StringBuilder("sha256/");
            C0689k c0689k = C0689k.f2307e;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            AbstractC1547i.m3504d("publicKey.encoded", encoded);
            sb2.append(C0752e.m1605A(encoded).mo1488b("SHA-256").mo1487a());
            sb.append(sb2.toString());
            sb.append("\n              |    DN: ");
            sb.append(x509Certificate.getSubjectDN().getName());
            sb.append("\n              |    subjectAltNames: ");
            sb.append(AbstractC0929i.m1925w0(C0504c.m1129a(x509Certificate, 7), C0504c.m1129a(x509Certificate, 2)));
            sb.append("\n              ");
            throw new SSLPeerUnverifiedException(AbstractC2050k.m4306v0(sb.toString()));
        } catch (Throwable th2) {
            th = th2;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                C0417n c0417n4 = C0417n.f1487a;
                C0417n.f1487a.mo925a(sSLSocket2);
            }
            if (sSLSocket2 != null) {
                AbstractC0170c.m367d(sSLSocket2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a9, code lost:
    
        if (p054O2.C0504c.m1131c(r1, (java.security.cert.X509Certificate) r10) != false) goto L50;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m650h(C0114a c0114a, ArrayList arrayList) {
        C0125l c0125l;
        int i = 0;
        byte[] bArr = AbstractC0170c.f640a;
        if (this.f963p.size() < this.f962o && !this.f957j) {
            C0138y c0138y = this.f949b;
            if (!c0138y.f588a.m256a(c0114a)) {
                return false;
            }
            C0129p c0129p = c0114a.f394h;
            String str = c0129p.f484d;
            C0114a c0114a2 = c0138y.f588a;
            if (AbstractC1547i.m3501a(str, c0114a2.f394h.f484d)) {
                return true;
            }
            if (this.f954g != null && arrayList != null && !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C0138y c0138y2 = (C0138y) it.next();
                    Proxy.Type type = c0138y2.f589b.type();
                    Proxy.Type type2 = Proxy.Type.DIRECT;
                    if (type == type2 && c0138y.f589b.type() == type2) {
                        if (AbstractC1547i.m3501a(c0138y.f590c, c0138y2.f590c)) {
                            if (c0114a.f390d != C0504c.f1902a) {
                                return false;
                            }
                            byte[] bArr2 = AbstractC0170c.f640a;
                            C0129p c0129p2 = c0114a2.f394h;
                            if (c0129p.f485e == c0129p2.f485e) {
                                String str2 = c0129p2.f484d;
                                String str3 = c0129p.f484d;
                                if (!AbstractC1547i.m3501a(str3, str2)) {
                                    if (!this.f958k && (c0125l = this.f952e) != null) {
                                        List m272a = c0125l.m272a();
                                        if (!m272a.isEmpty()) {
                                            Object obj = m272a.get(0);
                                            AbstractC1547i.m3503c("null cannot be cast to non-null type java.security.cert.X509Certificate", obj);
                                        }
                                    }
                                }
                                try {
                                    C0118e c0118e = c0114a.f391e;
                                    AbstractC1547i.m3502b(c0118e);
                                    C0125l c0125l2 = this.f952e;
                                    AbstractC1547i.m3502b(c0125l2);
                                    List m272a2 = c0125l2.m272a();
                                    AbstractC1547i.m3505e("hostname", str3);
                                    AbstractC1547i.m3505e("peerCertificates", m272a2);
                                    c0118e.m263a(str3, new C0117d(c0118e, m272a2, str3, i));
                                    return true;
                                } catch (SSLPeerUnverifiedException unused) {
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: i */
    public final boolean m651i(boolean z2) {
        long j;
        byte[] bArr = AbstractC0170c.f640a;
        long nanoTime = System.nanoTime();
        Socket socket = this.f950c;
        AbstractC1547i.m3502b(socket);
        Socket socket2 = this.f951d;
        AbstractC1547i.m3502b(socket2);
        C0696r c0696r = this.f955h;
        AbstractC1547i.m3502b(c0696r);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        C0393p c0393p = this.f954g;
        if (c0393p != null) {
            synchronized (c0393p) {
                if (c0393p.f1385g) {
                    return false;
                }
                if (c0393p.f1394p < c0393p.f1393o) {
                    if (nanoTime >= c0393p.f1395q) {
                        return false;
                    }
                }
                return true;
            }
        }
        synchronized (this) {
            j = nanoTime - this.f964q;
        }
        if (j < 10000000000L || !z2) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                boolean z3 = !c0696r.m1513a();
                socket2.setSoTimeout(soTimeout);
                return z3;
            } catch (Throwable th) {
                socket2.setSoTimeout(soTimeout);
                throw th;
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    /* renamed from: j */
    public final InterfaceC0324e m652j(C0133t c0133t, C0326g c0326g) {
        AbstractC1547i.m3505e("client", c0133t);
        Socket socket = this.f951d;
        AbstractC1547i.m3502b(socket);
        C0696r c0696r = this.f955h;
        AbstractC1547i.m3502b(c0696r);
        C0695q c0695q = this.f956i;
        AbstractC1547i.m3502b(c0695q);
        C0393p c0393p = this.f954g;
        if (c0393p != null) {
            return new C0394q(c0133t, this, c0326g, c0393p);
        }
        int i = c0326g.f1129g;
        socket.setSoTimeout(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c0696r.f2327b.mo622c().mo1504g(i, timeUnit);
        c0695q.f2324b.mo617c().mo1504g(c0326g.f1130h, timeUnit);
        return new C0264p(c0133t, this, c0696r, c0695q);
    }

    /* renamed from: k */
    public final synchronized void m653k() {
        this.f957j = true;
    }

    /* renamed from: l */
    public final void m654l(int i) {
        Socket socket = this.f951d;
        AbstractC1547i.m3502b(socket);
        C0696r c0696r = this.f955h;
        AbstractC1547i.m3502b(c0696r);
        C0695q c0695q = this.f956i;
        AbstractC1547i.m3502b(c0695q);
        socket.setSoTimeout(0);
        C0225d c0225d = C0225d.f810i;
        C0264p c0264p = new C0264p(c0225d);
        String str = this.f949b.f588a.f394h.f484d;
        AbstractC1547i.m3505e("peerName", str);
        c0264p.f973c = socket;
        String str2 = AbstractC0170c.f646g + ' ' + str;
        AbstractC1547i.m3505e("<set-?>", str2);
        c0264p.f974d = str2;
        c0264p.f975e = c0696r;
        c0264p.f976f = c0695q;
        c0264p.f977g = this;
        c0264p.f971a = i;
        C0393p c0393p = new C0393p(c0264p);
        this.f954g = c0393p;
        C0376C c0376c = C0393p.f1378B;
        this.f962o = (c0376c.f1321a & 16) != 0 ? c0376c.f1322b[4] : Integer.MAX_VALUE;
        C0402y c0402y = c0393p.f1403y;
        synchronized (c0402y) {
            try {
                if (c0402y.f1452e) {
                    throw new IOException("closed");
                }
                Logger logger = C0402y.f1448g;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(AbstractC0170c.m372i(">> CONNECTION " + AbstractC0383f.f1351a.mo1490d(), new Object[0]));
                }
                C0695q c0695q2 = c0402y.f1449b;
                C0689k c0689k = AbstractC0383f.f1351a;
                c0695q2.getClass();
                AbstractC1547i.m3505e("byteString", c0689k);
                if (c0695q2.f2326d) {
                    throw new IllegalStateException("closed");
                }
                c0695q2.f2325c.m1483w(c0689k);
                c0695q2.m1510a();
                c0402y.f1449b.flush();
            } finally {
            }
        }
        C0402y c0402y2 = c0393p.f1403y;
        C0376C c0376c2 = c0393p.f1396r;
        synchronized (c0402y2) {
            try {
                AbstractC1547i.m3505e("settings", c0376c2);
                if (c0402y2.f1452e) {
                    throw new IOException("closed");
                }
                c0402y2.m843f(0, Integer.bitCount(c0376c2.f1321a) * 6, 4, 0);
                int i3 = 0;
                while (i3 < 10) {
                    boolean z2 = true;
                    if (((1 << i3) & c0376c2.f1321a) == 0) {
                        z2 = false;
                    }
                    if (z2) {
                        int i4 = i3 != 4 ? i3 != 7 ? i3 : 4 : 3;
                        C0695q c0695q3 = c0402y2.f1449b;
                        if (c0695q3.f2326d) {
                            throw new IllegalStateException("closed");
                        }
                        c0695q3.f2325c.m1460C(i4);
                        c0695q3.m1510a();
                        c0402y2.f1449b.m1512f(c0376c2.f1322b[i3]);
                    }
                    i3++;
                }
                c0402y2.f1449b.flush();
            } finally {
            }
        }
        if (c0393p.f1396r.m799a() != 65535) {
            c0393p.f1403y.m848n(0, r0 - 65535);
        }
        c0225d.m540e().m533c(new C0223b(c0393p.f1382d, c0393p.f1404z, 0), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        C0138y c0138y = this.f949b;
        sb.append(c0138y.f588a.f394h.f484d);
        sb.append(':');
        sb.append(c0138y.f588a.f394h.f485e);
        sb.append(", proxy=");
        sb.append(c0138y.f589b);
        sb.append(" hostAddress=");
        sb.append(c0138y.f590c);
        sb.append(" cipherSuite=");
        C0125l c0125l = this.f952e;
        if (c0125l == null || (obj = c0125l.f467b) == null) {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f953f);
        sb.append('}');
        return sb.toString();
    }
}
