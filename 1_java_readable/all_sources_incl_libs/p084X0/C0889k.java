package p084X0;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: X0.k */
/* loaded from: classes.dex */
public final class C0889k {

    /* renamed from: a */
    public final /* synthetic */ C0892n f2962a;

    public C0889k(C0892n c0892n) {
        this.f2962a = c0892n;
    }

    /* renamed from: a */
    public final void m1805a(TextInputLayout textInputLayout) {
        C0892n c0892n = this.f2962a;
        if (c0892n.f2987t == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = c0892n.f2987t;
        C0888j c0888j = c0892n.f2990w;
        if (editText != null) {
            editText.removeTextChangedListener(c0888j);
            if (c0892n.f2987t.getOnFocusChangeListener() == c0892n.m1810b().mo1787e()) {
                c0892n.f2987t.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        c0892n.f2987t = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(c0888j);
        }
        c0892n.m1810b().mo1790m(c0892n.f2987t);
        c0892n.m1818j(c0892n.m1810b());
    }
}
