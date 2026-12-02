package p082W1;

import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.List;
import p010C1.AbstractC0087a;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p085X1.C0914j;
import p088Y1.C0938r;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p163s2.AbstractC2049j;
import p164t.AbstractC2059a;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: W1.r */
/* loaded from: classes.dex */
public final class C0866r extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public Object f2862b;

    /* renamed from: c */
    public Object f2863c;

    /* renamed from: d */
    public int f2864d;

    /* renamed from: e */
    public int f2865e;

    /* renamed from: f */
    public final /* synthetic */ C0848A f2866f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0866r(C0848A c0848a, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2866f = c0848a;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0866r(this.f2866f, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0866r) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00bf  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:23:0x0089). Please report as a decompilation issue!!! */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List<C0854f> m1628B;
        JarvisAccessibilityService jarvisAccessibilityService;
        AccessibilityNodeInfo accessibilityNodeInfo;
        int i;
        C0848A c0848a;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        List list;
        String str;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i3 = this.f2865e;
        C0938r c0938r = C0938r.f3124b;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.f2863c;
                accessibilityNodeInfo2 = (AccessibilityNodeInfo) this.f2862b;
                AbstractC0730a.m1569P(obj);
                C0752e c0752e = JarvisAccessibilityService.f4595v;
                String m1622s = C0752e.m1622s();
                String m241n = m1622s == null ? AbstractC0087a.m241n("\n[SYSTEM NOTICE: Detected incoming SMS/Notification OTP: '", m1622s, "' (available for auto-entry)]") : GeminiConstants.RELEASE_API_KEY;
                if (C0852d.m1761b(this.f2866f.f2736b)) {
                    C0752e c0752e2 = this.f2866f.f2735a;
                    str = C0752e.m1626x(list) ? "[Google Flow detected. Current labeled controls can be used from accessibility. Screen coordinates require a fresh Screen Share frame; if the requested control has no accessible label, explain that limitation once.]\n" : "[Current accessibility labels are available. Use a unique labeled target for actions; image-only and unlabeled controls are unavailable.]\n";
                } else {
                    str = "[Screen share active: a recent visual frame is being streamed.]\n";
                }
                C0752e c0752e3 = this.f2866f.f2735a;
                String m4318b = AbstractC2059a.m4318b(str, C0752e.m1620o(accessibilityNodeInfo2, list), m241n);
                Log.i("VisualTaskOrchestrator", "Screen inspection generated:\n" + m4318b);
                return m4318b;
            }
            i = this.f2864d;
            JarvisAccessibilityService jarvisAccessibilityService2 = (JarvisAccessibilityService) this.f2862b;
            AbstractC0730a.m1569P(obj);
            jarvisAccessibilityService = jarvisAccessibilityService2;
            accessibilityNodeInfo = jarvisAccessibilityService.m3034D();
            m1628B = accessibilityNodeInfo == null ? this.f2866f.f2735a.m1628B(accessibilityNodeInfo) : c0938r;
            i++;
            if (i < 4) {
                if (!m1628B.isEmpty()) {
                    for (C0854f c0854f : m1628B) {
                        if (!AbstractC2049j.m4286Q0(c0854f.f2776b) || !AbstractC2049j.m4286Q0(c0854f.f2777c)) {
                            break;
                        }
                    }
                }
                this.f2862b = jarvisAccessibilityService;
                this.f2864d = i;
                this.f2865e = 1;
                if (AbstractC2168v.m4504g(250L, this) == enumC1187a) {
                    return enumC1187a;
                }
                accessibilityNodeInfo = jarvisAccessibilityService.m3034D();
                if (accessibilityNodeInfo == null) {
                }
                i++;
                if (i < 4) {
                }
            }
            if (accessibilityNodeInfo != null && m1628B.isEmpty()) {
                return "Screen context unavailable: Screen is blank or inaccessible.";
            }
            c0848a = this.f2866f;
            this.f2862b = accessibilityNodeInfo;
            this.f2863c = m1628B;
            this.f2865e = 2;
            if (C0848A.m1739b(c0848a, this) != enumC1187a) {
                return enumC1187a;
            }
            accessibilityNodeInfo2 = accessibilityNodeInfo;
            list = m1628B;
            C0752e c0752e4 = JarvisAccessibilityService.f4595v;
            String m1622s2 = C0752e.m1622s();
            if (m1622s2 == null) {
            }
            if (C0852d.m1761b(this.f2866f.f2736b)) {
            }
            C0752e c0752e32 = this.f2866f.f2735a;
            String m4318b2 = AbstractC2059a.m4318b(str, C0752e.m1620o(accessibilityNodeInfo2, list), m241n);
            Log.i("VisualTaskOrchestrator", "Screen inspection generated:\n" + m4318b2);
            return m4318b2;
        }
        AbstractC0730a.m1569P(obj);
        C0752e c0752e5 = JarvisAccessibilityService.f4595v;
        JarvisAccessibilityService jarvisAccessibilityService3 = JarvisAccessibilityService.f4598y;
        if (jarvisAccessibilityService3 == null) {
            return "Screen context unavailable: Accessibility Service is not active.";
        }
        AccessibilityNodeInfo m3034D = jarvisAccessibilityService3.m3034D();
        m1628B = m3034D != null ? this.f2866f.f2735a.m1628B(m3034D) : c0938r;
        jarvisAccessibilityService = jarvisAccessibilityService3;
        accessibilityNodeInfo = m3034D;
        i = 0;
        if (i < 4) {
        }
        if (accessibilityNodeInfo != null) {
        }
        c0848a = this.f2866f;
        this.f2862b = accessibilityNodeInfo;
        this.f2863c = m1628B;
        this.f2865e = 2;
        if (C0848A.m1739b(c0848a, this) != enumC1187a) {
        }
    }
}
