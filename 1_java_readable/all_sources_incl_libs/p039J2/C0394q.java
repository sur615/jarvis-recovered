package p039J2;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p011C2.C0126m;
import p011C2.C0127n;
import p011C2.C0129p;
import p011C2.C0133t;
import p011C2.C0135v;
import p011C2.C0136w;
import p011C2.EnumC0134u;
import p015D2.AbstractC0170c;
import p020F.C0201d;
import p027G2.C0261m;
import p031H2.AbstractC0325f;
import p031H2.C0326g;
import p031H2.InterfaceC0324e;
import p034I1.C0338g;
import p062Q2.C0689k;
import p062Q2.InterfaceC0700v;
import p062Q2.InterfaceC0702x;
import p088Y1.AbstractC0935o;
import p092a.AbstractC0979a;
import p163s2.AbstractC2049j;

/* renamed from: J2.q */
/* loaded from: classes.dex */
public final class C0394q implements InterfaceC0324e {

    /* renamed from: g */
    public static final List f1405g = AbstractC0170c.m375l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: h */
    public static final List f1406h = AbstractC0170c.m375l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: a */
    public final C0261m f1407a;

    /* renamed from: b */
    public final C0326g f1408b;

    /* renamed from: c */
    public final C0393p f1409c;

    /* renamed from: d */
    public volatile C0401x f1410d;

    /* renamed from: e */
    public final EnumC0134u f1411e;

    /* renamed from: f */
    public volatile boolean f1412f;

