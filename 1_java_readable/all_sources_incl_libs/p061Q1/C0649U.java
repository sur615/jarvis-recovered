package p061Q1;

import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p178w2.C2264q;

/* renamed from: Q1.U */
/* loaded from: classes.dex */
public final class C0649U extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2198b;

    /* renamed from: c */
    public final /* synthetic */ C0650V f2199c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0649U(C0650V c0650v, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2199c = c0650v;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0649U(this.f2199c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0649U) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2198b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C2264q c2264q = this.f2199c.f2212o;
            this.f2198b = 1;
            if (c2264q.mo698a("Jarvis Powered Off", this) == enumC1187a) {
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
