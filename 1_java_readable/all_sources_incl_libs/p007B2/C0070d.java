package p007B2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p040K2.AbstractC0407d;
import p085X1.C0914j;
import p089Z.C0958p;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p167t2.AbstractC2168v;
import p167t2.C2138g;

/* renamed from: B2.d */
/* loaded from: classes.dex */
public final class C0070d extends C0075i implements InterfaceC0067a {

    /* renamed from: g */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f314g = AtomicReferenceFieldUpdater.newUpdater(C0070d.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public C0070d(boolean z2) {
        super(z2 ? 1 : 0);
        this.owner$volatile = z2 ? null : AbstractC0071e.f315a;
    }

    /* renamed from: c */
    public final Object m207c(AbstractC1384h abstractC1384h) {
        boolean m208d = m208d(null);
        C0914j c0914j = C0914j.f3069a;
        if (m208d) {
            return c0914j;
        }
        C2138g m4509l = AbstractC2168v.m4509l(AbstractC0407d.m864S(abstractC1384h));
        try {
            m211a(new C0069c(this, m4509l));
            Object m4456q = m4509l.m4456q();
            EnumC1187a enumC1187a = EnumC1187a.f4024b;
            if (m4456q != enumC1187a) {
                m4456q = c0914j;
            }
            return m4456q == enumC1187a ? m4456q : c0914j;
        } catch (Throwable th) {
            m4509l.m4462x();
            throw th;
        }
    }

    /* renamed from: d */
    public final boolean m208d(Object obj) {
        int i;
        char c3;
        char c4;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C0075i.f324f;
            int i3 = atomicIntegerFieldUpdater.get(this);
            if (i3 > 1) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i > 1) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 1));
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f314g;
                if (i3 <= 0) {
                    if (obj != null) {
                        while (true) {
                            if (Math.max(atomicIntegerFieldUpdater.get(this), 0) != 0) {
                                c4 = 0;
                                break;
                            }
                            Object obj2 = atomicReferenceFieldUpdater.get(this);
                            if (obj2 != AbstractC0071e.f315a) {
                                c4 = obj2 == obj ? (char) 1 : (char) 2;
                            }
                        }
                        if (c4 == 1) {
                            c3 = 2;
                            break;
                        }
                        if (c4 == 2) {
                            break;
                        }
                    } else {
                        break;
                    }
                } else if (atomicIntegerFieldUpdater.compareAndSet(this, i3, i3 - 1)) {
                    atomicReferenceFieldUpdater.set(this, obj);
                    c3 = 0;
                    break;
                }
            }
        }
        c3 = 1;
        if (c3 == 0) {
            return true;
        }
        if (c3 == 1) {
            return false;
        }
        if (c3 != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    /* renamed from: e */
    public final void m209e(Object obj) {
        while (Math.max(C0075i.f324f.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f314g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C0958p c0958p = AbstractC0071e.f315a;
            if (obj2 != c0958p) {
                if (obj2 == obj || obj == null) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0958p)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    m212b();
                    return;
                }
                throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(AbstractC2168v.m4508k(this));
        sb.append("[isLocked=");
        sb.append(Math.max(C0075i.f324f.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(f314g.get(this));
        sb.append(']');
        return sb.toString();
    }
}
