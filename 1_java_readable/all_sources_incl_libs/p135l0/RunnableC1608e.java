package p135l0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p012D.RunnableC0142c;
import p020F.RunnableC0211n;

/* renamed from: l0.e */
/* loaded from: classes.dex */
public final class RunnableC1608e implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ List f5728b;

    /* renamed from: c */
    public final /* synthetic */ List f5729c;

    /* renamed from: d */
    public final /* synthetic */ int f5730d;

    /* renamed from: e */
    public final /* synthetic */ RunnableC0211n f5731e;

    /* renamed from: f */
    public final /* synthetic */ C1610f f5732f;

    public RunnableC1608e(C1610f c1610f, List list, List list2, int i, RunnableC0211n runnableC0211n) {
        this.f5732f = c1610f;
        this.f5728b = list;
        this.f5729c = list2;
        this.f5730d = i;
        this.f5731e = runnableC0211n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ae, code lost:
    
        if (r6[(r3 + 1) + r8] > r6[(r3 - 1) + r8]) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f1  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        C1636s c1636s;
        C1638t c1638t;
        ArrayList arrayList3;
        ArrayList arrayList4;
        C1636s c1636s2;
        C1636s c1636s3;
        int i;
        int i3;
        C1638t c1638t2;
        C1638t c1638t3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        C1606d c1606d = new C1606d(0, this);
        int size = this.f5728b.size();
        int size2 = this.f5729c.size();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        C1636s c1636s4 = new C1636s();
        int i11 = 0;
        c1636s4.f5873a = 0;
        c1636s4.f5874b = size;
        c1636s4.f5875c = 0;
        c1636s4.f5876d = size2;
        arrayList6.add(c1636s4);
        int i12 = size + size2;
        int i13 = 1;
        int i14 = (((i12 + 1) / 2) * 2) + 1;
        int[] iArr = new int[i14];
        int i15 = i14 / 2;
        int[] iArr2 = new int[i14];
        ArrayList arrayList7 = new ArrayList();
        while (!arrayList6.isEmpty()) {
            C1636s c1636s5 = (C1636s) arrayList6.remove(arrayList6.size() - i13);
            if (c1636s5.m3697b() >= i13 && c1636s5.m3696a() >= i13) {
                int m3696a = ((c1636s5.m3696a() + c1636s5.m3697b()) + i13) / 2;
                int i16 = i13 + i15;
                iArr[i16] = c1636s5.f5873a;
                iArr2[i16] = c1636s5.f5874b;
                int i17 = i11;
                while (i17 < m3696a) {
                    int i18 = Math.abs(c1636s5.m3697b() - c1636s5.m3696a()) % 2 == i13 ? i13 : i11;
                    int m3697b = c1636s5.m3697b() - c1636s5.m3696a();
                    int i19 = -i17;
                    int i20 = i19;
                    while (true) {
                        if (i20 > i17) {
                            arrayList = arrayList6;
                            i = i11;
                            arrayList2 = arrayList7;
                            i3 = m3696a;
                            c1638t2 = null;
                            break;
                        }
                        if (i20 != i19) {
                            if (i20 != i17) {
                                i3 = m3696a;
                            } else {
                                i3 = m3696a;
                            }
                            i7 = iArr[(i20 - 1) + i15];
                            i8 = i7 + 1;
                            arrayList = arrayList6;
                            i9 = ((i8 - c1636s5.f5873a) + c1636s5.f5875c) - i20;
                            int i21 = (i17 == 0 && i8 == i7) ? i9 - 1 : i9;
                            arrayList2 = arrayList7;
                            while (i8 < c1636s5.f5874b && i9 < c1636s5.f5876d && c1606d.m3646n(i8, i9)) {
                                i8++;
                                i9++;
                            }
                            iArr[i20 + i15] = i8;
                            if (i18 == 0) {
                                int i22 = m3697b - i20;
                                i10 = i18;
                                if (i22 >= i19 + 1 && i22 <= i17 - 1 && iArr2[i22 + i15] <= i8) {
                                    c1638t2 = new C1638t();
                                    c1638t2.f5887a = i7;
                                    c1638t2.f5888b = i21;
                                    c1638t2.f5889c = i8;
                                    c1638t2.f5890d = i9;
                                    i = 0;
                                    c1638t2.f5891e = false;
                                    break;
                                }
                            } else {
                                i10 = i18;
                            }
                            i20 += 2;
                            i11 = 0;
                            arrayList6 = arrayList;
                            m3696a = i3;
                            arrayList7 = arrayList2;
                            i18 = i10;
                        } else {
                            i3 = m3696a;
                        }
                        i7 = iArr[i20 + 1 + i15];
                        i8 = i7;
                        arrayList = arrayList6;
                        i9 = ((i8 - c1636s5.f5873a) + c1636s5.f5875c) - i20;
                        if (i17 == 0) {
                        }
                        arrayList2 = arrayList7;
                        while (i8 < c1636s5.f5874b) {
                            i8++;
                            i9++;
                        }
                        iArr[i20 + i15] = i8;
                        if (i18 == 0) {
                        }
                        i20 += 2;
                        i11 = 0;
                        arrayList6 = arrayList;
                        m3696a = i3;
                        arrayList7 = arrayList2;
                        i18 = i10;
                    }
                    if (c1638t2 != null) {
                        c1638t = c1638t2;
                        c1636s = c1636s5;
                        break;
                    }
                    int i23 = (c1636s5.m3697b() - c1636s5.m3696a()) % 2 == 0 ? 1 : i;
                    int m3697b2 = c1636s5.m3697b() - c1636s5.m3696a();
                    int i24 = i19;
                    while (true) {
                        if (i24 > i17) {
                            c1636s = c1636s5;
                            c1638t3 = null;
                            break;
                        }
                        if (i24 == i19 || (i24 != i17 && iArr2[i24 + 1 + i15] < iArr2[(i24 - 1) + i15])) {
                            i4 = iArr2[i24 + 1 + i15];
                            i5 = i4;
                        } else {
                            i4 = iArr2[(i24 - 1) + i15];
                            i5 = i4 - 1;
                        }
                        int i25 = c1636s5.f5876d - ((c1636s5.f5874b - i5) - i24);
                        int i26 = (i17 == 0 || i5 != i4) ? i25 : i25 + 1;
                        while (i5 > c1636s5.f5873a && i25 > c1636s5.f5875c) {
                            c1636s = c1636s5;
                            if (!c1606d.m3646n(i5 - 1, i25 - 1)) {
                                break;
                            }
                            i5--;
                            i25--;
                            c1636s5 = c1636s;
                        }
                        c1636s = c1636s5;
                        iArr2[i24 + i15] = i5;
                        if (i23 != 0 && (i6 = m3697b2 - i24) >= i19 && i6 <= i17 && iArr[i6 + i15] >= i5) {
                            c1638t3 = new C1638t();
                            c1638t3.f5887a = i5;
                            c1638t3.f5888b = i25;
                            c1638t3.f5889c = i4;
                            c1638t3.f5890d = i26;
                            c1638t3.f5891e = true;
                            break;
                        }
                        i24 += 2;
                        c1636s5 = c1636s;
                    }
                    if (c1638t3 != null) {
                        c1638t = c1638t3;
                        break;
                    }
                    i17++;
                    arrayList6 = arrayList;
                    m3696a = i3;
                    arrayList7 = arrayList2;
                    c1636s5 = c1636s;
                    i13 = 1;
                    i11 = 0;
                }
            }
            arrayList = arrayList6;
            arrayList2 = arrayList7;
            c1636s = c1636s5;
            c1638t = null;
            if (c1638t != null) {
                if (c1638t.m3698a() > 0) {
                    int i27 = c1638t.f5890d;
                    int i28 = c1638t.f5888b;
                    int i29 = i27 - i28;
                    int i30 = c1638t.f5889c;
                    int i31 = c1638t.f5887a;
                    int i32 = i30 - i31;
                    arrayList5.add(i29 != i32 ? c1638t.f5891e ? new C1630p(i31, i28, c1638t.m3698a()) : i29 > i32 ? new C1630p(i31, i28 + 1, c1638t.m3698a()) : new C1630p(i31 + 1, i28, c1638t.m3698a()) : new C1630p(i31, i28, i32));
                }
                if (arrayList2.isEmpty()) {
                    c1636s2 = new C1636s();
                    arrayList4 = arrayList2;
                    c1636s3 = c1636s;
                    i13 = 1;
                } else {
                    i13 = 1;
                    arrayList4 = arrayList2;
                    c1636s2 = (C1636s) arrayList4.remove(arrayList2.size() - 1);
                    c1636s3 = c1636s;
                }
                c1636s2.f5873a = c1636s3.f5873a;
                c1636s2.f5875c = c1636s3.f5875c;
                c1636s2.f5874b = c1638t.f5887a;
                c1636s2.f5876d = c1638t.f5888b;
                arrayList3 = arrayList;
                arrayList3.add(c1636s2);
                c1636s3.f5874b = c1636s3.f5874b;
                c1636s3.f5876d = c1636s3.f5876d;
                c1636s3.f5873a = c1638t.f5889c;
                c1636s3.f5875c = c1638t.f5890d;
                arrayList3.add(c1636s3);
            } else {
                arrayList3 = arrayList;
                arrayList4 = arrayList2;
                i13 = 1;
                arrayList4.add(c1636s);
            }
            arrayList7 = arrayList4;
            arrayList6 = arrayList3;
            i11 = 0;
        }
        Collections.sort(arrayList5, AbstractC1604c.f5724c);
        this.f5732f.f5737c.execute(new RunnableC0142c(this, new C1632q(c1606d, arrayList5, iArr, iArr2), 5, false));
    }
}
