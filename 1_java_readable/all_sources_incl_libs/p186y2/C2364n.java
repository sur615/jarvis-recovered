package p186y2;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p089Z.C0958p;

/* renamed from: y2.n */
/* loaded from: classes.dex */
public final class C2364n {

    /* renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7807e = AtomicReferenceFieldUpdater.newUpdater(C2364n.class, Object.class, "_next$volatile");

    /* renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f7808f = AtomicLongFieldUpdater.newUpdater(C2364n.class, "_state$volatile");

    /* renamed from: g */
    public static final C0958p f7809g = new C0958p("REMOVE_FROZEN", 4);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: a */
    public final int f7810a;

    /* renamed from: b */
    public final boolean f7811b;

    /* renamed from: c */
    public final int f7812c;

    /* renamed from: d */
    public final /* synthetic */ AtomicReferenceArray f7813d;

    public C2364n(int i, boolean z2) {
        this.f7810a = i;
        this.f7811b = z2;
        int i3 = i - 1;
        this.f7812c = i3;
        this.f7813d = new AtomicReferenceArray(i);
        if (i3 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i & i3) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0050, code lost:
    
        return 1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m4923a(Runnable runnable) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f7808f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                return (j & 2305843009213693952L) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & j);
            int i3 = (int) ((1152921503533105152L & j) >> 30);
            int i4 = this.f7812c;
            if (((i3 + 2) & i4) == (i & i4)) {
                return 1;
            }
            AtomicReferenceArray atomicReferenceArray = this.f7813d;
            if (!this.f7811b && atomicReferenceArray.get(i3 & i4) != null) {
                int i5 = this.f7810a;
                if (i5 < 1024 || ((i3 - i) & 1073741823) > (i5 >> 1)) {
                    break;
                }
            } else if (atomicLongFieldUpdater.compareAndSet(this, j, ((-1152921503533105153L) & j) | (((i3 + 1) & 1073741823) << 30))) {
                atomicReferenceArray.set(i3 & i4, runnable);
                C2364n c2364n = this;
                while ((atomicLongFieldUpdater.get(c2364n) & 1152921504606846976L) != 0) {
                    c2364n = c2364n.m4925c();
                    AtomicReferenceArray atomicReferenceArray2 = c2364n.f7813d;
                    int i6 = c2364n.f7812c & i3;
                    Object obj = atomicReferenceArray2.get(i6);
                    if ((obj instanceof C2363m) && ((C2363m) obj).f7806a == i3) {
                        atomicReferenceArray2.set(i6, runnable);
                    } else {
                        c2364n = null;
                    }
                    if (c2364n == null) {
                        return 0;
                    }
                }
                return 0;
            }
        }
    }

    /* renamed from: b */
    public final boolean m4924b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        do {
            atomicLongFieldUpdater = f7808f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, 2305843009213693952L | j));
        return true;
    }

    /* renamed from: c */
    public final C2364n m4925c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        while (true) {
            atomicLongFieldUpdater = f7808f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                break;
            }
            long j3 = j | 1152921504606846976L;
            if (atomicLongFieldUpdater.compareAndSet(this, j, j3)) {
                j = j3;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7807e;
            C2364n c2364n = (C2364n) atomicReferenceFieldUpdater.get(this);
            if (c2364n != null) {
                return c2364n;
            }
            C2364n c2364n2 = new C2364n(this.f7810a * 2, this.f7811b);
            int i = (int) (1073741823 & j);
            int i3 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i4 = this.f7812c;
                int i5 = i & i4;
                if (i5 == (i4 & i3)) {
                    break;
                }
                Object obj = this.f7813d.get(i5);
                if (obj == null) {
                    obj = new C2363m(i);
                }
                c2364n2.f7813d.set(c2364n2.f7812c & i, obj);
                i++;
            }
            atomicLongFieldUpdater.set(c2364n2, (-1152921504606846977L) & j);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, c2364n2) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    /* renamed from: d */
    public final Object m4926d() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f7808f;
            long j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                return f7809g;
            }
            int i = (int) (j & 1073741823);
            int i3 = this.f7812c;
            int i4 = i & i3;
            if ((((int) ((1152921503533105152L & j) >> 30)) & i3) == i4) {
                return null;
            }
            AtomicReferenceArray atomicReferenceArray = this.f7813d;
            Object obj = atomicReferenceArray.get(i4);
            boolean z2 = this.f7811b;
            if (obj == null) {
                if (z2) {
                    return null;
                }
            } else {
                if (obj instanceof C2363m) {
                    return null;
                }
                long j3 = (i + 1) & 1073741823;
                if (atomicLongFieldUpdater.compareAndSet(this, j, (j & (-1073741824)) | j3)) {
                    atomicReferenceArray.set(i4, null);
                    return obj;
                }
                if (z2) {
                    C2364n c2364n = this;
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f7808f;
                        long j4 = atomicLongFieldUpdater2.get(c2364n);
                        int i5 = (int) (j4 & 1073741823);
                        if ((j4 & 1152921504606846976L) != 0) {
                            c2364n = c2364n.m4925c();
                        } else {
                            if (atomicLongFieldUpdater2.compareAndSet(c2364n, j4, (j4 & (-1073741824)) | j3)) {
                                c2364n.f7813d.set(c2364n.f7812c & i5, null);
                                c2364n = null;
                            } else {
                                continue;
                            }
                        }
                        if (c2364n == null) {
                            return obj;
                        }
                    }
                }
            }
        }
    }
}
