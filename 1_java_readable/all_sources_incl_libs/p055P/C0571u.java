package p055P;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p007B2.C0073g;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p126i2.C1495g;
import p137l2.InterfaceC1649a;
import p163s2.C2041b;
import p163s2.C2042c;

/* renamed from: P.u */
/* loaded from: classes.dex */
public final class C0571u implements Iterator, InterfaceC1649a {

    /* renamed from: b */
    public final /* synthetic */ int f2014b;

    /* renamed from: c */
    public Iterator f2015c;

    /* renamed from: d */
    public final Object f2016d;

    public C0571u(C0526V c0526v) {
        this.f2014b = 0;
        this.f2016d = new ArrayList();
        this.f2015c = c0526v;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2014b) {
        }
        return this.f2015c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2014b) {
            case 0:
                Object next = this.f2015c.next();
                Iterator it = (Iterator) C0525U.f1922b.invoke(next);
                ArrayList arrayList = (ArrayList) this.f2016d;
                if (it == null || !it.hasNext()) {
                    while (!this.f2015c.hasNext() && !arrayList.isEmpty()) {
                        this.f2015c = (Iterator) AbstractC0929i.m1924v0(arrayList);
                        if (arrayList.isEmpty()) {
                            throw new NoSuchElementException("List is empty.");
                        }
                        arrayList.remove(AbstractC0930j.m1930f0(arrayList));
                    }
                } else {
                    arrayList.add(this.f2015c);
                    this.f2015c = it;
                }
                return next;
            default:
                return ((C0073g) ((C1495g) this.f2016d).f5474c).invoke(this.f2015c.next());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2014b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C0571u(C1495g c1495g) {
        this.f2014b = 1;
        this.f2016d = c1495g;
        this.f2015c = new C2041b((C2042c) c1495g.f5473b);
    }
}
