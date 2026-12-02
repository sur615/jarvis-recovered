package p059Q;

import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: Q.e */
/* loaded from: classes.dex */
public abstract class AbstractC0615e {
    /* renamed from: a */
    public static Object m1400a(int i, float f3, float f4, float f5) {
        return new AccessibilityNodeInfo.RangeInfo(i, f3, f4, f5);
    }

    /* renamed from: b */
    public static CharSequence m1401b(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    /* renamed from: c */
    public static void m1402c(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }
}
