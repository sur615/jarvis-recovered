package p186y2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: y2.l */
/* loaded from: classes.dex */
public class C2362l {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7805a = AtomicReferenceFieldUpdater.newUpdater(C2362l.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new C2364n(8, false);

    /* renamed from: a */
    public final boolean m4919a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7805a;
            C2364n c2364n = (C2364n) atomicReferenceFieldUpdater.get(this);
            int m4923a = c2364n.m4923a(runnable);
            if (m4923a == 0) {
                return true;
            }
            if (m4923a == 1) {
                C2364n m4925c = c2364n.m4925c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, c2364n, m4925c) && atomicReferenceFieldUpdater.get(this) == c2364n) {
                }
            } else if (m4923a == 2) {
                return false;
            }
        }
    }

    /* renamed from: b */
    public final void m4920b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7805a;
            C2364n c2364n = (C2364n) atomicReferenceFieldUpdater.get(this);
            if (c2364n.m4924b()) {
                return;
            }
            C2364n m4925c = c2364n.m4925c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c2364n, m4925c) && atomicReferenceFieldUpdater.get(this) == c2364n) {
            }
        }
    }

    /* renamed from: c */
    public final int m4921c() {
        C2364n c2364n = (C2364n) f7805a.get(this);
        c2364n.getClass();
        long j = C2364n.f7808f.get(c2364n);
        return (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j))) & 1073741823;
    }

    /* renamed from: d */
    public final Object m4922d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7805a;
            C2364n c2364n = (C2364n) atomicReferenceFieldUpdater.get(this);
            Object m4926d = c2364n.m4926d();
            if (m4926d != C2364n.f7809g) {
                return m4926d;
            }
            C2364n m4925c = c2364n.m4925c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c2364n, m4925c) && atomicReferenceFieldUpdater.get(this) == c2364n) {
            }
        }
    }
}
