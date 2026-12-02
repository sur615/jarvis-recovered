package com.google.crypto.tink.shaded.protobuf;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;
import p102c1.AbstractC1184d;
import p135l0.AbstractC1595V;

/* renamed from: com.google.crypto.tink.shaded.protobuf.m */
/* loaded from: classes.dex */
public final class C1275m {

    /* renamed from: a */
    public int f4544a;

    /* renamed from: b */
    public int f4545b;

    /* renamed from: c */
    public int f4546c = 0;

    /* renamed from: d */
    public Object f4547d;

    public C1275m(AbstractC1184d abstractC1184d) {
        AbstractC1229D.m2674a("input", abstractC1184d);
        this.f4547d = abstractC1184d;
        abstractC1184d.f4020b = this;
    }

    /* renamed from: y */
    public static void m2872y(int i) {
        if ((i & 3) != 0) {
            throw C1231F.m2681f();
        }
    }

    /* renamed from: z */
    public static void m2873z(int i) {
        if ((i & 7) != 0) {
            throw C1231F.m2681f();
        }
    }

    /* renamed from: a */
    public void m2874a(int i, int i3) {
        if (i < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i4 = this.f4546c;
        int i5 = i4 * 2;
        int[] iArr = (int[]) this.f4547d;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.f4547d = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i5 >= iArr.length) {
            int[] iArr3 = new int[i4 * 4];
            this.f4547d = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = (int[]) this.f4547d;
        iArr4[i5] = i;
        iArr4[i5 + 1] = i3;
        this.f4546c++;
    }

    /* renamed from: b */
    public void m2875b(RecyclerView recyclerView, boolean z2) {
        this.f4546c = 0;
        int[] iArr = (int[]) this.f4547d;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        AbstractC1595V abstractC1595V = recyclerView.f3767o;
        if (recyclerView.f3765n == null || abstractC1595V == null || !abstractC1595V.f5686i) {
            return;
        }
        if (z2) {
            if (!recyclerView.f3749f.m3609j()) {
                abstractC1595V.mo2324i(recyclerView.f3765n.mo2621a(), this);
            }
        } else if (!recyclerView.m2352N()) {
            abstractC1595V.mo2323h(this.f4544a, this.f4545b, recyclerView.f3754h0, this);
        }
        int i = this.f4546c;
        if (i > abstractC1595V.f5687j) {
            abstractC1595V.f5687j = i;
            abstractC1595V.f5688k = z2;
            recyclerView.f3745d.m3633m();
        }
    }

    /* renamed from: c */
    public int m2876c() {
        int i = this.f4546c;
        if (i != 0) {
            this.f4544a = i;
            this.f4546c = 0;
        } else {
            this.f4544a = ((AbstractC1184d) this.f4547d).mo2518B();
        }
        int i3 = this.f4544a;
        if (i3 == 0 || i3 == this.f4545b) {
            return Integer.MAX_VALUE;
        }
        return i3 >>> 3;
    }

    /* renamed from: d */
    public void m2877d(Object obj, InterfaceC1262f0 interfaceC1262f0, C1285r c1285r) {
        int i = this.f4545b;
        this.f4545b = ((this.f4544a >>> 3) << 3) | 4;
        try {
            interfaceC1262f0.mo2756c(obj, this, c1285r);
            if (this.f4544a == this.f4545b) {
            } else {
                throw C1231F.m2681f();
            }
        } finally {
            this.f4545b = i;
        }
    }

    /* renamed from: e */
    public void m2878e(Object obj, InterfaceC1262f0 interfaceC1262f0, C1285r c1285r) {
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        int mo2519C = abstractC1184d.mo2519C();
        if (abstractC1184d.f4019a >= 100) {
            throw new C1231F("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int mo2527l = abstractC1184d.mo2527l(mo2519C);
        abstractC1184d.f4019a++;
        interfaceC1262f0.mo2756c(obj, this, c1285r);
        abstractC1184d.mo2522b(0);
        abstractC1184d.f4019a--;
        abstractC1184d.mo2525j(mo2527l);
    }

    /* renamed from: f */
    public void m2879f(List list) {
        int mo2518B;
        int mo2518B2;
        boolean z2 = list instanceof AbstractC1259e;
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        if (!z2) {
            int i = this.f4544a & 7;
            if (i == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC1184d.mo2528m()));
                    if (abstractC1184d.mo2524g()) {
                        return;
                    } else {
                        mo2518B = abstractC1184d.mo2518B();
                    }
                } while (mo2518B == this.f4544a);
                this.f4546c = mo2518B;
                return;
            }
            if (i != 2) {
                throw C1231F.m2678c();
            }
            int mo2523f = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
            do {
                list.add(Boolean.valueOf(abstractC1184d.mo2528m()));
            } while (abstractC1184d.mo2523f() < mo2523f);
            m2896w(mo2523f);
            return;
        }
        AbstractC1259e abstractC1259e = (AbstractC1259e) list;
        int i3 = this.f4544a & 7;
        if (i3 == 0) {
            do {
                abstractC1259e.m2787h(abstractC1184d.mo2528m());
                if (abstractC1184d.mo2524g()) {
                    return;
                } else {
                    mo2518B2 = abstractC1184d.mo2518B();
                }
            } while (mo2518B2 == this.f4544a);
            this.f4546c = mo2518B2;
            return;
        }
        if (i3 != 2) {
            throw C1231F.m2678c();
        }
        int mo2523f2 = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
        do {
            abstractC1259e.m2787h(abstractC1184d.mo2528m());
        } while (abstractC1184d.mo2523f() < mo2523f2);
        m2896w(mo2523f2);
    }

