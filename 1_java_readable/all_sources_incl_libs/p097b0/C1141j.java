package p097b0;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import p089Z.C0952j;

/* renamed from: b0.j */
/* loaded from: classes.dex */
public final class C1141j implements TransformationMethod {

    /* renamed from: a */
    public final TransformationMethod f3939a;

    public C1141j(TransformationMethod transformationMethod) {
        this.f3939a = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f3939a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || C0952j.m1965a().m1966b() != 1) {
            return charSequence;
        }
        C0952j m1965a = C0952j.m1965a();
        m1965a.getClass();
        return m1965a.m1969e(charSequence, 0, charSequence.length());
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z2, int i, Rect rect) {
        TransformationMethod transformationMethod = this.f3939a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z2, i, rect);
        }
    }
}
