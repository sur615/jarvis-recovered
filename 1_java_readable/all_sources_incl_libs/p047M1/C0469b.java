package p047M1;

import android.util.Log;
import com.jarvis.assistant.data.model.GeminiConstants;
import p058P2.C0607f;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: M1.b */
/* loaded from: classes.dex */
public final class C0469b extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f1730b;

    /* renamed from: c */
    public /* synthetic */ Object f1731c;

    /* renamed from: d */
    public final /* synthetic */ C0470c f1732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0469b(C0470c c0470c, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1732d = c0470c;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C0469b c0469b = new C0469b(this.f1732d, interfaceC1170d);
        c0469b.f1731c = obj;
        return c0469b;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0469b) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        InterfaceC2164t interfaceC2164t;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f1730b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            InterfaceC2164t interfaceC2164t2 = (InterfaceC2164t) this.f1731c;
            this.f1731c = interfaceC2164t2;
            this.f1730b = 1;
            if (AbstractC2168v.m4504g(GeminiConstants.SESSION_RENEWAL_MS, this) == enumC1187a) {
                return enumC1187a;
            }
            interfaceC2164t = interfaceC2164t2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC2164t = (InterfaceC2164t) this.f1731c;
            AbstractC0730a.m1569P(obj);
        }
        if (AbstractC2168v.m4512o(interfaceC2164t)) {
            C0470c c0470c = this.f1732d;
            if (!c0470c.f1743j.get()) {
                Log.d("GeminiLiveWebSocket", "9-minute session threshold reached. Seamlessly renewing session...");
                C0607f c0607f = c0470c.f1740g;
                if (c0607f != null) {
                    c0607f.m1385b(1000, "Session renewal");
                }
            }
        }
        return C0914j.f3069a;
    }
}
