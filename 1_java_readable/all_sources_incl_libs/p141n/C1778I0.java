package p141n;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import p138m.C1665j;
import p138m.C1670o;
import p138m.MenuC1668m;

/* renamed from: n.I0 */
/* loaded from: classes.dex */
public final class C1778I0 extends C1855r0 {

    /* renamed from: n */
    public final int f6220n;

    /* renamed from: o */
    public final int f6221o;

    /* renamed from: p */
    public InterfaceC1772F0 f6222p;

    /* renamed from: q */
    public C1670o f6223q;

    public C1778I0(Context context, boolean z2) {
        super(context, z2);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f6220n = 21;
            this.f6221o = 22;
        } else {
            this.f6220n = 22;
            this.f6221o = 21;
        }
    }

    @Override // p141n.C1855r0, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C1665j c1665j;
        int i;
        int pointToPosition;
        int i3;
        if (this.f6222p != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                c1665j = (C1665j) headerViewListAdapter.getWrappedAdapter();
            } else {
                c1665j = (C1665j) adapter;
                i = 0;
            }
            C1670o item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i3 = pointToPosition - i) < 0 || i3 >= c1665j.getCount()) ? null : c1665j.getItem(i3);
            C1670o c1670o = this.f6223q;
            if (c1670o != item) {
                MenuC1668m menuC1668m = c1665j.f6035a;
                if (c1670o != null) {
                    this.f6222p.mo3644l(menuC1668m, c1670o);
                }
                this.f6223q = item;
                if (item != null) {
                    this.f6222p.mo3642g(menuC1668m, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.f6220n) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.f6221o) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (C1665j) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C1665j) adapter).f6035a.m3755c(false);
        return true;
    }

    public void setHoverListener(InterfaceC1772F0 interfaceC1772F0) {
        this.f6222p = interfaceC1772F0;
    }

    @Override // p141n.C1855r0, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
