package p138m;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* renamed from: m.j */
/* loaded from: classes.dex */
public final class C1665j extends BaseAdapter {

    /* renamed from: a */
    public final MenuC1668m f6035a;

    /* renamed from: b */
    public int f6036b = -1;

    /* renamed from: c */
    public boolean f6037c;

    /* renamed from: d */
    public final boolean f6038d;

    /* renamed from: e */
    public final LayoutInflater f6039e;

    /* renamed from: f */
    public final int f6040f;

    public C1665j(MenuC1668m menuC1668m, LayoutInflater layoutInflater, boolean z2, int i) {
        this.f6038d = z2;
        this.f6039e = layoutInflater;
        this.f6035a = menuC1668m;
        this.f6040f = i;
        m3751a();
    }

    /* renamed from: a */
    public final void m3751a() {
        MenuC1668m menuC1668m = this.f6035a;
        C1670o c1670o = menuC1668m.f6063v;
        if (c1670o != null) {
            menuC1668m.m3758i();
            ArrayList arrayList = menuC1668m.f6051j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((C1670o) arrayList.get(i)) == c1670o) {
                    this.f6036b = i;
                    return;
                }
            }
        }
        this.f6036b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C1670o getItem(int i) {
        ArrayList m3759l;
        MenuC1668m menuC1668m = this.f6035a;
        if (this.f6038d) {
            menuC1668m.m3758i();
            m3759l = menuC1668m.f6051j;
        } else {
            m3759l = menuC1668m.m3759l();
        }
        int i3 = this.f6036b;
        if (i3 >= 0 && i >= i3) {
            i++;
        }
        return (C1670o) m3759l.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList m3759l;
        MenuC1668m menuC1668m = this.f6035a;
        if (this.f6038d) {
            menuC1668m.m3758i();
            m3759l = menuC1668m.f6051j;
        } else {
            m3759l = menuC1668m.m3759l();
        }
        return this.f6036b < 0 ? m3759l.size() : m3759l.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z2 = false;
        if (view == null) {
            view = this.f6039e.inflate(this.f6040f, viewGroup, false);
        }
        int i3 = getItem(i).f6073b;
        int i4 = i - 1;
        int i5 = i4 >= 0 ? getItem(i4).f6073b : i3;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f6035a.mo3738m() && i3 != i5) {
            z2 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z2);
        InterfaceC1681z interfaceC1681z = (InterfaceC1681z) view;
        if (this.f6037c) {
            listMenuItemView.setForceShowIcon(true);
        }
        interfaceC1681z.mo2093b(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m3751a();
        super.notifyDataSetChanged();
    }
}
