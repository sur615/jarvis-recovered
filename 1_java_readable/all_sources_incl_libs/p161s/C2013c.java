package p161s;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: s.c */
/* loaded from: classes.dex */
public final class C2013c implements Collection, Set {

    /* renamed from: f */
    public static final int[] f6728f = new int[0];

    /* renamed from: g */
    public static final Object[] f6729g = new Object[0];

    /* renamed from: h */
    public static Object[] f6730h;

    /* renamed from: i */
    public static int f6731i;

    /* renamed from: j */
    public static Object[] f6732j;

    /* renamed from: k */
    public static int f6733k;

    /* renamed from: b */
    public int[] f6734b;

    /* renamed from: c */
    public Object[] f6735c;

    /* renamed from: d */
    public int f6736d;

    /* renamed from: e */
    public C2011a f6737e;

    public C2013c(int i) {
        if (i == 0) {
            this.f6734b = f6728f;
            this.f6735c = f6729g;
        } else {
            m4234f(i);
        }
        this.f6736d = 0;
    }

    /* renamed from: g */
    public static void m4233g(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C2013c.class) {
                try {
                    if (f6733k < 10) {
                        objArr[0] = f6732j;
                        objArr[1] = iArr;
                        for (int i3 = i - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        f6732j = objArr;
                        f6733k++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (C2013c.class) {
                try {
                    if (f6731i < 10) {
                        objArr[0] = f6730h;
                        objArr[1] = iArr;
                        for (int i4 = i - 1; i4 >= 2; i4--) {
                            objArr[i4] = null;
                        }
                        f6730h = objArr;
                        f6731i++;
                    }
                } finally {
                }
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int m4235h;
        if (obj == null) {
            m4235h = m4236i();
            i = 0;
        } else {
            int hashCode = obj.hashCode();
            i = hashCode;
            m4235h = m4235h(hashCode, obj);
        }
        if (m4235h >= 0) {
            return false;
        }
        int i3 = ~m4235h;
        int i4 = this.f6736d;
        int[] iArr = this.f6734b;
        if (i4 >= iArr.length) {
            int i5 = 8;
            if (i4 >= 8) {
                i5 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i5 = 4;
            }
            Object[] objArr = this.f6735c;
            m4234f(i5);
            int[] iArr2 = this.f6734b;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f6735c, 0, objArr.length);
            }
            m4233g(iArr, objArr, this.f6736d);
        }
        int i6 = this.f6736d;
        if (i3 < i6) {
            int[] iArr3 = this.f6734b;
            int i7 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i7, i6 - i3);
            Object[] objArr2 = this.f6735c;
            System.arraycopy(objArr2, i3, objArr2, i7, this.f6736d - i3);
        }
        this.f6734b[i3] = i;
        this.f6735c[i3] = obj;
        this.f6736d++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.f6736d;
        int[] iArr = this.f6734b;
        boolean z2 = false;
        if (iArr.length < size) {
            Object[] objArr = this.f6735c;
            m4234f(size);
            int i = this.f6736d;
            if (i > 0) {
                System.arraycopy(iArr, 0, this.f6734b, 0, i);
                System.arraycopy(objArr, 0, this.f6735c, 0, this.f6736d);
            }
            m4233g(iArr, objArr, this.f6736d);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            z2 |= add(it.next());
        }
        return z2;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.f6736d;
        if (i != 0) {
            m4233g(this.f6734b, this.f6735c, i);
            this.f6734b = f6728f;
            this.f6735c = f6729g;
            this.f6736d = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f6736d != set.size()) {
                return false;
            }
            for (int i = 0; i < this.f6736d; i++) {
                try {
                    if (!set.contains(this.f6735c[i])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public final void m4234f(int i) {
        if (i == 8) {
            synchronized (C2013c.class) {
                try {
                    Object[] objArr = f6732j;
                    if (objArr != null) {
                        this.f6735c = objArr;
                        f6732j = (Object[]) objArr[0];
                        this.f6734b = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f6733k--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i == 4) {
            synchronized (C2013c.class) {
                try {
                    Object[] objArr2 = f6730h;
                    if (objArr2 != null) {
                        this.f6735c = objArr2;
                        f6730h = (Object[]) objArr2[0];
                        this.f6734b = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f6731i--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f6734b = new int[i];
        this.f6735c = new Object[i];
    }

    /* renamed from: h */
    public final int m4235h(int i, Object obj) {
        int i3 = this.f6736d;
        if (i3 == 0) {
            return -1;
        }
        int m4238a = AbstractC2014d.m4238a(i3, i, this.f6734b);
        if (m4238a < 0 || obj.equals(this.f6735c[m4238a])) {
            return m4238a;
        }
        int i4 = m4238a + 1;
        while (i4 < i3 && this.f6734b[i4] == i) {
            if (obj.equals(this.f6735c[i4])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = m4238a - 1; i5 >= 0 && this.f6734b[i5] == i; i5--) {
            if (obj.equals(this.f6735c[i5])) {
                return i5;
            }
        }
        return ~i4;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f6734b;
        int i = this.f6736d;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            i3 += iArr[i4];
        }
        return i3;
    }

    /* renamed from: i */
    public final int m4236i() {
        int i = this.f6736d;
        if (i == 0) {
            return -1;
        }
        int m4238a = AbstractC2014d.m4238a(i, 0, this.f6734b);
        if (m4238a < 0 || this.f6735c[m4238a] == null) {
            return m4238a;
        }
        int i3 = m4238a + 1;
        while (i3 < i && this.f6734b[i3] == 0) {
            if (this.f6735c[i3] == null) {
                return i3;
            }
            i3++;
        }
        for (int i4 = m4238a - 1; i4 >= 0 && this.f6734b[i4] == 0; i4--) {
            if (this.f6735c[i4] == null) {
                return i4;
            }
        }
        return ~i3;
    }

    public final int indexOf(Object obj) {
        return obj == null ? m4236i() : m4235h(obj.hashCode(), obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f6736d <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        if (this.f6737e == null) {
            this.f6737e = new C2011a(1, this);
        }
        C2011a c2011a = this.f6737e;
        if (((C2018h) c2011a.f5376b) == null) {
            c2011a.f5376b = new C2018h(c2011a, 1);
        }
        return ((C2018h) c2011a.f5376b).iterator();
    }

    /* renamed from: j */
    public final void m4237j(int i) {
        Object[] objArr = this.f6735c;
        Object obj = objArr[i];
        int i3 = this.f6736d;
        if (i3 <= 1) {
            m4233g(this.f6734b, objArr, i3);
            this.f6734b = f6728f;
            this.f6735c = f6729g;
            this.f6736d = 0;
            return;
        }
        int[] iArr = this.f6734b;
        if (iArr.length <= 8 || i3 >= iArr.length / 3) {
            int i4 = i3 - 1;
            this.f6736d = i4;
            if (i < i4) {
                int i5 = i + 1;
                System.arraycopy(iArr, i5, iArr, i, i4 - i);
                Object[] objArr2 = this.f6735c;
                System.arraycopy(objArr2, i5, objArr2, i, this.f6736d - i);
            }
            this.f6735c[this.f6736d] = null;
            return;
        }
        m4234f(i3 > 8 ? i3 + (i3 >> 1) : 8);
        this.f6736d--;
        if (i > 0) {
            System.arraycopy(iArr, 0, this.f6734b, 0, i);
            System.arraycopy(objArr, 0, this.f6735c, 0, i);
        }
        int i6 = this.f6736d;
        if (i < i6) {
            int i7 = i + 1;
            System.arraycopy(iArr, i7, this.f6734b, i, i6 - i);
            System.arraycopy(objArr, i7, this.f6735c, i, this.f6736d - i);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        m4237j(indexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            z2 |= remove(it.next());
        }
        return z2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        boolean z2 = false;
        for (int i = this.f6736d - 1; i >= 0; i--) {
            if (!collection.contains(this.f6735c[i])) {
                m4237j(i);
                z2 = true;
            }
        }
        return z2;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f6736d;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i = this.f6736d;
        Object[] objArr = new Object[i];
        System.arraycopy(this.f6735c, 0, objArr, 0, i);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f6736d * 14);
        sb.append('{');
        for (int i = 0; i < this.f6736d; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Object obj = this.f6735c[i];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f6736d) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f6736d);
        }
        System.arraycopy(this.f6735c, 0, objArr, 0, this.f6736d);
        int length = objArr.length;
        int i = this.f6736d;
        if (length > i) {
            objArr[i] = null;
        }
        return objArr;
    }
}
