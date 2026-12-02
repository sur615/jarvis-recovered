package p159r1;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;
import p004B.C0039i;

/* renamed from: r1.m */
/* loaded from: classes.dex */
public final class C1987m extends AbstractMap implements Serializable {

    /* renamed from: j */
    public static final C0039i f6688j = new C0039i(6);

    /* renamed from: b */
    public final Comparator f6689b;

    /* renamed from: c */
    public final boolean f6690c;

    /* renamed from: d */
    public C1986l f6691d;

    /* renamed from: e */
    public int f6692e;

    /* renamed from: f */
    public int f6693f;

    /* renamed from: g */
    public final C1986l f6694g;

    /* renamed from: h */
    public C1985k f6695h;

    /* renamed from: i */
    public C1985k f6696i;

    public C1987m(boolean z2) {
        C0039i c0039i = f6688j;
        this.f6692e = 0;
        this.f6693f = 0;
        this.f6689b = c0039i;
        this.f6690c = z2;
        this.f6694g = new C1986l(z2);
    }

    /* renamed from: a */
    public final C1986l m4219a(Object obj, boolean z2) {
        int i;
        C1986l c1986l;
        C1986l c1986l2 = this.f6691d;
        C0039i c0039i = f6688j;
        Comparator comparator = this.f6689b;
        if (c1986l2 != null) {
            Comparable comparable = comparator == c0039i ? (Comparable) obj : null;
            while (true) {
                Object obj2 = c1986l2.f6684g;
                i = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (i == 0) {
                    return c1986l2;
                }
                C1986l c1986l3 = i < 0 ? c1986l2.f6680c : c1986l2.f6681d;
                if (c1986l3 == null) {
                    break;
                }
                c1986l2 = c1986l3;
            }
        } else {
            i = 0;
        }
        if (!z2) {
            return null;
        }
        C1986l c1986l4 = this.f6694g;
        if (c1986l2 != null) {
            c1986l = new C1986l(this.f6690c, c1986l2, obj, c1986l4, c1986l4.f6683f);
            if (i < 0) {
                c1986l2.f6680c = c1986l;
            } else {
                c1986l2.f6681d = c1986l;
            }
            m4220b(c1986l2, true);
        } else {
            if (comparator == c0039i && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            c1986l = new C1986l(this.f6690c, c1986l2, obj, c1986l4, c1986l4.f6683f);
            this.f6691d = c1986l;
        }
        this.f6692e++;
        this.f6693f++;
        return c1986l;
    }

    /* renamed from: b */
    public final void m4220b(C1986l c1986l, boolean z2) {
        while (c1986l != null) {
            C1986l c1986l2 = c1986l.f6680c;
            C1986l c1986l3 = c1986l.f6681d;
            int i = c1986l2 != null ? c1986l2.f6687j : 0;
            int i3 = c1986l3 != null ? c1986l3.f6687j : 0;
            int i4 = i - i3;
            if (i4 == -2) {
                C1986l c1986l4 = c1986l3.f6680c;
                C1986l c1986l5 = c1986l3.f6681d;
                int i5 = (c1986l4 != null ? c1986l4.f6687j : 0) - (c1986l5 != null ? c1986l5.f6687j : 0);
                if (i5 == -1 || (i5 == 0 && !z2)) {
                    m4223e(c1986l);
                } else {
                    m4224f(c1986l3);
                    m4223e(c1986l);
                }
                if (z2) {
                    return;
                }
            } else if (i4 == 2) {
                C1986l c1986l6 = c1986l2.f6680c;
                C1986l c1986l7 = c1986l2.f6681d;
                int i6 = (c1986l6 != null ? c1986l6.f6687j : 0) - (c1986l7 != null ? c1986l7.f6687j : 0);
                if (i6 == 1 || (i6 == 0 && !z2)) {
                    m4224f(c1986l);
                } else {
                    m4223e(c1986l2);
                    m4224f(c1986l);
                }
                if (z2) {
                    return;
                }
            } else if (i4 == 0) {
                c1986l.f6687j = i + 1;
                if (z2) {
                    return;
                }
            } else {
                c1986l.f6687j = Math.max(i, i3) + 1;
                if (!z2) {
                    return;
                }
            }
            c1986l = c1986l.f6679b;
        }
    }

    /* renamed from: c */
    public final void m4221c(C1986l c1986l, boolean z2) {
        C1986l c1986l2;
        C1986l c1986l3;
        int i;
        if (z2) {
            C1986l c1986l4 = c1986l.f6683f;
            c1986l4.f6682e = c1986l.f6682e;
            c1986l.f6682e.f6683f = c1986l4;
        }
        C1986l c1986l5 = c1986l.f6680c;
        C1986l c1986l6 = c1986l.f6681d;
        C1986l c1986l7 = c1986l.f6679b;
        int i3 = 0;
        if (c1986l5 == null || c1986l6 == null) {
            if (c1986l5 != null) {
                m4222d(c1986l, c1986l5);
                c1986l.f6680c = null;
            } else if (c1986l6 != null) {
                m4222d(c1986l, c1986l6);
                c1986l.f6681d = null;
            } else {
                m4222d(c1986l, null);
            }
            m4220b(c1986l7, false);
            this.f6692e--;
            this.f6693f++;
            return;
        }
        if (c1986l5.f6687j > c1986l6.f6687j) {
            C1986l c1986l8 = c1986l5.f6681d;
            while (true) {
                C1986l c1986l9 = c1986l8;
                c1986l3 = c1986l5;
                c1986l5 = c1986l9;
                if (c1986l5 == null) {
                    break;
                } else {
                    c1986l8 = c1986l5.f6681d;
                }
            }
        } else {
            C1986l c1986l10 = c1986l6.f6680c;
            while (true) {
                c1986l2 = c1986l6;
                c1986l6 = c1986l10;
                if (c1986l6 == null) {
                    break;
                } else {
                    c1986l10 = c1986l6.f6680c;
                }
            }
            c1986l3 = c1986l2;
        }
        m4221c(c1986l3, false);
        C1986l c1986l11 = c1986l.f6680c;
        if (c1986l11 != null) {
            i = c1986l11.f6687j;
            c1986l3.f6680c = c1986l11;
            c1986l11.f6679b = c1986l3;
            c1986l.f6680c = null;
        } else {
            i = 0;
        }
        C1986l c1986l12 = c1986l.f6681d;
        if (c1986l12 != null) {
            i3 = c1986l12.f6687j;
            c1986l3.f6681d = c1986l12;
            c1986l12.f6679b = c1986l3;
            c1986l.f6681d = null;
        }
        c1986l3.f6687j = Math.max(i, i3) + 1;
        m4222d(c1986l, c1986l3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f6691d = null;
        this.f6692e = 0;
        this.f6693f++;
        C1986l c1986l = this.f6694g;
        c1986l.f6683f = c1986l;
        c1986l.f6682e = c1986l;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        C1986l c1986l = null;
        if (obj != null) {
            try {
                c1986l = m4219a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return c1986l != null;
    }

    /* renamed from: d */
    public final void m4222d(C1986l c1986l, C1986l c1986l2) {
        C1986l c1986l3 = c1986l.f6679b;
        c1986l.f6679b = null;
        if (c1986l2 != null) {
            c1986l2.f6679b = c1986l3;
        }
        if (c1986l3 == null) {
            this.f6691d = c1986l2;
        } else if (c1986l3.f6680c == c1986l) {
            c1986l3.f6680c = c1986l2;
        } else {
            c1986l3.f6681d = c1986l2;
        }
    }

    /* renamed from: e */
    public final void m4223e(C1986l c1986l) {
        C1986l c1986l2 = c1986l.f6680c;
        C1986l c1986l3 = c1986l.f6681d;
        C1986l c1986l4 = c1986l3.f6680c;
        C1986l c1986l5 = c1986l3.f6681d;
        c1986l.f6681d = c1986l4;
        if (c1986l4 != null) {
            c1986l4.f6679b = c1986l;
        }
        m4222d(c1986l, c1986l3);
        c1986l3.f6680c = c1986l;
        c1986l.f6679b = c1986l3;
        int max = Math.max(c1986l2 != null ? c1986l2.f6687j : 0, c1986l4 != null ? c1986l4.f6687j : 0) + 1;
        c1986l.f6687j = max;
        c1986l3.f6687j = Math.max(max, c1986l5 != null ? c1986l5.f6687j : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C1985k c1985k = this.f6695h;
        if (c1985k != null) {
            return c1985k;
        }
        C1985k c1985k2 = new C1985k(this, 0);
        this.f6695h = c1985k2;
        return c1985k2;
    }

    /* renamed from: f */
    public final void m4224f(C1986l c1986l) {
        C1986l c1986l2 = c1986l.f6680c;
        C1986l c1986l3 = c1986l.f6681d;
        C1986l c1986l4 = c1986l2.f6680c;
        C1986l c1986l5 = c1986l2.f6681d;
        c1986l.f6680c = c1986l5;
        if (c1986l5 != null) {
            c1986l5.f6679b = c1986l;
        }
        m4222d(c1986l, c1986l2);
        c1986l2.f6681d = c1986l;
        c1986l.f6679b = c1986l2;
        int max = Math.max(c1986l3 != null ? c1986l3.f6687j : 0, c1986l5 != null ? c1986l5.f6687j : 0) + 1;
        c1986l.f6687j = max;
        c1986l2.f6687j = Math.max(max, c1986l4 != null ? c1986l4.f6687j : 0) + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        C1986l c1986l;
        if (obj != null) {
            try {
                c1986l = m4219a(obj, false);
            } catch (ClassCastException unused) {
            }
            if (c1986l == null) {
                return c1986l.f6686i;
            }
            return null;
        }
        c1986l = null;
        if (c1986l == null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C1985k c1985k = this.f6696i;
        if (c1985k != null) {
            return c1985k;
        }
        C1985k c1985k2 = new C1985k(this, 1);
        this.f6696i = c1985k2;
        return c1985k2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.f6690c) {
            throw new NullPointerException("value == null");
        }
        C1986l m4219a = m4219a(obj, true);
        Object obj3 = m4219a.f6686i;
        m4219a.f6686i = obj2;
        return obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object remove(Object obj) {
        C1986l c1986l;
        if (obj != null) {
            try {
                c1986l = m4219a(obj, false);
            } catch (ClassCastException unused) {
            }
            if (c1986l != null) {
                m4221c(c1986l, true);
            }
            if (c1986l == null) {
                return c1986l.f6686i;
            }
            return null;
        }
        c1986l = null;
        if (c1986l != null) {
        }
        if (c1986l == null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f6692e;
    }
}
