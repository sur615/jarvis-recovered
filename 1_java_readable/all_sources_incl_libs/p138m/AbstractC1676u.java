package p138m;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* renamed from: m.u */
/* loaded from: classes.dex */
public abstract class AbstractC1676u implements InterfaceC1653C, InterfaceC1680y, AdapterView.OnItemClickListener {

    /* renamed from: b */
    public Rect f6108b;

    /* renamed from: m */
    public static int m3773m(ListAdapter listAdapter, Context context, int i) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i3 = 0;
        int i4 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i5 = 0; i5 < count; i5++) {
            int itemViewType = listAdapter.getItemViewType(i5);
            if (itemViewType != i4) {
                view = null;
                i4 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i5, view, frameLayout);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i) {
                return i;
            }
            if (measuredWidth > i3) {
                i3 = measuredWidth;
            }
        }
        return i3;
    }

    /* renamed from: u */
    public static boolean m3774u(MenuC1668m menuC1668m) {
        int size = menuC1668m.f6047f.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = menuC1668m.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: c */
    public final boolean mo3748c(C1670o c1670o) {
        return false;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: d */
    public final void mo3749d(Context context, MenuC1668m menuC1668m) {
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: k */
    public final boolean mo3750k(C1670o c1670o) {
        return false;
    }

    /* renamed from: l */
    public abstract void mo3725l(MenuC1668m menuC1668m);

    /* renamed from: n */
    public abstract void mo3726n(View view);

    /* renamed from: o */
    public abstract void mo3727o(boolean z2);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (C1665j) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C1665j) listAdapter).f6035a.m3761q((MenuItem) listAdapter.getItem(i), this, !(this instanceof ViewOnKeyListenerC1662g) ? 0 : 4);
    }

    /* renamed from: p */
    public abstract void mo3728p(int i);

    /* renamed from: q */
    public abstract void mo3729q(int i);

    /* renamed from: r */
    public abstract void mo3730r(PopupWindow.OnDismissListener onDismissListener);

    /* renamed from: s */
    public abstract void mo3731s(boolean z2);

    /* renamed from: t */
    public abstract void mo3732t(int i);
}
