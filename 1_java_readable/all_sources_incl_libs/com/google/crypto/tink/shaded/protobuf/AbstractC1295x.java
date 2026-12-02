package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.x */
/* loaded from: classes.dex */
public abstract class AbstractC1295x implements InterfaceC1245U, Cloneable {

    /* renamed from: b */
    public final AbstractC1297z f4578b;

    /* renamed from: c */
    public AbstractC1297z f4579c;

    public AbstractC1295x(AbstractC1297z abstractC1297z) {
        this.f4578b = abstractC1297z;
        if (abstractC1297z.m3001p()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f4579c = abstractC1297z.m3004s();
    }

    /* renamed from: f */
    public static void m2984f(Object obj, Object obj2) {
        C1256c0 c1256c0 = C1256c0.f4494c;
        c1256c0.getClass();
        c1256c0.m2785a(obj.getClass()).mo2757d(obj, obj2);
    }

    /* renamed from: b */
    public final AbstractC1297z m2985b() {
        AbstractC1297z m2986c = m2986c();
        m2986c.getClass();
        if (AbstractC1297z.m2992o(m2986c, true)) {
            return m2986c;
        }
        throw new C1266h0();
    }

    /* renamed from: c */
    public final AbstractC1297z m2986c() {
        if (!this.f4579c.m3001p()) {
            return this.f4579c;
        }
        AbstractC1297z abstractC1297z = this.f4579c;
        abstractC1297z.getClass();
        C1256c0 c1256c0 = C1256c0.f4494c;
        c1256c0.getClass();
        c1256c0.m2785a(abstractC1297z.getClass()).mo2763j(abstractC1297z);
        abstractC1297z.m3002q();
        return this.f4579c;
    }

    /* renamed from: d */
    public final AbstractC1295x m2987d() {
        AbstractC1295x mo2779d = this.f4578b.mo2779d();
        mo2779d.f4579c = m2986c();
        return mo2779d;
    }

    /* renamed from: e */
    public final void m2988e() {
        if (this.f4579c.m3001p()) {
            return;
        }
        AbstractC1297z m3004s = this.f4578b.m3004s();
        m2984f(m3004s, this.f4579c);
        this.f4579c = m3004s;
    }
}
