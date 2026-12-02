package p176w;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p026G1.C0247h;
import p168u.C2177c;
import p168u.C2180f;
import p179x.AbstractC2278h;
import p179x.AbstractC2285o;
import p179x.C2272b;
import p179x.C2273c;
import p179x.C2275e;
import p179x.C2284n;
import p187z.C2382f;

/* renamed from: w.e */
/* loaded from: classes.dex */
public final class C2241e extends C2240d {

    /* renamed from: A0 */
    public int f7428A0;

    /* renamed from: B0 */
    public C2238b[] f7429B0;

    /* renamed from: C0 */
    public C2238b[] f7430C0;

    /* renamed from: D0 */
    public int f7431D0;

    /* renamed from: E0 */
    public boolean f7432E0;

    /* renamed from: F0 */
    public boolean f7433F0;

    /* renamed from: G0 */
    public WeakReference f7434G0;

    /* renamed from: H0 */
    public WeakReference f7435H0;

    /* renamed from: I0 */
    public WeakReference f7436I0;

    /* renamed from: J0 */
    public WeakReference f7437J0;

    /* renamed from: K0 */
    public final HashSet f7438K0;

    /* renamed from: L0 */
    public final C2272b f7439L0;

    /* renamed from: q0 */
    public ArrayList f7440q0 = new ArrayList();

    /* renamed from: r0 */
    public final C0247h f7441r0 = new C0247h(this);

    /* renamed from: s0 */
    public final C2275e f7442s0;

    /* renamed from: t0 */
    public int f7443t0;

    /* renamed from: u0 */
    public C2382f f7444u0;

    /* renamed from: v0 */
    public boolean f7445v0;

    /* renamed from: w0 */
    public final C2177c f7446w0;

    /* renamed from: x0 */
    public int f7447x0;

    /* renamed from: y0 */
    public int f7448y0;

    /* renamed from: z0 */
    public int f7449z0;

    public C2241e() {
        C2275e c2275e = new C2275e();
        c2275e.f7602b = true;
        c2275e.f7603c = true;
        c2275e.f7605e = new ArrayList();
        new ArrayList();
        c2275e.f7606f = null;
        c2275e.f7607g = new C2272b();
        c2275e.f7608h = new ArrayList();
        c2275e.f7601a = this;
        c2275e.f7604d = this;
        this.f7442s0 = c2275e;
        this.f7444u0 = null;
        this.f7445v0 = false;
        this.f7446w0 = new C2177c();
        this.f7449z0 = 0;
        this.f7428A0 = 0;
        this.f7429B0 = new C2238b[4];
        this.f7430C0 = new C2238b[4];
        this.f7431D0 = 257;
        this.f7432E0 = false;
        this.f7433F0 = false;
        this.f7434G0 = null;
        this.f7435H0 = null;
        this.f7436I0 = null;
        this.f7437J0 = null;
        this.f7438K0 = new HashSet();
        this.f7439L0 = new C2272b();
    }

    /* renamed from: V */
    public static void m4706V(C2240d c2240d, C2382f c2382f, C2272b c2272b) {
        int i;
        int i3;
        if (c2382f == null) {
            return;
        }
        if (c2240d.f7399g0 == 8 || (c2240d instanceof C2244h) || (c2240d instanceof C2237a)) {
            c2272b.f7593e = 0;
            c2272b.f7594f = 0;
            return;
        }
        int[] iArr = c2240d.f7417p0;
        c2272b.f7589a = iArr[0];
        c2272b.f7590b = iArr[1];
        c2272b.f7591c = c2240d.m4696q();
        c2272b.f7592d = c2240d.m4692k();
        c2272b.f7597i = false;
        c2272b.f7598j = 0;
        boolean z2 = c2272b.f7589a == 3;
        boolean z3 = c2272b.f7590b == 3;
        boolean z4 = z2 && c2240d.f7382W > 0.0f;
        boolean z5 = z3 && c2240d.f7382W > 0.0f;
        if (z2 && c2240d.m4699t(0) && c2240d.f7419r == 0 && !z4) {
            c2272b.f7589a = 2;
            if (z3 && c2240d.f7420s == 0) {
                c2272b.f7589a = 1;
            }
            z2 = false;
        }
        if (z3 && c2240d.m4699t(1) && c2240d.f7420s == 0 && !z5) {
            c2272b.f7590b = 2;
            if (z2 && c2240d.f7419r == 0) {
                c2272b.f7590b = 1;
            }
            z3 = false;
        }
        if (c2240d.mo4649A()) {
            c2272b.f7589a = 1;
            z2 = false;
        }
        if (c2240d.mo4650B()) {
            c2272b.f7590b = 1;
            z3 = false;
        }
        int[] iArr2 = c2240d.f7421t;
        if (z4) {
            if (iArr2[0] == 4) {
                c2272b.f7589a = 1;
            } else if (!z3) {
                if (c2272b.f7590b == 1) {
                    i3 = c2272b.f7592d;
                } else {
                    c2272b.f7589a = 2;
                    c2382f.m4947b(c2240d, c2272b);
                    i3 = c2272b.f7594f;
                }
                c2272b.f7589a = 1;
                c2272b.f7591c = (int) (c2240d.f7382W * i3);
            }
        }
        if (z5) {
            if (iArr2[1] == 4) {
                c2272b.f7590b = 1;
            } else if (!z2) {
                if (c2272b.f7589a == 1) {
                    i = c2272b.f7591c;
                } else {
                    c2272b.f7590b = 2;
                    c2382f.m4947b(c2240d, c2272b);
                    i = c2272b.f7593e;
                }
                c2272b.f7590b = 1;
                if (c2240d.f7383X == -1) {
                    c2272b.f7592d = (int) (i / c2240d.f7382W);
                } else {
                    c2272b.f7592d = (int) (c2240d.f7382W * i);
                }
            }
        }
        c2382f.m4947b(c2240d, c2272b);
        c2240d.m4681O(c2272b.f7593e);
        c2240d.m4678L(c2272b.f7594f);
        c2240d.f7364E = c2272b.f7596h;
        c2240d.m4675I(c2272b.f7595g);
        c2272b.f7598j = 0;
    }

    @Override // p176w.C2240d
    /* renamed from: C */
    public final void mo4671C() {
        this.f7446w0.m4561t();
        this.f7447x0 = 0;
        this.f7448y0 = 0;
        this.f7440q0.clear();
        super.mo4671C();
    }

    @Override // p176w.C2240d
    /* renamed from: F */
    public final void mo4674F(C0247h c0247h) {
        super.mo4674F(c0247h);
        int size = this.f7440q0.size();
        for (int i = 0; i < size; i++) {
            ((C2240d) this.f7440q0.get(i)).mo4674F(c0247h);
        }
    }

    @Override // p176w.C2240d
    /* renamed from: P */
    public final void mo4682P(boolean z2, boolean z3) {
        super.mo4682P(z2, z3);
        int size = this.f7440q0.size();
        for (int i = 0; i < size; i++) {
            ((C2240d) this.f7440q0.get(i)).mo4682P(z2, z3);
        }
    }

