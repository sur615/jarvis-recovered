package p160r2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p137l2.InterfaceC1649a;

/* renamed from: r2.b */
/* loaded from: classes.dex */
public final class C1998b implements Iterator, InterfaceC1649a {

    /* renamed from: b */
    public final /* synthetic */ int f6706b = 0;

    /* renamed from: c */
    public int f6707c;

    /* renamed from: d */
    public final Iterator f6708d;

    public C1998b(C2010n c2010n) {
        c2010n.getClass();
        this.f6707c = 12;
        this.f6708d = c2010n.f6724a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.f6706b) {
            case 0:
                break;
            default:
                return this.f6707c > 0 && this.f6708d.hasNext();
        }
        while (true) {
            int i = this.f6707c;
            it = this.f6708d;
            if (i > 0 && it.hasNext()) {
                it.next();
                this.f6707c--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.f6706b) {
            case 0:
                break;
            default:
                int i = this.f6707c;
                if (i == 0) {
                    throw new NoSuchElementException();
                }
                this.f6707c = i - 1;
                return this.f6708d.next();
        }
        while (true) {
            int i3 = this.f6707c;
            it = this.f6708d;
            if (i3 > 0 && it.hasNext()) {
                it.next();
                this.f6707c--;
            }
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f6706b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1998b(C1999c c1999c) {
        this.f6708d = c1999c.f6709a.iterator();
        this.f6707c = c1999c.f6710b;
    }
}
