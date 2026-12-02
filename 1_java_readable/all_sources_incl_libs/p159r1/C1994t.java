package p159r1;

import java.lang.reflect.Method;
import p019E2.C0197c;

/* renamed from: r1.t */
/* loaded from: classes.dex */
public final class C1994t extends AbstractC1996v {

    /* renamed from: b */
    public final /* synthetic */ Method f6703b;

    public C1994t(Method method) {
        this.f6703b = method;
    }

    @Override // p159r1.AbstractC1996v
    /* renamed from: a */
    public final Object mo4226a(Class cls) {
        String m454d = C0197c.m454d(cls);
        if (m454d != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(m454d));
        }
        return this.f6703b.invoke(null, cls, Object.class);
    }
}
