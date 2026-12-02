package androidx.lifecycle;

/* renamed from: androidx.lifecycle.C */
/* loaded from: classes.dex */
public abstract class AbstractC1002C {

    /* renamed from: b */
    public final InterfaceC1005F f3569b;

    /* renamed from: c */
    public boolean f3570c;

    /* renamed from: d */
    public int f3571d = -1;

    /* renamed from: e */
    public final /* synthetic */ AbstractC1003D f3572e;

    public AbstractC1002C(AbstractC1003D abstractC1003D, InterfaceC1005F interfaceC1005F) {
        this.f3572e = abstractC1003D;
        this.f3569b = interfaceC1005F;
    }

    /* renamed from: b */
    public final void m2198b(boolean z2) {
        if (z2 == this.f3570c) {
            return;
        }
        this.f3570c = z2;
        int i = z2 ? 1 : -1;
        AbstractC1003D abstractC1003D = this.f3572e;
        abstractC1003D.changeActiveCounter(i);
        if (this.f3570c) {
            abstractC1003D.dispatchingValue(this);
        }
    }

    /* renamed from: c */
    public void mo2196c() {
    }

    /* renamed from: d */
    public boolean mo2197d(InterfaceC1055v interfaceC1055v) {
        return false;
    }

    /* renamed from: e */
    public abstract boolean mo2194e();
}
