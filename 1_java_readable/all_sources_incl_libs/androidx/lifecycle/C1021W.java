package androidx.lifecycle;

import java.io.Closeable;
import kotlin.jvm.internal.AbstractC1547i;
import p139m0.C1685d;

/* renamed from: androidx.lifecycle.W */
/* loaded from: classes.dex */
public final class C1021W implements InterfaceC1053t, Closeable {

    /* renamed from: b */
    public final String f3618b;

    /* renamed from: c */
    public final C1020V f3619c;

    /* renamed from: d */
    public boolean f3620d;

    public C1021W(String str, C1020V c1020v) {
        this.f3618b = str;
        this.f3619c = c1020v;
    }

    @Override // androidx.lifecycle.InterfaceC1053t
    /* renamed from: a */
    public final void mo2195a(InterfaceC1055v interfaceC1055v, EnumC1047n enumC1047n) {
        if (enumC1047n == EnumC1047n.ON_DESTROY) {
            this.f3620d = false;
            interfaceC1055v.mo2203e().m2246f(this);
        }
    }

    /* renamed from: b */
    public final void m2209b(C1685d c1685d, C1057x c1057x) {
        AbstractC1547i.m3505e("registry", c1685d);
        AbstractC1547i.m3505e("lifecycle", c1057x);
        if (this.f3620d) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f3620d = true;
        c1057x.m2241a(this);
        c1685d.m3784f(this.f3618b, this.f3619c.f3617e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
