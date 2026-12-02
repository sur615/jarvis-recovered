package p161s;

/* renamed from: s.l */
/* loaded from: classes.dex */
public final class C2022l implements Cloneable {

    /* renamed from: e */
    public static final Object f6770e = new Object();

    /* renamed from: b */
    public int[] f6771b;

    /* renamed from: c */
    public Object[] f6772c;

    /* renamed from: d */
    public int f6773d;

    public C2022l() {
        int i;
        int i3 = 4;
        while (true) {
            i = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i = i4;
                break;
            }
            i3++;
        }
        int i5 = i / 4;
        this.f6771b = new int[i5];
        this.f6772c = new Object[i5];
    }

    /* renamed from: a */
    public final void m4259a(int i, Object obj) {
        int i3 = this.f6773d;
        if (i3 != 0 && i <= this.f6771b[i3 - 1]) {
            m4261c(i, obj);
            return;
        }
        if (i3 >= this.f6771b.length) {
            int i4 = (i3 + 1) * 4;
            int i5 = 4;
            while (true) {
                if (i5 >= 32) {
                    break;
                }
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
                i5++;
            }
            int i7 = i4 / 4;
            int[] iArr = new int[i7];
            Object[] objArr = new Object[i7];
            int[] iArr2 = this.f6771b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f6772c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f6771b = iArr;
            this.f6772c = objArr;
        }
        this.f6771b[i3] = i;
        this.f6772c[i3] = obj;
        this.f6773d = i3 + 1;
    }

    /* renamed from: b */
    public final Object m4260b(int i, Integer num) {
        Object obj;
        int m4238a = AbstractC2014d.m4238a(this.f6773d, i, this.f6771b);
        return (m4238a < 0 || (obj = this.f6772c[m4238a]) == f6770e) ? num : obj;
    }

    /* renamed from: c */
    public final void m4261c(int i, Object obj) {
        int m4238a = AbstractC2014d.m4238a(this.f6773d, i, this.f6771b);
        if (m4238a >= 0) {
            this.f6772c[m4238a] = obj;
            return;
        }
        int i3 = ~m4238a;
        int i4 = this.f6773d;
        if (i3 < i4) {
            Object[] objArr = this.f6772c;
            if (objArr[i3] == f6770e) {
                this.f6771b[i3] = i;
                objArr[i3] = obj;
                return;
            }
        }
        if (i4 >= this.f6771b.length) {
            int i5 = (i4 + 1) * 4;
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
            int i8 = i5 / 4;
            int[] iArr = new int[i8];
            Object[] objArr2 = new Object[i8];
            int[] iArr2 = this.f6771b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f6772c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f6771b = iArr;
            this.f6772c = objArr2;
        }
        int i9 = this.f6773d - i3;
        if (i9 != 0) {
            int[] iArr3 = this.f6771b;
            int i10 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i10, i9);
            Object[] objArr4 = this.f6772c;
            System.arraycopy(objArr4, i3, objArr4, i10, this.f6773d - i3);
        }
        this.f6771b[i3] = i;
        this.f6772c[i3] = obj;
        this.f6773d++;
    }

    public final Object clone() {
        try {
            C2022l c2022l = (C2022l) super.clone();
            c2022l.f6771b = (int[]) this.f6771b.clone();
            c2022l.f6772c = (Object[]) this.f6772c.clone();
            return c2022l;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final String toString() {
        int i = this.f6773d;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        for (int i3 = 0; i3 < this.f6773d; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(this.f6771b[i3]);
            sb.append('=');
            Object obj = this.f6772c[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
