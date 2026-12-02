package p138m;

import android.view.MenuItem;

/* renamed from: m.s */
/* loaded from: classes.dex */
public final class MenuItemOnMenuItemClickListenerC1674s implements MenuItem.OnMenuItemClickListener {

    /* renamed from: a */
    public final MenuItem.OnMenuItemClickListener f6104a;

    /* renamed from: b */
    public final /* synthetic */ MenuItemC1675t f6105b;

    public MenuItemOnMenuItemClickListenerC1674s(MenuItemC1675t menuItemC1675t, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f6105b = menuItemC1675t;
        this.f6104a = onMenuItemClickListener;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f6104a.onMenuItemClick(this.f6105b.m2550i(menuItem));
    }
}
