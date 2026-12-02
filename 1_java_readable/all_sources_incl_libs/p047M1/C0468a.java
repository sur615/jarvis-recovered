package p047M1;

import android.util.Log;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: M1.a */
/* loaded from: classes.dex */
public final class C0468a extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f1728b;

    /* renamed from: c */
    public final /* synthetic */ C0470c f1729c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0468a(C0470c c0470c, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1729c = c0470c;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0468a(this.f1729c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0468a) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f1728b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            this.f1728b = 1;
            if (AbstractC2168v.m4504g(500L, this) == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        C0470c c0470c = this.f1729c;
        if (!c0470c.f1743j.get()) {
            Log.d("GeminiLiveWebSocket", "Attempting auto-reconnect...");
            c0470c.m1046c();
        }
        return C0914j.f3069a;
    }
}
