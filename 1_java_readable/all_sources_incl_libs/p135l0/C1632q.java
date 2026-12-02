package p135l0;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: l0.q */
/* loaded from: classes.dex */
public final class C1632q {

    /* renamed from: a */
    public final ArrayList f5858a;

    /* renamed from: b */
    public final int[] f5859b;

    /* renamed from: c */
    public final int[] f5860c;

    /* renamed from: d */
    public final C1606d f5861d;

    /* renamed from: e */
    public final int f5862e;

    /* renamed from: f */
    public final int f5863f;

    /* renamed from: g */
    public final boolean f5864g;

    public C1632q(C1606d c1606d, ArrayList arrayList, int[] iArr, int[] iArr2) {
        int[] iArr3;
        int[] iArr4;
        C1606d c1606d2;
        int i;
        C1630p c1630p;
        int i3;
        this.f5858a = arrayList;
        this.f5859b = iArr;
        this.f5860c = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.f5861d = c1606d;
        RunnableC1608e runnableC1608e = (RunnableC1608e) c1606d.f5726c;
        int size = runnableC1608e.f5728b.size();
        this.f5862e = size;
        int size2 = runnableC1608e.f5729c.size();
        this.f5863f = size2;
        this.f5864g = true;
        C1630p c1630p2 = arrayList.isEmpty() ? null : (C1630p) arrayList.get(0);
        if (c1630p2 == null || c1630p2.f5848a != 0 || c1630p2.f5849b != 0) {
            arrayList.add(0, new C1630p(0, 0, 0));
        }
        arrayList.add(new C1630p(size, size2, 0));
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            iArr3 = this.f5860c;
            iArr4 = this.f5859b;
            c1606d2 = this.f5861d;
            if (!hasNext) {
                break;
            }
            C1630p c1630p3 = (C1630p) it.next();
            for (int i4 = 0; i4 < c1630p3.f5850c; i4++) {
                int i5 = c1630p3.f5848a + i4;
                int i6 = c1630p3.f5849b + i4;
                int i7 = c1606d2.m3645m(i5, i6) ? 1 : 2;
                iArr4[i5] = (i6 << 4) | i7;
                iArr3[i6] = (i5 << 4) | i7;
            }
        }
        if (this.f5864g) {
            Iterator it2 = arrayList.iterator();
            int i8 = 0;
            while (it2.hasNext()) {
                C1630p c1630p4 = (C1630p) it2.next();
                while (true) {
                    i = c1630p4.f5848a;
                    if (i8 < i) {
                        if (iArr4[i8] == 0) {
                            int size3 = arrayList.size();
                            int i9 = 0;
                            int i10 = 0;
                            while (true) {
                                if (i9 < size3) {
                                    c1630p = (C1630p) arrayList.get(i9);
                                    while (true) {
                                        i3 = c1630p.f5849b;
                                        if (i10 < i3) {
                                            if (iArr3[i10] == 0 && c1606d2.m3646n(i8, i10)) {
                                                int i11 = c1606d2.m3645m(i8, i10) ? 8 : 4;
                                                iArr4[i8] = (i10 << 4) | i11;
                                                iArr3[i10] = i11 | (i8 << 4);
                                            } else {
                                                i10++;
                                            }
                                        }
                                    }
                                }
                                i10 = c1630p.f5850c + i3;
                                i9++;
                            }
                        }
                        i8++;
                    }
                }
                i8 = c1630p4.f5850c + i;
            }
        }
    }

    /* renamed from: a */
    public static C1634r m3695a(ArrayDeque arrayDeque, int i, boolean z2) {
        C1634r c1634r;
        Iterator it = arrayDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                c1634r = null;
                break;
            }
            c1634r = (C1634r) it.next();
            if (c1634r.f5866a == i && c1634r.f5868c == z2) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            C1634r c1634r2 = (C1634r) it.next();
            if (z2) {
                c1634r2.f5867b--;
            } else {
                c1634r2.f5867b++;
            }
        }
        return c1634r;
    }
}
