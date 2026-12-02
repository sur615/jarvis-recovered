package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import p010C1.AbstractC0087a;

/* renamed from: com.google.crypto.tink.shaded.protobuf.d0 */
/* loaded from: classes.dex */
public final class C1258d0 extends AbstractC1253b implements RandomAccess {

    /* renamed from: e */
    public static final C1258d0 f4500e;

    /* renamed from: c */
    public Object[] f4501c;

    /* renamed from: d */
    public int f4502d;

    static {
        C1258d0 c1258d0 = new C1258d0(0, new Object[0]);
        f4500e = c1258d0;
        c1258d0.f4491b = false;
    }

    public C1258d0(int i, Object[] objArr) {
        this.f4501c = objArr;
        this.f4502d = i;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1253b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m2782f();
        int i = this.f4502d;
        Object[] objArr = this.f4501c;
        if (i == objArr.length) {
            this.f4501c = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f4501c;
        int i3 = this.f4502d;
        this.f4502d = i3 + 1;
        objArr2[i3] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1228C
    /* renamed from: c */
    public final InterfaceC1228C mo2673c(int i) {
        if (i < this.f4502d) {
            throw new IllegalArgumentException();
        }
        return new C1258d0(this.f4502d, Arrays.copyOf(this.f4501c, i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m2786h(i);
        return this.f4501c[i];
    }

    /* renamed from: h */
    public final void m2786h(int i) {
        if (i < 0 || i >= this.f4502d) {
            StringBuilder m245r = AbstractC0087a.m245r(i, "Index:", ", Size:");
            m245r.append(this.f4502d);
            throw new IndexOutOfBoundsException(m245r.toString());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1253b, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m2782f();
        m2786h(i);
        Object[] objArr = this.f4501c;
        Object obj = objArr[i];
        if (i < this.f4502d - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (r2 - i) - 1);
        }
        this.f4502d--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m2782f();
        m2786h(i);
        Object[] objArr = this.f4501c;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4502d;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i3;
        m2782f();
        if (i >= 0 && i <= (i3 = this.f4502d)) {
            Object[] objArr = this.f4501c;
            if (i3 < objArr.length) {
                System.arraycopy(objArr, i, objArr, i + 1, i3 - i);
            } else {
                Object[] objArr2 = new Object[((i3 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i);
                System.arraycopy(this.f4501c, i, objArr2, i + 1, this.f4502d - i);
                this.f4501c = objArr2;
            }
            this.f4501c[i] = obj;
            this.f4502d++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder m245r = AbstractC0087a.m245r(i, "Index:", ", Size:");
        m245r.append(this.f4502d);
        throw new IndexOutOfBoundsException(m245r.toString());
    }
}
