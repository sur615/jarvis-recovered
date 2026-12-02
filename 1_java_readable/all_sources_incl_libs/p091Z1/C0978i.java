package p091Z1;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC1547i;
import p088Y1.AbstractC0925e;

/* renamed from: Z1.i */
/* loaded from: classes.dex */
public final class C0978i extends AbstractC0925e implements Serializable {

    /* renamed from: c */
    public static final C0978i f3225c;

    /* renamed from: b */
    public final C0975f f3226b;

    static {
        C0975f c0975f = C0975f.f3208o;
        f3225c = new C0978i(C0975f.f3208o);
    }

    public C0978i(C0975f c0975f) {
        AbstractC1547i.m3505e("backing", c0975f);
        this.f3226b = c0975f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.f3226b.m2006a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        this.f3226b.m2008c();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f3226b.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f3226b.containsKey(obj);
    }

    @Override // p088Y1.AbstractC0925e
    /* renamed from: f */
    public final int mo1889f() {
        return this.f3226b.f3217j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f3226b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        C0975f c0975f = this.f3226b;
        c0975f.getClass();
        return new C0973d(c0975f, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        C0975f c0975f = this.f3226b;
        c0975f.m2008c();
        int m2013h = c0975f.m2013h(obj);
        if (m2013h < 0) {
            return false;
        }
        c0975f.m2017l(m2013h);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        this.f3226b.m2008c();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        this.f3226b.m2008c();
        return super.retainAll(collection);
    }

    public C0978i() {
        this(new C0975f());
    }
}
