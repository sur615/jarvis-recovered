package p135l0;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p055P.AbstractC0521P;

/* renamed from: l0.K */
/* loaded from: classes.dex */
public final class RunnableC1585K implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f5660b;

    /* renamed from: c */
    public final /* synthetic */ RecyclerView f5661c;

    public /* synthetic */ RunnableC1585K(RecyclerView recyclerView, int i) {
        this.f5660b = i;
        this.f5661c = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f5661c;
        switch (this.f5660b) {
            case 0:
                if (recyclerView.f3781v && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.f3777t) {
                        recyclerView.requestLayout();
                        break;
                    } else if (!recyclerView.f3787y) {
                        recyclerView.m2381p();
                        break;
                    } else {
                        recyclerView.f3785x = true;
                        break;
                    }
                }
                break;
            default:
                AbstractC1591Q abstractC1591Q = recyclerView.f3729M;
                if (abstractC1591Q != null) {
                    C1628o c1628o = (C1628o) abstractC1591Q;
                    ArrayList arrayList = c1628o.f5835h;
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = c1628o.f5837j;
                    boolean isEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = c1628o.f5838k;
                    boolean isEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = c1628o.f5836i;
                    boolean isEmpty4 = arrayList4.isEmpty();
                    if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            long j = c1628o.f5669d;
                            if (hasNext) {
                                AbstractC1623l0 abstractC1623l0 = (AbstractC1623l0) it.next();
                                View view = abstractC1623l0.f5799a;
                                ViewPropertyAnimator animate = view.animate();
                                c1628o.f5844q.add(abstractC1623l0);
                                animate.setDuration(j).alpha(0.0f).setListener(new C1618j(c1628o, abstractC1623l0, animate, view)).start();
                                it = it;
                            } else {
                                arrayList.clear();
                                if (!isEmpty2) {
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.addAll(arrayList2);
                                    c1628o.f5840m.add(arrayList5);
                                    arrayList2.clear();
                                    RunnableC1616i runnableC1616i = new RunnableC1616i(c1628o, arrayList5, 0);
                                    if (isEmpty) {
                                        runnableC1616i.run();
                                    } else {
                                        View view2 = ((C1626n) arrayList5.get(0)).f5826a.f5799a;
                                        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                                        view2.postOnAnimationDelayed(runnableC1616i, j);
                                    }
                                }
                                if (!isEmpty3) {
                                    ArrayList arrayList6 = new ArrayList();
                                    arrayList6.addAll(arrayList3);
                                    c1628o.f5841n.add(arrayList6);
                                    arrayList3.clear();
                                    RunnableC1616i runnableC1616i2 = new RunnableC1616i(c1628o, arrayList6, 1);
                                    if (isEmpty) {
                                        runnableC1616i2.run();
                                    } else {
                                        View view3 = ((C1624m) arrayList6.get(0)).f5818a.f5799a;
                                        WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
                                        view3.postOnAnimationDelayed(runnableC1616i2, j);
                                    }
                                }
                                if (!isEmpty4) {
                                    ArrayList arrayList7 = new ArrayList();
                                    arrayList7.addAll(arrayList4);
                                    c1628o.f5839l.add(arrayList7);
                                    arrayList4.clear();
                                    RunnableC1616i runnableC1616i3 = new RunnableC1616i(c1628o, arrayList7, 2);
                                    if (isEmpty && isEmpty2 && isEmpty3) {
                                        runnableC1616i3.run();
                                    } else {
                                        if (isEmpty) {
                                            j = 0;
                                        }
                                        long max = Math.max(!isEmpty2 ? c1628o.f5670e : 0L, isEmpty3 ? 0L : c1628o.f5671f) + j;
                                        View view4 = ((AbstractC1623l0) arrayList7.get(0)).f5799a;
                                        WeakHashMap weakHashMap3 = AbstractC0521P.f1916a;
                                        view4.postOnAnimationDelayed(runnableC1616i3, max);
                                    }
                                }
                            }
                        }
                    }
                }
                recyclerView.f3766n0 = false;
                break;
        }
    }
}
