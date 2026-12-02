package p030H1;

import android.app.Application;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.background.JarvisConversationService;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p006B1.C0057n;
import p006B1.C0058o;
import p038J1.C0373b;
import p040K2.AbstractC0415l;
import p053O1.C0501c;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p085X1.C0914j;
import p088Y1.AbstractC0930j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p163s2.AbstractC2049j;
import p164t.AbstractC2059a;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;

/* renamed from: H1.H */
/* loaded from: classes.dex */
public final class C0286H extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public List f1021b;

    /* renamed from: c */
    public int f1022c;

    /* renamed from: d */
    public /* synthetic */ Object f1023d;

    /* renamed from: e */
    public final /* synthetic */ JarvisConversationService f1024e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0286H(JarvisConversationService jarvisConversationService, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1024e = jarvisConversationService;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C0286H c0286h = new C0286H(this.f1024e, interfaceC1170d);
        c0286h.f1023d = obj;
        return c0286h;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0286H) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x006c, code lost:
    
        if (p040K2.AbstractC0415l.m966h(r7, "android.permission.POST_NOTIFICATIONS") != 0) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x004e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0039 -> B:5:0x003c). Please report as a decompilation issue!!! */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC2164t interfaceC2164t;
        List list;
        boolean m4276G0;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f1022c;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            interfaceC2164t = (InterfaceC2164t) this.f1023d;
            list = null;
            if (AbstractC2168v.m4512o(interfaceC2164t)) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = this.f1021b;
            interfaceC2164t = (InterfaceC2164t) this.f1023d;
            AbstractC0730a.m1569P(obj);
            C2269v c2269v = JarvisConversationService.f4621D0;
            if (((Boolean) c2269v.m4750f()).booleanValue()) {
                JarvisConversationService jarvisConversationService = this.f1024e;
                AbstractC1547i.m3505e("context", jarvisConversationService);
                if (AbstractC0415l.m966h(jarvisConversationService, "android.permission.RECORD_AUDIO") == 0) {
                    JarvisConversationService jarvisConversationService2 = this.f1024e;
                    AbstractC1547i.m3505e("context", jarvisConversationService2);
                    if (Build.VERSION.SDK_INT >= 33) {
                    }
                }
                Log.w("JarvisService", "A required runtime permission was revoked during the live session; stopping the session");
                this.f1024e.m3121g0();
                AbstractC2168v.m4514q(this.f1024e.f4669b, null, null, new C0285G(2, null), 3);
            }
            C0057n c0057n = C0057n.f227a;
            boolean z2 = false;
            if (C0057n.f228b != null) {
                JarvisConversationService jarvisConversationService3 = this.f1024e;
                AbstractC1547i.m3505e("context", jarvisConversationService3);
                C0752e c0752e = JarvisAccessibilityService.f4595v;
                if (JarvisAccessibilityService.f4598y != null) {
                    m4276G0 = true;
                } else {
                    String m4318b = AbstractC2059a.m4318b(jarvisConversationService3.getPackageName(), "/", JarvisAccessibilityService.class.getCanonicalName());
                    String string = Settings.Secure.getString(jarvisConversationService3.getContentResolver(), "enabled_accessibility_services");
                    m4276G0 = string == null ? false : AbstractC2049j.m4276G0(string, m4318b, false);
                }
                if (!m4276G0) {
                    Log.w("JarvisService", "Accessibility was disabled during an active task; clearing task progress");
                    this.f1024e.f4646E = false;
                    c0057n.m189u();
                }
            }
            C0058o c0058o = (C0058o) ((C2269v) ((InterfaceC2261n) C0057n.f230d.f5726c)).m4750f();
            Application application = this.f1024e.getApplication();
            AbstractC1547i.m3503c("null cannot be cast to non-null type com.jarvis.assistant.JarvisApp", application);
            C0373b m3010d = ((JarvisApp) application).m3010d();
            Boolean bool = (Boolean) ((C2269v) ((InterfaceC2261n) JarvisApp.f4581o.f5726c)).m4750f();
            boolean booleanValue = bool.booleanValue();
            if (!m3010d.m790m().equals("always") || (!booleanValue && (((Boolean) c2269v.m4750f()).booleanValue() || ((Boolean) JarvisConversationService.f4623F0.m4750f()).booleanValue()))) {
                z2 = true;
            }
            Boolean valueOf = Boolean.valueOf(m3010d.m795r());
            JarvisConversationService jarvisConversationService4 = this.f1024e;
            AbstractC1547i.m3505e("context", jarvisConversationService4);
            List m1931g0 = AbstractC0930j.m1931g0(valueOf, Boolean.valueOf(Settings.canDrawOverlays(jarvisConversationService4)), m3010d.m788k(), m3010d.m790m(), m3010d.m789l(), bool, c2269v.m4750f(), JarvisConversationService.f4623F0.m4750f());
            if (!m1931g0.equals(list)) {
                C0501c c0501c = this.f1024e.f4671c;
                if (c0501c != null) {
                    c0501c.m1128g(c0058o, z2);
                }
                list = m1931g0;
            }
            if (AbstractC2168v.m4512o(interfaceC2164t)) {
                this.f1023d = interfaceC2164t;
                this.f1021b = list;
                this.f1022c = 1;
                if (AbstractC2168v.m4504g(900L, this) == enumC1187a) {
                    return enumC1187a;
                }
                C2269v c2269v2 = JarvisConversationService.f4621D0;
                if (((Boolean) c2269v2.m4750f()).booleanValue()) {
                }
                C0057n c0057n2 = C0057n.f227a;
                boolean z22 = false;
                if (C0057n.f228b != null) {
                }
                C0058o c0058o2 = (C0058o) ((C2269v) ((InterfaceC2261n) C0057n.f230d.f5726c)).m4750f();
                Application application2 = this.f1024e.getApplication();
                AbstractC1547i.m3503c("null cannot be cast to non-null type com.jarvis.assistant.JarvisApp", application2);
                C0373b m3010d2 = ((JarvisApp) application2).m3010d();
                Boolean bool2 = (Boolean) ((C2269v) ((InterfaceC2261n) JarvisApp.f4581o.f5726c)).m4750f();
                boolean booleanValue2 = bool2.booleanValue();
                if (!m3010d2.m790m().equals("always")) {
                }
                z22 = true;
                Boolean valueOf2 = Boolean.valueOf(m3010d2.m795r());
                JarvisConversationService jarvisConversationService42 = this.f1024e;
                AbstractC1547i.m3505e("context", jarvisConversationService42);
                List m1931g02 = AbstractC0930j.m1931g0(valueOf2, Boolean.valueOf(Settings.canDrawOverlays(jarvisConversationService42)), m3010d2.m788k(), m3010d2.m790m(), m3010d2.m789l(), bool2, c2269v2.m4750f(), JarvisConversationService.f4623F0.m4750f());
                if (!m1931g02.equals(list)) {
                }
                if (AbstractC2168v.m4512o(interfaceC2164t)) {
                    return C0914j.f3069a;
                }
            }
        }
    }
}
