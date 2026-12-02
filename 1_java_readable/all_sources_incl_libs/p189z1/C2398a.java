package p189z1;

/* renamed from: z1.a */
/* loaded from: classes.dex */
public final class C2398a {

    /* renamed from: a */
    public final float f8096a;

    /* renamed from: b */
    public final float f8097b;

    /* renamed from: c */
    public final float f8098c;

    /* renamed from: d */
    public final float f8099d;

    /* renamed from: e */
    public final float f8100e;

    public C2398a(float f3, float f4, float f5, float f6, float f7) {
        this.f8096a = f3;
        this.f8097b = f4;
        this.f8098c = f5;
        this.f8099d = f6;
        this.f8100e = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2398a)) {
            return false;
        }
        C2398a c2398a = (C2398a) obj;
        return Float.compare(this.f8096a, c2398a.f8096a) == 0 && Float.compare(this.f8097b, c2398a.f8097b) == 0 && Float.compare(this.f8098c, c2398a.f8098c) == 0 && Float.compare(this.f8099d, c2398a.f8099d) == 0 && Float.compare(this.f8100e, c2398a.f8100e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8100e) + ((Float.hashCode(this.f8099d) + ((Float.hashCode(this.f8098c) + ((Float.hashCode(this.f8097b) + (Float.hashCode(this.f8096a) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioFrequencyData(amplitude=" + this.f8096a + ", pitchHz=" + this.f8097b + ", bass=" + this.f8098c + ", mid=" + this.f8099d + ", high=" + this.f8100e + ")";
    }

    public /* synthetic */ C2398a(int i, float f3) {
        this((i & 1) != 0 ? 0.0f : f3, 0.0f, 0.0f, 0.0f, 0.0f);
    }
}
