package p134l;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import p010C1.AbstractC0087a;
import p032I.InterfaceMenuItemC0327a;
import p055P.AbstractC0551k;
import p138m.ActionProviderVisibilityListenerC1671p;
import p138m.C1670o;
import p138m.MenuItemC1675t;

/* renamed from: l.g */
/* loaded from: classes.dex */
public final class C1568g {

    /* renamed from: A */
    public CharSequence f5557A;

    /* renamed from: B */
    public CharSequence f5558B;

    /* renamed from: E */
    public final /* synthetic */ C1569h f5561E;

    /* renamed from: a */
    public final Menu f5562a;

    /* renamed from: h */
    public boolean f5569h;

    /* renamed from: i */
    public int f5570i;

    /* renamed from: j */
    public int f5571j;

    /* renamed from: k */
    public CharSequence f5572k;

    /* renamed from: l */
    public CharSequence f5573l;

    /* renamed from: m */
    public int f5574m;

    /* renamed from: n */
    public char f5575n;

    /* renamed from: o */
    public int f5576o;

    /* renamed from: p */
    public char f5577p;

    /* renamed from: q */
    public int f5578q;

    /* renamed from: r */
    public int f5579r;

    /* renamed from: s */
    public boolean f5580s;

    /* renamed from: t */
    public boolean f5581t;

    /* renamed from: u */
    public boolean f5582u;

    /* renamed from: v */
    public int f5583v;

    /* renamed from: w */
    public int f5584w;

    /* renamed from: x */
    public String f5585x;

    /* renamed from: y */
    public String f5586y;

    /* renamed from: z */
    public ActionProviderVisibilityListenerC1671p f5587z;

    /* renamed from: C */
    public ColorStateList f5559C = null;

    /* renamed from: D */
    public PorterDuff.Mode f5560D = null;

    /* renamed from: b */
    public int f5563b = 0;

    /* renamed from: c */
    public int f5564c = 0;

    /* renamed from: d */
    public int f5565d = 0;

    /* renamed from: e */
    public int f5566e = 0;

    /* renamed from: f */
    public boolean f5567f = true;

    /* renamed from: g */
    public boolean f5568g = true;

    public C1568g(C1569h c1569h, Menu menu) {
        this.f5561E = c1569h;
        this.f5562a = menu;
    }

    /* renamed from: a */
    public final Object m3519a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f5561E.f5592c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    /* renamed from: b */
    public final void m3520b(MenuItem menuItem) {
        boolean z2 = false;
        menuItem.setChecked(this.f5580s).setVisible(this.f5581t).setEnabled(this.f5582u).setCheckable(this.f5579r >= 1).setTitleCondensed(this.f5573l).setIcon(this.f5574m);
        int i = this.f5583v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        String str = this.f5586y;
        C1569h c1569h = this.f5561E;
        if (str != null) {
            if (c1569h.f5592c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (c1569h.f5593d == null) {
                c1569h.f5593d = C1569h.m3521a(c1569h.f5592c);
            }
            Object obj = c1569h.f5593d;
            String str2 = this.f5586y;
            MenuItemOnMenuItemClickListenerC1567f menuItemOnMenuItemClickListenerC1567f = new MenuItemOnMenuItemClickListenerC1567f();
            menuItemOnMenuItemClickListenerC1567f.f5555a = obj;
            Class<?> cls = obj.getClass();
            try {
                menuItemOnMenuItemClickListenerC1567f.f5556b = cls.getMethod(str2, MenuItemOnMenuItemClickListenerC1567f.f5554c);
                menuItem.setOnMenuItemClickListener(menuItemOnMenuItemClickListenerC1567f);
            } catch (Exception e) {
                StringBuilder m246s = AbstractC0087a.m246s("Couldn't resolve menu item onClick handler ", str2, " in class ");
                m246s.append(cls.getName());
                InflateException inflateException = new InflateException(m246s.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.f5579r >= 2) {
            if (menuItem instanceof C1670o) {
                C1670o c1670o = (C1670o) menuItem;
                c1670o.f6095x = (c1670o.f6095x & (-5)) | 4;
            } else if (menuItem instanceof MenuItemC1675t) {
                MenuItemC1675t menuItemC1675t = (MenuItemC1675t) menuItem;
                try {
                    Method method = menuItemC1675t.f6107d;
                    InterfaceMenuItemC0327a interfaceMenuItemC0327a = menuItemC1675t.f6106c;
                    if (method == null) {
                        menuItemC1675t.f6107d = interfaceMenuItemC0327a.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    menuItemC1675t.f6107d.invoke(interfaceMenuItemC0327a, Boolean.TRUE);
                } catch (Exception e3) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e3);
                }
            }
        }
        String str3 = this.f5585x;
        if (str3 != null) {
            menuItem.setActionView((View) m3519a(str3, C1569h.f5588e, c1569h.f5590a));
            z2 = true;
        }
        int i3 = this.f5584w;
        if (i3 > 0) {
            if (z2) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i3);
            }
        }
        ActionProviderVisibilityListenerC1671p actionProviderVisibilityListenerC1671p = this.f5587z;
        if (actionProviderVisibilityListenerC1671p != null) {
            if (menuItem instanceof InterfaceMenuItemC0327a) {
                ((InterfaceMenuItemC0327a) menuItem).mo714a(actionProviderVisibilityListenerC1671p);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.f5557A;
        boolean z3 = menuItem instanceof InterfaceMenuItemC0327a;
        if (z3) {
            ((InterfaceMenuItemC0327a) menuItem).setContentDescription(charSequence);
        } else {
            AbstractC0551k.m1278h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f5558B;
        if (z3) {
            ((InterfaceMenuItemC0327a) menuItem).setTooltipText(charSequence2);
        } else {
            AbstractC0551k.m1283m(menuItem, charSequence2);
        }
        char c3 = this.f5575n;
        int i4 = this.f5576o;
        if (z3) {
            ((InterfaceMenuItemC0327a) menuItem).setAlphabeticShortcut(c3, i4);
        } else {
            AbstractC0551k.m1277g(menuItem, c3, i4);
        }
        char c4 = this.f5577p;
        int i5 = this.f5578q;
        if (z3) {
            ((InterfaceMenuItemC0327a) menuItem).setNumericShortcut(c4, i5);
        } else {
            AbstractC0551k.m1281k(menuItem, c4, i5);
        }
        PorterDuff.Mode mode = this.f5560D;
        if (mode != null) {
            if (z3) {
                ((InterfaceMenuItemC0327a) menuItem).setIconTintMode(mode);
            } else {
                AbstractC0551k.m1280j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f5559C;
        if (colorStateList != null) {
            if (z3) {
                ((InterfaceMenuItemC0327a) menuItem).setIconTintList(colorStateList);
            } else {
                AbstractC0551k.m1279i(menuItem, colorStateList);
            }
        }
    }
}
