package p030H1;

import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.GeminiConstants;
import kotlin.jvm.internal.AbstractC1547i;
import p038J1.C0373b;
import p047M1.C0470c;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p186y2.C2355e;

/* renamed from: H1.n */
/* loaded from: classes.dex */
public final class C0307n extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public final /* synthetic */ JarvisConversationService f1078b;

    /* renamed from: c */
    public final /* synthetic */ String f1079c;

    /* renamed from: d */
    public final /* synthetic */ C0373b f1080d;

    /* renamed from: e */
    public final /* synthetic */ String f1081e;

    /* renamed from: f */
    public final /* synthetic */ JarvisApp f1082f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0307n(JarvisConversationService jarvisConversationService, String str, C0373b c0373b, String str2, JarvisApp jarvisApp, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1078b = jarvisConversationService;
        this.f1079c = str;
        this.f1080d = c0373b;
        this.f1081e = str2;
        this.f1082f = jarvisApp;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0307n(this.f1078b, this.f1079c, this.f1080d, this.f1081e, this.f1082f, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        C0307n c0307n = (C0307n) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2);
        C0914j c0914j = C0914j.f3069a;
        c0307n.invokeSuspend(c0914j);
        return c0914j;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        boolean booleanValue = ((Boolean) JarvisConversationService.f4621D0.m4750f()).booleanValue();
        C0914j c0914j = C0914j.f3069a;
        if (!booleanValue) {
            return c0914j;
        }
        C0373b c0373b = this.f1080d;
        String m778a = c0373b.m778a();
        String string = c0373b.f1314a.getString("key_voice", GeminiConstants.DEFAULT_VOICE);
        String str = string == null ? GeminiConstants.DEFAULT_VOICE : string;
        JarvisApp jarvisApp = this.f1082f;
        JarvisConversationService jarvisConversationService = this.f1078b;
        C0470c c0470c = new C0470c(this.f1079c, m778a, str, this.f1081e, new C0306m(jarvisConversationService, c0373b, jarvisApp));
        C2355e c2355e = jarvisConversationService.f4669b;
        AbstractC1547i.m3505e("scope", c2355e);
        c0470c.f1744k = c2355e;
        c0470c.f1743j.set(false);
        c0470c.m1046c();
        jarvisConversationService.f4683i = c0470c;
        return c0914j;
    }
}
