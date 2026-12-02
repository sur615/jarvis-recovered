package p182x2;

import kotlin.jvm.internal.C1558t;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p178w2.InterfaceC2251d;
import p178w2.InterfaceC2252e;

/* renamed from: x2.k */
/* loaded from: classes.dex */
public final class C2310k extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f7716b;

    /* renamed from: c */
    public /* synthetic */ Object f7717c;

    /* renamed from: d */
    public final /* synthetic */ C2311l f7718d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC2252e f7719e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2310k(C2311l c2311l, InterfaceC2252e interfaceC2252e, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f7718d = c2311l;
        this.f7719e = interfaceC2252e;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C2310k c2310k = new C2310k(this.f7718d, this.f7719e, interfaceC1170d);
        c2310k.f7717c = obj;
        return c2310k;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C2310k) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f7716b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            InterfaceC2164t interfaceC2164t = (InterfaceC2164t) this.f7717c;
            C1558t c1558t = new C1558t();
            C2311l c2311l = this.f7718d;
            InterfaceC2251d interfaceC2251d = c2311l.f7720f;
            C2309j c2309j = new C2309j(c1558t, interfaceC2164t, c2311l, this.f7719e);
            this.f7716b = 1;
            if (interfaceC2251d.mo1952h(c2309j, this) == enumC1187a) {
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
