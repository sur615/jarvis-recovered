package p003A2;

import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p089Z.C0958p;
import p167t2.AbstractC2168v;
import p186y2.C2369s;

/* renamed from: A2.c */
/* loaded from: classes.dex */
public final class ExecutorC0019c implements Executor, Closeable {

    /* renamed from: i */
    public static final /* synthetic */ AtomicLongFieldUpdater f60i = AtomicLongFieldUpdater.newUpdater(ExecutorC0019c.class, "parkedWorkersStack$volatile");

    /* renamed from: j */
    public static final /* synthetic */ AtomicLongFieldUpdater f61j = AtomicLongFieldUpdater.newUpdater(ExecutorC0019c.class, "controlState$volatile");

    /* renamed from: k */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f62k = AtomicIntegerFieldUpdater.newUpdater(ExecutorC0019c.class, "_isTerminated$volatile");

    /* renamed from: l */
    public static final C0958p f63l = new C0958p("NOT_IN_STACK", 4);
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* renamed from: b */
    public final int f64b;

    /* renamed from: c */
    public final int f65c;
    private volatile /* synthetic */ long controlState$volatile;

    /* renamed from: d */
    public final long f66d;

    /* renamed from: e */
    public final String f67e;

    /* renamed from: f */
    public final C0022f f68f;

    /* renamed from: g */
    public final C0022f f69g;

