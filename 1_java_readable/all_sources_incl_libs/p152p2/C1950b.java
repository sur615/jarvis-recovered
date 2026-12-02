package p152p2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p137l2.InterfaceC1649a;

/* renamed from: p2.b */
/* loaded from: classes.dex */
public final class C1950b implements Iterator, InterfaceC1649a {

    /* renamed from: b */
    public final int f6616b;

    /* renamed from: c */
    public final int f6617c;

    /* renamed from: d */
    public boolean f6618d;

    /* renamed from: e */
    public int f6619e;

    public C1950b(int i, int i3, int i4) {
        this.f6616b = i4;
        this.f6617c = i3;
        boolean z2 = false;
        if (i4 <= 0 ? i >= i3 : i <= i3) {
            z2 = true;
        }
        this.f6618d = z2;
        this.f6619e = z2 ? i : i3;
    }

    /* renamed from: a */
    public final int m4194a() {
        int i = this.f6619e;
        if (i != this.f6617c) {
            this.f6619e = this.f6616b + i;
        } else {
            if (!this.f6618d) {
                throw new NoSuchElementException();
            }
            this.f6618d = false;
        }
        return i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6618d;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(m4194a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
