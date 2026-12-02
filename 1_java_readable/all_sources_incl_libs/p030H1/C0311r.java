package p030H1;

import android.util.Log;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.ConversationState;
import p043L1.C0437h;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: H1.r */
/* loaded from: classes.dex */
public final class C0311r extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f1092b;

    /* renamed from: c */
    public final /* synthetic */ JarvisConversationService f1093c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0311r(JarvisConversationService jarvisConversationService, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1093c = jarvisConversationService;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0311r(this.f1093c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0311r) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        C0437h c0437h;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f1092b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            this.f1092b = 1;
            if (AbstractC2168v.m4504g(15000L, this) == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        if (JarvisConversationService.f4627J0.m4750f() == ConversationState.THINKING && ((c0437h = this.f1093c.f4681h) == null || !c0437h.m1029d())) {
            Log.i("JarvisService", "Thinking timeout safety; returning to IDLE");
            this.f1093c.m3120f0(ConversationState.IDLE);
            this.f1093c.f4661T = true;
            this.f1093c.m3122h0();
            AbstractC2168v.m4514q(this.f1093c.f4669b, null, null, new C0310q(2, null), 3);
        }
        return C0914j.f3069a;
    }
}
