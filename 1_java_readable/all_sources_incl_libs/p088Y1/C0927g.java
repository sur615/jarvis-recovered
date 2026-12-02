package p088Y1;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0415l;

/* renamed from: Y1.g */
/* loaded from: classes.dex */
public final class C0927g extends AbstractC0924d {

    /* renamed from: e */
    public static final Object[] f3117e = new Object[0];

    /* renamed from: b */
    public int f3118b;

    /* renamed from: c */
    public Object[] f3119c = f3117e;

    /* renamed from: d */
    public int f3120d;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i3;
        int i4;
        int i5 = this.f3120d;
        if (i < 0 || i > i5) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i5, "index: ", ", size: "));
        }
        if (i == i5) {
            m1890h(obj);
            return;
        }
        if (i == 0) {
            m1897o();
            m1892j(this.f3120d + 1);
            int i6 = this.f3118b;
            if (i6 == 0) {
                Object[] objArr = this.f3119c;
                AbstractC1547i.m3505e("<this>", objArr);
                i6 = objArr.length;
            }
            int i7 = i6 - 1;
            this.f3118b = i7;
            this.f3119c[i7] = obj;
            this.f3120d++;
            return;
        }
        m1897o();
        m1892j(this.f3120d + 1);
        int m1896n = m1896n(this.f3118b + i);
        int i8 = this.f3120d;
        if (i < ((i8 + 1) >> 1)) {
            if (m1896n == 0) {
                Object[] objArr2 = this.f3119c;
                AbstractC1547i.m3505e("<this>", objArr2);
                i3 = objArr2.length - 1;
            } else {
                i3 = m1896n - 1;
            }
            int i9 = this.f3118b;
            if (i9 == 0) {
                Object[] objArr3 = this.f3119c;
                AbstractC1547i.m3505e("<this>", objArr3);
                i4 = objArr3.length - 1;
            } else {
                i4 = i9 - 1;
            }
            int i10 = this.f3118b;
            if (i3 >= i10) {
                Object[] objArr4 = this.f3119c;
                objArr4[i4] = objArr4[i10];
                AbstractC0928h.m1901W(objArr4, objArr4, i10, i10 + 1, i3 + 1);
            } else {
                Object[] objArr5 = this.f3119c;
                AbstractC0928h.m1901W(objArr5, objArr5, i10 - 1, i10, objArr5.length);
                Object[] objArr6 = this.f3119c;
                objArr6[objArr6.length - 1] = objArr6[0];
                AbstractC0928h.m1901W(objArr6, objArr6, 0, 1, i3 + 1);
            }
            this.f3119c[i3] = obj;
            this.f3118b = i4;
        } else {
            int m1896n2 = m1896n(i8 + this.f3118b);
            if (m1896n < m1896n2) {
                Object[] objArr7 = this.f3119c;
                AbstractC0928h.m1901W(objArr7, objArr7, m1896n + 1, m1896n, m1896n2);
            } else {
                Object[] objArr8 = this.f3119c;
                AbstractC0928h.m1901W(objArr8, objArr8, 1, 0, m1896n2);
                Object[] objArr9 = this.f3119c;
                objArr9[0] = objArr9[objArr9.length - 1];
                AbstractC0928h.m1901W(objArr9, objArr9, m1896n + 1, m1896n, objArr9.length - 1);
            }
            this.f3119c[m1896n] = obj;
        }
        this.f3120d++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        int i3 = this.f3120d;
        if (i < 0 || i > i3) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "index: ", ", size: "));
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.f3120d) {
            return addAll(collection);
        }
        m1897o();
        m1892j(collection.size() + this.f3120d);
        int m1896n = m1896n(this.f3120d + this.f3118b);
        int m1896n2 = m1896n(this.f3118b + i);
        int size = collection.size();
        if (i < ((this.f3120d + 1) >> 1)) {
            int i4 = this.f3118b;
            int i5 = i4 - size;
            if (m1896n2 < i4) {
                Object[] objArr = this.f3119c;
                AbstractC0928h.m1901W(objArr, objArr, i5, i4, objArr.length);
                if (size >= m1896n2) {
                    Object[] objArr2 = this.f3119c;
                    AbstractC0928h.m1901W(objArr2, objArr2, objArr2.length - size, 0, m1896n2);
                } else {
                    Object[] objArr3 = this.f3119c;
                    AbstractC0928h.m1901W(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f3119c;
                    AbstractC0928h.m1901W(objArr4, objArr4, 0, size, m1896n2);
                }
            } else if (i5 >= 0) {
                Object[] objArr5 = this.f3119c;
                AbstractC0928h.m1901W(objArr5, objArr5, i5, i4, m1896n2);
            } else {
                Object[] objArr6 = this.f3119c;
                i5 += objArr6.length;
                int i6 = m1896n2 - i4;
                int length = objArr6.length - i5;
                if (length >= i6) {
                    AbstractC0928h.m1901W(objArr6, objArr6, i5, i4, m1896n2);
                } else {
                    AbstractC0928h.m1901W(objArr6, objArr6, i5, i4, i4 + length);
                    Object[] objArr7 = this.f3119c;
                    AbstractC0928h.m1901W(objArr7, objArr7, 0, this.f3118b + length, m1896n2);
                }
            }
            this.f3118b = i5;
            m1891i(m1894l(m1896n2 - size), collection);
        } else {
            int i7 = m1896n2 + size;
            if (m1896n2 < m1896n) {
                int i8 = size + m1896n;
                Object[] objArr8 = this.f3119c;
                if (i8 <= objArr8.length) {
                    AbstractC0928h.m1901W(objArr8, objArr8, i7, m1896n2, m1896n);
                } else if (i7 >= objArr8.length) {
                    AbstractC0928h.m1901W(objArr8, objArr8, i7 - objArr8.length, m1896n2, m1896n);
                } else {
                    int length2 = m1896n - (i8 - objArr8.length);
                    AbstractC0928h.m1901W(objArr8, objArr8, 0, length2, m1896n);
                    Object[] objArr9 = this.f3119c;
                    AbstractC0928h.m1901W(objArr9, objArr9, i7, m1896n2, length2);
                }
            } else {
                Object[] objArr10 = this.f3119c;
                AbstractC0928h.m1901W(objArr10, objArr10, size, 0, m1896n);
                Object[] objArr11 = this.f3119c;
                if (i7 >= objArr11.length) {
                    AbstractC0928h.m1901W(objArr11, objArr11, i7 - objArr11.length, m1896n2, objArr11.length);
                } else {
                    AbstractC0928h.m1901W(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f3119c;
                    AbstractC0928h.m1901W(objArr12, objArr12, i7, m1896n2, objArr12.length - size);
                }
            }
            m1891i(m1896n2, collection);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            m1897o();
            m1895m(this.f3118b, m1896n(mo1887f() + this.f3118b));
        }
        this.f3118b = 0;
        this.f3120d = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p088Y1.AbstractC0924d
    /* renamed from: f */
    public final int mo1887f() {
        return this.f3120d;
    }

    @Override // p088Y1.AbstractC0924d
    /* renamed from: g */
    public final Object mo1888g(int i) {
        int i3 = this.f3120d;
        if (i < 0 || i >= i3) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "index: ", ", size: "));
        }
        if (i == AbstractC0930j.m1930f0(this)) {
            if (isEmpty()) {
                throw new NoSuchElementException("ArrayDeque is empty.");
            }
            m1897o();
            int m1896n = m1896n(AbstractC0930j.m1930f0(this) + this.f3118b);
            Object[] objArr = this.f3119c;
            Object obj = objArr[m1896n];
            objArr[m1896n] = null;
            this.f3120d--;
            return obj;
        }
        if (i == 0) {
            return m1898p();
        }
        m1897o();
        int m1896n2 = m1896n(this.f3118b + i);
        Object[] objArr2 = this.f3119c;
        Object obj2 = objArr2[m1896n2];
        if (i < (this.f3120d >> 1)) {
            int i4 = this.f3118b;
            if (m1896n2 >= i4) {
                AbstractC0928h.m1901W(objArr2, objArr2, i4 + 1, i4, m1896n2);
            } else {
                AbstractC0928h.m1901W(objArr2, objArr2, 1, 0, m1896n2);
                Object[] objArr3 = this.f3119c;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i5 = this.f3118b;
                AbstractC0928h.m1901W(objArr3, objArr3, i5 + 1, i5, objArr3.length - 1);
            }
            Object[] objArr4 = this.f3119c;
            int i6 = this.f3118b;
            objArr4[i6] = null;
            this.f3118b = m1893k(i6);
        } else {
            int m1896n3 = m1896n(AbstractC0930j.m1930f0(this) + this.f3118b);
            if (m1896n2 <= m1896n3) {
                Object[] objArr5 = this.f3119c;
                AbstractC0928h.m1901W(objArr5, objArr5, m1896n2, m1896n2 + 1, m1896n3 + 1);
            } else {
                Object[] objArr6 = this.f3119c;
                AbstractC0928h.m1901W(objArr6, objArr6, m1896n2, m1896n2 + 1, objArr6.length);
                Object[] objArr7 = this.f3119c;
                objArr7[objArr7.length - 1] = objArr7[0];
                AbstractC0928h.m1901W(objArr7, objArr7, 0, 1, m1896n3 + 1);
            }
            this.f3119c[m1896n3] = null;
        }
        this.f3120d--;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int mo1887f = mo1887f();
        if (i < 0 || i >= mo1887f) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, mo1887f, "index: ", ", size: "));
        }
        return this.f3119c[m1896n(this.f3118b + i)];
    }

    /* renamed from: h */
    public final void m1890h(Object obj) {
        m1897o();
        m1892j(mo1887f() + 1);
        this.f3119c[m1896n(mo1887f() + this.f3118b)] = obj;
        this.f3120d = mo1887f() + 1;
    }

    /* renamed from: i */
    public final void m1891i(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f3119c.length;
        while (i < length && it.hasNext()) {
            this.f3119c[i] = it.next();
            i++;
        }
        int i3 = this.f3118b;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.f3119c[i4] = it.next();
        }
        this.f3120d = collection.size() + mo1887f();
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int m1896n = m1896n(mo1887f() + this.f3118b);
        int i3 = this.f3118b;
        if (i3 < m1896n) {
            while (i3 < m1896n) {
                if (AbstractC1547i.m3501a(obj, this.f3119c[i3])) {
                    i = this.f3118b;
                } else {
                    i3++;
                }
            }
            return -1;
        }
        if (i3 < m1896n) {
            return -1;
        }
        int length = this.f3119c.length;
        while (true) {
            if (i3 >= length) {
                for (int i4 = 0; i4 < m1896n; i4++) {
                    if (AbstractC1547i.m3501a(obj, this.f3119c[i4])) {
                        i3 = i4 + this.f3119c.length;
                        i = this.f3118b;
                    }
                }
                return -1;
            }
            if (AbstractC1547i.m3501a(obj, this.f3119c[i3])) {
                i = this.f3118b;
                break;
            }
            i3++;
        }
        return i3 - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return mo1887f() == 0;
    }

    /* renamed from: j */
    public final void m1892j(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f3119c;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == f3117e) {
            if (i < 10) {
                i = 10;
            }
            this.f3119c = new Object[i];
            return;
        }
        int length = objArr.length;
        int i3 = length + (length >> 1);
        if (i3 - i < 0) {
            i3 = i;
        }
        if (i3 - 2147483639 > 0) {
            i3 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i3];
        AbstractC0928h.m1901W(objArr, objArr2, 0, this.f3118b, objArr.length);
        Object[] objArr3 = this.f3119c;
        int length2 = objArr3.length;
        int i4 = this.f3118b;
        AbstractC0928h.m1901W(objArr3, objArr2, length2 - i4, 0, i4);
        this.f3118b = 0;
        this.f3119c = objArr2;
    }

    /* renamed from: k */
    public final int m1893k(int i) {
        AbstractC1547i.m3505e("<this>", this.f3119c);
        if (i == r0.length - 1) {
            return 0;
        }
        return i + 1;
    }

    /* renamed from: l */
    public final int m1894l(int i) {
        return i < 0 ? i + this.f3119c.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int m1896n = m1896n(this.f3120d + this.f3118b);
        int i3 = this.f3118b;
        if (i3 < m1896n) {
            length = m1896n - 1;
            if (i3 <= length) {
                while (!AbstractC1547i.m3501a(obj, this.f3119c[length])) {
                    if (length != i3) {
                        length--;
                    }
                }
                i = this.f3118b;
                return length - i;
            }
            return -1;
        }
        if (i3 > m1896n) {
            int i4 = m1896n - 1;
            while (true) {
                if (-1 >= i4) {
                    Object[] objArr = this.f3119c;
                    AbstractC1547i.m3505e("<this>", objArr);
                    length = objArr.length - 1;
                    int i5 = this.f3118b;
                    if (i5 <= length) {
                        while (!AbstractC1547i.m3501a(obj, this.f3119c[length])) {
                            if (length != i5) {
                                length--;
                            }
                        }
                        i = this.f3118b;
                    }
                } else {
                    if (AbstractC1547i.m3501a(obj, this.f3119c[i4])) {
                        length = i4 + this.f3119c.length;
                        i = this.f3118b;
                        break;
                    }
                    i4--;
                }
            }
        }
        return -1;
    }

    /* renamed from: m */
    public final void m1895m(int i, int i3) {
        if (i < i3) {
            AbstractC0928h.m1903Y(this.f3119c, null, i, i3);
            return;
        }
        Object[] objArr = this.f3119c;
        Arrays.fill(objArr, i, objArr.length, (Object) null);
        AbstractC0928h.m1903Y(this.f3119c, null, 0, i3);
    }

    /* renamed from: n */
    public final int m1896n(int i) {
        Object[] objArr = this.f3119c;
        return i >= objArr.length ? i - objArr.length : i;
    }

    /* renamed from: o */
    public final void m1897o() {
        ((AbstractList) this).modCount++;
    }

    /* renamed from: p */
    public final Object m1898p() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m1897o();
        Object[] objArr = this.f3119c;
        int i = this.f3118b;
        Object obj = objArr[i];
        objArr[i] = null;
        this.f3118b = m1893k(i);
        this.f3120d = mo1887f() - 1;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        mo1888g(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int m1896n;
        AbstractC1547i.m3505e("elements", collection);
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f3119c.length != 0) {
            int m1896n2 = m1896n(this.f3120d + this.f3118b);
            int i = this.f3118b;
            if (i < m1896n2) {
                m1896n = i;
                while (i < m1896n2) {
                    Object obj = this.f3119c[i];
                    if (collection.contains(obj)) {
                        z2 = true;
                    } else {
                        this.f3119c[m1896n] = obj;
                        m1896n++;
                    }
                    i++;
                }
                AbstractC0928h.m1903Y(this.f3119c, null, m1896n, m1896n2);
            } else {
                int length = this.f3119c.length;
                boolean z3 = false;
                int i3 = i;
                while (i < length) {
                    Object[] objArr = this.f3119c;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        z3 = true;
                    } else {
                        this.f3119c[i3] = obj2;
                        i3++;
                    }
                    i++;
                }
                m1896n = m1896n(i3);
                for (int i4 = 0; i4 < m1896n2; i4++) {
                    Object[] objArr2 = this.f3119c;
                    Object obj3 = objArr2[i4];
                    objArr2[i4] = null;
                    if (collection.contains(obj3)) {
                        z3 = true;
                    } else {
                        this.f3119c[m1896n] = obj3;
                        m1896n = m1893k(m1896n);
                    }
                }
                z2 = z3;
            }
            if (z2) {
                m1897o();
                this.f3120d = m1894l(m1896n - this.f3118b);
            }
        }
        return z2;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i3) {
        AbstractC0415l.m964g(i, i3, this.f3120d);
        int i4 = i3 - i;
        if (i4 == 0) {
            return;
        }
        if (i4 == this.f3120d) {
            clear();
            return;
        }
        if (i4 == 1) {
            mo1888g(i);
            return;
        }
        m1897o();
        if (i < this.f3120d - i3) {
            int m1896n = m1896n((i - 1) + this.f3118b);
            int m1896n2 = m1896n((i3 - 1) + this.f3118b);
            while (i > 0) {
                int i5 = m1896n + 1;
                int min = Math.min(i, Math.min(i5, m1896n2 + 1));
                Object[] objArr = this.f3119c;
                int i6 = m1896n2 - min;
                int i7 = m1896n - min;
                AbstractC0928h.m1901W(objArr, objArr, i6 + 1, i7 + 1, i5);
                m1896n = m1894l(i7);
                m1896n2 = m1894l(i6);
                i -= min;
            }
            int m1896n3 = m1896n(this.f3118b + i4);
            m1895m(this.f3118b, m1896n3);
            this.f3118b = m1896n3;
        } else {
            int m1896n4 = m1896n(this.f3118b + i3);
            int m1896n5 = m1896n(this.f3118b + i);
            int i8 = this.f3120d;
            while (true) {
                i8 -= i3;
                if (i8 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f3119c;
                i3 = Math.min(i8, Math.min(objArr2.length - m1896n4, objArr2.length - m1896n5));
                Object[] objArr3 = this.f3119c;
                int i9 = m1896n4 + i3;
                AbstractC0928h.m1901W(objArr3, objArr3, m1896n5, m1896n4, i9);
                m1896n4 = m1896n(i9);
                m1896n5 = m1896n(m1896n5 + i3);
            }
            int m1896n6 = m1896n(this.f3120d + this.f3118b);
            m1895m(m1894l(m1896n6 - i4), m1896n6);
        }
        this.f3120d -= i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int m1896n;
        AbstractC1547i.m3505e("elements", collection);
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f3119c.length != 0) {
            int m1896n2 = m1896n(this.f3120d + this.f3118b);
            int i = this.f3118b;
            if (i < m1896n2) {
                m1896n = i;
                while (i < m1896n2) {
                    Object obj = this.f3119c[i];
                    if (collection.contains(obj)) {
                        this.f3119c[m1896n] = obj;
                        m1896n++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                AbstractC0928h.m1903Y(this.f3119c, null, m1896n, m1896n2);
            } else {
                int length = this.f3119c.length;
                boolean z3 = false;
                int i3 = i;
                while (i < length) {
                    Object[] objArr = this.f3119c;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        this.f3119c[i3] = obj2;
                        i3++;
                    } else {
                        z3 = true;
                    }
                    i++;
                }
                m1896n = m1896n(i3);
                for (int i4 = 0; i4 < m1896n2; i4++) {
                    Object[] objArr2 = this.f3119c;
                    Object obj3 = objArr2[i4];
                    objArr2[i4] = null;
                    if (collection.contains(obj3)) {
                        this.f3119c[m1896n] = obj3;
                        m1896n = m1893k(m1896n);
                    } else {
                        z3 = true;
                    }
                }
                z2 = z3;
            }
            if (z2) {
                m1897o();
                this.f3120d = m1894l(m1896n - this.f3118b);
            }
        }
        return z2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int mo1887f = mo1887f();
        if (i < 0 || i >= mo1887f) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, mo1887f, "index: ", ", size: "));
        }
        int m1896n = m1896n(this.f3118b + i);
        Object[] objArr = this.f3119c;
        Object obj2 = objArr[m1896n];
        objArr[m1896n] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[mo1887f()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC1547i.m3505e("array", objArr);
        int length = objArr.length;
        int i = this.f3120d;
        if (length < i) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            AbstractC1547i.m3503c("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>", newInstance);
            objArr = (Object[]) newInstance;
        }
        int m1896n = m1896n(this.f3120d + this.f3118b);
        int i3 = this.f3118b;
        if (i3 < m1896n) {
            AbstractC0928h.m1901W(this.f3119c, objArr, 0, i3, m1896n);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f3119c;
            AbstractC0928h.m1901W(objArr2, objArr, 0, this.f3118b, objArr2.length);
            Object[] objArr3 = this.f3119c;
            AbstractC0928h.m1901W(objArr3, objArr, objArr3.length - this.f3118b, 0, m1896n);
        }
        int i4 = this.f3120d;
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m1890h(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC1547i.m3505e("elements", collection);
        if (collection.isEmpty()) {
            return false;
        }
        m1897o();
        m1892j(collection.size() + mo1887f());
        m1891i(m1896n(mo1887f() + this.f3118b), collection);
        return true;
    }
}
