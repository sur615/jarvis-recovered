package p178w2;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC1547i;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p089Z.C0958p;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p167t2.C2134e;
import p167t2.C2138g;
import p167t2.C2139g0;
import p167t2.C2162s;
import p167t2.InterfaceC2123X;
import p175v2.EnumC2212a;
import p182x2.AbstractC2301b;
import p182x2.AbstractC2302c;
import p182x2.AbstractC2303d;

/* renamed from: w2.q */
/* loaded from: classes.dex */
public class C2264q extends AbstractC2301b implements InterfaceC2260m, InterfaceC2251d {

    /* renamed from: e */
    public final int f7565e;

    /* renamed from: f */
    public final int f7566f;

    /* renamed from: g */
    public final EnumC2212a f7567g;

    /* renamed from: h */
    public Object[] f7568h;

    /* renamed from: i */
    public long f7569i;

    /* renamed from: j */
    public long f7570j;

    /* renamed from: k */
    public int f7571k;

    /* renamed from: l */
    public int f7572l;

    public C2264q(int i, int i3, EnumC2212a enumC2212a) {
        this.f7565e = i;
        this.f7566f = i3;
        this.f7567g = enumC2212a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0081 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0031, B:18:0x0079, B:20:0x0081, B:28:0x0094, B:31:0x009b, B:32:0x00a1, B:34:0x00a2, B:40:0x004b), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r5v1, types: [x2.b] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [w2.q] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [w2.e] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [x2.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [w2.s] */
    /* JADX WARN: Type inference failed for: r9v8, types: [w2.s] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00b0 -> B:15:0x0034). Please report as a decompilation issue!!! */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m4728i(C2264q c2264q, InterfaceC2252e interfaceC2252e, InterfaceC1170d interfaceC1170d) {
        C2263p c2263p;
        EnumC1187a enumC1187a;
        int i;
        ?? r5;
        InterfaceC2252e interfaceC2252e2;
        InterfaceC2123X interfaceC2123X;
        InterfaceC2123X interfaceC2123X2;
        InterfaceC2252e interfaceC2252e3;
        Object m4740q;
        C2266s c2266s;
        try {
            try {
                if (interfaceC1170d instanceof C2263p) {
                    c2263p = (C2263p) interfaceC1170d;
                    int i3 = c2263p.f7564h;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c2263p.f7564h = i3 - Integer.MIN_VALUE;
                        Object obj = c2263p.f7562f;
                        enumC1187a = EnumC1187a.f4024b;
                        i = c2263p.f7564h;
                        if (i != 0) {
                            AbstractC0730a.m1569P(obj);
                            interfaceC2252e2 = interfaceC2252e;
                            interfaceC2252e = (C2266s) c2264q.m4841b();
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    interfaceC2123X2 = c2263p.f7561e;
                                    C2266s c2266s2 = c2263p.f7560d;
                                    interfaceC2252e3 = c2263p.f7559c;
                                    C2264q c2264q2 = c2263p.f7558b;
                                    AbstractC0730a.m1569P(obj);
                                    r5 = c2264q2;
                                    interfaceC2252e = c2266s2;
                                    do {
                                        m4740q = r5.m4740q(interfaceC2252e);
                                        if (m4740q == AbstractC2265r.f7573a) {
                                        }
                                    } while (r5.m4731f(interfaceC2252e, c2263p) != enumC1187a);
                                    return;
                                }
                                if (i != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC2123X2 = c2263p.f7561e;
                                C2266s c2266s3 = c2263p.f7560d;
                                interfaceC2252e3 = c2263p.f7559c;
                                C2264q c2264q3 = c2263p.f7558b;
                                AbstractC0730a.m1569P(obj);
                                C2264q c2264q4 = c2264q3;
                                C2266s c2266s4 = c2266s3;
                                interfaceC2252e2 = interfaceC2252e3;
                                interfaceC2123X = interfaceC2123X2;
                                c2264q = c2264q4;
                                c2266s = c2266s4;
                                r5 = c2264q;
                                interfaceC2123X2 = interfaceC2123X;
                                interfaceC2252e3 = interfaceC2252e2;
                                interfaceC2252e = c2266s;
                                do {
                                    m4740q = r5.m4740q(interfaceC2252e);
                                    if (m4740q == AbstractC2265r.f7573a) {
                                        if (interfaceC2123X2 != null && !interfaceC2123X2.mo4432b()) {
                                            throw ((C2139g0) interfaceC2123X2).m4488w();
                                        }
                                        c2263p.f7558b = r5;
                                        c2263p.f7559c = interfaceC2252e3;
                                        c2263p.f7560d = interfaceC2252e;
                                        c2263p.f7561e = interfaceC2123X2;
                                        c2263p.f7564h = 3;
                                        c2264q4 = r5;
                                        c2266s4 = interfaceC2252e;
                                        if (interfaceC2252e3.mo698a(m4740q, c2263p) == enumC1187a) {
                                            return;
                                        }
                                        interfaceC2252e2 = interfaceC2252e3;
                                        interfaceC2123X = interfaceC2123X2;
                                        c2264q = c2264q4;
                                        c2266s = c2266s4;
                                        r5 = c2264q;
                                        interfaceC2123X2 = interfaceC2123X;
                                        interfaceC2252e3 = interfaceC2252e2;
                                        interfaceC2252e = c2266s;
                                        m4740q = r5.m4740q(interfaceC2252e);
                                        if (m4740q == AbstractC2265r.f7573a) {
                                            c2263p.f7558b = r5;
                                            c2263p.f7559c = interfaceC2252e3;
                                            c2263p.f7560d = interfaceC2252e;
                                            c2263p.f7561e = interfaceC2123X2;
                                            c2263p.f7564h = 2;
                                        }
                                    }
                                } while (r5.m4731f(interfaceC2252e, c2263p) != enumC1187a);
                                return;
                            }
                            interfaceC2252e = c2263p.f7560d;
                            InterfaceC2252e interfaceC2252e4 = c2263p.f7559c;
                            C2264q c2264q5 = c2263p.f7558b;
                            try {
                                AbstractC0730a.m1569P(obj);
                                interfaceC2252e2 = interfaceC2252e4;
                                c2264q = c2264q5;
                                interfaceC2252e = interfaceC2252e;
                            } catch (Throwable th) {
                                th = th;
                                r5 = c2264q5;
                                r5.m4842e(interfaceC2252e);
                                throw th;
                            }
                        }
                        interfaceC2123X = (InterfaceC2123X) c2263p.getContext().get(C2162s.f7083c);
                        c2266s = interfaceC2252e;
                        r5 = c2264q;
                        interfaceC2123X2 = interfaceC2123X;
                        interfaceC2252e3 = interfaceC2252e2;
                        interfaceC2252e = c2266s;
                        do {
                            m4740q = r5.m4740q(interfaceC2252e);
                            if (m4740q == AbstractC2265r.f7573a) {
                            }
                        } while (r5.m4731f(interfaceC2252e, c2263p) != enumC1187a);
                        return;
                    }
                }
                interfaceC2123X = (InterfaceC2123X) c2263p.getContext().get(C2162s.f7083c);
                c2266s = interfaceC2252e;
                r5 = c2264q;
                interfaceC2123X2 = interfaceC2123X;
                interfaceC2252e3 = interfaceC2252e2;
                interfaceC2252e = c2266s;
                do {
                    m4740q = r5.m4740q(interfaceC2252e);
                    if (m4740q == AbstractC2265r.f7573a) {
                    }
                } while (r5.m4731f(interfaceC2252e, c2263p) != enumC1187a);
                return;
            } catch (Throwable th2) {
                r5 = c2264q;
                th = th2;
                r5.m4842e(interfaceC2252e);
                throw th;
            }
            if (i != 0) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
        c2263p = new C2263p(c2264q, interfaceC1170d);
        Object obj2 = c2263p.f7562f;
        enumC1187a = EnumC1187a.f4024b;
        i = c2263p.f7564h;
    }

