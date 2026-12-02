package p138m;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import p028H.AbstractC0265a;
import p032I.InterfaceMenuItemC0327a;
import p040K2.AbstractC0415l;
import p135l0.C1606d;

/* renamed from: m.o */
/* loaded from: classes.dex */
public final class C1670o implements InterfaceMenuItemC0327a {

    /* renamed from: A */
    public ActionProviderVisibilityListenerC1671p f6069A;

    /* renamed from: B */
    public MenuItem.OnActionExpandListener f6070B;

    /* renamed from: a */
    public final int f6072a;

    /* renamed from: b */
    public final int f6073b;

    /* renamed from: c */
    public final int f6074c;

    /* renamed from: d */
    public final int f6075d;

    /* renamed from: e */
    public CharSequence f6076e;

    /* renamed from: f */
    public CharSequence f6077f;

    /* renamed from: g */
    public Intent f6078g;

    /* renamed from: h */
    public char f6079h;

    /* renamed from: j */
    public char f6081j;

    /* renamed from: l */
    public Drawable f6083l;

    /* renamed from: n */
    public final MenuC1668m f6085n;

    /* renamed from: o */
    public SubMenuC1655E f6086o;

    /* renamed from: p */
    public MenuItem.OnMenuItemClickListener f6087p;

    /* renamed from: q */
    public CharSequence f6088q;

    /* renamed from: r */
    public CharSequence f6089r;

    /* renamed from: y */
    public int f6096y;

    /* renamed from: z */
    public View f6097z;

    /* renamed from: i */
    public int f6080i = 4096;

    /* renamed from: k */
    public int f6082k = 4096;

    /* renamed from: m */
    public int f6084m = 0;

    /* renamed from: s */
    public ColorStateList f6090s = null;

    /* renamed from: t */
    public PorterDuff.Mode f6091t = null;

    /* renamed from: u */
    public boolean f6092u = false;

    /* renamed from: v */
    public boolean f6093v = false;

    /* renamed from: w */
    public boolean f6094w = false;

    /* renamed from: x */
    public int f6095x = 16;

    /* renamed from: C */
    public boolean f6071C = false;

    public C1670o(MenuC1668m menuC1668m, int i, int i3, int i4, int i5, CharSequence charSequence, int i6) {
        this.f6085n = menuC1668m;
        this.f6072a = i3;
        this.f6073b = i;
        this.f6074c = i4;
        this.f6075d = i5;
        this.f6076e = charSequence;
        this.f6096y = i6;
    }

    /* renamed from: c */
    public static void m3768c(int i, int i3, String str, StringBuilder sb) {
        if ((i & i3) == i3) {
            sb.append(str);
        }
    }

    @Override // p032I.InterfaceMenuItemC0327a
    /* renamed from: a */
    public final InterfaceMenuItemC0327a mo714a(ActionProviderVisibilityListenerC1671p actionProviderVisibilityListenerC1671p) {
        this.f6097z = null;
        this.f6069A = actionProviderVisibilityListenerC1671p;
        this.f6085n.m3760p(true);
        ActionProviderVisibilityListenerC1671p actionProviderVisibilityListenerC1671p2 = this.f6069A;
        if (actionProviderVisibilityListenerC1671p2 != null) {
            actionProviderVisibilityListenerC1671p2.f6098a = new C1606d(3, this);
            actionProviderVisibilityListenerC1671p2.f6099b.setVisibilityListener(actionProviderVisibilityListenerC1671p2);
        }
        return this;
    }

