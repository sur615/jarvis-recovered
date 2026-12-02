package p167t2;

import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.AbstractC1547i;
import p099b2.InterfaceC1175i;

/* renamed from: t2.c */
/* loaded from: classes.dex */
public final class C2130c extends AbstractC2126a {

    /* renamed from: e */
    public final Thread f7030e;

    /* renamed from: f */
    public final AbstractC2113M f7031f;

    public C2130c(InterfaceC1175i interfaceC1175i, Thread thread, AbstractC2113M abstractC2113M) {
        super(interfaceC1175i, true);
        this.f7030e = thread;
        this.f7031f = abstractC2113M;
    }

    @Override // p167t2.C2139g0
    /* renamed from: m */
    public final void mo4402m(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.f7030e;
        if (AbstractC1547i.m3501a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
