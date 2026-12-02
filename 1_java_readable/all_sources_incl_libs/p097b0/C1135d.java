package p097b0;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import p089Z.C0952j;

/* renamed from: b0.d */
/* loaded from: classes.dex */
public final class C1135d implements InputFilter {

    /* renamed from: a */
    public final TextView f3926a;

    /* renamed from: b */
    public C1134c f3927b;

    public C1135d(TextView textView) {
        this.f3926a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i3, Spanned spanned, int i4, int i5) {
        TextView textView = this.f3926a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int m1966b = C0952j.m1965a().m1966b();
        if (m1966b != 0) {
            if (m1966b == 1) {
                if ((i5 == 0 && i4 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i != 0 || i3 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i, i3);
                }
                return C0952j.m1965a().m1969e(charSequence, 0, charSequence.length());
            }
            if (m1966b != 3) {
                return charSequence;
            }
        }
        C0952j m1965a = C0952j.m1965a();
        if (this.f3927b == null) {
            this.f3927b = new C1134c(textView, this);
        }
        m1965a.m1970f(this.f3927b);
        return charSequence;
    }
}
