package p179x;

import java.util.ArrayList;

/* renamed from: x.l */
/* loaded from: classes.dex */
public final class C2282l {

    /* renamed from: a */
    public AbstractC2285o f7624a;

    /* renamed from: b */
    public ArrayList f7625b;

    /* renamed from: a */
    public static long m4783a(C2276f c2276f, long j) {
        AbstractC2285o abstractC2285o = c2276f.f7612d;
        if (abstractC2285o instanceof C2280j) {
            return j;
        }
        ArrayList arrayList = c2276f.f7619k;
        int size = arrayList.size();
        long j3 = j;
        for (int i = 0; i < size; i++) {
            InterfaceC2274d interfaceC2274d = (InterfaceC2274d) arrayList.get(i);
            if (interfaceC2274d instanceof C2276f) {
                C2276f c2276f2 = (C2276f) interfaceC2274d;
                if (c2276f2.f7612d != abstractC2285o) {
                    j3 = Math.min(j3, m4783a(c2276f2, c2276f2.f7614f + j));
                }
            }
        }
        if (c2276f != abstractC2285o.f7642i) {
            return j3;
        }
        long mo4756j = abstractC2285o.mo4756j();
        long j4 = j - mo4756j;
        return Math.min(Math.min(j3, m4783a(abstractC2285o.f7641h, j4)), j4 - r9.f7614f);
    }

    /* renamed from: b */
    public static long m4784b(C2276f c2276f, long j) {
        AbstractC2285o abstractC2285o = c2276f.f7612d;
        if (abstractC2285o instanceof C2280j) {
            return j;
        }
        ArrayList arrayList = c2276f.f7619k;
        int size = arrayList.size();
        long j3 = j;
        for (int i = 0; i < size; i++) {
            InterfaceC2274d interfaceC2274d = (InterfaceC2274d) arrayList.get(i);
            if (interfaceC2274d instanceof C2276f) {
                C2276f c2276f2 = (C2276f) interfaceC2274d;
                if (c2276f2.f7612d != abstractC2285o) {
                    j3 = Math.max(j3, m4784b(c2276f2, c2276f2.f7614f + j));
                }
            }
        }
        if (c2276f != abstractC2285o.f7641h) {
            return j3;
        }
        long mo4756j = abstractC2285o.mo4756j();
        long j4 = j + mo4756j;
        return Math.max(Math.max(j3, m4784b(abstractC2285o.f7642i, j4)), j4 - r9.f7614f);
    }
}
