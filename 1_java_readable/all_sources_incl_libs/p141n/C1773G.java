package p141n;

import p138m.InterfaceC1653C;

/* renamed from: n.G */
/* loaded from: classes.dex */
public final class C1773G extends AbstractViewOnTouchListenerC1861u0 {

    /* renamed from: k */
    public final /* synthetic */ C1783L f6214k;

    /* renamed from: l */
    public final /* synthetic */ C1789O f6215l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1773G(C1789O c1789o, C1789O c1789o2, C1783L c1783l) {
        super(c1789o2);
        this.f6215l = c1789o;
        this.f6214k = c1783l;
    }

    @Override // p141n.AbstractViewOnTouchListenerC1861u0
    /* renamed from: b */
    public final InterfaceC1653C mo3742b() {
        return this.f6214k;
    }

    @Override // p141n.AbstractViewOnTouchListenerC1861u0
    /* renamed from: c */
    public final boolean mo3743c() {
        C1789O c1789o = this.f6215l;
        if (c1789o.getInternalPopup().mo4022b()) {
            return true;
        }
        c1789o.f6258g.mo4024d(c1789o.getTextDirection(), c1789o.getTextAlignment());
        return true;
    }
}
