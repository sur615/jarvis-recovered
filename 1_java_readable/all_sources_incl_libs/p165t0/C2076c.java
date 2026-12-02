package p165t0;

import android.view.ViewGroup;
import p092a.AbstractC0979a;

/* renamed from: t0.c */
/* loaded from: classes.dex */
public final class C2076c extends AbstractC2086m {

    /* renamed from: a */
    public boolean f6923a = false;

    /* renamed from: b */
    public final ViewGroup f6924b;

    public C2076c(ViewGroup viewGroup) {
        this.f6924b = viewGroup;
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: a */
    public final void mo4336a(AbstractC2085l abstractC2085l) {
        if (!this.f6923a) {
            AbstractC0979a.m2037Z(this.f6924b, false);
        }
        abstractC2085l.mo4358x(this);
    }

    @Override // p165t0.AbstractC2086m, p165t0.InterfaceC2083j
    /* renamed from: c */
    public final void mo4337c(AbstractC2085l abstractC2085l) {
        AbstractC0979a.m2037Z(this.f6924b, false);
        this.f6923a = true;
    }

    @Override // p165t0.AbstractC2086m, p165t0.InterfaceC2083j
    /* renamed from: d */
    public final void mo4338d() {
        AbstractC0979a.m2037Z(this.f6924b, false);
    }

    @Override // p165t0.AbstractC2086m, p165t0.InterfaceC2083j
    /* renamed from: e */
    public final void mo4339e() {
        AbstractC0979a.m2037Z(this.f6924b, true);
    }
}
