package p030H1;

import android.app.Application;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.GeminiConstants;
import p003A2.C0021e;
import p038J1.C0373b;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;
import p171u2.C2204d;
import p186y2.AbstractC2365o;

/* renamed from: H1.o */
/* loaded from: classes.dex */
public final class C0308o extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f1083b;

    /* renamed from: c */
    public final /* synthetic */ JarvisConversationService f1084c;

    /* renamed from: d */
    public final /* synthetic */ String f1085d;

    /* renamed from: e */
    public final /* synthetic */ C0373b f1086e;

    /* renamed from: f */
    public final /* synthetic */ JarvisApp f1087f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0308o(JarvisConversationService jarvisConversationService, String str, C0373b c0373b, JarvisApp jarvisApp, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1084c = jarvisConversationService;
        this.f1085d = str;
        this.f1086e = c0373b;
        this.f1087f = jarvisApp;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0308o(this.f1084c, this.f1085d, this.f1086e, this.f1087f, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0308o) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f1083b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            this.f1083b = 1;
            JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
            JarvisConversationService jarvisConversationService2 = this.f1084c;
            Application application = jarvisConversationService2.getApplication();
            JarvisApp jarvisApp = application instanceof JarvisApp ? (JarvisApp) application : null;
            obj = jarvisApp == null ? GeminiConstants.RELEASE_API_KEY : AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0314u(jarvisApp, jarvisConversationService2, null), this);
            if (obj == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0730a.m1569P(obj);
                return C0914j.f3069a;
            }
            AbstractC0730a.m1569P(obj);
        }
        String str = (String) obj;
        C0021e c0021e = AbstractC2103C.f7000a;
        C2204d c2204d = AbstractC2365o.f7814a;
        C0307n c0307n = new C0307n(this.f1084c, this.f1085d, this.f1086e, str, this.f1087f, null);
        this.f1083b = 2;
        if (AbstractC2168v.m4522y(c2204d, c0307n, this) == enumC1187a) {
            return enumC1187a;
        }
        return C0914j.f3069a;
    }
}
