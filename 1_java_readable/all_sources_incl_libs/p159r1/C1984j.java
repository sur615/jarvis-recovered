package p159r1;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: r1.j */
/* loaded from: classes.dex */
public final class C1984j implements Iterator {

    /* renamed from: b */
    public C1986l f6672b;

    /* renamed from: c */
    public C1986l f6673c = null;

    /* renamed from: d */
    public int f6674d;

    /* renamed from: e */
    public final /* synthetic */ C1987m f6675e;

    /* renamed from: f */
    public final /* synthetic */ int f6676f;

    public C1984j(C1987m c1987m, int i) {
        this.f6676f = i;
        this.f6675e = c1987m;
        this.f6672b = c1987m.f6694g.f6682e;
        this.f6674d = c1987m.f6693f;
    }

    /* renamed from: a */
    public final Object m4217a() {
        return m4218b();
    }

    /* renamed from: b */
    public final C1986l m4218b() {
        C1986l c1986l = this.f6672b;
        C1987m c1987m = this.f6675e;
        if (c1986l == c1987m.f6694g) {
            throw new NoSuchElementException();
        }
        if (c1987m.f6693f != this.f6674d) {
            throw new ConcurrentModificationException();
        }
        this.f6672b = c1986l.f6682e;
        this.f6673c = c1986l;
        return c1986l;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6672b != this.f6675e.f6694g;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f6676f) {
            case 1:
                return m4218b().f6684g;
            default:
                return m4217a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        C1986l c1986l = this.f6673c;
        if (c1986l == null) {
            throw new IllegalStateException();
        }
        C1987m c1987m = this.f6675e;
        c1987m.m4221c(c1986l, true);
        this.f6673c = null;
        this.f6674d = c1987m.f6693f;
    }
}
