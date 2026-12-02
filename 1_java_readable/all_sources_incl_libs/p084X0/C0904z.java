package p084X0;

import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import com.jarvis.assistant.data.model.GeminiConstants;
import p055P.C0533b;
import p059Q.C0619i;
import p141n.C1810Z;

/* renamed from: X0.z */
/* loaded from: classes.dex */
public final class C0904z extends C0533b {

    /* renamed from: d */
    public final TextInputLayout f3058d;

    public C0904z(TextInputLayout textInputLayout) {
        this.f3058d = textInputLayout;
    }

    @Override // p055P.C0533b
    /* renamed from: d */
    public final void mo429d(View view, C0619i c0619i) {
        View.AccessibilityDelegate accessibilityDelegate = this.f1933a;
        AccessibilityNodeInfo accessibilityNodeInfo = c0619i.f2147a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        TextInputLayout textInputLayout = this.f3058d;
        EditText editText = textInputLayout.getEditText();
        Editable text = editText != null ? editText.getText() : null;
        CharSequence hint = textInputLayout.getHint();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean isEmpty = TextUtils.isEmpty(text);
        boolean isEmpty2 = TextUtils.isEmpty(hint);
        boolean z2 = textInputLayout.f4393v0;
        boolean isEmpty3 = TextUtils.isEmpty(error);
        boolean z3 = (isEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
        String charSequence = !isEmpty2 ? hint.toString() : GeminiConstants.RELEASE_API_KEY;
        C0901w c0901w = textInputLayout.f4354c;
        C1810Z c1810z = c0901w.f3046c;
        if (c1810z.getVisibility() == 0) {
            accessibilityNodeInfo.setLabelFor(c1810z);
            accessibilityNodeInfo.setTraversalAfter(c1810z);
        } else {
            accessibilityNodeInfo.setTraversalAfter(c0901w.f3048e);
        }
        if (!isEmpty) {
            accessibilityNodeInfo.setText(text);
        } else if (!TextUtils.isEmpty(charSequence)) {
            accessibilityNodeInfo.setText(charSequence);
            if (!z2 && placeholderText != null) {
                accessibilityNodeInfo.setText(charSequence + ", " + ((Object) placeholderText));
            }
        } else if (placeholderText != null) {
            accessibilityNodeInfo.setText(placeholderText);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            accessibilityNodeInfo.setHintText(charSequence);
            accessibilityNodeInfo.setShowingHintText(isEmpty);
        }
        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
        if (z3) {
            if (isEmpty3) {
                error = counterOverflowDescription;
            }
            accessibilityNodeInfo.setError(error);
        }
        C1810Z c1810z2 = textInputLayout.f4370k.f3027y;
        if (c1810z2 != null) {
            accessibilityNodeInfo.setLabelFor(c1810z2);
        }
        textInputLayout.f4356d.m1810b().mo1801n(c0619i);
    }

    @Override // p055P.C0533b
    /* renamed from: e */
    public final void mo1248e(View view, AccessibilityEvent accessibilityEvent) {
        super.mo1248e(view, accessibilityEvent);
        this.f3058d.f4356d.m1810b().mo1802o(accessibilityEvent);
    }
}
