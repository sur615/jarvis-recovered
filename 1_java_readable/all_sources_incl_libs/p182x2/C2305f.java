package p182x2;

import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p089Z.AbstractC0949g;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p175v2.InterfaceC2232u;

/* renamed from: x2.f */
/* loaded from: classes.dex */
public final class C2305f extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f7697b;

    /* renamed from: c */
    public /* synthetic */ Object f7698c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC0949g f7699d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2305f(AbstractC0949g abstractC0949g, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f7699d = abstractC0949g;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C2305f c2305f = new C2305f(this.f7699d, interfaceC1170d);
        c2305f.f7698c = obj;
        return c2305f;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C2305f) create((InterfaceC2232u) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f7697b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            InterfaceC2232u interfaceC2232u = (InterfaceC2232u) this.f7698c;
            this.f7697b = 1;
            if (this.f7699d.mo1946a(interfaceC2232u, this) == enumC1187a) {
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
