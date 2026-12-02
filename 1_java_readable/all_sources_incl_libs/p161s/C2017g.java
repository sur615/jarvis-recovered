package p161s;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p122h1.AbstractC1454d;

/* renamed from: s.g */
/* loaded from: classes.dex */
public final class C2017g implements Iterator {

    /* renamed from: b */
    public final int f6751b;

    /* renamed from: c */
    public int f6752c;

    /* renamed from: d */
    public int f6753d;

    /* renamed from: e */
    public boolean f6754e = false;

    /* renamed from: f */
    public final /* synthetic */ AbstractC1454d f6755f;

    public C2017g(AbstractC1454d abstractC1454d, int i) {
        this.f6755f = abstractC1454d;
        this.f6751b = i;
        this.f6752c = abstractC1454d.mo3416d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6753d < this.f6752c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object mo3414b = this.f6755f.mo3414b(this.f6753d, this.f6751b);
        this.f6753d++;
        this.f6754e = true;
        return mo3414b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f6754e) {
            throw new IllegalStateException();
        }
        int i = this.f6753d - 1;
        this.f6753d = i;
        this.f6752c--;
        this.f6754e = false;
        this.f6755f.mo3420h(i);
    }
}
