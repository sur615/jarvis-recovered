package p082W1;

import android.view.accessibility.AccessibilityNodeInfo;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC1547i;
import p006B1.C0057n;
import p006B1.C0059p;
import p010C1.AbstractC0087a;
import p030H1.C0279A;
import p040K2.AbstractC0407d;
import p047M1.C0470c;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p085X1.C0914j;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1517a;
import p163s2.AbstractC2049j;
import p164t.AbstractC2059a;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;

/* renamed from: W1.A */
/* loaded from: classes.dex */
public final class C0848A {

    /* renamed from: k */
    public static final C0752e f2733k = new C0752e();

    /* renamed from: l */
    public static volatile C0848A f2734l;

    /* renamed from: c */
    public int f2737c;

    /* renamed from: e */
    public int f2739e;

    /* renamed from: f */
    public long f2740f;

    /* renamed from: j */
    public C0059p f2744j;

    /* renamed from: a */
    public final C0752e f2735a = new C0752e();

    /* renamed from: b */
    public final C0852d f2736b = C0852d.f2749s.m1631p();

    /* renamed from: d */
    public String f2738d = GeminiConstants.RELEASE_API_KEY;

    /* renamed from: g */
    public float f2741g = -1.0f;

    /* renamed from: h */
    public float f2742h = -1.0f;

    /* renamed from: i */
    public String f2743i = GeminiConstants.RELEASE_API_KEY;

