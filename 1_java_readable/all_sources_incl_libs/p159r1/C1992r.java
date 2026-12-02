package p159r1;

import java.lang.reflect.Method;
import p019E2.C0197c;

/* renamed from: r1.r */
/* loaded from: classes.dex */
public final class C1992r extends AbstractC1996v {

    /* renamed from: b */
    public final /* synthetic */ Method f6699b;

    /* renamed from: c */
    public final /* synthetic */ Object f6700c;

    public C1992r(Method method, Object obj) {
        this.f6699b = method;
        this.f6700c = obj;
    }

    @Override // p159r1.AbstractC1996v
    /* renamed from: a */
    public final Object mo4226a(Class cls) {
        String m454d = C0197c.m454d(cls);
        if (m454d != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(m454d));
        }
        return this.f6699b.invoke(this.f6700c, cls);
    }
}
