package p003A2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: A2.n */
/* loaded from: classes.dex */
public final class C0030n {

    /* renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f89b = AtomicReferenceFieldUpdater.newUpdater(C0030n.class, Object.class, "lastScheduledTask$volatile");

    /* renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f90c = AtomicIntegerFieldUpdater.newUpdater(C0030n.class, "producerIndex$volatile");

    /* renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f91d = AtomicIntegerFieldUpdater.newUpdater(C0030n.class, "consumerIndex$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f92e = AtomicIntegerFieldUpdater.newUpdater(C0030n.class, "blockingTasksInBuffer$volatile");

    /* renamed from: a */
    public final AtomicReferenceArray f93a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    /* renamed from: a */
    public final AbstractRunnableC0025i m83a(AbstractRunnableC0025i abstractRunnableC0025i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f90c;
        if (atomicIntegerFieldUpdater.get(this) - f91d.get(this) == 127) {
            return abstractRunnableC0025i;
        }
        if (abstractRunnableC0025i.f77c.f78a == 1) {
            f92e.incrementAndGet(this);
        }
        int i = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f93a;
            if (atomicReferenceArray.get(i) == null) {
                atomicReferenceArray.lazySet(i, abstractRunnableC0025i);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    /* renamed from: b */
    public final AbstractRunnableC0025i m84b() {
        AbstractRunnableC0025i abstractRunnableC0025i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f91d;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i - f90c.get(this) == 0) {
                return null;
            }
            int i3 = i & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1) && (abstractRunnableC0025i = (AbstractRunnableC0025i) this.f93a.getAndSet(i3, null)) != null) {
                if (abstractRunnableC0025i.f77c.f78a == 1) {
                    f92e.decrementAndGet(this);
                }
                return abstractRunnableC0025i;
            }
        }
    }

    /* renamed from: c */
    public final AbstractRunnableC0025i m85c(int i, boolean z2) {
        int i3 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.f93a;
        AbstractRunnableC0025i abstractRunnableC0025i = (AbstractRunnableC0025i) atomicReferenceArray.get(i3);
        if (abstractRunnableC0025i != null) {
            if ((abstractRunnableC0025i.f77c.f78a == 1) == z2) {
                while (!atomicReferenceArray.compareAndSet(i3, abstractRunnableC0025i, null)) {
                    if (atomicReferenceArray.get(i3) != abstractRunnableC0025i) {
                    }
                }
                if (z2) {
                    f92e.decrementAndGet(this);
                }
                return abstractRunnableC0025i;
            }
        }
        return null;
    }
}
