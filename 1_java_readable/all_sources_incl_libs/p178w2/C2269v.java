package p178w2;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC1547i;
import p085X1.C0914j;
import p089Z.C0958p;
import p099b2.InterfaceC1170d;
import p167t2.C2138g;
import p182x2.AbstractC2301b;
import p182x2.AbstractC2302c;
import p182x2.AbstractC2303d;

/* renamed from: w2.v */
/* loaded from: classes.dex */
public final class C2269v extends AbstractC2301b implements InterfaceC2261n, InterfaceC2251d {

    /* renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7586f = AtomicReferenceFieldUpdater.newUpdater(C2269v.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: e */
    public int f7587e;

    public C2269v(Object obj) {
        this._state$volatile = obj;
    }

    @Override // p178w2.InterfaceC2252e
    /* renamed from: a */
    public final Object mo698a(Object obj, InterfaceC1170d interfaceC1170d) {
        m4751g(obj);
        return C0914j.f3069a;
    }

    @Override // p182x2.AbstractC2301b
    /* renamed from: c */
    public final AbstractC2303d mo4729c() {
        return new C2270w();
    }

    @Override // p182x2.AbstractC2301b
    /* renamed from: d */
    public final AbstractC2303d[] mo4730d() {
        return new C2270w[2];
    }

    /* renamed from: f */
    public final Object m4750f() {
        C0958p c0958p = AbstractC2302c.f7691b;
        Object obj = f7586f.get(this);
        if (obj == c0958p) {
            return null;
        }
        return obj;
    }

    /* renamed from: g */
    public final void m4751g(Object obj) {
        int i;
        AbstractC2303d[] abstractC2303dArr;
        C0958p c0958p;
        if (obj == null) {
            obj = AbstractC2302c.f7691b;
        }
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7586f;
            if (AbstractC1547i.m3501a(atomicReferenceFieldUpdater.get(this), obj)) {
                return;
            }
            atomicReferenceFieldUpdater.set(this, obj);
            int i3 = this.f7587e;
            if ((i3 & 1) != 0) {
                this.f7587e = i3 + 2;
                return;
            }
            int i4 = i3 + 1;
            this.f7587e = i4;
            AbstractC2303d[] abstractC2303dArr2 = this.f7687b;
            while (true) {
                C2270w[] c2270wArr = (C2270w[]) abstractC2303dArr2;
                if (c2270wArr != null) {
                    for (C2270w c2270w : c2270wArr) {
                        if (c2270w != null) {
                            AtomicReference atomicReference = c2270w.f7588a;
                            while (true) {
                                Object obj2 = atomicReference.get();
                                if (obj2 != null && obj2 != (c0958p = AbstractC2265r.f7575c)) {
                                    C0958p c0958p2 = AbstractC2265r.f7574b;
                                    if (obj2 != c0958p2) {
                                        while (!atomicReference.compareAndSet(obj2, c0958p2)) {
                                            if (atomicReference.get() != obj2) {
                                                break;
                                            }
                                        }
                                        ((C2138g) obj2).resumeWith(C0914j.f3069a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj2, c0958p)) {
                                        if (atomicReference.get() != obj2) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.f7587e;
                    if (i == i4) {
                        this.f7587e = i4 + 1;
                        return;
                    }
                    abstractC2303dArr = this.f7687b;
                }
                abstractC2303dArr2 = abstractC2303dArr;
                i4 = i;
            }
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0085 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:13:0x0039, B:15:0x007d, B:17:0x0085, B:20:0x008c, B:21:0x0092, B:25:0x0095, B:27:0x00b6, B:30:0x00c6, B:31:0x00e0, B:37:0x00f2, B:33:0x00e9, B:36:0x00ef, B:46:0x009b, B:49:0x00a2, B:57:0x0053, B:59:0x005d, B:60:0x006e), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c6 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:13:0x0039, B:15:0x007d, B:17:0x0085, B:20:0x008c, B:21:0x0092, B:25:0x0095, B:27:0x00b6, B:30:0x00c6, B:31:0x00e0, B:37:0x00f2, B:33:0x00e9, B:36:0x00ef, B:46:0x009b, B:49:0x00a2, B:57:0x0053, B:59:0x005d, B:60:0x006e), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00c5 -> B:15:0x007d). Please report as a decompilation issue!!! */
    @Override // p178w2.InterfaceC2251d
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object mo1952h(p178w2.InterfaceC2252e r17, p099b2.InterfaceC1170d r18) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p178w2.C2269v.mo1952h(w2.e, b2.d):java.lang.Object");
    }
}
