package p141n;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.jarvis.assistant.R;
import java.util.ArrayList;
import p135l0.C1606d;
import p138m.AbstractC1676u;
import p138m.ActionProviderVisibilityListenerC1671p;
import p138m.C1670o;
import p138m.InterfaceC1651A;
import p138m.InterfaceC1679x;
import p138m.InterfaceC1680y;
import p138m.InterfaceC1681z;
import p138m.MenuC1668m;
import p138m.SubMenuC1655E;

/* renamed from: n.k */
/* loaded from: classes.dex */
public final class C1840k implements InterfaceC1680y {

    /* renamed from: b */
    public final Context f6361b;

    /* renamed from: c */
    public Context f6362c;

    /* renamed from: d */
    public MenuC1668m f6363d;

    /* renamed from: e */
    public final LayoutInflater f6364e;

    /* renamed from: f */
    public InterfaceC1679x f6365f;

    /* renamed from: i */
    public InterfaceC1651A f6368i;

    /* renamed from: j */
    public C1838j f6369j;

    /* renamed from: k */
    public Drawable f6370k;

    /* renamed from: l */
    public boolean f6371l;

    /* renamed from: m */
    public boolean f6372m;

    /* renamed from: n */
    public boolean f6373n;

    /* renamed from: o */
    public int f6374o;

    /* renamed from: p */
    public int f6375p;

    /* renamed from: q */
    public int f6376q;

    /* renamed from: r */
    public boolean f6377r;

    /* renamed from: t */
    public C1830g f6379t;

    /* renamed from: u */
    public C1830g f6380u;

    /* renamed from: v */
    public RunnableC1836i f6381v;

    /* renamed from: w */
    public C1833h f6382w;

    /* renamed from: g */
    public final int f6366g = R.layout.abc_action_menu_layout;

    /* renamed from: h */
    public final int f6367h = R.layout.abc_action_menu_item_layout;

    /* renamed from: s */
    public final SparseBooleanArray f6378s = new SparseBooleanArray();

    /* renamed from: x */
    public final C1606d f6383x = new C1606d(4, this);

