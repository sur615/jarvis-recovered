package p149p;

import java.util.Iterator;

/* renamed from: p.b */
/* loaded from: classes.dex */
public final class C1916b extends AbstractC1919e implements Iterator {

    /* renamed from: b */
    public C1917c f6557b;

    /* renamed from: c */
    public C1917c f6558c;

    /* renamed from: d */
    public final /* synthetic */ int f6559d;

    public C1916b(C1917c c1917c, C1917c c1917c2, int i) {
        this.f6559d = i;
        this.f6557b = c1917c2;
        this.f6558c = c1917c;
    }

    @Override // p149p.AbstractC1919e
    /* renamed from: a */
    public final void mo4176a(C1917c c1917c) {
        C1917c c1917c2;
        C1917c c1917c3 = null;
        if (this.f6557b == c1917c && c1917c == this.f6558c) {
            this.f6558c = null;
            this.f6557b = null;
        }
        C1917c c1917c4 = this.f6557b;
        if (c1917c4 == c1917c) {
            switch (this.f6559d) {
                case 0:
                    c1917c2 = c1917c4.f6563e;
                    break;
                default:
                    c1917c2 = c1917c4.f6562d;
                    break;
            }
            this.f6557b = c1917c2;
        }
        C1917c c1917c5 = this.f6558c;
        if (c1917c5 == c1917c) {
            C1917c c1917c6 = this.f6557b;
            if (c1917c5 != c1917c6 && c1917c6 != null) {
                c1917c3 = m4177b(c1917c5);
            }
            this.f6558c = c1917c3;
        }
    }

    /* renamed from: b */
    public final C1917c m4177b(C1917c c1917c) {
        switch (this.f6559d) {
            case 0:
                return c1917c.f6562d;
            default:
                return c1917c.f6563e;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6558c != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C1917c c1917c = this.f6558c;
        C1917c c1917c2 = this.f6557b;
        this.f6558c = (c1917c == c1917c2 || c1917c2 == null) ? null : m4177b(c1917c);
        return c1917c;
    }
}
