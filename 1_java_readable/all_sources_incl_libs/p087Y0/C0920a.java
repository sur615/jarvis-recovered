package p087Y0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import com.jarvis.assistant.R;
import p092a.AbstractC0979a;
import p141n.C1810Z;
import p188z0.AbstractC2397a;

/* renamed from: Y0.a */
/* loaded from: classes.dex */
public final class C0920a extends C1810Z {
    /* renamed from: h */
    public static int m1886h(Context context, TypedArray typedArray, int... iArr) {
        int i = -1;
        for (int i3 = 0; i3 < iArr.length && i < 0; i3++) {
            int i4 = iArr[i3];
            TypedValue typedValue = new TypedValue();
            if (typedArray.getValue(i4, typedValue) && typedValue.type == 2) {
                TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
                int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, -1);
                obtainStyledAttributes.recycle();
                i = dimensionPixelSize;
            } else {
                i = typedArray.getDimensionPixelSize(i4, -1);
            }
        }
        return i;
    }

    @Override // p141n.C1810Z, android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        if (AbstractC0979a.m2026M(context, R.attr.textAppearanceLineHeightEnabled, true)) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(i, AbstractC2397a.f8090u);
            int m1886h = m1886h(getContext(), obtainStyledAttributes, 1, 2);
            obtainStyledAttributes.recycle();
            if (m1886h >= 0) {
                setLineHeight(m1886h);
            }
        }
    }
}
