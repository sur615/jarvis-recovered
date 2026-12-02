package p020F;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* renamed from: F.j */
/* loaded from: classes.dex */
public abstract class AbstractC0207j {
    /* renamed from: a */
    public static Drawable m517a(Resources resources, int i, Resources.Theme theme) {
        return resources.getDrawable(i, theme);
    }

    /* renamed from: b */
    public static Drawable m518b(Resources resources, int i, int i3, Resources.Theme theme) {
        return resources.getDrawableForDensity(i, i3, theme);
    }
}
