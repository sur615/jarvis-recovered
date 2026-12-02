package p135l0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p011C2.C0121h;
import p026G1.C0247h;
import p051O.C0483c;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p116g.AbstractC1399a;
import p141n.AbstractC1843l0;
import p141n.C1856s;

/* renamed from: l0.b */
/* loaded from: classes.dex */
public final class C1602b {

    /* renamed from: a */
    public int f5708a;

    /* renamed from: b */
    public final Object f5709b;

    /* renamed from: c */
    public final Object f5710c;

    /* renamed from: d */
    public Object f5711d;

    /* renamed from: e */
    public Object f5712e;

    /* renamed from: f */
    public Object f5713f;

    public C1602b(View view) {
        this.f5708a = -1;
        this.f5709b = view;
        this.f5710c = C1856s.m4113a();
    }

    /* renamed from: a */
    public void m3600a() {
        View view = (View) this.f5709b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((C0121h) this.f5711d) != null) {
                if (((C0121h) this.f5713f) == null) {
                    this.f5713f = new C0121h();
                }
                C0121h c0121h = (C0121h) this.f5713f;
                c0121h.f443c = null;
                c0121h.f442b = false;
                c0121h.f444d = null;
                c0121h.f441a = false;
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                ColorStateList m1148g = AbstractC0510E.m1148g(view);
                if (m1148g != null) {
                    c0121h.f442b = true;
                    c0121h.f443c = m1148g;
                }
                PorterDuff.Mode m1149h = AbstractC0510E.m1149h(view);
                if (m1149h != null) {
                    c0121h.f441a = true;
                    c0121h.f444d = m1149h;
                }
                if (c0121h.f442b || c0121h.f441a) {
                    C1856s.m4116e(background, c0121h, view.getDrawableState());
                    return;
                }
            }
            C0121h c0121h2 = (C0121h) this.f5712e;
            if (c0121h2 != null) {
                C1856s.m4116e(background, c0121h2, view.getDrawableState());
                return;
            }
            C0121h c0121h3 = (C0121h) this.f5711d;
            if (c0121h3 != null) {
                C1856s.m4116e(background, c0121h3, view.getDrawableState());
            }
        }
    }

    /* renamed from: b */
    public boolean m3601b(int i) {
        ArrayList arrayList = (ArrayList) this.f5711d;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C1600a c1600a = (C1600a) arrayList.get(i3);
            int i4 = c1600a.f5701a;
            if (i4 == 8) {
                if (m3606g(c1600a.f5704d, i3 + 1) == i) {
                    return true;
                }
            } else if (i4 == 1) {
                int i5 = c1600a.f5702b;
                int i6 = c1600a.f5704d + i5;
                while (i5 < i6) {
                    if (m3606g(i5, i3 + 1) == i) {
                        return true;
                    }
                    i5++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: c */
    public void m3602c() {
        ArrayList arrayList = (ArrayList) this.f5711d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((C1586L) this.f5712e).m3544a((C1600a) arrayList.get(i));
        }
        m3616q(arrayList);
        this.f5708a = 0;
    }

    /* renamed from: d */
    public void m3603d() {
        m3602c();
        ArrayList arrayList = (ArrayList) this.f5710c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C1600a c1600a = (C1600a) arrayList.get(i);
            int i3 = c1600a.f5701a;
            C1586L c1586l = (C1586L) this.f5712e;
            if (i3 == 1) {
                c1586l.m3544a(c1600a);
                c1586l.m3547d(c1600a.f5702b, c1600a.f5704d);
            } else if (i3 == 2) {
                c1586l.m3544a(c1600a);
                int i4 = c1600a.f5702b;
                int i5 = c1600a.f5704d;
                RecyclerView recyclerView = c1586l.f5662a;
                recyclerView.m2356R(i4, i5, true);
                recyclerView.f3760k0 = true;
                recyclerView.f3754h0.f5760c += i5;
            } else if (i3 == 4) {
                c1586l.m3544a(c1600a);
                c1586l.m3546c(c1600a.f5702b, c1600a.f5704d, c1600a.f5703c);
            } else if (i3 == 8) {
                c1586l.m3544a(c1600a);
                c1586l.m3548e(c1600a.f5702b, c1600a.f5704d);
            }
        }
        m3616q(arrayList);
        this.f5708a = 0;
    }

    /* renamed from: e */
    public void m3604e(C1600a c1600a) {
        int i;
        C0483c c0483c;
        int i3 = c1600a.f5701a;
        if (i3 == 1 || i3 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int m3620u = m3620u(c1600a.f5702b, i3);
        int i4 = c1600a.f5702b;
        int i5 = c1600a.f5701a;
        if (i5 == 2) {
            i = 0;
        } else {
            if (i5 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + c1600a);
            }
            i = 1;
        }
        int i6 = 1;
        int i7 = 1;
        while (true) {
            int i8 = c1600a.f5704d;
            c0483c = (C0483c) this.f5709b;
            if (i6 >= i8) {
                break;
            }
            int m3620u2 = m3620u((i * i6) + c1600a.f5702b, c1600a.f5701a);
            int i9 = c1600a.f5701a;
            if (i9 == 2 ? m3620u2 != m3620u : !(i9 == 4 && m3620u2 == m3620u + 1)) {
                C1600a m3611l = m3611l(c1600a.f5703c, i9, m3620u, i7);
                m3605f(m3611l, i4);
                m3611l.f5703c = null;
                c0483c.mo1091c(m3611l);
                if (c1600a.f5701a == 4) {
                    i4 += i7;
                }
                i7 = 1;
                m3620u = m3620u2;
            } else {
                i7++;
            }
            i6++;
        }
        Object obj = c1600a.f5703c;
        c1600a.f5703c = null;
        c0483c.mo1091c(c1600a);
        if (i7 > 0) {
            C1600a m3611l2 = m3611l(obj, c1600a.f5701a, m3620u, i7);
            m3605f(m3611l2, i4);
            m3611l2.f5703c = null;
            c0483c.mo1091c(m3611l2);
        }
    }

    /* renamed from: f */
    public void m3605f(C1600a c1600a, int i) {
        C1586L c1586l = (C1586L) this.f5712e;
        c1586l.m3544a(c1600a);
        int i3 = c1600a.f5701a;
        if (i3 != 2) {
            if (i3 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            c1586l.m3546c(i, c1600a.f5704d, c1600a.f5703c);
        } else {
            int i4 = c1600a.f5704d;
            RecyclerView recyclerView = c1586l.f5662a;
            recyclerView.m2356R(i, i4, true);
            recyclerView.f3760k0 = true;
            recyclerView.f3754h0.f5760c += i4;
        }
    }

    /* renamed from: g */
    public int m3606g(int i, int i3) {
        ArrayList arrayList = (ArrayList) this.f5711d;
        int size = arrayList.size();
        while (i3 < size) {
            C1600a c1600a = (C1600a) arrayList.get(i3);
            int i4 = c1600a.f5701a;
            if (i4 == 8) {
                int i5 = c1600a.f5702b;
                if (i5 == i) {
                    i = c1600a.f5704d;
                } else {
                    if (i5 < i) {
                        i--;
                    }
                    if (c1600a.f5704d <= i) {
                        i++;
                    }
                }
            } else {
                int i6 = c1600a.f5702b;
                if (i6 > i) {
                    continue;
                } else if (i4 == 2) {
                    int i7 = c1600a.f5704d;
                    if (i < i6 + i7) {
                        return -1;
                    }
                    i -= i7;
                } else if (i4 == 1) {
                    i += c1600a.f5704d;
                }
            }
            i3++;
        }
        return i;
    }

    /* renamed from: h */
    public ColorStateList m3607h() {
        C0121h c0121h = (C0121h) this.f5712e;
        if (c0121h != null) {
            return (ColorStateList) c0121h.f443c;
        }
        return null;
    }

    /* renamed from: i */
    public PorterDuff.Mode m3608i() {
        C0121h c0121h = (C0121h) this.f5712e;
        if (c0121h != null) {
            return (PorterDuff.Mode) c0121h.f444d;
        }
        return null;
    }

    /* renamed from: j */
    public boolean m3609j() {
        return ((ArrayList) this.f5710c).size() > 0;
    }

    /* renamed from: k */
    public void m3610k(AttributeSet attributeSet, int i) {
        ColorStateList m4038f;
        View view = (View) this.f5709b;
        Context context = view.getContext();
        int[] iArr = AbstractC1399a.f5128z;
        C0247h m589t = C0247h.m589t(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) m589t.f886c;
        View view2 = (View) this.f5709b;
        AbstractC0521P.m1223k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) m589t.f886c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.f5708a = typedArray.getResourceId(0, -1);
                C1856s c1856s = (C1856s) this.f5710c;
                Context context2 = view.getContext();
                int i3 = this.f5708a;
                synchronized (c1856s) {
                    m4038f = c1856s.f6429a.m4038f(context2, i3);
                }
                if (m4038f != null) {
                    m3617r(m4038f);
                }
            }
            if (typedArray.hasValue(1)) {
                AbstractC0510E.m1158q(view, m589t.m600k(1));
            }
            if (typedArray.hasValue(2)) {
                AbstractC0510E.m1159r(view, AbstractC1843l0.m4103c(typedArray.getInt(2, -1), null));
            }
        } finally {
            m589t.m610w();
        }
    }

    /* renamed from: l */
    public C1600a m3611l(Object obj, int i, int i3, int i4) {
        C1600a c1600a = (C1600a) ((C0483c) this.f5709b).mo1089a();
        if (c1600a != null) {
            c1600a.f5701a = i;
            c1600a.f5702b = i3;
            c1600a.f5704d = i4;
            c1600a.f5703c = obj;
            return c1600a;
        }
        C1600a c1600a2 = new C1600a();
        c1600a2.f5701a = i;
        c1600a2.f5702b = i3;
        c1600a2.f5704d = i4;
        c1600a2.f5703c = obj;
        return c1600a2;
    }

    /* renamed from: m */
    public void m3612m() {
        this.f5708a = -1;
        m3617r(null);
        m3600a();
    }

    /* renamed from: n */
    public void m3613n(int i) {
        ColorStateList colorStateList;
        this.f5708a = i;
        C1856s c1856s = (C1856s) this.f5710c;
        if (c1856s != null) {
            Context context = ((View) this.f5709b).getContext();
            synchronized (c1856s) {
                colorStateList = c1856s.f6429a.m4038f(context, i);
            }
        } else {
            colorStateList = null;
        }
        m3617r(colorStateList);
        m3600a();
    }

    /* renamed from: o */
    public void m3614o(C1600a c1600a) {
        ((ArrayList) this.f5711d).add(c1600a);
        int i = c1600a.f5701a;
        C1586L c1586l = (C1586L) this.f5712e;
        if (i == 1) {
            c1586l.m3547d(c1600a.f5702b, c1600a.f5704d);
            return;
        }
        if (i == 2) {
            int i3 = c1600a.f5702b;
            int i4 = c1600a.f5704d;
            RecyclerView recyclerView = c1586l.f5662a;
            recyclerView.m2356R(i3, i4, false);
            recyclerView.f3760k0 = true;
            return;
        }
        if (i == 4) {
            c1586l.m3546c(c1600a.f5702b, c1600a.f5704d, c1600a.f5703c);
        } else if (i == 8) {
            c1586l.m3548e(c1600a.f5702b, c1600a.f5704d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + c1600a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x000d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0121 A[SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m3615p() {
        char c3;
        int i;
        boolean z2;
        char c4;
        C1600a m3611l;
        int i3;
        int i4;
        C1600a m3611l2;
        boolean z3;
        boolean z4;
        C1600a m3611l3;
        ArrayList arrayList = (ArrayList) this.f5710c;
        C1606d c1606d = (C1606d) this.f5713f;
        c1606d.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z5 = false;
            while (true) {
                c3 = 65535;
                i = 8;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((C1600a) arrayList.get(size)).f5701a != 8) {
                    z5 = true;
                } else if (z5) {
                    break;
                }
                size--;
            }
            if (size == -1) {
                break;
            }
            int i5 = size + 1;
            C1600a c1600a = (C1600a) arrayList.get(size);
            C1600a c1600a2 = (C1600a) arrayList.get(i5);
            int i6 = c1600a2.f5701a;
            if (i6 != 1) {
                C1602b c1602b = (C1602b) c1606d.f5726c;
                if (i6 == 2) {
                    int i7 = c1600a.f5702b;
                    int i8 = c1600a.f5704d;
                    if (i7 < i8) {
                        z4 = c1600a2.f5702b == i7 && c1600a2.f5704d == i8 - i7;
                        z3 = false;
                    } else if (c1600a2.f5702b == i8 + 1 && c1600a2.f5704d == i7 - i8) {
                        z4 = true;
                        z3 = true;
                    } else {
                        z3 = true;
                        z4 = false;
                    }
                    int i9 = c1600a2.f5702b;
                    if (i8 < i9) {
                        c1600a2.f5702b = i9 - 1;
                    } else {
                        int i10 = c1600a2.f5704d;
                        if (i8 < i9 + i10) {
                            c1600a2.f5704d = i10 - 1;
                            c1600a.f5701a = 2;
                            c1600a.f5704d = 1;
                            if (c1600a2.f5704d == 0) {
                                arrayList.remove(i5);
                                c1602b.getClass();
                                c1600a2.f5703c = null;
                                ((C0483c) c1602b.f5709b).mo1091c(c1600a2);
                            }
                        }
                    }
                    int i11 = c1600a.f5702b;
                    int i12 = c1600a2.f5702b;
                    if (i11 <= i12) {
                        c1600a2.f5702b = i12 + 1;
                    } else {
                        int i13 = i12 + c1600a2.f5704d;
                        if (i11 < i13) {
                            m3611l3 = c1602b.m3611l(null, 2, i11 + 1, i13 - i11);
                            c1600a2.f5704d = c1600a.f5702b - c1600a2.f5702b;
                            if (z4) {
                                if (z3) {
                                    if (m3611l3 != null) {
                                        int i14 = c1600a.f5702b;
                                        if (i14 > m3611l3.f5702b) {
                                            c1600a.f5702b = i14 - m3611l3.f5704d;
                                        }
                                        int i15 = c1600a.f5704d;
                                        if (i15 > m3611l3.f5702b) {
                                            c1600a.f5704d = i15 - m3611l3.f5704d;
                                        }
                                    }
                                    int i16 = c1600a.f5702b;
                                    if (i16 > c1600a2.f5702b) {
                                        c1600a.f5702b = i16 - c1600a2.f5704d;
                                    }
                                    int i17 = c1600a.f5704d;
                                    if (i17 > c1600a2.f5702b) {
                                        c1600a.f5704d = i17 - c1600a2.f5704d;
                                    }
                                } else {
                                    if (m3611l3 != null) {
                                        int i18 = c1600a.f5702b;
                                        if (i18 >= m3611l3.f5702b) {
                                            c1600a.f5702b = i18 - m3611l3.f5704d;
                                        }
                                        int i19 = c1600a.f5704d;
                                        if (i19 >= m3611l3.f5702b) {
                                            c1600a.f5704d = i19 - m3611l3.f5704d;
                                        }
                                    }
                                    int i20 = c1600a.f5702b;
                                    if (i20 >= c1600a2.f5702b) {
                                        c1600a.f5702b = i20 - c1600a2.f5704d;
                                    }
                                    int i21 = c1600a.f5704d;
                                    if (i21 >= c1600a2.f5702b) {
                                        c1600a.f5704d = i21 - c1600a2.f5704d;
                                    }
                                }
                                arrayList.set(size, c1600a2);
                                if (c1600a.f5702b != c1600a.f5704d) {
                                    arrayList.set(i5, c1600a);
                                } else {
                                    arrayList.remove(i5);
                                }
                                if (m3611l3 != null) {
                                    arrayList.add(size, m3611l3);
                                }
                            } else {
                                arrayList.set(size, c1600a2);
                                arrayList.remove(i5);
                                c1602b.getClass();
                                c1600a.f5703c = null;
                                ((C0483c) c1602b.f5709b).mo1091c(c1600a);
                            }
                        }
                    }
                    m3611l3 = null;
                    if (z4) {
                    }
                } else if (i6 == 4) {
                    int i22 = c1600a.f5704d;
                    int i23 = c1600a2.f5702b;
                    if (i22 < i23) {
                        c1600a2.f5702b = i23 - 1;
                    } else {
                        int i24 = c1600a2.f5704d;
                        if (i22 < i23 + i24) {
                            c1600a2.f5704d = i24 - 1;
                            m3611l = c1602b.m3611l(c1600a2.f5703c, 4, c1600a.f5702b, 1);
                            i3 = c1600a.f5702b;
                            i4 = c1600a2.f5702b;
                            if (i3 > i4) {
                                c1600a2.f5702b = i4 + 1;
                            } else {
                                int i25 = i4 + c1600a2.f5704d;
                                if (i3 < i25) {
                                    int i26 = i25 - i3;
                                    m3611l2 = c1602b.m3611l(c1600a2.f5703c, 4, i3 + 1, i26);
                                    c1600a2.f5704d -= i26;
                                    arrayList.set(i5, c1600a);
                                    if (c1600a2.f5704d > 0) {
                                        arrayList.set(size, c1600a2);
                                    } else {
                                        arrayList.remove(size);
                                        c1602b.getClass();
                                        c1600a2.f5703c = null;
                                        ((C0483c) c1602b.f5709b).mo1091c(c1600a2);
                                    }
                                    if (m3611l != null) {
                                        arrayList.add(size, m3611l);
                                    }
                                    if (m3611l2 != null) {
                                        arrayList.add(size, m3611l2);
                                    }
                                }
                            }
                            m3611l2 = null;
                            arrayList.set(i5, c1600a);
                            if (c1600a2.f5704d > 0) {
                            }
                            if (m3611l != null) {
                            }
                            if (m3611l2 != null) {
                            }
                        }
                    }
                    m3611l = null;
                    i3 = c1600a.f5702b;
                    i4 = c1600a2.f5702b;
                    if (i3 > i4) {
                    }
                    m3611l2 = null;
                    arrayList.set(i5, c1600a);
                    if (c1600a2.f5704d > 0) {
                    }
                    if (m3611l != null) {
                    }
                    if (m3611l2 != null) {
                    }
                }
            } else {
                int i27 = c1600a.f5704d;
                int i28 = c1600a2.f5702b;
                int i29 = i27 < i28 ? -1 : 0;
                int i30 = c1600a.f5702b;
                if (i30 < i28) {
                    i29++;
                }
                if (i28 <= i30) {
                    c1600a.f5702b = i30 + c1600a2.f5704d;
                }
                int i31 = c1600a2.f5702b;
                if (i31 <= i27) {
                    c1600a.f5704d = i27 + c1600a2.f5704d;
                }
                c1600a2.f5702b = i31 + i29;
                arrayList.set(size, c1600a2);
                arrayList.set(i5, c1600a);
            }
        }
        int size2 = arrayList.size();
        int i32 = 0;
        while (i32 < size2) {
            C1600a c1600a3 = (C1600a) arrayList.get(i32);
            int i33 = c1600a3.f5701a;
            if (i33 != 1) {
                C0483c c0483c = (C0483c) this.f5709b;
                C1586L c1586l = (C1586L) this.f5712e;
                if (i33 == 2) {
                    int i34 = c1600a3.f5702b;
                    int i35 = c1600a3.f5704d + i34;
                    int i36 = i34;
                    int i37 = 0;
                    char c5 = 65535;
                    while (i36 < i35) {
                        if (c1586l.m3545b(i36) != null || m3601b(i36)) {
                            if (c5 == 0) {
                                m3604e(m3611l(null, 2, i34, i37));
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c4 = 1;
                        } else {
                            if (c5 == 1) {
                                m3614o(m3611l(null, 2, i34, i37));
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c4 = 0;
                        }
                        if (z2) {
                            i36 -= i37;
                            i35 -= i37;
                            i37 = 1;
                        } else {
                            i37++;
                        }
                        i36++;
                        c5 = c4;
                    }
                    if (i37 != c1600a3.f5704d) {
                        c1600a3.f5703c = null;
                        c0483c.mo1091c(c1600a3);
                        c1600a3 = m3611l(null, 2, i34, i37);
                    }
                    if (c5 == 0) {
                        m3604e(c1600a3);
                    } else {
                        m3614o(c1600a3);
                    }
                } else if (i33 == 4) {
                    int i38 = c1600a3.f5702b;
                    int i39 = c1600a3.f5704d + i38;
                    char c6 = c3;
                    int i40 = i38;
                    int i41 = 0;
                    while (i38 < i39) {
                        if (c1586l.m3545b(i38) != null || m3601b(i38)) {
                            if (c6 == 0) {
                                m3604e(m3611l(c1600a3.f5703c, 4, i40, i41));
                                i40 = i38;
                                i41 = 0;
                            }
                            c6 = 1;
                        } else {
                            if (c6 == 1) {
                                m3614o(m3611l(c1600a3.f5703c, 4, i40, i41));
                                i40 = i38;
                                i41 = 0;
                            }
                            c6 = 0;
                        }
                        i41++;
                        i38++;
                    }
                    if (i41 != c1600a3.f5704d) {
                        Object obj = c1600a3.f5703c;
                        c1600a3.f5703c = null;
                        c0483c.mo1091c(c1600a3);
                        c1600a3 = m3611l(obj, 4, i40, i41);
                    }
                    if (c6 == 0) {
                        m3604e(c1600a3);
                    } else {
                        m3614o(c1600a3);
                    }
                } else if (i33 == i) {
                    m3614o(c1600a3);
                }
            } else {
                m3614o(c1600a3);
            }
            i32++;
            c3 = 65535;
            i = 8;
        }
        arrayList.clear();
    }

    /* renamed from: q */
    public void m3616q(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C1600a c1600a = (C1600a) arrayList.get(i);
            c1600a.f5703c = null;
            ((C0483c) this.f5709b).mo1091c(c1600a);
        }
        arrayList.clear();
    }

    /* renamed from: r */
    public void m3617r(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((C0121h) this.f5711d) == null) {
                this.f5711d = new C0121h();
            }
            C0121h c0121h = (C0121h) this.f5711d;
            c0121h.f443c = colorStateList;
            c0121h.f442b = true;
        } else {
            this.f5711d = null;
        }
        m3600a();
    }

    /* renamed from: s */
    public void m3618s(ColorStateList colorStateList) {
        if (((C0121h) this.f5712e) == null) {
            this.f5712e = new C0121h();
        }
        C0121h c0121h = (C0121h) this.f5712e;
        c0121h.f443c = colorStateList;
        c0121h.f442b = true;
        m3600a();
    }

    /* renamed from: t */
    public void m3619t(PorterDuff.Mode mode) {
        if (((C0121h) this.f5712e) == null) {
            this.f5712e = new C0121h();
        }
        C0121h c0121h = (C0121h) this.f5712e;
        c0121h.f444d = mode;
        c0121h.f441a = true;
        m3600a();
    }

    /* renamed from: u */
    public int m3620u(int i, int i3) {
        int i4;
        int i5;
        ArrayList arrayList = (ArrayList) this.f5711d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C1600a c1600a = (C1600a) arrayList.get(size);
            int i6 = c1600a.f5701a;
            if (i6 == 8) {
                int i7 = c1600a.f5702b;
                int i8 = c1600a.f5704d;
                if (i7 < i8) {
                    i5 = i7;
                    i4 = i8;
                } else {
                    i4 = i7;
                    i5 = i8;
                }
                if (i < i5 || i > i4) {
                    if (i < i7) {
                        if (i3 == 1) {
                            c1600a.f5702b = i7 + 1;
                            c1600a.f5704d = i8 + 1;
                        } else if (i3 == 2) {
                            c1600a.f5702b = i7 - 1;
                            c1600a.f5704d = i8 - 1;
                        }
                    }
                } else if (i5 == i7) {
                    if (i3 == 1) {
                        c1600a.f5704d = i8 + 1;
                    } else if (i3 == 2) {
                        c1600a.f5704d = i8 - 1;
                    }
                    i++;
                } else {
                    if (i3 == 1) {
                        c1600a.f5702b = i7 + 1;
                    } else if (i3 == 2) {
                        c1600a.f5702b = i7 - 1;
                    }
                    i--;
                }
            } else {
                int i9 = c1600a.f5702b;
                if (i9 <= i) {
                    if (i6 == 1) {
                        i -= c1600a.f5704d;
                    } else if (i6 == 2) {
                        i += c1600a.f5704d;
                    }
                } else if (i3 == 1) {
                    c1600a.f5702b = i9 + 1;
                } else if (i3 == 2) {
                    c1600a.f5702b = i9 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            C1600a c1600a2 = (C1600a) arrayList.get(size2);
            int i10 = c1600a2.f5701a;
            C0483c c0483c = (C0483c) this.f5709b;
            if (i10 == 8) {
                int i11 = c1600a2.f5704d;
                if (i11 == c1600a2.f5702b || i11 < 0) {
                    arrayList.remove(size2);
                    c1600a2.f5703c = null;
                    c0483c.mo1091c(c1600a2);
                }
            } else if (c1600a2.f5704d <= 0) {
                arrayList.remove(size2);
                c1600a2.f5703c = null;
                c0483c.mo1091c(c1600a2);
            }
        }
        return i;
    }

    public C1602b(C1586L c1586l) {
        this.f5709b = new C0483c(30);
        this.f5710c = new ArrayList();
        this.f5711d = new ArrayList();
        this.f5708a = 0;
        this.f5712e = c1586l;
        this.f5713f = new C1606d(1, this);
    }
}
