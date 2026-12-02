package p186y2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p089Z.C0958p;

/* renamed from: y2.b */
/* loaded from: classes.dex */
public abstract class AbstractC2352b extends AbstractC2367q {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7784a = AtomicReferenceFieldUpdater.newUpdater(AbstractC2352b.class, Object.class, "_consensus$volatile");
    private volatile /* synthetic */ Object _consensus$volatile = AbstractC2351a.f7778a;

    @Override // p186y2.AbstractC2367q
    /* renamed from: a */
    public final Object mo4908a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7784a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        C0958p c0958p = AbstractC2351a.f7778a;
        if (obj2 == c0958p) {
            C0958p mo4448c = mo4448c(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == c0958p) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, c0958p, mo4448c)) {
                        obj2 = mo4448c;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != c0958p) {
                        obj2 = atomicReferenceFieldUpdater.get(this);
                        break;
                    }
                }
            }
        }
        mo4447b(obj, obj2);
        return obj2;
    }

    /* renamed from: b */
    public abstract void mo4447b(Object obj, Object obj2);

    /* renamed from: c */
    public abstract C0958p mo4448c(Object obj);
}
