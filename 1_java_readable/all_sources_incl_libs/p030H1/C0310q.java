package p030H1;

import com.jarvis.assistant.background.JarvisConversationService;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p178w2.C2264q;

/* renamed from: H1.q */
/* loaded from: classes.dex */
public final class C0310q extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f1091b;

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0310q(2, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0310q) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f1091b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C2264q c2264q = JarvisConversationService.f4636S0;
            this.f1091b = 1;
            if (c2264q.mo698a("Jarvis did not receive a reply. Check the connection and repeat your request.", this) == enumC1187a) {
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
