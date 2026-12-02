package p003A2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1558t;
import p089Z.C0958p;

/* renamed from: A2.a */
/* loaded from: classes.dex */
public final class C0017a extends Thread {

    /* renamed from: j */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f45j = AtomicIntegerFieldUpdater.newUpdater(C0017a.class, "workerCtl$volatile");

    /* renamed from: b */
    public final C0030n f46b;

    /* renamed from: c */
    public final C1558t f47c;

    /* renamed from: d */
    public EnumC0018b f48d;

    /* renamed from: e */
    public long f49e;

    /* renamed from: f */
    public long f50f;

    /* renamed from: g */
    public int f51g;

    /* renamed from: h */
    public boolean f52h;

    /* renamed from: i */
    public final /* synthetic */ ExecutorC0019c f53i;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public C0017a(ExecutorC0019c executorC0019c, int i) {
        this.f53i = executorC0019c;
        setDaemon(true);
        setContextClassLoader(executorC0019c.getClass().getClassLoader());
        this.f46b = new C0030n();
        this.f47c = new C1558t();
        this.f48d = EnumC0018b.f57e;
        this.nextParkedWorker = ExecutorC0019c.f63l;
        int nanoTime = (int) System.nanoTime();
        this.f51g = nanoTime == 0 ? 42 : nanoTime;
        m71f(i);
    }

