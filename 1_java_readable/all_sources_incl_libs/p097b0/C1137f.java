package p097b0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import p040K2.AbstractC0415l;

/* renamed from: b0.f */
/* loaded from: classes.dex */
public final class C1137f extends AbstractC0415l {

    /* renamed from: c */
    public final TextView f3930c;

    /* renamed from: d */
    public final C1135d f3931d;

    /* renamed from: e */
    public boolean f3932e = true;

    public C1137f(TextView textView) {
        this.f3930c = textView;
        this.f3931d = new C1135d(textView);
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: B0 */
    public final void mo995B0(boolean z2) {
        if (z2) {
            TextView textView = this.f3930c;
            textView.setTransformationMethod(mo997J0(textView.getTransformationMethod()));
        }
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: D0 */
    public final void mo996D0(boolean z2) {
        this.f3932e = z2;
        TextView textView = this.f3930c;
        textView.setTransformationMethod(mo997J0(textView.getTransformationMethod()));
        textView.setFilters(mo1002e0(textView.getFilters()));
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: J0 */
    public final TransformationMethod mo997J0(TransformationMethod transformationMethod) {
        return this.f3932e ? ((transformationMethod instanceof C1141j) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new C1141j(transformationMethod) : transformationMethod instanceof C1141j ? ((C1141j) transformationMethod).f3939a : transformationMethod;
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: e0 */
    public final InputFilter[] mo1002e0(InputFilter[] inputFilterArr) {
        if (!this.f3932e) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof C1135d) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                if (sparseArray.indexOfKey(i4) < 0) {
                    inputFilterArr2[i3] = inputFilterArr[i4];
                    i3++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i5 = 0;
        while (true) {
            C1135d c1135d = this.f3931d;
            if (i5 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = c1135d;
                return inputFilterArr3;
            }
            if (inputFilterArr[i5] == c1135d) {
                return inputFilterArr;
            }
            i5++;
        }
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: l0 */
    public final boolean mo1004l0() {
        return this.f3932e;
    }
}
