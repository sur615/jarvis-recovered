package p186y2;

import kotlin.jvm.internal.AbstractC1548j;
import p085X1.C0906b;
import p085X1.C0914j;
import p099b2.InterfaceC1175i;
import p133k2.InterfaceC1528l;
import p167t2.AbstractC2168v;

/* renamed from: y2.p */
/* loaded from: classes.dex */
public final class C2366p extends AbstractC1548j implements InterfaceC1528l {

    /* renamed from: b */
    public final /* synthetic */ InterfaceC1528l f7815b;

    /* renamed from: c */
    public final /* synthetic */ Object f7816c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC1175i f7817d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2366p(InterfaceC1528l interfaceC1528l, Object obj, InterfaceC1175i interfaceC1175i) {
        super(1);
        this.f7815b = interfaceC1528l;
        this.f7816c = obj;
        this.f7817d = interfaceC1175i;
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(Object obj) {
        C0906b m4895a = AbstractC2351a.m4895a(this.f7815b, this.f7816c, null);
        if (m4895a != null) {
            AbstractC2168v.m4510m(this.f7817d, m4895a);
        }
        return C0914j.f3069a;
    }
}
