package p141n;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import p134l.InterfaceC1563b;
import p138m.C1670o;
import p138m.C1672q;
import p138m.InterfaceC1680y;
import p138m.MenuC1668m;
import p138m.SubMenuC1655E;

/* renamed from: n.X0 */
/* loaded from: classes.dex */
public final class C1807X0 implements InterfaceC1680y {

    /* renamed from: b */
    public MenuC1668m f6291b;

    /* renamed from: c */
    public C1670o f6292c;

    /* renamed from: d */
    public final /* synthetic */ Toolbar f6293d;

    public C1807X0(Toolbar toolbar) {
        this.f6293d = toolbar;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: a */
    public final void mo3720a(MenuC1668m menuC1668m, boolean z2) {
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: c */
    public final boolean mo3748c(C1670o c1670o) {
        Toolbar toolbar = this.f6293d;
        toolbar.m2131c();
        ViewParent parent = toolbar.f3451i.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f3451i);
            }
            toolbar.addView(toolbar.f3451i);
        }
        View actionView = c1670o.getActionView();
        toolbar.f3452j = actionView;
        this.f6292c = c1670o;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f3452j);
            }
            C1809Y0 m2125h = Toolbar.m2125h();
            m2125h.f6295a = (toolbar.f3457o & 112) | 8388611;
            m2125h.f6296b = 2;
            toolbar.f3452j.setLayoutParams(m2125h);
            toolbar.addView(toolbar.f3452j);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((C1809Y0) childAt.getLayoutParams()).f6296b != 2 && childAt != toolbar.f3444b) {
                toolbar.removeViewAt(childCount);
                toolbar.f3431F.add(childAt);
            }
        }
        toolbar.requestLayout();
        c1670o.f6071C = true;
        c1670o.f6085n.m3760p(false);
        KeyEvent.Callback callback = toolbar.f3452j;
        if (callback instanceof InterfaceC1563b) {
            ((C1672q) ((InterfaceC1563b) callback)).f6101b.onActionViewExpanded();
        }
        toolbar.m2145u();
        return true;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: d */
    public final void mo3749d(Context context, MenuC1668m menuC1668m) {
        C1670o c1670o;
        MenuC1668m menuC1668m2 = this.f6291b;
        if (menuC1668m2 != null && (c1670o = this.f6292c) != null) {
            menuC1668m2.mo3733d(c1670o);
        }
        this.f6291b = menuC1668m;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: f */
    public final boolean mo3721f() {
        return false;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: g */
    public final boolean mo3722g(SubMenuC1655E subMenuC1655E) {
        return false;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: h */
    public final void mo3723h() {
        if (this.f6292c != null) {
            MenuC1668m menuC1668m = this.f6291b;
            if (menuC1668m != null) {
                int size = menuC1668m.f6047f.size();
                for (int i = 0; i < size; i++) {
                    if (this.f6291b.getItem(i) == this.f6292c) {
                        return;
                    }
                }
            }
            mo3750k(this.f6292c);
        }
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: k */
    public final boolean mo3750k(C1670o c1670o) {
        Toolbar toolbar = this.f6293d;
        KeyEvent.Callback callback = toolbar.f3452j;
        if (callback instanceof InterfaceC1563b) {
            ((C1672q) ((InterfaceC1563b) callback)).f6101b.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f3452j);
        toolbar.removeView(toolbar.f3451i);
        toolbar.f3452j = null;
        ArrayList arrayList = toolbar.f3431F;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f6292c = null;
        toolbar.requestLayout();
        c1670o.f6071C = false;
        c1670o.f6085n.m3760p(false);
        toolbar.m2145u();
        return true;
    }
}
