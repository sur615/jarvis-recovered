package p061Q1;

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
import p178w2.InterfaceC2260m;

/* renamed from: Q1.L */
/* loaded from: classes.dex */
public final class C0641L extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2179b;

    /* renamed from: c */
    public final /* synthetic */ C0650V f2180c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0641L(C0650V c0650v, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2180c = c0650v;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0641L(this.f2180c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        ((C0641L) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
        return EnumC1187a.f4024b;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2179b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C1606d c1606d = JarvisConversationService.f4637T0;
            C0640K c0640k = new C0640K(this.f2180c, 0);
            this.f2179b = 1;
            if (((InterfaceC2260m) c1606d.f5726c).mo1952h(c0640k, this) == enumC1187a) {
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
