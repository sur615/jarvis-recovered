package p165t0;

import java.util.ArrayList;
import p161s.C2012b;

/* renamed from: t0.n */
/* loaded from: classes.dex */
public final class C2087n extends AbstractC2086m {

    /* renamed from: a */
    public final /* synthetic */ C2012b f6979a;

    /* renamed from: b */
    public final /* synthetic */ ViewTreeObserverOnPreDrawListenerC2088o f6980b;

    public C2087n(ViewTreeObserverOnPreDrawListenerC2088o viewTreeObserverOnPreDrawListenerC2088o, C2012b c2012b) {
        this.f6980b = viewTreeObserverOnPreDrawListenerC2088o;
        this.f6979a = c2012b;
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: a */
    public final void mo4336a(AbstractC2085l abstractC2085l) {
        ((ArrayList) this.f6979a.getOrDefault(this.f6980b.f6982c, null)).remove(abstractC2085l);
        abstractC2085l.mo4358x(this);
    }
}
