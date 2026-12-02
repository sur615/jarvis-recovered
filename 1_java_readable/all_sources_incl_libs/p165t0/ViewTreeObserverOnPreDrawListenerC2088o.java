package p165t0;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import p004B.C0040j;
import p161s.C2012b;
import p161s.C2015e;

/* renamed from: t0.o */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC2088o implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: b */
    public AbstractC2085l f6981b;

    /* renamed from: c */
    public FrameLayout f6982c;

    /* JADX WARN: Removed duplicated region for block: B:117:0x01e7 A[EDGE_INSN: B:117:0x01e7->B:118:0x01e7 BREAK  A[LOOP:1: B:17:0x0088->B:29:0x01dd], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008d  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onPreDraw() {
        ArrayList arrayList;
        AbstractC2085l abstractC2085l;
        int i;
        C2012b c2012b;
        C2012b c2012b2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        int i6;
        C2082i c2082i;
        View view;
        AbstractC2085l abstractC2085l2;
        C2093t c2093t;
        View view2;
        AbstractC2085l abstractC2085l3;
        FrameLayout frameLayout = this.f6982c;
        frameLayout.getViewTreeObserver().removeOnPreDrawListener(this);
        frameLayout.removeOnAttachStateChangeListener(this);
        ArrayList arrayList2 = AbstractC2089p.f6985c;
        FrameLayout frameLayout2 = this.f6982c;
        int i7 = 1;
        if (!arrayList2.remove(frameLayout2)) {
            return true;
        }
        C2012b m4386b = AbstractC2089p.m4386b();
        Long l3 = null;
        ArrayList arrayList3 = (ArrayList) m4386b.getOrDefault(frameLayout2, null);
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            m4386b.put(frameLayout2, arrayList3);
        } else if (arrayList3.size() > 0) {
            arrayList = new ArrayList(arrayList3);
            abstractC2085l = this.f6981b;
            arrayList3.add(abstractC2085l);
            abstractC2085l.m4375a(new C2087n(this, m4386b));
            i = 0;
            abstractC2085l.m4377h(frameLayout2, false);
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((AbstractC2085l) it.next()).mo4359y(frameLayout2);
                }
            }
            abstractC2085l.f6967l = new ArrayList();
            abstractC2085l.f6968m = new ArrayList();
            C0040j c0040j = abstractC2085l.f6963h;
            C0040j c0040j2 = abstractC2085l.f6964i;
            c2012b = new C2012b((C2012b) c0040j.f117b);
            c2012b2 = new C2012b((C2012b) c0040j2.f117b);
            i3 = 0;
            while (true) {
                iArr = abstractC2085l.f6966k;
                if (i3 < iArr.length) {
                    break;
                }
                int i8 = iArr[i3];
                if (i8 == i7) {
                    abstractC2085l2 = abstractC2085l;
                    for (int i9 = c2012b.f6769d - 1; i9 >= 0; i9--) {
                        View view3 = (View) c2012b.m4256h(i9);
                        if (view3 != null && abstractC2085l2.m4383t(view3) && (c2093t = (C2093t) c2012b2.remove(view3)) != null && abstractC2085l2.m4383t(c2093t.f6990b)) {
                            abstractC2085l2.f6967l.add((C2093t) c2012b.m4257i(i9));
                            abstractC2085l2.f6968m.add(c2093t);
                        }
                    }
                } else if (i8 == 2) {
                    abstractC2085l2 = abstractC2085l;
                    C2012b c2012b3 = (C2012b) c0040j.f120e;
                    int i10 = c2012b3.f6769d;
                    for (int i11 = 0; i11 < i10; i11++) {
                        View view4 = (View) c2012b3.m4258j(i11);
                        if (view4 != null && abstractC2085l2.m4383t(view4)) {
                            View view5 = (View) ((C2012b) c0040j2.f120e).getOrDefault(c2012b3.m4256h(i11), null);
                            if (view5 != null && abstractC2085l2.m4383t(view5)) {
                                C2093t c2093t2 = (C2093t) c2012b.getOrDefault(view4, null);
                                C2093t c2093t3 = (C2093t) c2012b2.getOrDefault(view5, null);
                                if (c2093t2 != null && c2093t3 != null) {
                                    abstractC2085l2.f6967l.add(c2093t2);
                                    abstractC2085l2.f6968m.add(c2093t3);
                                    c2012b.remove(view4);
                                    c2012b2.remove(view5);
                                }
                            }
                        }
                    }
                } else if (i8 != 3) {
                    if (i8 == 4) {
                        C2015e c2015e = (C2015e) c0040j.f119d;
                        int m4245f = c2015e.m4245f();
                        int i12 = i;
                        while (i12 < m4245f) {
                            View view6 = (View) c2015e.m4246g(i12);
                            if (view6 == null || !abstractC2085l.m4383t(view6)) {
                                abstractC2085l3 = abstractC2085l;
                            } else {
                                View view7 = (View) ((C2015e) c0040j2.f119d).m4242c(c2015e.m4243d(i12), l3);
                                abstractC2085l3 = abstractC2085l;
                                if (view7 != null && abstractC2085l3.m4383t(view7)) {
                                    C2093t c2093t4 = (C2093t) c2012b.getOrDefault(view6, l3);
                                    C2093t c2093t5 = (C2093t) c2012b2.getOrDefault(view7, l3);
                                    if (c2093t4 != null && c2093t5 != null) {
                                        abstractC2085l3.f6967l.add(c2093t4);
                                        abstractC2085l3.f6968m.add(c2093t5);
                                        c2012b.remove(view6);
                                        c2012b2.remove(view7);
                                    }
                                }
                            }
                            i12++;
                            abstractC2085l = abstractC2085l3;
                            l3 = null;
                        }
                    }
                    abstractC2085l2 = abstractC2085l;
                } else {
                    abstractC2085l2 = abstractC2085l;
                    SparseArray sparseArray = (SparseArray) c0040j.f118c;
                    SparseArray sparseArray2 = (SparseArray) c0040j2.f118c;
                    int size = sparseArray.size();
                    for (int i13 = 0; i13 < size; i13++) {
                        View view8 = (View) sparseArray.valueAt(i13);
                        if (view8 != null && abstractC2085l2.m4383t(view8) && (view2 = (View) sparseArray2.get(sparseArray.keyAt(i13))) != null && abstractC2085l2.m4383t(view2)) {
                            C2093t c2093t6 = (C2093t) c2012b.getOrDefault(view8, null);
                            C2093t c2093t7 = (C2093t) c2012b2.getOrDefault(view2, null);
                            if (c2093t6 != null && c2093t7 != null) {
                                abstractC2085l2.f6967l.add(c2093t6);
                                abstractC2085l2.f6968m.add(c2093t7);
                                c2012b.remove(view8);
                                c2012b2.remove(view2);
                            }
                        }
                    }
                }
                i3++;
                abstractC2085l = abstractC2085l2;
                i = 0;
                l3 = null;
                i7 = 1;
            }
            AbstractC2085l abstractC2085l4 = abstractC2085l;
            for (i4 = 0; i4 < c2012b.f6769d; i4++) {
                C2093t c2093t8 = (C2093t) c2012b.m4258j(i4);
                if (abstractC2085l4.m4383t(c2093t8.f6990b)) {
                    abstractC2085l4.f6967l.add(c2093t8);
                    abstractC2085l4.f6968m.add(null);
                }
            }
            for (i5 = 0; i5 < c2012b2.f6769d; i5++) {
                C2093t c2093t9 = (C2093t) c2012b2.m4258j(i5);
                if (abstractC2085l4.m4383t(c2093t9.f6990b)) {
                    abstractC2085l4.f6968m.add(c2093t9);
                    abstractC2085l4.f6967l.add(null);
                }
            }
            C2012b m4372p = AbstractC2085l.m4372p();
            int i14 = m4372p.f6769d;
            WindowId windowId = frameLayout2.getWindowId();
            for (i6 = i14 - 1; i6 >= 0; i6--) {
                Animator animator = (Animator) m4372p.m4256h(i6);
                if (animator != null && (c2082i = (C2082i) m4372p.getOrDefault(animator, null)) != null && (view = c2082i.f6942a) != null && windowId.equals(c2082i.f6945d)) {
                    C2093t m4382r = abstractC2085l4.m4382r(view, true);
                    C2093t m4380n = abstractC2085l4.m4380n(view, true);
                    if (m4382r == null && m4380n == null) {
                        m4380n = (C2093t) ((C2012b) abstractC2085l4.f6964i.f117b).getOrDefault(view, null);
                    }
                    if (m4382r != null || m4380n != null) {
                        C2093t c2093t10 = c2082i.f6944c;
                        AbstractC2085l abstractC2085l5 = c2082i.f6946e;
                        if (abstractC2085l5.mo4369s(c2093t10, m4380n)) {
                            abstractC2085l5.m4381o().getClass();
                            if (animator.isRunning() || animator.isStarted()) {
                                animator.cancel();
                            } else {
                                m4372p.remove(animator);
                            }
                        }
                    }
                }
            }
            abstractC2085l4.mo4356l(frameLayout2, abstractC2085l4.f6963h, abstractC2085l4.f6964i, abstractC2085l4.f6967l, abstractC2085l4.f6968m);
            abstractC2085l4.mo4360z();
            return true;
        }
        arrayList = null;
        abstractC2085l = this.f6981b;
        arrayList3.add(abstractC2085l);
        abstractC2085l.m4375a(new C2087n(this, m4386b));
        i = 0;
        abstractC2085l.m4377h(frameLayout2, false);
        if (arrayList != null) {
        }
        abstractC2085l.f6967l = new ArrayList();
        abstractC2085l.f6968m = new ArrayList();
        C0040j c0040j3 = abstractC2085l.f6963h;
        C0040j c0040j22 = abstractC2085l.f6964i;
        c2012b = new C2012b((C2012b) c0040j3.f117b);
        c2012b2 = new C2012b((C2012b) c0040j22.f117b);
        i3 = 0;
        while (true) {
            iArr = abstractC2085l.f6966k;
            if (i3 < iArr.length) {
            }
            i3++;
            abstractC2085l = abstractC2085l2;
            i = 0;
            l3 = null;
            i7 = 1;
        }
        AbstractC2085l abstractC2085l42 = abstractC2085l;
        while (i4 < c2012b.f6769d) {
        }
        while (i5 < c2012b2.f6769d) {
        }
        C2012b m4372p2 = AbstractC2085l.m4372p();
        int i142 = m4372p2.f6769d;
        WindowId windowId2 = frameLayout2.getWindowId();
        while (i6 >= 0) {
        }
        abstractC2085l42.mo4356l(frameLayout2, abstractC2085l42.f6963h, abstractC2085l42.f6964i, abstractC2085l42.f6967l, abstractC2085l42.f6968m);
        abstractC2085l42.mo4360z();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        FrameLayout frameLayout = this.f6982c;
        frameLayout.getViewTreeObserver().removeOnPreDrawListener(this);
        frameLayout.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = AbstractC2089p.f6985c;
        FrameLayout frameLayout2 = this.f6982c;
        arrayList.remove(frameLayout2);
        ArrayList arrayList2 = (ArrayList) AbstractC2089p.m4386b().getOrDefault(frameLayout2, null);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((AbstractC2085l) it.next()).mo4359y(frameLayout2);
            }
        }
        this.f6981b.m4378i(true);
    }
}
