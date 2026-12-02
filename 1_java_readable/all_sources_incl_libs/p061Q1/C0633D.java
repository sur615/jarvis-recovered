package p061Q1;

import com.jarvis.assistant.p104ui.home.MainActivity;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p178w2.C2254g;
import p178w2.InterfaceC2251d;
import p182x2.AbstractC2302c;

/* renamed from: Q1.D */
/* loaded from: classes.dex */
public final class C0633D extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2160b;

    /* renamed from: c */
    public final /* synthetic */ MainActivity f2161c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0633D(MainActivity mainActivity, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2161c = mainActivity;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0633D(this.f2161c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0633D) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        int i = 0;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i3 = this.f2160b;
        C0914j c0914j = C0914j.f3069a;
        if (i3 == 0) {
            AbstractC0730a.m1569P(obj);
            MainActivity mainActivity = this.f2161c;
            C0650V m3129w = mainActivity.m3129w();
            C0650V m3129w2 = mainActivity.m3129w();
            C0650V m3129w3 = mainActivity.m3129w();
            C0631B c0631b = new C0631B(4, null);
            InterfaceC2251d[] interfaceC2251dArr = {m3129w.f2207j, m3129w2.f2202e, m3129w3.f2201d};
            C0632C c0632c = new C0632C(mainActivity, i);
            this.f2160b = 1;
            Object m4843a = AbstractC2302c.m4843a(c0632c, interfaceC2251dArr, new C2254g((InterfaceC1170d) null, c0631b), this);
            if (m4843a != enumC1187a) {
                m4843a = c0914j;
            }
            if (m4843a == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        return c0914j;
    }
}
