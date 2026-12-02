package p082W1;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.data.model.GeminiConstants;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1558t;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1528l;
import p163s2.AbstractC2049j;

/* renamed from: W1.p */
/* loaded from: classes.dex */
public final class C0864p extends AbstractC1384h implements InterfaceC1528l {

    /* renamed from: b */
    public final /* synthetic */ JarvisAccessibilityService f2840b;

    /* renamed from: c */
    public final /* synthetic */ String f2841c;

    /* renamed from: d */
    public final /* synthetic */ C1558t f2842d;

    /* renamed from: e */
    public final /* synthetic */ boolean f2843e;

    /* renamed from: f */
    public final /* synthetic */ boolean f2844f;

    /* renamed from: g */
    public final /* synthetic */ boolean f2845g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0864p(JarvisAccessibilityService jarvisAccessibilityService, String str, C1558t c1558t, boolean z2, boolean z3, boolean z4, InterfaceC1170d interfaceC1170d) {
        super(1, interfaceC1170d);
        this.f2840b = jarvisAccessibilityService;
        this.f2841c = str;
        this.f2842d = c1558t;
        this.f2843e = z2;
        this.f2844f = z3;
        this.f2845g = z4;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(InterfaceC1170d interfaceC1170d) {
        return new C0864p(this.f2840b, this.f2841c, this.f2842d, this.f2843e, this.f2844f, this.f2845g, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(Object obj) {
        return ((C0864p) create((InterfaceC1170d) obj)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0168, code lost:
    
        if (p163s2.AbstractC2049j.m4286Q0(r0) == false) goto L86;
     */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        boolean z2;
        boolean z3;
        CharSequence text;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        JarvisAccessibilityService jarvisAccessibilityService = this.f2840b;
        String str2 = this.f2841c;
        Rect rect = (Rect) this.f2842d.f5536b;
        boolean z4 = false;
        boolean z5 = (!this.f2843e || this.f2844f || this.f2845g) ? false : true;
        jarvisAccessibilityService.getClass();
        AbstractC1547i.m3505e("textToType", str2);
        jarvisAccessibilityService.f4619u = false;
        if (AbstractC2049j.m4286Q0(str2)) {
            Log.w("JarvisAccessibility", "smartTypeText refused blank input");
        } else {
            Log.i("JarvisAccessibility", "smartTypeText starting (length=" + str2.length() + ", targeted=" + (rect != null) + ", submit=" + z5 + ")");
            if (rect != null && rect.width() > 0 && rect.height() > 0) {
                if (jarvisAccessibilityService.m3039M(rect)) {
                    Thread.sleep(100L);
                }
            }
            AccessibilityNodeInfo m3034D = jarvisAccessibilityService.m3034D();
            if (m3034D != null || (m3034D = jarvisAccessibilityService.m3034D()) != null) {
                CharSequence packageName = m3034D.getPackageName();
                if (packageName == null || (str = packageName.toString()) == null) {
                    str = GeminiConstants.RELEASE_API_KEY;
                }
                if (!AbstractC2049j.m4276G0(str, "chrome", true)) {
                    AbstractC2049j.m4276G0(str, "browser", true);
                }
                AccessibilityNodeInfo m3019W = JarvisAccessibilityService.m3019W(rect, jarvisAccessibilityService, m3034D);
                if (m3019W != null && JarvisAccessibilityService.m3015H(m3019W)) {
                    Log.w("JarvisAccessibility", "smartTypeText refused browser URL/address bar");
                } else if (m3019W == null) {
                    Log.w("JarvisAccessibility", "smartTypeText found no verified editable target; no text was entered");
                } else {
                    if (JarvisAccessibilityService.m3020X(m3019W, str2)) {
                        jarvisAccessibilityService.f4619u = true;
                        Log.i("JarvisAccessibility", "smartTypeText skipped duplicate request: the exact text is already present");
                    } else {
                        try {
                            Bundle bundle = new Bundle();
                            bundle.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", str2);
                            z2 = m3019W.performAction(2097152, bundle);
                        } catch (Exception e) {
                            Log.w("JarvisAccessibility", "ACTION_SET_TEXT failed: " + e.getMessage());
                            z2 = false;
                        }
                        if (z2) {
                            Thread.sleep(180L);
                            jarvisAccessibilityService.f4619u = JarvisAccessibilityService.m3020X(JarvisAccessibilityService.m3018V(jarvisAccessibilityService, rect), str2);
                            if (!jarvisAccessibilityService.f4619u) {
                                Log.w("JarvisAccessibility", "Text set was not read back exactly; refusing append-style fallback");
                            }
                        } else {
                            AccessibilityNodeInfo m3018V = JarvisAccessibilityService.m3018V(jarvisAccessibilityService, rect);
                            if (m3018V != null) {
                                m3019W = m3018V;
                            }
                            CharSequence text2 = m3019W.getText();
                            String obj2 = text2 != null ? text2.toString() : null;
                            if (obj2 == null) {
                                obj2 = GeminiConstants.RELEASE_API_KEY;
                            }
                            if (!AbstractC2049j.m4286Q0(obj2)) {
                                try {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", GeminiConstants.RELEASE_API_KEY);
                                    z3 = m3019W.performAction(2097152, bundle2);
                                } catch (Exception unused) {
                                    z3 = false;
                                }
                                Thread.sleep(120L);
                                m3019W = JarvisAccessibilityService.m3018V(jarvisAccessibilityService, rect);
                                if (z3) {
                                    String obj3 = (m3019W == null || (text = m3019W.getText()) == null) ? null : text.toString();
                                    if (obj3 != null) {
                                    }
                                }
                                Log.w("JarvisAccessibility", "Existing input could not be safely cleared; refusing to append text");
                            }
                            Object systemService = jarvisAccessibilityService.getSystemService("clipboard");
                            ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                            if (clipboardManager != null) {
                                try {
                                    clipboardManager.setPrimaryClip(ClipData.newPlainText("JarvisInput", str2));
                                } catch (Exception e3) {
                                    Log.w("JarvisAccessibility", "Safe paste failed: " + e3.getMessage());
                                }
                            }
                            AccessibilityNodeInfo m3018V2 = JarvisAccessibilityService.m3018V(jarvisAccessibilityService, rect);
                            if (m3018V2 != null) {
                                m3019W = m3018V2;
                            } else if (m3019W == null) {
                            }
                            if (!JarvisAccessibilityService.m3015H(m3019W)) {
                                if (!m3019W.performAction(32768) && !m3019W.performAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_PASTE.getId())) {
                                    Log.w("JarvisAccessibility", "Safe paste unavailable; no second typing strategy was attempted");
                                }
                                Thread.sleep(180L);
                                jarvisAccessibilityService.f4619u = JarvisAccessibilityService.m3020X(JarvisAccessibilityService.m3018V(jarvisAccessibilityService, rect), str2);
                                if (!jarvisAccessibilityService.f4619u) {
                                    Log.w("JarvisAccessibility", "Pasted text could not be verified exactly; refusing to retry and duplicate it");
                                }
                            }
                        }
                    }
                    if (z5) {
                        Log.i("JarvisAccessibility", "Submit requested after typing; waiting for an explicit grounded submit action");
                    }
                    z4 = jarvisAccessibilityService.f4619u;
                }
            }
        }
        return Boolean.valueOf(z4);
    }
}
