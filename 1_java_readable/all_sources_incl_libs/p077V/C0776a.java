package p077V;

/* renamed from: V.a */
/* loaded from: classes.dex */
public final class C0776a {

    /* renamed from: a */
    public int f2570a;

    /* renamed from: b */
    public int f2571b;

    /* renamed from: c */
    public float f2572c;

    /* renamed from: d */
    public float f2573d;

    /* renamed from: e */
    public long f2574e;

    /* renamed from: f */
    public long f2575f;

    /* renamed from: g */
    public long f2576g;

    /* renamed from: h */
    public float f2577h;

    /* renamed from: i */
    public int f2578i;

    /* renamed from: a */
    public final float m1666a(long j) {
        if (j < this.f2574e) {
            return 0.0f;
        }
        long j3 = this.f2576g;
        if (j3 < 0 || j < j3) {
            return ViewOnTouchListenerC0782g.m1680b((j - r0) / this.f2570a, 0.0f, 1.0f) * 0.5f;
        }
        float f3 = this.f2577h;
        return (ViewOnTouchListenerC0782g.m1680b((j - j3) / this.f2578i, 0.0f, 1.0f) * f3) + (1.0f - f3);
    }
}
