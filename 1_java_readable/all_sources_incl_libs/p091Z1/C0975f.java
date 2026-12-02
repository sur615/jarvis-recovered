package p091Z1;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;
import p137l2.InterfaceC1650b;

/* renamed from: Z1.f */
/* loaded from: classes.dex */
public final class C0975f implements Map, Serializable, InterfaceC1650b {

    /* renamed from: o */
    public static final C0975f f3208o;

    /* renamed from: b */
    public Object[] f3209b;

    /* renamed from: c */
    public Object[] f3210c;

    /* renamed from: d */
    public int[] f3211d;

    /* renamed from: e */
    public int[] f3212e;

    /* renamed from: f */
    public int f3213f;

    /* renamed from: g */
    public int f3214g;

    /* renamed from: h */
    public int f3215h;

    /* renamed from: i */
    public int f3216i;

    /* renamed from: j */
    public int f3217j;

    /* renamed from: k */
    public C0976g f3218k;

    /* renamed from: l */
    public C0977h f3219l;

    /* renamed from: m */
    public C0976g f3220m;

    /* renamed from: n */
    public boolean f3221n;

    static {
        C0975f c0975f = new C0975f(0);
        c0975f.f3221n = true;
        f3208o = c0975f;
    }

    public C0975f() {
        this(8);
    }

    /* renamed from: a */
    public final int m2006a(Object obj) {
        m2008c();
        while (true) {
            int m2015j = m2015j(obj);
            int i = this.f3213f * 2;
            int length = this.f3212e.length / 2;
            if (i > length) {
                i = length;
            }
            int i3 = 0;
            while (true) {
                int[] iArr = this.f3212e;
                int i4 = iArr[m2015j];
                if (i4 <= 0) {
                    int i5 = this.f3214g;
                    Object[] objArr = this.f3209b;
                    if (i5 < objArr.length) {
                        int i6 = i5 + 1;
                        this.f3214g = i6;
                        objArr[i5] = obj;
                        this.f3211d[i5] = m2015j;
                        iArr[m2015j] = i6;
                        this.f3217j++;
                        this.f3216i++;
                        if (i3 > this.f3213f) {
                            this.f3213f = i3;
                        }
                        return i5;
                    }
                    m2012g(1);
                } else {
                    if (AbstractC1547i.m3501a(this.f3209b[i4 - 1], obj)) {
                        return -i4;
                    }
                    i3++;
                    if (i3 > i) {
                        m2016k(this.f3212e.length * 2);
                        break;
                    }
                    m2015j = m2015j == 0 ? this.f3212e.length - 1 : m2015j - 1;
                }
            }
        }
    }

    /* renamed from: b */
    public final C0975f m2007b() {
        m2008c();
        this.f3221n = true;
        if (this.f3217j > 0) {
            return this;
        }
        C0975f c0975f = f3208o;
        AbstractC1547i.m3503c("null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>", c0975f);
        return c0975f;
    }

