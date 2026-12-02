package p059Q;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;
import p004B.C0031a;

/* renamed from: Q.j */
/* loaded from: classes.dex */
public final class C0620j extends AccessibilityNodeProvider {

    /* renamed from: a */
    public final C0031a f2149a;

    public C0620j(C0031a c0031a) {
        this.f2149a = c0031a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        this.f2149a.getClass();
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        C0619i mo99n = this.f2149a.mo99n(i);
        if (mo99n == null) {
            return null;
        }
        return mo99n.f2147a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String str, int i) {
        this.f2149a.getClass();
        return null;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i) {
        C0619i mo100o = this.f2149a.mo100o(i);
        if (mo100o == null) {
            return null;
        }
        return mo100o.f2147a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i, int i3, Bundle bundle) {
        return this.f2149a.mo107v(i, i3, bundle);
    }
}
