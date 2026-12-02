package p138m;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p010C1.AbstractC0087a;

/* renamed from: m.E */
/* loaded from: classes.dex */
public final class SubMenuC1655E extends MenuC1668m implements SubMenu {

    /* renamed from: A */
    public final C1670o f5973A;

    /* renamed from: z */
    public final MenuC1668m f5974z;

    public SubMenuC1655E(Context context, MenuC1668m menuC1668m, C1670o c1670o) {
        super(context);
        this.f5974z = menuC1668m;
        this.f5973A = c1670o;
    }

    @Override // p138m.MenuC1668m
    /* renamed from: d */
    public final boolean mo3733d(C1670o c1670o) {
        return this.f5974z.mo3733d(c1670o);
    }

    @Override // p138m.MenuC1668m
    /* renamed from: e */
    public final boolean mo3734e(MenuC1668m menuC1668m, MenuItem menuItem) {
        return super.mo3734e(menuC1668m, menuItem) || this.f5974z.mo3734e(menuC1668m, menuItem);
    }

    @Override // p138m.MenuC1668m
    /* renamed from: f */
    public final boolean mo3735f(C1670o c1670o) {
        return this.f5974z.mo3735f(c1670o);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f5973A;
    }

    @Override // p138m.MenuC1668m
    /* renamed from: j */
    public final String mo3736j() {
        C1670o c1670o = this.f5973A;
        int i = c1670o != null ? c1670o.f6072a : 0;
        if (i == 0) {
            return null;
        }
        return AbstractC0087a.m237j(i, "android:menu:actionviewstates:");
    }

    @Override // p138m.MenuC1668m
    /* renamed from: k */
    public final MenuC1668m mo3737k() {
        return this.f5974z.mo3737k();
    }

    @Override // p138m.MenuC1668m
    /* renamed from: m */
    public final boolean mo3738m() {
        return this.f5974z.mo3738m();
    }

    @Override // p138m.MenuC1668m
    /* renamed from: n */
    public final boolean mo3739n() {
        return this.f5974z.mo3739n();
    }

    @Override // p138m.MenuC1668m
    /* renamed from: o */
    public final boolean mo3740o() {
        return this.f5974z.mo3740o();
    }

    @Override // p138m.MenuC1668m, android.view.Menu
    public final void setGroupDividerEnabled(boolean z2) {
        this.f5974z.setGroupDividerEnabled(z2);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        m3765u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        m3765u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        m3765u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f5973A.setIcon(drawable);
        return this;
    }

    @Override // p138m.MenuC1668m, android.view.Menu
    public final void setQwertyMode(boolean z2) {
        this.f5974z.setQwertyMode(z2);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        m3765u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        m3765u(i, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.f5973A.setIcon(i);
        return this;
    }
}
