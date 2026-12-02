package p031H2;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.AbstractC1547i;
import p011C2.C0127n;
import p011C2.C0135v;
import p011C2.C0136w;
import p011C2.C0137x;
import p011C2.InterfaceC0130q;
import p015D2.AbstractC0170c;
import p027G2.C0253e;
import p027G2.C0258j;
import p027G2.C0261m;
import p034I1.C0338g;
import p039J2.C0378a;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;

/* renamed from: H2.b */
/* loaded from: classes.dex */
public final class C0321b implements InterfaceC0130q {

    /* renamed from: a */
    public final boolean f1120a;

    public C0321b(boolean z2) {
        this.f1120a = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2 A[Catch: IOException -> 0x00b5, TryCatch #2 {IOException -> 0x00b5, blocks: (B:16:0x00a0, B:20:0x00a8, B:21:0x00c5, B:23:0x00d5, B:31:0x00ee, B:33:0x00f2, B:36:0x00ff, B:38:0x0112, B:39:0x011c, B:40:0x0126, B:44:0x00df, B:45:0x00b7), top: B:15:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ff A[Catch: IOException -> 0x00b5, TryCatch #2 {IOException -> 0x00b5, blocks: (B:16:0x00a0, B:20:0x00a8, B:21:0x00c5, B:23:0x00d5, B:31:0x00ee, B:33:0x00f2, B:36:0x00ff, B:38:0x0112, B:39:0x011c, B:40:0x0126, B:44:0x00df, B:45:0x00b7), top: B:15:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f7  */
    @Override // p011C2.InterfaceC0130q
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0136w mo291a(C0326g c0326g) {
        IOException iOException;
        C0136w m296a;
        int i;
        C0136w m296a2;
        C0137x c0137x;
        C0253e c0253e = c0326g.f1126d;
        AbstractC1547i.m3502b(c0253e);
        C0258j c0258j = c0253e.f909a;
        InterfaceC0324e interfaceC0324e = c0253e.f911c;
        C0261m c0261m = c0253e.f913e;
        C0338g c0338g = c0326g.f1127e;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                AbstractC1547i.m3505e("call", c0258j);
                interfaceC0324e.mo662f(c0338g);
                AbstractC0730a.m1565L((String) c0338g.f1172d);
                c0258j.m640h(c0253e, true, false, null);
            } catch (IOException e) {
                if (e instanceof C0378a) {
                    throw e;
                }
                if (!c0253e.f912d) {
                    throw e;
                }
                iOException = e;
            }
            try {
                interfaceC0324e.mo660d();
                iOException = null;
                try {
                    C0135v m627d = c0253e.m627d(false);
                    AbstractC1547i.m3502b(m627d);
                    AbstractC1547i.m3505e("call", c0258j);
                    m627d.f558a = c0338g;
                    m627d.f562e = c0261m.f952e;
                    m627d.f568k = currentTimeMillis;
                    m627d.f569l = System.currentTimeMillis();
                    m296a = m627d.m296a();
                    i = m296a.f574e;
                } catch (IOException e3) {
                    e = e3;
                }
                try {
                    if (i != 100) {
                        if (102 <= i && i < 200) {
                        }
                        AbstractC1547i.m3505e("call", c0258j);
                        if (this.f1120a || i != 101) {
                            C0135v m299f = m296a.m299f();
                            m299f.f564g = c0253e.m626c(m296a);
                            m296a2 = m299f.m296a();
                        } else {
                            C0135v m299f2 = m296a.m299f();
                            m299f2.f564g = AbstractC0170c.f642c;
                            m296a2 = m299f2.m296a();
                        }
                        if (!"close".equalsIgnoreCase(((C0127n) m296a2.f571b.f1173e).m277f("Connection")) || "close".equalsIgnoreCase(C0136w.m297a(m296a2, "Connection"))) {
                            interfaceC0324e.mo664h().m653k();
                        }
                        if (i != 204 || i == 205) {
                            c0137x = m296a2.f577h;
                            if ((c0137x == null ? c0137x.m300a() : -1L) > 0) {
                                StringBuilder sb = new StringBuilder("HTTP ");
                                sb.append(i);
                                sb.append(" had non-zero Content-Length: ");
                                C0137x c0137x2 = m296a2.f577h;
                                sb.append(c0137x2 != null ? Long.valueOf(c0137x2.m300a()) : null);
                                throw new ProtocolException(sb.toString());
                            }
                        }
                        return m296a2;
                    }
                    if (this.f1120a) {
                    }
                    C0135v m299f3 = m296a.m299f();
                    m299f3.f564g = c0253e.m626c(m296a);
                    m296a2 = m299f3.m296a();
                    if (!"close".equalsIgnoreCase(((C0127n) m296a2.f571b.f1173e).m277f("Connection"))) {
                    }
                    interfaceC0324e.mo664h().m653k();
                    if (i != 204) {
                    }
                    c0137x = m296a2.f577h;
                    if ((c0137x == null ? c0137x.m300a() : -1L) > 0) {
                    }
                    return m296a2;
                } catch (IOException e4) {
                    e = e4;
                    if (iOException == null) {
                        throw e;
                    }
                    AbstractC0415l.m956a(iOException, e);
                    throw iOException;
                }
                C0135v m627d2 = c0253e.m627d(false);
                AbstractC1547i.m3502b(m627d2);
                m627d2.f558a = c0338g;
                m627d2.f562e = c0261m.f952e;
                m627d2.f568k = currentTimeMillis;
                m627d2.f569l = System.currentTimeMillis();
                m296a = m627d2.m296a();
                i = m296a.f574e;
                AbstractC1547i.m3505e("call", c0258j);
            } catch (IOException e5) {
                c0253e.m628e(e5);
                throw e5;
            }
        } catch (IOException e6) {
            AbstractC1547i.m3505e("call", c0258j);
            c0253e.m628e(e6);
            throw e6;
        }
    }
}