    @Override // p178w2.InterfaceC2252e
    /* renamed from: a */
    public final Object mo698a(Object obj, InterfaceC1170d interfaceC1170d) {
        int i;
        boolean z2;
        InterfaceC1170d[] interfaceC1170dArr;
        C2262o c2262o;
        InterfaceC1170d[] interfaceC1170dArr2 = AbstractC2302c.f7690a;
        synchronized (this) {
            if (m4738o(obj)) {
                interfaceC1170dArr2 = m4735l(interfaceC1170dArr2);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        for (InterfaceC1170d interfaceC1170d2 : interfaceC1170dArr2) {
            if (interfaceC1170d2 != null) {
                interfaceC1170d2.resumeWith(C0914j.f3069a);
            }
        }
        if (z2) {
            return C0914j.f3069a;
        }
        C2138g c2138g = new C2138g(1, AbstractC0407d.m864S(interfaceC1170d));
        c2138g.m4457r();
        InterfaceC1170d[] interfaceC1170dArr3 = AbstractC2302c.f7690a;
        synchronized (this) {
            try {
                if (m4738o(obj)) {
                    c2138g.resumeWith(C0914j.f3069a);
                    interfaceC1170dArr = m4735l(interfaceC1170dArr3);
                    c2262o = null;
                } else {
                    C2262o c2262o2 = new C2262o(this, this.f7571k + this.f7572l + m4736m(), obj, c2138g);
                    m4734k(c2262o2);
                    this.f7572l++;
                    if (this.f7566f == 0) {
                        interfaceC1170dArr3 = m4735l(interfaceC1170dArr3);
                    }
                    interfaceC1170dArr = interfaceC1170dArr3;
                    c2262o = c2262o2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c2262o != null) {
            c2138g.m4460u(new C2134e(2, c2262o));
        }
        for (InterfaceC1170d interfaceC1170d3 : interfaceC1170dArr) {
            if (interfaceC1170d3 != null) {
                interfaceC1170d3.resumeWith(C0914j.f3069a);
            }
        }
        Object m4456q = c2138g.m4456q();
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        if (m4456q != enumC1187a) {
            m4456q = C0914j.f3069a;
        }
        return m4456q == enumC1187a ? m4456q : C0914j.f3069a;
    }

    @Override // p182x2.AbstractC2301b
    /* renamed from: c */
    public final AbstractC2303d mo4729c() {
        C2266s c2266s = new C2266s();
        c2266s.f7576a = -1L;
        return c2266s;
    }

    @Override // p182x2.AbstractC2301b
    /* renamed from: d */
    public final AbstractC2303d[] mo4730d() {
        return new C2266s[2];
    }

    /* renamed from: f */
    public final Object m4731f(C2266s c2266s, C2263p c2263p) {
        C2138g c2138g = new C2138g(1, AbstractC0407d.m864S(c2263p));
        c2138g.m4457r();
        synchronized (this) {
            if (m4739p(c2266s) < 0) {
                c2266s.f7577b = c2138g;
            } else {
                c2138g.resumeWith(C0914j.f3069a);
            }
        }
        Object m4456q = c2138g.m4456q();
        return m4456q == EnumC1187a.f4024b ? m4456q : C0914j.f3069a;
    }

    /* renamed from: g */
    public final void m4732g() {
        if (this.f7566f != 0 || this.f7572l > 1) {
            Object[] objArr = this.f7568h;
            AbstractC1547i.m3502b(objArr);
            while (this.f7572l > 0) {
                long m4736m = m4736m();
                int i = this.f7571k;
                int i3 = this.f7572l;
                if (objArr[((int) ((m4736m + (i + i3)) - 1)) & (objArr.length - 1)] != AbstractC2265r.f7573a) {
                    return;
                }
                this.f7572l = i3 - 1;
                AbstractC2265r.m4745c(objArr, m4736m() + this.f7571k + this.f7572l, null);
            }
        }
    }

    @Override // p178w2.InterfaceC2251d
    /* renamed from: h */
    public final Object mo1952h(InterfaceC2252e interfaceC2252e, InterfaceC1170d interfaceC1170d) {
        m4728i(this, interfaceC2252e, interfaceC1170d);
        return EnumC1187a.f4024b;
    }

    /* renamed from: j */
    public final void m4733j() {
        AbstractC2303d[] abstractC2303dArr;
        Object[] objArr = this.f7568h;
        AbstractC1547i.m3502b(objArr);
        AbstractC2265r.m4745c(objArr, m4736m(), null);
        this.f7571k--;
        long m4736m = m4736m() + 1;
        if (this.f7569i < m4736m) {
            this.f7569i = m4736m;
        }
        if (this.f7570j < m4736m) {
            if (this.f7688c != 0 && (abstractC2303dArr = this.f7687b) != null) {
                for (AbstractC2303d abstractC2303d : abstractC2303dArr) {
                    if (abstractC2303d != null) {
                        C2266s c2266s = (C2266s) abstractC2303d;
                        long j = c2266s.f7576a;
                        if (j >= 0 && j < m4736m) {
                            c2266s.f7576a = m4736m;
                        }
                    }
                }
            }
            this.f7570j = m4736m;
        }
    }

    /* renamed from: k */
    public final void m4734k(Object obj) {
        int i = this.f7571k + this.f7572l;
        Object[] objArr = this.f7568h;
        if (objArr == null) {
            objArr = m4737n(null, 0, 2);
        } else if (i >= objArr.length) {
            objArr = m4737n(objArr, i, objArr.length * 2);
        }
        AbstractC2265r.m4745c(objArr, m4736m() + i, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.lang.Object[]] */
    /* renamed from: l */
    public final InterfaceC1170d[] m4735l(InterfaceC1170d[] interfaceC1170dArr) {
        AbstractC2303d[] abstractC2303dArr;
        C2266s c2266s;
        C2138g c2138g;
        int length = interfaceC1170dArr.length;
        if (this.f7688c != 0 && (abstractC2303dArr = this.f7687b) != null) {
            int length2 = abstractC2303dArr.length;
            int i = 0;
            interfaceC1170dArr = interfaceC1170dArr;
            while (i < length2) {
                AbstractC2303d abstractC2303d = abstractC2303dArr[i];
                if (abstractC2303d != null && (c2138g = (c2266s = (C2266s) abstractC2303d).f7577b) != null && m4739p(c2266s) >= 0) {
                    int length3 = interfaceC1170dArr.length;
                    interfaceC1170dArr = interfaceC1170dArr;
                    if (length >= length3) {
                        ?? copyOf = Arrays.copyOf(interfaceC1170dArr, Math.max(2, interfaceC1170dArr.length * 2));
                        AbstractC1547i.m3504d("copyOf(...)", copyOf);
                        interfaceC1170dArr = copyOf;
                    }
                    interfaceC1170dArr[length] = c2138g;
                    c2266s.f7577b = null;
                    length++;
                }
                i++;
                interfaceC1170dArr = interfaceC1170dArr;
            }
        }
        return interfaceC1170dArr;
    }

    /* renamed from: m */
    public final long m4736m() {
        return Math.min(this.f7570j, this.f7569i);
    }

    /* renamed from: n */
    public final Object[] m4737n(Object[] objArr, int i, int i3) {
        if (i3 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i3];
        this.f7568h = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long m4736m = m4736m();
        for (int i4 = 0; i4 < i; i4++) {
            long j = i4 + m4736m;
            AbstractC2265r.m4745c(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
        }
        return objArr2;
    }

    /* renamed from: o */
    public final boolean m4738o(Object obj) {
        int i = this.f7688c;
        int i3 = this.f7565e;
        if (i == 0) {
            if (i3 != 0) {
                m4734k(obj);
                int i4 = this.f7571k + 1;
                this.f7571k = i4;
                if (i4 > i3) {
                    m4733j();
                }
                this.f7570j = m4736m() + this.f7571k;
            }
            return true;
        }
        int i5 = this.f7571k;
        int i6 = this.f7566f;
        if (i5 >= i6 && this.f7570j <= this.f7569i) {
            int ordinal = this.f7567g.ordinal();
            if (ordinal == 0) {
                return false;
            }
            if (ordinal == 2) {
                return true;
            }
        }
        m4734k(obj);
        int i7 = this.f7571k + 1;
        this.f7571k = i7;
        if (i7 > i6) {
            m4733j();
        }
        long m4736m = m4736m() + this.f7571k;
        long j = this.f7569i;
        if (((int) (m4736m - j)) > i3) {
            m4741r(j + 1, this.f7570j, m4736m() + this.f7571k, m4736m() + this.f7571k + this.f7572l);
        }
        return true;
    }

    /* renamed from: p */
    public final long m4739p(C2266s c2266s) {
        long j = c2266s.f7576a;
        if (j < m4736m() + this.f7571k) {
            return j;
        }
        if (this.f7566f <= 0 && j <= m4736m() && this.f7572l != 0) {
            return j;
        }
        return -1L;
    }

    /* renamed from: q */
    public final Object m4740q(C2266s c2266s) {
        Object obj;
        InterfaceC1170d[] interfaceC1170dArr = AbstractC2302c.f7690a;
        synchronized (this) {
            try {
                long m4739p = m4739p(c2266s);
                if (m4739p < 0) {
                    obj = AbstractC2265r.f7573a;
                } else {
                    long j = c2266s.f7576a;
                    Object[] objArr = this.f7568h;
                    AbstractC1547i.m3502b(objArr);
                    Object obj2 = objArr[((int) m4739p) & (objArr.length - 1)];
                    if (obj2 instanceof C2262o) {
                        obj2 = ((C2262o) obj2).f7556d;
                    }
                    c2266s.f7576a = m4739p + 1;
                    Object obj3 = obj2;
                    interfaceC1170dArr = m4742s(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC1170d interfaceC1170d : interfaceC1170dArr) {
            if (interfaceC1170d != null) {
                interfaceC1170d.resumeWith(C0914j.f3069a);
            }
        }
        return obj;
    }

    /* renamed from: r */
    public final void m4741r(long j, long j3, long j4, long j5) {
        long min = Math.min(j3, j);
        for (long m4736m = m4736m(); m4736m < min; m4736m++) {
            Object[] objArr = this.f7568h;
            AbstractC1547i.m3502b(objArr);
            AbstractC2265r.m4745c(objArr, m4736m, null);
        }
        this.f7569i = j;
        this.f7570j = j3;
        this.f7571k = (int) (j4 - min);
        this.f7572l = (int) (j5 - j4);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00be  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC1170d[] m4742s(long j) {
        long j3;
        long j4;
        InterfaceC1170d[] interfaceC1170dArr;
        long max;
        Object[] objArr;
        long j5;
        AbstractC2303d[] abstractC2303dArr;
        long j6 = this.f7570j;
        InterfaceC1170d[] interfaceC1170dArr2 = AbstractC2302c.f7690a;
        if (j > j6) {
            return interfaceC1170dArr2;
        }
        long m4736m = m4736m();
        long j7 = this.f7571k + m4736m;
        int i = this.f7566f;
        if (i == 0 && this.f7572l > 0) {
            j7++;
        }
        if (this.f7688c != 0 && (abstractC2303dArr = this.f7687b) != null) {
            for (AbstractC2303d abstractC2303d : abstractC2303dArr) {
                if (abstractC2303d != null) {
                    long j8 = ((C2266s) abstractC2303d).f7576a;
                    if (j8 >= 0 && j8 < j7) {
                        j7 = j8;
                    }
                }
            }
        }
        if (j7 <= this.f7570j) {
            return interfaceC1170dArr2;
        }
        long m4736m2 = m4736m() + this.f7571k;
        int min = this.f7688c > 0 ? Math.min(this.f7572l, i - ((int) (m4736m2 - j7))) : this.f7572l;
        long j9 = this.f7572l + m4736m2;
        C0958p c0958p = AbstractC2265r.f7573a;
        if (min > 0) {
            interfaceC1170dArr2 = new InterfaceC1170d[min];
            Object[] objArr2 = this.f7568h;
            AbstractC1547i.m3502b(objArr2);
            j3 = j7;
            long j10 = m4736m2;
            long j11 = j10;
            int i3 = 0;
            while (j11 < j9) {
                j4 = j9;
                Object obj = objArr2[((int) j11) & (objArr2.length - 1)];
                if (obj != c0958p) {
                    AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter", obj);
                    C2262o c2262o = (C2262o) obj;
                    int i4 = i3 + 1;
                    interfaceC1170dArr2[i3] = c2262o.f7557e;
                    AbstractC2265r.m4745c(objArr2, j11, c0958p);
                    AbstractC2265r.m4745c(objArr2, j10, c2262o.f7556d);
                    j5 = 1;
                    m4736m2 = j10 + 1;
                    if (i4 < min) {
                        j10 = m4736m2;
                        i3 = i4;
                    }
                } else {
                    j5 = 1;
                }
                j11 += j5;
                j9 = j4;
            }
            j4 = j9;
            interfaceC1170dArr = interfaceC1170dArr2;
            m4736m2 = j10;
            int i5 = (int) (m4736m2 - m4736m);
            long j12 = this.f7688c != 0 ? m4736m2 : j3;
            max = Math.max(this.f7569i, m4736m2 - Math.min(this.f7565e, i5));
            if (i == 0 && max < j4) {
                objArr = this.f7568h;
                AbstractC1547i.m3502b(objArr);
                if (AbstractC1547i.m3501a(objArr[((int) max) & (objArr.length - 1)], c0958p)) {
                    m4736m2++;
                    max++;
                }
            }
            m4741r(max, j12, m4736m2, j4);
            m4732g();
            return interfaceC1170dArr.length != 0 ? interfaceC1170dArr : m4735l(interfaceC1170dArr);
        }
        j3 = j7;
        j4 = j9;
        interfaceC1170dArr = interfaceC1170dArr2;
        int i52 = (int) (m4736m2 - m4736m);
        if (this.f7688c != 0) {
        }
        max = Math.max(this.f7569i, m4736m2 - Math.min(this.f7565e, i52));
        if (i == 0) {
            objArr = this.f7568h;
            AbstractC1547i.m3502b(objArr);
            if (AbstractC1547i.m3501a(objArr[((int) max) & (objArr.length - 1)], c0958p)) {
            }
        }
        m4741r(max, j12, m4736m2, j4);
        m4732g();
        if (interfaceC1170dArr.length != 0) {
        }
    }
}
