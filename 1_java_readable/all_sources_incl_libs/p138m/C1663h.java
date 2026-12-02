package p138m;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.jarvis.assistant.R;
import java.util.ArrayList;

/* renamed from: m.h */
/* loaded from: classes.dex */
public final class C1663h extends BaseAdapter {

    /* renamed from: a */
    public int f6027a = -1;

    /* renamed from: b */
    public final /* synthetic */ C1664i f6028b;

    public C1663h(C1664i c1664i) {
        this.f6028b = c1664i;
        m3746a();
    }

    /* renamed from: a */
    public final void m3746a() {
        MenuC1668m menuC1668m = this.f6028b.f6031d;
        C1670o c1670o = menuC1668m.f6063v;
        if (c1670o != null) {
            menuC1668m.m3758i();
            ArrayList arrayList = menuC1668m.f6051j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((C1670o) arrayList.get(i)) == c1670o) {
                    this.f6027a = i;
                    return;
                }
            }
        }
        this.f6027a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C1670o getItem(int i) {
        C1664i c1664i = this.f6028b;
        MenuC1668m menuC1668m = c1664i.f6031d;
        menuC1668m.m3758i();
        ArrayList arrayList = menuC1668m.f6051j;
        c1664i.getClass();
        int i3 = this.f6027a;
        if (i3 >= 0 && i >= i3) {
            i++;
        }
        return (C1670o) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        C1664i c1664i = this.f6028b;
        MenuC1668m menuC1668m = c1664i.f6031d;
        menuC1668m.m3758i();
        int size = menuC1668m.f6051j.size();
        c1664i.getClass();
        return this.f6027a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f6028b.f6030c.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((InterfaceC1681z) view).mo2093b(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m3746a();
        super.notifyDataSetChanged();
    }
}
