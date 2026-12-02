package p168u;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.Arrays;
import p026G1.C0247h;
import p164t.AbstractC2059a;

/* renamed from: u.a */
/* loaded from: classes.dex */
public final class C2175a {

    /* renamed from: b */
    public final C2176b f7109b;

    /* renamed from: c */
    public final C0247h f7110c;

    /* renamed from: a */
    public int f7108a = 0;

    /* renamed from: d */
    public int f7111d = 8;

    /* renamed from: e */
    public int[] f7112e = new int[8];

    /* renamed from: f */
    public int[] f7113f = new int[8];

    /* renamed from: g */
    public float[] f7114g = new float[8];

    /* renamed from: h */
    public int f7115h = -1;

    /* renamed from: i */
    public int f7116i = -1;

    /* renamed from: j */
    public boolean f7117j = false;

    public C2175a(C2176b c2176b, C0247h c0247h) {
        this.f7109b = c2176b;
        this.f7110c = c0247h;
    }

    /* renamed from: a */
    public final void m4525a(C2180f c2180f, float f3, boolean z2) {
        if (f3 <= -0.001f || f3 >= 0.001f) {
            int i = this.f7115h;
            C2176b c2176b = this.f7109b;
            if (i == -1) {
                this.f7115h = 0;
                this.f7114g[0] = f3;
                this.f7112e[0] = c2180f.f7146c;
                this.f7113f[0] = -1;
                c2180f.f7155l++;
                c2180f.m4566a(c2176b);
                this.f7108a++;
                if (this.f7117j) {
                    return;
                }
                int i3 = this.f7116i + 1;
                this.f7116i = i3;
                int[] iArr = this.f7112e;
                if (i3 >= iArr.length) {
                    this.f7117j = true;
                    this.f7116i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i4 = -1;
            for (int i5 = 0; i != -1 && i5 < this.f7108a; i5++) {
                int i6 = this.f7112e[i];
                int i7 = c2180f.f7146c;
                if (i6 == i7) {
                    float[] fArr = this.f7114g;
                    float f4 = fArr[i] + f3;
                    if (f4 > -0.001f && f4 < 0.001f) {
                        f4 = 0.0f;
                    }
                    fArr[i] = f4;
                    if (f4 == 0.0f) {
                        if (i == this.f7115h) {
                            this.f7115h = this.f7113f[i];
                        } else {
                            int[] iArr2 = this.f7113f;
                            iArr2[i4] = iArr2[i];
                        }
                        if (z2) {
                            c2180f.m4567b(c2176b);
                        }
                        if (this.f7117j) {
                            this.f7116i = i;
                        }
                        c2180f.f7155l--;
                        this.f7108a--;
                        return;
                    }
                    return;
                }
                if (i6 < i7) {
                    i4 = i;
                }
                i = this.f7113f[i];
            }
            int i8 = this.f7116i;
            int i9 = i8 + 1;
            if (this.f7117j) {
                int[] iArr3 = this.f7112e;
                if (iArr3[i8] != -1) {
                    i8 = iArr3.length;
                }
            } else {
                i8 = i9;
            }
            int[] iArr4 = this.f7112e;
            if (i8 >= iArr4.length && this.f7108a < iArr4.length) {
                int i10 = 0;
                while (true) {
                    int[] iArr5 = this.f7112e;
                    if (i10 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i10] == -1) {
                        i8 = i10;
                        break;
                    }
                    i10++;
                }
            }
            int[] iArr6 = this.f7112e;
            if (i8 >= iArr6.length) {
                i8 = iArr6.length;
                int i11 = this.f7111d * 2;
                this.f7111d = i11;
                this.f7117j = false;
                this.f7116i = i8 - 1;
                this.f7114g = Arrays.copyOf(this.f7114g, i11);
                this.f7112e = Arrays.copyOf(this.f7112e, this.f7111d);
                this.f7113f = Arrays.copyOf(this.f7113f, this.f7111d);
            }
            this.f7112e[i8] = c2180f.f7146c;
            this.f7114g[i8] = f3;
            if (i4 != -1) {
                int[] iArr7 = this.f7113f;
                iArr7[i8] = iArr7[i4];
                iArr7[i4] = i8;
            } else {
                this.f7113f[i8] = this.f7115h;
                this.f7115h = i8;
            }
            c2180f.f7155l++;
            c2180f.m4566a(c2176b);
            this.f7108a++;
            if (!this.f7117j) {
                this.f7116i++;
            }
            int i12 = this.f7116i;
            int[] iArr8 = this.f7112e;
            if (i12 >= iArr8.length) {
                this.f7117j = true;
                this.f7116i = iArr8.length - 1;
            }
        }
    }

    /* renamed from: b */
    public final void m4526b() {
        int i = this.f7115h;
        for (int i3 = 0; i != -1 && i3 < this.f7108a; i3++) {
            C2180f c2180f = ((C2180f[]) this.f7110c.f887d)[this.f7112e[i]];
            if (c2180f != null) {
                c2180f.m4567b(this.f7109b);
            }
            i = this.f7113f[i];
        }
        this.f7115h = -1;
        this.f7116i = -1;
        this.f7117j = false;
        this.f7108a = 0;
    }

    /* renamed from: c */
    public final float m4527c(C2180f c2180f) {
        int i = this.f7115h;
        for (int i3 = 0; i != -1 && i3 < this.f7108a; i3++) {
            if (this.f7112e[i] == c2180f.f7146c) {
                return this.f7114g[i];
            }
            i = this.f7113f[i];
        }
        return 0.0f;
    }

    /* renamed from: d */
    public final int m4528d() {
        return this.f7108a;
    }

    /* renamed from: e */
    public final C2180f m4529e(int i) {
        int i3 = this.f7115h;
        for (int i4 = 0; i3 != -1 && i4 < this.f7108a; i4++) {
            if (i4 == i) {
                return ((C2180f[]) this.f7110c.f887d)[this.f7112e[i3]];
            }
            i3 = this.f7113f[i3];
        }
        return null;
    }

    /* renamed from: f */
    public final float m4530f(int i) {
        int i3 = this.f7115h;
        for (int i4 = 0; i3 != -1 && i4 < this.f7108a; i4++) {
            if (i4 == i) {
                return this.f7114g[i3];
            }
            i3 = this.f7113f[i3];
        }
        return 0.0f;
    }

    /* renamed from: g */
    public final void m4531g(C2180f c2180f, float f3) {
        if (f3 == 0.0f) {
            m4532h(c2180f, true);
            return;
        }
        int i = this.f7115h;
        C2176b c2176b = this.f7109b;
        if (i == -1) {
            this.f7115h = 0;
            this.f7114g[0] = f3;
            this.f7112e[0] = c2180f.f7146c;
            this.f7113f[0] = -1;
            c2180f.f7155l++;
            c2180f.m4566a(c2176b);
            this.f7108a++;
            if (this.f7117j) {
                return;
            }
            int i3 = this.f7116i + 1;
            this.f7116i = i3;
            int[] iArr = this.f7112e;
            if (i3 >= iArr.length) {
                this.f7117j = true;
                this.f7116i = iArr.length - 1;
                return;
            }
            return;
        }
        int i4 = -1;
        for (int i5 = 0; i != -1 && i5 < this.f7108a; i5++) {
            int i6 = this.f7112e[i];
            int i7 = c2180f.f7146c;
            if (i6 == i7) {
                this.f7114g[i] = f3;
                return;
            }
            if (i6 < i7) {
                i4 = i;
            }
            i = this.f7113f[i];
        }
        int i8 = this.f7116i;
        int i9 = i8 + 1;
        if (this.f7117j) {
            int[] iArr2 = this.f7112e;
            if (iArr2[i8] != -1) {
                i8 = iArr2.length;
            }
        } else {
            i8 = i9;
        }
        int[] iArr3 = this.f7112e;
        if (i8 >= iArr3.length && this.f7108a < iArr3.length) {
            int i10 = 0;
            while (true) {
                int[] iArr4 = this.f7112e;
                if (i10 >= iArr4.length) {
                    break;
                }
                if (iArr4[i10] == -1) {
                    i8 = i10;
                    break;
                }
                i10++;
            }
        }
        int[] iArr5 = this.f7112e;
        if (i8 >= iArr5.length) {
            i8 = iArr5.length;
            int i11 = this.f7111d * 2;
            this.f7111d = i11;
            this.f7117j = false;
            this.f7116i = i8 - 1;
            this.f7114g = Arrays.copyOf(this.f7114g, i11);
            this.f7112e = Arrays.copyOf(this.f7112e, this.f7111d);
            this.f7113f = Arrays.copyOf(this.f7113f, this.f7111d);
        }
        this.f7112e[i8] = c2180f.f7146c;
        this.f7114g[i8] = f3;
        if (i4 != -1) {
            int[] iArr6 = this.f7113f;
            iArr6[i8] = iArr6[i4];
            iArr6[i4] = i8;
        } else {
            this.f7113f[i8] = this.f7115h;
            this.f7115h = i8;
        }
        c2180f.f7155l++;
        c2180f.m4566a(c2176b);
        int i12 = this.f7108a + 1;
        this.f7108a = i12;
        if (!this.f7117j) {
            this.f7116i++;
        }
        int[] iArr7 = this.f7112e;
        if (i12 >= iArr7.length) {
            this.f7117j = true;
        }
        if (this.f7116i >= iArr7.length) {
            this.f7117j = true;
            this.f7116i = iArr7.length - 1;
        }
    }

    /* renamed from: h */
    public final float m4532h(C2180f c2180f, boolean z2) {
        int i = this.f7115h;
        if (i == -1) {
            return 0.0f;
        }
        int i3 = 0;
        int i4 = -1;
        while (i != -1 && i3 < this.f7108a) {
            if (this.f7112e[i] == c2180f.f7146c) {
                if (i == this.f7115h) {
                    this.f7115h = this.f7113f[i];
                } else {
                    int[] iArr = this.f7113f;
                    iArr[i4] = iArr[i];
                }
                if (z2) {
                    c2180f.m4567b(this.f7109b);
                }
                c2180f.f7155l--;
                this.f7108a--;
                this.f7112e[i] = -1;
                if (this.f7117j) {
                    this.f7116i = i;
                }
                return this.f7114g[i];
            }
            i3++;
            i4 = i;
            i = this.f7113f[i];
        }
        return 0.0f;
    }

    public final String toString() {
        int i = this.f7115h;
        String str = GeminiConstants.RELEASE_API_KEY;
        for (int i3 = 0; i != -1 && i3 < this.f7108a; i3++) {
            str = (AbstractC2059a.m4317a(str, " -> ") + this.f7114g[i] + " : ") + ((C2180f[]) this.f7110c.f887d)[this.f7112e[i]];
            i = this.f7113f[i];
        }
        return str;
    }
}
