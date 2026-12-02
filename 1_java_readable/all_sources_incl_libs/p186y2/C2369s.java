package p186y2;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p003A2.C0017a;

/* renamed from: y2.s */
/* loaded from: classes.dex */
public final class C2369s {
    private volatile AtomicReferenceArray<Object> array;

    public C2369s(int i) {
        this.array = new AtomicReferenceArray<>(i);
    }

    /* renamed from: a */
    public final int m4927a() {
        return this.array.length();
    }

    /* renamed from: b */
    public final Object m4928b(int i) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        if (i < atomicReferenceArray.length()) {
            return atomicReferenceArray.get(i);
        }
        return null;
    }

    /* renamed from: c */
    public final void m4929c(int i, C0017a c0017a) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        int length = atomicReferenceArray.length();
        if (i < length) {
            atomicReferenceArray.set(i, c0017a);
            return;
        }
        int i3 = i + 1;
        int i4 = length * 2;
        if (i3 < i4) {
            i3 = i4;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(i3);
        for (int i5 = 0; i5 < length; i5++) {
            atomicReferenceArray2.set(i5, atomicReferenceArray.get(i5));
        }
        atomicReferenceArray2.set(i, c0017a);
        this.array = atomicReferenceArray2;
    }
}
