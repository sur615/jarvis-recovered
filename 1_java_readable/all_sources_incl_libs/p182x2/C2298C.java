package p182x2;

import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p178w2.InterfaceC2252e;

/* renamed from: x2.C */
/* loaded from: classes.dex */
public final class C2298C extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f7680b;

    /* renamed from: c */
    public /* synthetic */ Object f7681c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC2252e f7682d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2298C(InterfaceC2252e interfaceC2252e, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f7682d = interfaceC2252e;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C2298C c2298c = new C2298C(this.f7682d, interfaceC1170d);
        c2298c.f7681c = obj;
        return c2298c;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C2298C) create(obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f7680b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            Object obj2 = this.f7681c;
            this.f7680b = 1;
            if (this.f7682d.mo698a(obj2, this) == enumC1187a) {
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
