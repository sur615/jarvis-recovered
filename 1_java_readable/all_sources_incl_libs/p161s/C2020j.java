package p161s;

import java.util.Collection;
import java.util.Iterator;
import p122h1.AbstractC1454d;

/* renamed from: s.j */
/* loaded from: classes.dex */
public final class C2020j implements Collection {

    /* renamed from: b */
    public final /* synthetic */ AbstractC1454d f6762b;

    public C2020j(AbstractC1454d abstractC1454d) {
        this.f6762b = abstractC1454d;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f6762b.mo3413a();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f6762b.mo3418f(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f6762b.mo3416d() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C2017g(this.f6762b, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        AbstractC1454d abstractC1454d = this.f6762b;
        int mo3418f = abstractC1454d.mo3418f(obj);
        if (mo3418f < 0) {
            return false;
        }
        abstractC1454d.mo3420h(mo3418f);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        AbstractC1454d abstractC1454d = this.f6762b;
        int mo3416d = abstractC1454d.mo3416d();
        int i = 0;
        boolean z2 = false;
        while (i < mo3416d) {
            if (collection.contains(abstractC1454d.mo3414b(i, 1))) {
                abstractC1454d.mo3420h(i);
                i--;
                mo3416d--;
                z2 = true;
            }
            i++;
        }
        return z2;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        AbstractC1454d abstractC1454d = this.f6762b;
        int mo3416d = abstractC1454d.mo3416d();
        int i = 0;
        boolean z2 = false;
        while (i < mo3416d) {
            if (!collection.contains(abstractC1454d.mo3414b(i, 1))) {
                abstractC1454d.mo3420h(i);
                i--;
                mo3416d--;
                z2 = true;
            }
            i++;
        }
        return z2;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f6762b.mo3416d();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        AbstractC1454d abstractC1454d = this.f6762b;
        int mo3416d = abstractC1454d.mo3416d();
        Object[] objArr = new Object[mo3416d];
        for (int i = 0; i < mo3416d; i++) {
            objArr[i] = abstractC1454d.mo3414b(i, 1);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f6762b.m3423q(1, objArr);
    }
}
