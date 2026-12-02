package p138m;

import android.view.MenuItem;

/* renamed from: m.r */
/* loaded from: classes.dex */
public final class MenuItemOnActionExpandListenerC1673r implements MenuItem.OnActionExpandListener {

    /* renamed from: a */
    public final MenuItem.OnActionExpandListener f6102a;

    /* renamed from: b */
    public final /* synthetic */ MenuItemC1675t f6103b;

    public MenuItemOnActionExpandListenerC1673r(MenuItemC1675t menuItemC1675t, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f6103b = menuItemC1675t;
        this.f6102a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f6102a.onMenuItemActionCollapse(this.f6103b.m2550i(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f6102a.onMenuItemActionExpand(this.f6103b.m2550i(menuItem));
    }
}
