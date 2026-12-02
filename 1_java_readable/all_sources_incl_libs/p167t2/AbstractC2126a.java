package p167t2;

import kotlin.jvm.internal.AbstractC1561w;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p085X1.AbstractC0910f;
import p085X1.C0906b;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p133k2.InterfaceC1532p;
import p175v2.AbstractC2221j;
import p186y2.AbstractC2351a;

/* renamed from: t2.a */
/* loaded from: classes.dex */
public abstract class AbstractC2126a extends C2139g0 implements InterfaceC1170d, InterfaceC2164t {

    /* renamed from: d */
    public final InterfaceC1175i f7027d;

    public AbstractC2126a(InterfaceC1175i interfaceC1175i, boolean z2) {
        super(z2);
        m4470E((InterfaceC2123X) interfaceC1175i.get(C2162s.f7083c));
        this.f7027d = interfaceC1175i.plus(this);
    }

    @Override // p167t2.C2139g0
    /* renamed from: D */
    public final void mo4433D(C0906b c0906b) {
        AbstractC2168v.m4510m(this.f7027d, c0906b);
    }

    @Override // p167t2.C2139g0
    /* renamed from: L */
    public final void mo4434L(Object obj) {
        if (!(obj instanceof C2150m)) {
            mo4436S(obj);
        } else {
            C2150m c2150m = (C2150m) obj;
            mo4435R(c2150m.f7066a, C2150m.f7065b.get(c2150m) != 0);
        }
    }

    /* renamed from: R */
    public void mo4435R(Throwable th, boolean z2) {
    }

    /* renamed from: S */
    public void mo4436S(Object obj) {
    }

    /* renamed from: T */
    public final void m4437T(EnumC2166u enumC2166u, AbstractC2126a abstractC2126a, InterfaceC1532p interfaceC1532p) {
        int ordinal = enumC2166u.ordinal();
        if (ordinal == 0) {
            AbstractC2221j.m4638c(interfaceC1532p, abstractC2126a, this);
            return;
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                AbstractC0407d.m864S(AbstractC0407d.m886p(abstractC2126a, this, interfaceC1532p)).resumeWith(C0914j.f3069a);
                return;
            }
            if (ordinal != 3) {
                throw new C0906b();
            }
            try {
                InterfaceC1175i interfaceC1175i = this.f7027d;
                Object m4907m = AbstractC2351a.m4907m(interfaceC1175i, null);
                try {
                    AbstractC1561w.m3513a(2, interfaceC1532p);
                    Object invoke = interfaceC1532p.invoke(abstractC2126a, this);
                    if (invoke != EnumC1187a.f4024b) {
                        resumeWith(invoke);
                    }
                } finally {
                    AbstractC2351a.m4901g(interfaceC1175i, m4907m);
                }
            } catch (Throwable th) {
                resumeWith(AbstractC0730a.m1591s(th));
            }
        }
    }

    @Override // p167t2.InterfaceC2164t
    /* renamed from: g */
    public final InterfaceC1175i mo2239g() {
        return this.f7027d;
    }

    @Override // p099b2.InterfaceC1170d
    public final InterfaceC1175i getContext() {
        return this.f7027d;
    }

    @Override // p167t2.C2139g0
    /* renamed from: r */
    public final String mo4438r() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // p099b2.InterfaceC1170d
    public final void resumeWith(Object obj) {
        Throwable m1862a = AbstractC0910f.m1862a(obj);
        if (m1862a != null) {
            obj = new C2150m(m1862a, false);
        }
        Object m4473H = m4473H(obj);
        if (m4473H == AbstractC2168v.f7096e) {
            return;
        }
        mo4403n(m4473H);
    }
}
