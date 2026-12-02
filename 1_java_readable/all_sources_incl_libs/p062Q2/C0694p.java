package p062Q2;

import java.util.RandomAccess;
import p088Y1.AbstractC0923c;

/* renamed from: Q2.p */
/* loaded from: classes.dex */
public final class C0694p extends AbstractC0923c implements RandomAccess {

    /* renamed from: b */
    public final C0689k[] f2322b;

    /* renamed from: c */
    public final int[] f2323c;

    public C0694p(C0689k[] c0689kArr, int[] iArr) {
        this.f2322b = c0689kArr;
        this.f2323c = iArr;
    }

    @Override // p088Y1.AbstractC0923c, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C0689k) {
            return super.contains((C0689k) obj);
        }
        return false;
    }

    @Override // p088Y1.AbstractC0923c
    /* renamed from: f */
    public final int mo1509f() {
        return this.f2322b.length;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.f2322b[i];
    }

    @Override // p088Y1.AbstractC0923c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C0689k) {
            return super.indexOf((C0689k) obj);
        }
        return -1;
    }

    @Override // p088Y1.AbstractC0923c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C0689k) {
            return super.lastIndexOf((C0689k) obj);
        }
        return -1;
    }
}
