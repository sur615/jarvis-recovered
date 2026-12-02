package p091Z1;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC1547i;
import p088Y1.AbstractC0924d;
import p137l2.InterfaceC1649a;

/* renamed from: Z1.a */
/* loaded from: classes.dex */
public final class C0970a implements ListIterator, InterfaceC1649a {

    /* renamed from: b */
    public final /* synthetic */ int f3191b = 0;

    /* renamed from: c */
    public int f3192c;

    /* renamed from: d */
    public int f3193d;

    /* renamed from: e */
    public int f3194e;

    /* renamed from: f */
    public final AbstractC0924d f3195f;

    public C0970a(C0972c c0972c, int i) {
        int i3;
        AbstractC1547i.m3505e("list", c0972c);
        this.f3195f = c0972c;
        this.f3192c = i;
        this.f3193d = -1;
        i3 = ((AbstractList) c0972c).modCount;
        this.f3194e = i3;
    }

    /* renamed from: a */
    public void m1988a() {
        int i;
        i = ((AbstractList) ((C0971b) this.f3195f).f3200f).modCount;
        if (i != this.f3194e) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i;
        int i3;
        switch (this.f3191b) {
            case 0:
                m1988a();
                int i4 = this.f3192c;
                this.f3192c = i4 + 1;
                C0971b c0971b = (C0971b) this.f3195f;
                c0971b.add(i4, obj);
                this.f3193d = -1;
                i = ((AbstractList) c0971b).modCount;
                this.f3194e = i;
                break;
            default:
                m1989b();
                int i5 = this.f3192c;
                this.f3192c = i5 + 1;
                C0972c c0972c = (C0972c) this.f3195f;
                c0972c.add(i5, obj);
                this.f3193d = -1;
                i3 = ((AbstractList) c0972c).modCount;
                this.f3194e = i3;
                break;
        }
    }

    /* renamed from: b */
    public void m1989b() {
        int i;
        i = ((AbstractList) ((C0972c) this.f3195f)).modCount;
        if (i != this.f3194e) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3191b) {
            case 0:
                if (this.f3192c < ((C0971b) this.f3195f).f3198d) {
                }
                break;
            default:
                if (this.f3192c < ((C0972c) this.f3195f).f3203c) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f3191b) {
            case 0:
                if (this.f3192c > 0) {
                }
                break;
            default:
                if (this.f3192c > 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f3191b) {
            case 0:
                m1988a();
                int i = this.f3192c;
                C0971b c0971b = (C0971b) this.f3195f;
                if (i >= c0971b.f3198d) {
                    throw new NoSuchElementException();
                }
                this.f3192c = i + 1;
                this.f3193d = i;
                return c0971b.f3196b[c0971b.f3197c + i];
            default:
                m1989b();
                int i3 = this.f3192c;
                C0972c c0972c = (C0972c) this.f3195f;
                if (i3 >= c0972c.f3203c) {
                    throw new NoSuchElementException();
                }
                this.f3192c = i3 + 1;
                this.f3193d = i3;
                return c0972c.f3202b[i3];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f3191b) {
        }
        return this.f3192c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f3191b) {
            case 0:
                m1988a();
                int i = this.f3192c;
                if (i <= 0) {
                    throw new NoSuchElementException();
                }
                int i3 = i - 1;
                this.f3192c = i3;
                this.f3193d = i3;
                C0971b c0971b = (C0971b) this.f3195f;
                return c0971b.f3196b[c0971b.f3197c + i3];
            default:
                m1989b();
                int i4 = this.f3192c;
                if (i4 <= 0) {
                    throw new NoSuchElementException();
                }
                int i5 = i4 - 1;
                this.f3192c = i5;
                this.f3193d = i5;
                return ((C0972c) this.f3195f).f3202b[i5];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f3191b) {
        }
        return this.f3192c - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i;
        int i3;
        switch (this.f3191b) {
            case 0:
                m1988a();
                int i4 = this.f3193d;
                if (i4 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                C0971b c0971b = (C0971b) this.f3195f;
                c0971b.mo1888g(i4);
                this.f3192c = this.f3193d;
                this.f3193d = -1;
                i = ((AbstractList) c0971b).modCount;
                this.f3194e = i;
                return;
            default:
                m1989b();
                int i5 = this.f3193d;
                if (i5 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                C0972c c0972c = (C0972c) this.f3195f;
                c0972c.mo1888g(i5);
                this.f3192c = this.f3193d;
                this.f3193d = -1;
                i3 = ((AbstractList) c0972c).modCount;
                this.f3194e = i3;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f3191b) {
            case 0:
                m1988a();
                int i = this.f3193d;
                if (i == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((C0971b) this.f3195f).set(i, obj);
                return;
            default:
                m1989b();
                int i3 = this.f3193d;
                if (i3 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((C0972c) this.f3195f).set(i3, obj);
                return;
        }
    }

    public C0970a(C0971b c0971b, int i) {
        int i3;
        AbstractC1547i.m3505e("list", c0971b);
        this.f3195f = c0971b;
        this.f3192c = i;
        this.f3193d = -1;
        i3 = ((AbstractList) c0971b).modCount;
        this.f3194e = i3;
    }
}
