package p167t2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC1547i;
import p089Z.C0958p;
import p186y2.AbstractC2351a;
import p186y2.AbstractC2352b;
import p186y2.C2361k;

/* renamed from: t2.f0 */
/* loaded from: classes.dex */
public final class C2137f0 extends AbstractC2352b {

    /* renamed from: b */
    public final AbstractC2131c0 f7044b;

    /* renamed from: c */
    public C2143i0 f7045c;

    /* renamed from: d */
    public final /* synthetic */ C2139g0 f7046d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC2118S f7047e;

    public C2137f0(AbstractC2131c0 abstractC2131c0, C2139g0 c2139g0, InterfaceC2118S interfaceC2118S) {
        this.f7046d = c2139g0;
        this.f7047e = interfaceC2118S;
        this.f7044b = abstractC2131c0;
    }

    @Override // p186y2.AbstractC2352b
    /* renamed from: b */
    public final void mo4447b(Object obj, Object obj2) {
        C2361k c2361k = (C2361k) obj;
        boolean z2 = obj2 == null;
        C2361k c2361k2 = this.f7044b;
        C2361k c2361k3 = z2 ? c2361k2 : this.f7045c;
        if (c2361k3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C2361k.f7802b;
            while (!atomicReferenceFieldUpdater.compareAndSet(c2361k, this, c2361k3)) {
                if (atomicReferenceFieldUpdater.get(c2361k) != this) {
                    return;
                }
            }
            if (z2) {
                C2361k c2361k4 = this.f7045c;
                AbstractC1547i.m3502b(c2361k4);
                c2361k2.m4916g(c2361k4);
            }
        }
    }

    @Override // p186y2.AbstractC2352b
    /* renamed from: c */
    public final C0958p mo4448c(Object obj) {
        if (this.f7046d.m4468B() == this.f7047e) {
            return null;
        }
        return AbstractC2351a.f7782e;
    }
}
