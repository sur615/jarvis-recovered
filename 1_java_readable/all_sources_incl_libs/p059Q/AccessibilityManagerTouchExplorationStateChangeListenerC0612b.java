package p059Q;

import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import java.util.WeakHashMap;
import p055P.AbstractC0521P;
import p061Q1.C0654b;
import p084X0.C0887i;
import p092a.AbstractC0979a;

/* renamed from: Q.b */
/* loaded from: classes.dex */
public final class AccessibilityManagerTouchExplorationStateChangeListenerC0612b implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a */
    public final C0654b f2134a;

    public AccessibilityManagerTouchExplorationStateChangeListenerC0612b(C0654b c0654b) {
        this.f2134a = c0654b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AccessibilityManagerTouchExplorationStateChangeListenerC0612b) {
            return this.f2134a.equals(((AccessibilityManagerTouchExplorationStateChangeListenerC0612b) obj).f2134a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2134a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z2) {
        C0887i c0887i = (C0887i) this.f2134a.f2225b;
        AutoCompleteTextView autoCompleteTextView = c0887i.f2950h;
        if (autoCompleteTextView == null || AbstractC0979a.m2019B(autoCompleteTextView)) {
            return;
        }
        int i = z2 ? 2 : 1;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        c0887i.f2994d.setImportantForAccessibility(i);
    }
}
