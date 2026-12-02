package p061Q1;

import com.jarvis.assistant.background.JarvisConversationService;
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

/* renamed from: Q1.O */
/* loaded from: classes.dex */
public final class C0644O extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2185b;

    /* renamed from: c */
    public final /* synthetic */ C0650V f2186c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0644O(C0650V c0650v, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2186c = c0650v;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0644O(this.f2186c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0644O) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        int i = 2;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i3 = this.f2185b;
        C0914j c0914j = C0914j.f3069a;
        if (i3 == 0) {
            AbstractC0730a.m1569P(obj);
            C0643N c0643n = new C0643N(3, null);
            C0640K c0640k = new C0640K(this.f2186c, i);
            this.f2185b = 1;
            Object m4843a = AbstractC2302c.m4843a(c0640k, new InterfaceC2251d[]{JarvisConversationService.f4624G0, JarvisConversationService.f4630M0}, new C2259l(c0643n, (InterfaceC1170d) null), this);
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
