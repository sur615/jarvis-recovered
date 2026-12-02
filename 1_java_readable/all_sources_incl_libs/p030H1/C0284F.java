package p030H1;

import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.background.JarvisConversationService;
import p006B1.C0057n;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p178w2.C2259l;
import p178w2.InterfaceC2251d;
import p182x2.AbstractC2302c;

/* renamed from: H1.F */
/* loaded from: classes.dex */
public final class C0284F extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f1018b;

    /* renamed from: c */
    public final /* synthetic */ JarvisConversationService f1019c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0284F(JarvisConversationService jarvisConversationService, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1019c = jarvisConversationService;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0284F(this.f1019c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0284F) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        int i = 0;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i3 = this.f1018b;
        C0914j c0914j = C0914j.f3069a;
        if (i3 == 0) {
            AbstractC0730a.m1569P(obj);
            C0282D c0282d = new C0282D(5, null, 0);
            InterfaceC2251d[] interfaceC2251dArr = {C0057n.f230d, JarvisApp.f4581o, JarvisConversationService.f4621D0, JarvisConversationService.f4623F0};
            C0283E c0283e = new C0283E(this.f1019c, i);
            this.f1018b = 1;
            Object m4843a = AbstractC2302c.m4843a(c0283e, interfaceC2251dArr, new C2259l((InterfaceC1170d) null, c0282d), this);
            if (m4843a != EnumC1187a.f4024b) {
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
