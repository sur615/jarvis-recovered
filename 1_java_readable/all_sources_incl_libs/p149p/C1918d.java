package p149p;

import java.util.Iterator;

/* renamed from: p.d */
/* loaded from: classes.dex */
public final class C1918d extends AbstractC1919e implements Iterator {

    /* renamed from: b */
    public C1917c f6564b;

    /* renamed from: c */
    public boolean f6565c = true;

    /* renamed from: d */
    public final /* synthetic */ C1920f f6566d;

    public C1918d(C1920f c1920f) {
        this.f6566d = c1920f;
    }

    @Override // p149p.AbstractC1919e
    /* renamed from: a */
    public final void mo4176a(C1917c c1917c) {
        C1917c c1917c2 = this.f6564b;
        if (c1917c == c1917c2) {
            C1917c c1917c3 = c1917c2.f6563e;
            this.f6564b = c1917c3;
            this.f6565c = c1917c3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f6565c) {
            return this.f6566d.f6567b != null;
        }
        C1917c c1917c = this.f6564b;
        return (c1917c == null || c1917c.f6562d == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f6565c) {
            this.f6565c = false;
            this.f6564b = this.f6566d.f6567b;
        } else {
            C1917c c1917c = this.f6564b;
            this.f6564b = c1917c != null ? c1917c.f6562d : null;
        }
        return this.f6564b;
    }
}
