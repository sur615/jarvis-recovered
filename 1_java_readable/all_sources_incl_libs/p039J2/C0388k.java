package p039J2;

import java.io.IOException;
import p015D2.AbstractC0170c;
import p085X1.C0914j;
import p133k2.InterfaceC1517a;

/* renamed from: J2.k */
/* loaded from: classes.dex */
public final class C0388k implements InterfaceC1517a {

    /* renamed from: b */
    public final C0397t f1363b;

    /* renamed from: c */
    public final /* synthetic */ C0393p f1364c;

    public C0388k(C0393p c0393p, C0397t c0397t) {
        this.f1364c = c0393p;
        this.f1363b = c0397t;
    }

    @Override // p133k2.InterfaceC1517a
    public final Object invoke() {
        C0393p c0393p = this.f1364c;
        C0397t c0397t = this.f1363b;
        try {
        } catch (IOException e) {
            c0393p.m814a(2, 2, e);
        } catch (Throwable th) {
            c0393p.m814a(3, 3, null);
            AbstractC0170c.m366c(c0397t);
            throw th;
        }
        if (!c0397t.m823a(true, this)) {
            throw new IOException("Required SETTINGS preface not received");
        }
        while (c0397t.m823a(false, this)) {
        }
        c0393p.m814a(1, 9, null);
        AbstractC0170c.m366c(c0397t);
        return C0914j.f3069a;
    }
}
