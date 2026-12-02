package p061Q1;

import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

/* renamed from: Q1.Q */
/* loaded from: classes.dex */
public final class C0646Q extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2191b;

    /* renamed from: c */
    public final /* synthetic */ C0650V f2192c;

    /* renamed from: d */
    public final /* synthetic */ boolean f2193d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0646Q(C0650V c0650v, boolean z2, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2192c = c0650v;
        this.f2193d = z2;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0646Q(this.f2192c, this.f2193d, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0646Q) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2191b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C0650V c0650v = this.f2192c;
            String str = this.f2193d ? "Microphone Muted (Off)" : "Microphone Active (On)";
            this.f2191b = 1;
            if (c0650v.f2212o.mo698a(str, this) == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        return C0914j.f3069a;
    }
}
