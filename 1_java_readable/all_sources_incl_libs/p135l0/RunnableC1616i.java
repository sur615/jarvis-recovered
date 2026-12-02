package p135l0;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: l0.i */
/* loaded from: classes.dex */
public final class RunnableC1616i implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f5772b;

    /* renamed from: c */
    public final /* synthetic */ ArrayList f5773c;

    /* renamed from: d */
    public final /* synthetic */ C1628o f5774d;

    public /* synthetic */ RunnableC1616i(C1628o c1628o, ArrayList arrayList, int i) {
        this.f5772b = i;
        this.f5774d = c1628o;
        this.f5773c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it;
        switch (this.f5772b) {
            case 0:
                ArrayList arrayList = this.f5773c;
                Iterator it2 = arrayList.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    C1628o c1628o = this.f5774d;
                    if (!hasNext) {
                        arrayList.clear();
                        c1628o.f5840m.remove(arrayList);
                        break;
                    } else {
                        C1626n c1626n = (C1626n) it2.next();
                        AbstractC1623l0 abstractC1623l0 = c1626n.f5826a;
                        c1628o.getClass();
                        View view = abstractC1623l0.f5799a;
                        int i = c1626n.f5829d - c1626n.f5827b;
                        int i3 = c1626n.f5830e - c1626n.f5828c;
                        if (i != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i3 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator animate = view.animate();
                        c1628o.f5843p.add(abstractC1623l0);
                        animate.setDuration(c1628o.f5670e).setListener(new C1620k(c1628o, abstractC1623l0, i, view, i3, animate)).start();
                    }
                }
            case 1:
                ArrayList arrayList2 = this.f5773c;
                Iterator it3 = arrayList2.iterator();
                while (true) {
                    boolean hasNext2 = it3.hasNext();
                    C1628o c1628o2 = this.f5774d;
                    if (!hasNext2) {
                        arrayList2.clear();
                        c1628o2.f5841n.remove(arrayList2);
                        break;
                    } else {
                        C1624m c1624m = (C1624m) it3.next();
                        c1628o2.getClass();
                        AbstractC1623l0 abstractC1623l02 = c1624m.f5818a;
                        View view2 = abstractC1623l02 == null ? null : abstractC1623l02.f5799a;
                        AbstractC1623l0 abstractC1623l03 = c1624m.f5819b;
                        View view3 = abstractC1623l03 != null ? abstractC1623l03.f5799a : null;
                        ArrayList arrayList3 = c1628o2.f5845r;
                        long j = c1628o2.f5671f;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j);
                            arrayList3.add(c1624m.f5818a);
                            duration.translationX(c1624m.f5822e - c1624m.f5820c);
                            duration.translationY(c1624m.f5823f - c1624m.f5821d);
                            it = it3;
                            duration.alpha(0.0f).setListener(new C1622l(c1628o2, c1624m, duration, view2, 0)).start();
                        } else {
                            it = it3;
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator animate2 = view3.animate();
                            arrayList3.add(c1624m.f5819b);
                            animate2.translationX(0.0f).translationY(0.0f).setDuration(j).alpha(1.0f).setListener(new C1622l(c1628o2, c1624m, animate2, view3, 1)).start();
                        }
                        it3 = it;
                    }
                }
            default:
                ArrayList arrayList4 = this.f5773c;
                Iterator it4 = arrayList4.iterator();
                while (true) {
                    boolean hasNext3 = it4.hasNext();
                    C1628o c1628o3 = this.f5774d;
                    if (!hasNext3) {
                        arrayList4.clear();
                        c1628o3.f5839l.remove(arrayList4);
                        break;
                    } else {
                        AbstractC1623l0 abstractC1623l04 = (AbstractC1623l0) it4.next();
                        c1628o3.getClass();
                        View view4 = abstractC1623l04.f5799a;
                        ViewPropertyAnimator animate3 = view4.animate();
                        c1628o3.f5842o.add(abstractC1623l04);
                        animate3.alpha(1.0f).setDuration(c1628o3.f5668c).setListener(new C1618j(c1628o3, abstractC1623l04, view4, animate3)).start();
                    }
                }
        }
    }
}
