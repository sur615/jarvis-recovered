package p088Y1;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import p010C1.AbstractC0087a;
import p055P.C0526V;

/* renamed from: Y1.a */
/* loaded from: classes.dex */
public final class C0921a extends C0526V implements ListIterator {

    /* renamed from: e */
    public final /* synthetic */ AbstractC0923c f3111e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0921a(AbstractC0923c abstractC0923c, int i) {
        super(1, abstractC0923c);
        this.f3111e = abstractC0923c;
        int mo1509f = abstractC0923c.mo1509f();
        if (i < 0 || i > mo1509f) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, mo1509f, "index: ", ", size: "));
        }
        this.f1924c = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f1924c > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f1924c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f1924c - 1;
        this.f1924c = i;
        return this.f3111e.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f1924c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
