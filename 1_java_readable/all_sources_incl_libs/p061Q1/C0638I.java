package p061Q1;

import android.widget.Toast;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.p104ui.home.MainActivity;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p082W1.C0852d;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;

/* renamed from: Q1.I */
/* loaded from: classes.dex */
public final class C0638I extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2173b;

    /* renamed from: c */
    public final /* synthetic */ MainActivity f2174c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0638I(MainActivity mainActivity, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2174c = mainActivity;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0638I(this.f2174c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0638I) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2173b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            this.f2173b = 1;
            if (AbstractC2168v.m4504g(2500L, this) == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        C0752e c0752e = C0852d.f2749s;
        C0852d m1631p = c0752e.m1631p();
        boolean booleanValue = ((Boolean) ((C2269v) ((InterfaceC2261n) m1631p.f2758h.f5726c)).m4750f()).booleanValue();
        C0914j c0914j = C0914j.f3069a;
        if (!booleanValue) {
            return c0914j;
        }
        boolean booleanValue2 = ((Boolean) ((C2269v) ((InterfaceC2261n) m1631p.f2760j.f5726c)).m4750f()).booleanValue();
        MainActivity mainActivity = this.f2174c;
        if (booleanValue2) {
            Toast.makeText(mainActivity, "Screen sharing is live. Jarvis is receiving screen frames.", 1).show();
        } else {
            JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
            c0752e.m1631p().m1764d();
            JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
            if (jarvisConversationService2 != null) {
                jarvisConversationService2.m3107R();
            }
            Toast.makeText(mainActivity, "No screen frames arrived, so sharing was stopped. Please try again.", 1).show();
        }
        return c0914j;
    }
}
