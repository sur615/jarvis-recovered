package p168u;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.Arrays;

/* renamed from: u.f */
/* loaded from: classes.dex */
public final class C2180f implements Comparable {

    /* renamed from: b */
    public boolean f7145b;

    /* renamed from: f */
    public float f7149f;

    /* renamed from: m */
    public int f7156m;

    /* renamed from: c */
    public int f7146c = -1;

    /* renamed from: d */
    public int f7147d = -1;

    /* renamed from: e */
    public int f7148e = 0;

    /* renamed from: g */
    public boolean f7150g = false;

    /* renamed from: h */
    public final float[] f7151h = new float[9];

    /* renamed from: i */
    public final float[] f7152i = new float[9];

    /* renamed from: j */
    public C2176b[] f7153j = new C2176b[16];

    /* renamed from: k */
    public int f7154k = 0;

    /* renamed from: l */
    public int f7155l = 0;

    public C2180f(int i) {
        this.f7156m = i;
    }

    /* renamed from: a */
    public final void m4566a(C2176b c2176b) {
        int i = 0;
        while (true) {
            int i3 = this.f7154k;
            if (i >= i3) {
                C2176b[] c2176bArr = this.f7153j;
                if (i3 >= c2176bArr.length) {
                    this.f7153j = (C2176b[]) Arrays.copyOf(c2176bArr, c2176bArr.length * 2);
                }
                C2176b[] c2176bArr2 = this.f7153j;
                int i4 = this.f7154k;
                c2176bArr2[i4] = c2176b;
                this.f7154k = i4 + 1;
                return;
            }
            if (this.f7153j[i] == c2176b) {
                return;
            } else {
                i++;
            }
        }
    }

    /* renamed from: b */
    public final void m4567b(C2176b c2176b) {
        int i = this.f7154k;
        int i3 = 0;
        while (i3 < i) {
            if (this.f7153j[i3] == c2176b) {
                while (i3 < i - 1) {
                    C2176b[] c2176bArr = this.f7153j;
                    int i4 = i3 + 1;
                    c2176bArr[i3] = c2176bArr[i4];
                    i3 = i4;
                }
                this.f7154k--;
                return;
            }
            i3++;
        }
    }

    /* renamed from: c */
    public final void m4568c() {
        this.f7156m = 5;
        this.f7148e = 0;
        this.f7146c = -1;
        this.f7147d = -1;
        this.f7149f = 0.0f;
        this.f7150g = false;
        int i = this.f7154k;
        for (int i3 = 0; i3 < i; i3++) {
            this.f7153j[i3] = null;
        }
        this.f7154k = 0;
        this.f7155l = 0;
        this.f7145b = false;
        Arrays.fill(this.f7152i, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f7146c - ((C2180f) obj).f7146c;
    }

    /* renamed from: d */
    public final void m4569d(C2177c c2177c, float f3) {
        this.f7149f = f3;
        this.f7150g = true;
        int i = this.f7154k;
        this.f7147d = -1;
        for (int i3 = 0; i3 < i; i3++) {
            this.f7153j[i3].m4540h(c2177c, this, false);
        }
        this.f7154k = 0;
    }

    /* renamed from: e */
    public final void m4570e(C2177c c2177c, C2176b c2176b) {
        int i = this.f7154k;
        for (int i3 = 0; i3 < i; i3++) {
            this.f7153j[i3].mo4541i(c2177c, c2176b, false);
        }
        this.f7154k = 0;
    }

    public final String toString() {
        return GeminiConstants.RELEASE_API_KEY + this.f7146c;
    }
}
