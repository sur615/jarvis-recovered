package p068S0;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;

/* renamed from: S0.a */
/* loaded from: classes.dex */
public abstract class AbstractC0726a {

    /* renamed from: a */
    public static final int[] f2409a = {R.attr.state_enabled, R.attr.state_pressed};

    /* renamed from: b */
    public static final String f2410b = AbstractC0726a.class.getSimpleName();

    /* renamed from: a */
    public static ColorStateList m1552a(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        if (Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f2409a, 0)) != 0) {
            Log.w(f2410b, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }

    /* renamed from: b */
    public static boolean m1553b(int[] iArr) {
        boolean z2 = false;
        boolean z3 = false;
        for (int i : iArr) {
            if (i == 16842910) {
                z2 = true;
            } else if (i == 16842908 || i == 16842919 || i == 16843623) {
                z3 = true;
            }
        }
        return z2 && z3;
    }
}
