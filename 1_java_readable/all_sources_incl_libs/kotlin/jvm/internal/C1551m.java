package kotlin.jvm.internal;

/* renamed from: kotlin.jvm.internal.m */
/* loaded from: classes.dex */
public final class C1551m implements InterfaceC1541c {

    /* renamed from: b */
    public final Class f5532b;

    public C1551m(Class cls) {
        AbstractC1547i.m3505e("jClass", cls);
        this.f5532b = cls;
    }

    @Override // kotlin.jvm.internal.InterfaceC1541c
    /* renamed from: a */
    public final Class mo3500a() {
        return this.f5532b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1551m) {
            if (AbstractC1547i.m3501a(this.f5532b, ((C1551m) obj).f5532b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5532b.hashCode();
    }

    public final String toString() {
        return this.f5532b.toString() + " (Kotlin reflection is not available)";
    }
}