    /* renamed from: g */
    public AbstractC1269j m2880g() {
        m2897x(2);
        return ((AbstractC1184d) this.f4547d).mo2529n();
    }

    /* renamed from: h */
    public void m2881h(List list) {
        int mo2518B;
        if ((this.f4544a & 7) != 2) {
            throw C1231F.m2678c();
        }
        do {
            list.add(m2880g());
            AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
            if (abstractC1184d.mo2524g()) {
                return;
            } else {
                mo2518B = abstractC1184d.mo2518B();
            }
        } while (mo2518B == this.f4544a);
        this.f4546c = mo2518B;
    }

    /* renamed from: i */
    public void m2882i(List list) {
        int mo2518B;
        int mo2518B2;
        boolean z2 = list instanceof AbstractC1281p;
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        if (!z2) {
            int i = this.f4544a & 7;
            if (i == 1) {
                do {
                    list.add(Double.valueOf(abstractC1184d.mo2530o()));
                    if (abstractC1184d.mo2524g()) {
                        return;
                    } else {
                        mo2518B = abstractC1184d.mo2518B();
                    }
                } while (mo2518B == this.f4544a);
                this.f4546c = mo2518B;
                return;
            }
            if (i != 2) {
                throw C1231F.m2678c();
            }
            int mo2519C = abstractC1184d.mo2519C();
            m2873z(mo2519C);
            int mo2523f = abstractC1184d.mo2523f() + mo2519C;
            do {
                list.add(Double.valueOf(abstractC1184d.mo2530o()));
            } while (abstractC1184d.mo2523f() < mo2523f);
            return;
        }
        AbstractC1281p abstractC1281p = (AbstractC1281p) list;
        int i3 = this.f4544a & 7;
        if (i3 == 1) {
            do {
                abstractC1281p.m2942h(abstractC1184d.mo2530o());
                if (abstractC1184d.mo2524g()) {
                    return;
                } else {
                    mo2518B2 = abstractC1184d.mo2518B();
                }
            } while (mo2518B2 == this.f4544a);
            this.f4546c = mo2518B2;
            return;
        }
        if (i3 != 2) {
            throw C1231F.m2678c();
        }
        int mo2519C2 = abstractC1184d.mo2519C();
        m2873z(mo2519C2);
        int mo2523f2 = abstractC1184d.mo2523f() + mo2519C2;
        do {
            abstractC1281p.m2942h(abstractC1184d.mo2530o());
        } while (abstractC1184d.mo2523f() < mo2523f2);
    }

