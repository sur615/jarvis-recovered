package p141n;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import p024G.AbstractC0226a;
import p040K2.AbstractC0415l;
import p116g.AbstractC1399a;

/* renamed from: n.R0 */
/* loaded from: classes.dex */
public abstract class AbstractC1795R0 {

    /* renamed from: a */
    public static final ThreadLocal f6266a = new ThreadLocal();

    /* renamed from: b */
    public static final int[] f6267b = {-16842910};

    /* renamed from: c */
    public static final int[] f6268c = {R.attr.state_focused};

    /* renamed from: d */
    public static final int[] f6269d = {R.attr.state_pressed};

    /* renamed from: e */
    public static final int[] f6270e = {R.attr.state_checked};

    /* renamed from: f */
    public static final int[] f6271f = new int[0];

    /* renamed from: g */
    public static final int[] f6272g = new int[1];

    /* renamed from: a */
    public static void m4043a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(AbstractC1399a.f5112j);
        try {
            if (!obtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public static int m4044b(Context context, int i) {
        ColorStateList m4046d = m4046d(context, i);
        if (m4046d != null && m4046d.isStateful()) {
            return m4046d.getColorForState(f6267b, m4046d.getDefaultColor());
        }
        ThreadLocal threadLocal = f6266a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f3 = typedValue.getFloat();
        return AbstractC0226a.m545e(m4045c(context, i), Math.round(Color.alpha(r4) * f3));
    }

    /* renamed from: c */
    public static int m4045c(Context context, int i) {
        int[] iArr = f6272g;
        iArr[0] = i;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return obtainStyledAttributes.getColor(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: d */
    public static ColorStateList m4046d(Context context, int i) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = f6272g;
        iArr[0] = i;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0 || (colorStateList = AbstractC0415l.m961c0(context, resourceId)) == null) {
                colorStateList = obtainStyledAttributes.getColorStateList(0);
            }
            return colorStateList;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
