package p161s;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* renamed from: s.k */
/* loaded from: classes.dex */
public class C2021k {

    /* renamed from: e */
    public static Object[] f6763e;

    /* renamed from: f */
    public static int f6764f;

    /* renamed from: g */
    public static Object[] f6765g;

    /* renamed from: h */
    public static int f6766h;

    /* renamed from: b */
    public int[] f6767b = AbstractC2014d.f6738a;

    /* renamed from: c */
    public Object[] f6768c = AbstractC2014d.f6740c;

    /* renamed from: d */
    public int f6769d = 0;

    /* renamed from: c */
    public static void m4249c(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C2021k.class) {
                try {
                    if (f6766h < 10) {
                        objArr[0] = f6765g;
                        objArr[1] = iArr;
                        for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        f6765g = objArr;
                        f6766h++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (C2021k.class) {
                try {
                    if (f6764f < 10) {
                        objArr[0] = f6763e;
                        objArr[1] = iArr;
                        for (int i4 = (i << 1) - 1; i4 >= 2; i4--) {
                            objArr[i4] = null;
                        }
                        f6763e = objArr;
                        f6764f++;
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: a */
    public final void m4250a(int i) {
        if (i == 8) {
            synchronized (C2021k.class) {
                try {
                    Object[] objArr = f6765g;
                    if (objArr != null) {
                        this.f6768c = objArr;
                        f6765g = (Object[]) objArr[0];
                        this.f6767b = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f6766h--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i == 4) {
            synchronized (C2021k.class) {
                try {
                    Object[] objArr2 = f6763e;
                    if (objArr2 != null) {
                        this.f6768c = objArr2;
                        f6763e = (Object[]) objArr2[0];
                        this.f6767b = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f6764f--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f6767b = new int[i];
        this.f6768c = new Object[i << 1];
    }

    /* renamed from: b */
    public final void m4251b(int i) {
        int i3 = this.f6769d;
        int[] iArr = this.f6767b;
        if (iArr.length < i) {
            Object[] objArr = this.f6768c;
            m4250a(i);
            if (this.f6769d > 0) {
                System.arraycopy(iArr, 0, this.f6767b, 0, i3);
                System.arraycopy(objArr, 0, this.f6768c, 0, i3 << 1);
            }
            m4249c(iArr, objArr, i3);
        }
        if (this.f6769d != i3) {
            throw new ConcurrentModificationException();
        }
    }

    public final void clear() {
        int i = this.f6769d;
        if (i > 0) {
            int[] iArr = this.f6767b;
            Object[] objArr = this.f6768c;
            this.f6767b = AbstractC2014d.f6738a;
            this.f6768c = AbstractC2014d.f6740c;
            this.f6769d = 0;
            m4249c(iArr, objArr, i);
        }
        if (this.f6769d > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        return m4253e(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return m4255g(obj) >= 0;
    }

    /* renamed from: d */
    public final int m4252d(int i, Object obj) {
        int i3 = this.f6769d;
        if (i3 == 0) {
            return -1;
        }
        try {
            int m4238a = AbstractC2014d.m4238a(i3, i, this.f6767b);
            if (m4238a < 0 || obj.equals(this.f6768c[m4238a << 1])) {
                return m4238a;
            }
            int i4 = m4238a + 1;
            while (i4 < i3 && this.f6767b[i4] == i) {
                if (obj.equals(this.f6768c[i4 << 1])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = m4238a - 1; i5 >= 0 && this.f6767b[i5] == i; i5--) {
                if (obj.equals(this.f6768c[i5 << 1])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: e */
    public final int m4253e(Object obj) {
        return obj == null ? m4254f() : m4252d(obj.hashCode(), obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2021k) {
            C2021k c2021k = (C2021k) obj;
            if (this.f6769d != c2021k.f6769d) {
                return false;
            }
            for (int i = 0; i < this.f6769d; i++) {
                try {
                    Object m4256h = m4256h(i);
                    Object m4258j = m4258j(i);
                    Object orDefault = c2021k.getOrDefault(m4256h, null);
                    if (m4258j == null) {
                        if (orDefault != null || !c2021k.containsKey(m4256h)) {
                            return false;
                        }
                    } else if (!m4258j.equals(orDefault)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f6769d != map.size()) {
                return false;
            }
            for (int i3 = 0; i3 < this.f6769d; i3++) {
                try {
                    Object m4256h2 = m4256h(i3);
                    Object m4258j2 = m4258j(i3);
                    Object obj2 = map.get(m4256h2);
                    if (m4258j2 == null) {
                        if (obj2 != null || !map.containsKey(m4256h2)) {
                            return false;
                        }
                    } else if (!m4258j2.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public final int m4254f() {
        int i = this.f6769d;
        if (i == 0) {
            return -1;
        }
        try {
            int m4238a = AbstractC2014d.m4238a(i, 0, this.f6767b);
            if (m4238a < 0 || this.f6768c[m4238a << 1] == null) {
                return m4238a;
            }
            int i3 = m4238a + 1;
            while (i3 < i && this.f6767b[i3] == 0) {
                if (this.f6768c[i3 << 1] == null) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = m4238a - 1; i4 >= 0 && this.f6767b[i4] == 0; i4--) {
                if (this.f6768c[i4 << 1] == null) {
                    return i4;
                }
            }
            return ~i3;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: g */
    public final int m4255g(Object obj) {
        int i = this.f6769d * 2;
        Object[] objArr = this.f6768c;
        if (obj == null) {
            for (int i3 = 1; i3 < i; i3 += 2) {
                if (objArr[i3] == null) {
                    return i3 >> 1;
                }
            }
            return -1;
        }
        for (int i4 = 1; i4 < i; i4 += 2) {
            if (obj.equals(objArr[i4])) {
                return i4 >> 1;
            }
        }
        return -1;
    }

    public final Object get(Object obj) {
        return getOrDefault(obj, null);
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int m4253e = m4253e(obj);
        return m4253e >= 0 ? this.f6768c[(m4253e << 1) + 1] : obj2;
    }

    /* renamed from: h */
    public final Object m4256h(int i) {
        return this.f6768c[i << 1];
    }

    public final int hashCode() {
        int[] iArr = this.f6767b;
        Object[] objArr = this.f6768c;
        int i = this.f6769d;
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            Object obj = objArr[i3];
            i5 += (obj == null ? 0 : obj.hashCode()) ^ iArr[i4];
            i4++;
            i3 += 2;
        }
        return i5;
    }

    /* renamed from: i */
    public final Object m4257i(int i) {
        Object[] objArr = this.f6768c;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        int i4 = this.f6769d;
        int i5 = 0;
        if (i4 <= 1) {
            m4249c(this.f6767b, objArr, i4);
            this.f6767b = AbstractC2014d.f6738a;
            this.f6768c = AbstractC2014d.f6740c;
        } else {
            int i6 = i4 - 1;
            int[] iArr = this.f6767b;
            if (iArr.length <= 8 || i4 >= iArr.length / 3) {
                if (i < i6) {
                    int i7 = i + 1;
                    int i8 = i6 - i;
                    System.arraycopy(iArr, i7, iArr, i, i8);
                    Object[] objArr2 = this.f6768c;
                    System.arraycopy(objArr2, i7 << 1, objArr2, i3, i8 << 1);
                }
                Object[] objArr3 = this.f6768c;
                int i9 = i6 << 1;
                objArr3[i9] = null;
                objArr3[i9 + 1] = null;
            } else {
                m4250a(i4 > 8 ? i4 + (i4 >> 1) : 8);
                if (i4 != this.f6769d) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.f6767b, 0, i);
                    System.arraycopy(objArr, 0, this.f6768c, 0, i3);
                }
                if (i < i6) {
                    int i10 = i + 1;
                    int i11 = i6 - i;
                    System.arraycopy(iArr, i10, this.f6767b, i, i11);
                    System.arraycopy(objArr, i10 << 1, this.f6768c, i3, i11 << 1);
                }
            }
            i5 = i6;
        }
        if (i4 != this.f6769d) {
            throw new ConcurrentModificationException();
        }
        this.f6769d = i5;
        return obj;
    }

    public final boolean isEmpty() {
        return this.f6769d <= 0;
    }

    /* renamed from: j */
    public final Object m4258j(int i) {
        return this.f6768c[(i << 1) + 1];
    }

    public final Object put(Object obj, Object obj2) {
        int i;
        int m4252d;
        int i3 = this.f6769d;
        if (obj == null) {
            m4252d = m4254f();
            i = 0;
        } else {
            int hashCode = obj.hashCode();
            i = hashCode;
            m4252d = m4252d(hashCode, obj);
        }
        if (m4252d >= 0) {
            int i4 = (m4252d << 1) + 1;
            Object[] objArr = this.f6768c;
            Object obj3 = objArr[i4];
            objArr[i4] = obj2;
            return obj3;
        }
        int i5 = ~m4252d;
        int[] iArr = this.f6767b;
        if (i3 >= iArr.length) {
            int i6 = 8;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i6 = 4;
            }
            Object[] objArr2 = this.f6768c;
            m4250a(i6);
            if (i3 != this.f6769d) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f6767b;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f6768c, 0, objArr2.length);
            }
            m4249c(iArr, objArr2, i3);
        }
        if (i5 < i3) {
            int[] iArr3 = this.f6767b;
            int i7 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i7, i3 - i5);
            Object[] objArr3 = this.f6768c;
            System.arraycopy(objArr3, i5 << 1, objArr3, i7 << 1, (this.f6769d - i5) << 1);
        }
        int i8 = this.f6769d;
        if (i3 == i8) {
            int[] iArr4 = this.f6767b;
            if (i5 < iArr4.length) {
                iArr4[i5] = i;
                Object[] objArr4 = this.f6768c;
                int i9 = i5 << 1;
                objArr4[i9] = obj;
                objArr4[i9 + 1] = obj2;
                this.f6769d = i8 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object orDefault = getOrDefault(obj, null);
        return orDefault == null ? put(obj, obj2) : orDefault;
    }

    public final Object remove(Object obj) {
        int m4253e = m4253e(obj);
        if (m4253e >= 0) {
            return m4257i(m4253e);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int m4253e = m4253e(obj);
        if (m4253e < 0) {
            return null;
        }
        int i = (m4253e << 1) + 1;
        Object[] objArr = this.f6768c;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    public final int size() {
        return this.f6769d;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f6769d * 28);
        sb.append('{');
        for (int i = 0; i < this.f6769d; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Object m4256h = m4256h(i);
            if (m4256h != this) {
                sb.append(m4256h);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object m4258j = m4258j(i);
            if (m4258j != this) {
                sb.append(m4258j);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int m4253e = m4253e(obj);
        if (m4253e < 0) {
            return false;
        }
        Object m4258j = m4258j(m4253e);
        if (obj2 != m4258j && (obj2 == null || !obj2.equals(m4258j))) {
            return false;
        }
        m4257i(m4253e);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int m4253e = m4253e(obj);
        if (m4253e < 0) {
            return false;
        }
        Object m4258j = m4258j(m4253e);
        if (m4258j != obj2 && (obj2 == null || !obj2.equals(m4258j))) {
            return false;
        }
        int i = (m4253e << 1) + 1;
        Object[] objArr = this.f6768c;
        Object obj4 = objArr[i];
        objArr[i] = obj3;
        return true;
    }
}
