package p027G2;

import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0031a;
import p011C2.C0114a;
import p011C2.C0127n;
import p011C2.C0129p;
import p011C2.C0133t;
import p011C2.C0135v;
import p011C2.C0136w;
import p011C2.EnumC0134u;
import p015D2.AbstractC0170c;
import p020F.C0201d;
import p023F2.C0225d;
import p031H2.AbstractC0325f;
import p031H2.InterfaceC0324e;
import p034I1.C0338g;
import p035I2.C0352a;
import p035I2.C0354c;
import p035I2.C0355d;
import p035I2.C0356e;
import p035I2.C0357f;
import p035I2.C0358g;
import p039J2.AbstractC0385h;
import p062Q2.C0695q;
import p062Q2.C0696r;
import p062Q2.InterfaceC0700v;
import p062Q2.InterfaceC0702x;
import p088Y1.C0938r;
import p092a.AbstractC0979a;

/* renamed from: G2.p */
/* loaded from: classes.dex */
public final class C0264p implements InterfaceC0324e {

    /* renamed from: a */
    public int f971a;

    /* renamed from: b */
    public final Object f972b;

    /* renamed from: c */
    public Object f973c;

    /* renamed from: d */
    public Object f974d;

    /* renamed from: e */
    public Object f975e;

    /* renamed from: f */
    public Object f976f;

    /* renamed from: g */
    public Object f977g;

