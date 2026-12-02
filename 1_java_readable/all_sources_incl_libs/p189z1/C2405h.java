package p189z1;

/* renamed from: z1.h */
/* loaded from: classes.dex */
public final class C2405h {

    /* renamed from: a */
    public final boolean f8128a;

    /* renamed from: b */
    public final float f8129b;

    /* renamed from: c */
    public final int f8130c;

    /* renamed from: d */
    public final float f8131d;

    /* renamed from: e */
    public final boolean f8132e;

    public C2405h(boolean z2, float f3, int i, float f4, boolean z3) {
        this.f8128a = z2;
        this.f8129b = f3;
        this.f8130c = i;
        this.f8131d = f4;
        this.f8132e = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2405h)) {
            return false;
        }
        C2405h c2405h = (C2405h) obj;
        return this.f8128a == c2405h.f8128a && Float.compare(this.f8129b, c2405h.f8129b) == 0 && this.f8130c == c2405h.f8130c && Float.compare(this.f8131d, c2405h.f8131d) == 0 && this.f8132e == c2405h.f8132e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8132e) + ((Float.hashCode(this.f8131d) + ((Integer.hashCode(this.f8130c) + ((Float.hashCode(this.f8129b) + (Boolean.hashCode(this.f8128a) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "VoiceMatchResult(isMatch=" + this.f8128a + ", distance=" + this.f8129b + ", similarityPercent=" + this.f8130c + ", threshold=" + this.f8131d + ", hasExtractedVector=" + this.f8132e + ")";
    }
}
