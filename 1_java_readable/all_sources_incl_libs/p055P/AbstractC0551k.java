package p055P;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;

/* renamed from: P.k */
/* loaded from: classes.dex */
public abstract class AbstractC0551k {
    /* renamed from: a */
    public static int m1271a(MenuItem menuItem) {
        return menuItem.getAlphabeticModifiers();
    }

    /* renamed from: b */
    public static CharSequence m1272b(MenuItem menuItem) {
        return menuItem.getContentDescription();
    }

    /* renamed from: c */
    public static ColorStateList m1273c(MenuItem menuItem) {
        return menuItem.getIconTintList();
    }

    /* renamed from: d */
    public static PorterDuff.Mode m1274d(MenuItem menuItem) {
        return menuItem.getIconTintMode();
    }

    /* renamed from: e */
    public static int m1275e(MenuItem menuItem) {
        return menuItem.getNumericModifiers();
    }

    /* renamed from: f */
    public static CharSequence m1276f(MenuItem menuItem) {
        return menuItem.getTooltipText();
    }

    /* renamed from: g */
    public static MenuItem m1277g(MenuItem menuItem, char c3, int i) {
        return menuItem.setAlphabeticShortcut(c3, i);
    }

    /* renamed from: h */
    public static MenuItem m1278h(MenuItem menuItem, CharSequence charSequence) {
        return menuItem.setContentDescription(charSequence);
    }

    /* renamed from: i */
    public static MenuItem m1279i(MenuItem menuItem, ColorStateList colorStateList) {
        return menuItem.setIconTintList(colorStateList);
    }

    /* renamed from: j */
    public static MenuItem m1280j(MenuItem menuItem, PorterDuff.Mode mode) {
        return menuItem.setIconTintMode(mode);
    }

    /* renamed from: k */
    public static MenuItem m1281k(MenuItem menuItem, char c3, int i) {
        return menuItem.setNumericShortcut(c3, i);
    }

    /* renamed from: l */
    public static MenuItem m1282l(MenuItem menuItem, char c3, char c4, int i, int i3) {
        return menuItem.setShortcut(c3, c4, i, i3);
    }

    /* renamed from: m */
    public static MenuItem m1283m(MenuItem menuItem, CharSequence charSequence) {
        return menuItem.setTooltipText(charSequence);
    }
}
