package p061Q1;

import androidx.lifecycle.AbstractC1023Y;
import com.jarvis.assistant.p104ui.home.MainActivity;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

/* renamed from: Q1.G */
/* loaded from: classes.dex */
public final class C0636G extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2166b;

    /* renamed from: c */
    public final /* synthetic */ MainActivity f2167c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0636G(MainActivity mainActivity, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2167c = mainActivity;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0636G(this.f2167c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0636G) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2166b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            MainActivity mainActivity = this.f2167c;
            C0635F c0635f = new C0635F(mainActivity, null);
            this.f2166b = 1;
            if (AbstractC1023Y.m2218h(mainActivity, c0635f, this) == enumC1187a) {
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