    public C1840k(Context context) {
        this.f6361b = context;
        this.f6364e = LayoutInflater.from(context);
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: a */
    public final void mo3720a(MenuC1668m menuC1668m, boolean z2) {
        m4097e();
        C1830g c1830g = this.f6380u;
        if (c1830g != null && c1830g.m3776b()) {
            c1830g.f6118i.dismiss();
        }
        InterfaceC1679x interfaceC1679x = this.f6365f;
        if (interfaceC1679x != null) {
            interfaceC1679x.mo3396a(menuC1668m, z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [m.z] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* renamed from: b */
    public final View m4096b(C1670o c1670o, View view, ViewGroup viewGroup) {
        View actionView = c1670o.getActionView();
        if (actionView == null || c1670o.m3770e()) {
            ActionMenuItemView actionMenuItemView = view instanceof InterfaceC1681z ? (InterfaceC1681z) view : (InterfaceC1681z) this.f6364e.inflate(this.f6367h, viewGroup, false);
            actionMenuItemView.mo2093b(c1670o);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.f6368i);
            if (this.f6382w == null) {
                this.f6382w = new C1833h(this);
            }
            actionMenuItemView2.setPopupCallback(this.f6382w);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(c1670o.f6071C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C1844m)) {
            actionView.setLayoutParams(ActionMenuView.m2115k(layoutParams));
        }
        return actionView;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: c */
    public final boolean mo3748c(C1670o c1670o) {
        return false;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: d */
    public final void mo3749d(Context context, MenuC1668m menuC1668m) {
        this.f6362c = context;
        LayoutInflater.from(context);
        this.f6363d = menuC1668m;
        Resources resources = context.getResources();
        if (!this.f6373n) {
            this.f6372m = true;
        }
        int i = 2;
        this.f6374o = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i3 = configuration.screenWidthDp;
        int i4 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i3 > 600 || ((i3 > 960 && i4 > 720) || (i3 > 720 && i4 > 960))) {
            i = 5;
        } else if (i3 >= 500 || ((i3 > 640 && i4 > 480) || (i3 > 480 && i4 > 640))) {
            i = 4;
        } else if (i3 >= 360) {
            i = 3;
        }
        this.f6376q = i;
        int i5 = this.f6374o;
        if (this.f6372m) {
            if (this.f6369j == null) {
                C1838j c1838j = new C1838j(this, this.f6361b);
                this.f6369j = c1838j;
                if (this.f6371l) {
                    c1838j.setImageDrawable(this.f6370k);
                    this.f6370k = null;
                    this.f6371l = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f6369j.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i5 -= this.f6369j.getMeasuredWidth();
        } else {
            this.f6369j = null;
        }
        this.f6375p = i5;
        float f3 = resources.getDisplayMetrics().density;
    }

    /* renamed from: e */
    public final boolean m4097e() {
        Object obj;
        RunnableC1836i runnableC1836i = this.f6381v;
        if (runnableC1836i != null && (obj = this.f6368i) != null) {
            ((View) obj).removeCallbacks(runnableC1836i);
            this.f6381v = null;
            return true;
        }
        C1830g c1830g = this.f6379t;
        if (c1830g == null) {
            return false;
        }
        if (c1830g.m3776b()) {
            c1830g.f6118i.dismiss();
        }
        return true;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: f */
    public final boolean mo3721f() {
        int i;
        ArrayList arrayList;
        int i3;
        boolean z2;
        MenuC1668m menuC1668m = this.f6363d;
        if (menuC1668m != null) {
            arrayList = menuC1668m.m3759l();
            i = arrayList.size();
        } else {
            i = 0;
            arrayList = null;
        }
        int i4 = this.f6376q;
        int i5 = this.f6375p;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.f6368i;
        int i6 = 0;
        boolean z3 = false;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i3 = 2;
            z2 = true;
            if (i6 >= i) {
                break;
            }
            C1670o c1670o = (C1670o) arrayList.get(i6);
            int i9 = c1670o.f6096y;
            if ((i9 & 2) == 2) {
                i7++;
            } else if ((i9 & 1) == 1) {
                i8++;
            } else {
                z3 = true;
            }
            if (this.f6377r && c1670o.f6071C) {
                i4 = 0;
            }
            i6++;
        }
        if (this.f6372m && (z3 || i8 + i7 > i4)) {
            i4--;
        }
        int i10 = i4 - i7;
        SparseBooleanArray sparseBooleanArray = this.f6378s;
        sparseBooleanArray.clear();
        int i11 = 0;
        int i12 = 0;
        while (i11 < i) {
            C1670o c1670o2 = (C1670o) arrayList.get(i11);
            int i13 = c1670o2.f6096y;
            boolean z4 = (i13 & 2) == i3 ? z2 : false;
            int i14 = c1670o2.f6073b;
            if (z4) {
                View m4096b = m4096b(c1670o2, null, viewGroup);
                m4096b.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = m4096b.getMeasuredWidth();
                i5 -= measuredWidth;
                if (i12 == 0) {
                    i12 = measuredWidth;
                }
                if (i14 != 0) {
                    sparseBooleanArray.put(i14, z2);
                }
                c1670o2.m3772g(z2);
            } else if ((i13 & 1) == z2) {
                boolean z5 = sparseBooleanArray.get(i14);
                boolean z6 = ((i10 > 0 || z5) && i5 > 0) ? z2 : false;
                if (z6) {
                    View m4096b2 = m4096b(c1670o2, null, viewGroup);
                    m4096b2.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = m4096b2.getMeasuredWidth();
                    i5 -= measuredWidth2;
                    if (i12 == 0) {
                        i12 = measuredWidth2;
                    }
                    z6 &= i5 + i12 > 0;
                }
                if (z6 && i14 != 0) {
                    sparseBooleanArray.put(i14, true);
                } else if (z5) {
                    sparseBooleanArray.put(i14, false);
                    for (int i15 = 0; i15 < i11; i15++) {
                        C1670o c1670o3 = (C1670o) arrayList.get(i15);
                        if (c1670o3.f6073b == i14) {
                            if (c1670o3.m3771f()) {
                                i10++;
                            }
                            c1670o3.m3772g(false);
                        }
                    }
                }
                if (z6) {
                    i10--;
                }
                c1670o2.m3772g(z6);
            } else {
                c1670o2.m3772g(false);
                i11++;
                i3 = 2;
                z2 = true;
            }
            i11++;
            i3 = 2;
            z2 = true;
        }
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p138m.InterfaceC1680y
    /* renamed from: g */
    public final boolean mo3722g(SubMenuC1655E subMenuC1655E) {
        boolean z2;
        if (!subMenuC1655E.hasVisibleItems()) {
            return false;
        }
        SubMenuC1655E subMenuC1655E2 = subMenuC1655E;
        while (true) {
            MenuC1668m menuC1668m = subMenuC1655E2.f5974z;
            if (menuC1668m == this.f6363d) {
                break;
            }
            subMenuC1655E2 = (SubMenuC1655E) menuC1668m;
        }
        ViewGroup viewGroup = (ViewGroup) this.f6368i;
        View view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof InterfaceC1681z) && ((InterfaceC1681z) childAt).getItemData() == subMenuC1655E2.f5973A) {
                    view = childAt;
                    break;
                }
                i++;
            }
        }
        if (view == null) {
            return false;
        }
        subMenuC1655E.f5973A.getClass();
        int size = subMenuC1655E.f6047f.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                z2 = false;
                break;
            }
            MenuItem item = subMenuC1655E.getItem(i3);
            if (item.isVisible() && item.getIcon() != null) {
                z2 = true;
                break;
            }
            i3++;
        }
        C1830g c1830g = new C1830g(this, this.f6362c, subMenuC1655E, view);
        this.f6380u = c1830g;
        c1830g.f6116g = z2;
        AbstractC1676u abstractC1676u = c1830g.f6118i;
        if (abstractC1676u != null) {
            abstractC1676u.mo3727o(z2);
        }
        C1830g c1830g2 = this.f6380u;
        if (!c1830g2.m3776b()) {
            if (c1830g2.f6114e == null) {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
            c1830g2.m3778d(0, 0, false, false);
        }
        InterfaceC1679x interfaceC1679x = this.f6365f;
        if (interfaceC1679x != null) {
            interfaceC1679x.mo3397b(subMenuC1655E);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p138m.InterfaceC1680y
    /* renamed from: h */
    public final void mo3723h() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.f6368i;
        ArrayList arrayList = null;
        boolean z2 = false;
        if (viewGroup != null) {
            MenuC1668m menuC1668m = this.f6363d;
            if (menuC1668m != null) {
                menuC1668m.m3758i();
                ArrayList m3759l = this.f6363d.m3759l();
                int size = m3759l.size();
                i = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    C1670o c1670o = (C1670o) m3759l.get(i3);
                    if (c1670o.m3771f()) {
                        View childAt = viewGroup.getChildAt(i);
                        C1670o itemData = childAt instanceof InterfaceC1681z ? ((InterfaceC1681z) childAt).getItemData() : null;
                        View m4096b = m4096b(c1670o, childAt, viewGroup);
                        if (c1670o != itemData) {
                            m4096b.setPressed(false);
                            m4096b.jumpDrawablesToCurrentState();
                        }
                        if (m4096b != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) m4096b.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(m4096b);
                            }
                            ((ViewGroup) this.f6368i).addView(m4096b, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.f6369j) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.f6368i).requestLayout();
        MenuC1668m menuC1668m2 = this.f6363d;
        if (menuC1668m2 != null) {
            menuC1668m2.m3758i();
            ArrayList arrayList2 = menuC1668m2.f6050i;
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                ActionProviderVisibilityListenerC1671p actionProviderVisibilityListenerC1671p = ((C1670o) arrayList2.get(i4)).f6069A;
            }
        }
        MenuC1668m menuC1668m3 = this.f6363d;
        if (menuC1668m3 != null) {
            menuC1668m3.m3758i();
            arrayList = menuC1668m3.f6051j;
        }
        if (this.f6372m && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z2 = !((C1670o) arrayList.get(0)).f6071C;
            } else if (size3 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.f6369j == null) {
                this.f6369j = new C1838j(this, this.f6361b);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f6369j.getParent();
            if (viewGroup3 != this.f6368i) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f6369j);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f6368i;
                C1838j c1838j = this.f6369j;
                actionMenuView.getClass();
                C1844m m2114j = ActionMenuView.m2114j();
                m2114j.f6387a = true;
                actionMenuView.addView(c1838j, m2114j);
            }
        } else {
            C1838j c1838j2 = this.f6369j;
            if (c1838j2 != null) {
                Object parent = c1838j2.getParent();
                Object obj = this.f6368i;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f6369j);
                }
            }
        }
        ((ActionMenuView) this.f6368i).setOverflowReserved(this.f6372m);
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: i */
    public final void mo3724i(InterfaceC1679x interfaceC1679x) {
        throw null;
    }

    /* renamed from: j */
    public final boolean m4098j() {
        C1830g c1830g = this.f6379t;
        return c1830g != null && c1830g.m3776b();
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: k */
    public final boolean mo3750k(C1670o c1670o) {
        return false;
    }

    /* renamed from: l */
    public final boolean m4099l() {
        MenuC1668m menuC1668m;
        if (!this.f6372m || m4098j() || (menuC1668m = this.f6363d) == null || this.f6368i == null || this.f6381v != null) {
            return false;
        }
        menuC1668m.m3758i();
        if (menuC1668m.f6051j.isEmpty()) {
            return false;
        }
        RunnableC1836i runnableC1836i = new RunnableC1836i(this, new C1830g(this, this.f6362c, this.f6363d, this.f6369j));
        this.f6381v = runnableC1836i;
        ((View) this.f6368i).post(runnableC1836i);
        return true;
    }
}
