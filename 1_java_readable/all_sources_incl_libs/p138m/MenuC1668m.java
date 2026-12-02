package p138m;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p016E.AbstractC0171a;
import p055P.AbstractC0523S;

/* renamed from: m.m */
/* loaded from: classes.dex */
public class MenuC1668m implements Menu {

    /* renamed from: y */
    public static final int[] f6041y = {1, 4, 5, 3, 2, 0};

    /* renamed from: a */
    public final Context f6042a;

    /* renamed from: b */
    public final Resources f6043b;

    /* renamed from: c */
    public boolean f6044c;

    /* renamed from: d */
    public final boolean f6045d;

    /* renamed from: e */
    public InterfaceC1666k f6046e;

    /* renamed from: f */
    public final ArrayList f6047f;

    /* renamed from: g */
    public final ArrayList f6048g;

    /* renamed from: h */
    public boolean f6049h;

    /* renamed from: i */
    public final ArrayList f6050i;

    /* renamed from: j */
    public final ArrayList f6051j;

    /* renamed from: k */
    public boolean f6052k;

    /* renamed from: m */
    public CharSequence f6054m;

    /* renamed from: n */
    public Drawable f6055n;

    /* renamed from: o */
    public View f6056o;

    /* renamed from: v */
    public C1670o f6063v;

    /* renamed from: x */
    public boolean f6065x;

    /* renamed from: l */
    public int f6053l = 0;

    /* renamed from: p */
    public boolean f6057p = false;

    /* renamed from: q */
    public boolean f6058q = false;

    /* renamed from: r */
    public boolean f6059r = false;

    /* renamed from: s */
    public boolean f6060s = false;

    /* renamed from: t */
    public final ArrayList f6061t = new ArrayList();

    /* renamed from: u */
    public final CopyOnWriteArrayList f6062u = new CopyOnWriteArrayList();

    /* renamed from: w */
    public boolean f6064w = false;

    public MenuC1668m(Context context) {
        boolean z2;
        boolean z3 = false;
        this.f6042a = context;
        Resources resources = context.getResources();
        this.f6043b = resources;
        this.f6047f = new ArrayList();
        this.f6048g = new ArrayList();
        this.f6049h = true;
        this.f6050i = new ArrayList();
        this.f6051j = new ArrayList();
        this.f6052k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            if (Build.VERSION.SDK_INT >= 28) {
                z2 = AbstractC0523S.m1229b(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                z2 = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (z2) {
                z3 = true;
            }
        }
        this.f6045d = z3;
    }

    /* renamed from: a */
    public final C1670o m3753a(int i, int i3, int i4, CharSequence charSequence) {
        int i5;
        int i6 = ((-65536) & i4) >> 16;
        if (i6 < 0 || i6 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i7 = (f6041y[i6] << 16) | (65535 & i4);
        C1670o c1670o = new C1670o(this, i, i3, i4, i7, charSequence, this.f6053l);
        ArrayList arrayList = this.f6047f;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i5 = 0;
                break;
            }
            if (((C1670o) arrayList.get(size)).f6075d <= i7) {
                i5 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i5, c1670o);
        m3760p(true);
        return c1670o;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m3753a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i3, int i4, ComponentName componentName, Intent[] intentArr, Intent intent, int i5, MenuItem[] menuItemArr) {
        int i6;
        PackageManager packageManager = this.f6042a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i5 & 1) == 0) {
            removeGroup(i);
        }
        for (int i7 = 0; i7 < size; i7++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i7);
            int i8 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i8 < 0 ? intent : intentArr[i8]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            C1670o m3753a = m3753a(i, i3, i4, resolveInfo.loadLabel(packageManager));
            m3753a.setIcon(resolveInfo.loadIcon(packageManager));
            m3753a.f6078g = intent2;
            if (menuItemArr != null && (i6 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i6] = m3753a;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* renamed from: b */
    public final void m3754b(InterfaceC1680y interfaceC1680y, Context context) {
        this.f6062u.add(new WeakReference(interfaceC1680y));
        interfaceC1680y.mo3749d(context, this);
        this.f6052k = true;
    }

    /* renamed from: c */
    public final void m3755c(boolean z2) {
        if (this.f6060s) {
            return;
        }
        this.f6060s = true;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f6062u;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC1680y interfaceC1680y = (InterfaceC1680y) weakReference.get();
            if (interfaceC1680y == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC1680y.mo3720a(this, z2);
            }
        }
        this.f6060s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        C1670o c1670o = this.f6063v;
        if (c1670o != null) {
            mo3733d(c1670o);
        }
        this.f6047f.clear();
        m3760p(true);
    }