    /* renamed from: j */
    public void m2883j(List list) {
        int mo2518B;
        int mo2518B2;
        boolean z2 = list instanceof AbstractC1226A;
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        if (!z2) {
            int i = this.f4544a & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1184d.mo2531p()));
                    if (abstractC1184d.mo2524g()) {
                        return;
                    } else {
                        mo2518B = abstractC1184d.mo2518B();
                    }
                } while (mo2518B == this.f4544a);
                this.f4546c = mo2518B;
                return;
            }
            if (i != 2) {
                throw C1231F.m2678c();
            }
            int mo2523f = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
            do {
                list.add(Integer.valueOf(abstractC1184d.mo2531p()));
            } while (abstractC1184d.mo2523f() < mo2523f);
            m2896w(mo2523f);
            return;
        }
        AbstractC1226A abstractC1226A = (AbstractC1226A) list;
        int i3 = this.f4544a & 7;
        if (i3 == 0) {
            do {
                abstractC1226A.m2671h(abstractC1184d.mo2531p());
                if (abstractC1184d.mo2524g()) {
                    return;
                } else {
                    mo2518B2 = abstractC1184d.mo2518B();
                }
            } while (mo2518B2 == this.f4544a);
            this.f4546c = mo2518B2;
            return;
        }
        if (i3 != 2) {
            throw C1231F.m2678c();
        }
        int mo2523f2 = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
        do {
            abstractC1226A.m2671h(abstractC1184d.mo2531p());
        } while (abstractC1184d.mo2523f() < mo2523f2);
        m2896w(mo2523f2);
    }

    /* renamed from: k */
    public void m2884k(List list) {
        int mo2518B;
        int mo2518B2;
        boolean z2 = list instanceof AbstractC1226A;
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        if (!z2) {
            int i = this.f4544a & 7;
            if (i == 2) {
                int mo2519C = abstractC1184d.mo2519C();
                m2872y(mo2519C);
                int mo2523f = abstractC1184d.mo2523f() + mo2519C;
                do {
                    list.add(Integer.valueOf(abstractC1184d.mo2532q()));
                } while (abstractC1184d.mo2523f() < mo2523f);
                return;
            }
            if (i != 5) {
                throw C1231F.m2678c();
            }
            do {
                list.add(Integer.valueOf(abstractC1184d.mo2532q()));
                if (abstractC1184d.mo2524g()) {
                    return;
                } else {
                    mo2518B = abstractC1184d.mo2518B();
                }
            } while (mo2518B == this.f4544a);
            this.f4546c = mo2518B;
            return;
        }
        AbstractC1226A abstractC1226A = (AbstractC1226A) list;
        int i3 = this.f4544a & 7;
        if (i3 == 2) {
            int mo2519C2 = abstractC1184d.mo2519C();
            m2872y(mo2519C2);
            int mo2523f2 = abstractC1184d.mo2523f() + mo2519C2;
            do {
                abstractC1226A.m2671h(abstractC1184d.mo2532q());
            } while (abstractC1184d.mo2523f() < mo2523f2);
            return;
        }
        if (i3 != 5) {
            throw C1231F.m2678c();
        }
        do {
            abstractC1226A.m2671h(abstractC1184d.mo2532q());
            if (abstractC1184d.mo2524g()) {
                return;
            } else {
                mo2518B2 = abstractC1184d.mo2518B();
            }
        } while (mo2518B2 == this.f4544a);
        this.f4546c = mo2518B2;
    }

    /* renamed from: l */
    public void m2885l(List list) {
        int mo2518B;
        int mo2518B2;
        boolean z2 = list instanceof AbstractC1238M;
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        if (!z2) {
            int i = this.f4544a & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(abstractC1184d.mo2533r()));
                    if (abstractC1184d.mo2524g()) {
                        return;
                    } else {
                        mo2518B = abstractC1184d.mo2518B();
                    }
                } while (mo2518B == this.f4544a);
                this.f4546c = mo2518B;
                return;
            }
            if (i != 2) {
                throw C1231F.m2678c();
            }
            int mo2519C = abstractC1184d.mo2519C();
            m2873z(mo2519C);
            int mo2523f = abstractC1184d.mo2523f() + mo2519C;
            do {
                list.add(Long.valueOf(abstractC1184d.mo2533r()));
            } while (abstractC1184d.mo2523f() < mo2523f);
            return;
        }
        AbstractC1238M abstractC1238M = (AbstractC1238M) list;
        int i3 = this.f4544a & 7;
        if (i3 == 1) {
            do {
                abstractC1238M.m2691h(abstractC1184d.mo2533r());
                if (abstractC1184d.mo2524g()) {
                    return;
                } else {
                    mo2518B2 = abstractC1184d.mo2518B();
                }
            } while (mo2518B2 == this.f4544a);
            this.f4546c = mo2518B2;
            return;
        }
        if (i3 != 2) {
            throw C1231F.m2678c();
        }
        int mo2519C2 = abstractC1184d.mo2519C();
        m2873z(mo2519C2);
        int mo2523f2 = abstractC1184d.mo2523f() + mo2519C2;
        do {
            abstractC1238M.m2691h(abstractC1184d.mo2533r());
        } while (abstractC1184d.mo2523f() < mo2523f2);
    }

    /* renamed from: m */
    public void m2886m(List list) {
        int mo2518B;
        int mo2518B2;
        boolean z2 = list instanceof AbstractC1293v;
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        if (!z2) {
            int i = this.f4544a & 7;
            if (i == 2) {
                int mo2519C = abstractC1184d.mo2519C();
                m2872y(mo2519C);
                int mo2523f = abstractC1184d.mo2523f() + mo2519C;
                do {
                    list.add(Float.valueOf(abstractC1184d.mo2534s()));
                } while (abstractC1184d.mo2523f() < mo2523f);
                return;
            }
            if (i != 5) {
                throw C1231F.m2678c();
            }
            do {
                list.add(Float.valueOf(abstractC1184d.mo2534s()));
                if (abstractC1184d.mo2524g()) {
                    return;
                } else {
                    mo2518B = abstractC1184d.mo2518B();
                }
            } while (mo2518B == this.f4544a);
            this.f4546c = mo2518B;
            return;
        }
        AbstractC1293v abstractC1293v = (AbstractC1293v) list;
        int i3 = this.f4544a & 7;
        if (i3 == 2) {
            int mo2519C2 = abstractC1184d.mo2519C();
            m2872y(mo2519C2);
            int mo2523f2 = abstractC1184d.mo2523f() + mo2519C2;
            do {
                abstractC1293v.m2983h(abstractC1184d.mo2534s());
            } while (abstractC1184d.mo2523f() < mo2523f2);
            return;
        }
        if (i3 != 5) {
            throw C1231F.m2678c();
        }
        do {
            abstractC1293v.m2983h(abstractC1184d.mo2534s());
            if (abstractC1184d.mo2524g()) {
                return;
            } else {
                mo2518B2 = abstractC1184d.mo2518B();
            }
        } while (mo2518B2 == this.f4544a);
        this.f4546c = mo2518B2;
    }

    /* renamed from: n */
    public void m2887n(List list) {
        int mo2518B;
        int mo2518B2;
        boolean z2 = list instanceof AbstractC1226A;
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        if (!z2) {
            int i = this.f4544a & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1184d.mo2535t()));
                    if (abstractC1184d.mo2524g()) {
                        return;
                    } else {
                        mo2518B = abstractC1184d.mo2518B();
                    }
                } while (mo2518B == this.f4544a);
                this.f4546c = mo2518B;
                return;
            }
            if (i != 2) {
                throw C1231F.m2678c();
            }
            int mo2523f = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
            do {
                list.add(Integer.valueOf(abstractC1184d.mo2535t()));
            } while (abstractC1184d.mo2523f() < mo2523f);
            m2896w(mo2523f);
            return;
        }
        AbstractC1226A abstractC1226A = (AbstractC1226A) list;
        int i3 = this.f4544a & 7;
        if (i3 == 0) {
            do {
                abstractC1226A.m2671h(abstractC1184d.mo2535t());
                if (abstractC1184d.mo2524g()) {
                    return;
                } else {
                    mo2518B2 = abstractC1184d.mo2518B();
                }
            } while (mo2518B2 == this.f4544a);
            this.f4546c = mo2518B2;
            return;
        }
        if (i3 != 2) {
            throw C1231F.m2678c();
        }
        int mo2523f2 = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
        do {
            abstractC1226A.m2671h(abstractC1184d.mo2535t());
        } while (abstractC1184d.mo2523f() < mo2523f2);
        m2896w(mo2523f2);
    }

    /* renamed from: o */
    public void m2888o(List list) {
        int mo2518B;
        int mo2518B2;
        boolean z2 = list instanceof AbstractC1238M;
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        if (!z2) {
            int i = this.f4544a & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(abstractC1184d.mo2536u()));
                    if (abstractC1184d.mo2524g()) {
                        return;
                    } else {
                        mo2518B = abstractC1184d.mo2518B();
                    }
                } while (mo2518B == this.f4544a);
                this.f4546c = mo2518B;
                return;
            }
            if (i != 2) {
                throw C1231F.m2678c();
            }
            int mo2523f = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
            do {
                list.add(Long.valueOf(abstractC1184d.mo2536u()));
            } while (abstractC1184d.mo2523f() < mo2523f);
            m2896w(mo2523f);
            return;
        }
        AbstractC1238M abstractC1238M = (AbstractC1238M) list;
        int i3 = this.f4544a & 7;
        if (i3 == 0) {
            do {
                abstractC1238M.m2691h(abstractC1184d.mo2536u());
                if (abstractC1184d.mo2524g()) {
                    return;
                } else {
                    mo2518B2 = abstractC1184d.mo2518B();
                }
            } while (mo2518B2 == this.f4544a);
            this.f4546c = mo2518B2;
            return;
        }
        if (i3 != 2) {
            throw C1231F.m2678c();
        }
        int mo2523f2 = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
        do {
            abstractC1238M.m2691h(abstractC1184d.mo2536u());
        } while (abstractC1184d.mo2523f() < mo2523f2);
        m2896w(mo2523f2);
    }

    /* renamed from: p */
    public void m2889p(List list) {
        int mo2518B;
        int mo2518B2;
        boolean z2 = list instanceof AbstractC1226A;
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        if (!z2) {
            int i = this.f4544a & 7;
            if (i == 2) {
                int mo2519C = abstractC1184d.mo2519C();
                m2872y(mo2519C);
                int mo2523f = abstractC1184d.mo2523f() + mo2519C;
                do {
                    list.add(Integer.valueOf(abstractC1184d.mo2537v()));
                } while (abstractC1184d.mo2523f() < mo2523f);
                return;
            }
            if (i != 5) {
                throw C1231F.m2678c();
            }
            do {
                list.add(Integer.valueOf(abstractC1184d.mo2537v()));
                if (abstractC1184d.mo2524g()) {
                    return;
                } else {
                    mo2518B = abstractC1184d.mo2518B();
                }
            } while (mo2518B == this.f4544a);
            this.f4546c = mo2518B;
            return;
        }
        AbstractC1226A abstractC1226A = (AbstractC1226A) list;
        int i3 = this.f4544a & 7;
        if (i3 == 2) {
            int mo2519C2 = abstractC1184d.mo2519C();
            m2872y(mo2519C2);
            int mo2523f2 = abstractC1184d.mo2523f() + mo2519C2;
            do {
                abstractC1226A.m2671h(abstractC1184d.mo2537v());
            } while (abstractC1184d.mo2523f() < mo2523f2);
            return;
        }
        if (i3 != 5) {
            throw C1231F.m2678c();
        }
        do {
            abstractC1226A.m2671h(abstractC1184d.mo2537v());
            if (abstractC1184d.mo2524g()) {
                return;
            } else {
                mo2518B2 = abstractC1184d.mo2518B();
            }
        } while (mo2518B2 == this.f4544a);
        this.f4546c = mo2518B2;
    }

    /* renamed from: q */
    public void m2890q(List list) {
        int mo2518B;
        int mo2518B2;
        boolean z2 = list instanceof AbstractC1238M;
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        if (!z2) {
            int i = this.f4544a & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(abstractC1184d.mo2538w()));
                    if (abstractC1184d.mo2524g()) {
                        return;
                    } else {
                        mo2518B = abstractC1184d.mo2518B();
                    }
                } while (mo2518B == this.f4544a);
                this.f4546c = mo2518B;
                return;
            }
            if (i != 2) {
                throw C1231F.m2678c();
            }
            int mo2519C = abstractC1184d.mo2519C();
            m2873z(mo2519C);
            int mo2523f = abstractC1184d.mo2523f() + mo2519C;
            do {
                list.add(Long.valueOf(abstractC1184d.mo2538w()));
            } while (abstractC1184d.mo2523f() < mo2523f);
            return;
        }
        AbstractC1238M abstractC1238M = (AbstractC1238M) list;
        int i3 = this.f4544a & 7;
        if (i3 == 1) {
            do {
                abstractC1238M.m2691h(abstractC1184d.mo2538w());
                if (abstractC1184d.mo2524g()) {
                    return;
                } else {
                    mo2518B2 = abstractC1184d.mo2518B();
                }
            } while (mo2518B2 == this.f4544a);
            this.f4546c = mo2518B2;
            return;
        }
        if (i3 != 2) {
            throw C1231F.m2678c();
        }
        int mo2519C2 = abstractC1184d.mo2519C();
        m2873z(mo2519C2);
        int mo2523f2 = abstractC1184d.mo2523f() + mo2519C2;
        do {
            abstractC1238M.m2691h(abstractC1184d.mo2538w());
        } while (abstractC1184d.mo2523f() < mo2523f2);
    }

    /* renamed from: r */
    public void m2891r(List list) {
        int mo2518B;
        int mo2518B2;
        boolean z2 = list instanceof AbstractC1226A;
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        if (!z2) {
            int i = this.f4544a & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1184d.mo2539x()));
                    if (abstractC1184d.mo2524g()) {
                        return;
                    } else {
                        mo2518B = abstractC1184d.mo2518B();
                    }
                } while (mo2518B == this.f4544a);
                this.f4546c = mo2518B;
                return;
            }
            if (i != 2) {
                throw C1231F.m2678c();
            }
            int mo2523f = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
            do {
                list.add(Integer.valueOf(abstractC1184d.mo2539x()));
            } while (abstractC1184d.mo2523f() < mo2523f);
            m2896w(mo2523f);
            return;
        }
        AbstractC1226A abstractC1226A = (AbstractC1226A) list;
        int i3 = this.f4544a & 7;
        if (i3 == 0) {
            do {
                abstractC1226A.m2671h(abstractC1184d.mo2539x());
                if (abstractC1184d.mo2524g()) {
                    return;
                } else {
                    mo2518B2 = abstractC1184d.mo2518B();
                }
            } while (mo2518B2 == this.f4544a);
            this.f4546c = mo2518B2;
            return;
        }
        if (i3 != 2) {
            throw C1231F.m2678c();
        }
        int mo2523f2 = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
        do {
            abstractC1226A.m2671h(abstractC1184d.mo2539x());
        } while (abstractC1184d.mo2523f() < mo2523f2);
        m2896w(mo2523f2);
    }

    /* renamed from: s */
    public void m2892s(List list) {
        int mo2518B;
        int mo2518B2;
        boolean z2 = list instanceof AbstractC1238M;
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        if (!z2) {
            int i = this.f4544a & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(abstractC1184d.mo2540y()));
                    if (abstractC1184d.mo2524g()) {
                        return;
                    } else {
                        mo2518B = abstractC1184d.mo2518B();
                    }
                } while (mo2518B == this.f4544a);
                this.f4546c = mo2518B;
                return;
            }
            if (i != 2) {
                throw C1231F.m2678c();
            }
            int mo2523f = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
            do {
                list.add(Long.valueOf(abstractC1184d.mo2540y()));
            } while (abstractC1184d.mo2523f() < mo2523f);
            m2896w(mo2523f);
            return;
        }
        AbstractC1238M abstractC1238M = (AbstractC1238M) list;
        int i3 = this.f4544a & 7;
        if (i3 == 0) {
            do {
                abstractC1238M.m2691h(abstractC1184d.mo2540y());
                if (abstractC1184d.mo2524g()) {
                    return;
                } else {
                    mo2518B2 = abstractC1184d.mo2518B();
                }
            } while (mo2518B2 == this.f4544a);
            this.f4546c = mo2518B2;
            return;
        }
        if (i3 != 2) {
            throw C1231F.m2678c();
        }
        int mo2523f2 = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
        do {
            abstractC1238M.m2691h(abstractC1184d.mo2540y());
        } while (abstractC1184d.mo2523f() < mo2523f2);
        m2896w(mo2523f2);
    }

    /* renamed from: t */
    public void m2893t(List list, boolean z2) {
        String mo2541z;
        int mo2518B;
        int mo2518B2;
        if ((this.f4544a & 7) != 2) {
            throw C1231F.m2678c();
        }
        boolean z3 = list instanceof InterfaceC1234I;
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        if (z3 && !z2) {
            InterfaceC1234I interfaceC1234I = (InterfaceC1234I) list;
            do {
                interfaceC1234I.mo2686e(m2880g());
                if (abstractC1184d.mo2524g()) {
                    return;
                } else {
                    mo2518B2 = abstractC1184d.mo2518B();
                }
            } while (mo2518B2 == this.f4544a);
            this.f4546c = mo2518B2;
            return;
        }
        do {
            if (z2) {
                m2897x(2);
                mo2541z = abstractC1184d.mo2517A();
            } else {
                m2897x(2);
                mo2541z = abstractC1184d.mo2541z();
            }
            list.add(mo2541z);
            if (abstractC1184d.mo2524g()) {
                return;
            } else {
                mo2518B = abstractC1184d.mo2518B();
            }
        } while (mo2518B == this.f4544a);
        this.f4546c = mo2518B;
    }

    /* renamed from: u */
    public void m2894u(List list) {
        int mo2518B;
        int mo2518B2;
        boolean z2 = list instanceof AbstractC1226A;
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        if (!z2) {
            int i = this.f4544a & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1184d.mo2519C()));
                    if (abstractC1184d.mo2524g()) {
                        return;
                    } else {
                        mo2518B = abstractC1184d.mo2518B();
                    }
                } while (mo2518B == this.f4544a);
                this.f4546c = mo2518B;
                return;
            }
            if (i != 2) {
                throw C1231F.m2678c();
            }
            int mo2523f = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
            do {
                list.add(Integer.valueOf(abstractC1184d.mo2519C()));
            } while (abstractC1184d.mo2523f() < mo2523f);
            m2896w(mo2523f);
            return;
        }
        AbstractC1226A abstractC1226A = (AbstractC1226A) list;
        int i3 = this.f4544a & 7;
        if (i3 == 0) {
            do {
                abstractC1226A.m2671h(abstractC1184d.mo2519C());
                if (abstractC1184d.mo2524g()) {
                    return;
                } else {
                    mo2518B2 = abstractC1184d.mo2518B();
                }
            } while (mo2518B2 == this.f4544a);
            this.f4546c = mo2518B2;
            return;
        }
        if (i3 != 2) {
            throw C1231F.m2678c();
        }
        int mo2523f2 = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
        do {
            abstractC1226A.m2671h(abstractC1184d.mo2519C());
        } while (abstractC1184d.mo2523f() < mo2523f2);
        m2896w(mo2523f2);
    }

    /* renamed from: v */
    public void m2895v(List list) {
        int mo2518B;
        int mo2518B2;
        boolean z2 = list instanceof AbstractC1238M;
        AbstractC1184d abstractC1184d = (AbstractC1184d) this.f4547d;
        if (!z2) {
            int i = this.f4544a & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(abstractC1184d.mo2520D()));
                    if (abstractC1184d.mo2524g()) {
                        return;
                    } else {
                        mo2518B = abstractC1184d.mo2518B();
                    }
                } while (mo2518B == this.f4544a);
                this.f4546c = mo2518B;
                return;
            }
            if (i != 2) {
                throw C1231F.m2678c();
            }
            int mo2523f = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
            do {
                list.add(Long.valueOf(abstractC1184d.mo2520D()));
            } while (abstractC1184d.mo2523f() < mo2523f);
            m2896w(mo2523f);
            return;
        }
        AbstractC1238M abstractC1238M = (AbstractC1238M) list;
        int i3 = this.f4544a & 7;
        if (i3 == 0) {
            do {
                abstractC1238M.m2691h(abstractC1184d.mo2520D());
                if (abstractC1184d.mo2524g()) {
                    return;
                } else {
                    mo2518B2 = abstractC1184d.mo2518B();
                }
            } while (mo2518B2 == this.f4544a);
            this.f4546c = mo2518B2;
            return;
        }
        if (i3 != 2) {
            throw C1231F.m2678c();
        }
        int mo2523f2 = abstractC1184d.mo2523f() + abstractC1184d.mo2519C();
        do {
            abstractC1238M.m2691h(abstractC1184d.mo2520D());
        } while (abstractC1184d.mo2523f() < mo2523f2);
        m2896w(mo2523f2);
    }

    /* renamed from: w */
    public void m2896w(int i) {
        if (((AbstractC1184d) this.f4547d).mo2523f() != i) {
            throw C1231F.m2682g();
        }
    }

    /* renamed from: x */
    public void m2897x(int i) {
        if ((this.f4544a & 7) != i) {
            throw C1231F.m2678c();
        }
    }
}