    public C0394q(C0133t c0133t, C0261m c0261m, C0326g c0326g, C0393p c0393p) {
        AbstractC1547i.m3505e("client", c0133t);
        AbstractC1547i.m3505e("connection", c0261m);
        AbstractC1547i.m3505e("http2Connection", c0393p);
        this.f1407a = c0261m;
        this.f1408b = c0326g;
        this.f1409c = c0393p;
        EnumC0134u enumC0134u = EnumC0134u.f554g;
        this.f1411e = c0133t.f542s.contains(enumC0134u) ? enumC0134u : EnumC0134u.f553f;
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: a */
    public final long mo657a(C0136w c0136w) {
        if (AbstractC0325f.m710a(c0136w)) {
            return AbstractC0170c.m374k(c0136w);
        }
        return 0L;
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: b */
    public final InterfaceC0702x mo658b(C0136w c0136w) {
        C0401x c0401x = this.f1410d;
        AbstractC1547i.m3502b(c0401x);
        return c0401x.f1442i;
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: c */
    public final InterfaceC0700v mo659c(C0338g c0338g, long j) {
        C0401x c0401x = this.f1410d;
        AbstractC1547i.m3502b(c0401x);
        return c0401x.m835f();
    }

    @Override // p031H2.InterfaceC0324e
    public final void cancel() {
        this.f1412f = true;
        C0401x c0401x = this.f1410d;
        if (c0401x != null) {
            c0401x.m834e(9);
        }
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: d */
    public final void mo660d() {
        C0401x c0401x = this.f1410d;
        AbstractC1547i.m3502b(c0401x);
        c0401x.m835f().close();
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: e */
    public final void mo661e() {
        this.f1409c.flush();
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: f */
    public final void mo662f(C0338g c0338g) {
        int i;
        C0401x c0401x;
        if (this.f1410d != null) {
            return;
        }
        c0338g.getClass();
        C0127n c0127n = (C0127n) c0338g.f1173e;
        ArrayList arrayList = new ArrayList(c0127n.size() + 4);
        arrayList.add(new C0379b(C0379b.f1326f, (String) c0338g.f1172d));
        C0689k c0689k = C0379b.f1327g;
        C0129p c0129p = (C0129p) c0338g.f1171c;
        AbstractC1547i.m3505e("url", c0129p);
        String m285b = c0129p.m285b();
        String m287d = c0129p.m287d();
        if (m287d != null) {
            m285b = m285b + '?' + m287d;
        }
        arrayList.add(new C0379b(c0689k, m285b));
        String m277f = ((C0127n) c0338g.f1173e).m277f("Host");
        if (m277f != null) {
            arrayList.add(new C0379b(C0379b.f1329i, m277f));
        }
        arrayList.add(new C0379b(C0379b.f1328h, c0129p.f481a));
        int size = c0127n.size();
        for (int i3 = 0; i3 < size; i3++) {
            String m278g = c0127n.m278g(i3);
            Locale locale = Locale.US;
            String m244q = AbstractC0087a.m244q(locale, "US", m278g, locale, "this as java.lang.String).toLowerCase(locale)");
            if (!f1405g.contains(m244q) || (m244q.equals("te") && AbstractC1547i.m3501a(c0127n.m280i(i3), "trailers"))) {
                arrayList.add(new C0379b(m244q, c0127n.m280i(i3)));
            }
        }
        C0393p c0393p = this.f1409c;
        c0393p.getClass();
        boolean z2 = !false;
        synchronized (c0393p.f1403y) {
            synchronized (c0393p) {
                try {
                    if (c0393p.f1384f > 1073741823) {
                        c0393p.m817g(8);
                    }
                    if (c0393p.f1385g) {
                        throw new C0378a();
                    }
                    i = c0393p.f1384f;
                    c0393p.f1384f = i + 2;
                    c0401x = new C0401x(i, c0393p, z2, false, null);
                    if (c0401x.m837h()) {
                        c0393p.f1381c.put(Integer.valueOf(i), c0401x);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c0393p.f1403y.m845k(z2, i, arrayList);
        }
        c0393p.f1403y.flush();
        this.f1410d = c0401x;
        if (this.f1412f) {
            C0401x c0401x2 = this.f1410d;
            AbstractC1547i.m3502b(c0401x2);
            c0401x2.m834e(9);
            throw new IOException("Canceled");
        }
        C0401x c0401x3 = this.f1410d;
        AbstractC1547i.m3502b(c0401x3);
        C0400w c0400w = c0401x3.f1444k;
        long j = this.f1408b.f1129g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c0400w.mo1504g(j, timeUnit);
        C0401x c0401x4 = this.f1410d;
        AbstractC1547i.m3502b(c0401x4);
        c0401x4.f1445l.mo1504g(this.f1408b.f1130h, timeUnit);
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: g */
    public final C0135v mo663g(boolean z2) {
        C0127n c0127n;
        C0401x c0401x = this.f1410d;
        if (c0401x == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (c0401x) {
            c0401x.f1444k.m1454i();
            while (c0401x.f1440g.isEmpty() && c0401x.f1446m == 0) {
                try {
                    c0401x.m840k();
                } catch (Throwable th) {
                    c0401x.f1444k.m829l();
                    throw th;
                }
            }
            c0401x.f1444k.m829l();
            if (c0401x.f1440g.isEmpty()) {
                IOException iOException = c0401x.f1447n;
                if (iOException != null) {
                    throw iOException;
                }
                int i = c0401x.f1446m;
                AbstractC0087a.m251x(i);
                throw new C0377D(i);
            }
            Object removeFirst = c0401x.f1440g.removeFirst();
            AbstractC1547i.m3504d("headersQueue.removeFirst()", removeFirst);
            c0127n = (C0127n) removeFirst;
        }
        EnumC0134u enumC0134u = this.f1411e;
        AbstractC1547i.m3505e("protocol", enumC0134u);
        ArrayList arrayList = new ArrayList(20);
        int size = c0127n.size();
        C0201d c0201d = null;
        for (int i3 = 0; i3 < size; i3++) {
            String m278g = c0127n.m278g(i3);
            String m280i = c0127n.m280i(i3);
            if (AbstractC1547i.m3501a(m278g, ":status")) {
                c0201d = AbstractC0979a.m2024K("HTTP/1.1 " + m280i);
            } else if (!f1406h.contains(m278g)) {
                AbstractC1547i.m3505e("name", m278g);
                AbstractC1547i.m3505e("value", m280i);
                arrayList.add(m278g);
                arrayList.add(AbstractC2049j.m4303h1(m280i).toString());
            }
        }
        if (c0201d == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        C0135v c0135v = new C0135v();
        c0135v.f559b = enumC0134u;
        c0135v.f560c = c0201d.f726b;
        c0135v.f561d = (String) c0201d.f728d;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        C0126m c0126m = new C0126m();
        AbstractC0935o.m1937m0(c0126m.f470a, strArr);
        c0135v.f563f = c0126m;
        if (z2 && c0135v.f560c == 100) {
            return null;
        }
        return c0135v;
    }

    @Override // p031H2.InterfaceC0324e
    /* renamed from: h */
    public final C0261m mo664h() {
        return this.f1407a;
    }
}
