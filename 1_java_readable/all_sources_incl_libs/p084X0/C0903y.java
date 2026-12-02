package p084X0;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import p055P.AbstractC0521P;

/* renamed from: X0.y */
/* loaded from: classes.dex */
public final class C0903y implements TextWatcher {

    /* renamed from: b */
    public int f3055b;

    /* renamed from: c */
    public final /* synthetic */ EditText f3056c;

    /* renamed from: d */
    public final /* synthetic */ TextInputLayout f3057d;

    public C0903y(TextInputLayout textInputLayout, EditText editText) {
        this.f3057d = textInputLayout;
        this.f3056c = editText;
        this.f3055b = editText.getLineCount();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        TextInputLayout textInputLayout = this.f3057d;
        textInputLayout.m2656u(!textInputLayout.f4328B0, false);
        if (textInputLayout.f4372l) {
            textInputLayout.m2649n(editable);
        }
        if (textInputLayout.f4388t) {
            textInputLayout.m2657v(editable);
        }
        EditText editText = this.f3056c;
        int lineCount = editText.getLineCount();
        int i = this.f3055b;
        if (lineCount != i) {
            if (lineCount < i) {
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                int minimumHeight = editText.getMinimumHeight();
                int i3 = textInputLayout.f4391u0;
                if (minimumHeight != i3) {
                    editText.setMinimumHeight(i3);
                }
            }
            this.f3055b = lineCount;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i3, int i4) {
    }
}
