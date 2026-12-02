package p176w;

import android.view.View;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Platform;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p010C1.AbstractC0087a;
import p026G1.C0247h;
import p164t.AbstractC2059a;
import p168u.AbstractC2179e;
import p168u.C2176b;
import p168u.C2177c;
import p168u.C2180f;
import p179x.C2273c;
import p179x.C2276f;
import p179x.C2281k;
import p179x.C2283m;

/* renamed from: w.d */
/* loaded from: classes.dex */
public class C2240d {

    /* renamed from: A */
    public int f7360A;

    /* renamed from: B */
    public float f7361B;

    /* renamed from: C */
    public final int[] f7362C;

    /* renamed from: D */
    public float f7363D;

    /* renamed from: E */
    public boolean f7364E;

    /* renamed from: F */
    public boolean f7365F;

    /* renamed from: G */
    public int f7366G;

    /* renamed from: H */
    public int f7367H;

    /* renamed from: I */
    public final C2239c f7368I;

    /* renamed from: J */
    public final C2239c f7369J;

    /* renamed from: K */
    public final C2239c f7370K;

    /* renamed from: L */
    public final C2239c f7371L;

    /* renamed from: M */
    public final C2239c f7372M;

    /* renamed from: N */
    public final C2239c f7373N;

    /* renamed from: O */
    public final C2239c f7374O;

    /* renamed from: P */
    public final C2239c f7375P;

    /* renamed from: Q */
    public final C2239c[] f7376Q;

    /* renamed from: R */
    public final ArrayList f7377R;

    /* renamed from: S */
    public final boolean[] f7378S;

    /* renamed from: T */
    public C2240d f7379T;

    /* renamed from: U */
    public int f7380U;

    /* renamed from: V */
    public int f7381V;

    /* renamed from: W */
    public float f7382W;

    /* renamed from: X */
    public int f7383X;

    /* renamed from: Y */
    public int f7384Y;

    /* renamed from: Z */
    public int f7385Z;

    /* renamed from: a0 */
    public int f7387a0;

    /* renamed from: b */
    public C2273c f7388b;

    /* renamed from: b0 */
    public int f7389b0;

    /* renamed from: c */
    public C2273c f7390c;

    /* renamed from: c0 */
    public int f7391c0;

    /* renamed from: d0 */
    public float f7393d0;

    /* renamed from: e0 */
    public float f7395e0;

    /* renamed from: f0 */
    public View f7397f0;

    /* renamed from: g0 */
    public int f7399g0;

    /* renamed from: h0 */
    public String f7401h0;

    /* renamed from: i0 */
    public int f7403i0;

    /* renamed from: j */
    public String f7404j;

    /* renamed from: j0 */
    public int f7405j0;

    /* renamed from: k */
    public boolean f7406k;

    /* renamed from: k0 */
    public final float[] f7407k0;

    /* renamed from: l */
    public boolean f7408l;

    /* renamed from: l0 */
    public final C2240d[] f7409l0;

    /* renamed from: m */
    public boolean f7410m;

    /* renamed from: m0 */
    public final C2240d[] f7411m0;

    /* renamed from: n */
    public boolean f7412n;

    /* renamed from: n0 */
    public int f7413n0;

    /* renamed from: o */
    public int f7414o;

    /* renamed from: o0 */
    public int f7415o0;

    /* renamed from: p */
    public int f7416p;

    /* renamed from: p0 */
    public final int[] f7417p0;

    /* renamed from: q */
    public int f7418q;

    /* renamed from: r */
    public int f7419r;

    /* renamed from: s */
    public int f7420s;

    /* renamed from: t */
    public final int[] f7421t;

    /* renamed from: u */
    public int f7422u;

    /* renamed from: v */
    public int f7423v;

    /* renamed from: w */
    public float f7424w;

    /* renamed from: x */
    public int f7425x;

    /* renamed from: y */
    public int f7426y;

    /* renamed from: z */
    public float f7427z;

    /* renamed from: a */
    public boolean f7386a = false;

    /* renamed from: d */
    public C2281k f7392d = null;

    /* renamed from: e */
    public C2283m f7394e = null;

    /* renamed from: f */
    public final boolean[] f7396f = {true, true};

    /* renamed from: g */
    public boolean f7398g = true;

    /* renamed from: h */
    public int f7400h = -1;

    /* renamed from: i */
    public int f7402i = -1;

    public C2240d() {
        new HashMap();
        this.f7406k = false;
        this.f7408l = false;
        this.f7410m = false;
        this.f7412n = false;
        this.f7414o = -1;
        this.f7416p = -1;
        this.f7418q = 0;
        this.f7419r = 0;
        this.f7420s = 0;
        this.f7421t = new int[2];
        this.f7422u = 0;
        this.f7423v = 0;
        this.f7424w = 1.0f;
        this.f7425x = 0;
        this.f7426y = 0;
        this.f7427z = 1.0f;
        this.f7360A = -1;
        this.f7361B = 1.0f;
        this.f7362C = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.f7363D = 0.0f;
        this.f7364E = false;
        this.f7365F = false;
        this.f7366G = 0;
        this.f7367H = 0;
        C2239c c2239c = new C2239c(this, 2);
        this.f7368I = c2239c;
        C2239c c2239c2 = new C2239c(this, 3);
        this.f7369J = c2239c2;
        C2239c c2239c3 = new C2239c(this, 4);
        this.f7370K = c2239c3;
        C2239c c2239c4 = new C2239c(this, 5);
        this.f7371L = c2239c4;
        C2239c c2239c5 = new C2239c(this, 6);
        this.f7372M = c2239c5;
        C2239c c2239c6 = new C2239c(this, 8);
        this.f7373N = c2239c6;
        C2239c c2239c7 = new C2239c(this, 9);
        this.f7374O = c2239c7;
        C2239c c2239c8 = new C2239c(this, 7);
        this.f7375P = c2239c8;
        this.f7376Q = new C2239c[]{c2239c, c2239c3, c2239c2, c2239c4, c2239c5, c2239c8};
        ArrayList arrayList = new ArrayList();
        this.f7377R = arrayList;
        this.f7378S = new boolean[2];
        this.f7417p0 = new int[]{1, 1};
        this.f7379T = null;
        this.f7380U = 0;
        this.f7381V = 0;
        this.f7382W = 0.0f;
        this.f7383X = -1;
        this.f7384Y = 0;
        this.f7385Z = 0;
        this.f7387a0 = 0;
        this.f7393d0 = 0.5f;
        this.f7395e0 = 0.5f;
        this.f7399g0 = 0;
        this.f7401h0 = null;
        this.f7403i0 = 0;
        this.f7405j0 = 0;
        this.f7407k0 = new float[]{-1.0f, -1.0f};
        this.f7409l0 = new C2240d[]{null, null};
        this.f7411m0 = new C2240d[]{null, null};
        this.f7413n0 = -1;
        this.f7415o0 = -1;
        arrayList.add(c2239c);
        arrayList.add(c2239c2);
        arrayList.add(c2239c3);
        arrayList.add(c2239c4);
        arrayList.add(c2239c6);
        arrayList.add(c2239c7);
        arrayList.add(c2239c8);
        arrayList.add(c2239c5);
    }

