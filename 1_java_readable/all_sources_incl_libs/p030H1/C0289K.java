package p030H1;

import com.jarvis.assistant.background.JarvisConversationService;
import p070S2.AbstractC0730a;
import p085X1.C0906b;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p135l0.C1606d;
import p167t2.InterfaceC2164t;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;
import p189z1.AbstractC2407j;

/* renamed from: H1.K */
/* loaded from: classes.dex */
public final class C0289K extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f1029b;

    /* renamed from: c */
    public final /* synthetic */ JarvisConversationService f1030c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0289K(JarvisConversationService jarvisConversationService, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1030c = jarvisConversationService;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0289K(this.f1030c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        ((C0289K) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
        return EnumC1187a.f4024b;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f1029b;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
            throw new C0906b();
        }
        AbstractC0730a.m1569P(obj);
        C1606d c1606d = AbstractC2407j.f8135b;
        C0283E c0283e = new C0283E(this.f1030c, 1);
        this.f1029b = 1;
        ((C2269v) ((InterfaceC2261n) c1606d.f5726c)).mo1952h(c0283e, this);
        return enumC1187a;
    }
}
