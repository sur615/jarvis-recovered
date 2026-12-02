package p096b;

import androidx.lifecycle.C1057x;
import androidx.lifecycle.EnumC1047n;
import androidx.lifecycle.InterfaceC1053t;
import androidx.lifecycle.InterfaceC1055v;
import kotlin.jvm.internal.AbstractC1547i;
import p061Q1.C0637H;

/* renamed from: b.w */
/* loaded from: classes.dex */
public final class C1128w implements InterfaceC1053t, InterfaceC1108c {

    /* renamed from: b */
    public final C1057x f3905b;

    /* renamed from: c */
    public final C0637H f3906c;

    /* renamed from: d */
    public C1129x f3907d;

    /* renamed from: e */
    public final /* synthetic */ C1131z f3908e;

    public C1128w(C1131z c1131z, C1057x c1057x, C0637H c0637h) {
        AbstractC1547i.m3505e("onBackPressedCallback", c0637h);
        this.f3908e = c1131z;
        this.f3905b = c1057x;
        this.f3906c = c0637h;
        c1057x.m2241a(this);
    }

    @Override // androidx.lifecycle.InterfaceC1053t
    /* renamed from: a */
    public final void mo2195a(InterfaceC1055v interfaceC1055v, EnumC1047n enumC1047n) {
        if (enumC1047n != EnumC1047n.ON_START) {
            if (enumC1047n != EnumC1047n.ON_STOP) {
                if (enumC1047n == EnumC1047n.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                C1129x c1129x = this.f3907d;
                if (c1129x != null) {
                    c1129x.cancel();
                    return;
                }
                return;
            }
        }
        C1131z c1131z = this.f3908e;
        c1131z.getClass();
        C0637H c0637h = this.f3906c;
        AbstractC1547i.m3505e("onBackPressedCallback", c0637h);
        c1131z.f3913b.m1890h(c0637h);
        C1129x c1129x2 = new C1129x(c1131z, c0637h);
        c0637h.f2169b.add(c1129x2);
        c1131z.m2487e();
        c0637h.f2170c = new C1130y(0, c1131z, C1131z.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 1);
        this.f3907d = c1129x2;
    }

    @Override // p096b.InterfaceC1108c
    public final void cancel() {
        this.f3905b.m2246f(this);
        this.f3906c.f2169b.remove(this);
        C1129x c1129x = this.f3907d;
        if (c1129x != null) {
            c1129x.cancel();
        }
        this.f3907d = null;
    }
}
