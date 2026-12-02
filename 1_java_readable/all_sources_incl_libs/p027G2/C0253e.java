package p027G2;

import java.io.IOException;
import java.net.Socket;
import kotlin.jvm.internal.AbstractC1547i;
import p011C2.C0135v;
import p011C2.C0136w;
import p011C2.C0137x;
import p031H2.InterfaceC0324e;
import p039J2.C0377D;
import p039J2.C0378a;
import p062Q2.C0695q;
import p062Q2.C0696r;

/* renamed from: G2.e */
/* loaded from: classes.dex */
public final class C0253e {

    /* renamed from: a */
    public final C0258j f909a;

    /* renamed from: b */
    public final C0254f f910b;

    /* renamed from: c */
    public final InterfaceC0324e f911c;

    /* renamed from: d */
    public boolean f912d;

    /* renamed from: e */
    public final C0261m f913e;

    public C0253e(C0258j c0258j, C0254f c0254f, InterfaceC0324e interfaceC0324e) {
        AbstractC1547i.m3505e("call", c0258j);
        AbstractC1547i.m3505e("finder", c0254f);
        this.f909a = c0258j;
        this.f910b = c0254f;
        this.f911c = interfaceC0324e;
        this.f913e = interfaceC0324e.mo664h();
    }

    /* renamed from: a */
    public final IOException m624a(boolean z2, boolean z3, IOException iOException) {
        if (iOException != null) {
            m628e(iOException);
        }
        C0258j c0258j = this.f909a;
        if (z3) {
            if (iOException != null) {
                AbstractC1547i.m3505e("call", c0258j);
            } else {
                AbstractC1547i.m3505e("call", c0258j);
            }
        }
        if (z2) {
            if (iOException != null) {
                AbstractC1547i.m3505e("call", c0258j);
            } else {
                AbstractC1547i.m3505e("call", c0258j);
            }
        }
        return c0258j.m640h(this, z3, z2, iOException);
    }

    /* renamed from: b */
    public final C0260l m625b() {
        C0258j c0258j = this.f909a;
        if (c0258j.f937k) {
            throw new IllegalStateException("Check failed.");
        }
        c0258j.f937k = true;
        c0258j.f932f.m1455j();
        C0261m mo664h = this.f911c.mo664h();
        mo664h.getClass();
        Socket socket = mo664h.f951d;
        AbstractC1547i.m3502b(socket);
        C0696r c0696r = mo664h.f955h;
        AbstractC1547i.m3502b(c0696r);
        C0695q c0695q = mo664h.f956i;
        AbstractC1547i.m3502b(c0695q);
        socket.setSoTimeout(0);
        mo664h.m653k();
        return new C0260l(c0696r, c0695q, this);
    }

    /* renamed from: c */
    public final C0137x m626c(C0136w c0136w) {
        InterfaceC0324e interfaceC0324e = this.f911c;
        try {
            String m297a = C0136w.m297a(c0136w, "Content-Type");
            long mo657a = interfaceC0324e.mo657a(c0136w);
            return new C0137x(m297a, mo657a, new C0696r(new C0252d(this, interfaceC0324e.mo658b(c0136w), mo657a)), 1);
        } catch (IOException e) {
            AbstractC1547i.m3505e("call", this.f909a);
            m628e(e);
            throw e;
        }
    }

    /* renamed from: d */
    public final C0135v m627d(boolean z2) {
        try {
            C0135v mo663g = this.f911c.mo663g(z2);
            if (mo663g != null) {
                mo663g.f570m = this;
            }
            return mo663g;
        } catch (IOException e) {
            AbstractC1547i.m3505e("call", this.f909a);
            m628e(e);
            throw e;
        }
    }

    /* renamed from: e */
    public final void m628e(IOException iOException) {
        this.f912d = true;
        this.f910b.m631c(iOException);
        C0261m mo664h = this.f911c.mo664h();
        C0258j c0258j = this.f909a;
        synchronized (mo664h) {
            try {
                AbstractC1547i.m3505e("call", c0258j);
                if (!(iOException instanceof C0377D)) {
                    if (!(mo664h.f954g != null) || (iOException instanceof C0378a)) {
                        mo664h.f957j = true;
                        if (mo664h.f960m == 0) {
                            C0261m.m643d(c0258j.f928b, mo664h.f949b, iOException);
                            mo664h.f959l++;
                        }
                    }
                } else if (((C0377D) iOException).f1323b == 8) {
                    int i = mo664h.f961n + 1;
                    mo664h.f961n = i;
                    if (i > 1) {
                        mo664h.f957j = true;
                        mo664h.f959l++;
                    }
                } else if (((C0377D) iOException).f1323b != 9 || !c0258j.f942p) {
                    mo664h.f957j = true;
                    mo664h.f959l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