    public final void clearHeader() {
        this.f6055n = null;
        this.f6054m = null;
        this.f6056o = null;
        m3760p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        m3755c(true);
    }

    /* renamed from: d */
    public boolean mo3733d(C1670o c1670o) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f6062u;
        boolean z2 = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f6063v == c1670o) {
            m3767w();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                InterfaceC1680y interfaceC1680y = (InterfaceC1680y) weakReference.get();
                if (interfaceC1680y == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z2 = interfaceC1680y.mo3750k(c1670o);
                    if (z2) {
                        break;
                    }
                }
            }
            m3766v();
            if (z2) {
                this.f6063v = null;
            }
        }
        return z2;
    }

    /* renamed from: e */
    public boolean mo3734e(MenuC1668m menuC1668m, MenuItem menuItem) {
        InterfaceC1666k interfaceC1666k = this.f6046e;
        return interfaceC1666k != null && interfaceC1666k.mo3330c(menuC1668m, menuItem);
    }

    /* renamed from: f */
    public boolean mo3735f(C1670o c1670o) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f6062u;
        boolean z2 = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        m3767w();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC1680y interfaceC1680y = (InterfaceC1680y) weakReference.get();
            if (interfaceC1680y == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z2 = interfaceC1680y.mo3748c(c1670o);
                if (z2) {
                    break;
                }
            }
        }
        m3766v();
        if (z2) {
            this.f6063v = c1670o;
        }
        return z2;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem findItem;
        ArrayList arrayList = this.f6047f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C1670o c1670o = (C1670o) arrayList.get(i3);
            if (c1670o.f6072a == i) {
                return c1670o;
            }
            if (c1670o.hasSubMenu() && (findItem = c1670o.f6086o.findItem(i)) != null) {
                return findItem;
            }
        }
        return null;
    }

    /* renamed from: g */
    public final C1670o m3756g(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.f6061t;
        arrayList.clear();
        m3757h(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (C1670o) arrayList.get(0);
        }
        boolean mo3739n = mo3739n();
        for (int i3 = 0; i3 < size; i3++) {
            C1670o c1670o = (C1670o) arrayList.get(i3);
            char c3 = mo3739n ? c1670o.f6081j : c1670o.f6079h;
            char[] cArr = keyData.meta;
            if ((c3 == cArr[0] && (metaState & 2) == 0) || ((c3 == cArr[2] && (metaState & 2) != 0) || (mo3739n && c3 == '\b' && i == 67))) {
                return c1670o;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.f6047f.get(i);
    }

    /* renamed from: h */
    public final void m3757h(ArrayList arrayList, int i, KeyEvent keyEvent) {
        int i3;
        boolean mo3739n = mo3739n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList2 = this.f6047f;
            int size = arrayList2.size();
            for (0; i3 < size; i3 + 1) {
                C1670o c1670o = (C1670o) arrayList2.get(i3);
                if (c1670o.hasSubMenu()) {
                    c1670o.f6086o.m3757h(arrayList, i, keyEvent);
                }
                char c3 = mo3739n ? c1670o.f6081j : c1670o.f6079h;
                if ((modifiers & 69647) == ((mo3739n ? c1670o.f6082k : c1670o.f6080i) & 69647) && c3 != 0) {
                    char[] cArr = keyData.meta;
                    if (c3 != cArr[0] && c3 != cArr[2]) {
                        if (mo3739n && c3 == '\b') {
                            i3 = i != 67 ? i3 + 1 : 0;
                        }
                    }
                    if (c1670o.isEnabled()) {
                        arrayList.add(c1670o);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f6065x) {
            return true;
        }
        ArrayList arrayList = this.f6047f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((C1670o) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public final void m3758i() {
        ArrayList m3759l = m3759l();
        if (this.f6052k) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f6062u;
            Iterator it = copyOnWriteArrayList.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                InterfaceC1680y interfaceC1680y = (InterfaceC1680y) weakReference.get();
                if (interfaceC1680y == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z2 |= interfaceC1680y.mo3721f();
                }
            }
            ArrayList arrayList = this.f6050i;
            ArrayList arrayList2 = this.f6051j;
            if (z2) {
                arrayList.clear();
                arrayList2.clear();
                int size = m3759l.size();
                for (int i = 0; i < size; i++) {
                    C1670o c1670o = (C1670o) m3759l.get(i);
                    if (c1670o.m3771f()) {
                        arrayList.add(c1670o);
                    } else {
                        arrayList2.add(c1670o);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m3759l());
            }
            this.f6052k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return m3756g(i, keyEvent) != null;
    }

    /* renamed from: j */
    public String mo3736j() {
        return "android:menu:actionviewstates";
    }

    /* renamed from: k */
    public MenuC1668m mo3737k() {
        return this;
    }

    /* renamed from: l */
    public final ArrayList m3759l() {
        boolean z2 = this.f6049h;
        ArrayList arrayList = this.f6048g;
        if (!z2) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f6047f;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            C1670o c1670o = (C1670o) arrayList2.get(i);
            if (c1670o.isVisible()) {
                arrayList.add(c1670o);
            }
        }
        this.f6049h = false;
        this.f6052k = true;
        return arrayList;
    }

    /* renamed from: m */
    public boolean mo3738m() {
        return this.f6064w;
    }

    /* renamed from: n */
    public boolean mo3739n() {
        return this.f6044c;
    }

    /* renamed from: o */
    public boolean mo3740o() {
        return this.f6045d;
    }

    /* renamed from: p */
    public final void m3760p(boolean z2) {
        if (this.f6057p) {
            this.f6058q = true;
            if (z2) {
                this.f6059r = true;
                return;
            }
            return;
        }
        if (z2) {
            this.f6049h = true;
            this.f6052k = true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f6062u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        m3767w();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC1680y interfaceC1680y = (InterfaceC1680y) weakReference.get();
            if (interfaceC1680y == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC1680y.mo3723h();
            }
        }
        m3766v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i3) {
        return m3761q(findItem(i), null, i3);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i3) {
        C1670o m3756g = m3756g(i, keyEvent);
        boolean m3761q = m3756g != null ? m3761q(m3756g, null, i3) : false;
        if ((i3 & 2) != 0) {
            m3755c(true);
        }
        return m3761q;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m3761q(MenuItem menuItem, InterfaceC1680y interfaceC1680y, int i) {
        boolean z2;
        C1670o c1670o = (C1670o) menuItem;
        if (c1670o == null || !c1670o.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = c1670o.f6087p;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(c1670o)) {
            MenuC1668m menuC1668m = c1670o.f6085n;
            if (!menuC1668m.mo3734e(menuC1668m, c1670o)) {
                Intent intent = c1670o.f6078g;
                if (intent != null) {
                    try {
                        menuC1668m.f6042a.startActivity(intent);
                    } catch (ActivityNotFoundException e) {
                        Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
                    }
                }
                ActionProviderVisibilityListenerC1671p actionProviderVisibilityListenerC1671p = c1670o.f6069A;
                if (actionProviderVisibilityListenerC1671p == null || !actionProviderVisibilityListenerC1671p.f6099b.onPerformDefaultAction()) {
                    z2 = false;
                    ActionProviderVisibilityListenerC1671p actionProviderVisibilityListenerC1671p2 = c1670o.f6069A;
                    boolean z3 = actionProviderVisibilityListenerC1671p2 == null && actionProviderVisibilityListenerC1671p2.f6099b.hasSubMenu();
                    if (!c1670o.m3770e()) {
                        z2 |= c1670o.expandActionView();
                        if (z2) {
                            m3755c(true);
                        }
                    } else if (c1670o.hasSubMenu() || z3) {
                        if ((i & 4) == 0) {
                            m3755c(false);
                        }
                        if (!c1670o.hasSubMenu()) {
                            SubMenuC1655E subMenuC1655E = new SubMenuC1655E(this.f6042a, this, c1670o);
                            c1670o.f6086o = subMenuC1655E;
                            subMenuC1655E.setHeaderTitle(c1670o.f6076e);
                        }
                        SubMenuC1655E subMenuC1655E2 = c1670o.f6086o;
                        if (z3) {
                            actionProviderVisibilityListenerC1671p2.f6100c.getClass();
                            actionProviderVisibilityListenerC1671p2.f6099b.onPrepareSubMenu(subMenuC1655E2);
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList = this.f6062u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            r0 = interfaceC1680y != null ? interfaceC1680y.mo3722g(subMenuC1655E2) : false;
                            Iterator it = copyOnWriteArrayList.iterator();
                            while (it.hasNext()) {
                                WeakReference weakReference = (WeakReference) it.next();
                                InterfaceC1680y interfaceC1680y2 = (InterfaceC1680y) weakReference.get();
                                if (interfaceC1680y2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!r0) {
                                    r0 = interfaceC1680y2.mo3722g(subMenuC1655E2);
                                }
                            }
                        }
                        z2 |= r0;
                        if (!z2) {
                            m3755c(true);
                        }
                    } else if ((i & 1) == 0) {
                        m3755c(true);
                    }
                    return z2;
                }
            }
        }
        z2 = true;
        ActionProviderVisibilityListenerC1671p actionProviderVisibilityListenerC1671p22 = c1670o.f6069A;
        if (actionProviderVisibilityListenerC1671p22 == null) {
        }
        if (!c1670o.m3770e()) {
        }
        return z2;
    }

    /* renamed from: r */
    public final void m3762r(InterfaceC1680y interfaceC1680y) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f6062u;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC1680y interfaceC1680y2 = (InterfaceC1680y) weakReference.get();
            if (interfaceC1680y2 == null || interfaceC1680y2 == interfaceC1680y) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.f6047f;
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            } else if (((C1670o) arrayList.get(i4)).f6073b == i) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 >= 0) {
            int size2 = arrayList.size() - i4;
            while (true) {
                int i5 = i3 + 1;
                if (i3 >= size2 || ((C1670o) arrayList.get(i4)).f6073b != i) {
                    break;
                }
                if (i4 >= 0) {
                    ArrayList arrayList2 = this.f6047f;
                    if (i4 < arrayList2.size()) {
                        arrayList2.remove(i4);
                    }
                }
                i3 = i5;
            }
            m3760p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.f6047f;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((C1670o) arrayList.get(i3)).f6072a == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            ArrayList arrayList2 = this.f6047f;
            if (i3 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i3);
            m3760p(true);
        }
    }

    /* renamed from: s */
    public final void m3763s(Bundle bundle) {
        MenuItem findItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo3736j());
        int size = this.f6047f.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC1655E) item.getSubMenu()).m3763s(bundle);
            }
        }
        int i3 = bundle.getInt("android:menu:expandedactionview");
        if (i3 <= 0 || (findItem = findItem(i3)) == null) {
            return;
        }
        findItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z2, boolean z3) {
        ArrayList arrayList = this.f6047f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C1670o c1670o = (C1670o) arrayList.get(i3);
            if (c1670o.f6073b == i) {
                c1670o.f6095x = (c1670o.f6095x & (-5)) | (z3 ? 4 : 0);
                c1670o.setCheckable(z2);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z2) {
        this.f6064w = z2;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z2) {
        ArrayList arrayList = this.f6047f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C1670o c1670o = (C1670o) arrayList.get(i3);
            if (c1670o.f6073b == i) {
                c1670o.setEnabled(z2);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z2) {
        ArrayList arrayList = this.f6047f;
        int size = arrayList.size();
        boolean z3 = false;
        for (int i3 = 0; i3 < size; i3++) {
            C1670o c1670o = (C1670o) arrayList.get(i3);
            if (c1670o.f6073b == i) {
                int i4 = c1670o.f6095x;
                int i5 = (i4 & (-9)) | (z2 ? 0 : 8);
                c1670o.f6095x = i5;
                if (i4 != i5) {
                    z3 = true;
                }
            }
        }
        if (z3) {
            m3760p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z2) {
        this.f6044c = z2;
        m3760p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f6047f.size();
    }

    /* renamed from: t */
    public final void m3764t(Bundle bundle) {
        int size = this.f6047f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC1655E) item.getSubMenu()).m3764t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo3736j(), sparseArray);
        }
    }

    /* renamed from: u */
    public final void m3765u(int i, CharSequence charSequence, int i3, Drawable drawable, View view) {
        if (view != null) {
            this.f6056o = view;
            this.f6054m = null;
            this.f6055n = null;
        } else {
            if (i > 0) {
                this.f6054m = this.f6043b.getText(i);
            } else if (charSequence != null) {
                this.f6054m = charSequence;
            }
            if (i3 > 0) {
                this.f6055n = AbstractC0171a.m391b(this.f6042a, i3);
            } else if (drawable != null) {
                this.f6055n = drawable;
            }
            this.f6056o = null;
        }
        m3760p(false);
    }

    /* renamed from: v */
    public final void m3766v() {
        this.f6057p = false;
        if (this.f6058q) {
            this.f6058q = false;
            m3760p(this.f6059r);
        }
    }

    /* renamed from: w */
    public final void m3767w() {
        if (this.f6057p) {
            return;
        }
        this.f6057p = true;
        this.f6058q = false;
        this.f6059r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return m3753a(0, 0, 0, this.f6043b.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f6043b.getString(i));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i3, int i4, CharSequence charSequence) {
        return m3753a(i, i3, i4, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i3, int i4, CharSequence charSequence) {
        C1670o m3753a = m3753a(i, i3, i4, charSequence);
        SubMenuC1655E subMenuC1655E = new SubMenuC1655E(this.f6042a, this, m3753a);
        m3753a.f6086o = subMenuC1655E;
        subMenuC1655E.setHeaderTitle(m3753a.f6076e);
        return subMenuC1655E;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i3, int i4, int i5) {
        return m3753a(i, i3, i4, this.f6043b.getString(i5));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i3, int i4, int i5) {
        return addSubMenu(i, i3, i4, this.f6043b.getString(i5));
    }
}
