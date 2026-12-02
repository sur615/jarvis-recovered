package p030H1;

import com.jarvis.assistant.background.JarvisConversationService;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: H1.J */
/* loaded from: classes.dex */
public final class C0288J extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f1026b;

    /* renamed from: c */
    public /* synthetic */ Object f1027c;

    /* renamed from: d */
    public final /* synthetic */ JarvisConversationService f1028d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0288J(JarvisConversationService jarvisConversationService, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1028d = jarvisConversationService;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C0288J c0288j = new C0288J(this.f1028d, interfaceC1170d);
        c0288j.f1027c = obj;
        return c0288j;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0288J) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003f -> B:5:0x0042). Please report as a decompilation issue!!! */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC2164t interfaceC2164t;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f1026b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            interfaceC2164t = (InterfaceC2164t) this.f1027c;
            if (AbstractC2168v.m4512o(interfaceC2164t)) {
            }
            return C0914j.f3069a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC2164t = (InterfaceC2164t) this.f1027c;
        AbstractC0730a.m1569P(obj);
        long currentTimeMillis = System.currentTimeMillis();
        JarvisConversationService jarvisConversationService = this.f1028d;
        if (currentTimeMillis - jarvisConversationService.f4691m >= 1800000) {
            jarvisConversationService.m3109T();
        }
        if (AbstractC2168v.m4512o(interfaceC2164t) || !((Boolean) JarvisConversationService.f4621D0.m4750f()).booleanValue()) {
            return C0914j.f3069a;
        }
        this.f1027c = interfaceC2164t;
        this.f1026b = 1;
        if (AbstractC2168v.m4504g(15000L, this) == enumC1187a) {
            return enumC1187a;
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        JarvisConversationService jarvisConversationService2 = this.f1028d;
        if (currentTimeMillis2 - jarvisConversationService2.f4691m >= 1800000) {
        }
        if (AbstractC2168v.m4512o(interfaceC2164t)) {
        }
        return C0914j.f3069a;
    }
}