    /* renamed from: c */
    public final void m2008c() {
        if (this.f3221n) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        m2008c();
        int i = this.f3214g - 1;
        if (i >= 0) {
            int i3 = 0;
            while (true) {
                int[] iArr = this.f3211d;
                int i4 = iArr[i3];
                if (i4 >= 0) {
                    this.f3212e[i4] = 0;
                    iArr[i3] = -1;
                }
                if (i3 == i) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        AbstractC0730a.m1567N(this.f3209b, 0, this.f3214g);
        Object[] objArr = this.f3210c;
        if (objArr != null) {
            AbstractC0730a.m1567N(objArr, 0, this.f3214g);
        }
        this.f3217j = 0;
        this.f3214g = 0;
        this.f3216i++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return m2013h(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return m2014i(obj) >= 0;
    }

    /* renamed from: d */
    public final void m2009d(boolean z2) {
        int i;
        Object[] objArr = this.f3210c;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = this.f3214g;
            if (i3 >= i) {
                break;
            }
            int[] iArr = this.f3211d;
            int i5 = iArr[i3];
            if (i5 >= 0) {
                Object[] objArr2 = this.f3209b;
                objArr2[i4] = objArr2[i3];
                if (objArr != null) {
                    objArr[i4] = objArr[i3];
                }
                if (z2) {
                    iArr[i4] = i5;
                    this.f3212e[i5] = i4 + 1;
                }
                i4++;
            }
            i3++;
        }
        AbstractC0730a.m1567N(this.f3209b, i4, i);
        if (objArr != null) {
            AbstractC0730a.m1567N(objArr, i4, this.f3214g);
        }
        this.f3214g = i4;
    }

    /* renamed from: e */
    public final boolean m2010e(Collection collection) {
        AbstractC1547i.m3505e("m", collection);
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!m2011f((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C0976g c0976g = this.f3220m;
        if (c0976g != null) {
            return c0976g;
        }
        C0976g c0976g2 = new C0976g(this, 0);
        this.f3220m = c0976g2;
        return c0976g2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.f3217j != map.size() || !m2010e(map.entrySet())) {
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public final boolean m2011f(Map.Entry entry) {
        AbstractC1547i.m3505e("entry", entry);
        int m2013h = m2013h(entry.getKey());
        if (m2013h < 0) {
            return false;
        }
        Object[] objArr = this.f3210c;
        AbstractC1547i.m3502b(objArr);
        return AbstractC1547i.m3501a(objArr[m2013h], entry.getValue());
    }

    /* renamed from: g */
    public final void m2012g(int i) {
        Object[] objArr;
        Object[] objArr2 = this.f3209b;
        int length = objArr2.length;
        int i3 = this.f3214g;
        int i4 = length - i3;
        int i5 = i3 - this.f3217j;
        if (i4 < i && i4 + i5 >= i && i5 >= objArr2.length / 4) {
            m2009d(true);
            return;
        }
        int i6 = i3 + i;
        if (i6 < 0) {
            throw new OutOfMemoryError();
        }
        if (i6 > objArr2.length) {
            int length2 = objArr2.length;
            int i7 = length2 + (length2 >> 1);
            if (i7 - i6 < 0) {
                i7 = i6;
            }
            if (i7 - 2147483639 > 0) {
                i7 = i6 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] copyOf = Arrays.copyOf(objArr2, i7);
            AbstractC1547i.m3504d("copyOf(...)", copyOf);
            this.f3209b = copyOf;
            Object[] objArr3 = this.f3210c;
            if (objArr3 != null) {
                objArr = Arrays.copyOf(objArr3, i7);
                AbstractC1547i.m3504d("copyOf(...)", objArr);
            } else {
                objArr = null;
            }
            this.f3210c = objArr;
            int[] copyOf2 = Arrays.copyOf(this.f3211d, i7);
            AbstractC1547i.m3504d("copyOf(...)", copyOf2);
            this.f3211d = copyOf2;
            int highestOneBit = Integer.highestOneBit((i7 >= 1 ? i7 : 1) * 3);
            if (highestOneBit > this.f3212e.length) {
                m2016k(highestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int m2013h = m2013h(obj);
        if (m2013h < 0) {
            return null;
        }
        Object[] objArr = this.f3210c;
        AbstractC1547i.m3502b(objArr);
        return objArr[m2013h];
    }

    /* renamed from: h */
    public final int m2013h(Object obj) {
        int m2015j = m2015j(obj);
        int i = this.f3213f;
        while (true) {
            int i3 = this.f3212e[m2015j];
            if (i3 == 0) {
                return -1;
            }
            if (i3 > 0) {
                int i4 = i3 - 1;
                if (AbstractC1547i.m3501a(this.f3209b[i4], obj)) {
                    return i4;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            m2015j = m2015j == 0 ? this.f3212e.length - 1 : m2015j - 1;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        C0973d c0973d = new C0973d(this, 0);
        int i = 0;
        while (c0973d.hasNext()) {
            int i3 = c0973d.f1904b;
            C0975f c0975f = (C0975f) c0973d.f1907e;
            if (i3 >= c0975f.f3214g) {
                throw new NoSuchElementException();
            }
            c0973d.f1904b = i3 + 1;
            c0973d.f1905c = i3;
            Object obj = c0975f.f3209b[i3];
            int hashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = c0975f.f3210c;
            AbstractC1547i.m3502b(objArr);
            Object obj2 = objArr[c0973d.f1905c];
            int hashCode2 = obj2 != null ? obj2.hashCode() : 0;
            c0973d.m1136e();
            i += hashCode ^ hashCode2;
        }
        return i;
    }

    /* renamed from: i */
    public final int m2014i(Object obj) {
        int i = this.f3214g;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.f3211d[i] >= 0) {
                Object[] objArr = this.f3210c;
                AbstractC1547i.m3502b(objArr);
                if (AbstractC1547i.m3501a(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f3217j == 0;
    }

    /* renamed from: j */
    public final int m2015j(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f3215h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
    
        r3[r0] = r6;
        r5.f3211d[r2] = r0;
        r2 = r6;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2016k(int i) {
        this.f3216i++;
        int i3 = 0;
        if (this.f3214g > this.f3217j) {
            m2009d(false);
        }
        this.f3212e = new int[i];
        this.f3215h = Integer.numberOfLeadingZeros(i) + 1;
        while (i3 < this.f3214g) {
            int i4 = i3 + 1;
            int m2015j = m2015j(this.f3209b[i3]);
            int i5 = this.f3213f;
            while (true) {
                int[] iArr = this.f3212e;
                if (iArr[m2015j] == 0) {
                    break;
                }
                i5--;
                if (i5 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                m2015j = m2015j == 0 ? iArr.length - 1 : m2015j - 1;
            }
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        C0976g c0976g = this.f3218k;
        if (c0976g != null) {
            return c0976g;
        }
        C0976g c0976g2 = new C0976g(this, 1);
        this.f3218k = c0976g2;
        return c0976g2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[LOOP:0: B:8:0x0024->B:25:?, LOOP_END, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2017l(int i) {
        Object[] objArr = this.f3209b;
        AbstractC1547i.m3505e("<this>", objArr);
        objArr[i] = null;
        Object[] objArr2 = this.f3210c;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int i3 = this.f3211d[i];
        int i4 = this.f3213f * 2;
        int length = this.f3212e.length / 2;
        if (i4 > length) {
            i4 = length;
        }
        int i5 = i4;
        int i6 = 0;
        int i7 = i3;
        while (true) {
            i3 = i3 == 0 ? this.f3212e.length - 1 : i3 - 1;
            i6++;
            if (i6 > this.f3213f) {
                this.f3212e[i7] = 0;
                break;
            }
            int[] iArr = this.f3212e;
            int i8 = iArr[i3];
            if (i8 == 0) {
                iArr[i7] = 0;
                break;
            }
            if (i8 < 0) {
                iArr[i7] = -1;
            } else {
                int i9 = i8 - 1;
                int m2015j = m2015j(this.f3209b[i9]) - i3;
                int[] iArr2 = this.f3212e;
                if ((m2015j & (iArr2.length - 1)) >= i6) {
                    iArr2[i7] = i8;
                    this.f3211d[i9] = i7;
                }
                i5--;
                if (i5 >= 0) {
                    this.f3212e[i7] = -1;
                    break;
                }
            }
            i7 = i3;
            i6 = 0;
            i5--;
            if (i5 >= 0) {
            }
        }
        this.f3211d[i] = -1;
        this.f3217j--;
        this.f3216i++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        m2008c();
        int m2006a = m2006a(obj);
        Object[] objArr = this.f3210c;
        if (objArr == null) {
            int length = this.f3209b.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            this.f3210c = objArr;
        }
        if (m2006a >= 0) {
            objArr[m2006a] = obj2;
            return null;
        }
        int i = (-m2006a) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        AbstractC1547i.m3505e("from", map);
        m2008c();
        Set<Map.Entry> entrySet = map.entrySet();
        if (entrySet.isEmpty()) {
            return;
        }
        m2012g(entrySet.size());
        for (Map.Entry entry : entrySet) {
            int m2006a = m2006a(entry.getKey());
            Object[] objArr = this.f3210c;
            if (objArr == null) {
                int length = this.f3209b.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                objArr = new Object[length];
                this.f3210c = objArr;
            }
            if (m2006a >= 0) {
                objArr[m2006a] = entry.getValue();
            } else {
                int i = (-m2006a) - 1;
                if (!AbstractC1547i.m3501a(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        m2008c();
        int m2013h = m2013h(obj);
        if (m2013h < 0) {
            return null;
        }
        Object[] objArr = this.f3210c;
        AbstractC1547i.m3502b(objArr);
        Object obj2 = objArr[m2013h];
        m2017l(m2013h);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f3217j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f3217j * 3) + 2);
        sb.append("{");
        C0973d c0973d = new C0973d(this, 0);
        int i = 0;
        while (c0973d.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i3 = c0973d.f1904b;
            C0975f c0975f = (C0975f) c0973d.f1907e;
            if (i3 >= c0975f.f3214g) {
                throw new NoSuchElementException();
            }
            c0973d.f1904b = i3 + 1;
            c0973d.f1905c = i3;
            Object obj = c0975f.f3209b[i3];
            if (obj == c0975f) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = c0975f.f3210c;
            AbstractC1547i.m3502b(objArr);
            Object obj2 = objArr[c0973d.f1905c];
            if (obj2 == c0975f) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            c0973d.m1136e();
            i++;
        }
        sb.append("}");
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("toString(...)", sb2);
        return sb2;
    }

    @Override // java.util.Map
    public final Collection values() {
        C0977h c0977h = this.f3219l;
        if (c0977h != null) {
            return c0977h;
        }
        C0977h c0977h2 = new C0977h(this);
        this.f3219l = c0977h2;
        return c0977h2;
    }

    public C0975f(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int highestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.f3209b = objArr;
        this.f3210c = null;
        this.f3211d = iArr;
        this.f3212e = new int[highestOneBit];
        this.f3213f = 2;
        this.f3214g = 0;
        this.f3215h = Integer.numberOfLeadingZeros(highestOneBit) + 1;
    }
}
