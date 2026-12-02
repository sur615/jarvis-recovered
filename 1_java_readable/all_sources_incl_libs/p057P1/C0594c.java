package p057P1;

import com.jarvis.assistant.p104ui.home.MainActivity;
import p030H1.C0283E;
import p061Q1.C0650V;
import p070S2.AbstractC0730a;
import p085X1.C0906b;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;

/* renamed from: P1.c */
/* loaded from: classes.dex */
public final class C0594c extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2050b;

    /* renamed from: c */
    public final /* synthetic */ C0596e f2051c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0594c(C0596e c0596e, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2051c = c0596e;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0594c(this.f2051c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        ((C0594c) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
        return EnumC1187a.f4024b;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2050b;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
            throw new C0906b();
        }
        AbstractC0730a.m1569P(obj);
        C0596e c0596e = this.f2051c;
        C0650V m3129w = ((MainActivity) c0596e.m3274J()).m3129w();
        C0283E c0283e = new C0283E(c0596e, 2);
        this.f2050b = 1;
        ((C2269v) ((InterfaceC2261n) m3129w.f2205h.f5726c)).mo1952h(c0283e, this);
        return enumC1187a;
    }
}
