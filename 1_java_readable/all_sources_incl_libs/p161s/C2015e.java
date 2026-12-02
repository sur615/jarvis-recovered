package p161s;

/* renamed from: s.e */
/* loaded from: classes.dex */
public final class C2015e implements Cloneable {

    /* renamed from: f */
    public static final Object f6741f = new Object();

    /* renamed from: b */
    public boolean f6742b;

    /* renamed from: c */
    public long[] f6743c;

    /* renamed from: d */
    public Object[] f6744d;

    /* renamed from: e */
    public int f6745e;

    public C2015e() {
        this(10);
    }

    /* renamed from: a */
    public final void m4240a() {
        int i = this.f6745e;
        Object[] objArr = this.f6744d;
        for (int i3 = 0; i3 < i; i3++) {
            objArr[i3] = null;
        }
        this.f6745e = 0;
        this.f6742b = false;
    }

    /* renamed from: b */
    public final void m4241b() {
        int i = this.f6745e;
        long[] jArr = this.f6743c;
        Object[] objArr = this.f6744d;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            Object obj = objArr[i4];
            if (obj != f6741f) {
                if (i4 != i3) {
                    jArr[i3] = jArr[i4];
                    objArr[i3] = obj;
                    objArr[i4] = null;
                }
                i3++;
            }
        }
        this.f6742b = false;
        this.f6745e = i3;
    }

    /* renamed from: c */
    public final Object m4242c(long j, Long l3) {
        Object obj;
        int m4239b = AbstractC2014d.m4239b(this.f6743c, this.f6745e, j);
        return (m4239b < 0 || (obj = this.f6744d[m4239b]) == f6741f) ? l3 : obj;
    }

    public final Object clone() {
        try {
            C2015e c2015e = (C2015e) super.clone();
            c2015e.f6743c = (long[]) this.f6743c.clone();
            c2015e.f6744d = (Object[]) this.f6744d.clone();
            return c2015e;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: d */
    public final long m4243d(int i) {
        if (this.f6742b) {
            m4241b();
        }
        return this.f6743c[i];
    }

    /* renamed from: e */
    public final void m4244e(long j, Object obj) {
        int m4239b = AbstractC2014d.m4239b(this.f6743c, this.f6745e, j);
        if (m4239b >= 0) {
            this.f6744d[m4239b] = obj;
            return;
        }
        int i = ~m4239b;
        int i3 = this.f6745e;
        if (i < i3) {
            Object[] objArr = this.f6744d;
            if (objArr[i] == f6741f) {
                this.f6743c[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.f6742b && i3 >= this.f6743c.length) {
            m4241b();
            i = ~AbstractC2014d.m4239b(this.f6743c, this.f6745e, j);
        }
        int i4 = this.f6745e;
        if (i4 >= this.f6743c.length) {
            int i5 = (i4 + 1) * 8;
            int i6 = 4;
            while (true) {
                if (i6 >= 32) {
                    break;
                }
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
                i6++;
            }
            int i8 = i5 / 8;
            long[] jArr = new long[i8];
            Object[] objArr2 = new Object[i8];
            long[] jArr2 = this.f6743c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f6744d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f6743c = jArr;
            this.f6744d = objArr2;
        }
        int i9 = this.f6745e - i;
        if (i9 != 0) {
            long[] jArr3 = this.f6743c;
            int i10 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i10, i9);
            Object[] objArr4 = this.f6744d;
            System.arraycopy(objArr4, i, objArr4, i10, this.f6745e - i);
        }
        this.f6743c[i] = j;
        this.f6744d[i] = obj;
        this.f6745e++;
    }

    /* renamed from: f */
    public final int m4245f() {
        if (this.f6742b) {
            m4241b();
        }
        return this.f6745e;
    }

    /* renamed from: g */
    public final Object m4246g(int i) {
        if (this.f6742b) {
            m4241b();
        }
        return this.f6744d[i];
    }

    public final String toString() {
        if (m4245f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f6745e * 28);
        sb.append('{');
        for (int i = 0; i < this.f6745e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m4243d(i));
            sb.append('=');
            Object m4246g = m4246g(i);
            if (m4246g != this) {
                sb.append(m4246g);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public C2015e(int i) {
        this.f6742b = false;
        if (i == 0) {
            this.f6743c = AbstractC2014d.f6739b;
            this.f6744d = AbstractC2014d.f6740c;
            return;
        }
        int i3 = i * 8;
        int i4 = 4;
        while (true) {
            if (i4 >= 32) {
                break;
            }
            int i5 = (1 << i4) - 12;
            if (i3 <= i5) {
                i3 = i5;
                break;
            }
            i4++;
        }
        int i6 = i3 / 8;
        this.f6743c = new long[i6];
        this.f6744d = new Object[i6];
    }
}
