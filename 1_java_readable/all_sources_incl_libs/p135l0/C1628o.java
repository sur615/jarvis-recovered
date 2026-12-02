package p135l0;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import p055P.C0559o;

/* renamed from: l0.o */
/* loaded from: classes.dex */
public final class C1628o extends AbstractC1591Q {

    /* renamed from: s */
    public static TimeInterpolator f5833s;

    /* renamed from: g */
    public boolean f5834g;

    /* renamed from: h */
    public ArrayList f5835h;

    /* renamed from: i */
    public ArrayList f5836i;

    /* renamed from: j */
    public ArrayList f5837j;

    /* renamed from: k */
    public ArrayList f5838k;

    /* renamed from: l */
    public ArrayList f5839l;

    /* renamed from: m */
    public ArrayList f5840m;

    /* renamed from: n */
    public ArrayList f5841n;

    /* renamed from: o */
    public ArrayList f5842o;

    /* renamed from: p */
    public ArrayList f5843p;

    /* renamed from: q */
    public ArrayList f5844q;

    /* renamed from: r */
    public ArrayList f5845r;

    /* renamed from: h */
    public static void m3688h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((AbstractC1623l0) arrayList.get(size)).f5799a.animate().cancel();
        }
    }

    @Override // p135l0.AbstractC1591Q
    /* renamed from: a */
    public final boolean mo3558a(AbstractC1623l0 abstractC1623l0, AbstractC1623l0 abstractC1623l02, C0559o c0559o, C0559o c0559o2) {
        int i;
        int i3;
        int i4 = c0559o.f1992a;
        int i5 = c0559o.f1993b;
        if (abstractC1623l02.m3686p()) {
            int i6 = c0559o.f1992a;
            i3 = c0559o.f1993b;
            i = i6;
        } else {
            i = c0559o2.f1992a;
            i3 = c0559o2.f1993b;
        }
        if (abstractC1623l0 == abstractC1623l02) {
            return m3689g(abstractC1623l0, i4, i5, i, i3);
        }
        View view = abstractC1623l0.f5799a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        m3693l(abstractC1623l0);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        m3693l(abstractC1623l02);
        float f3 = -((int) ((i - i4) - translationX));
        View view2 = abstractC1623l02.f5799a;
        view2.setTranslationX(f3);
        view2.setTranslationY(-((int) ((i3 - i5) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.f5838k;
        C1624m c1624m = new C1624m();
        c1624m.f5818a = abstractC1623l0;
        c1624m.f5819b = abstractC1623l02;
        c1624m.f5820c = i4;
        c1624m.f5821d = i5;
        c1624m.f5822e = i;
        c1624m.f5823f = i3;
        arrayList.add(c1624m);
        return true;
    }

    @Override // p135l0.AbstractC1591Q
    /* renamed from: d */
    public final void mo3560d(AbstractC1623l0 abstractC1623l0) {
        View view = abstractC1623l0.f5799a;
        view.animate().cancel();
        ArrayList arrayList = this.f5837j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((C1626n) arrayList.get(size)).f5826a == abstractC1623l0) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m3559c(abstractC1623l0);
                arrayList.remove(size);
            }
        }
        m3691j(this.f5838k, abstractC1623l0);
        if (this.f5835h.remove(abstractC1623l0)) {
            view.setAlpha(1.0f);
            m3559c(abstractC1623l0);
        }
        if (this.f5836i.remove(abstractC1623l0)) {
            view.setAlpha(1.0f);
            m3559c(abstractC1623l0);
        }
        ArrayList arrayList2 = this.f5841n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            m3691j(arrayList3, abstractC1623l0);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.f5840m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((C1626n) arrayList5.get(size4)).f5826a == abstractC1623l0) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m3559c(abstractC1623l0);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.f5839l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(abstractC1623l0)) {
                view.setAlpha(1.0f);
                m3559c(abstractC1623l0);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f5844q.remove(abstractC1623l0);
        this.f5842o.remove(abstractC1623l0);
        this.f5845r.remove(abstractC1623l0);
        this.f5843p.remove(abstractC1623l0);
        m3690i();
    }

    @Override // p135l0.AbstractC1591Q
    /* renamed from: e */
    public final void mo3561e() {
        ArrayList arrayList = this.f5837j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C1626n c1626n = (C1626n) arrayList.get(size);
            View view = c1626n.f5826a.f5799a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m3559c(c1626n.f5826a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f5835h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            m3559c((AbstractC1623l0) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f5836i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            AbstractC1623l0 abstractC1623l0 = (AbstractC1623l0) arrayList3.get(size3);
            abstractC1623l0.f5799a.setAlpha(1.0f);
            m3559c(abstractC1623l0);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f5838k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            C1624m c1624m = (C1624m) arrayList4.get(size4);
            AbstractC1623l0 abstractC1623l02 = c1624m.f5818a;
            if (abstractC1623l02 != null) {
                m3692k(c1624m, abstractC1623l02);
            }
            AbstractC1623l0 abstractC1623l03 = c1624m.f5819b;
            if (abstractC1623l03 != null) {
                m3692k(c1624m, abstractC1623l03);
            }
        }
        arrayList4.clear();
        if (mo3562f()) {
            ArrayList arrayList5 = this.f5840m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    C1626n c1626n2 = (C1626n) arrayList6.get(size6);
                    View view2 = c1626n2.f5826a.f5799a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m3559c(c1626n2.f5826a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.f5839l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    AbstractC1623l0 abstractC1623l04 = (AbstractC1623l0) arrayList8.get(size8);
                    abstractC1623l04.f5799a.setAlpha(1.0f);
                    m3559c(abstractC1623l04);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.f5841n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    C1624m c1624m2 = (C1624m) arrayList10.get(size10);
                    AbstractC1623l0 abstractC1623l05 = c1624m2.f5818a;
                    if (abstractC1623l05 != null) {
                        m3692k(c1624m2, abstractC1623l05);
                    }
                    AbstractC1623l0 abstractC1623l06 = c1624m2.f5819b;
                    if (abstractC1623l06 != null) {
                        m3692k(c1624m2, abstractC1623l06);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            m3688h(this.f5844q);
            m3688h(this.f5843p);
            m3688h(this.f5842o);
            m3688h(this.f5845r);
            ArrayList arrayList11 = this.f5667b;
            if (arrayList11.size() > 0) {
                arrayList11.get(0).getClass();
                throw new ClassCastException();
            }
            arrayList11.clear();
        }
    }

    @Override // p135l0.AbstractC1591Q
    /* renamed from: f */
    public final boolean mo3562f() {
        return (this.f5836i.isEmpty() && this.f5838k.isEmpty() && this.f5837j.isEmpty() && this.f5835h.isEmpty() && this.f5843p.isEmpty() && this.f5844q.isEmpty() && this.f5842o.isEmpty() && this.f5845r.isEmpty() && this.f5840m.isEmpty() && this.f5839l.isEmpty() && this.f5841n.isEmpty()) ? false : true;
    }

    /* renamed from: g */
    public final boolean m3689g(AbstractC1623l0 abstractC1623l0, int i, int i3, int i4, int i5) {
        View view = abstractC1623l0.f5799a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i3 + ((int) abstractC1623l0.f5799a.getTranslationY());
        m3693l(abstractC1623l0);
        int i6 = i4 - translationX;
        int i7 = i5 - translationY;
        if (i6 == 0 && i7 == 0) {
            m3559c(abstractC1623l0);
            return false;
        }
        if (i6 != 0) {
            view.setTranslationX(-i6);
        }
        if (i7 != 0) {
            view.setTranslationY(-i7);
        }
        ArrayList arrayList = this.f5837j;
        C1626n c1626n = new C1626n();
        c1626n.f5826a = abstractC1623l0;
        c1626n.f5827b = translationX;
        c1626n.f5828c = translationY;
        c1626n.f5829d = i4;
        c1626n.f5830e = i5;
        arrayList.add(c1626n);
        return true;
    }

    /* renamed from: i */
    public final void m3690i() {
        if (mo3562f()) {
            return;
        }
        ArrayList arrayList = this.f5667b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    /* renamed from: j */
    public final void m3691j(ArrayList arrayList, AbstractC1623l0 abstractC1623l0) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C1624m c1624m = (C1624m) arrayList.get(size);
            if (m3692k(c1624m, abstractC1623l0) && c1624m.f5818a == null && c1624m.f5819b == null) {
                arrayList.remove(c1624m);
            }
        }
    }

    /* renamed from: k */
    public final boolean m3692k(C1624m c1624m, AbstractC1623l0 abstractC1623l0) {
        if (c1624m.f5819b == abstractC1623l0) {
            c1624m.f5819b = null;
        } else {
            if (c1624m.f5818a != abstractC1623l0) {
                return false;
            }
            c1624m.f5818a = null;
        }
        abstractC1623l0.f5799a.setAlpha(1.0f);
        View view = abstractC1623l0.f5799a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        m3559c(abstractC1623l0);
        return true;
    }

    /* renamed from: l */
    public final void m3693l(AbstractC1623l0 abstractC1623l0) {
        if (f5833s == null) {
            f5833s = new ValueAnimator().getInterpolator();
        }
        abstractC1623l0.f5799a.animate().setInterpolator(f5833s);
        mo3560d(abstractC1623l0);
    }
}
