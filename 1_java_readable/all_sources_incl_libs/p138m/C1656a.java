package p138m;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p016E.AbstractC0171a;
import p028H.AbstractC0265a;
import p032I.InterfaceMenuItemC0327a;

/* renamed from: m.a */
/* loaded from: classes.dex */
public final class C1656a implements InterfaceMenuItemC0327a {

    /* renamed from: a */
    public CharSequence f5975a;

    /* renamed from: b */
    public CharSequence f5976b;

    /* renamed from: c */
    public Intent f5977c;

    /* renamed from: d */
    public char f5978d;

    /* renamed from: e */
    public int f5979e;

    /* renamed from: f */
    public char f5980f;

    /* renamed from: g */
    public int f5981g;

    /* renamed from: h */
    public Drawable f5982h;

    /* renamed from: i */
    public Context f5983i;

    /* renamed from: j */
    public CharSequence f5984j;

    /* renamed from: k */
    public CharSequence f5985k;

    /* renamed from: l */
    public ColorStateList f5986l;

    /* renamed from: m */
    public PorterDuff.Mode f5987m;

    /* renamed from: n */
    public boolean f5988n;

    /* renamed from: o */
    public boolean f5989o;

    /* renamed from: p */
    public int f5990p;

    @Override // p032I.InterfaceMenuItemC0327a
    /* renamed from: a */
    public final InterfaceMenuItemC0327a mo714a(ActionProviderVisibilityListenerC1671p actionProviderVisibilityListenerC1671p) {
        throw new UnsupportedOperationException();
    }

    @Override // p032I.InterfaceMenuItemC0327a
    /* renamed from: b */
    public final ActionProviderVisibilityListenerC1671p mo715b() {
        return null;
    }

    /* renamed from: c */
    public final void m3741c() {
        Drawable drawable = this.f5982h;
        if (drawable != null) {
            if (this.f5988n || this.f5989o) {
                this.f5982h = drawable;
                Drawable mutate = drawable.mutate();
                this.f5982h = mutate;
                if (this.f5988n) {
                    AbstractC0265a.m675h(mutate, this.f5986l);
                }
                if (this.f5989o) {
                    AbstractC0265a.m676i(this.f5982h, this.f5987m);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f5981g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f5980f;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f5984j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f5982h;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f5986l;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f5987m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f5977c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f5979e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f5978d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f5975a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f5976b;
        return charSequence != null ? charSequence : this.f5975a;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f5985k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f5990p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f5990p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f5990p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f5990p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c3) {
        this.f5980f = Character.toLowerCase(c3);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z2) {
        this.f5990p = (z2 ? 1 : 0) | (this.f5990p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z2) {
        this.f5990p = (z2 ? 2 : 0) | (this.f5990p & (-3));
        return this;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final InterfaceMenuItemC0327a setContentDescription(CharSequence charSequence) {
        this.f5984j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z2) {
        this.f5990p = (z2 ? 16 : 0) | (this.f5990p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f5982h = drawable;
        m3741c();
        return this;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f5986l = colorStateList;
        this.f5988n = true;
        m3741c();
        return this;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f5987m = mode;
        this.f5989o = true;
        m3741c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f5977c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c3) {
        this.f5978d = c3;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c3, char c4) {
        this.f5978d = c3;
        this.f5980f = Character.toLowerCase(c4);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f5975a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f5976b = charSequence;
        return this;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final InterfaceMenuItemC0327a setTooltipText(CharSequence charSequence) {
        this.f5985k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z2) {
        this.f5990p = (this.f5990p & 8) | (z2 ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c3, int i) {
        this.f5980f = Character.toLowerCase(c3);
        this.f5981g = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f5984j = charSequence;
        return this;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c3, int i) {
        this.f5978d = c3;
        this.f5979e = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        this.f5975a = this.f5983i.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f5985k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.f5982h = AbstractC0171a.m391b(this.f5983i, i);
        m3741c();
        return this;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final MenuItem setShortcut(char c3, char c4, int i, int i3) {
        this.f5978d = c3;
        this.f5979e = KeyEvent.normalizeMetaState(i);
        this.f5980f = Character.toLowerCase(c4);
        this.f5981g = KeyEvent.normalizeMetaState(i3);
        return this;
    }
}
