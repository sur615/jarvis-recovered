package p097b0;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;
import p040K2.AbstractC0415l;
import p089Z.C0952j;

/* renamed from: b0.g */
/* loaded from: classes.dex */
public final class C1138g extends AbstractC0415l {

    /* renamed from: c */
    public final C1137f f3933c;

    public C1138g(TextView textView) {
        this.f3933c = new C1137f(textView);
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: B0 */
    public final void mo995B0(boolean z2) {
        if (C0952j.f3141k != null) {
            this.f3933c.mo995B0(z2);
        }
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: D0 */
    public final void mo996D0(boolean z2) {
        boolean z3 = C0952j.f3141k != null;
        C1137f c1137f = this.f3933c;
        if (z3) {
            c1137f.mo996D0(z2);
        } else {
            c1137f.f3932e = z2;
        }
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: J0 */
    public final TransformationMethod mo997J0(TransformationMethod transformationMethod) {
        return !(C0952j.f3141k != null) ? transformationMethod : this.f3933c.mo997J0(transformationMethod);
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: e0 */
    public final InputFilter[] mo1002e0(InputFilter[] inputFilterArr) {
        return !(C0952j.f3141k != null) ? inputFilterArr : this.f3933c.mo1002e0(inputFilterArr);
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: l0 */
    public final boolean mo1004l0() {
        return this.f3933c.f3932e;
    }
}
