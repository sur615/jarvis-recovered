package p138m;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import p017E0.C0178e;
import p120h.C1423b;
import p120h.DialogInterfaceC1427f;

/* renamed from: m.i */
/* loaded from: classes.dex */
public final class C1664i implements InterfaceC1680y, AdapterView.OnItemClickListener {

    /* renamed from: b */
    public Context f6029b;

    /* renamed from: c */
    public LayoutInflater f6030c;

    /* renamed from: d */
    public MenuC1668m f6031d;

    /* renamed from: e */
    public ExpandedMenuView f6032e;

    /* renamed from: f */
    public InterfaceC1679x f6033f;

    /* renamed from: g */
    public C1663h f6034g;

    public C1664i(ContextWrapper contextWrapper) {
        this.f6029b = contextWrapper;
        this.f6030c = LayoutInflater.from(contextWrapper);
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: a */
    public final void mo3720a(MenuC1668m menuC1668m, boolean z2) {
        InterfaceC1679x interfaceC1679x = this.f6033f;
        if (interfaceC1679x != null) {
            interfaceC1679x.mo3396a(menuC1668m, z2);
        }
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: c */
    public final boolean mo3748c(C1670o c1670o) {
        return false;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: d */
    public final void mo3749d(Context context, MenuC1668m menuC1668m) {
        if (this.f6029b != null) {
            this.f6029b = context;
            if (this.f6030c == null) {
                this.f6030c = LayoutInflater.from(context);
            }
        }
        this.f6031d = menuC1668m;
        C1663h c1663h = this.f6034g;
        if (c1663h != null) {
            c1663h.notifyDataSetChanged();
        }
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: f */
    public final boolean mo3721f() {
        return false;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: g */
    public final boolean mo3722g(SubMenuC1655E subMenuC1655E) {
        if (!subMenuC1655E.hasVisibleItems()) {
            return false;
        }
        DialogInterfaceOnKeyListenerC1669n dialogInterfaceOnKeyListenerC1669n = new DialogInterfaceOnKeyListenerC1669n();
        dialogInterfaceOnKeyListenerC1669n.f6066b = subMenuC1655E;
        Context context = subMenuC1655E.f6042a;
        C0178e c0178e = new C0178e(context);
        C1423b c1423b = (C1423b) c0178e.f654c;
        C1664i c1664i = new C1664i(c1423b.f5270a);
        dialogInterfaceOnKeyListenerC1669n.f6068d = c1664i;
        c1664i.f6033f = dialogInterfaceOnKeyListenerC1669n;
        subMenuC1655E.m3754b(c1664i, context);
        C1664i c1664i2 = dialogInterfaceOnKeyListenerC1669n.f6068d;
        if (c1664i2.f6034g == null) {
            c1664i2.f6034g = new C1663h(c1664i2);
        }
        c1423b.f5284o = c1664i2.f6034g;
        c1423b.f5285p = dialogInterfaceOnKeyListenerC1669n;
        View view = subMenuC1655E.f6056o;
        if (view != null) {
            c1423b.f5274e = view;
        } else {
            c1423b.f5272c = subMenuC1655E.f6055n;
            c1423b.f5273d = subMenuC1655E.f6054m;
        }
        c1423b.f5282m = dialogInterfaceOnKeyListenerC1669n;
        DialogInterfaceC1427f mo421a = c0178e.mo421a();
        dialogInterfaceOnKeyListenerC1669n.f6067c = mo421a;
        mo421a.setOnDismissListener(dialogInterfaceOnKeyListenerC1669n);
        WindowManager.LayoutParams attributes = dialogInterfaceOnKeyListenerC1669n.f6067c.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        dialogInterfaceOnKeyListenerC1669n.f6067c.show();
        InterfaceC1679x interfaceC1679x = this.f6033f;
        if (interfaceC1679x == null) {
            return true;
        }
        interfaceC1679x.mo3397b(subMenuC1655E);
        return true;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: h */
    public final void mo3723h() {
        C1663h c1663h = this.f6034g;
        if (c1663h != null) {
            c1663h.notifyDataSetChanged();
        }
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: i */
    public final void mo3724i(InterfaceC1679x interfaceC1679x) {
        throw null;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: k */
    public final boolean mo3750k(C1670o c1670o) {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.f6031d.m3761q(this.f6034g.getItem(i), this, 0);
    }
}
