package p061Q1;

import com.jarvis.assistant.p104ui.home.MainActivity;
import p070S2.AbstractC0730a;
import p085X1.C0906b;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p178w2.InterfaceC2260m;

/* renamed from: Q1.E */
/* loaded from: classes.dex */
public final class C0634E extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2162b;

    /* renamed from: c */
    public final /* synthetic */ MainActivity f2163c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0634E(MainActivity mainActivity, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2163c = mainActivity;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0634E(this.f2163c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        ((C0634E) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
        return EnumC1187a.f4024b;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2162b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            MainActivity mainActivity = this.f2163c;
            C0650V m3129w = mainActivity.m3129w();
            C0632C c0632c = new C0632C(mainActivity, 1);
            this.f2162b = 1;
            if (((InterfaceC2260m) m3129w.f2213p.f5726c).mo1952h(c0632c, this) == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        throw new C0906b();
    }
}
