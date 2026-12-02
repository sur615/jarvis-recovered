package p165t0;

import android.animation.TimeInterpolator;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import p004B.C0040j;
import p070S2.AbstractC0730a;
import p127j0.C1501d;

/* renamed from: t0.a */
/* loaded from: classes.dex */
public final class C2074a extends AbstractC2085l {

    /* renamed from: B */
    public ArrayList f6918B;

    /* renamed from: C */
    public boolean f6919C;

    /* renamed from: D */
    public int f6920D;

    /* renamed from: E */
    public boolean f6921E;

    /* renamed from: F */
    public int f6922F;

    @Override // p165t0.AbstractC2085l
    /* renamed from: A */
    public final void mo4343A(long j) {
        ArrayList arrayList;
        this.f6959d = j;
        if (j < 0 || (arrayList = this.f6918B) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC2085l) this.f6918B.get(i)).mo4343A(j);
        }
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: B */
    public final void mo4344B(AbstractC0730a abstractC0730a) {
        this.f6922F |= 8;
        int size = this.f6918B.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC2085l) this.f6918B.get(i)).mo4344B(abstractC0730a);
        }
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: C */
    public final void mo4345C(TimeInterpolator timeInterpolator) {
        this.f6922F |= 1;
        ArrayList arrayList = this.f6918B;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((AbstractC2085l) this.f6918B.get(i)).mo4345C(timeInterpolator);
            }
        }
        this.f6960e = timeInterpolator;
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: D */
    public final void mo4346D(C1501d c1501d) {
        super.mo4346D(c1501d);
        this.f6922F |= 4;
        if (this.f6918B != null) {
            for (int i = 0; i < this.f6918B.size(); i++) {
                ((AbstractC2085l) this.f6918B.get(i)).mo4346D(c1501d);
            }
        }
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: E */
    public final void mo4347E() {
        this.f6922F |= 2;
        int size = this.f6918B.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC2085l) this.f6918B.get(i)).mo4347E();
        }
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: F */
    public final void mo4348F(long j) {
        this.f6958c = j;
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: H */
    public final String mo4349H(String str) {
        String mo4349H = super.mo4349H(str);
        for (int i = 0; i < this.f6918B.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(mo4349H);
            sb.append("\n");
            sb.append(((AbstractC2085l) this.f6918B.get(i)).mo4349H(str + "  "));
            mo4349H = sb.toString();
        }
        return mo4349H;
    }

    /* renamed from: I */
    public final void m4350I(AbstractC2085l abstractC2085l) {
        this.f6918B.add(abstractC2085l);
        abstractC2085l.f6965j = this;
        long j = this.f6959d;
        if (j >= 0) {
            abstractC2085l.mo4343A(j);
        }
        if ((this.f6922F & 1) != 0) {
            abstractC2085l.mo4345C(this.f6960e);
        }
        if ((this.f6922F & 2) != 0) {
            abstractC2085l.mo4347E();
        }
        if ((this.f6922F & 4) != 0) {
            abstractC2085l.mo4346D(this.f6978w);
        }
        if ((this.f6922F & 8) != 0) {
            abstractC2085l.mo4344B(null);
        }
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: c */
    public final void mo4351c() {
        super.mo4351c();
        int size = this.f6918B.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC2085l) this.f6918B.get(i)).mo4351c();
        }
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: d */
    public final void mo4352d(C2093t c2093t) {
        if (m4383t(c2093t.f6990b)) {
            Iterator it = this.f6918B.iterator();
            while (it.hasNext()) {
                AbstractC2085l abstractC2085l = (AbstractC2085l) it.next();
                if (abstractC2085l.m4383t(c2093t.f6990b)) {
                    abstractC2085l.mo4352d(c2093t);
                    c2093t.f6991c.add(abstractC2085l);
                }
            }
        }
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: f */
    public final void mo4353f(C2093t c2093t) {
        int size = this.f6918B.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC2085l) this.f6918B.get(i)).mo4353f(c2093t);
        }
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: g */
    public final void mo4354g(C2093t c2093t) {
        if (m4383t(c2093t.f6990b)) {
            Iterator it = this.f6918B.iterator();
            while (it.hasNext()) {
                AbstractC2085l abstractC2085l = (AbstractC2085l) it.next();
                if (abstractC2085l.m4383t(c2093t.f6990b)) {
                    abstractC2085l.mo4354g(c2093t);
                    c2093t.f6991c.add(abstractC2085l);
                }
            }
        }
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final AbstractC2085l clone() {
        C2074a c2074a = (C2074a) super.clone();
        c2074a.f6918B = new ArrayList();
        int size = this.f6918B.size();
        for (int i = 0; i < size; i++) {
            AbstractC2085l clone = ((AbstractC2085l) this.f6918B.get(i)).clone();
            c2074a.f6918B.add(clone);
            clone.f6965j = c2074a;
        }
        return c2074a;
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: l */
    public final void mo4356l(FrameLayout frameLayout, C0040j c0040j, C0040j c0040j2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.f6958c;
        int size = this.f6918B.size();
        for (int i = 0; i < size; i++) {
            AbstractC2085l abstractC2085l = (AbstractC2085l) this.f6918B.get(i);
            if (j > 0 && (this.f6919C || i == 0)) {
                long j3 = abstractC2085l.f6958c;
                if (j3 > 0) {
                    abstractC2085l.mo4348F(j3 + j);
                } else {
                    abstractC2085l.mo4348F(j);
                }
            }
            abstractC2085l.mo4356l(frameLayout, c0040j, c0040j2, arrayList, arrayList2);
        }
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: w */
    public final void mo4357w(ViewGroup viewGroup) {
        super.mo4357w(viewGroup);
        int size = this.f6918B.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC2085l) this.f6918B.get(i)).mo4357w(viewGroup);
        }
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: x */
    public final AbstractC2085l mo4358x(InterfaceC2083j interfaceC2083j) {
        super.mo4358x(interfaceC2083j);
        return this;
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: y */
    public final void mo4359y(FrameLayout frameLayout) {
        super.mo4359y(frameLayout);
        int size = this.f6918B.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC2085l) this.f6918B.get(i)).mo4359y(frameLayout);
        }
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: z */
    public final void mo4360z() {
        if (this.f6918B.isEmpty()) {
            m4374G();
            m4379m();
            return;
        }
        C2090q c2090q = new C2090q();
        c2090q.f6987b = this;
        Iterator it = this.f6918B.iterator();
        while (it.hasNext()) {
            ((AbstractC2085l) it.next()).m4375a(c2090q);
        }
        this.f6920D = this.f6918B.size();
        if (this.f6919C) {
            Iterator it2 = this.f6918B.iterator();
            while (it2.hasNext()) {
                ((AbstractC2085l) it2.next()).mo4360z();
            }
            return;
        }
        for (int i = 1; i < this.f6918B.size(); i++) {
            ((AbstractC2085l) this.f6918B.get(i - 1)).m4375a(new C2090q((AbstractC2085l) this.f6918B.get(i)));
        }
        AbstractC2085l abstractC2085l = (AbstractC2085l) this.f6918B.get(0);
        if (abstractC2085l != null) {
            abstractC2085l.mo4360z();
        }
    }
}
