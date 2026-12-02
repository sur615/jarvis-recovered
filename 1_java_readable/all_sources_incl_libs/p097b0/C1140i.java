package p097b0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import p089Z.C0952j;

/* renamed from: b0.i */
/* loaded from: classes.dex */
public final class C1140i implements TextWatcher {

    /* renamed from: b */
    public final EditText f3936b;

    /* renamed from: c */
    public C1139h f3937c;

    /* renamed from: d */
    public boolean f3938d = true;

    public C1140i(EditText editText) {
        this.f3936b = editText;
    }

    /* renamed from: a */
    public static void m2488a(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C0952j m1965a = C0952j.m1965a();
            if (editableText == null) {
                length = 0;
            } else {
                m1965a.getClass();
                length = editableText.length();
            }
            m1965a.m1969e(editableText, 0, length);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i3, int i4) {
        EditText editText = this.f3936b;
        if (editText.isInEditMode() || !this.f3938d || C0952j.f3141k == null || i3 > i4 || !(charSequence instanceof Spannable)) {
            return;
        }
        int m1966b = C0952j.m1965a().m1966b();
        if (m1966b != 0) {
            if (m1966b == 1) {
                C0952j.m1965a().m1969e((Spannable) charSequence, i, i4 + i);
                return;
            } else if (m1966b != 3) {
                return;
            }
        }
        C0952j m1965a = C0952j.m1965a();
        if (this.f3937c == null) {
            this.f3937c = new C1139h(editText);
        }
        m1965a.m1970f(this.f3937c);
    }
}
