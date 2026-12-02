package p003A2;

import p099b2.InterfaceC1175i;
import p167t2.AbstractC2114N;

/* renamed from: A2.h */
/* loaded from: classes.dex */
public abstract class AbstractC0024h extends AbstractC2114N {

    /* renamed from: d */
    public ExecutorC0019c f75d;

    @Override // p167t2.AbstractC2160r
    /* renamed from: k */
    public final void mo81k(InterfaceC1175i interfaceC1175i, Runnable runnable) {
        ExecutorC0019c.m75f(this.f75d, runnable, false, 6);
    }

    @Override // p167t2.AbstractC2160r
    /* renamed from: l */
    public final void mo82l(InterfaceC1175i interfaceC1175i, Runnable runnable) {
        ExecutorC0019c.m75f(this.f75d, runnable, true, 2);
    }
}
