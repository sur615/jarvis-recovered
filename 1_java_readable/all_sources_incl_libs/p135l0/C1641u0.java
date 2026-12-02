package p135l0;

/* renamed from: l0.u0 */
/* loaded from: classes.dex */
public final class C1641u0 {

    /* renamed from: a */
    public int f5899a;

    /* renamed from: b */
    public int f5900b;

    /* renamed from: c */
    public int f5901c;

    /* renamed from: d */
    public int f5902d;

    /* renamed from: e */
    public int f5903e;

    /* renamed from: a */
    public final boolean m3707a() {
        int i = this.f5899a;
        int i3 = 2;
        if ((i & 7) != 0) {
            int i4 = this.f5902d;
            int i5 = this.f5900b;
            if (((i4 > i5 ? 1 : i4 == i5 ? 2 : 4) & i) == 0) {
                return false;
            }
        }
        if ((i & 112) != 0) {
            int i6 = this.f5902d;
            int i7 = this.f5901c;
            if ((((i6 > i7 ? 1 : i6 == i7 ? 2 : 4) << 4) & i) == 0) {
                return false;
            }
        }
        if ((i & 1792) != 0) {
            int i8 = this.f5903e;
            int i9 = this.f5900b;
            if ((((i8 > i9 ? 1 : i8 == i9 ? 2 : 4) << 8) & i) == 0) {
                return false;
            }
        }
        if ((i & 28672) != 0) {
            int i10 = this.f5903e;
            int i11 = this.f5901c;
            if (i10 > i11) {
                i3 = 1;
            } else if (i10 != i11) {
                i3 = 4;
            }
            if ((i & (i3 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }
}
