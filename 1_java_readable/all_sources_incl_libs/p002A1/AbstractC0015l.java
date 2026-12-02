package p002A1;

import android.graphics.drawable.ColorStateListDrawable;
import android.graphics.drawable.Drawable;
import android.view.WindowInsets;

/* renamed from: A1.l */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0015l {
    /* renamed from: e */
    public static /* bridge */ /* synthetic */ ColorStateListDrawable m44e(Drawable drawable) {
        return (ColorStateListDrawable) drawable;
    }

    /* renamed from: f */
    public static /* synthetic */ WindowInsets.Builder m45f() {
        return new WindowInsets.Builder();
    }

    /* renamed from: g */
    public static /* synthetic */ WindowInsets.Builder m46g(WindowInsets windowInsets) {
        return new WindowInsets.Builder(windowInsets);
    }

    /* renamed from: r */
    public static /* bridge */ /* synthetic */ boolean m57r(Drawable drawable) {
        return drawable instanceof ColorStateListDrawable;
    }
}
