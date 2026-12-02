package p061Q1;

import androidx.lifecycle.AbstractC1023Y;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p106d0.C1345Q;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

/* renamed from: Q1.r */
/* loaded from: classes.dex */
public final class C0670r extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2258b;

    /* renamed from: c */
    public final /* synthetic */ C0674v f2259c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0670r(C0674v c0674v, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2259c = c0674v;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0670r(this.f2259c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0670r) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2258b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C0674v c0674v = this.f2259c;
            C1345Q m3288m = c0674v.m3288m();
            C0669q c0669q = new C0669q(c0674v, null);
            this.f2258b = 1;
            if (AbstractC1023Y.m2218h(m3288m, c0669q, this) == enumC1187a) {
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
