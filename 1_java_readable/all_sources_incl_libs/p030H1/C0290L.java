package p030H1;

import com.jarvis.assistant.background.JarvisConversationService;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p164t.AbstractC2059a;
import p167t2.InterfaceC2164t;
import p178w2.C2264q;

/* renamed from: H1.L */
/* loaded from: classes.dex */
public final class C0290L extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f1031b;

    /* renamed from: c */
    public final /* synthetic */ Exception f1032c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0290L(Exception exc, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1032c = exc;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0290L(this.f1032c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0290L) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f1031b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C2264q c2264q = JarvisConversationService.f4636S0;
            String m4321e = AbstractC2059a.m4321e("Mic error: ", this.f1032c.getMessage());
            this.f1031b = 1;
            if (c2264q.mo698a(m4321e, this) == enumC1187a) {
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
