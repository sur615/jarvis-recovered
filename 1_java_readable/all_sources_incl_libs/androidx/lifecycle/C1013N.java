package androidx.lifecycle;

import kotlin.jvm.internal.C1558t;
import p007B2.C0070d;
import p085X1.C0914j;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.C2138g;
import p167t2.InterfaceC2123X;
import p167t2.InterfaceC2164t;

/* renamed from: androidx.lifecycle.N */
/* loaded from: classes.dex */
public final class C1013N implements InterfaceC1053t {

    /* renamed from: b */
    public final /* synthetic */ EnumC1047n f3591b;

    /* renamed from: c */
    public final /* synthetic */ C1558t f3592c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC2164t f3593d;

    /* renamed from: e */
    public final /* synthetic */ EnumC1047n f3594e;

    /* renamed from: f */
    public final /* synthetic */ C2138g f3595f;

    /* renamed from: g */
    public final /* synthetic */ C0070d f3596g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC1384h f3597h;

    /* JADX WARN: Multi-variable type inference failed */
    public C1013N(EnumC1047n enumC1047n, C1558t c1558t, InterfaceC2164t interfaceC2164t, EnumC1047n enumC1047n2, C2138g c2138g, C0070d c0070d, InterfaceC1532p interfaceC1532p) {
        this.f3591b = enumC1047n;
        this.f3592c = c1558t;
        this.f3593d = interfaceC2164t;
        this.f3594e = enumC1047n2;
        this.f3595f = c2138g;
        this.f3596g = c0070d;
        this.f3597h = (AbstractC1384h) interfaceC1532p;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [d2.h, k2.p] */
    @Override // androidx.lifecycle.InterfaceC1053t
    /* renamed from: a */
    public final void mo2195a(InterfaceC1055v interfaceC1055v, EnumC1047n enumC1047n) {
        C1558t c1558t = this.f3592c;
        if (enumC1047n == this.f3591b) {
            c1558t.f5536b = AbstractC2168v.m4514q(this.f3593d, null, null, new C1012M(this.f3596g, this.f3597h, null), 3);
            return;
        }
        if (enumC1047n == this.f3594e) {
            InterfaceC2123X interfaceC2123X = (InterfaceC2123X) c1558t.f5536b;
            if (interfaceC2123X != null) {
                interfaceC2123X.mo4431a(null);
            }
            c1558t.f5536b = null;
        }
        if (enumC1047n == EnumC1047n.ON_DESTROY) {
            this.f3595f.resumeWith(C0914j.f3069a);
        }
    }
}
