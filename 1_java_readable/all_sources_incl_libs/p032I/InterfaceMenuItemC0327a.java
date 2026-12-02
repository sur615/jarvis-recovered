package p032I;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;
import p138m.ActionProviderVisibilityListenerC1671p;

/* renamed from: I.a */
/* loaded from: classes.dex */
public interface InterfaceMenuItemC0327a extends MenuItem {
    /* renamed from: a */
    InterfaceMenuItemC0327a mo714a(ActionProviderVisibilityListenerC1671p actionProviderVisibilityListenerC1671p);

    /* renamed from: b */
    ActionProviderVisibilityListenerC1671p mo715b();

    @Override // android.view.MenuItem
    int getAlphabeticModifiers();

    @Override // android.view.MenuItem
    CharSequence getContentDescription();

    @Override // android.view.MenuItem
    ColorStateList getIconTintList();

    @Override // android.view.MenuItem
    PorterDuff.Mode getIconTintMode();

    @Override // android.view.MenuItem
    int getNumericModifiers();

    @Override // android.view.MenuItem
    CharSequence getTooltipText();

    @Override // android.view.MenuItem
    MenuItem setAlphabeticShortcut(char c3, int i);

    @Override // android.view.MenuItem
    InterfaceMenuItemC0327a setContentDescription(CharSequence charSequence);

    @Override // android.view.MenuItem
    MenuItem setIconTintList(ColorStateList colorStateList);

    @Override // android.view.MenuItem
    MenuItem setIconTintMode(PorterDuff.Mode mode);

    @Override // android.view.MenuItem
    MenuItem setNumericShortcut(char c3, int i);

    @Override // android.view.MenuItem
    MenuItem setShortcut(char c3, char c4, int i, int i3);

    @Override // android.view.MenuItem
    InterfaceMenuItemC0327a setTooltipText(CharSequence charSequence);
}
