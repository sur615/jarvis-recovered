package p159r1;

import java.lang.reflect.Method;
import p019E2.C0197c;

/* renamed from: r1.s */
/* loaded from: classes.dex */
public final class C1993s extends AbstractC1996v {

    /* renamed from: b */
    public final /* synthetic */ Method f6701b;

    /* renamed from: c */
    public final /* synthetic */ int f6702c;

    public C1993s(int i, Method method) {
        this.f6701b = method;
        this.f6702c = i;
    }

    @Override // p159r1.AbstractC1996v
    /* renamed from: a */
    public final Object mo4226a(Class cls) {
        String m454d = C0197c.m454d(cls);
        if (m454d != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(m454d));
        }
        return this.f6701b.invoke(null, cls, Integer.valueOf(this.f6702c));
    }
}
