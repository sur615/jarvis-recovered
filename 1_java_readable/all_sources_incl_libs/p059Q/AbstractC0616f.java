package p059Q;

import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: Q.f */
/* loaded from: classes.dex */
public abstract class AbstractC0616f {
    /* renamed from: a */
    public static C0618h m1403a(boolean z2, int i, int i3, int i4, int i5, boolean z3, String str, String str2) {
        new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z2).setColumnIndex(i).setRowIndex(i3).setColumnSpan(i4).setRowSpan(i5).setSelected(z3).setRowTitle(str).setColumnTitle(str2).build();
        return new C0618h();
    }

    /* renamed from: b */
    public static C0619i m1404b(AccessibilityNodeInfo accessibilityNodeInfo, int i, int i3) {
        AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i, i3);
        if (child != null) {
            return new C0619i(child, 0);
        }
        return null;
    }

    /* renamed from: c */
    public static String m1405c(Object obj) {
        return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnTitle();
    }

    /* renamed from: d */
    public static String m1406d(Object obj) {
        return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowTitle();
    }

    /* renamed from: e */
    public static AccessibilityNodeInfo.ExtraRenderingInfo m1407e(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getExtraRenderingInfo();
    }

    /* renamed from: f */
    public static C0619i m1408f(AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent(i);
        if (parent != null) {
            return new C0619i(parent, 0);
        }
        return null;
    }

    /* renamed from: g */
    public static String m1409g(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    /* renamed from: h */
    public static boolean m1410h(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    /* renamed from: i */
    public static void m1411i(AccessibilityNodeInfo accessibilityNodeInfo, boolean z2) {
        accessibilityNodeInfo.setTextSelectable(z2);
    }

    /* renamed from: j */
    public static void m1412j(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        accessibilityNodeInfo.setUniqueId(str);
    }
}
