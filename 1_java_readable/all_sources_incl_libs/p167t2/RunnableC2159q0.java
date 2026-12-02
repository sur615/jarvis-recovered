package p167t2;

import p108d2.AbstractC1379c;
import p186y2.C2370t;

/* renamed from: t2.q0 */
/* loaded from: classes.dex */
public final class RunnableC2159q0 extends C2370t implements Runnable {

    /* renamed from: f */
    public final long f7077f;

    public RunnableC2159q0(long j, AbstractC1379c abstractC1379c) {
        super(abstractC1379c, abstractC1379c.getContext());
        this.f7077f = j;
    }

    @Override // p167t2.C2139g0
    /* renamed from: I */
    public final String mo4474I() {
        return super.mo4474I() + "(timeMillis=" + this.f7077f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC2168v.m4507j(this.f7027d);
        m4481o(new C2157p0("Timed out waiting for " + this.f7077f + " ms", this));
    }
}