    /* renamed from: a */
    public static final String m1738a(C0848A c0848a, JarvisAccessibilityService jarvisAccessibilityService) {
        c0848a.getClass();
        AccessibilityNodeInfo m3034D = jarvisAccessibilityService.m3034D();
        if (m3034D == null) {
            return "Screen empty or not accessible.";
        }
        List m1628B = c0848a.f2735a.m1628B(m3034D);
        C0752e c0752e = JarvisAccessibilityService.f4595v;
        String m1622s = C0752e.m1622s();
        return AbstractC2059a.m4317a(C0752e.m1620o(m3034D, m1628B), m1622s != null ? AbstractC0087a.m241n("\n[SYSTEM NOTICE: Detected incoming SMS/Notification OTP: '", m1622s, "' (available for auto-entry)]") : GeminiConstants.RELEASE_API_KEY);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(9:5|6|7|(1:(2:10|11)(2:34|35))(3:36|37|(2:39|40))|12|(1:14)|(2:16|(1:29))|31|32))|43|6|7|(0)(0)|12|(0)|(0)|31|32) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x002c, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008a, code lost:
    
        android.util.Log.w("VisualTaskOrchestrator", "Failed dispatching immediate frame: " + r4.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004c A[Catch: Exception -> 0x002c, TryCatch #0 {Exception -> 0x002c, blocks: (B:11:0x0028, B:12:0x0048, B:14:0x004c, B:16:0x0056, B:19:0x005d, B:22:0x0062, B:24:0x007c, B:26:0x0082, B:29:0x0086, B:37:0x0039), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056 A[Catch: Exception -> 0x002c, TryCatch #0 {Exception -> 0x002c, blocks: (B:11:0x0028, B:12:0x0048, B:14:0x004c, B:16:0x0056, B:19:0x005d, B:22:0x0062, B:24:0x007c, B:26:0x0082, B:29:0x0086, B:37:0x0039), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m1739b(C0848A c0848a, AbstractC1379c abstractC1379c) {
        C0856h c0856h;
        int i;
        byte[] bArr;
        C0470c c0470c;
        c0848a.getClass();
        if (abstractC1379c instanceof C0856h) {
            c0856h = (C0856h) abstractC1379c;
            int i3 = c0856h.f2795e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0856h.f2795e = i3 - Integer.MIN_VALUE;
                Object obj = c0856h.f2793c;
                Object obj2 = EnumC1187a.f4024b;
                i = c0856h.f2795e;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    C0752e c0752e = JarvisAccessibilityService.f4595v;
                    c0856h.f2792b = c0848a;
                    c0856h.f2795e = 1;
                    obj = c0752e.m1630d(75, c0856h);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0848a = c0856h.f2792b;
                    AbstractC0730a.m1569P(obj);
                }
                bArr = (byte[]) obj;
                if (bArr == null) {
                    bArr = c0848a.f2736b.m1762a(70);
                }
                if (bArr != null) {
                    JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                    JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
                    if (jarvisConversationService2 != null && (c0470c = jarvisConversationService2.f4683i) != null && ((Boolean) ((C2269v) ((InterfaceC2261n) C0852d.f2749s.m1631p().f2758h.f5726c)).m4750f()).booleanValue() && c0470c.m1047d() && bArr.length != 0) {
                        c0470c.m1050g(bArr);
                    }
                }
                return C0914j.f3069a;
            }
        }
        c0856h = new C0856h(c0848a, abstractC1379c);
        Object obj3 = c0856h.f2793c;
        Object obj22 = EnumC1187a.f4024b;
        i = c0856h.f2795e;
        if (i != 0) {
        }
        bArr = (byte[]) obj3;
        if (bArr == null) {
        }
        if (bArr != null) {
        }
        return C0914j.f3069a;
    }

    /* renamed from: i */
    public static final boolean m1746i(C0848A c0848a, C0854f c0854f) {
        c0848a.getClass();
        String m1775f = c0854f.m1775f();
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", m1775f, locale, "toLowerCase(...)");
        String lowerCase = c0854f.f2779e.toLowerCase(locale);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        String lowerCase2 = c0854f.f2777c.toLowerCase(locale);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
        return AbstractC2049j.m4276G0(lowerCase2, "more options", false) || AbstractC2049j.m4276G0(lowerCase2, "customize and control", false) || AbstractC2049j.m4276G0(m244q, "more options", false) || AbstractC2049j.m4276G0(lowerCase, "menu_button", false) || AbstractC2049j.m4276G0(lowerCase, "more_menu", false) || AbstractC2049j.m4276G0(lowerCase, "overflow", false);
    }

    /* renamed from: j */
    public static final boolean m1747j(C0848A c0848a, JarvisAccessibilityService jarvisAccessibilityService) {
        String str;
        c0848a.getClass();
        AccessibilityNodeInfo m3034D = jarvisAccessibilityService.m3034D();
        if (m3034D == null && (m3034D = jarvisAccessibilityService.m3034D()) == null) {
            return false;
        }
        CharSequence packageName = m3034D.getPackageName();
        if (packageName == null || (str = packageName.toString()) == null) {
            str = GeminiConstants.RELEASE_API_KEY;
        }
        if (AbstractC2049j.m4276G0(str, "chrome", true) || AbstractC2049j.m4276G0(str, "browser", true)) {
            return C0752e.m1627y(c0848a.f2735a.m1628B(m3034D));
        }
        return false;
    }

    /* renamed from: k */
    public static final boolean m1748k(C0848A c0848a, String str, String str2) {
        c0848a.getClass();
        if (str2 == null) {
            str2 = GeminiConstants.RELEASE_API_KEY;
        }
        String m4318b = AbstractC2059a.m4318b(str, " ", str2);
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", m4318b, locale, "toLowerCase(...)");
        return AbstractC2049j.m4276G0(m244q, "clear search", false) || AbstractC2049j.m4276G0(m244q, "clear query", false) || AbstractC2049j.m4276G0(m244q, "clear text", false) || AbstractC2049j.m4276G0(m244q, "clear input", false);
    }

    /* renamed from: l */
    public static final boolean m1749l(C0848A c0848a, String str, String str2) {
        c0848a.getClass();
        if (str2 == null) {
            str2 = GeminiConstants.RELEASE_API_KEY;
        }
        String m4318b = AbstractC2059a.m4318b(str, " ", str2);
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", m4318b, locale, "toLowerCase(...)");
        return AbstractC2049j.m4276G0(m244q, "pay", false) || AbstractC2049j.m4276G0(m244q, "payment", false) || AbstractC2049j.m4276G0(m244q, "delete all", false) || AbstractC2049j.m4276G0(m244q, "factory reset", false) || AbstractC2049j.m4276G0(m244q, "format", false) || AbstractC2049j.m4276G0(m244q, "purchase", false) || AbstractC2049j.m4276G0(m244q, "transfer money", false) || AbstractC2049j.m4276G0(m244q, "send money", false);
    }

    /* renamed from: m */
    public static final boolean m1750m(C0848A c0848a, String str) {
        c0848a.getClass();
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", str, locale, "toLowerCase(...)");
        return AbstractC2049j.m4276G0(m244q, "switch", false) || AbstractC2049j.m4276G0(m244q, "toggle", false) || AbstractC2049j.m4276G0(m244q, "enable", false) || AbstractC2049j.m4276G0(m244q, "disable", false) || AbstractC2049j.m4276G0(m244q, "turn on", false) || AbstractC2049j.m4276G0(m244q, "turn off", false);
    }

    /* renamed from: n */
    public static final Object m1751n(C0848A c0848a, String str, InterfaceC1517a interfaceC1517a, AbstractC1384h abstractC1384h) {
        c0848a.getClass();
        return C0057n.f227a.m181e(str, new C0867s(interfaceC1517a, null), abstractC1384h);
    }

    /* renamed from: r */
    public static Object m1755r(C0848A c0848a, String str, String str2, C0871w c0871w) {
        c0848a.getClass();
        return AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0861m(str2, c0848a, str, null, null, null, false, false, null, false, null), c0871w);
    }

    /* renamed from: u */
    public static void m1756u(JarvisAccessibilityService jarvisAccessibilityService, String str) {
        CharSequence packageName;
        AccessibilityNodeInfo m3034D = jarvisAccessibilityService.m3034D();
        C0057n.f227a.m184k(AbstractC0407d.m881m(m3034D), (m3034D == null || (packageName = m3034D.getPackageName()) == null) ? null : packageName.toString(), str);
    }

    /* renamed from: s */
    public final Object m1757s(String str, C0279A c0279a) {
        return AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0862n(this, null, str), c0279a);
    }

    /* renamed from: t */
    public final Object m1758t(AbstractC1379c abstractC1379c) {
        return AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0866r(this, null), abstractC1379c);
    }

    /* renamed from: v */
    public final Object m1759v(String str, C0279A c0279a) {
        return AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0871w(this, null, str), c0279a);
    }

    /* renamed from: w */
    public final Object m1760w(C0059p c0059p, String str, long j, AbstractC1384h abstractC1384h) {
        return AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0874z(j, this, str, c0059p, null), abstractC1384h);
    }
}