    @Override // p032I.InterfaceMenuItemC0327a
    /* renamed from: b */
    public final ActionProviderVisibilityListenerC1671p mo715b() {
        return this.f6069A;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f6096y & 8) == 0) {
            return false;
        }
        if (this.f6097z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f6070B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f6085n.mo3733d(this);
        }
        return false;
    }

    /* renamed from: d */
    public final Drawable m3769d(Drawable drawable) {
        if (drawable != null && this.f6094w && (this.f6092u || this.f6093v)) {
            drawable = drawable.mutate();
            if (this.f6092u) {
                AbstractC0265a.m675h(drawable, this.f6090s);
            }
            if (this.f6093v) {
                AbstractC0265a.m676i(drawable, this.f6091t);
            }
            this.f6094w = false;
        }
        return drawable;
    }

    /* renamed from: e */
    public final boolean m3770e() {
        ActionProviderVisibilityListenerC1671p actionProviderVisibilityListenerC1671p;
        if ((this.f6096y & 8) == 0) {
            return false;
        }
        if (this.f6097z == null && (actionProviderVisibilityListenerC1671p = this.f6069A) != null) {
            this.f6097z = actionProviderVisibilityListenerC1671p.f6099b.onCreateActionView(this);
        }
        return this.f6097z != null;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!m3770e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f6070B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f6085n.mo3735f(this);
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m3771f() {
        return (this.f6095x & 32) == 32;
    }

    /* renamed from: g */
    public final void m3772g(boolean z2) {
        if (z2) {
            this.f6095x |= 32;
        } else {
            this.f6095x &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f6097z;
        if (view != null) {
            return view;
        }
        ActionProviderVisibilityListenerC1671p actionProviderVisibilityListenerC1671p = this.f6069A;
        if (actionProviderVisibilityListenerC1671p == null) {
            return null;
        }
        View onCreateActionView = actionProviderVisibilityListenerC1671p.f6099b.onCreateActionView(this);
        this.f6097z = onCreateActionView;
        return onCreateActionView;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f6082k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f6081j;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f6088q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f6073b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f6083l;
        if (drawable != null) {
            return m3769d(drawable);
        }
        int i = this.f6084m;
        if (i == 0) {
            return null;
        }
        Drawable m962d0 = AbstractC0415l.m962d0(this.f6085n.f6042a, i);
        this.f6084m = 0;
        this.f6083l = m962d0;
        return m3769d(m962d0);
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f6090s;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f6091t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f6078g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f6072a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f6080i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f6079h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f6074c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f6086o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f6076e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f6077f;
        return charSequence != null ? charSequence : this.f6076e;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f6089r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f6086o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f6071C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f6095x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f6095x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f6095x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        ActionProviderVisibilityListenerC1671p actionProviderVisibilityListenerC1671p = this.f6069A;
        return (actionProviderVisibilityListenerC1671p == null || !actionProviderVisibilityListenerC1671p.f6099b.overridesItemVisibility()) ? (this.f6095x & 8) == 0 : (this.f6095x & 8) == 0 && this.f6069A.f6099b.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i;
        this.f6097z = view;
        this.f6069A = null;
        if (view != null && view.getId() == -1 && (i = this.f6072a) > 0) {
            view.setId(i);
        }
        MenuC1668m menuC1668m = this.f6085n;
        menuC1668m.f6052k = true;
        menuC1668m.m3760p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c3) {
        if (this.f6081j == c3) {
            return this;
        }
        this.f6081j = Character.toLowerCase(c3);
        this.f6085n.m3760p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z2) {
        int i = this.f6095x;
        int i3 = (z2 ? 1 : 0) | (i & (-2));
        this.f6095x = i3;
        if (i != i3) {
            this.f6085n.m3760p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z2) {
        int i = this.f6095x;
        if ((i & 4) != 0) {
            MenuC1668m menuC1668m = this.f6085n;
            menuC1668m.getClass();
            ArrayList arrayList = menuC1668m.f6047f;
            int size = arrayList.size();
            menuC1668m.m3767w();
            for (int i3 = 0; i3 < size; i3++) {
                C1670o c1670o = (C1670o) arrayList.get(i3);
                if (c1670o.f6073b == this.f6073b && (c1670o.f6095x & 4) != 0 && c1670o.isCheckable()) {
                    boolean z3 = c1670o == this;
                    int i4 = c1670o.f6095x;
                    int i5 = (z3 ? 2 : 0) | (i4 & (-3));
                    c1670o.f6095x = i5;
                    if (i4 != i5) {
                        c1670o.f6085n.m3760p(false);
                    }
                }
            }
            menuC1668m.m3766v();
        } else {
            int i6 = (i & (-3)) | (z2 ? 2 : 0);
            this.f6095x = i6;
            if (i != i6) {
                this.f6085n.m3760p(false);
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z2) {
        if (z2) {
            this.f6095x |= 16;
        } else {
            this.f6095x &= -17;
        }
        this.f6085n.m3760p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f6084m = 0;
        this.f6083l = drawable;
        this.f6094w = true;
        this.f6085n.m3760p(false);
        return this;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f6090s = colorStateList;
        this.f6092u = true;
        this.f6094w = true;
        this.f6085n.m3760p(false);
        return this;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f6091t = mode;
        this.f6093v = true;
        this.f6094w = true;
        this.f6085n.m3760p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f6078g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c3) {
        if (this.f6079h == c3) {
            return this;
        }
        this.f6079h = c3;
        this.f6085n.m3760p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f6070B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f6087p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c3, char c4) {
        this.f6079h = c3;
        this.f6081j = Character.toLowerCase(c4);
        this.f6085n.m3760p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
        int i3 = i & 3;
        if (i3 != 0 && i3 != 1 && i3 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f6096y = i;
        MenuC1668m menuC1668m = this.f6085n;
        menuC1668m.f6052k = true;
        menuC1668m.m3760p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f6076e = charSequence;
        this.f6085n.m3760p(false);
        SubMenuC1655E subMenuC1655E = this.f6086o;
        if (subMenuC1655E != null) {
            subMenuC1655E.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f6077f = charSequence;
        this.f6085n.m3760p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z2) {
        int i = this.f6095x;
        int i3 = (z2 ? 0 : 8) | (i & (-9));
        this.f6095x = i3;
        if (i != i3) {
            MenuC1668m menuC1668m = this.f6085n;
            menuC1668m.f6049h = true;
            menuC1668m.m3760p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f6076e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final InterfaceMenuItemC0327a setContentDescription(CharSequence charSequence) {
        this.f6088q = charSequence;
        this.f6085n.m3760p(false);
        return this;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final InterfaceMenuItemC0327a setTooltipText(CharSequence charSequence) {
        this.f6089r = charSequence;
        this.f6085n.m3760p(false);
        return this;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c3, int i) {
        if (this.f6081j == c3 && this.f6082k == i) {
            return this;
        }
        this.f6081j = Character.toLowerCase(c3);
        this.f6082k = KeyEvent.normalizeMetaState(i);
        this.f6085n.m3760p(false);
        return this;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c3, int i) {
        if (this.f6079h == c3 && this.f6080i == i) {
            return this;
        }
        this.f6079h = c3;
        this.f6080i = KeyEvent.normalizeMetaState(i);
        this.f6085n.m3760p(false);
        return this;
    }

    @Override // p032I.InterfaceMenuItemC0327a, android.view.MenuItem
    public final MenuItem setShortcut(char c3, char c4, int i, int i3) {
        this.f6079h = c3;
        this.f6080i = KeyEvent.normalizeMetaState(i);
        this.f6081j = Character.toLowerCase(c4);
        this.f6082k = KeyEvent.normalizeMetaState(i3);
        this.f6085n.m3760p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.f6083l = null;
        this.f6084m = i;
        this.f6094w = true;
        this.f6085n.m3760p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        setTitle(this.f6085n.f6042a.getString(i));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        int i3;
        Context context = this.f6085n.f6042a;
        View inflate = LayoutInflater.from(context).inflate(i, (ViewGroup) new LinearLayout(context), false);
        this.f6097z = inflate;
        this.f6069A = null;
        if (inflate != null && inflate.getId() == -1 && (i3 = this.f6072a) > 0) {
            inflate.setId(i3);
        }
        MenuC1668m menuC1668m = this.f6085n;
        menuC1668m.f6052k = true;
        menuC1668m.m3760p(true);
        return this;
    }
}
