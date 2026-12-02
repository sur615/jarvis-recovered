package p097b0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import p089Z.AbstractC0950h;
import p089Z.C0952j;

/* renamed from: b0.c */
/* loaded from: classes.dex */
public final class C1134c extends AbstractC0950h {

    /* renamed from: a */
    public final WeakReference f3924a;

    /* renamed from: b */
    public final WeakReference f3925b;

    public C1134c(TextView textView, C1135d c1135d) {
        this.f3924a = new WeakReference(textView);
        this.f3925b = new WeakReference(c1135d);
    }

    @Override // p089Z.AbstractC0950h
    /* renamed from: b */
    public final void mo1964b() {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.f3924a.get();
        InputFilter inputFilter = (InputFilter) this.f3925b.get();
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    C0952j m1965a = C0952j.m1965a();
                    if (text == null) {
                        length = 0;
                    } else {
                        m1965a.getClass();
                        length = text.length();
                    }
                    CharSequence m1969e = m1965a.m1969e(text, 0, length);
                    if (text == m1969e) {
                        return;
                    }
                    int selectionStart = Selection.getSelectionStart(m1969e);
                    int selectionEnd = Selection.getSelectionEnd(m1969e);
                    textView.setText(m1969e);
                    if (m1969e instanceof Spannable) {
                        Spannable spannable = (Spannable) m1969e;
                        if (selectionStart >= 0 && selectionEnd >= 0) {
                            Selection.setSelection(spannable, selectionStart, selectionEnd);
                            return;
                        } else if (selectionStart >= 0) {
                            Selection.setSelection(spannable, selectionStart);
                            return;
                        } else {
                            if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionEnd);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }
    }
}
