package p061Q1;

import com.jarvis.assistant.p104ui.home.MainActivity;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: Q1.F */
/* loaded from: classes.dex */
public final class C0635F extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public /* synthetic */ Object f2164b;

    /* renamed from: c */
    public final /* synthetic */ MainActivity f2165c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0635F(MainActivity mainActivity, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2165c = mainActivity;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C0635F c0635f = new C0635F(this.f2165c, interfaceC1170d);
        c0635f.f2164b = obj;
        return c0635f;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        C0635F c0635f = (C0635F) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2);
        C0914j c0914j = C0914j.f3069a;
        c0635f.invokeSuspend(c0914j);
        return c0914j;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        InterfaceC2164t interfaceC2164t = (InterfaceC2164t) this.f2164b;
        MainActivity mainActivity = this.f2165c;
        AbstractC2168v.m4514q(interfaceC2164t, null, null, new C0633D(mainActivity, null), 3);
        AbstractC2168v.m4514q(interfaceC2164t, null, null, new C0634E(mainActivity, null), 3);
        return C0914j.f3069a;
    }
}
