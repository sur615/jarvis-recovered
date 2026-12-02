package p028H;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: H.a */
/* loaded from: classes.dex */
public abstract class AbstractC0265a {
    /* renamed from: a */
    public static void m668a(Drawable drawable, Resources.Theme theme) {
        drawable.applyTheme(theme);
    }

    /* renamed from: b */
    public static boolean m669b(Drawable drawable) {
        return drawable.canApplyTheme();
    }

    /* renamed from: c */
    public static ColorFilter m670c(Drawable drawable) {
        return drawable.getColorFilter();
    }

    /* renamed from: d */
    public static void m671d(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        drawable.inflate(resources, xmlPullParser, attributeSet, theme);
    }

    /* renamed from: e */
    public static void m672e(Drawable drawable, float f3, float f4) {
        drawable.setHotspot(f3, f4);
    }

    /* renamed from: f */
    public static void m673f(Drawable drawable, int i, int i3, int i4, int i5) {
        drawable.setHotspotBounds(i, i3, i4, i5);
    }

    /* renamed from: g */
    public static void m674g(Drawable drawable, int i) {
        drawable.setTint(i);
    }

    /* renamed from: h */
    public static void m675h(Drawable drawable, ColorStateList colorStateList) {
        drawable.setTintList(colorStateList);
    }

    /* renamed from: i */
    public static void m676i(Drawable drawable, PorterDuff.Mode mode) {
        drawable.setTintMode(mode);
    }
}
