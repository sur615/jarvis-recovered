package p186y2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC1547i;
import p167t2.AbstractC2168v;

/* renamed from: y2.k */
/* loaded from: classes.dex */
public class C2361k {

    /* renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7802b = AtomicReferenceFieldUpdater.newUpdater(C2361k.class, Object.class, "_next$volatile");

    /* renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7803c = AtomicReferenceFieldUpdater.newUpdater(C2361k.class, Object.class, "_prev$volatile");

    /* renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7804d = AtomicReferenceFieldUpdater.newUpdater(C2361k.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        r6 = ((p186y2.C2368r) r6).f7818a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        if (r5.get(r4) == r3) goto L51;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2361k m4915f() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7803c;
            C2361k c2361k = (C2361k) atomicReferenceFieldUpdater.get(this);
            C2361k c2361k2 = c2361k;
            while (true) {
                C2361k c2361k3 = null;
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f7802b;
                    Object obj = atomicReferenceFieldUpdater2.get(c2361k2);
                    if (obj == this) {
                        if (c2361k == c2361k2) {
                            return c2361k2;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, c2361k, c2361k2)) {
                            if (atomicReferenceFieldUpdater.get(this) != c2361k) {
                                break;
                            }
                        }
                        return c2361k2;
                    }
                    if (mo4490j()) {
                        return null;
                    }
                    if (obj == null) {
                        return c2361k2;
                    }
                    if (obj instanceof AbstractC2367q) {
                        ((AbstractC2367q) obj).mo4908a(c2361k2);
                        break;
                    }
                    if (!(obj instanceof C2368r)) {
                        AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }", obj);
                        c2361k3 = c2361k2;
                        c2361k2 = (C2361k) obj;
                    } else {
                        if (c2361k3 != null) {
                            break;
                        }
                        c2361k2 = (C2361k) atomicReferenceFieldUpdater.get(c2361k2);
                    }
                }
                c2361k2 = c2361k3;
            }
        }
    }

    /* renamed from: g */
    public final void m4916g(C2361k c2361k) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7803c;
            C2361k c2361k2 = (C2361k) atomicReferenceFieldUpdater.get(c2361k);
            if (m4917h() != c2361k) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(c2361k, c2361k2, this)) {
                if (atomicReferenceFieldUpdater.get(c2361k) != c2361k2) {
                    break;
                }
            }
            if (mo4490j()) {
                c2361k.m4915f();
                return;
            }
            return;
        }
    }

    /* renamed from: h */
    public final Object m4917h() {
        while (true) {
            Object obj = f7802b.get(this);
            if (!(obj instanceof AbstractC2367q)) {
                return obj;
            }
            ((AbstractC2367q) obj).mo4908a(this);
        }
    }

    /* renamed from: i */
    public final C2361k m4918i() {
        C2361k c2361k;
        Object m4917h = m4917h();
        C2368r c2368r = m4917h instanceof C2368r ? (C2368r) m4917h : null;
        if (c2368r != null && (c2361k = c2368r.f7818a) != null) {
            return c2361k;
        }
        AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }", m4917h);
        return (C2361k) m4917h;
    }

    /* renamed from: j */
    public boolean mo4490j() {
        return m4917h() instanceof C2368r;
    }

    public String toString() {
        return new C2360j(this, AbstractC2168v.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + AbstractC2168v.m4508k(this);
    }
}
