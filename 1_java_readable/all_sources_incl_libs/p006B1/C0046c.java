package p006B1;

import android.graphics.Rect;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.data.model.GeminiConstants;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p163s2.AbstractC2049j;
import p167t2.AbstractC2168v;

/* renamed from: B1.c */
/* loaded from: classes.dex */
public final class C0046c {

    /* renamed from: a */
    public static final C0046c f136a = new C0046c();

    /* JADX WARN: Removed duplicated region for block: B:12:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0086 -> B:10:0x008c). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m164a(JarvisAccessibilityService jarvisAccessibilityService, Rect rect, String str, int i, AbstractC1379c abstractC1379c) {
        C0045b c0045b;
        int i3;
        String str2;
        C0045b c0045b2;
        int i4;
        JarvisAccessibilityService jarvisAccessibilityService2;
        Rect rect2;
        int i5;
        String str3;
        if (abstractC1379c instanceof C0045b) {
            c0045b = (C0045b) abstractC1379c;
            int i6 = c0045b.f135i;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c0045b.f135i = i6 - Integer.MIN_VALUE;
                Object obj = c0045b.f133g;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i3 = c0045b.f135i;
                if (i3 != 0) {
                    AbstractC0730a.m1569P(obj);
                    String obj2 = AbstractC2049j.m4303h1(str).toString();
                    if (obj2.length() == 0) {
                        return new C0066w(true, "Empty text to type", false, false, 28);
                    }
                    if (i >= 0) {
                        str2 = obj2;
                        c0045b2 = c0045b;
                        i4 = 0;
                        jarvisAccessibilityService2 = jarvisAccessibilityService;
                        rect2 = rect;
                        i5 = i;
                        c0045b2.f128b = jarvisAccessibilityService2;
                        c0045b2.f129c = rect2;
                        c0045b2.f130d = str2;
                        c0045b2.f131e = i5;
                        c0045b2.f132f = i4;
                        c0045b2.f135i = 1;
                        if (AbstractC2168v.m4504g(80L, c0045b2) != enumC1187a) {
                        }
                    }
                    return new C0066w(false, "Text mismatch: the target input value did not match the requested text", false, true, 8);
                }
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i7 = c0045b.f132f;
                int i8 = c0045b.f131e;
                String str4 = c0045b.f130d;
                Rect rect3 = c0045b.f129c;
                JarvisAccessibilityService jarvisAccessibilityService3 = c0045b.f128b;
                AbstractC0730a.m1569P(obj);
                jarvisAccessibilityService2 = jarvisAccessibilityService3;
                C0045b c0045b3 = c0045b;
                rect2 = rect3;
                str2 = str4;
                AccessibilityNodeInfo m3034D = jarvisAccessibilityService2.m3034D();
                if (m3034D == null) {
                    m3034D = jarvisAccessibilityService2.m3034D();
                }
                if (m3034D != null) {
                    AccessibilityNodeInfo m3030w = (rect2 == null || rect2.width() <= 0) ? null : JarvisAccessibilityService.m3030w(m3034D, rect2);
                    if (m3030w == null && rect2 == null && (m3030w = m3034D.findFocus(1)) == null) {
                        m3030w = JarvisAccessibilityService.m3032y(m3034D);
                    }
                    if (m3030w != null && m3030w.isVisibleToUser() && m3030w.isEditable()) {
                        CharSequence text = m3030w.getText();
                        if (text == null || (str3 = text.toString()) == null) {
                            str3 = GeminiConstants.RELEASE_API_KEY;
                        }
                        Log.d("ActionVerifier", "Verify typing: target length=" + str3.length() + ", expected length=" + str2.length());
                        C0044a c0044a = new C0044a(0);
                        if (AbstractC1547i.m3501a(c0044a.invoke(str3), c0044a.invoke(str2))) {
                            return new C0066w(true, "Text verified in target field", true, false, 16);
                        }
                    }
                } else if (i7 >= i8) {
                    return new C0066w(false, "No active root node found to verify typed text", false, false, 28);
                }
                if (i7 != i8) {
                    C0045b c0045b4 = c0045b3;
                    i4 = i7 + 1;
                    i5 = i8;
                    c0045b2 = c0045b4;
                    c0045b2.f128b = jarvisAccessibilityService2;
                    c0045b2.f129c = rect2;
                    c0045b2.f130d = str2;
                    c0045b2.f131e = i5;
                    c0045b2.f132f = i4;
                    c0045b2.f135i = 1;
                    if (AbstractC2168v.m4504g(80L, c0045b2) != enumC1187a) {
                        return enumC1187a;
                    }
                    C0045b c0045b5 = c0045b2;
                    i8 = i5;
                    i7 = i4;
                    c0045b3 = c0045b5;
                    AccessibilityNodeInfo m3034D2 = jarvisAccessibilityService2.m3034D();
                    if (m3034D2 == null) {
                    }
                    if (m3034D2 != null) {
                    }
                    if (i7 != i8) {
                    }
                }
                return new C0066w(false, "Text mismatch: the target input value did not match the requested text", false, true, 8);
            }
        }
        c0045b = new C0045b(this, abstractC1379c);
        Object obj3 = c0045b.f133g;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i3 = c0045b.f135i;
        if (i3 != 0) {
        }
    }
}
