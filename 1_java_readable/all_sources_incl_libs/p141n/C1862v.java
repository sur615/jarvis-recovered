package p141n;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import p004B.C0031a;
import p040K2.AbstractC0415l;
import p116g.AbstractC1399a;

/* renamed from: n.v */
/* loaded from: classes.dex */
public final class C1862v {

    /* renamed from: a */
    public final TextView f6448a;

    /* renamed from: b */
    public final C0031a f6449b;

    public C1862v(TextView textView) {
        this.f6448a = textView;
        this.f6449b = new C0031a(textView);
    }

    /* renamed from: a */
    public final InputFilter[] m4119a(InputFilter[] inputFilterArr) {
        return ((AbstractC0415l) this.f6449b.f95c).mo1002e0(inputFilterArr);
    }

    /* renamed from: b */
    public final void m4120b(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = this.f6448a.getContext().obtainStyledAttributes(attributeSet, AbstractC1399a.f5111i, i, 0);
        try {
            boolean z2 = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            m4122d(z2);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: c */
    public final void m4121c(boolean z2) {
        ((AbstractC0415l) this.f6449b.f95c).mo995B0(z2);
    }

    /* renamed from: d */
    public final void m4122d(boolean z2) {
        ((AbstractC0415l) this.f6449b.f95c).mo996D0(z2);
    }
}
