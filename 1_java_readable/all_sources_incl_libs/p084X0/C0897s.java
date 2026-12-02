package p084X0;

import android.view.View;
import android.widget.AdapterView;
import p141n.C1770E0;
import p141n.C1783L;
import p141n.C1789O;

/* renamed from: X0.s */
/* loaded from: classes.dex */
public final class C0897s implements AdapterView.OnItemClickListener {

    /* renamed from: b */
    public final /* synthetic */ int f3029b;

    /* renamed from: c */
    public final /* synthetic */ Object f3030c;

    public /* synthetic */ C0897s(int i, Object obj) {
        this.f3029b = i;
        this.f3030c = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Object item;
        switch (this.f3029b) {
            case 0:
                C0899u c0899u = (C0899u) this.f3030c;
                if (i < 0) {
                    C1770E0 c1770e0 = c0899u.f3034f;
                    item = !c1770e0.f6182A.isShowing() ? null : c1770e0.f6185d.getSelectedItem();
                } else {
                    item = c0899u.getAdapter().getItem(i);
                }
                C0899u.m1836a(c0899u, item);
                AdapterView.OnItemClickListener onItemClickListener = c0899u.getOnItemClickListener();
                C1770E0 c1770e02 = c0899u.f3034f;
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        view = c1770e02.f6182A.isShowing() ? c1770e02.f6185d.getSelectedView() : null;
                        i = !c1770e02.f6182A.isShowing() ? -1 : c1770e02.f6185d.getSelectedItemPosition();
                        j = !c1770e02.f6182A.isShowing() ? Long.MIN_VALUE : c1770e02.f6185d.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(c1770e02.f6185d, view, i, j);
                }
                c1770e02.dismiss();
                break;
            default:
                C1783L c1783l = (C1783L) this.f3030c;
                c1783l.f6234H.setSelection(i);
                C1789O c1789o = c1783l.f6234H;
                if (c1789o.getOnItemClickListener() != null) {
                    c1789o.performItemClick(view, i, c1783l.f6231E.getItemId(i));
                }
                c1783l.dismiss();
                break;
        }
    }
}
