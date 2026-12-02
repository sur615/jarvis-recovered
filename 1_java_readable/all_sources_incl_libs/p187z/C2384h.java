package p187z;

import java.util.Arrays;

/* renamed from: z.h */
/* loaded from: classes.dex */
public final class C2384h {

    /* renamed from: a */
    public int[] f7931a;

    /* renamed from: b */
    public int[] f7932b;

    /* renamed from: c */
    public int f7933c;

    /* renamed from: d */
    public int[] f7934d;

    /* renamed from: e */
    public float[] f7935e;

    /* renamed from: f */
    public int f7936f;

    /* renamed from: g */
    public int[] f7937g;

    /* renamed from: h */
    public String[] f7938h;

    /* renamed from: i */
    public int f7939i;

    /* renamed from: j */
    public int[] f7940j;

    /* renamed from: k */
    public boolean[] f7941k;

    /* renamed from: l */
    public int f7942l;

    /* renamed from: a */
    public final void m4948a(int i, float f3) {
        int i3 = this.f7936f;
        int[] iArr = this.f7934d;
        if (i3 >= iArr.length) {
            this.f7934d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f7935e;
            this.f7935e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f7934d;
        int i4 = this.f7936f;
        iArr2[i4] = i;
        float[] fArr2 = this.f7935e;
        this.f7936f = i4 + 1;
        fArr2[i4] = f3;
    }

    /* renamed from: b */
    public final void m4949b(int i, int i3) {
        int i4 = this.f7933c;
        int[] iArr = this.f7931a;
        if (i4 >= iArr.length) {
            this.f7931a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f7932b;
            this.f7932b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f7931a;
        int i5 = this.f7933c;
        iArr3[i5] = i;
        int[] iArr4 = this.f7932b;
        this.f7933c = i5 + 1;
        iArr4[i5] = i3;
    }

    /* renamed from: c */
    public final void m4950c(int i, String str) {
        int i3 = this.f7939i;
        int[] iArr = this.f7937g;
        if (i3 >= iArr.length) {
            this.f7937g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f7938h;
            this.f7938h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f7937g;
        int i4 = this.f7939i;
        iArr2[i4] = i;
        String[] strArr2 = this.f7938h;
        this.f7939i = i4 + 1;
        strArr2[i4] = str;
    }

    /* renamed from: d */
    public final void m4951d(int i, boolean z2) {
        int i3 = this.f7942l;
        int[] iArr = this.f7940j;
        if (i3 >= iArr.length) {
            this.f7940j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f7941k;
            this.f7941k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f7940j;
        int i4 = this.f7942l;
        iArr2[i4] = i;
        boolean[] zArr2 = this.f7941k;
        this.f7942l = i4 + 1;
        zArr2[i4] = z2;
    }
}