    /* renamed from: G */
    public static void m4667G(int i, int i3, String str, StringBuilder sb) {
        if (i == i3) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i);
        sb.append(",\n");
    }

    /* renamed from: H */
    public static void m4668H(StringBuilder sb, String str, float f3, float f4) {
        if (f3 == f4) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f3);
        sb.append(",\n");
    }

    /* renamed from: o */
    public static void m4669o(StringBuilder sb, String str, int i, int i3, int i4, int i5, int i6, float f3) {
        sb.append(str);
        sb.append(" :  {\n");
        m4667G(i, 0, "      size", sb);
        m4667G(i3, 0, "      min", sb);
        m4667G(i4, Integer.MAX_VALUE, "      max", sb);
        m4667G(i5, 0, "      matchMin", sb);
        m4667G(i6, 0, "      matchDef", sb);
        m4668H(sb, "      matchPercent", f3, 1.0f);
        sb.append("    },\n");
    }

    /* renamed from: p */
    public static void m4670p(StringBuilder sb, String str, C2239c c2239c) {
        if (c2239c.f7356f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(c2239c.f7356f);
        sb.append("'");
        if (c2239c.f7358h != Integer.MIN_VALUE || c2239c.f7357g != 0) {
            sb.append(",");
            sb.append(c2239c.f7357g);
            if (c2239c.f7358h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(c2239c.f7358h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    /* renamed from: A */
    public boolean mo4649A() {
        return this.f7406k || (this.f7368I.f7353c && this.f7370K.f7353c);
    }

    /* renamed from: B */
    public boolean mo4650B() {
        return this.f7408l || (this.f7369J.f7353c && this.f7371L.f7353c);
    }

    /* renamed from: C */
    public void mo4671C() {
        this.f7368I.m4664j();
        this.f7369J.m4664j();
        this.f7370K.m4664j();
        this.f7371L.m4664j();
        this.f7372M.m4664j();
        this.f7373N.m4664j();
        this.f7374O.m4664j();
        this.f7375P.m4664j();
        this.f7379T = null;
        this.f7363D = 0.0f;
        this.f7380U = 0;
        this.f7381V = 0;
        this.f7382W = 0.0f;
        this.f7383X = -1;
        this.f7384Y = 0;
        this.f7385Z = 0;
        this.f7387a0 = 0;
        this.f7389b0 = 0;
        this.f7391c0 = 0;
        this.f7393d0 = 0.5f;
        this.f7395e0 = 0.5f;
        int[] iArr = this.f7417p0;
        iArr[0] = 1;
        iArr[1] = 1;
        this.f7397f0 = null;
        this.f7399g0 = 0;
        this.f7403i0 = 0;
        this.f7405j0 = 0;
        float[] fArr = this.f7407k0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f7414o = -1;
        this.f7416p = -1;
        int[] iArr2 = this.f7362C;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.f7419r = 0;
        this.f7420s = 0;
        this.f7424w = 1.0f;
        this.f7427z = 1.0f;
        this.f7423v = Integer.MAX_VALUE;
        this.f7426y = Integer.MAX_VALUE;
        this.f7422u = 0;
        this.f7425x = 0;
        this.f7360A = -1;
        this.f7361B = 1.0f;
        boolean[] zArr = this.f7396f;
        zArr[0] = true;
        zArr[1] = true;
        this.f7365F = false;
        boolean[] zArr2 = this.f7378S;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f7398g = true;
        int[] iArr3 = this.f7421t;
        iArr3[0] = 0;
        iArr3[1] = 0;
        this.f7400h = -1;
        this.f7402i = -1;
    }

    /* renamed from: D */
    public final void m4672D() {
        C2240d c2240d = this.f7379T;
        if (c2240d != null && (c2240d instanceof C2241e)) {
            ((C2241e) c2240d).getClass();
        }
        ArrayList arrayList = this.f7377R;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((C2239c) arrayList.get(i)).m4664j();
        }
    }

    /* renamed from: E */
    public final void m4673E() {
        this.f7406k = false;
        this.f7408l = false;
        this.f7410m = false;
        this.f7412n = false;
        ArrayList arrayList = this.f7377R;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C2239c c2239c = (C2239c) arrayList.get(i);
            c2239c.f7353c = false;
            c2239c.f7352b = 0;
        }
    }

    /* renamed from: F */
    public void mo4674F(C0247h c0247h) {
        this.f7368I.m4665k();
        this.f7369J.m4665k();
        this.f7370K.m4665k();
        this.f7371L.m4665k();
        this.f7372M.m4665k();
        this.f7375P.m4665k();
        this.f7373N.m4665k();
        this.f7374O.m4665k();
    }

    /* renamed from: I */
    public final void m4675I(int i) {
        this.f7387a0 = i;
        this.f7364E = i > 0;
    }

    /* renamed from: J */
    public final void m4676J(int i, int i3) {
        if (this.f7406k) {
            return;
        }
        this.f7368I.m4666l(i);
        this.f7370K.m4666l(i3);
        this.f7384Y = i;
        this.f7380U = i3 - i;
        this.f7406k = true;
    }

    /* renamed from: K */
    public final void m4677K(int i, int i3) {
        if (this.f7408l) {
            return;
        }
        this.f7369J.m4666l(i);
        this.f7371L.m4666l(i3);
        this.f7385Z = i;
        this.f7381V = i3 - i;
        if (this.f7364E) {
            this.f7372M.m4666l(i + this.f7387a0);
        }
        this.f7408l = true;
    }

    /* renamed from: L */
    public final void m4678L(int i) {
        this.f7381V = i;
        int i3 = this.f7391c0;
        if (i < i3) {
            this.f7381V = i3;
        }
    }

    /* renamed from: M */
    public final void m4679M(int i) {
        this.f7417p0[0] = i;
    }

    /* renamed from: N */
    public final void m4680N(int i) {
        this.f7417p0[1] = i;
    }

    /* renamed from: O */
    public final void m4681O(int i) {
        this.f7380U = i;
        int i3 = this.f7389b0;
        if (i < i3) {
            this.f7380U = i3;
        }
    }

    /* renamed from: P */
    public void mo4682P(boolean z2, boolean z3) {
        int i;
        int i3;
        C2281k c2281k = this.f7392d;
        boolean z4 = z2 & c2281k.f7640g;
        C2283m c2283m = this.f7394e;
        boolean z5 = z3 & c2283m.f7640g;
        int i4 = c2281k.f7641h.f7615g;
        int i5 = c2283m.f7641h.f7615g;
        int i6 = c2281k.f7642i.f7615g;
        int i7 = c2283m.f7642i.f7615g;
        int i8 = i7 - i5;
        if (i6 - i4 < 0 || i8 < 0 || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE || i7 == Integer.MIN_VALUE || i7 == Integer.MAX_VALUE) {
            i6 = 0;
            i7 = 0;
            i4 = 0;
            i5 = 0;
        }
        int i9 = i6 - i4;
        int i10 = i7 - i5;
        if (z4) {
            this.f7384Y = i4;
        }
        if (z5) {
            this.f7385Z = i5;
        }
        if (this.f7399g0 == 8) {
            this.f7380U = 0;
            this.f7381V = 0;
            return;
        }
        int[] iArr = this.f7417p0;
        if (z4) {
            if (iArr[0] == 1 && i9 < (i3 = this.f7380U)) {
                i9 = i3;
            }
            this.f7380U = i9;
            int i11 = this.f7389b0;
            if (i9 < i11) {
                this.f7380U = i11;
            }
        }
        if (z5) {
            if (iArr[1] == 1 && i10 < (i = this.f7381V)) {
                i10 = i;
            }
            this.f7381V = i10;
            int i12 = this.f7391c0;
            if (i10 < i12) {
                this.f7381V = i12;
            }
        }
    }

    /* renamed from: Q */
    public void mo4683Q(C2177c c2177c, boolean z2) {
        int i;
        int i3;
        C2283m c2283m;
        C2281k c2281k;
        C2239c c2239c = this.f7368I;
        c2177c.getClass();
        int m4542n = C2177c.m4542n(c2239c);
        int m4542n2 = C2177c.m4542n(this.f7369J);
        int m4542n3 = C2177c.m4542n(this.f7370K);
        int m4542n4 = C2177c.m4542n(this.f7371L);
        if (z2 && (c2281k = this.f7392d) != null) {
            C2276f c2276f = c2281k.f7641h;
            if (c2276f.f7618j) {
                C2276f c2276f2 = c2281k.f7642i;
                if (c2276f2.f7618j) {
                    m4542n = c2276f.f7615g;
                    m4542n3 = c2276f2.f7615g;
                }
            }
        }
        if (z2 && (c2283m = this.f7394e) != null) {
            C2276f c2276f3 = c2283m.f7641h;
            if (c2276f3.f7618j) {
                C2276f c2276f4 = c2283m.f7642i;
                if (c2276f4.f7618j) {
                    m4542n2 = c2276f3.f7615g;
                    m4542n4 = c2276f4.f7615g;
                }
            }
        }
        int i4 = m4542n4 - m4542n2;
        if (m4542n3 - m4542n < 0 || i4 < 0 || m4542n == Integer.MIN_VALUE || m4542n == Integer.MAX_VALUE || m4542n2 == Integer.MIN_VALUE || m4542n2 == Integer.MAX_VALUE || m4542n3 == Integer.MIN_VALUE || m4542n3 == Integer.MAX_VALUE || m4542n4 == Integer.MIN_VALUE || m4542n4 == Integer.MAX_VALUE) {
            m4542n = 0;
            m4542n2 = 0;
            m4542n3 = 0;
            m4542n4 = 0;
        }
        int i5 = m4542n3 - m4542n;
        int i6 = m4542n4 - m4542n2;
        this.f7384Y = m4542n;
        this.f7385Z = m4542n2;
        if (this.f7399g0 == 8) {
            this.f7380U = 0;
            this.f7381V = 0;
            return;
        }
        int[] iArr = this.f7417p0;
        int i7 = iArr[0];
        if (i7 == 1 && i5 < (i3 = this.f7380U)) {
            i5 = i3;
        }
        if (iArr[1] == 1 && i6 < (i = this.f7381V)) {
            i6 = i;
        }
        this.f7380U = i5;
        this.f7381V = i6;
        int i8 = this.f7391c0;
        if (i6 < i8) {
            this.f7381V = i8;
        }
        int i9 = this.f7389b0;
        if (i5 < i9) {
            this.f7380U = i9;
        }
        int i10 = this.f7423v;
        if (i10 > 0 && i7 == 3) {
            this.f7380U = Math.min(this.f7380U, i10);
        }
        int i11 = this.f7426y;
        if (i11 > 0 && iArr[1] == 3) {
            this.f7381V = Math.min(this.f7381V, i11);
        }
        int i12 = this.f7380U;
        if (i5 != i12) {
            this.f7400h = i12;
        }
        int i13 = this.f7381V;
        if (i6 != i13) {
            this.f7402i = i13;
        }
    }

    /* renamed from: a */
    public final void m4684a(C2241e c2241e, C2177c c2177c, HashSet hashSet, int i, boolean z2) {
        if (z2) {
            if (!hashSet.contains(this)) {
                return;
            }
            AbstractC2246j.m4726b(c2241e, c2177c, this);
            hashSet.remove(this);
            mo4653b(c2177c, c2241e.m4711W(64));
        }
        if (i == 0) {
            HashSet hashSet2 = this.f7368I.f7351a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((C2239c) it.next()).f7354d.m4684a(c2241e, c2177c, hashSet, i, true);
                }
            }
            HashSet hashSet3 = this.f7370K.f7351a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((C2239c) it2.next()).f7354d.m4684a(c2241e, c2177c, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.f7369J.f7351a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((C2239c) it3.next()).f7354d.m4684a(c2241e, c2177c, hashSet, i, true);
            }
        }
        HashSet hashSet5 = this.f7371L.f7351a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((C2239c) it4.next()).f7354d.m4684a(c2241e, c2177c, hashSet, i, true);
            }
        }
        HashSet hashSet6 = this.f7372M.f7351a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((C2239c) it5.next()).f7354d.m4684a(c2241e, c2177c, hashSet, i, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x020e  */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo4653b(C2177c c2177c, boolean z2) {
        boolean z3;
        boolean z4;
        int i;
        boolean[] zArr;
        boolean z5;
        C2240d c2240d;
        C2240d c2240d2;
        C2239c c2239c;
        boolean[] zArr2;
        boolean z6;
        boolean z7;
        int i3;
        int i4;
        int i5;
        int i6;
        float f3;
        int[] iArr;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z8;
        int i11;
        boolean z9;
        char c3;
        boolean z10;
        boolean z11;
        int i12;
        C2239c c2239c2;
        boolean z12;
        boolean z13;
        int i13;
        int[] iArr2;
        C2239c c2239c3;
        C2239c c2239c4;
        C2239c c2239c5;
        C2180f c2180f;
        C2180f c2180f2;
        C2180f c2180f3;
        C2180f c2180f4;
        C2180f c2180f5;
        int[] iArr3;
        int i14;
        int i15;
        int i16;
        C2240d c2240d3;
        C2177c c2177c2;
        C2180f c2180f6;
        C2180f c2180f7;
        C2180f c2180f8;
        int i17;
        C2180f c2180f9;
        C2180f c2180f10;
        C2177c c2177c3;
        boolean z14;
        C2281k c2281k;
        C2276f c2276f;
        int i18;
        boolean m4703x;
        boolean m4704y;
        boolean z15;
        C2281k c2281k2;
        C2283m c2283m;
        boolean z16;
        boolean z17;
        ?? r10;
        C2239c c2239c6 = this.f7368I;
        C2180f m4553k = c2177c.m4553k(c2239c6);
        C2239c c2239c7 = this.f7370K;
        C2180f m4553k2 = c2177c.m4553k(c2239c7);
        C2239c c2239c8 = this.f7369J;
        C2180f m4553k3 = c2177c.m4553k(c2239c8);
        C2239c c2239c9 = this.f7371L;
        C2180f m4553k4 = c2177c.m4553k(c2239c9);
        C2239c c2239c10 = this.f7372M;
        C2180f m4553k5 = c2177c.m4553k(c2239c10);
        C2240d c2240d4 = this.f7379T;
        if (c2240d4 != null) {
            int[] iArr4 = c2240d4.f7417p0;
            if (iArr4[0] == 2) {
                r10 = 1;
                z17 = true;
            } else {
                z17 = false;
                r10 = 1;
            }
            boolean z18 = iArr4[r10] == 2 ? r10 : false;
            int i19 = this.f7418q;
            if (i19 == r10) {
                z4 = z17;
                z3 = false;
            } else if (i19 == 2) {
                z3 = z18;
                z4 = false;
            } else if (i19 != 3) {
                z3 = z18;
                z4 = z17;
            }
            i = this.f7399g0;
            zArr = this.f7378S;
            if (i == 8) {
                ArrayList arrayList = this.f7377R;
                int size = arrayList.size();
                int i20 = 0;
                while (true) {
                    if (i20 < size) {
                        ArrayList arrayList2 = arrayList;
                        HashSet hashSet = ((C2239c) arrayList.get(i20)).f7351a;
                        if (hashSet != null && hashSet.size() > 0) {
                            break;
                        }
                        i20++;
                        arrayList = arrayList2;
                    } else if (!zArr[0] && !zArr[1]) {
                        return;
                    }
                }
            }
            z5 = this.f7406k;
            if (!z5 || this.f7408l) {
                if (z5) {
                    c2177c.m4546d(m4553k, this.f7384Y);
                    c2177c.m4546d(m4553k2, this.f7384Y + this.f7380U);
                    if (z4 && (c2240d2 = this.f7379T) != null) {
                        C2241e c2241e = (C2241e) c2240d2;
                        WeakReference weakReference = c2241e.f7435H0;
                        if (weakReference == null || weakReference.get() == null || c2239c6.m4658d() > ((C2239c) c2241e.f7435H0.get()).m4658d()) {
                            c2241e.f7435H0 = new WeakReference(c2239c6);
                        }
                        WeakReference weakReference2 = c2241e.f7437J0;
                        if (weakReference2 == null || weakReference2.get() == null || c2239c7.m4658d() > ((C2239c) c2241e.f7437J0.get()).m4658d()) {
                            c2241e.f7437J0 = new WeakReference(c2239c7);
                        }
                    }
                }
                if (this.f7408l) {
                    c2177c.m4546d(m4553k3, this.f7385Z);
                    c2177c.m4546d(m4553k4, this.f7385Z + this.f7381V);
                    HashSet hashSet2 = c2239c10.f7351a;
                    if (hashSet2 != null && hashSet2.size() > 0) {
                        c2177c.m4546d(m4553k5, this.f7385Z + this.f7387a0);
                    }
                    if (z3 && (c2240d = this.f7379T) != null) {
                        C2241e c2241e2 = (C2241e) c2240d;
                        WeakReference weakReference3 = c2241e2.f7434G0;
                        if (weakReference3 == null || weakReference3.get() == null || c2239c8.m4658d() > ((C2239c) c2241e2.f7434G0.get()).m4658d()) {
                            c2241e2.f7434G0 = new WeakReference(c2239c8);
                        }
                        WeakReference weakReference4 = c2241e2.f7436I0;
                        if (weakReference4 == null || weakReference4.get() == null || c2239c9.m4658d() > ((C2239c) c2241e2.f7436I0.get()).m4658d()) {
                            c2241e2.f7436I0 = new WeakReference(c2239c9);
                        }
                    }
                }
                if (this.f7406k && this.f7408l) {
                    this.f7406k = false;
                    this.f7408l = false;
                    return;
                }
            }
            boolean[] zArr3 = this.f7396f;
            if (z2 || (c2281k2 = this.f7392d) == null || (c2283m = this.f7394e) == null) {
                c2239c = c2239c10;
                zArr2 = zArr;
            } else {
                zArr2 = zArr;
                C2276f c2276f2 = c2281k2.f7641h;
                c2239c = c2239c10;
                if (c2276f2.f7618j && c2281k2.f7642i.f7618j && c2283m.f7641h.f7618j && c2283m.f7642i.f7618j) {
                    c2177c.m4546d(m4553k, c2276f2.f7615g);
                    c2177c.m4546d(m4553k2, this.f7392d.f7642i.f7615g);
                    c2177c.m4546d(m4553k3, this.f7394e.f7641h.f7615g);
                    c2177c.m4546d(m4553k4, this.f7394e.f7642i.f7615g);
                    c2177c.m4546d(m4553k5, this.f7394e.f7626k.f7615g);
                    if (this.f7379T != null) {
                        if (z4 && zArr3[0] && !m4703x()) {
                            c2177c.m4548f(c2177c.m4553k(this.f7379T.f7370K), m4553k2, 0, 8);
                        }
                        if (z3 && zArr3[1] && !m4704y()) {
                            z16 = false;
                            c2177c.m4548f(c2177c.m4553k(this.f7379T.f7371L), m4553k4, 0, 8);
                            this.f7406k = z16;
                            this.f7408l = z16;
                            return;
                        }
                    }
                    z16 = false;
                    this.f7406k = z16;
                    this.f7408l = z16;
                    return;
                }
            }
            if (this.f7379T == null) {
                if (m4702w(0)) {
                    ((C2241e) this.f7379T).m4707R(this, 0);
                    m4703x = true;
                } else {
                    m4703x = m4703x();
                }
                if (m4702w(1)) {
                    ((C2241e) this.f7379T).m4707R(this, 1);
                    m4704y = true;
                } else {
                    m4704y = m4704y();
                }
                if (!m4703x && z4 && this.f7399g0 != 8 && c2239c6.f7356f == null && c2239c7.f7356f == null) {
                    z15 = m4703x;
                    c2177c.m4548f(c2177c.m4553k(this.f7379T.f7370K), m4553k2, 0, 1);
                } else {
                    z15 = m4703x;
                }
                if (!m4704y && z3 && this.f7399g0 != 8 && c2239c8.f7356f == null && c2239c9.f7356f == null && c2239c == null) {
                    c2177c.m4548f(c2177c.m4553k(this.f7379T.f7371L), m4553k4, 0, 1);
                }
                z6 = m4704y;
                z7 = z15;
            } else {
                z6 = false;
                z7 = false;
            }
            i3 = this.f7380U;
            i4 = this.f7389b0;
            if (i3 >= i4) {
                i4 = i3;
            }
            i5 = this.f7381V;
            i6 = this.f7391c0;
            if (i5 >= i6) {
                i6 = i5;
            }
            int[] iArr5 = this.f7417p0;
            int i21 = iArr5[0];
            int i22 = i4;
            boolean z19 = i21 == 3;
            int i23 = iArr5[1];
            int i24 = i6;
            boolean z20 = i23 == 3;
            int i25 = this.f7383X;
            this.f7360A = i25;
            f3 = this.f7382W;
            this.f7361B = f3;
            int i26 = this.f7419r;
            int i27 = this.f7420s;
            if (f3 <= 0.0f) {
                iArr = iArr5;
                if (this.f7399g0 != 8) {
                    if (i21 == 3 && i26 == 0) {
                        i26 = 3;
                    }
                    if (i23 == 3 && i27 == 0) {
                        i27 = 3;
                    }
                    if (i21 == 3 && i23 == 3 && i26 == 3 && i27 == 3) {
                        if (i25 == -1) {
                            if (z19 && !z20) {
                                this.f7360A = 0;
                            } else if (!z19 && z20) {
                                this.f7360A = 1;
                                if (i25 == -1) {
                                    this.f7361B = 1.0f / f3;
                                }
                            }
                        }
                        if (this.f7360A == 0 && (!c2239c8.m4662h() || !c2239c9.m4662h())) {
                            this.f7360A = 1;
                        } else if (this.f7360A == 1 && (!c2239c6.m4662h() || !c2239c7.m4662h())) {
                            this.f7360A = 0;
                        }
                        if (this.f7360A == -1 && (!c2239c8.m4662h() || !c2239c9.m4662h() || !c2239c6.m4662h() || !c2239c7.m4662h())) {
                            if (c2239c8.m4662h() && c2239c9.m4662h()) {
                                this.f7360A = 0;
                            } else if (c2239c6.m4662h() && c2239c7.m4662h()) {
                                this.f7361B = 1.0f / this.f7361B;
                                this.f7360A = 1;
                            }
                        }
                        if (this.f7360A == -1) {
                            int i28 = this.f7422u;
                            if (i28 > 0 && this.f7425x == 0) {
                                this.f7360A = 0;
                            } else if (i28 == 0 && this.f7425x > 0) {
                                this.f7361B = 1.0f / this.f7361B;
                                this.f7360A = 1;
                            }
                        }
                    } else {
                        if (i21 == 3 && i26 == 3) {
                            this.f7360A = 0;
                            i9 = (int) (f3 * i5);
                            if (i23 != 3) {
                                i8 = i27;
                                i10 = i24;
                                z8 = false;
                                i7 = 4;
                                int[] iArr6 = this.f7421t;
                                iArr6[0] = i7;
                                iArr6[1] = i8;
                                if (z8) {
                                }
                                z9 = false;
                                if (z8) {
                                }
                                c3 = 0;
                                z10 = false;
                                if (iArr[c3] != 2) {
                                }
                                if (!z11) {
                                }
                                c2239c2 = this.f7375P;
                                z12 = !c2239c2.m4662h();
                                z13 = zArr2[0];
                                boolean z21 = zArr2[1];
                                i13 = this.f7414o;
                                iArr2 = this.f7362C;
                                if (i13 != 2) {
                                }
                                c2239c3 = c2239c9;
                                c2239c4 = c2239c2;
                                c2239c5 = c2239c;
                                c2180f = m4553k3;
                                c2180f2 = m4553k5;
                                c2180f3 = m4553k4;
                                c2180f4 = m4553k2;
                                c2180f5 = m4553k;
                                iArr3 = iArr2;
                                if (z2) {
                                }
                                i17 = i16;
                                if ((c2240d3.f7416p != 2 ? i15 : i17) != 0) {
                                }
                                c2180f9 = c2180f7;
                                c2180f10 = c2180f8;
                                if (z8) {
                                }
                                if (c2239c4.m4662h()) {
                                }
                                this.f7406k = false;
                                this.f7408l = false;
                            }
                            i7 = i26;
                            i8 = i27;
                            i10 = i24;
                            z8 = true;
                            int[] iArr62 = this.f7421t;
                            iArr62[0] = i7;
                            iArr62[1] = i8;
                            if (z8) {
                            }
                            z9 = false;
                            if (z8) {
                            }
                            c3 = 0;
                            z10 = false;
                            if (iArr[c3] != 2) {
                            }
                            if (!z11) {
                            }
                            c2239c2 = this.f7375P;
                            z12 = !c2239c2.m4662h();
                            z13 = zArr2[0];
                            boolean z212 = zArr2[1];
                            i13 = this.f7414o;
                            iArr2 = this.f7362C;
                            if (i13 != 2) {
                            }
                            c2239c3 = c2239c9;
                            c2239c4 = c2239c2;
                            c2239c5 = c2239c;
                            c2180f = m4553k3;
                            c2180f2 = m4553k5;
                            c2180f3 = m4553k4;
                            c2180f4 = m4553k2;
                            c2180f5 = m4553k;
                            iArr3 = iArr2;
                            if (z2) {
                            }
                            i17 = i16;
                            if ((c2240d3.f7416p != 2 ? i15 : i17) != 0) {
                            }
                            c2180f9 = c2180f7;
                            c2180f10 = c2180f8;
                            if (z8) {
                            }
                            if (c2239c4.m4662h()) {
                            }
                            this.f7406k = false;
                            this.f7408l = false;
                        }
                        if (i23 == 3 && i27 == 3) {
                            this.f7360A = 1;
                            if (i25 == -1) {
                                this.f7361B = 1.0f / f3;
                            }
                            i10 = (int) (this.f7361B * i3);
                            i7 = i26;
                            if (i21 == 3) {
                                i8 = i27;
                                i9 = i22;
                                z8 = true;
                                int[] iArr622 = this.f7421t;
                                iArr622[0] = i7;
                                iArr622[1] = i8;
                                if (z8) {
                                }
                                z9 = false;
                                if (z8) {
                                }
                                c3 = 0;
                                z10 = false;
                                if (iArr[c3] != 2) {
                                }
                                if (!z11) {
                                }
                                c2239c2 = this.f7375P;
                                z12 = !c2239c2.m4662h();
                                z13 = zArr2[0];
                                boolean z2122 = zArr2[1];
                                i13 = this.f7414o;
                                iArr2 = this.f7362C;
                                if (i13 != 2) {
                                }
                                c2239c3 = c2239c9;
                                c2239c4 = c2239c2;
                                c2239c5 = c2239c;
                                c2180f = m4553k3;
                                c2180f2 = m4553k5;
                                c2180f3 = m4553k4;
                                c2180f4 = m4553k2;
                                c2180f5 = m4553k;
                                iArr3 = iArr2;
                                if (z2) {
                                }
                                i17 = i16;
                                if ((c2240d3.f7416p != 2 ? i15 : i17) != 0) {
                                }
                                c2180f9 = c2180f7;
                                c2180f10 = c2180f8;
                                if (z8) {
                                }
                                if (c2239c4.m4662h()) {
                                }
                                this.f7406k = false;
                                this.f7408l = false;
                            }
                            i9 = i22;
                            z8 = false;
                            i8 = 4;
                            int[] iArr6222 = this.f7421t;
                            iArr6222[0] = i7;
                            iArr6222[1] = i8;
                            if (z8) {
                                int i29 = this.f7360A;
                                i11 = -1;
                                if (i29 == 0 || i29 == -1) {
                                    z9 = true;
                                    if (z8 || !((i18 = this.f7360A) == 1 || i18 == i11)) {
                                        c3 = 0;
                                        z10 = false;
                                    } else {
                                        c3 = 0;
                                        z10 = true;
                                    }
                                    z11 = iArr[c3] != 2 && (this instanceof C2241e);
                                    i12 = !z11 ? 0 : i9;
                                    c2239c2 = this.f7375P;
                                    z12 = !c2239c2.m4662h();
                                    z13 = zArr2[0];
                                    boolean z21222 = zArr2[1];
                                    i13 = this.f7414o;
                                    iArr2 = this.f7362C;
                                    if (i13 != 2 && !this.f7406k) {
                                        if (z2 && (c2281k = this.f7392d) != null) {
                                            c2276f = c2281k.f7641h;
                                            if (c2276f.f7618j && c2281k.f7642i.f7618j) {
                                                if (!z2) {
                                                    c2177c.m4546d(m4553k, c2276f.f7615g);
                                                    c2177c.m4546d(m4553k2, this.f7392d.f7642i.f7615g);
                                                    if (this.f7379T != null && z4 && zArr3[0] && !m4703x()) {
                                                        c2177c.m4548f(c2177c.m4553k(this.f7379T.f7370K), m4553k2, 0, 8);
                                                    }
                                                    c2180f4 = m4553k2;
                                                    c2180f5 = m4553k;
                                                    c2239c3 = c2239c9;
                                                    c2239c4 = c2239c2;
                                                    c2239c5 = c2239c;
                                                    c2180f = m4553k3;
                                                    c2180f2 = m4553k5;
                                                    c2180f3 = m4553k4;
                                                    iArr3 = iArr2;
                                                    if (z2) {
                                                        c2240d3 = this;
                                                        C2283m c2283m2 = c2240d3.f7394e;
                                                        if (c2283m2 != null) {
                                                            C2276f c2276f3 = c2283m2.f7641h;
                                                            if (c2276f3.f7618j && c2283m2.f7642i.f7618j) {
                                                                c2177c2 = c2177c;
                                                                c2180f8 = c2180f;
                                                                c2177c2.m4546d(c2180f8, c2276f3.f7615g);
                                                                c2180f7 = c2180f3;
                                                                c2177c2.m4546d(c2180f7, c2240d3.f7394e.f7642i.f7615g);
                                                                c2180f6 = c2180f2;
                                                                c2177c2.m4546d(c2180f6, c2240d3.f7394e.f7626k.f7615g);
                                                                C2240d c2240d5 = c2240d3.f7379T;
                                                                if (c2240d5 == null || z6 || !z3) {
                                                                    i14 = 8;
                                                                    i15 = 0;
                                                                    i16 = 1;
                                                                } else {
                                                                    i16 = 1;
                                                                    if (zArr3[1]) {
                                                                        i14 = 8;
                                                                        i15 = 0;
                                                                        c2177c2.m4548f(c2177c2.m4553k(c2240d5.f7371L), c2180f7, 0, 8);
                                                                    } else {
                                                                        i14 = 8;
                                                                        i15 = 0;
                                                                    }
                                                                }
                                                                i17 = i15;
                                                                if ((c2240d3.f7416p != 2 ? i15 : i17) != 0 || c2240d3.f7408l) {
                                                                    c2180f9 = c2180f7;
                                                                    c2180f10 = c2180f8;
                                                                } else {
                                                                    boolean z22 = (iArr[i16] == 2 && (c2240d3 instanceof C2241e)) ? i16 : i15;
                                                                    if (z22) {
                                                                        i10 = i15;
                                                                    }
                                                                    C2240d c2240d6 = c2240d3.f7379T;
                                                                    C2180f m4553k6 = c2240d6 != null ? c2177c2.m4553k(c2240d6.f7371L) : null;
                                                                    C2240d c2240d7 = c2240d3.f7379T;
                                                                    C2180f m4553k7 = c2240d7 != null ? c2177c2.m4553k(c2240d7.f7369J) : null;
                                                                    int i30 = c2240d3.f7387a0;
                                                                    if (i30 > 0 || c2240d3.f7399g0 == i14) {
                                                                        C2239c c2239c11 = c2239c5;
                                                                        if (c2239c11.f7356f != null) {
                                                                            c2177c2.m4547e(c2180f6, c2180f8, i30, i14);
                                                                            c2177c2.m4547e(c2180f6, c2177c2.m4553k(c2239c11.f7356f), c2239c11.m4659e(), i14);
                                                                            if (z3) {
                                                                                c2177c2.m4548f(m4553k6, c2177c2.m4553k(c2239c3), i15, 5);
                                                                            }
                                                                            z14 = i15;
                                                                            c2180f9 = c2180f7;
                                                                            c2180f10 = c2180f8;
                                                                            m4685d(c2177c, false, z3, z4, zArr3[i16], m4553k7, m4553k6, iArr[i16], z22, c2240d3.f7369J, c2240d3.f7371L, c2240d3.f7385Z, i10, c2240d3.f7391c0, iArr3[i16], c2240d3.f7395e0, z10, iArr[i15] != 3 ? i16 : i15, z6, z7, z21222, i8, i7, c2240d3.f7425x, c2240d3.f7426y, c2240d3.f7427z, z14);
                                                                        } else if (c2240d3.f7399g0 == i14) {
                                                                            c2177c2.m4547e(c2180f6, c2180f8, c2239c11.m4659e(), i14);
                                                                        } else {
                                                                            c2177c2.m4547e(c2180f6, c2180f8, i30, i14);
                                                                        }
                                                                    }
                                                                    z14 = z12;
                                                                    c2180f9 = c2180f7;
                                                                    c2180f10 = c2180f8;
                                                                    m4685d(c2177c, false, z3, z4, zArr3[i16], m4553k7, m4553k6, iArr[i16], z22, c2240d3.f7369J, c2240d3.f7371L, c2240d3.f7385Z, i10, c2240d3.f7391c0, iArr3[i16], c2240d3.f7395e0, z10, iArr[i15] != 3 ? i16 : i15, z6, z7, z21222, i8, i7, c2240d3.f7425x, c2240d3.f7426y, c2240d3.f7427z, z14);
                                                                }
                                                                if (z8) {
                                                                    c2177c3 = c2177c;
                                                                } else if (this.f7360A == 1) {
                                                                    float f4 = this.f7361B;
                                                                    C2176b m4554l = c2177c.m4554l();
                                                                    m4554l.f7121d.m4531g(c2180f9, -1.0f);
                                                                    m4554l.f7121d.m4531g(c2180f10, 1.0f);
                                                                    m4554l.f7121d.m4531g(c2180f4, f4);
                                                                    m4554l.f7121d.m4531g(c2180f5, -f4);
                                                                    c2177c3 = c2177c;
                                                                    c2177c3.m4545c(m4554l);
                                                                } else {
                                                                    c2177c3 = c2177c;
                                                                    float f5 = this.f7361B;
                                                                    C2176b m4554l2 = c2177c.m4554l();
                                                                    m4554l2.f7121d.m4531g(c2180f4, -1.0f);
                                                                    m4554l2.f7121d.m4531g(c2180f5, 1.0f);
                                                                    m4554l2.f7121d.m4531g(c2180f9, f5);
                                                                    m4554l2.f7121d.m4531g(c2180f10, -f5);
                                                                    c2177c3.m4545c(m4554l2);
                                                                }
                                                                if (c2239c4.m4662h()) {
                                                                    C2239c c2239c12 = c2239c4;
                                                                    C2240d c2240d8 = c2239c12.f7356f.f7354d;
                                                                    float radians = (float) Math.toRadians(this.f7363D + 90.0f);
                                                                    int m4659e = c2239c12.m4659e();
                                                                    C2180f m4553k8 = c2177c3.m4553k(mo4690i(2));
                                                                    C2180f m4553k9 = c2177c3.m4553k(mo4690i(3));
                                                                    C2180f m4553k10 = c2177c3.m4553k(mo4690i(4));
                                                                    C2180f m4553k11 = c2177c3.m4553k(mo4690i(5));
                                                                    C2180f m4553k12 = c2177c3.m4553k(c2240d8.mo4690i(2));
                                                                    C2180f m4553k13 = c2177c3.m4553k(c2240d8.mo4690i(3));
                                                                    C2180f m4553k14 = c2177c3.m4553k(c2240d8.mo4690i(4));
                                                                    C2180f m4553k15 = c2177c3.m4553k(c2240d8.mo4690i(5));
                                                                    C2176b m4554l3 = c2177c.m4554l();
                                                                    double d3 = radians;
                                                                    double d4 = m4659e;
                                                                    float sin = (float) (Math.sin(d3) * d4);
                                                                    m4554l3.f7121d.m4531g(m4553k13, 0.5f);
                                                                    m4554l3.f7121d.m4531g(m4553k15, 0.5f);
                                                                    m4554l3.f7121d.m4531g(m4553k9, -0.5f);
                                                                    m4554l3.f7121d.m4531g(m4553k11, -0.5f);
                                                                    m4554l3.f7119b = -sin;
                                                                    c2177c3.m4545c(m4554l3);
                                                                    C2176b m4554l4 = c2177c.m4554l();
                                                                    float cos = (float) (Math.cos(d3) * d4);
                                                                    m4554l4.f7121d.m4531g(m4553k12, 0.5f);
                                                                    m4554l4.f7121d.m4531g(m4553k14, 0.5f);
                                                                    m4554l4.f7121d.m4531g(m4553k8, -0.5f);
                                                                    m4554l4.f7121d.m4531g(m4553k10, -0.5f);
                                                                    m4554l4.f7119b = -cos;
                                                                    c2177c3.m4545c(m4554l4);
                                                                }
                                                                this.f7406k = false;
                                                                this.f7408l = false;
                                                            }
                                                        }
                                                        c2177c2 = c2177c;
                                                        c2180f6 = c2180f2;
                                                        c2180f7 = c2180f3;
                                                        c2180f8 = c2180f;
                                                        i14 = 8;
                                                        i15 = 0;
                                                        i16 = 1;
                                                    } else {
                                                        i14 = 8;
                                                        i15 = 0;
                                                        i16 = 1;
                                                        c2240d3 = this;
                                                        c2177c2 = c2177c;
                                                        c2180f6 = c2180f2;
                                                        c2180f7 = c2180f3;
                                                        c2180f8 = c2180f;
                                                    }
                                                    i17 = i16;
                                                    if ((c2240d3.f7416p != 2 ? i15 : i17) != 0) {
                                                    }
                                                    c2180f9 = c2180f7;
                                                    c2180f10 = c2180f8;
                                                    if (z8) {
                                                    }
                                                    if (c2239c4.m4662h()) {
                                                    }
                                                    this.f7406k = false;
                                                    this.f7408l = false;
                                                }
                                            }
                                        }
                                        C2240d c2240d9 = this.f7379T;
                                        C2180f m4553k16 = c2240d9 == null ? c2177c.m4553k(c2240d9.f7370K) : null;
                                        C2240d c2240d10 = this.f7379T;
                                        c2180f2 = m4553k5;
                                        c2239c5 = c2239c;
                                        c2180f3 = m4553k4;
                                        iArr3 = iArr2;
                                        c2239c3 = c2239c9;
                                        c2180f = m4553k3;
                                        c2180f4 = m4553k2;
                                        c2239c4 = c2239c2;
                                        c2180f5 = m4553k;
                                        m4685d(c2177c, true, z4, z3, zArr3[0], c2240d10 == null ? c2177c.m4553k(c2240d10.f7368I) : null, m4553k16, iArr[0], z11, this.f7368I, this.f7370K, this.f7384Y, i12, this.f7389b0, iArr2[0], this.f7393d0, z9, iArr[1] != 3, z7, z6, z13, i7, i8, this.f7422u, this.f7423v, this.f7424w, z12);
                                        if (z2) {
                                        }
                                        i17 = i16;
                                        if ((c2240d3.f7416p != 2 ? i15 : i17) != 0) {
                                        }
                                        c2180f9 = c2180f7;
                                        c2180f10 = c2180f8;
                                        if (z8) {
                                        }
                                        if (c2239c4.m4662h()) {
                                        }
                                        this.f7406k = false;
                                        this.f7408l = false;
                                    }
                                    c2239c3 = c2239c9;
                                    c2239c4 = c2239c2;
                                    c2239c5 = c2239c;
                                    c2180f = m4553k3;
                                    c2180f2 = m4553k5;
                                    c2180f3 = m4553k4;
                                    c2180f4 = m4553k2;
                                    c2180f5 = m4553k;
                                    iArr3 = iArr2;
                                    if (z2) {
                                    }
                                    i17 = i16;
                                    if ((c2240d3.f7416p != 2 ? i15 : i17) != 0) {
                                    }
                                    c2180f9 = c2180f7;
                                    c2180f10 = c2180f8;
                                    if (z8) {
                                    }
                                    if (c2239c4.m4662h()) {
                                    }
                                    this.f7406k = false;
                                    this.f7408l = false;
                                }
                            } else {
                                i11 = -1;
                            }
                            z9 = false;
                            if (z8) {
                            }
                            c3 = 0;
                            z10 = false;
                            if (iArr[c3] != 2) {
                            }
                            if (!z11) {
                            }
                            c2239c2 = this.f7375P;
                            z12 = !c2239c2.m4662h();
                            z13 = zArr2[0];
                            boolean z212222 = zArr2[1];
                            i13 = this.f7414o;
                            iArr2 = this.f7362C;
                            if (i13 != 2) {
                                if (z2) {
                                    c2276f = c2281k.f7641h;
                                    if (c2276f.f7618j) {
                                        if (!z2) {
                                        }
                                    }
                                }
                                C2240d c2240d92 = this.f7379T;
                                if (c2240d92 == null) {
                                }
                                C2240d c2240d102 = this.f7379T;
                                if (c2240d102 == null) {
                                }
                                c2180f2 = m4553k5;
                                c2239c5 = c2239c;
                                c2180f3 = m4553k4;
                                iArr3 = iArr2;
                                c2239c3 = c2239c9;
                                c2180f = m4553k3;
                                c2180f4 = m4553k2;
                                c2239c4 = c2239c2;
                                c2180f5 = m4553k;
                                m4685d(c2177c, true, z4, z3, zArr3[0], c2240d102 == null ? c2177c.m4553k(c2240d102.f7368I) : null, m4553k16, iArr[0], z11, this.f7368I, this.f7370K, this.f7384Y, i12, this.f7389b0, iArr2[0], this.f7393d0, z9, iArr[1] != 3, z7, z6, z13, i7, i8, this.f7422u, this.f7423v, this.f7424w, z12);
                                if (z2) {
                                }
                                i17 = i16;
                                if ((c2240d3.f7416p != 2 ? i15 : i17) != 0) {
                                }
                                c2180f9 = c2180f7;
                                c2180f10 = c2180f8;
                                if (z8) {
                                }
                                if (c2239c4.m4662h()) {
                                }
                                this.f7406k = false;
                                this.f7408l = false;
                            }
                            c2239c3 = c2239c9;
                            c2239c4 = c2239c2;
                            c2239c5 = c2239c;
                            c2180f = m4553k3;
                            c2180f2 = m4553k5;
                            c2180f3 = m4553k4;
                            c2180f4 = m4553k2;
                            c2180f5 = m4553k;
                            iArr3 = iArr2;
                            if (z2) {
                            }
                            i17 = i16;
                            if ((c2240d3.f7416p != 2 ? i15 : i17) != 0) {
                            }
                            c2180f9 = c2180f7;
                            c2180f10 = c2180f8;
                            if (z8) {
                            }
                            if (c2239c4.m4662h()) {
                            }
                            this.f7406k = false;
                            this.f7408l = false;
                        }
                    }
                    i7 = i26;
                    i8 = i27;
                    i9 = i22;
                    i10 = i24;
                    z8 = true;
                    int[] iArr62222 = this.f7421t;
                    iArr62222[0] = i7;
                    iArr62222[1] = i8;
                    if (z8) {
                    }
                    z9 = false;
                    if (z8) {
                    }
                    c3 = 0;
                    z10 = false;
                    if (iArr[c3] != 2) {
                    }
                    if (!z11) {
                    }
                    c2239c2 = this.f7375P;
                    z12 = !c2239c2.m4662h();
                    z13 = zArr2[0];
                    boolean z2122222 = zArr2[1];
                    i13 = this.f7414o;
                    iArr2 = this.f7362C;
                    if (i13 != 2) {
                    }
                    c2239c3 = c2239c9;
                    c2239c4 = c2239c2;
                    c2239c5 = c2239c;
                    c2180f = m4553k3;
                    c2180f2 = m4553k5;
                    c2180f3 = m4553k4;
                    c2180f4 = m4553k2;
                    c2180f5 = m4553k;
                    iArr3 = iArr2;
                    if (z2) {
                    }
                    i17 = i16;
                    if ((c2240d3.f7416p != 2 ? i15 : i17) != 0) {
                    }
                    c2180f9 = c2180f7;
                    c2180f10 = c2180f8;
                    if (z8) {
                    }
                    if (c2239c4.m4662h()) {
                    }
                    this.f7406k = false;
                    this.f7408l = false;
                }
            } else {
                iArr = iArr5;
            }
            i7 = i26;
            i8 = i27;
            i9 = i22;
            i10 = i24;
            z8 = false;
            int[] iArr622222 = this.f7421t;
            iArr622222[0] = i7;
            iArr622222[1] = i8;
            if (z8) {
            }
            z9 = false;
            if (z8) {
            }
            c3 = 0;
            z10 = false;
            if (iArr[c3] != 2) {
            }
            if (!z11) {
            }
            c2239c2 = this.f7375P;
            z12 = !c2239c2.m4662h();
            z13 = zArr2[0];
            boolean z21222222 = zArr2[1];
            i13 = this.f7414o;
            iArr2 = this.f7362C;
            if (i13 != 2) {
            }
            c2239c3 = c2239c9;
            c2239c4 = c2239c2;
            c2239c5 = c2239c;
            c2180f = m4553k3;
            c2180f2 = m4553k5;
            c2180f3 = m4553k4;
            c2180f4 = m4553k2;
            c2180f5 = m4553k;
            iArr3 = iArr2;
            if (z2) {
            }
            i17 = i16;
            if ((c2240d3.f7416p != 2 ? i15 : i17) != 0) {
            }
            c2180f9 = c2180f7;
            c2180f10 = c2180f8;
            if (z8) {
            }
            if (c2239c4.m4662h()) {
            }
            this.f7406k = false;
            this.f7408l = false;
        }
        z3 = false;
        z4 = false;
        i = this.f7399g0;
        zArr = this.f7378S;
        if (i == 8) {
        }
        z5 = this.f7406k;
        if (!z5) {
        }
        if (z5) {
        }
        if (this.f7408l) {
        }
        if (this.f7406k) {
            this.f7406k = false;
            this.f7408l = false;
            return;
        }
        boolean[] zArr32 = this.f7396f;
        if (z2) {
        }
        c2239c = c2239c10;
        zArr2 = zArr;
        if (this.f7379T == null) {
        }
        i3 = this.f7380U;
        i4 = this.f7389b0;
        if (i3 >= i4) {
        }
        i5 = this.f7381V;
        i6 = this.f7391c0;
        if (i5 >= i6) {
        }
        int[] iArr52 = this.f7417p0;
        int i212 = iArr52[0];
        int i222 = i4;
        if (i212 == 3) {
        }
        int i232 = iArr52[1];
        int i242 = i6;
        if (i232 == 3) {
        }
        int i252 = this.f7383X;
        this.f7360A = i252;
        f3 = this.f7382W;
        this.f7361B = f3;
        int i262 = this.f7419r;
        int i272 = this.f7420s;
        if (f3 <= 0.0f) {
        }
        i7 = i262;
        i8 = i272;
        i9 = i222;
        i10 = i242;
        z8 = false;
        int[] iArr6222222 = this.f7421t;
        iArr6222222[0] = i7;
        iArr6222222[1] = i8;
        if (z8) {
        }
        z9 = false;
        if (z8) {
        }
        c3 = 0;
        z10 = false;
        if (iArr[c3] != 2) {
        }
        if (!z11) {
        }
        c2239c2 = this.f7375P;
        z12 = !c2239c2.m4662h();
        z13 = zArr2[0];
        boolean z212222222 = zArr2[1];
        i13 = this.f7414o;
        iArr2 = this.f7362C;
        if (i13 != 2) {
        }
        c2239c3 = c2239c9;
        c2239c4 = c2239c2;
        c2239c5 = c2239c;
        c2180f = m4553k3;
        c2180f2 = m4553k5;
        c2180f3 = m4553k4;
        c2180f4 = m4553k2;
        c2180f5 = m4553k;
        iArr3 = iArr2;
        if (z2) {
        }
        i17 = i16;
        if ((c2240d3.f7416p != 2 ? i15 : i17) != 0) {
        }
        c2180f9 = c2180f7;
        c2180f10 = c2180f8;
        if (z8) {
        }
        if (c2239c4.m4662h()) {
        }
        this.f7406k = false;
        this.f7408l = false;
    }

    /* renamed from: c */
    public boolean mo4654c() {
        return this.f7399g0 != 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x03ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0455 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04cf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x04f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4685d(C2177c c2177c, boolean z2, boolean z3, boolean z4, boolean z5, C2180f c2180f, C2180f c2180f2, int i, boolean z6, C2239c c2239c, C2239c c2239c2, int i3, int i4, int i5, int i6, float f3, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, int i7, int i8, int i9, int i10, float f4, boolean z12) {
        boolean z13;
        boolean z14;
        int i11;
        boolean z15;
        int i12;
        int i13;
        int i14;
        boolean z16;
        boolean z17;
        C2180f m4553k;
        C2180f m4553k2;
        C2180f c2180f3;
        C2180f c2180f4;
        C2180f c2180f5;
        C2180f c2180f6;
        boolean z18;
        int i15;
        char c3;
        int i16;
        C2239c c2239c3;
        C2180f c2180f7;
        int i17;
        boolean z19;
        C2180f c2180f8;
        boolean z20;
        boolean z21;
        int i18;
        int i19;
        C2180f c2180f9;
        int i20;
        boolean z22;
        int i21;
        boolean z23;
        C2239c c2239c4;
        C2180f c2180f10;
        C2180f c2180f11;
        boolean z24;
        int i22;
        C2240d c2240d;
        boolean z25;
        int i23;
        C2240d c2240d2;
        C2240d c2240d3;
        C2180f c2180f12;
        C2180f c2180f13;
        boolean z26;
        boolean z27;
        C2180f c2180f14;
        C2180f c2180f15;
        C2240d c2240d4;
        int i24;
        int i25;
        HashSet hashSet;
        int i26;
        int i27;
        int i28;
        int i29;
        boolean z28;
        boolean z29;
        boolean z30;
        int i30;
        int i31;
        C2180f c2180f16;
        int i32;
        int i33 = i9;
        int i34 = i10;
        C2180f m4553k3 = c2177c.m4553k(c2239c);
        C2180f m4553k4 = c2177c.m4553k(c2239c2);
        C2180f m4553k5 = c2177c.m4553k(c2239c.f7356f);
        C2180f m4553k6 = c2177c.m4553k(c2239c2.f7356f);
        boolean m4662h = c2239c.m4662h();
        boolean m4662h2 = c2239c2.m4662h();
        boolean m4662h3 = this.f7375P.m4662h();
        int i35 = m4662h2 ? (m4662h ? 1 : 0) + 1 : m4662h ? 1 : 0;
        if (m4662h3) {
            i35++;
        }
        int i36 = i35;
        int i37 = z7 ? 3 : i7;
        int m4564a = AbstractC2179e.m4564a(i);
        boolean z31 = (m4564a == 0 || m4564a == 1 || m4564a != 2 || i37 == 4) ? false : true;
        int i38 = this.f7400h;
        if (i38 == -1 || !z2) {
            i38 = i4;
            z13 = z31;
        } else {
            this.f7400h = -1;
            z13 = false;
        }
        int i39 = this.f7402i;
        if (i39 == -1 || z2) {
            z14 = z13;
        } else {
            this.f7402i = -1;
            i38 = i39;
            z14 = false;
        }
        int i40 = i38;
        if (this.f7399g0 == 8) {
            i11 = 0;
            z14 = false;
        } else {
            i11 = i40;
        }
        if (z12) {
            if (!m4662h && !m4662h2 && !m4662h3) {
                c2177c.m4546d(m4553k3, i3);
            } else if (m4662h && !m4662h2) {
                z15 = m4662h3;
                i12 = 8;
                c2177c.m4547e(m4553k3, m4553k5, c2239c.m4659e(), 8);
            }
            z15 = m4662h3;
            i12 = 8;
        } else {
            z15 = m4662h3;
            i12 = 8;
        }
        if (z14) {
            if (i36 == 2 || z7 || !(i37 == 1 || i37 == 0)) {
                if (i33 == -2) {
                    i33 = i11;
                }
                if (i34 == -2) {
                    i34 = i11;
                }
                if (i11 > 0 && i37 != 1) {
                    i11 = 0;
                }
                if (i33 > 0) {
                    c2177c.m4548f(m4553k4, m4553k3, i33, 8);
                    i11 = Math.max(i11, i33);
                }
                if (i34 > 0) {
                    if (!z3 || i37 != 1) {
                        c2177c.m4549g(m4553k4, m4553k3, i34, 8);
                    }
                    i11 = Math.min(i11, i34);
                }
                if (i37 == 1) {
                    if (z3) {
                        c2177c.m4547e(m4553k4, m4553k3, i11, 8);
                    } else if (z9) {
                        c2177c.m4547e(m4553k4, m4553k3, i11, 5);
                        c2177c.m4549g(m4553k4, m4553k3, i11, 8);
                    } else {
                        c2177c.m4547e(m4553k4, m4553k3, i11, 5);
                        c2177c.m4549g(m4553k4, m4553k3, i11, 8);
                    }
                } else if (i37 == 2) {
                    int i41 = c2239c.f7355e;
                    if (i41 == 3 || i41 == 5) {
                        m4553k = c2177c.m4553k(this.f7379T.mo4690i(3));
                        m4553k2 = c2177c.m4553k(this.f7379T.mo4690i(5));
                    } else {
                        m4553k = c2177c.m4553k(this.f7379T.mo4690i(2));
                        m4553k2 = c2177c.m4553k(this.f7379T.mo4690i(4));
                    }
                    C2176b m4554l = c2177c.m4554l();
                    i13 = i36;
                    m4554l.f7121d.m4531g(m4553k4, -1.0f);
                    m4554l.f7121d.m4531g(m4553k3, 1.0f);
                    m4554l.f7121d.m4531g(m4553k2, f4);
                    m4554l.f7121d.m4531g(m4553k, -f4);
                    c2177c.m4545c(m4554l);
                    z17 = z5;
                    i14 = i33;
                    z16 = z3 ? false : z14;
                } else {
                    i13 = i36;
                    i14 = i33;
                    z16 = z14;
                    z17 = true;
                }
            } else {
                int max = Math.max(i33, i11);
                if (i34 > 0) {
                    max = Math.min(i34, max);
                }
                c2177c.m4547e(m4553k4, m4553k3, max, 8);
                z17 = z5;
                i13 = i36;
                z16 = false;
                i14 = i33;
            }
            if (z12) {
                c2180f3 = c2180f;
                c2180f4 = c2180f2;
                c2180f5 = m4553k4;
                c2180f6 = m4553k3;
                z18 = z17;
                i15 = i13;
                c3 = 1;
                i16 = 2;
            } else if (z9) {
                c2180f3 = c2180f;
                c2180f4 = c2180f2;
                c2180f5 = m4553k4;
                c2180f6 = m4553k3;
                z18 = z17;
                i15 = i13;
                i16 = 2;
                c3 = 1;
            } else {
                if (!m4662h && !m4662h2 && !z15) {
                    c2239c4 = c2239c2;
                    c2180f15 = m4553k4;
                    z24 = z17;
                    c2180f14 = m4553k6;
                } else if (!m4662h || m4662h2) {
                    if (m4662h || !m4662h2) {
                        c2180f7 = m4553k6;
                        if (m4662h && m4662h2) {
                            C2240d c2240d5 = c2239c.f7356f.f7354d;
                            C2240d c2240d6 = c2239c2.f7356f.f7354d;
                            C2240d c2240d7 = this.f7379T;
                            int i42 = 6;
                            if (z16) {
                                if (i37 != 0) {
                                    if (i37 == 2) {
                                        if ((c2240d5 instanceof C2237a) || (c2240d6 instanceof C2237a)) {
                                            i17 = i37;
                                            i18 = 6;
                                            i19 = 5;
                                            z19 = true;
                                            z20 = true;
                                            z21 = true;
                                            z22 = false;
                                            i21 = 4;
                                        } else {
                                            i17 = i37;
                                            i18 = 6;
                                            i19 = 5;
                                            z19 = true;
                                            z20 = true;
                                            z21 = true;
                                            z22 = false;
                                            i21 = 5;
                                        }
                                    } else if (i37 == 1) {
                                        i17 = i37;
                                        i18 = 6;
                                        i19 = 8;
                                        z19 = true;
                                        z20 = true;
                                        z21 = true;
                                        z22 = false;
                                        i21 = 4;
                                    } else if (i37 == 3) {
                                        i17 = i37;
                                        if (this.f7360A == -1) {
                                            if (z10) {
                                                c2180f8 = c2180f2;
                                                i19 = 8;
                                                z19 = true;
                                                z20 = true;
                                                z21 = true;
                                                z22 = true;
                                                i18 = z3 ? 5 : 4;
                                            } else {
                                                c2180f8 = c2180f2;
                                                i19 = 8;
                                                z19 = true;
                                                z20 = true;
                                                z21 = true;
                                                z22 = true;
                                                i18 = 8;
                                            }
                                        } else if (z7) {
                                            if (i8 != 2) {
                                                z19 = true;
                                                if (i8 != 1) {
                                                    i19 = 8;
                                                    i28 = 5;
                                                    i21 = i28;
                                                    z20 = z19;
                                                    z21 = z20;
                                                    z22 = z21;
                                                    i18 = 6;
                                                }
                                            } else {
                                                z19 = true;
                                            }
                                            i19 = 5;
                                            i28 = 4;
                                            i21 = i28;
                                            z20 = z19;
                                            z21 = z20;
                                            z22 = z21;
                                            i18 = 6;
                                        } else {
                                            z19 = true;
                                            if (i34 > 0) {
                                                c2180f8 = c2180f2;
                                                z20 = true;
                                                z21 = true;
                                                z22 = true;
                                                i18 = 6;
                                                i19 = 5;
                                            } else {
                                                if (i34 != 0 || i14 != 0) {
                                                    c2180f8 = c2180f2;
                                                    z20 = true;
                                                    z21 = true;
                                                    z22 = true;
                                                    i18 = 6;
                                                    i19 = 5;
                                                } else if (z10) {
                                                    i19 = (c2240d5 == c2240d7 || c2240d6 == c2240d7) ? 5 : 4;
                                                    c2180f8 = c2180f2;
                                                    z20 = true;
                                                    z21 = true;
                                                    z22 = true;
                                                    i18 = 6;
                                                } else {
                                                    c2180f8 = c2180f2;
                                                    z20 = true;
                                                    z21 = true;
                                                    z22 = true;
                                                    i18 = 6;
                                                    i19 = 5;
                                                    i21 = 8;
                                                    if (z21 || m4553k5 != c2180f7 || c2240d5 == c2240d7) {
                                                        z23 = z19;
                                                    } else {
                                                        z21 = false;
                                                        z23 = false;
                                                    }
                                                    if (z20) {
                                                        if (z16 || z8 || z10 || m4553k5 != c2180f || c2180f7 != c2180f8) {
                                                            z26 = z3;
                                                            i26 = i18;
                                                            i27 = i19;
                                                        } else {
                                                            z26 = false;
                                                            i27 = 8;
                                                            z23 = false;
                                                            i26 = 8;
                                                        }
                                                        c2240d2 = c2240d6;
                                                        c2239c4 = c2239c2;
                                                        z24 = z17;
                                                        c2240d3 = c2240d5;
                                                        i22 = i14;
                                                        c2180f10 = c2180f7;
                                                        i23 = 4;
                                                        z25 = true;
                                                        c2180f12 = m4553k5;
                                                        c2240d = c2240d7;
                                                        c2180f11 = m4553k4;
                                                        c2180f13 = m4553k3;
                                                        c2177c.m4544b(m4553k3, m4553k5, c2239c.m4659e(), f3, c2180f7, m4553k4, c2239c2.m4659e(), i26);
                                                        i19 = i27;
                                                    } else {
                                                        c2239c4 = c2239c2;
                                                        c2180f10 = c2180f7;
                                                        c2180f11 = m4553k4;
                                                        z24 = z17;
                                                        i22 = i14;
                                                        c2240d = c2240d7;
                                                        z25 = z19;
                                                        i23 = 4;
                                                        c2240d2 = c2240d6;
                                                        c2240d3 = c2240d5;
                                                        c2180f12 = m4553k5;
                                                        c2180f13 = m4553k3;
                                                        z26 = z3;
                                                    }
                                                    z27 = z23;
                                                    if (this.f7399g0 != 8 && ((hashSet = c2239c4.f7351a) == null || hashSet.size() <= 0)) {
                                                        return;
                                                    }
                                                    c2180f14 = c2180f10;
                                                    if (z21) {
                                                        if (z26 && c2180f12 != c2180f14 && !z16 && ((c2240d3 instanceof C2237a) || (c2240d2 instanceof C2237a))) {
                                                            i19 = 6;
                                                        }
                                                        c2177c.m4548f(c2180f13, c2180f12, c2239c.m4659e(), i19);
                                                        c2180f15 = c2180f11;
                                                        c2177c.m4549g(c2180f15, c2180f14, -c2239c2.m4659e(), i19);
                                                    } else {
                                                        c2180f15 = c2180f11;
                                                    }
                                                    if (z26 || !z11 || (c2240d3 instanceof C2237a) || (c2240d2 instanceof C2237a)) {
                                                        c2240d4 = c2240d;
                                                    } else {
                                                        c2240d4 = c2240d;
                                                        if (c2240d2 != c2240d4) {
                                                            i19 = 6;
                                                            i24 = 6;
                                                            z27 = z25;
                                                            if (z27) {
                                                                if (z22 && (!z10 || z4)) {
                                                                    if (c2240d3 != c2240d4 && c2240d2 != c2240d4) {
                                                                        i42 = i24;
                                                                    }
                                                                    if ((c2240d3 instanceof C2244h) || (c2240d2 instanceof C2244h)) {
                                                                        i42 = 5;
                                                                    }
                                                                    if ((c2240d3 instanceof C2237a) || (c2240d2 instanceof C2237a)) {
                                                                        i42 = 5;
                                                                    }
                                                                    i24 = Math.max(z10 ? 5 : i42, i24);
                                                                }
                                                                int i43 = i24;
                                                                if (z26) {
                                                                    i43 = Math.min(i19, i43);
                                                                    if (z7 && !z10 && (c2240d3 == c2240d4 || c2240d2 == c2240d4)) {
                                                                        i43 = i23;
                                                                    }
                                                                }
                                                                c2177c.m4547e(c2180f13, c2180f12, c2239c.m4659e(), i43);
                                                                c2177c.m4547e(c2180f15, c2180f14, -c2239c2.m4659e(), i43);
                                                            }
                                                            if (z26) {
                                                                C2180f c2180f17 = c2180f12;
                                                                int m4659e = c2180f == c2180f17 ? c2239c.m4659e() : 0;
                                                                if (c2180f17 != c2180f) {
                                                                    c2177c.m4548f(c2180f13, c2180f, m4659e, 5);
                                                                }
                                                            }
                                                            if (z26 && z16 && i5 == 0 && i22 == 0) {
                                                                if (z16 || i17 != 3) {
                                                                    i25 = 5;
                                                                    c2177c.m4548f(c2180f15, c2180f13, 0, 5);
                                                                } else {
                                                                    c2177c.m4548f(c2180f15, c2180f13, 0, 8);
                                                                }
                                                            }
                                                            i25 = 5;
                                                        }
                                                    }
                                                    i24 = i21;
                                                    if (z27) {
                                                    }
                                                    if (z26) {
                                                    }
                                                    if (z26) {
                                                        if (z16) {
                                                        }
                                                        i25 = 5;
                                                        c2177c.m4548f(c2180f15, c2180f13, 0, 5);
                                                    }
                                                    i25 = 5;
                                                }
                                                i21 = 4;
                                                if (z21) {
                                                }
                                                z23 = z19;
                                                if (z20) {
                                                }
                                                z27 = z23;
                                                if (this.f7399g0 != 8) {
                                                }
                                                c2180f14 = c2180f10;
                                                if (z21) {
                                                }
                                                if (z26) {
                                                }
                                                c2240d4 = c2240d;
                                                i24 = i21;
                                                if (z27) {
                                                }
                                                if (z26) {
                                                }
                                                if (z26) {
                                                }
                                                i25 = 5;
                                            }
                                        }
                                        i21 = 5;
                                        if (z21) {
                                        }
                                        z23 = z19;
                                        if (z20) {
                                        }
                                        z27 = z23;
                                        if (this.f7399g0 != 8) {
                                        }
                                        c2180f14 = c2180f10;
                                        if (z21) {
                                        }
                                        if (z26) {
                                        }
                                        c2240d4 = c2240d;
                                        i24 = i21;
                                        if (z27) {
                                        }
                                        if (z26) {
                                        }
                                        if (z26) {
                                        }
                                        i25 = 5;
                                    } else {
                                        i17 = i37;
                                        z19 = true;
                                        c2180f8 = c2180f2;
                                        i18 = 6;
                                        i19 = 5;
                                        z20 = false;
                                        z21 = false;
                                    }
                                    i31 = i25;
                                    if (z26 || !z24) {
                                        return;
                                    }
                                    if (c2239c4.f7356f != null) {
                                        i32 = c2239c2.m4659e();
                                        c2180f16 = c2180f2;
                                    } else {
                                        c2180f16 = c2180f2;
                                        i32 = 0;
                                    }
                                    if (c2180f14 != c2180f16) {
                                        c2177c.m4548f(c2180f16, c2180f15, i32, i31);
                                        return;
                                    }
                                    return;
                                }
                                if (i34 != 0 || i14 != 0) {
                                    i29 = 5;
                                    z28 = true;
                                    z29 = false;
                                    z30 = true;
                                    i30 = 5;
                                } else if (m4553k5.f7150g && c2180f7.f7150g) {
                                    c2177c.m4547e(m4553k3, m4553k5, c2239c.m4659e(), 8);
                                    c2177c.m4547e(m4553k4, c2180f7, -c2239c2.m4659e(), 8);
                                    return;
                                } else {
                                    i29 = 8;
                                    z28 = false;
                                    z29 = true;
                                    z30 = false;
                                    i30 = 8;
                                }
                                if ((c2240d5 instanceof C2237a) || (c2240d6 instanceof C2237a)) {
                                    i19 = i29;
                                    i18 = 6;
                                    z21 = z30;
                                    z19 = true;
                                    i21 = 4;
                                } else {
                                    i19 = i29;
                                    z21 = z30;
                                    i21 = i30;
                                    z19 = true;
                                    i18 = 6;
                                }
                                z22 = z29;
                                z20 = z28;
                                i17 = i37;
                                c2180f8 = c2180f2;
                                if (z21) {
                                }
                                z23 = z19;
                                if (z20) {
                                }
                                z27 = z23;
                                if (this.f7399g0 != 8) {
                                }
                                c2180f14 = c2180f10;
                                if (z21) {
                                }
                                if (z26) {
                                }
                                c2240d4 = c2240d;
                                i24 = i21;
                                if (z27) {
                                }
                                if (z26) {
                                }
                                if (z26) {
                                }
                                i25 = 5;
                                i31 = i25;
                                if (z26) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            i17 = i37;
                            z19 = true;
                            if (m4553k5.f7150g && c2180f7.f7150g) {
                                c2177c.m4544b(m4553k3, m4553k5, c2239c.m4659e(), f3, c2180f7, m4553k4, c2239c2.m4659e(), 8);
                                if (z3 && z17) {
                                    if (c2239c2.f7356f != null) {
                                        i20 = c2239c2.m4659e();
                                        c2180f9 = c2180f2;
                                    } else {
                                        c2180f9 = c2180f2;
                                        i20 = 0;
                                    }
                                    if (c2180f7 != c2180f9) {
                                        c2177c.m4548f(c2180f9, m4553k4, i20, 5);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            c2180f8 = c2180f2;
                            z20 = true;
                            z21 = true;
                            i18 = 6;
                            i19 = 5;
                            z22 = false;
                            i21 = 4;
                            if (z21) {
                            }
                            z23 = z19;
                            if (z20) {
                            }
                            z27 = z23;
                            if (this.f7399g0 != 8) {
                            }
                            c2180f14 = c2180f10;
                            if (z21) {
                            }
                            if (z26) {
                            }
                            c2240d4 = c2240d;
                            i24 = i21;
                            if (z27) {
                            }
                            if (z26) {
                            }
                            if (z26) {
                            }
                            i25 = 5;
                            i31 = i25;
                            if (z26) {
                            }
                        }
                    } else {
                        c2180f7 = m4553k6;
                        c2177c.m4547e(m4553k4, c2180f7, -c2239c2.m4659e(), 8);
                        if (z3) {
                            c2177c.m4548f(m4553k3, c2180f, 0, 5);
                            c2239c4 = c2239c2;
                            i25 = 5;
                            c2180f14 = c2180f7;
                            c2180f15 = m4553k4;
                            z24 = z17;
                            z26 = z3;
                            i31 = i25;
                            if (z26) {
                            }
                        }
                    }
                    c2239c4 = c2239c2;
                    c2180f14 = c2180f7;
                    c2180f15 = m4553k4;
                    z24 = z17;
                } else {
                    c2239c4 = c2239c2;
                    c2180f15 = m4553k4;
                    z24 = z17;
                    i31 = (z3 && (c2239c.f7356f.f7354d instanceof C2237a)) ? 8 : 5;
                    c2180f14 = m4553k6;
                    z26 = z3;
                    if (z26) {
                    }
                }
                i25 = 5;
                z26 = z3;
                i31 = i25;
                if (z26) {
                }
            }
            if (i15 >= i16 && z3 && z18) {
                c2177c.m4548f(c2180f6, c2180f3, 0, 8);
                C2239c c2239c5 = this.f7372M;
                char c4 = (z2 || c2239c5.f7356f == null) ? c3 : (char) 0;
                if (!z2 && (c2239c3 = c2239c5.f7356f) != null) {
                    C2240d c2240d8 = c2239c3.f7354d;
                    if (c2240d8.f7382W != 0.0f) {
                        int[] iArr = c2240d8.f7417p0;
                        if (iArr[0] == 3 && iArr[c3] == 3) {
                            c4 = c3;
                        }
                    }
                    c4 = 0;
                }
                if (c4 != 0) {
                    c2177c.m4548f(c2180f4, c2180f5, 0, 8);
                    return;
                }
                return;
            }
            return;
        }
        if (z6) {
            c2177c.m4547e(m4553k4, m4553k3, 0, 3);
            if (i5 > 0) {
                c2177c.m4548f(m4553k4, m4553k3, i5, 8);
            }
            if (i6 < Integer.MAX_VALUE) {
                c2177c.m4549g(m4553k4, m4553k3, i6, 8);
            }
        } else {
            c2177c.m4547e(m4553k4, m4553k3, i11, i12);
        }
        z17 = z5;
        i13 = i36;
        i14 = i33;
        z16 = z14;
        if (z12) {
        }
        if (i15 >= i16) {
        }
    }

    /* renamed from: e */
    public final void m4686e(int i, C2240d c2240d, int i3, int i4) {
        boolean z2;
        if (i == 7) {
            if (i3 != 7) {
                if (i3 == 2 || i3 == 4) {
                    m4686e(2, c2240d, i3, 0);
                    m4686e(4, c2240d, i3, 0);
                    mo4690i(7).m4655a(c2240d.mo4690i(i3), 0);
                    return;
                } else {
                    if (i3 == 3 || i3 == 5) {
                        m4686e(3, c2240d, i3, 0);
                        m4686e(5, c2240d, i3, 0);
                        mo4690i(7).m4655a(c2240d.mo4690i(i3), 0);
                        return;
                    }
                    return;
                }
            }
            C2239c mo4690i = mo4690i(2);
            C2239c mo4690i2 = mo4690i(4);
            C2239c mo4690i3 = mo4690i(3);
            C2239c mo4690i4 = mo4690i(5);
            boolean z3 = true;
            if ((mo4690i == null || !mo4690i.m4662h()) && (mo4690i2 == null || !mo4690i2.m4662h())) {
                m4686e(2, c2240d, 2, 0);
                m4686e(4, c2240d, 4, 0);
                z2 = true;
            } else {
                z2 = false;
            }
            if ((mo4690i3 == null || !mo4690i3.m4662h()) && (mo4690i4 == null || !mo4690i4.m4662h())) {
                m4686e(3, c2240d, 3, 0);
                m4686e(5, c2240d, 5, 0);
            } else {
                z3 = false;
            }
            if (z2 && z3) {
                mo4690i(7).m4655a(c2240d.mo4690i(7), 0);
                return;
            } else if (z2) {
                mo4690i(8).m4655a(c2240d.mo4690i(8), 0);
                return;
            } else {
                if (z3) {
                    mo4690i(9).m4655a(c2240d.mo4690i(9), 0);
                    return;
                }
                return;
            }
        }
        if (i == 8 && (i3 == 2 || i3 == 4)) {
            C2239c mo4690i5 = mo4690i(2);
            C2239c mo4690i6 = c2240d.mo4690i(i3);
            C2239c mo4690i7 = mo4690i(4);
            mo4690i5.m4655a(mo4690i6, 0);
            mo4690i7.m4655a(mo4690i6, 0);
            mo4690i(8).m4655a(mo4690i6, 0);
            return;
        }
        if (i == 9 && (i3 == 3 || i3 == 5)) {
            C2239c mo4690i8 = c2240d.mo4690i(i3);
            mo4690i(3).m4655a(mo4690i8, 0);
            mo4690i(5).m4655a(mo4690i8, 0);
            mo4690i(9).m4655a(mo4690i8, 0);
            return;
        }
        if (i == 8 && i3 == 8) {
            mo4690i(2).m4655a(c2240d.mo4690i(2), 0);
            mo4690i(4).m4655a(c2240d.mo4690i(4), 0);
            mo4690i(8).m4655a(c2240d.mo4690i(i3), 0);
            return;
        }
        if (i == 9 && i3 == 9) {
            mo4690i(3).m4655a(c2240d.mo4690i(3), 0);
            mo4690i(5).m4655a(c2240d.mo4690i(5), 0);
            mo4690i(9).m4655a(c2240d.mo4690i(i3), 0);
            return;
        }
        C2239c mo4690i9 = mo4690i(i);
        C2239c mo4690i10 = c2240d.mo4690i(i3);
        if (mo4690i9.m4663i(mo4690i10)) {
            if (i == 6) {
                C2239c mo4690i11 = mo4690i(3);
                C2239c mo4690i12 = mo4690i(5);
                if (mo4690i11 != null) {
                    mo4690i11.m4664j();
                }
                if (mo4690i12 != null) {
                    mo4690i12.m4664j();
                }
            } else if (i == 3 || i == 5) {
                C2239c mo4690i13 = mo4690i(6);
                if (mo4690i13 != null) {
                    mo4690i13.m4664j();
                }
                C2239c mo4690i14 = mo4690i(7);
                if (mo4690i14.f7356f != mo4690i10) {
                    mo4690i14.m4664j();
                }
                C2239c m4660f = mo4690i(i).m4660f();
                C2239c mo4690i15 = mo4690i(9);
                if (mo4690i15.m4662h()) {
                    m4660f.m4664j();
                    mo4690i15.m4664j();
                }
            } else if (i == 2 || i == 4) {
                C2239c mo4690i16 = mo4690i(7);
                if (mo4690i16.f7356f != mo4690i10) {
                    mo4690i16.m4664j();
                }
                C2239c m4660f2 = mo4690i(i).m4660f();
                C2239c mo4690i17 = mo4690i(8);
                if (mo4690i17.m4662h()) {
                    m4660f2.m4664j();
                    mo4690i17.m4664j();
                }
            }
            mo4690i9.m4655a(mo4690i10, i4);
        }
    }

    /* renamed from: f */
    public final void m4687f(C2239c c2239c, C2239c c2239c2, int i) {
        if (c2239c.f7354d == this) {
            m4686e(c2239c.f7355e, c2239c2.f7354d, c2239c2.f7355e, i);
        }
    }

    /* renamed from: g */
    public final void m4688g(C2177c c2177c) {
        c2177c.m4553k(this.f7368I);
        c2177c.m4553k(this.f7369J);
        c2177c.m4553k(this.f7370K);
        c2177c.m4553k(this.f7371L);
        if (this.f7387a0 > 0) {
            c2177c.m4553k(this.f7372M);
        }
    }

    /* renamed from: h */
    public final void m4689h() {
        if (this.f7392d == null) {
            C2281k c2281k = new C2281k(this);
            c2281k.f7641h.f7613e = 4;
            c2281k.f7642i.f7613e = 5;
            c2281k.f7639f = 0;
            this.f7392d = c2281k;
        }
        if (this.f7394e == null) {
            C2283m c2283m = new C2283m(this);
            C2276f c2276f = new C2276f(c2283m);
            c2283m.f7626k = c2276f;
            c2283m.f7627l = null;
            c2283m.f7641h.f7613e = 6;
            c2283m.f7642i.f7613e = 7;
            c2276f.f7613e = 8;
            c2283m.f7639f = 1;
            this.f7394e = c2283m;
        }
    }

    /* renamed from: i */
    public C2239c mo4690i(int i) {
        switch (AbstractC2179e.m4564a(i)) {
            case 0:
                return null;
            case 1:
                return this.f7368I;
            case 2:
                return this.f7369J;
            case 3:
                return this.f7370K;
            case 4:
                return this.f7371L;
            case 5:
                return this.f7372M;
            case 6:
                return this.f7375P;
            case Platform.AIX /* 7 */:
                return this.f7373N;
            case Platform.ANDROID /* 8 */:
                return this.f7374O;
            default:
                throw new AssertionError(AbstractC2059a.m4322f(i));
        }
    }

    /* renamed from: j */
    public final int m4691j(int i) {
        int[] iArr = this.f7417p0;
        if (i == 0) {
            return iArr[0];
        }
        if (i == 1) {
            return iArr[1];
        }
        return 0;
    }

    /* renamed from: k */
    public final int m4692k() {
        if (this.f7399g0 == 8) {
            return 0;
        }
        return this.f7381V;
    }

    /* renamed from: l */
    public final C2240d m4693l(int i) {
        C2239c c2239c;
        C2239c c2239c2;
        if (i != 0) {
            if (i == 1 && (c2239c2 = (c2239c = this.f7371L).f7356f) != null && c2239c2.f7356f == c2239c) {
                return c2239c2.f7354d;
            }
            return null;
        }
        C2239c c2239c3 = this.f7370K;
        C2239c c2239c4 = c2239c3.f7356f;
        if (c2239c4 == null || c2239c4.f7356f != c2239c3) {
            return null;
        }
        return c2239c4.f7354d;
    }

    /* renamed from: m */
    public final C2240d m4694m(int i) {
        C2239c c2239c;
        C2239c c2239c2;
        if (i != 0) {
            if (i == 1 && (c2239c2 = (c2239c = this.f7369J).f7356f) != null && c2239c2.f7356f == c2239c) {
                return c2239c2.f7354d;
            }
            return null;
        }
        C2239c c2239c3 = this.f7368I;
        C2239c c2239c4 = c2239c3.f7356f;
        if (c2239c4 == null || c2239c4.f7356f != c2239c3) {
            return null;
        }
        return c2239c4.f7354d;
    }

    /* renamed from: n */
    public void mo4695n(StringBuilder sb) {
        sb.append("  " + this.f7404j + ":{\n");
        StringBuilder sb2 = new StringBuilder("    actualWidth:");
        sb2.append(this.f7380U);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.f7381V);
        sb.append("\n");
        sb.append("    actualLeft:" + this.f7384Y);
        sb.append("\n");
        sb.append("    actualTop:" + this.f7385Z);
        sb.append("\n");
        m4670p(sb, "left", this.f7368I);
        m4670p(sb, "top", this.f7369J);
        m4670p(sb, "right", this.f7370K);
        m4670p(sb, "bottom", this.f7371L);
        m4670p(sb, "baseline", this.f7372M);
        m4670p(sb, "centerX", this.f7373N);
        m4670p(sb, "centerY", this.f7374O);
        int i = this.f7380U;
        int i3 = this.f7389b0;
        int[] iArr = this.f7362C;
        int i4 = iArr[0];
        int i5 = this.f7422u;
        int i6 = this.f7419r;
        float f3 = this.f7424w;
        float[] fArr = this.f7407k0;
        float f4 = fArr[0];
        m4669o(sb, "    width", i, i3, i4, i5, i6, f3);
        int i7 = this.f7381V;
        int i8 = this.f7391c0;
        int i9 = iArr[1];
        int i10 = this.f7425x;
        int i11 = this.f7420s;
        float f5 = this.f7427z;
        float f6 = fArr[1];
        m4669o(sb, "    height", i7, i8, i9, i10, i11, f5);
        float f7 = this.f7382W;
        int i12 = this.f7383X;
        if (f7 != 0.0f) {
            sb.append("    dimensionRatio");
            sb.append(" :  [");
            sb.append(f7);
            sb.append(",");
            sb.append(i12);
            sb.append(GeminiConstants.RELEASE_API_KEY);
            sb.append("],\n");
        }
        m4668H(sb, "    horizontalBias", this.f7393d0, 0.5f);
        m4668H(sb, "    verticalBias", this.f7395e0, 0.5f);
        m4667G(this.f7403i0, 0, "    horizontalChainStyle", sb);
        m4667G(this.f7405j0, 0, "    verticalChainStyle", sb);
        sb.append("  }");
    }

    /* renamed from: q */
    public final int m4696q() {
        if (this.f7399g0 == 8) {
            return 0;
        }
        return this.f7380U;
    }

    /* renamed from: r */
    public final int m4697r() {
        C2240d c2240d = this.f7379T;
        return (c2240d == null || !(c2240d instanceof C2241e)) ? this.f7384Y : ((C2241e) c2240d).f7447x0 + this.f7384Y;
    }

    /* renamed from: s */
    public final int m4698s() {
        C2240d c2240d = this.f7379T;
        return (c2240d == null || !(c2240d instanceof C2241e)) ? this.f7385Z : ((C2241e) c2240d).f7448y0 + this.f7385Z;
    }

    /* renamed from: t */
    public final boolean m4699t(int i) {
        if (i == 0) {
            return (this.f7368I.f7356f != null ? 1 : 0) + (this.f7370K.f7356f != null ? 1 : 0) < 2;
        }
        return ((this.f7369J.f7356f != null ? 1 : 0) + (this.f7371L.f7356f != null ? 1 : 0)) + (this.f7372M.f7356f != null ? 1 : 0) < 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = GeminiConstants.RELEASE_API_KEY;
        sb.append(GeminiConstants.RELEASE_API_KEY);
        if (this.f7401h0 != null) {
            str = AbstractC0087a.m243p(new StringBuilder("id: "), this.f7401h0, " ");
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.f7384Y);
        sb.append(", ");
        sb.append(this.f7385Z);
        sb.append(") - (");
        sb.append(this.f7380U);
        sb.append(" x ");
        sb.append(this.f7381V);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u */
    public final boolean m4700u(int i, int i3) {
        C2239c c2239c;
        C2239c c2239c2;
        C2239c c2239c3;
        C2239c c2239c4;
        if (i == 0) {
            C2239c c2239c5 = this.f7368I;
            C2239c c2239c6 = c2239c5.f7356f;
            if (c2239c6 != null && c2239c6.f7353c && (c2239c4 = (c2239c3 = this.f7370K).f7356f) != null && c2239c4.f7353c) {
                return (c2239c4.m4658d() - c2239c3.m4659e()) - (c2239c5.m4659e() + c2239c5.f7356f.m4658d()) >= i3;
            }
        } else {
            C2239c c2239c7 = this.f7369J;
            C2239c c2239c8 = c2239c7.f7356f;
            if (c2239c8 != null && c2239c8.f7353c && (c2239c2 = (c2239c = this.f7371L).f7356f) != null && c2239c2.f7353c) {
                return (c2239c2.m4658d() - c2239c.m4659e()) - (c2239c7.m4659e() + c2239c7.f7356f.m4658d()) >= i3;
            }
        }
        return false;
    }

    /* renamed from: v */
    public final void m4701v(int i, int i3, int i4, int i5, C2240d c2240d) {
        mo4690i(i).m4656b(c2240d.mo4690i(i3), i4, i5, true);
    }

    /* renamed from: w */
    public final boolean m4702w(int i) {
        C2239c c2239c;
        C2239c c2239c2;
        int i3 = i * 2;
        C2239c[] c2239cArr = this.f7376Q;
        C2239c c2239c3 = c2239cArr[i3];
        C2239c c2239c4 = c2239c3.f7356f;
        return (c2239c4 == null || c2239c4.f7356f == c2239c3 || (c2239c2 = (c2239c = c2239cArr[i3 + 1]).f7356f) == null || c2239c2.f7356f != c2239c) ? false : true;
    }

    /* renamed from: x */
    public final boolean m4703x() {
        C2239c c2239c = this.f7368I;
        C2239c c2239c2 = c2239c.f7356f;
        if (c2239c2 != null && c2239c2.f7356f == c2239c) {
            return true;
        }
        C2239c c2239c3 = this.f7370K;
        C2239c c2239c4 = c2239c3.f7356f;
        return c2239c4 != null && c2239c4.f7356f == c2239c3;
    }

    /* renamed from: y */
    public final boolean m4704y() {
        C2239c c2239c = this.f7369J;
        C2239c c2239c2 = c2239c.f7356f;
        if (c2239c2 != null && c2239c2.f7356f == c2239c) {
            return true;
        }
        C2239c c2239c3 = this.f7371L;
        C2239c c2239c4 = c2239c3.f7356f;
        return c2239c4 != null && c2239c4.f7356f == c2239c3;
    }

    /* renamed from: z */
    public final boolean m4705z() {
        return this.f7398g && this.f7399g0 != 8;
    }
}
