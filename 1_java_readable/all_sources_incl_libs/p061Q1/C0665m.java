package p061Q1;

import com.jarvis.assistant.background.JarvisConversationService;
import p030H1.C0282D;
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

/* renamed from: Q1.m */
/* loaded from: classes.dex */
public final class C0665m extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2248b;

    /* renamed from: c */
    public final /* synthetic */ C0674v f2249c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0665m(C0674v c0674v, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2249c = c0674v;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0665m(this.f2249c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0665m) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2248b;
        C0914j c0914j = C0914j.f3069a;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C0674v c0674v = this.f2249c;
            C0650V m1441T = c0674v.m1441T();
            C0650V m1441T2 = c0674v.m1441T();
            C0650V m1441T3 = c0674v.m1441T();
            C0282D c0282d = new C0282D(5, null, 1);
            InterfaceC2251d[] interfaceC2251dArr = {m1441T.f2201d, m1441T2.f2207j, m1441T3.f2202e, JarvisConversationService.f4624G0};
            C0660h c0660h = new C0660h(c0674v, 2);
            this.f2248b = 1;
            Object m4843a = AbstractC2302c.m4843a(c0660h, interfaceC2251dArr, new C2259l((InterfaceC1170d) null, c0282d), this);
            if (m4843a != EnumC1187a.f4024b) {
                m4843a = c0914j;
            }
            if (m4843a == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        return c0914j;
    }
}
