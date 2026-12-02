package p091Z1;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p088Y1.AbstractC0924d;
import p088Y1.AbstractC0928h;

/* renamed from: Z1.b */
/* loaded from: classes.dex */
public final class C0971b extends AbstractC0924d implements RandomAccess, Serializable {

    /* renamed from: b */
    public Object[] f3196b;

    /* renamed from: c */
    public final int f3197c;

    /* renamed from: d */
    public int f3198d;

    /* renamed from: e */
    public final C0971b f3199e;

    /* renamed from: f */
    public final C0972c f3200f;

    public C0971b(Object[] objArr, int i, int i3, C0971b c0971b, C0972c c0972c) {
        int i4;
        AbstractC1547i.m3505e("backing", objArr);
        AbstractC1547i.m3505e("root", c0972c);
        this.f3196b = objArr;
        this.f3197c = i;
        this.f3198d = i3;
        this.f3199e = c0971b;
        this.f3200f = c0972c;
        i4 = ((AbstractList) c0972c).modCount;
        ((AbstractList) this).modCount = i4;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m1994l();
        m1993k();
        m1992j(this.f3197c + this.f3198d, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        m1994l();
        m1993k();
        int size = collection.size();
        m1991i(this.f3197c + this.f3198d, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m1994l();
        m1993k();
        m1996n(this.f3197c, this.f3198d);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        m1993k();
        if (obj != this) {
            if (obj instanceof List) {
                if (AbstractC0730a.m1574a(this.f3196b, this.f3197c, this.f3198d, (List) obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p088Y1.AbstractC0924d
    /* renamed from: f */
    public final int mo1887f() {
        m1993k();
        return this.f3198d;
    }

    @Override // p088Y1.AbstractC0924d
    /* renamed from: g */
    public final Object mo1888g(int i) {
        m1994l();
        m1993k();
        int i3 = this.f3198d;
        if (i < 0 || i >= i3) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "index: ", ", size: "));
        }
        return m1995m(this.f3197c + i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m1993k();
        int i3 = this.f3198d;
        if (i < 0 || i >= i3) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "index: ", ", size: "));
        }
        return this.f3196b[this.f3197c + i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        m1993k();
        Object[] objArr = this.f3196b;
        int i = this.f3198d;
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            Object obj = objArr[this.f3197c + i4];
            i3 = (i3 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i3;
    }

    /* renamed from: i */
    public final void m1991i(int i, Collection collection, int i3) {
        ((AbstractList) this).modCount++;
        C0972c c0972c = this.f3200f;
        C0971b c0971b = this.f3199e;
        if (c0971b != null) {
            c0971b.m1991i(i, collection, i3);
        } else {
            C0972c c0972c2 = C0972c.f3201e;
            c0972c.m1999i(i, collection, i3);
        }
        this.f3196b = c0972c.f3202b;
        this.f3198d += i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        m1993k();
        for (int i = 0; i < this.f3198d; i++) {
            if (AbstractC1547i.m3501a(this.f3196b[this.f3197c + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        m1993k();
        return this.f3198d == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* renamed from: j */
    public final void m1992j(int i, Object obj) {
        ((AbstractList) this).modCount++;
        C0972c c0972c = this.f3200f;
        C0971b c0971b = this.f3199e;
        if (c0971b != null) {
            c0971b.m1992j(i, obj);
        } else {
            C0972c c0972c2 = C0972c.f3201e;
            c0972c.m2000j(i, obj);
        }
        this.f3196b = c0972c.f3202b;
        this.f3198d++;
    }

    /* renamed from: k */
    public final void m1993k() {
        int i;
        i = ((AbstractList) this.f3200f).modCount;
        if (i != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: l */
    public final void m1994l() {
        if (this.f3200f.f3204d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        m1993k();
        for (int i = this.f3198d - 1; i >= 0; i--) {
            if (AbstractC1547i.m3501a(this.f3196b[this.f3197c + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    /* renamed from: m */
    public final Object m1995m(int i) {
        Object m2003m;
        ((AbstractList) this).modCount++;
        C0971b c0971b = this.f3199e;
        if (c0971b != null) {
            m2003m = c0971b.m1995m(i);
        } else {
            C0972c c0972c = C0972c.f3201e;
            m2003m = this.f3200f.m2003m(i);
        }
        this.f3198d--;
        return m2003m;
    }

    /* renamed from: n */
    public final void m1996n(int i, int i3) {
        if (i3 > 0) {
            ((AbstractList) this).modCount++;
        }
        C0971b c0971b = this.f3199e;
        if (c0971b != null) {
            c0971b.m1996n(i, i3);
        } else {
            C0972c c0972c = C0972c.f3201e;
            this.f3200f.m2004n(i, i3);
        }
        this.f3198d -= i3;
    }

    /* renamed from: o */
    public final int m1997o(int i, int i3, Collection collection, boolean z2) {
        int m2005o;
        C0971b c0971b = this.f3199e;
        if (c0971b != null) {
            m2005o = c0971b.m1997o(i, i3, collection, z2);
        } else {
            C0972c c0972c = C0972c.f3201e;
            m2005o = this.f3200f.m2005o(i, i3, collection, z2);
        }
        if (m2005o > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f3198d -= m2005o;
        return m2005o;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m1994l();
        m1993k();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            mo1888g(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        m1994l();
        m1993k();
        return m1997o(this.f3197c, this.f3198d, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        m1994l();
        m1993k();
        return m1997o(this.f3197c, this.f3198d, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m1994l();
        m1993k();
        int i3 = this.f3198d;
        if (i < 0 || i >= i3) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "index: ", ", size: "));
        }
        Object[] objArr = this.f3196b;
        int i4 = this.f3197c;
        Object obj2 = objArr[i4 + i];
        objArr[i4 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i3) {
        AbstractC0415l.m964g(i, i3, this.f3198d);
        return new C0971b(this.f3196b, this.f3197c + i, i3 - i, this, this.f3200f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC1547i.m3505e("array", objArr);
        m1993k();
        int length = objArr.length;
        int i = this.f3198d;
        int i3 = this.f3197c;
        if (length < i) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f3196b, i3, i + i3, objArr.getClass());
            AbstractC1547i.m3504d("copyOfRange(...)", copyOfRange);
            return copyOfRange;
        }
        AbstractC0928h.m1901W(this.f3196b, objArr, 0, i3, i + i3);
        int i4 = this.f3198d;
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        m1993k();
        return AbstractC0730a.m1575b(this.f3196b, this.f3197c, this.f3198d, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        m1993k();
        int i3 = this.f3198d;
        if (i < 0 || i > i3) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "index: ", ", size: "));
        }
        return new C0970a(this, i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        m1994l();
        m1993k();
        int i3 = this.f3198d;
        if (i >= 0 && i <= i3) {
            m1992j(this.f3197c + i, obj);
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        m1994l();
        m1993k();
        int i3 = this.f3198d;
        if (i >= 0 && i <= i3) {
            int size = collection.size();
            m1991i(this.f3197c + i, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        m1993k();
        Object[] objArr = this.f3196b;
        int i = this.f3198d;
        int i3 = this.f3197c;
        int i4 = i + i3;
        AbstractC1547i.m3505e("<this>", objArr);
        AbstractC0730a.m1587o(i4, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, i3, i4);
        AbstractC1547i.m3504d("copyOfRange(...)", copyOfRange);
        return copyOfRange;
    }
}
