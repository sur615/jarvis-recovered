package p091Z1;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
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

/* renamed from: Z1.c */
/* loaded from: classes.dex */
public final class C0972c extends AbstractC0924d implements RandomAccess, Serializable {

    /* renamed from: e */
    public static final C0972c f3201e;

    /* renamed from: b */
    public Object[] f3202b;

    /* renamed from: c */
    public int f3203c;

    /* renamed from: d */
    public boolean f3204d;

    static {
        C0972c c0972c = new C0972c(0);
        c0972c.f3204d = true;
        f3201e = c0972c;
    }

    public C0972c(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f3202b = new Object[i];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m2001k();
        int i = this.f3203c;
        ((AbstractList) this).modCount++;
        m2002l(i, 1);
        this.f3202b[i] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        m2001k();
        int size = collection.size();
        m1999i(this.f3203c, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m2001k();
        m2004n(0, this.f3203c);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            if (!AbstractC0730a.m1574a(this.f3202b, 0, this.f3203c, (List) obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // p088Y1.AbstractC0924d
    /* renamed from: f */
    public final int mo1887f() {
        return this.f3203c;
    }

    @Override // p088Y1.AbstractC0924d
    /* renamed from: g */
    public final Object mo1888g(int i) {
        m2001k();
        int i3 = this.f3203c;
        if (i < 0 || i >= i3) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "index: ", ", size: "));
        }
        return m2003m(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i3 = this.f3203c;
        if (i < 0 || i >= i3) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "index: ", ", size: "));
        }
        return this.f3202b[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f3202b;
        int i = this.f3203c;
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            Object obj = objArr[i4];
            i3 = (i3 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i3;
    }

    /* renamed from: i */
    public final void m1999i(int i, Collection collection, int i3) {
        ((AbstractList) this).modCount++;
        m2002l(i, i3);
        Iterator it = collection.iterator();
        for (int i4 = 0; i4 < i3; i4++) {
            this.f3202b[i + i4] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.f3203c; i++) {
            if (AbstractC1547i.m3501a(this.f3202b[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f3203c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* renamed from: j */
    public final void m2000j(int i, Object obj) {
        ((AbstractList) this).modCount++;
        m2002l(i, 1);
        this.f3202b[i] = obj;
    }

    /* renamed from: k */
    public final void m2001k() {
        if (this.f3204d) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: l */
    public final void m2002l(int i, int i3) {
        int i4 = this.f3203c + i3;
        if (i4 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f3202b;
        if (i4 > objArr.length) {
            int length = objArr.length;
            int i5 = length + (length >> 1);
            if (i5 - i4 < 0) {
                i5 = i4;
            }
            if (i5 - 2147483639 > 0) {
                i5 = i4 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] copyOf = Arrays.copyOf(objArr, i5);
            AbstractC1547i.m3504d("copyOf(...)", copyOf);
            this.f3202b = copyOf;
        }
        Object[] objArr2 = this.f3202b;
        AbstractC0928h.m1901W(objArr2, objArr2, i + i3, i, this.f3203c);
        this.f3203c += i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.f3203c - 1; i >= 0; i--) {
            if (AbstractC1547i.m3501a(this.f3202b[i], obj)) {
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
    public final Object m2003m(int i) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f3202b;
        Object obj = objArr[i];
        AbstractC0928h.m1901W(objArr, objArr, i, i + 1, this.f3203c);
        Object[] objArr2 = this.f3202b;
        int i3 = this.f3203c - 1;
        AbstractC1547i.m3505e("<this>", objArr2);
        objArr2[i3] = null;
        this.f3203c--;
        return obj;
    }

    /* renamed from: n */
    public final void m2004n(int i, int i3) {
        if (i3 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f3202b;
        AbstractC0928h.m1901W(objArr, objArr, i, i + i3, this.f3203c);
        Object[] objArr2 = this.f3202b;
        int i4 = this.f3203c;
        AbstractC0730a.m1567N(objArr2, i4 - i3, i4);
        this.f3203c -= i3;
    }

    /* renamed from: o */
    public final int m2005o(int i, int i3, Collection collection, boolean z2) {
        int i4 = 0;
        int i5 = 0;
        while (i4 < i3) {
            int i6 = i + i4;
            if (collection.contains(this.f3202b[i6]) == z2) {
                Object[] objArr = this.f3202b;
                i4++;
                objArr[i5 + i] = objArr[i6];
                i5++;
            } else {
                i4++;
            }
        }
        int i7 = i3 - i5;
        Object[] objArr2 = this.f3202b;
        AbstractC0928h.m1901W(objArr2, objArr2, i + i5, i3 + i, this.f3203c);
        Object[] objArr3 = this.f3202b;
        int i8 = this.f3203c;
        AbstractC0730a.m1567N(objArr3, i8 - i7, i8);
        if (i7 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f3203c -= i7;
        return i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m2001k();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            mo1888g(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        m2001k();
        return m2005o(0, this.f3203c, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        m2001k();
        return m2005o(0, this.f3203c, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m2001k();
        int i3 = this.f3203c;
        if (i < 0 || i >= i3) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "index: ", ", size: "));
        }
        Object[] objArr = this.f3202b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i3) {
        AbstractC0415l.m964g(i, i3, this.f3203c);
        return new C0971b(this.f3202b, i, i3 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC1547i.m3505e("array", objArr);
        int length = objArr.length;
        int i = this.f3203c;
        if (length < i) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f3202b, 0, i, objArr.getClass());
            AbstractC1547i.m3504d("copyOfRange(...)", copyOfRange);
            return copyOfRange;
        }
        AbstractC0928h.m1901W(this.f3202b, objArr, 0, 0, i);
        int i3 = this.f3203c;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return AbstractC0730a.m1575b(this.f3202b, 0, this.f3203c, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        int i3 = this.f3203c;
        if (i < 0 || i > i3) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "index: ", ", size: "));
        }
        return new C0970a(this, i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        m2001k();
        int i3 = this.f3203c;
        if (i >= 0 && i <= i3) {
            int size = collection.size();
            m1999i(i, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        m2001k();
        int i3 = this.f3203c;
        if (i >= 0 && i <= i3) {
            ((AbstractList) this).modCount++;
            m2002l(i, 1);
            this.f3202b[i] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        Object[] objArr = this.f3202b;
        int i = this.f3203c;
        AbstractC1547i.m3505e("<this>", objArr);
        AbstractC0730a.m1587o(i, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, 0, i);
        AbstractC1547i.m3504d("copyOfRange(...)", copyOfRange);
        return copyOfRange;
    }
}
