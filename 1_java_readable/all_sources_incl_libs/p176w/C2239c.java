package p176w;

import com.sun.jna.Platform;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p164t.AbstractC2059a;
import p168u.AbstractC2179e;
import p168u.C2180f;
import p179x.AbstractC2278h;
import p179x.C2284n;

/* renamed from: w.c */
/* loaded from: classes.dex */
public final class C2239c {

    /* renamed from: b */
    public int f7352b;

    /* renamed from: c */
    public boolean f7353c;

    /* renamed from: d */
    public final C2240d f7354d;

    /* renamed from: e */
    public final int f7355e;

    /* renamed from: f */
    public C2239c f7356f;

    /* renamed from: i */
    public C2180f f7359i;

    /* renamed from: a */
    public HashSet f7351a = null;

    /* renamed from: g */
    public int f7357g = 0;

    /* renamed from: h */
    public int f7358h = Integer.MIN_VALUE;

    public C2239c(C2240d c2240d, int i) {
        this.f7354d = c2240d;
        this.f7355e = i;
    }

    /* renamed from: a */
    public final void m4655a(C2239c c2239c, int i) {
        m4656b(c2239c, i, Integer.MIN_VALUE, false);
    }

    /* renamed from: b */
    public final boolean m4656b(C2239c c2239c, int i, int i3, boolean z2) {
        if (c2239c == null) {
            m4664j();
            return true;
        }
        if (!z2 && !m4663i(c2239c)) {
            return false;
        }
        this.f7356f = c2239c;
        if (c2239c.f7351a == null) {
            c2239c.f7351a = new HashSet();
        }
        HashSet hashSet = this.f7356f.f7351a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f7357g = i;
        this.f7358h = i3;
        return true;
    }

    /* renamed from: c */
    public final void m4657c(int i, ArrayList arrayList, C2284n c2284n) {
        HashSet hashSet = this.f7351a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                AbstractC2278h.m4771b(((C2239c) it.next()).f7354d, i, arrayList, c2284n);
            }
        }
    }

    /* renamed from: d */
    public final int m4658d() {
        if (this.f7353c) {
            return this.f7352b;
        }
        return 0;
    }

    /* renamed from: e */
    public final int m4659e() {
        C2239c c2239c;
        if (this.f7354d.f7399g0 == 8) {
            return 0;
        }
        int i = this.f7358h;
        return (i == Integer.MIN_VALUE || (c2239c = this.f7356f) == null || c2239c.f7354d.f7399g0 != 8) ? this.f7357g : i;
    }

    /* renamed from: f */
    public final C2239c m4660f() {
        int i = this.f7355e;
        int m4564a = AbstractC2179e.m4564a(i);
        C2240d c2240d = this.f7354d;
        switch (m4564a) {
            case 0:
            case 5:
            case 6:
            case Platform.AIX /* 7 */:
            case Platform.ANDROID /* 8 */:
                return null;
            case 1:
                return c2240d.f7370K;
            case 2:
                return c2240d.f7371L;
            case 3:
                return c2240d.f7368I;
            case 4:
                return c2240d.f7369J;
            default:
                throw new AssertionError(AbstractC2059a.m4322f(i));
        }
    }

    /* renamed from: g */
    public final boolean m4661g() {
        HashSet hashSet = this.f7351a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((C2239c) it.next()).m4660f().m4662h()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public final boolean m4662h() {
        return this.f7356f != null;
    }

    /* renamed from: i */
    public final boolean m4663i(C2239c c2239c) {
        if (c2239c == null) {
            return false;
        }
        int i = this.f7355e;
        C2240d c2240d = c2239c.f7354d;
        int i3 = c2239c.f7355e;
        if (i3 == i) {
            return i != 6 || (c2240d.f7364E && this.f7354d.f7364E);
        }
        switch (AbstractC2179e.m4564a(i)) {
            case 0:
            case Platform.AIX /* 7 */:
            case Platform.ANDROID /* 8 */:
                return false;
            case 1:
            case 3:
                boolean z2 = i3 == 2 || i3 == 4;
                if (c2240d instanceof C2244h) {
                    return z2 || i3 == 8;
                }
                return z2;
            case 2:
            case 4:
                boolean z3 = i3 == 3 || i3 == 5;
                if (c2240d instanceof C2244h) {
                    return z3 || i3 == 9;
                }
                return z3;
            case 5:
                return (i3 == 2 || i3 == 4) ? false : true;
            case 6:
                return (i3 == 6 || i3 == 8 || i3 == 9) ? false : true;
            default:
                throw new AssertionError(AbstractC2059a.m4322f(i));
        }
    }

    /* renamed from: j */
    public final void m4664j() {
        HashSet hashSet;
        C2239c c2239c = this.f7356f;
        if (c2239c != null && (hashSet = c2239c.f7351a) != null) {
            hashSet.remove(this);
            if (this.f7356f.f7351a.size() == 0) {
                this.f7356f.f7351a = null;
            }
        }
        this.f7351a = null;
        this.f7356f = null;
        this.f7357g = 0;
        this.f7358h = Integer.MIN_VALUE;
        this.f7353c = false;
        this.f7352b = 0;
    }

    /* renamed from: k */
    public final void m4665k() {
        C2180f c2180f = this.f7359i;
        if (c2180f == null) {
            this.f7359i = new C2180f(1);
        } else {
            c2180f.m4568c();
        }
    }

    /* renamed from: l */
    public final void m4666l(int i) {
        this.f7352b = i;
        this.f7353c = true;
    }

    public final String toString() {
        return this.f7354d.f7401h0 + ":" + AbstractC2059a.m4322f(this.f7355e);
    }
}
