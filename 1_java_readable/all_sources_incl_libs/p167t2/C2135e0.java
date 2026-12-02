package p167t2;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: t2.e0 */
/* loaded from: classes.dex */
public final class C2135e0 implements InterfaceC2118S {

    /* renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7040c = AtomicIntegerFieldUpdater.newUpdater(C2135e0.class, "_isCompleting$volatile");

    /* renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7041d = AtomicReferenceFieldUpdater.newUpdater(C2135e0.class, Object.class, "_rootCause$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7042e = AtomicReferenceFieldUpdater.newUpdater(C2135e0.class, Object.class, "_exceptionsHolder$volatile");
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;

    /* renamed from: b */
    public final C2143i0 f7043b;

    public C2135e0(C2143i0 c2143i0, Throwable th) {
        this.f7043b = c2143i0;
        this._rootCause$volatile = th;
    }

    /* renamed from: a */
    public final void m4442a(Throwable th) {
        Throwable m4443c = m4443c();
        if (m4443c == null) {
            f7041d.set(this, th);
            return;
        }
        if (th == m4443c) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7042e;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            atomicReferenceFieldUpdater.set(this, th);
            return;
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
                return;
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }
        if (th == obj) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(th);
        atomicReferenceFieldUpdater.set(this, arrayList);
    }

    @Override // p167t2.InterfaceC2118S
    /* renamed from: b */
    public final boolean mo4412b() {
        return m4443c() == null;
    }

    /* renamed from: c */
    public final Throwable m4443c() {
        return (Throwable) f7041d.get(this);
    }

    /* renamed from: d */
    public final boolean m4444d() {
        return m4443c() != null;
    }

    @Override // p167t2.InterfaceC2118S
    /* renamed from: e */
    public final C2143i0 mo4413e() {
        return this.f7043b;
    }

    /* renamed from: f */
    public final boolean m4445f() {
        return f7040c.get(this) != 0;
    }

    /* renamed from: g */
    public final ArrayList m4446g(Throwable th) {
        ArrayList arrayList;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7042e;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else {
            if (!(obj instanceof ArrayList)) {
                throw new IllegalStateException(("State is " + obj).toString());
            }
            arrayList = (ArrayList) obj;
        }
        Throwable m4443c = m4443c();
        if (m4443c != null) {
            arrayList.add(0, m4443c);
        }
        if (th != null && !th.equals(m4443c)) {
            arrayList.add(th);
        }
        atomicReferenceFieldUpdater.set(this, AbstractC2168v.f7099h);
        return arrayList;
    }

    public final String toString() {
        return "Finishing[cancelling=" + m4444d() + ", completing=" + m4445f() + ", rootCause=" + m4443c() + ", exceptions=" + f7042e.get(this) + ", list=" + this.f7043b + ']';
    }
}