    /* renamed from: h */
    public final C2369s f70h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public ExecutorC0019c(int i, int i3, long j, String str) {
        this.f64b = i;
        this.f65c = i3;
        this.f66d = j;
        this.f67e = str;
        if (i < 1) {
            throw new IllegalArgumentException(AbstractC0087a.m238k(i, "Core pool size ", " should be at least 1").toString());
        }
        if (i3 < i) {
            throw new IllegalArgumentException(AbstractC0087a.m236i(i3, i, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i3 > 2097150) {
            throw new IllegalArgumentException(AbstractC0087a.m238k(i3, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.f68f = new C0022f();
        this.f69g = new C0022f();
        this.f70h = new C2369s((i + 1) * 2);
        this.controlState$volatile = i << 42;
        this._isTerminated$volatile = 0;
    }

    /* renamed from: f */
    public static /* synthetic */ void m75f(ExecutorC0019c executorC0019c, Runnable runnable, boolean z2, int i) {
        C0026j c0026j = AbstractC0028l.f86g;
        if ((i & 4) != 0) {
            z2 = false;
        }
        executorC0019c.m77b(runnable, c0026j, z2);
    }

    /* renamed from: a */
    public final int m76a() {
        synchronized (this.f70h) {
            try {
                if (f62k.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f61j;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i3 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i3 < 0) {
                    i3 = 0;
                }
                if (i3 >= this.f64b) {
                    return 0;
                }
                if (i >= this.f65c) {
                    return 0;
                }
                int i4 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i4 <= 0 || this.f70h.m4928b(i4) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                C0017a c0017a = new C0017a(this, i4);
                this.f70h.m4929c(i4, c0017a);
                if (i4 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i5 = i3 + 1;
                c0017a.start();
                return i5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final void m77b(Runnable runnable, C0026j c0026j, boolean z2) {
        AbstractRunnableC0025i c0027k;
        EnumC0018b enumC0018b;
        AbstractC0028l.f85f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof AbstractRunnableC0025i) {
            c0027k = (AbstractRunnableC0025i) runnable;
            c0027k.f76b = nanoTime;
            c0027k.f77c = c0026j;
        } else {
            c0027k = new C0027k(runnable, nanoTime, c0026j);
        }
        boolean z3 = false;
        boolean z4 = c0027k.f77c.f78a == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f61j;
        long addAndGet = z4 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        C0017a c0017a = currentThread instanceof C0017a ? (C0017a) currentThread : null;
        if (c0017a == null || !AbstractC1547i.m3501a(c0017a.f53i, this)) {
            c0017a = null;
        }
        if (c0017a != null && (enumC0018b = c0017a.f48d) != EnumC0018b.f58f && (c0027k.f77c.f78a != 0 || enumC0018b != EnumC0018b.f55c)) {
            c0017a.f52h = true;
            C0030n c0030n = c0017a.f46b;
            if (z2) {
                c0027k = c0030n.m83a(c0027k);
            } else {
                c0030n.getClass();
                AbstractRunnableC0025i abstractRunnableC0025i = (AbstractRunnableC0025i) C0030n.f89b.getAndSet(c0030n, c0027k);
                c0027k = abstractRunnableC0025i == null ? null : c0030n.m83a(abstractRunnableC0025i);
            }
        }
        if (c0027k != null) {
            if (!(c0027k.f77c.f78a == 1 ? this.f69g.m4919a(c0027k) : this.f68f.m4919a(c0027k))) {
                throw new RejectedExecutionException(AbstractC0087a.m243p(new StringBuilder(), this.f67e, " was terminated"));
            }
        }
        if (z2 && c0017a != null) {
            z3 = true;
        }
        if (z4) {
            if (z3 || m80l() || m79k(addAndGet)) {
                return;
            }
            m80l();
            return;
        }
        if (z3 || m80l() || m79k(atomicLongFieldUpdater.get(this))) {
            return;
        }
        m80l();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0089, code lost:
    
        if (r1 == null) goto L39;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        int i;
        AbstractRunnableC0025i abstractRunnableC0025i;
        if (f62k.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            C0017a c0017a = currentThread instanceof C0017a ? (C0017a) currentThread : null;
            if (c0017a == null || !AbstractC1547i.m3501a(c0017a.f53i, this)) {
                c0017a = null;
            }
            synchronized (this.f70h) {
                i = (int) (f61j.get(this) & 2097151);
            }
            if (1 <= i) {
                int i3 = 1;
                while (true) {
                    Object m4928b = this.f70h.m4928b(i3);
                    AbstractC1547i.m3502b(m4928b);
                    C0017a c0017a2 = (C0017a) m4928b;
                    if (c0017a2 != c0017a) {
                        while (c0017a2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(c0017a2);
                            c0017a2.join(10000L);
                        }
                        C0030n c0030n = c0017a2.f46b;
                        C0022f c0022f = this.f69g;
                        c0030n.getClass();
                        AbstractRunnableC0025i abstractRunnableC0025i2 = (AbstractRunnableC0025i) C0030n.f89b.getAndSet(c0030n, null);
                        if (abstractRunnableC0025i2 != null) {
                            c0022f.m4919a(abstractRunnableC0025i2);
                        }
                        while (true) {
                            AbstractRunnableC0025i m84b = c0030n.m84b();
                            if (m84b == null) {
                                break;
                            } else {
                                c0022f.m4919a(m84b);
                            }
                        }
                    }
                    if (i3 == i) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.f69g.m4920b();
            this.f68f.m4920b();
            while (true) {
                if (c0017a != null) {
                    abstractRunnableC0025i = c0017a.m66a(true);
                }
                abstractRunnableC0025i = (AbstractRunnableC0025i) this.f68f.m4922d();
                if (abstractRunnableC0025i == null && (abstractRunnableC0025i = (AbstractRunnableC0025i) this.f69g.m4922d()) == null) {
                    break;
                }
                try {
                    abstractRunnableC0025i.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (c0017a != null) {
                c0017a.m73h(EnumC0018b.f58f);
            }
            f60i.set(this, 0L);
            f61j.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m75f(this, runnable, false, 6);
    }

    /* renamed from: g */
    public final void m78g(C0017a c0017a, int i, int i3) {
        while (true) {
            long j = f60i.get(this);
            int i4 = (int) (2097151 & j);
            long j3 = (2097152 + j) & (-2097152);
            if (i4 == i) {
                if (i3 == 0) {
                    Object m68c = c0017a.m68c();
                    while (true) {
                        if (m68c == f63l) {
                            i4 = -1;
                            break;
                        }
                        if (m68c == null) {
                            i4 = 0;
                            break;
                        }
                        C0017a c0017a2 = (C0017a) m68c;
                        int m67b = c0017a2.m67b();
                        if (m67b != 0) {
                            i4 = m67b;
                            break;
                        }
                        m68c = c0017a2.m68c();
                    }
                } else {
                    i4 = i3;
                }
            }
            if (i4 >= 0) {
                if (f60i.compareAndSet(this, j, i4 | j3)) {
                    return;
                }
            }
        }
    }

    /* renamed from: k */
    public final boolean m79k(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i3 = this.f64b;
        if (i < i3) {
            int m76a = m76a();
            if (m76a == 1 && i3 > 1) {
                m76a();
            }
            if (m76a > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public final boolean m80l() {
        C0958p c0958p;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f60i;
            long j = atomicLongFieldUpdater.get(this);
            C0017a c0017a = (C0017a) this.f70h.m4928b((int) (2097151 & j));
            if (c0017a == null) {
                c0017a = null;
            } else {
                long j3 = (2097152 + j) & (-2097152);
                Object m68c = c0017a.m68c();
                while (true) {
                    c0958p = f63l;
                    if (m68c == c0958p) {
                        i = -1;
                        break;
                    }
                    if (m68c == null) {
                        i = 0;
                        break;
                    }
                    C0017a c0017a2 = (C0017a) m68c;
                    i = c0017a2.m67b();
                    if (i != 0) {
                        break;
                    }
                    m68c = c0017a2.m68c();
                }
                if (i >= 0 && atomicLongFieldUpdater.compareAndSet(this, j, j3 | i)) {
                    c0017a.m72g(c0958p);
                }
            }
            if (c0017a == null) {
                return false;
            }
            if (C0017a.f45j.compareAndSet(c0017a, -1, 0)) {
                LockSupport.unpark(c0017a);
                return true;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        C2369s c2369s = this.f70h;
        int m4927a = c2369s.m4927a();
        int i = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < m4927a; i7++) {
            C0017a c0017a = (C0017a) c2369s.m4928b(i7);
            if (c0017a != null) {
                C0030n c0030n = c0017a.f46b;
                c0030n.getClass();
                int i8 = C0030n.f89b.get(c0030n) != null ? (C0030n.f90c.get(c0030n) - C0030n.f91d.get(c0030n)) + 1 : C0030n.f90c.get(c0030n) - C0030n.f91d.get(c0030n);
                int ordinal = c0017a.f48d.ordinal();
                if (ordinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i8);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (ordinal == 1) {
                    i3++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i8);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (ordinal == 2) {
                    i4++;
                } else if (ordinal == 3) {
                    i5++;
                    if (i8 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i8);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (ordinal == 4) {
                    i6++;
                }
            }
        }
        long j = f61j.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f67e);
        sb4.append('@');
        sb4.append(AbstractC2168v.m4508k(this));
        sb4.append("[Pool Size {core = ");
        int i9 = this.f64b;
        sb4.append(i9);
        sb4.append(", max = ");
        sb4.append(this.f65c);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i);
        sb4.append(", blocking = ");
        sb4.append(i3);
        sb4.append(", parked = ");
        sb4.append(i4);
        sb4.append(", dormant = ");
        sb4.append(i5);
        sb4.append(", terminated = ");
        sb4.append(i6);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f68f.m4921c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f69g.m4921c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i9 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
