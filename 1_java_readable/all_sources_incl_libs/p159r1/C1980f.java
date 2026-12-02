package p159r1;

import java.util.List;
import p151p1.AbstractC1947p;
import p151p1.C1935d;
import p151p1.InterfaceC1948q;
import p177w1.C2247a;
import p181x1.C2293a;
import p181x1.C2294b;

/* renamed from: r1.f */
/* loaded from: classes.dex */
public final class C1980f extends AbstractC1947p {

    /* renamed from: a */
    public AbstractC1947p f6661a;

    /* renamed from: b */
    public final /* synthetic */ boolean f6662b;

    /* renamed from: c */
    public final /* synthetic */ boolean f6663c;

    /* renamed from: d */
    public final /* synthetic */ C1935d f6664d;

    /* renamed from: e */
    public final /* synthetic */ C2247a f6665e;

    /* renamed from: f */
    public final /* synthetic */ C1981g f6666f;

    public C1980f(C1981g c1981g, boolean z2, boolean z3, C1935d c1935d, C2247a c2247a) {
        this.f6666f = c1981g;
        this.f6662b = z2;
        this.f6663c = z3;
        this.f6664d = c1935d;
        this.f6665e = c2247a;
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: a */
    public final Object mo4183a(C2293a c2293a) {
        if (this.f6662b) {
            c2293a.m4802H();
            return null;
        }
        AbstractC1947p abstractC1947p = this.f6661a;
        if (abstractC1947p == null) {
            C2247a c2247a = this.f6665e;
            C1935d c1935d = this.f6664d;
            List<InterfaceC1948q> list = c1935d.f6605e;
            InterfaceC1948q interfaceC1948q = this.f6666f;
            if (!list.contains(interfaceC1948q)) {
                interfaceC1948q = c1935d.f6604d;
            }
            boolean z2 = false;
            for (InterfaceC1948q interfaceC1948q2 : list) {
                if (z2) {
                    AbstractC1947p mo4193a = interfaceC1948q2.mo4193a(c1935d, c2247a);
                    if (mo4193a != null) {
                        this.f6661a = mo4193a;
                        abstractC1947p = mo4193a;
                    }
                } else if (interfaceC1948q2 == interfaceC1948q) {
                    z2 = true;
                }
            }
            throw new IllegalArgumentException("GSON cannot serialize " + c2247a);
        }
        return abstractC1947p.mo4183a(c2293a);
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: b */
    public final void mo4184b(C2294b c2294b, Object obj) {
        if (this.f6663c) {
            c2294b.m4832o();
            return;
        }
        AbstractC1947p abstractC1947p = this.f6661a;
        if (abstractC1947p == null) {
            C2247a c2247a = this.f6665e;
            C1935d c1935d = this.f6664d;
            List<InterfaceC1948q> list = c1935d.f6605e;
            InterfaceC1948q interfaceC1948q = this.f6666f;
            if (!list.contains(interfaceC1948q)) {
                interfaceC1948q = c1935d.f6604d;
            }
            boolean z2 = false;
            for (InterfaceC1948q interfaceC1948q2 : list) {
                if (z2) {
                    AbstractC1947p mo4193a = interfaceC1948q2.mo4193a(c1935d, c2247a);
                    if (mo4193a != null) {
                        this.f6661a = mo4193a;
                        abstractC1947p = mo4193a;
                    }
                } else if (interfaceC1948q2 == interfaceC1948q) {
                    z2 = true;
                }
            }
            throw new IllegalArgumentException("GSON cannot serialize " + c2247a);
        }
        abstractC1947p.mo4184b(c2294b, obj);
    }
}