    public C0264p(C0114a c0114a, C0031a c0031a, C0258j c0258j) {
        List m375l;
        AbstractC1547i.m3505e("routeDatabase", c0031a);
        AbstractC1547i.m3505e("call", c0258j);
        this.f972b = c0114a;
        this.f973c = c0031a;
        this.f974d = c0258j;
        C0938r c0938r = C0938r.f3124b;
        this.f975e = c0938r;
        this.f976f = c0938r;
        this.f977g = new ArrayList();
        C0129p c0129p = c0114a.f394h;
        AbstractC1547i.m3505e("url", c0129p);
        URI m290g = c0129p.m290g();
        if (m290g.getHost() == null) {
            m375l = AbstractC0170c.m375l(Proxy.NO_PROXY);
        } else {
            List<Proxy> select = c0114a.f393g.select(m290g);
            m375l = (select == null || select.isEmpty()) ? AbstractC0170c.m375l(Proxy.NO_PROXY) : AbstractC0170c.m387x(select);
        }
        this.f975e = m375l;
        this.f971a = 0;
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: a */
    public long mo657a(C0136w c0136w) {
        if (!AbstractC0325f.m710a(c0136w)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(C0136w.m297a(c0136w, "Transfer-Encoding"))) {
            return -1L;
        }
        return AbstractC0170c.m374k(c0136w);
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: b */
    public InterfaceC0702x mo658b(C0136w c0136w) {
        if (!AbstractC0325f.m710a(c0136w)) {
            return m666j(0L);
        }
        if ("chunked".equalsIgnoreCase(C0136w.m297a(c0136w, "Transfer-Encoding"))) {
            C0129p c0129p = (C0129p) c0136w.f571b.f1171c;
            if (this.f971a == 4) {
                this.f971a = 5;
                return new C0355d(this, c0129p);
            }
            throw new IllegalStateException(("state: " + this.f971a).toString());
        }
        long m374k = AbstractC0170c.m374k(c0136w);
        if (m374k != -1) {
            return m666j(m374k);
        }
        if (this.f971a == 4) {
            this.f971a = 5;
            ((C0261m) this.f973c).m653k();
            return new C0358g(this);
        }
        throw new IllegalStateException(("state: " + this.f971a).toString());
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: c */
    public InterfaceC0700v mo659c(C0338g c0338g, long j) {
        if ("chunked".equalsIgnoreCase(((C0127n) c0338g.f1173e).m277f("Transfer-Encoding"))) {
            if (this.f971a == 1) {
                this.f971a = 2;
                return new C0354c(this);
            }
            throw new IllegalStateException(("state: " + this.f971a).toString());
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f971a == 1) {
            this.f971a = 2;
            return new C0357f(this);
        }
        throw new IllegalStateException(("state: " + this.f971a).toString());
    }

    @Override // p031H2.InterfaceC0324e
    public void cancel() {
        Socket socket = ((C0261m) this.f973c).f950c;
        if (socket != null) {
            AbstractC0170c.m367d(socket);
        }
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: d */
    public void mo660d() {
        ((C0695q) this.f975e).flush();
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: e */
    public void mo661e() {
        ((C0695q) this.f975e).flush();
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: f */
    public void mo662f(C0338g c0338g) {
        Proxy.Type type = ((C0261m) this.f973c).f949b.f589b.type();
        AbstractC1547i.m3504d("connection.route().proxy.type()", type);
        StringBuilder sb = new StringBuilder();
        sb.append((String) c0338g.f1172d);
        sb.append(' ');
        C0129p c0129p = (C0129p) c0338g.f1171c;
        if (c0129p.f489i || type != Proxy.Type.HTTP) {
            String m285b = c0129p.m285b();
            String m287d = c0129p.m287d();
            if (m287d != null) {
                m285b = m285b + '?' + m287d;
            }
            sb.append(m285b);
        } else {
            sb.append(c0129p);
        }
        sb.append(" HTTP/1.1");
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("StringBuilder().apply(builderAction).toString()", sb2);
        m667k((C0127n) c0338g.f1173e, sb2);
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: g */
    public C0135v mo663g(boolean z2) {
        C0352a c0352a = (C0352a) this.f976f;
        int i = this.f971a;
        if (i != 1 && i != 2 && i != 3) {
            throw new IllegalStateException(("state: " + this.f971a).toString());
        }
        try {
            String m1522p = ((C0696r) c0352a.f1224c).m1522p(c0352a.f1223b);
            c0352a.f1223b -= m1522p.length();
            C0201d m2024K = AbstractC0979a.m2024K(m1522p);
            int i3 = m2024K.f726b;
            C0135v c0135v = new C0135v();
            c0135v.f559b = (EnumC0134u) m2024K.f727c;
            c0135v.f560c = i3;
            c0135v.f561d = (String) m2024K.f728d;
            c0135v.f563f = c0352a.m726f().m279h();
            if (z2 && i3 == 100) {
                return null;
            }
            if (i3 == 100) {
                this.f971a = 3;
                return c0135v;
            }
            if (102 > i3 || i3 >= 200) {
                this.f971a = 4;
                return c0135v;
            }
            this.f971a = 3;
            return c0135v;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(((C0261m) this.f973c).f949b.f588a.f394h.m289f()), e);
        }
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: h */
    public C0261m mo664h() {
        return (C0261m) this.f973c;
    }

    /* renamed from: i */
    public boolean m665i() {
        return this.f971a < ((List) this.f975e).size() || !((ArrayList) this.f977g).isEmpty();
    }

    /* renamed from: j */
    public C0356e m666j(long j) {
        if (this.f971a == 4) {
            this.f971a = 5;
            return new C0356e(this, j);
        }
        throw new IllegalStateException(("state: " + this.f971a).toString());
    }

    /* renamed from: k */
    public void m667k(C0127n c0127n, String str) {
        AbstractC1547i.m3505e("requestLine", str);
        if (this.f971a != 0) {
            throw new IllegalStateException(("state: " + this.f971a).toString());
        }
        C0695q c0695q = (C0695q) this.f975e;
        c0695q.mo1469i(str);
        c0695q.mo1469i("\r\n");
        int size = c0127n.size();
        for (int i = 0; i < size; i++) {
            c0695q.mo1469i(c0127n.m278g(i));
            c0695q.mo1469i(": ");
            c0695q.mo1469i(c0127n.m280i(i));
            c0695q.mo1469i("\r\n");
        }
        c0695q.mo1469i("\r\n");
        this.f971a = 1;
    }

    public C0264p(C0133t c0133t, C0261m c0261m, C0696r c0696r, C0695q c0695q) {
        AbstractC1547i.m3505e("connection", c0261m);
        AbstractC1547i.m3505e("source", c0696r);
        AbstractC1547i.m3505e("sink", c0695q);
        this.f972b = c0133t;
        this.f973c = c0261m;
        this.f974d = c0696r;
        this.f975e = c0695q;
        this.f976f = new C0352a(c0696r);
    }

    public C0264p(C0225d c0225d) {
        AbstractC1547i.m3505e("taskRunner", c0225d);
        this.f972b = c0225d;
        this.f977g = AbstractC0385h.f1355a;
    }
}
