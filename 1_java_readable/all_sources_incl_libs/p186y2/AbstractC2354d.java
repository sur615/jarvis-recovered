package p186y2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: y2.d */
/* loaded from: classes.dex */
public abstract class AbstractC2354d {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7786a = AtomicReferenceFieldUpdater.newUpdater(AbstractC2354d.class, Object.class, "_next$volatile");

    /* renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7787b = AtomicReferenceFieldUpdater.newUpdater(AbstractC2354d.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC2354d(AbstractC2371u abstractC2371u) {
        this._prev$volatile = abstractC2371u;
    }

    /* renamed from: a */
    public final void m4909a() {
        f7787b.set(this, null);
    }

    /* renamed from: b */
    public final AbstractC2354d m4910b() {
        Object obj = f7786a.get(this);
        if (obj == AbstractC2351a.f7779b) {
            return null;
        }
        return (AbstractC2354d) obj;
    }

    /* renamed from: c */
    public abstract boolean mo4911c();

    /* renamed from: d */
    public final void m4912d() {
        AbstractC2354d m4910b;
        if (m4910b() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7787b;
            AbstractC2354d abstractC2354d = (AbstractC2354d) atomicReferenceFieldUpdater.get(this);
            while (abstractC2354d != null && abstractC2354d.mo4911c()) {
                abstractC2354d = (AbstractC2354d) atomicReferenceFieldUpdater.get(abstractC2354d);
            }
            AbstractC2354d m4910b2 = m4910b();
            AbstractC1547i.m3502b(m4910b2);
            while (m4910b2.mo4911c() && (m4910b = m4910b2.m4910b()) != null) {
                m4910b2 = m4910b;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(m4910b2);
                AbstractC2354d abstractC2354d2 = ((AbstractC2354d) obj) == null ? null : abstractC2354d;
                while (!atomicReferenceFieldUpdater.compareAndSet(m4910b2, obj, abstractC2354d2)) {
                    if (atomicReferenceFieldUpdater.get(m4910b2) != obj) {
                        break;
                    }
                }
            }
            if (abstractC2354d != null) {
                f7786a.set(abstractC2354d, m4910b2);
            }
            if (!m4910b2.mo4911c() || m4910b2.m4910b() == null) {
                if (abstractC2354d == null || !abstractC2354d.mo4911c()) {
                    return;
                }
            }
        }
    }
}
