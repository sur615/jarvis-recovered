package p084X0;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;

/* renamed from: X0.q */
/* loaded from: classes.dex */
public final class C0895q extends View.AccessibilityDelegate {

    /* renamed from: a */
    public final /* synthetic */ C0896r f3000a;

    public C0895q(C0896r c0896r) {
        this.f3000a = c0896r;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        EditText editText = this.f3000a.f3010h.getEditText();
        if (editText != null) {
            accessibilityNodeInfo.setLabeledBy(editText);
        }
    }
}
