package p138m;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import p032I.InterfaceMenuItemC0327a;
import p102c1.AbstractC1186f;
import p161s.C2021k;

/* renamed from: m.B */
/* loaded from: classes.dex */
public class MenuC1652B extends AbstractC1186f implements Menu {

    /* renamed from: c */
    public final MenuC1668m f5953c;

    public MenuC1652B(Context context, MenuC1668m menuC1668m) {
        super(context);
        if (menuC1668m == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f5953c = menuC1668m;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m2550i(this.f5953c.m3753a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i3, int i4, ComponentName componentName, Intent[] intentArr, Intent intent, int i5, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int addIntentOptions = this.f5953c.addIntentOptions(i, i3, i4, componentName, intentArr, intent, i5, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i6 = 0; i6 < length; i6++) {
                menuItemArr[i6] = m2550i(menuItemArr2[i6]);
            }
        }
        return addIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f5953c.addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        C2021k c2021k = (C2021k) this.f4023b;
        if (c2021k != null) {
            c2021k.clear();
        }
        this.f5953c.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f5953c.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        return m2550i(this.f5953c.findItem(i));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return m2550i(this.f5953c.getItem(i));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f5953c.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return this.f5953c.isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i3) {
        return this.f5953c.performIdentifierAction(i, i3);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i3) {
        return this.f5953c.performShortcut(i, keyEvent, i3);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        if (((C2021k) this.f4023b) != null) {
            int i3 = 0;
            while (true) {
                C2021k c2021k = (C2021k) this.f4023b;
                if (i3 >= c2021k.f6769d) {
                    break;
                }
                if (((InterfaceMenuItemC0327a) c2021k.m4256h(i3)).getGroupId() == i) {
                    ((C2021k) this.f4023b).m4257i(i3);
                    i3--;
                }
                i3++;
            }
        }
        this.f5953c.removeGroup(i);
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        if (((C2021k) this.f4023b) != null) {
            int i3 = 0;
            while (true) {
                C2021k c2021k = (C2021k) this.f4023b;
                if (i3 >= c2021k.f6769d) {
                    break;
                }
                if (((InterfaceMenuItemC0327a) c2021k.m4256h(i3)).getItemId() == i) {
                    ((C2021k) this.f4023b).m4257i(i3);
                    break;
                }
                i3++;
            }
        }
        this.f5953c.removeItem(i);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z2, boolean z3) {
        this.f5953c.setGroupCheckable(i, z2, z3);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z2) {
        this.f5953c.setGroupEnabled(i, z2);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z2) {
        this.f5953c.setGroupVisible(i, z2);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z2) {
        this.f5953c.setQwertyMode(z2);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f5953c.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return this.f5953c.addSubMenu(i);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return m2550i(this.f5953c.add(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i3, int i4, CharSequence charSequence) {
        return this.f5953c.addSubMenu(i, i3, i4, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i3, int i4, CharSequence charSequence) {
        return m2550i(this.f5953c.m3753a(i, i3, i4, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i3, int i4, int i5) {
        return this.f5953c.addSubMenu(i, i3, i4, i5);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i3, int i4, int i5) {
        return m2550i(this.f5953c.add(i, i3, i4, i5));
    }
}
