package p167t2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC1547i;
import p186y2.C2361k;
import p186y2.C2368r;

/* renamed from: t2.c0 */
/* loaded from: classes.dex */
public abstract class AbstractC2131c0 extends C2361k implements InterfaceC2121V, InterfaceC2105E, InterfaceC2118S {

    /* renamed from: e */
    public C2139g0 f7032e;

    @Override // p167t2.InterfaceC2105E
    /* renamed from: a */
    public final void mo4410a() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        C2139g0 m4441k = m4441k();
        while (true) {
            Object m4468B = m4441k.m4468B();
            if (m4468B instanceof AbstractC2131c0) {
                if (m4468B != this) {
                    return;
                }
                C2107G c2107g = AbstractC2168v.f7101j;
                do {
                    atomicReferenceFieldUpdater2 = C2139g0.f7053b;
                    if (atomicReferenceFieldUpdater2.compareAndSet(m4441k, m4468B, c2107g)) {
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(m4441k) == m4468B);
            } else {
                if (!(m4468B instanceof InterfaceC2118S) || ((InterfaceC2118S) m4468B).mo4413e() == null) {
                    return;
                }
                while (true) {
                    Object m4917h = m4917h();
                    if (m4917h instanceof C2368r) {
                        C2361k c2361k = ((C2368r) m4917h).f7818a;
                        return;
                    }
                    if (m4917h == this) {
                        return;
                    }
                    AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }", m4917h);
                    C2361k c2361k2 = (C2361k) m4917h;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = C2361k.f7804d;
                    C2368r c2368r = (C2368r) atomicReferenceFieldUpdater3.get(c2361k2);
                    if (c2368r == null) {
                        c2368r = new C2368r(c2361k2);
                        atomicReferenceFieldUpdater3.set(c2361k2, c2368r);
                    }
                    do {
                        atomicReferenceFieldUpdater = C2361k.f7802b;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, m4917h, c2368r)) {
                            c2361k2.m4915f();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == m4917h);
                }
            }
        }
    }

    @Override // p167t2.InterfaceC2118S
    /* renamed from: b */
    public final boolean mo4412b() {
        return true;
    }

    @Override // p167t2.InterfaceC2118S
    /* renamed from: e */
    public final C2143i0 mo4413e() {
        return null;
    }

    public InterfaceC2123X getParent() {
        return m4441k();
    }

    /* renamed from: k */
    public final C2139g0 m4441k() {
        C2139g0 c2139g0 = this.f7032e;
        if (c2139g0 != null) {
            return c2139g0;
        }
        AbstractC1547i.m3508h("job");
        throw null;
    }

    @Override // p186y2.C2361k
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC2168v.m4508k(this) + "[job@" + AbstractC2168v.m4508k(m4441k()) + ']';
    }
}