    /* renamed from: a */
    public final AbstractRunnableC0025i m66a(boolean z2) {
        AbstractRunnableC0025i m70e;
        AbstractRunnableC0025i m70e2;
        ExecutorC0019c executorC0019c;
        long j;
        EnumC0018b enumC0018b = this.f48d;
        EnumC0018b enumC0018b2 = EnumC0018b.f54b;
        AbstractRunnableC0025i abstractRunnableC0025i = null;
        C0030n c0030n = this.f46b;
        ExecutorC0019c executorC0019c2 = this.f53i;
        if (enumC0018b != enumC0018b2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC0019c.f61j;
            do {
                executorC0019c = this.f53i;
                j = atomicLongFieldUpdater.get(executorC0019c);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    c0030n.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0030n.f89b;
                        AbstractRunnableC0025i abstractRunnableC0025i2 = (AbstractRunnableC0025i) atomicReferenceFieldUpdater.get(c0030n);
                        if (abstractRunnableC0025i2 != null && abstractRunnableC0025i2.f77c.f78a == 1) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(c0030n, abstractRunnableC0025i2, null)) {
                                if (atomicReferenceFieldUpdater.get(c0030n) != abstractRunnableC0025i2) {
                                    break;
                                }
                            }
                            abstractRunnableC0025i = abstractRunnableC0025i2;
                            break loop1;
                        }
                    }
                    int i = C0030n.f91d.get(c0030n);
                    int i3 = C0030n.f90c.get(c0030n);
                    while (true) {
                        if (i == i3 || C0030n.f92e.get(c0030n) == 0) {
                            break;
                        }
                        i3--;
                        AbstractRunnableC0025i m85c = c0030n.m85c(i3, true);
                        if (m85c != null) {
                            abstractRunnableC0025i = m85c;
                            break;
                        }
                    }
                    if (abstractRunnableC0025i != null) {
                        return abstractRunnableC0025i;
                    }
                    AbstractRunnableC0025i abstractRunnableC0025i3 = (AbstractRunnableC0025i) executorC0019c2.f69g.m4922d();
                    return abstractRunnableC0025i3 == null ? m74i(1) : abstractRunnableC0025i3;
                }
            } while (!ExecutorC0019c.f61j.compareAndSet(executorC0019c, j, j - 4398046511104L));
            this.f48d = EnumC0018b.f54b;
        }
        if (z2) {
            boolean z3 = m69d(executorC0019c2.f64b * 2) == 0;
            if (z3 && (m70e2 = m70e()) != null) {
                return m70e2;
            }
            c0030n.getClass();
            AbstractRunnableC0025i abstractRunnableC0025i4 = (AbstractRunnableC0025i) C0030n.f89b.getAndSet(c0030n, null);
            if (abstractRunnableC0025i4 == null) {
                abstractRunnableC0025i4 = c0030n.m84b();
            }
            if (abstractRunnableC0025i4 != null) {
                return abstractRunnableC0025i4;
            }
            if (!z3 && (m70e = m70e()) != null) {
                return m70e;
            }
        } else {
            AbstractRunnableC0025i m70e3 = m70e();
            if (m70e3 != null) {
                return m70e3;
            }
        }
        return m74i(3);
    }

    /* renamed from: b */
    public final int m67b() {
        return this.indexInArray;
    }

    /* renamed from: c */
    public final Object m68c() {
        return this.nextParkedWorker;
    }

    /* renamed from: d */
    public final int m69d(int i) {
        int i3 = this.f51g;
        int i4 = i3 ^ (i3 << 13);
        int i5 = i4 ^ (i4 >> 17);
        int i6 = i5 ^ (i5 << 5);
        this.f51g = i6;
        int i7 = i - 1;
        return (i7 & i) == 0 ? i6 & i7 : (i6 & Integer.MAX_VALUE) % i;
    }

    /* renamed from: e */
    public final AbstractRunnableC0025i m70e() {
        int m69d = m69d(2);
        ExecutorC0019c executorC0019c = this.f53i;
        if (m69d == 0) {
            AbstractRunnableC0025i abstractRunnableC0025i = (AbstractRunnableC0025i) executorC0019c.f68f.m4922d();
            return abstractRunnableC0025i != null ? abstractRunnableC0025i : (AbstractRunnableC0025i) executorC0019c.f69g.m4922d();
        }
        AbstractRunnableC0025i abstractRunnableC0025i2 = (AbstractRunnableC0025i) executorC0019c.f69g.m4922d();
        return abstractRunnableC0025i2 != null ? abstractRunnableC0025i2 : (AbstractRunnableC0025i) executorC0019c.f68f.m4922d();
    }

    /* renamed from: f */
    public final void m71f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f53i.f67e);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    /* renamed from: g */
    public final void m72g(Object obj) {
        this.nextParkedWorker = obj;
    }

    /* renamed from: h */
    public final boolean m73h(EnumC0018b enumC0018b) {
        EnumC0018b enumC0018b2 = this.f48d;
        boolean z2 = enumC0018b2 == EnumC0018b.f54b;
        if (z2) {
            ExecutorC0019c.f61j.addAndGet(this.f53i, 4398046511104L);
        }
        if (enumC0018b2 != enumC0018b) {
            this.f48d = enumC0018b;
        }
        return z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0082, code lost:
    
        r19 = r6;
        r6 = -2;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractRunnableC0025i m74i(int i) {
        int i3;
        AbstractRunnableC0025i abstractRunnableC0025i;
        long j;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC0019c.f61j;
        ExecutorC0019c executorC0019c = this.f53i;
        int i4 = (int) (atomicLongFieldUpdater.get(executorC0019c) & 2097151);
        AbstractRunnableC0025i abstractRunnableC0025i2 = null;
        if (i4 < 2) {
            return null;
        }
        int m69d = m69d(i4);
        int i5 = 0;
        long j3 = Long.MAX_VALUE;
        while (i5 < i4) {
            int i6 = m69d + 1;
            if (i6 > i4) {
                i6 = 1;
            }
            C0017a c0017a = (C0017a) executorC0019c.f70h.m4928b(i6);
            if (c0017a == null || c0017a == this) {
                i3 = i6;
            } else {
                C0030n c0030n = c0017a.f46b;
                if (i == 3) {
                    abstractRunnableC0025i = c0030n.m84b();
                } else {
                    c0030n.getClass();
                    int i7 = C0030n.f91d.get(c0030n);
                    int i8 = C0030n.f90c.get(c0030n);
                    boolean z2 = i == 1;
                    while (i7 != i8 && (!z2 || C0030n.f92e.get(c0030n) != 0)) {
                        int i9 = i7 + 1;
                        abstractRunnableC0025i = c0030n.m85c(i7, z2);
                        if (abstractRunnableC0025i != null) {
                            break;
                        }
                        i7 = i9;
                    }
                    abstractRunnableC0025i = abstractRunnableC0025i2;
                }
                C1558t c1558t = this.f47c;
                if (abstractRunnableC0025i == null) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0030n.f89b;
                        AbstractRunnableC0025i abstractRunnableC0025i3 = (AbstractRunnableC0025i) atomicReferenceFieldUpdater.get(c0030n);
                        if (abstractRunnableC0025i3 == null) {
                            break;
                        }
                        if (((abstractRunnableC0025i3.f77c.f78a == 1 ? 1 : 2) & i) == 0) {
                            break;
                        }
                        AbstractC0028l.f85f.getClass();
                        i3 = i6;
                        long nanoTime = System.nanoTime() - abstractRunnableC0025i3.f76b;
                        long j4 = AbstractC0028l.f81b;
                        if (nanoTime < j4) {
                            j = j4 - nanoTime;
                            abstractRunnableC0025i2 = null;
                            break;
                        }
                        do {
                            abstractRunnableC0025i2 = null;
                            if (atomicReferenceFieldUpdater.compareAndSet(c0030n, abstractRunnableC0025i3, null)) {
                                c1558t.f5536b = abstractRunnableC0025i3;
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(c0030n) == abstractRunnableC0025i3);
                        i6 = i3;
                        abstractRunnableC0025i2 = null;
                    }
                } else {
                    c1558t.f5536b = abstractRunnableC0025i;
                    i3 = i6;
                }
                j = -1;
                if (j == -1) {
                    AbstractRunnableC0025i abstractRunnableC0025i4 = (AbstractRunnableC0025i) c1558t.f5536b;
                    c1558t.f5536b = abstractRunnableC0025i2;
                    return abstractRunnableC0025i4;
                }
                if (j > 0) {
                    j3 = Math.min(j3, j);
                }
            }
            i5++;
            m69d = i3;
            abstractRunnableC0025i2 = null;
        }
        if (j3 == Long.MAX_VALUE) {
            j3 = 0;
        }
        this.f50f = j3;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        boolean z2;
        boolean z3 = false;
        loop0: while (true) {
            boolean z4 = z3;
            while (true) {
                ExecutorC0019c executorC0019c = this.f53i;
                executorC0019c.getClass();
                if (ExecutorC0019c.f62k.get(executorC0019c) == 0) {
                    EnumC0018b enumC0018b = this.f48d;
                    EnumC0018b enumC0018b2 = EnumC0018b.f58f;
                    if (enumC0018b == enumC0018b2) {
                        break loop0;
                    }
                    AbstractRunnableC0025i m66a = m66a(this.f52h);
                    long j = -2097152;
                    if (m66a != null) {
                        this.f50f = 0L;
                        int i = m66a.f77c.f78a;
                        this.f49e = 0L;
                        if (this.f48d == EnumC0018b.f56d) {
                            this.f48d = EnumC0018b.f55c;
                        }
                        ExecutorC0019c executorC0019c2 = this.f53i;
                        if (i != 0 && m73h(EnumC0018b.f55c) && !executorC0019c2.m80l() && !executorC0019c2.m79k(ExecutorC0019c.f61j.get(executorC0019c2))) {
                            executorC0019c2.m80l();
                        }
                        executorC0019c2.getClass();
                        try {
                            m66a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        if (i != 0) {
                            ExecutorC0019c.f61j.addAndGet(executorC0019c2, -2097152L);
                            if (this.f48d != enumC0018b2) {
                                this.f48d = EnumC0018b.f57e;
                            }
                        }
                    } else {
                        this.f52h = z3;
                        if (this.f50f == 0) {
                            Object obj = this.nextParkedWorker;
                            C0958p c0958p = ExecutorC0019c.f63l;
                            if (obj != c0958p ? true : z3) {
                                f45j.set(this, -1);
                                while (this.nextParkedWorker != ExecutorC0019c.f63l) {
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = f45j;
                                    if (atomicIntegerFieldUpdater2.get(this) != -1) {
                                        break;
                                    }
                                    ExecutorC0019c executorC0019c3 = this.f53i;
                                    executorC0019c3.getClass();
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater3 = ExecutorC0019c.f62k;
                                    if (atomicIntegerFieldUpdater3.get(executorC0019c3) != 0) {
                                        break;
                                    }
                                    EnumC0018b enumC0018b3 = this.f48d;
                                    EnumC0018b enumC0018b4 = EnumC0018b.f58f;
                                    if (enumC0018b3 == enumC0018b4) {
                                        break;
                                    }
                                    m73h(EnumC0018b.f56d);
                                    Thread.interrupted();
                                    if (this.f49e == 0) {
                                        atomicIntegerFieldUpdater = atomicIntegerFieldUpdater2;
                                        this.f49e = System.nanoTime() + this.f53i.f66d;
                                    } else {
                                        atomicIntegerFieldUpdater = atomicIntegerFieldUpdater2;
                                    }
                                    LockSupport.parkNanos(this.f53i.f66d);
                                    if (System.nanoTime() - this.f49e >= 0) {
                                        this.f49e = 0L;
                                        ExecutorC0019c executorC0019c4 = this.f53i;
                                        synchronized (executorC0019c4.f70h) {
                                            try {
                                                if (!(atomicIntegerFieldUpdater3.get(executorC0019c4) != 0)) {
                                                    AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC0019c.f61j;
                                                    if (((int) (atomicLongFieldUpdater.get(executorC0019c4) & 2097151)) > executorC0019c4.f64b) {
                                                        if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                            int i3 = this.indexInArray;
                                                            z2 = false;
                                                            m71f(0);
                                                            executorC0019c4.m78g(this, i3, 0);
                                                            int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(executorC0019c4) & 2097151);
                                                            if (andDecrement != i3) {
                                                                Object m4928b = executorC0019c4.f70h.m4928b(andDecrement);
                                                                AbstractC1547i.m3502b(m4928b);
                                                                C0017a c0017a = (C0017a) m4928b;
                                                                executorC0019c4.f70h.m4929c(i3, c0017a);
                                                                c0017a.m71f(i3);
                                                                executorC0019c4.m78g(c0017a, andDecrement, i3);
                                                            }
                                                            executorC0019c4.f70h.m4929c(andDecrement, null);
                                                            this.f48d = enumC0018b4;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                        z3 = z2;
                                    }
                                    z2 = false;
                                    z3 = z2;
                                }
                            } else {
                                ExecutorC0019c executorC0019c5 = this.f53i;
                                executorC0019c5.getClass();
                                if (this.nextParkedWorker == c0958p) {
                                    while (true) {
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = ExecutorC0019c.f60i;
                                        long j3 = atomicLongFieldUpdater2.get(executorC0019c5);
                                        int i4 = this.indexInArray;
                                        this.nextParkedWorker = executorC0019c5.f70h.m4928b((int) (j3 & 2097151));
                                        if (atomicLongFieldUpdater2.compareAndSet(executorC0019c5, j3, ((2097152 + j3) & j) | i4)) {
                                            break;
                                        } else {
                                            j = -2097152;
                                        }
                                    }
                                }
                            }
                            z3 = z3;
                        } else {
                            if (z4) {
                                m73h(EnumC0018b.f56d);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.f50f);
                                this.f50f = 0L;
                                break;
                            }
                            z4 = true;
                        }
                    }
                } else {
                    break loop0;
                }
            }
        }
        m73h(EnumC0018b.f58f);
    }
}
