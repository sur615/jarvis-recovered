package p082W1;

import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p135l0.C1606d;
import p167t2.InterfaceC2164t;
import p178w2.AbstractC2265r;

/* renamed from: W1.y */
/* loaded from: classes.dex */
public final class C0873y extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2909b;

    /* renamed from: c */
    public final /* synthetic */ long f2910c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0873y(long j, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2910c = j;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0873y(this.f2910c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0873y) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2909b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C1606d c1606d = JarvisAccessibilityService.f4597x;
            C0872x c0872x = new C0872x(this.f2910c, null);
            this.f2909b = 1;
            if (AbstractC2265r.m4747e(c1606d, c0872x, this) == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        return Boolean.TRUE;
    }
}