    /* renamed from: R */
    public final void m4707R(C2240d c2240d, int i) {
        if (i == 0) {
            int i3 = this.f7449z0 + 1;
            C2238b[] c2238bArr = this.f7430C0;
            if (i3 >= c2238bArr.length) {
                this.f7430C0 = (C2238b[]) Arrays.copyOf(c2238bArr, c2238bArr.length * 2);
            }
            C2238b[] c2238bArr2 = this.f7430C0;
            int i4 = this.f7449z0;
            c2238bArr2[i4] = new C2238b(c2240d, 0, this.f7445v0);
            this.f7449z0 = i4 + 1;
            return;
        }
        if (i == 1) {
            int i5 = this.f7428A0 + 1;
            C2238b[] c2238bArr3 = this.f7429B0;
            if (i5 >= c2238bArr3.length) {
                this.f7429B0 = (C2238b[]) Arrays.copyOf(c2238bArr3, c2238bArr3.length * 2);
            }
            C2238b[] c2238bArr4 = this.f7429B0;
            int i6 = this.f7428A0;
            c2238bArr4[i6] = new C2238b(c2240d, 1, this.f7445v0);
            this.f7428A0 = i6 + 1;
        }
    }

    /* renamed from: S */
    public final void m4708S(C2177c c2177c) {
        boolean m4711W = m4711W(64);
        mo4653b(c2177c, m4711W);
        int size = this.f7440q0.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            C2240d c2240d = (C2240d) this.f7440q0.get(i);
            boolean[] zArr = c2240d.f7378S;
            zArr[0] = false;
            zArr[1] = false;
            if (c2240d instanceof C2237a) {
                z2 = true;
            }
        }
        if (z2) {
            for (int i3 = 0; i3 < size; i3++) {
                C2240d c2240d2 = (C2240d) this.f7440q0.get(i3);
                if (c2240d2 instanceof C2237a) {
                    C2237a c2237a = (C2237a) c2240d2;
                    for (int i4 = 0; i4 < c2237a.f7511r0; i4++) {
                        C2240d c2240d3 = c2237a.f7510q0[i4];
                        if (c2237a.f7331t0 || c2240d3.mo4654c()) {
                            int i5 = c2237a.f7330s0;
                            if (i5 == 0 || i5 == 1) {
                                c2240d3.f7378S[0] = true;
                            } else if (i5 == 2 || i5 == 3) {
                                c2240d3.f7378S[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.f7438K0;
        hashSet.clear();
        for (int i6 = 0; i6 < size; i6++) {
            C2240d c2240d4 = (C2240d) this.f7440q0.get(i6);
            c2240d4.getClass();
            boolean z3 = c2240d4 instanceof C2243g;
            if (z3 || (c2240d4 instanceof C2244h)) {
                if (z3) {
                    hashSet.add(c2240d4);
                } else {
                    c2240d4.mo4653b(c2177c, m4711W);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C2243g c2243g = (C2243g) ((C2240d) it.next());
                for (int i7 = 0; i7 < c2243g.f7511r0; i7++) {
                    if (hashSet.contains(c2243g.f7510q0[i7])) {
                        c2243g.mo4653b(c2177c, m4711W);
                        hashSet.remove(c2243g);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((C2240d) it2.next()).mo4653b(c2177c, m4711W);
                }
                hashSet.clear();
            }
        }
        if (C2177c.f7123p) {
            HashSet hashSet2 = new HashSet();
            for (int i8 = 0; i8 < size; i8++) {
                C2240d c2240d5 = (C2240d) this.f7440q0.get(i8);
                c2240d5.getClass();
                if (!(c2240d5 instanceof C2243g) && !(c2240d5 instanceof C2244h)) {
                    hashSet2.add(c2240d5);
                }
            }
            m4684a(this, c2177c, hashSet2, this.f7417p0[0] == 2 ? 0 : 1, false);
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                C2240d c2240d6 = (C2240d) it3.next();
                AbstractC2246j.m4726b(this, c2177c, c2240d6);
                c2240d6.mo4653b(c2177c, m4711W);
            }
        } else {
            for (int i9 = 0; i9 < size; i9++) {
                C2240d c2240d7 = (C2240d) this.f7440q0.get(i9);
                if (c2240d7 instanceof C2241e) {
                    int[] iArr = c2240d7.f7417p0;
                    int i10 = iArr[0];
                    int i11 = iArr[1];
                    if (i10 == 2) {
                        c2240d7.m4679M(1);
                    }
                    if (i11 == 2) {
                        c2240d7.m4680N(1);
                    }
                    c2240d7.mo4653b(c2177c, m4711W);
                    if (i10 == 2) {
                        c2240d7.m4679M(i10);
                    }
                    if (i11 == 2) {
                        c2240d7.m4680N(i11);
                    }
                } else {
                    AbstractC2246j.m4726b(this, c2177c, c2240d7);
                    if (!(c2240d7 instanceof C2243g) && !(c2240d7 instanceof C2244h)) {
                        c2240d7.mo4653b(c2177c, m4711W);
                    }
                }
            }
        }
        if (this.f7449z0 > 0) {
            AbstractC2246j.m4725a(this, c2177c, null, 0);
        }
        if (this.f7428A0 > 0) {
            AbstractC2246j.m4725a(this, c2177c, null, 1);
        }
    }

    /* renamed from: T */
    public final boolean m4709T(int i, boolean z2) {
        boolean z3;
        C2275e c2275e = this.f7442s0;
        C2241e c2241e = c2275e.f7601a;
        boolean z4 = false;
        int m4691j = c2241e.m4691j(0);
        int m4691j2 = c2241e.m4691j(1);
        int m4697r = c2241e.m4697r();
        int m4698s = c2241e.m4698s();
        ArrayList arrayList = c2275e.f7605e;
        if (z2 && (m4691j == 2 || m4691j2 == 2)) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC2285o abstractC2285o = (AbstractC2285o) it.next();
                if (abstractC2285o.f7639f == i && !abstractC2285o.mo4757k()) {
                    z2 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z2 && m4691j == 2) {
                    c2241e.m4679M(1);
                    c2241e.m4681O(c2275e.m4763d(c2241e, 0));
                    c2241e.f7392d.f7638e.mo4769d(c2241e.m4696q());
                }
            } else if (z2 && m4691j2 == 2) {
                c2241e.m4680N(1);
                c2241e.m4678L(c2275e.m4763d(c2241e, 1));
                c2241e.f7394e.f7638e.mo4769d(c2241e.m4692k());
            }
        }
        int[] iArr = c2241e.f7417p0;
        if (i == 0) {
            int i3 = iArr[0];
            if (i3 == 1 || i3 == 4) {
                int m4696q = c2241e.m4696q() + m4697r;
                c2241e.f7392d.f7642i.mo4769d(m4696q);
                c2241e.f7392d.f7638e.mo4769d(m4696q - m4697r);
                z3 = true;
            }
            z3 = false;
        } else {
            int i4 = iArr[1];
            if (i4 == 1 || i4 == 4) {
                int m4692k = c2241e.m4692k() + m4698s;
                c2241e.f7394e.f7642i.mo4769d(m4692k);
                c2241e.f7394e.f7638e.mo4769d(m4692k - m4698s);
                z3 = true;
            }
            z3 = false;
        }
        c2275e.m4766g();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AbstractC2285o abstractC2285o2 = (AbstractC2285o) it2.next();
            if (abstractC2285o2.f7639f == i && (abstractC2285o2.f7635b != c2241e || abstractC2285o2.f7640g)) {
                abstractC2285o2.mo4754e();
            }
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z4 = true;
                break;
            }
            AbstractC2285o abstractC2285o3 = (AbstractC2285o) it3.next();
            if (abstractC2285o3.f7639f == i && (z3 || abstractC2285o3.f7635b != c2241e)) {
                if (!abstractC2285o3.f7641h.f7618j) {
                    break;
                }
                if (!abstractC2285o3.f7642i.f7618j) {
                    break;
                }
                if (!(abstractC2285o3 instanceof C2273c) && !abstractC2285o3.f7638e.f7618j) {
                    break;
                }
            }
        }
        c2241e.m4679M(m4691j);
        c2241e.m4680N(m4691j2);
        return z4;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(31:227|228|229|(1:231)|232|233|(2:234|235)|(3:353|354|(28:356|357|358|359|360|361|362|238|239|(1:243)|244|(6:248|249|250|251|252|253)|325|(1:350)(9:329|330|331|332|333|334|335|336|337)|338|339|260|(4:262|(3:264|(2:270|271)(1:268)|269)|272|273)(4:320|(1:322)|323|324)|274|(6:279|(1:281)|282|283|(1:287)|(1:291))|292|(1:294)(1:319)|295|(1:297)(1:318)|(1:317)(4:299|(1:304)|305|(3:310|(2:312|313)(1:315)|314))|316|(0)(0)|314))|237|238|239|(2:241|243)|244|(7:246|248|249|250|251|252|253)|325|(1:327)|350|338|339|260|(0)(0)|274|(7:277|279|(0)|282|283|(2:285|287)|(2:289|291))|292|(0)(0)|295|(0)(0)|(0)(0)|316|(0)(0)|314) */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0797, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:204:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0675 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x07c0  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0818 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0824 A[LOOP:14: B:280:0x0822->B:281:0x0824, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x08f1  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x08f2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0609 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:625:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x0633  */
    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4710U() {
        int i;
        Object[] objArr;
        C2239c c2239c;
        int i3;
        int i4;
        C2239c c2239c2;
        int i5;
        int i6;
        C2177c c2177c;
        int i7;
        boolean z2;
        char c3;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int max;
        ?? r6;
        boolean z7;
        int max2;
        boolean z8;
        boolean z9;
        int i10;
        int i11;
        int max3;
        int max4;
        WeakReference weakReference;
        C2180f m4553k;
        C2177c c2177c2;
        WeakReference weakReference2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        C2177c c2177c3;
        C2239c c2239c3;
        int i12;
        int i13;
        int i14;
        char c4;
        C2284n c2284n;
        C2284n c2284n2;
        int i15;
        int i16;
        int i17;
        int i18;
        int m4787b;
        C2284n c2284n3;
        C2284n c2284n4;
        int[] iArr;
        this.f7384Y = 0;
        this.f7385Z = 0;
        this.f7432E0 = false;
        this.f7433F0 = false;
        int size = this.f7440q0.size();
        int max5 = Math.max(0, m4696q());
        int max6 = Math.max(0, m4692k());
        int[] iArr2 = this.f7417p0;
        int i19 = iArr2[1];
        int i20 = iArr2[0];
        int i21 = this.f7443t0;
        C2239c c2239c4 = this.f7369J;
        C2239c c2239c5 = this.f7368I;
        if (i21 == 0 && AbstractC2246j.m4727c(this.f7431D0, 1)) {
            C2382f c2382f = this.f7444u0;
            int i22 = iArr2[0];
            int i23 = iArr2[1];
            m4673E();
            ArrayList arrayList = this.f7440q0;
            int size2 = arrayList.size();
            for (int i24 = 0; i24 < size2; i24++) {
                ((C2240d) arrayList.get(i24)).m4673E();
            }
            boolean z10 = this.f7445v0;
            if (i22 == 1) {
                m4676J(0, m4696q());
            } else {
                c2239c5.m4666l(0);
                this.f7384Y = 0;
            }
            int i25 = 0;
            boolean z11 = false;
            boolean z12 = false;
            while (i25 < size2) {
                C2239c c2239c6 = c2239c5;
                C2240d c2240d = (C2240d) arrayList.get(i25);
                int i26 = max6;
                if (c2240d instanceof C2244h) {
                    C2244h c2244h = (C2244h) c2240d;
                    iArr = iArr2;
                    if (c2244h.f7508u0 == 1) {
                        int i27 = c2244h.f7505r0;
                        if (i27 != -1) {
                            c2244h.m4722R(i27);
                        } else if (c2244h.f7506s0 != -1 && mo4649A()) {
                            c2244h.m4722R(m4696q() - c2244h.f7506s0);
                        } else if (mo4649A()) {
                            c2244h.m4722R((int) ((c2244h.f7504q0 * m4696q()) + 0.5f));
                        }
                        z11 = true;
                    }
                } else {
                    iArr = iArr2;
                    if ((c2240d instanceof C2237a) && ((C2237a) c2240d).m4652U() == 0) {
                        z12 = true;
                    }
                }
                i25++;
                max6 = i26;
                c2239c5 = c2239c6;
                iArr2 = iArr;
            }
            i = max6;
            objArr = iArr2;
            c2239c = c2239c5;
            if (z11) {
                for (int i28 = 0; i28 < size2; i28++) {
                    C2240d c2240d2 = (C2240d) arrayList.get(i28);
                    if (c2240d2 instanceof C2244h) {
                        C2244h c2244h2 = (C2244h) c2240d2;
                        if (c2244h2.f7508u0 == 1) {
                            AbstractC2278h.m4772c(0, c2244h2, c2382f, z10);
                        }
                    }
                }
            }
            AbstractC2278h.m4772c(0, this, c2382f, z10);
            if (z12) {
                for (int i29 = 0; i29 < size2; i29++) {
                    C2240d c2240d3 = (C2240d) arrayList.get(i29);
                    if (c2240d3 instanceof C2237a) {
                        C2237a c2237a = (C2237a) c2240d3;
                        if (c2237a.m4652U() == 0 && c2237a.m4651T()) {
                            AbstractC2278h.m4772c(1, c2237a, c2382f, z10);
                        }
                    }
                }
            }
            if (i23 == 1) {
                m4677K(0, m4692k());
            } else {
                c2239c4.m4666l(0);
                this.f7385Z = 0;
            }
            boolean z13 = false;
            boolean z14 = false;
            for (int i30 = 0; i30 < size2; i30++) {
                C2240d c2240d4 = (C2240d) arrayList.get(i30);
                if (c2240d4 instanceof C2244h) {
                    C2244h c2244h3 = (C2244h) c2240d4;
                    if (c2244h3.f7508u0 == 0) {
                        int i31 = c2244h3.f7505r0;
                        if (i31 != -1) {
                            c2244h3.m4722R(i31);
                        } else if (c2244h3.f7506s0 != -1 && mo4650B()) {
                            c2244h3.m4722R(m4692k() - c2244h3.f7506s0);
                        } else if (mo4650B()) {
                            c2244h3.m4722R((int) ((c2244h3.f7504q0 * m4692k()) + 0.5f));
                        }
                        z13 = true;
                    }
                } else if ((c2240d4 instanceof C2237a) && ((C2237a) c2240d4).m4652U() == 1) {
                    z14 = true;
                }
            }
            if (z13) {
                for (int i32 = 0; i32 < size2; i32++) {
                    C2240d c2240d5 = (C2240d) arrayList.get(i32);
                    if (c2240d5 instanceof C2244h) {
                        C2244h c2244h4 = (C2244h) c2240d5;
                        if (c2244h4.f7508u0 == 0) {
                            AbstractC2278h.m4778i(1, c2244h4, c2382f);
                        }
                    }
                }
            }
            AbstractC2278h.m4778i(0, this, c2382f);
            if (z14) {
                for (int i33 = 0; i33 < size2; i33++) {
                    C2240d c2240d6 = (C2240d) arrayList.get(i33);
                    if (c2240d6 instanceof C2237a) {
                        C2237a c2237a2 = (C2237a) c2240d6;
                        if (c2237a2.m4652U() == 1 && c2237a2.m4651T()) {
                            AbstractC2278h.m4778i(1, c2237a2, c2382f);
                        }
                    }
                }
            }
            for (int i34 = 0; i34 < size2; i34++) {
                C2240d c2240d7 = (C2240d) arrayList.get(i34);
                if (c2240d7.m4705z() && AbstractC2278h.m4770a(c2240d7)) {
                    m4706V(c2240d7, c2382f, AbstractC2278h.f7622a);
                    if (!(c2240d7 instanceof C2244h)) {
                        AbstractC2278h.m4772c(0, c2240d7, c2382f, z10);
                        AbstractC2278h.m4778i(0, c2240d7, c2382f);
                    } else if (((C2244h) c2240d7).f7508u0 == 0) {
                        AbstractC2278h.m4778i(0, c2240d7, c2382f);
                    } else {
                        AbstractC2278h.m4772c(0, c2240d7, c2382f, z10);
                    }
                }
            }
            for (int i35 = 0; i35 < size; i35++) {
                C2240d c2240d8 = (C2240d) this.f7440q0.get(i35);
                if (c2240d8.m4705z() && !(c2240d8 instanceof C2244h) && !(c2240d8 instanceof C2237a) && !(c2240d8 instanceof C2243g) && !c2240d8.f7365F) {
                    int m4691j = c2240d8.m4691j(0);
                    int m4691j2 = c2240d8.m4691j(1);
                    if (m4691j != 3 || c2240d8.f7419r == 1 || m4691j2 != 3 || c2240d8.f7420s == 1) {
                        m4706V(c2240d8, this.f7444u0, new C2272b());
                    }
                }
            }
        } else {
            i = max6;
            objArr = iArr2;
            c2239c = c2239c5;
        }
        C2177c c2177c4 = this.f7446w0;
        if (size <= 2 || !((i20 == 2 || i19 == 2) && AbstractC2246j.m4727c(this.f7431D0, 1024))) {
            i3 = size;
            i4 = i19;
            c2239c2 = c2239c4;
            i5 = i;
            i6 = max5;
            c2177c = c2177c4;
            i7 = i20;
        } else {
            C2382f c2382f2 = this.f7444u0;
            ArrayList arrayList2 = this.f7440q0;
            int size3 = arrayList2.size();
            int i36 = 0;
            while (i36 < size3) {
                C2240d c2240d9 = (C2240d) arrayList2.get(i36);
                char c5 = objArr[0];
                char c6 = objArr[1];
                int[] iArr3 = c2240d9.f7417p0;
                c2239c2 = c2239c4;
                if (!AbstractC2278h.m4777h(c5, c6, iArr3[0], iArr3[1]) || (c2240d9 instanceof C2243g)) {
                    i12 = max5;
                    i3 = size;
                    i13 = i19;
                    i14 = i20;
                    c2177c = c2177c4;
                    break;
                }
                i36++;
                c2239c4 = c2239c2;
            }
            c2239c2 = c2239c4;
            int i37 = 0;
            ArrayList arrayList3 = null;
            ArrayList arrayList4 = null;
            ArrayList arrayList5 = null;
            ArrayList arrayList6 = null;
            ArrayList arrayList7 = null;
            ArrayList arrayList8 = null;
            while (i37 < size3) {
                int i38 = size;
                C2240d c2240d10 = (C2240d) arrayList2.get(i37);
                int i39 = i19;
                char c7 = objArr[0];
                int i40 = max5;
                char c8 = objArr[1];
                int i41 = i20;
                int[] iArr4 = c2240d10.f7417p0;
                C2177c c2177c5 = c2177c4;
                if (!AbstractC2278h.m4777h(c7, c8, iArr4[0], iArr4[1])) {
                    m4706V(c2240d10, c2382f2, this.f7439L0);
                }
                boolean z15 = c2240d10 instanceof C2244h;
                if (z15) {
                    C2244h c2244h5 = (C2244h) c2240d10;
                    if (c2244h5.f7508u0 == 0) {
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                        }
                        arrayList5.add(c2244h5);
                    }
                    if (c2244h5.f7508u0 == 1) {
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList3.add(c2244h5);
                    }
                }
                if (c2240d10 instanceof AbstractC2245i) {
                    if (c2240d10 instanceof C2237a) {
                        C2237a c2237a3 = (C2237a) c2240d10;
                        if (c2237a3.m4652U() == 0) {
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            arrayList4.add(c2237a3);
                        }
                        if (c2237a3.m4652U() == 1) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(c2237a3);
                        }
                    } else {
                        AbstractC2245i abstractC2245i = (AbstractC2245i) c2240d10;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(abstractC2245i);
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                        }
                        arrayList6.add(abstractC2245i);
                    }
                }
                if (c2240d10.f7368I.f7356f == null && c2240d10.f7370K.f7356f == null && !z15 && !(c2240d10 instanceof C2237a)) {
                    if (arrayList7 == null) {
                        arrayList7 = new ArrayList();
                    }
                    arrayList7.add(c2240d10);
                }
                if (c2240d10.f7369J.f7356f == null && c2240d10.f7371L.f7356f == null && c2240d10.f7372M.f7356f == null && !z15 && !(c2240d10 instanceof C2237a)) {
                    if (arrayList8 == null) {
                        arrayList8 = new ArrayList();
                    }
                    arrayList8.add(c2240d10);
                }
                i37++;
                i19 = i39;
                size = i38;
                max5 = i40;
                i20 = i41;
                c2177c4 = c2177c5;
            }
            i12 = max5;
            C2177c c2177c6 = c2177c4;
            i3 = size;
            i13 = i19;
            i14 = i20;
            ArrayList arrayList9 = new ArrayList();
            if (arrayList3 != null) {
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    AbstractC2278h.m4771b((C2244h) it.next(), 0, arrayList9, null);
                }
            }
            int i42 = 0;
            C2284n c2284n5 = null;
            if (arrayList4 != null) {
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    AbstractC2245i abstractC2245i2 = (AbstractC2245i) it2.next();
                    C2284n m4771b = AbstractC2278h.m4771b(abstractC2245i2, i42, arrayList9, c2284n5);
                    abstractC2245i2.m4724R(i42, arrayList9, m4771b);
                    m4771b.m4786a(arrayList9);
                    i42 = 0;
                    c2284n5 = null;
                }
            }
            HashSet hashSet = mo4690i(2).f7351a;
            if (hashSet != null) {
                Iterator it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    AbstractC2278h.m4771b(((C2239c) it3.next()).f7354d, 0, arrayList9, null);
                }
            }
            HashSet hashSet2 = mo4690i(4).f7351a;
            if (hashSet2 != null) {
                Iterator it4 = hashSet2.iterator();
                while (it4.hasNext()) {
                    AbstractC2278h.m4771b(((C2239c) it4.next()).f7354d, 0, arrayList9, null);
                }
            }
            HashSet hashSet3 = mo4690i(7).f7351a;
            if (hashSet3 != null) {
                Iterator it5 = hashSet3.iterator();
                while (it5.hasNext()) {
                    AbstractC2278h.m4771b(((C2239c) it5.next()).f7354d, 0, arrayList9, null);
                }
            }
            C2284n c2284n6 = null;
            if (arrayList7 != null) {
                Iterator it6 = arrayList7.iterator();
                while (it6.hasNext()) {
                    AbstractC2278h.m4771b((C2240d) it6.next(), 0, arrayList9, null);
                }
            }
            if (arrayList5 != null) {
                Iterator it7 = arrayList5.iterator();
                while (it7.hasNext()) {
                    AbstractC2278h.m4771b((C2244h) it7.next(), 1, arrayList9, null);
                }
            }
            int i43 = 1;
            if (arrayList6 != null) {
                Iterator it8 = arrayList6.iterator();
                while (it8.hasNext()) {
                    AbstractC2245i abstractC2245i3 = (AbstractC2245i) it8.next();
                    C2284n m4771b2 = AbstractC2278h.m4771b(abstractC2245i3, i43, arrayList9, c2284n6);
                    abstractC2245i3.m4724R(i43, arrayList9, m4771b2);
                    m4771b2.m4786a(arrayList9);
                    i43 = 1;
                    c2284n6 = null;
                }
            }
            HashSet hashSet4 = mo4690i(3).f7351a;
            if (hashSet4 != null) {
                Iterator it9 = hashSet4.iterator();
                while (it9.hasNext()) {
                    AbstractC2278h.m4771b(((C2239c) it9.next()).f7354d, 1, arrayList9, null);
                }
            }
            HashSet hashSet5 = mo4690i(6).f7351a;
            if (hashSet5 != null) {
                Iterator it10 = hashSet5.iterator();
                while (it10.hasNext()) {
                    AbstractC2278h.m4771b(((C2239c) it10.next()).f7354d, 1, arrayList9, null);
                }
            }
            HashSet hashSet6 = mo4690i(5).f7351a;
            if (hashSet6 != null) {
                Iterator it11 = hashSet6.iterator();
                while (it11.hasNext()) {
                    AbstractC2278h.m4771b(((C2239c) it11.next()).f7354d, 1, arrayList9, null);
                }
            }
            HashSet hashSet7 = mo4690i(7).f7351a;
            if (hashSet7 != null) {
                Iterator it12 = hashSet7.iterator();
                while (it12.hasNext()) {
                    AbstractC2278h.m4771b(((C2239c) it12.next()).f7354d, 1, arrayList9, null);
                }
            }
            if (arrayList8 != null) {
                Iterator it13 = arrayList8.iterator();
                while (it13.hasNext()) {
                    AbstractC2278h.m4771b((C2240d) it13.next(), 1, arrayList9, null);
                }
            }
            for (int i44 = 0; i44 < size3; i44++) {
                C2240d c2240d11 = (C2240d) arrayList2.get(i44);
                int[] iArr5 = c2240d11.f7417p0;
                if (iArr5[0] == 3 && iArr5[1] == 3) {
                    int i45 = c2240d11.f7413n0;
                    int size4 = arrayList9.size();
                    int i46 = 0;
                    while (true) {
                        if (i46 >= size4) {
                            c2284n3 = null;
                            break;
                        }
                        c2284n3 = (C2284n) arrayList9.get(i46);
                        if (i45 == c2284n3.f7630b) {
                            break;
                        } else {
                            i46++;
                        }
                    }
                    int i47 = c2240d11.f7415o0;
                    int size5 = arrayList9.size();
                    int i48 = 0;
                    while (true) {
                        if (i48 >= size5) {
                            c2284n4 = null;
                            break;
                        }
                        c2284n4 = (C2284n) arrayList9.get(i48);
                        if (i47 == c2284n4.f7630b) {
                            break;
                        } else {
                            i48++;
                        }
                    }
                    if (c2284n3 != null && c2284n4 != null) {
                        c2284n3.m4788c(0, c2284n4);
                        c2284n4.f7631c = 2;
                        arrayList9.remove(c2284n3);
                    }
                }
            }
            if (arrayList9.size() > 1) {
                if (objArr[0] == 2) {
                    Iterator it14 = arrayList9.iterator();
                    int i49 = 0;
                    c2284n = null;
                    while (it14.hasNext()) {
                        C2284n c2284n7 = (C2284n) it14.next();
                        if (c2284n7.f7631c != 1) {
                            C2177c c2177c7 = c2177c6;
                            int m4787b2 = c2284n7.m4787b(c2177c7, 0);
                            if (m4787b2 > i49) {
                                c2284n = c2284n7;
                                i49 = m4787b2;
                            }
                            c2177c6 = c2177c7;
                        }
                    }
                    c2177c = c2177c6;
                    c4 = 1;
                    if (c2284n != null) {
                        m4679M(1);
                        m4681O(i49);
                        if (objArr[c4] == 2) {
                            Iterator it15 = arrayList9.iterator();
                            int i50 = 0;
                            c2284n2 = null;
                            while (it15.hasNext()) {
                                C2284n c2284n8 = (C2284n) it15.next();
                                if (c2284n8.f7631c != 0 && (m4787b = c2284n8.m4787b(c2177c, 1)) > i50) {
                                    c2284n2 = c2284n8;
                                    i50 = m4787b;
                                }
                            }
                            if (c2284n2 != null) {
                                m4680N(1);
                                m4678L(i50);
                                if (c2284n == null || c2284n2 != null) {
                                    i7 = i14;
                                    if (i7 == 2) {
                                        i15 = i12;
                                        if (i15 >= m4696q() || i15 <= 0) {
                                            i16 = m4696q();
                                            i4 = i13;
                                            if (i4 != 2) {
                                                i17 = i;
                                                if (i17 >= m4692k() || i17 <= 0) {
                                                    i18 = m4692k();
                                                    i5 = i18;
                                                    i6 = i16;
                                                    z2 = true;
                                                    boolean z16 = !m4711W(64) || m4711W(128);
                                                    c2177c.getClass();
                                                    c2177c.f7131g = false;
                                                    if (this.f7431D0 == 0 && z16) {
                                                        c3 = 1;
                                                        c2177c.f7131g = true;
                                                    } else {
                                                        c3 = 1;
                                                    }
                                                    ArrayList arrayList10 = this.f7440q0;
                                                    boolean z17 = objArr[0] != 2 || objArr[c3] == 2;
                                                    this.f7449z0 = 0;
                                                    this.f7428A0 = 0;
                                                    i8 = i3;
                                                    for (i9 = 0; i9 < i8; i9++) {
                                                        C2240d c2240d12 = (C2240d) this.f7440q0.get(i9);
                                                        if (c2240d12 instanceof C2241e) {
                                                            ((C2241e) c2240d12).m4710U();
                                                        }
                                                    }
                                                    boolean m4711W = m4711W(64);
                                                    boolean z18 = z2;
                                                    int i51 = 0;
                                                    z3 = true;
                                                    while (z3) {
                                                        int i52 = i51 + 1;
                                                        try {
                                                            c2177c.m4561t();
                                                            this.f7449z0 = 0;
                                                            this.f7428A0 = 0;
                                                            m4688g(c2177c);
                                                            for (int i53 = 0; i53 < i8; i53++) {
                                                                ((C2240d) this.f7440q0.get(i53)).m4688g(c2177c);
                                                            }
                                                            m4708S(c2177c);
                                                            try {
                                                                weakReference = this.f7434G0;
                                                            } catch (Exception e) {
                                                                e = e;
                                                                z5 = z18;
                                                            }
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            z5 = z18;
                                                        }
                                                        if (weakReference != null) {
                                                            try {
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                z5 = z18;
                                                            }
                                                            if (weakReference.get() != null) {
                                                                C2239c c2239c7 = (C2239c) this.f7434G0.get();
                                                                C2239c c2239c8 = c2239c2;
                                                                try {
                                                                    m4553k = c2177c.m4553k(c2239c8);
                                                                    c2177c2 = this.f7446w0;
                                                                    z5 = z18;
                                                                    c2239c2 = c2239c8;
                                                                } catch (Exception e5) {
                                                                    e = e5;
                                                                    z5 = z18;
                                                                    c2239c2 = c2239c8;
                                                                }
                                                                try {
                                                                    c2177c2.m4548f(c2177c2.m4553k(c2239c7), m4553k, 0, 5);
                                                                    this.f7434G0 = null;
                                                                    weakReference2 = this.f7436I0;
                                                                    if (weakReference2 != null && weakReference2.get() != null) {
                                                                        C2239c c2239c9 = (C2239c) this.f7436I0.get();
                                                                        C2180f m4553k2 = c2177c.m4553k(this.f7371L);
                                                                        C2177c c2177c8 = this.f7446w0;
                                                                        c2177c8.m4548f(m4553k2, c2177c8.m4553k(c2239c9), 0, 5);
                                                                        this.f7436I0 = null;
                                                                    }
                                                                    weakReference3 = this.f7435H0;
                                                                    if (weakReference3 != null && weakReference3.get() != null) {
                                                                        C2239c c2239c10 = (C2239c) this.f7435H0.get();
                                                                        c2239c3 = c2239c;
                                                                        try {
                                                                            C2180f m4553k3 = c2177c.m4553k(c2239c3);
                                                                            C2177c c2177c9 = this.f7446w0;
                                                                            c2239c = c2239c3;
                                                                            c2177c9.m4548f(c2177c9.m4553k(c2239c10), m4553k3, 0, 5);
                                                                            this.f7435H0 = null;
                                                                        } catch (Exception e6) {
                                                                            e = e6;
                                                                            c2239c = c2239c3;
                                                                            z3 = true;
                                                                            e.printStackTrace();
                                                                            System.out.println("EXCEPTION : " + e);
                                                                            boolean[] zArr = AbstractC2246j.f7512a;
                                                                            if (z3) {
                                                                            }
                                                                            if (z17) {
                                                                            }
                                                                            max = Math.max(this.f7389b0, m4696q());
                                                                            if (max > m4696q()) {
                                                                            }
                                                                            max2 = Math.max(this.f7391c0, m4692k());
                                                                            if (max2 > m4692k()) {
                                                                            }
                                                                            if (!z8) {
                                                                            }
                                                                            z18 = z8;
                                                                            z9 = z6;
                                                                            i10 = 8;
                                                                            if (i52 <= i10) {
                                                                            }
                                                                            z3 = z9;
                                                                            i51 = i52;
                                                                        }
                                                                    }
                                                                    weakReference4 = this.f7437J0;
                                                                    if (weakReference4 == null && weakReference4.get() != null) {
                                                                        C2239c c2239c11 = (C2239c) this.f7437J0.get();
                                                                        C2180f m4553k4 = c2177c.m4553k(this.f7370K);
                                                                        try {
                                                                            c2177c3 = this.f7446w0;
                                                                        } catch (Exception e7) {
                                                                            e = e7;
                                                                            z3 = true;
                                                                            e.printStackTrace();
                                                                            System.out.println("EXCEPTION : " + e);
                                                                            boolean[] zArr2 = AbstractC2246j.f7512a;
                                                                            if (z3) {
                                                                            }
                                                                            if (z17) {
                                                                            }
                                                                            max = Math.max(this.f7389b0, m4696q());
                                                                            if (max > m4696q()) {
                                                                            }
                                                                            max2 = Math.max(this.f7391c0, m4692k());
                                                                            if (max2 > m4692k()) {
                                                                            }
                                                                            if (!z8) {
                                                                            }
                                                                            z18 = z8;
                                                                            z9 = z6;
                                                                            i10 = 8;
                                                                            if (i52 <= i10) {
                                                                            }
                                                                            z3 = z9;
                                                                            i51 = i52;
                                                                        }
                                                                        try {
                                                                            c2177c3.m4548f(m4553k4, c2177c3.m4553k(c2239c11), 0, 5);
                                                                            try {
                                                                                this.f7437J0 = null;
                                                                            } catch (Exception e8) {
                                                                                e = e8;
                                                                                z3 = true;
                                                                                e.printStackTrace();
                                                                                System.out.println("EXCEPTION : " + e);
                                                                                boolean[] zArr22 = AbstractC2246j.f7512a;
                                                                                if (z3) {
                                                                                }
                                                                                if (z17) {
                                                                                }
                                                                                max = Math.max(this.f7389b0, m4696q());
                                                                                if (max > m4696q()) {
                                                                                }
                                                                                max2 = Math.max(this.f7391c0, m4692k());
                                                                                if (max2 > m4692k()) {
                                                                                }
                                                                                if (!z8) {
                                                                                }
                                                                                z18 = z8;
                                                                                z9 = z6;
                                                                                i10 = 8;
                                                                                if (i52 <= i10) {
                                                                                }
                                                                                z3 = z9;
                                                                                i51 = i52;
                                                                            }
                                                                        } catch (Exception e9) {
                                                                            e = e9;
                                                                            z3 = true;
                                                                            e.printStackTrace();
                                                                            System.out.println("EXCEPTION : " + e);
                                                                            boolean[] zArr222 = AbstractC2246j.f7512a;
                                                                            if (z3) {
                                                                            }
                                                                            if (z17) {
                                                                            }
                                                                            max = Math.max(this.f7389b0, m4696q());
                                                                            if (max > m4696q()) {
                                                                            }
                                                                            max2 = Math.max(this.f7391c0, m4692k());
                                                                            if (max2 > m4692k()) {
                                                                            }
                                                                            if (!z8) {
                                                                            }
                                                                            z18 = z8;
                                                                            z9 = z6;
                                                                            i10 = 8;
                                                                            if (i52 <= i10) {
                                                                            }
                                                                            z3 = z9;
                                                                            i51 = i52;
                                                                        }
                                                                    }
                                                                    c2177c.m4557p();
                                                                    z3 = true;
                                                                } catch (Exception e10) {
                                                                    e = e10;
                                                                    z3 = true;
                                                                    e.printStackTrace();
                                                                    System.out.println("EXCEPTION : " + e);
                                                                    boolean[] zArr2222 = AbstractC2246j.f7512a;
                                                                    if (z3) {
                                                                    }
                                                                    if (z17) {
                                                                    }
                                                                    max = Math.max(this.f7389b0, m4696q());
                                                                    if (max > m4696q()) {
                                                                    }
                                                                    max2 = Math.max(this.f7391c0, m4692k());
                                                                    if (max2 > m4692k()) {
                                                                    }
                                                                    if (!z8) {
                                                                    }
                                                                    z18 = z8;
                                                                    z9 = z6;
                                                                    i10 = 8;
                                                                    if (i52 <= i10) {
                                                                    }
                                                                    z3 = z9;
                                                                    i51 = i52;
                                                                }
                                                                boolean[] zArr22222 = AbstractC2246j.f7512a;
                                                                if (z3) {
                                                                    zArr22222[2] = false;
                                                                    boolean m4711W2 = m4711W(64);
                                                                    mo4683Q(c2177c, m4711W2);
                                                                    int size6 = this.f7440q0.size();
                                                                    int i54 = 0;
                                                                    z6 = false;
                                                                    while (i54 < size6) {
                                                                        C2240d c2240d13 = (C2240d) this.f7440q0.get(i54);
                                                                        c2240d13.mo4683Q(c2177c, m4711W2);
                                                                        boolean z19 = m4711W2;
                                                                        int i55 = size6;
                                                                        if (c2240d13.f7400h != -1 || c2240d13.f7402i != -1) {
                                                                            z6 = true;
                                                                        }
                                                                        i54++;
                                                                        m4711W2 = z19;
                                                                        size6 = i55;
                                                                    }
                                                                } else {
                                                                    mo4683Q(c2177c, m4711W);
                                                                    for (int i56 = 0; i56 < i8; i56++) {
                                                                        ((C2240d) this.f7440q0.get(i56)).mo4683Q(c2177c, m4711W);
                                                                    }
                                                                    z6 = false;
                                                                }
                                                                if (z17 && i52 < 8 && zArr22222[2]) {
                                                                    int i57 = 0;
                                                                    int i58 = 0;
                                                                    for (i11 = 0; i11 < i8; i11++) {
                                                                        C2240d c2240d14 = (C2240d) this.f7440q0.get(i11);
                                                                        i57 = Math.max(i57, c2240d14.m4696q() + c2240d14.f7384Y);
                                                                        i58 = Math.max(i58, c2240d14.m4692k() + c2240d14.f7385Z);
                                                                    }
                                                                    max3 = Math.max(this.f7389b0, i57);
                                                                    max4 = Math.max(this.f7391c0, i58);
                                                                    if (i7 == 2 && m4696q() < max3) {
                                                                        m4681O(max3);
                                                                        objArr[0] = 2;
                                                                        z6 = true;
                                                                        z5 = true;
                                                                    }
                                                                    if (i4 == 2 && m4692k() < max4) {
                                                                        m4678L(max4);
                                                                        objArr[1] = 2;
                                                                        z6 = true;
                                                                        z5 = true;
                                                                    }
                                                                }
                                                                max = Math.max(this.f7389b0, m4696q());
                                                                if (max > m4696q()) {
                                                                    m4681O(max);
                                                                    r6 = 1;
                                                                    objArr[0] = 1;
                                                                    z6 = true;
                                                                    z7 = true;
                                                                } else {
                                                                    r6 = 1;
                                                                    z7 = z5;
                                                                }
                                                                max2 = Math.max(this.f7391c0, m4692k());
                                                                if (max2 > m4692k()) {
                                                                    m4678L(max2);
                                                                    objArr[r6] = r6;
                                                                    z8 = r6;
                                                                    z6 = z8;
                                                                } else {
                                                                    z8 = z7;
                                                                }
                                                                if (!z8) {
                                                                    if (objArr[0] == 2 && i6 > 0 && m4696q() > i6) {
                                                                        this.f7432E0 = r6;
                                                                        objArr[0] = r6;
                                                                        m4681O(i6);
                                                                        z8 = r6;
                                                                        z6 = z8;
                                                                    }
                                                                    if (objArr[r6] == 2 && i5 > 0 && m4692k() > i5) {
                                                                        this.f7433F0 = r6;
                                                                        objArr[r6] = r6;
                                                                        m4678L(i5);
                                                                        i10 = 8;
                                                                        z9 = true;
                                                                        z18 = true;
                                                                        if (i52 <= i10) {
                                                                            z9 = false;
                                                                        }
                                                                        z3 = z9;
                                                                        i51 = i52;
                                                                    }
                                                                }
                                                                z18 = z8;
                                                                z9 = z6;
                                                                i10 = 8;
                                                                if (i52 <= i10) {
                                                                }
                                                                z3 = z9;
                                                                i51 = i52;
                                                            }
                                                        }
                                                        z5 = z18;
                                                        weakReference2 = this.f7436I0;
                                                        if (weakReference2 != null) {
                                                            C2239c c2239c92 = (C2239c) this.f7436I0.get();
                                                            C2180f m4553k22 = c2177c.m4553k(this.f7371L);
                                                            C2177c c2177c82 = this.f7446w0;
                                                            c2177c82.m4548f(m4553k22, c2177c82.m4553k(c2239c92), 0, 5);
                                                            this.f7436I0 = null;
                                                        }
                                                        weakReference3 = this.f7435H0;
                                                        if (weakReference3 != null) {
                                                            C2239c c2239c102 = (C2239c) this.f7435H0.get();
                                                            c2239c3 = c2239c;
                                                            C2180f m4553k32 = c2177c.m4553k(c2239c3);
                                                            C2177c c2177c92 = this.f7446w0;
                                                            c2239c = c2239c3;
                                                            c2177c92.m4548f(c2177c92.m4553k(c2239c102), m4553k32, 0, 5);
                                                            this.f7435H0 = null;
                                                        }
                                                        weakReference4 = this.f7437J0;
                                                        if (weakReference4 == null) {
                                                        }
                                                        c2177c.m4557p();
                                                        z3 = true;
                                                        boolean[] zArr222222 = AbstractC2246j.f7512a;
                                                        if (z3) {
                                                        }
                                                        if (z17) {
                                                            int i572 = 0;
                                                            int i582 = 0;
                                                            while (i11 < i8) {
                                                            }
                                                            max3 = Math.max(this.f7389b0, i572);
                                                            max4 = Math.max(this.f7391c0, i582);
                                                            if (i7 == 2) {
                                                                m4681O(max3);
                                                                objArr[0] = 2;
                                                                z6 = true;
                                                                z5 = true;
                                                            }
                                                            if (i4 == 2) {
                                                                m4678L(max4);
                                                                objArr[1] = 2;
                                                                z6 = true;
                                                                z5 = true;
                                                            }
                                                        }
                                                        max = Math.max(this.f7389b0, m4696q());
                                                        if (max > m4696q()) {
                                                        }
                                                        max2 = Math.max(this.f7391c0, m4692k());
                                                        if (max2 > m4692k()) {
                                                        }
                                                        if (!z8) {
                                                        }
                                                        z18 = z8;
                                                        z9 = z6;
                                                        i10 = 8;
                                                        if (i52 <= i10) {
                                                        }
                                                        z3 = z9;
                                                        i51 = i52;
                                                    }
                                                    z4 = z18;
                                                    this.f7440q0 = arrayList10;
                                                    if (z4) {
                                                        objArr[0] = i7;
                                                        objArr[1] = i4;
                                                    }
                                                    mo4674F(c2177c.f7136l);
                                                }
                                                m4678L(i17);
                                                this.f7433F0 = true;
                                            } else {
                                                i17 = i;
                                            }
                                            i18 = i17;
                                            i5 = i18;
                                            i6 = i16;
                                            z2 = true;
                                            if (m4711W(64)) {
                                            }
                                            c2177c.getClass();
                                            c2177c.f7131g = false;
                                            if (this.f7431D0 == 0) {
                                            }
                                            c3 = 1;
                                            ArrayList arrayList102 = this.f7440q0;
                                            if (objArr[0] != 2) {
                                            }
                                            this.f7449z0 = 0;
                                            this.f7428A0 = 0;
                                            i8 = i3;
                                            while (i9 < i8) {
                                            }
                                            boolean m4711W3 = m4711W(64);
                                            boolean z182 = z2;
                                            int i512 = 0;
                                            z3 = true;
                                            while (z3) {
                                            }
                                            z4 = z182;
                                            this.f7440q0 = arrayList102;
                                            if (z4) {
                                            }
                                            mo4674F(c2177c.f7136l);
                                        }
                                        m4681O(i15);
                                        this.f7432E0 = true;
                                    } else {
                                        i15 = i12;
                                    }
                                    i16 = i15;
                                    i4 = i13;
                                    if (i4 != 2) {
                                    }
                                    i18 = i17;
                                    i5 = i18;
                                    i6 = i16;
                                    z2 = true;
                                    if (m4711W(64)) {
                                    }
                                    c2177c.getClass();
                                    c2177c.f7131g = false;
                                    if (this.f7431D0 == 0) {
                                    }
                                    c3 = 1;
                                    ArrayList arrayList1022 = this.f7440q0;
                                    if (objArr[0] != 2) {
                                    }
                                    this.f7449z0 = 0;
                                    this.f7428A0 = 0;
                                    i8 = i3;
                                    while (i9 < i8) {
                                    }
                                    boolean m4711W32 = m4711W(64);
                                    boolean z1822 = z2;
                                    int i5122 = 0;
                                    z3 = true;
                                    while (z3) {
                                    }
                                    z4 = z1822;
                                    this.f7440q0 = arrayList1022;
                                    if (z4) {
                                    }
                                    mo4674F(c2177c.f7136l);
                                }
                            }
                        }
                        c2284n2 = null;
                        if (c2284n == null) {
                        }
                        i7 = i14;
                        if (i7 == 2) {
                        }
                        i16 = i15;
                        i4 = i13;
                        if (i4 != 2) {
                        }
                        i18 = i17;
                        i5 = i18;
                        i6 = i16;
                        z2 = true;
                        if (m4711W(64)) {
                        }
                        c2177c.getClass();
                        c2177c.f7131g = false;
                        if (this.f7431D0 == 0) {
                        }
                        c3 = 1;
                        ArrayList arrayList10222 = this.f7440q0;
                        if (objArr[0] != 2) {
                        }
                        this.f7449z0 = 0;
                        this.f7428A0 = 0;
                        i8 = i3;
                        while (i9 < i8) {
                        }
                        boolean m4711W322 = m4711W(64);
                        boolean z18222 = z2;
                        int i51222 = 0;
                        z3 = true;
                        while (z3) {
                        }
                        z4 = z18222;
                        this.f7440q0 = arrayList10222;
                        if (z4) {
                        }
                        mo4674F(c2177c.f7136l);
                    }
                } else {
                    c2177c = c2177c6;
                    c4 = 1;
                }
                c2284n = null;
                if (objArr[c4] == 2) {
                }
                c2284n2 = null;
                if (c2284n == null) {
                }
                i7 = i14;
                if (i7 == 2) {
                }
                i16 = i15;
                i4 = i13;
                if (i4 != 2) {
                }
                i18 = i17;
                i5 = i18;
                i6 = i16;
                z2 = true;
                if (m4711W(64)) {
                }
                c2177c.getClass();
                c2177c.f7131g = false;
                if (this.f7431D0 == 0) {
                }
                c3 = 1;
                ArrayList arrayList102222 = this.f7440q0;
                if (objArr[0] != 2) {
                }
                this.f7449z0 = 0;
                this.f7428A0 = 0;
                i8 = i3;
                while (i9 < i8) {
                }
                boolean m4711W3222 = m4711W(64);
                boolean z182222 = z2;
                int i512222 = 0;
                z3 = true;
                while (z3) {
                }
                z4 = z182222;
                this.f7440q0 = arrayList102222;
                if (z4) {
                }
                mo4674F(c2177c.f7136l);
            }
            c2177c = c2177c6;
            i5 = i;
            i4 = i13;
            i6 = i12;
            i7 = i14;
        }
        z2 = false;
        if (m4711W(64)) {
        }
        c2177c.getClass();
        c2177c.f7131g = false;
        if (this.f7431D0 == 0) {
        }
        c3 = 1;
        ArrayList arrayList1022222 = this.f7440q0;
        if (objArr[0] != 2) {
        }
        this.f7449z0 = 0;
        this.f7428A0 = 0;
        i8 = i3;
        while (i9 < i8) {
        }
        boolean m4711W32222 = m4711W(64);
        boolean z1822222 = z2;
        int i5122222 = 0;
        z3 = true;
        while (z3) {
        }
        z4 = z1822222;
        this.f7440q0 = arrayList1022222;
        if (z4) {
        }
        mo4674F(c2177c.f7136l);
    }

    /* renamed from: W */
    public final boolean m4711W(int i) {
        return (this.f7431D0 & i) == i;
    }

    @Override // p176w.C2240d
    /* renamed from: n */
    public final void mo4695n(StringBuilder sb) {
        sb.append(this.f7404j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.f7380U);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.f7381V);
        sb.append("\n");
        Iterator it = this.f7440q0.iterator();
        while (it.hasNext()) {
            ((C2240d) it.next()).mo4695n(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
