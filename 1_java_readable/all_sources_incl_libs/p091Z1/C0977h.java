package p091Z1;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC1547i;
import p137l2.InterfaceC1649a;

/* renamed from: Z1.h */
/* loaded from: classes.dex */
public final class C0977h extends AbstractCollection implements Collection, InterfaceC1649a {

    /* renamed from: b */
    public final C0975f f3224b;

    public C0977h(C0975f c0975f) {
        AbstractC1547i.m3505e("backing", c0975f);
        this.f3224b = c0975f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f3224b.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f3224b.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.f3224b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        C0975f c0975f = this.f3224b;
        c0975f.getClass();
        return new C0973d(c0975f, 2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        C0975f c0975f = this.f3224b;
        c0975f.m2008c();
        int m2014i = c0975f.m2014i(obj);
        if (m2014i < 0) {
            return false;
        }
        c0975f.m2017l(m2014i);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        this.f3224b.m2008c();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        this.f3224b.m2008c();
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f3224b.f3217j;
    }
}
