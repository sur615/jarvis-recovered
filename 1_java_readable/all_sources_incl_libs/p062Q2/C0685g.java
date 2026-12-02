package p062Q2;

import java.io.Closeable;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: Q2.g */
/* loaded from: classes.dex */
public final class C0685g implements Closeable {

    /* renamed from: b */
    public C0686h f2298b;

    /* renamed from: c */
    public boolean f2299c;

    /* renamed from: d */
    public C0697s f2300d;

    /* renamed from: f */
    public byte[] f2302f;

    /* renamed from: e */
    public long f2301e = -1;

    /* renamed from: g */
    public int f2303g = -1;

    /* renamed from: h */
    public int f2304h = -1;

    /* renamed from: a */
    public final void m1456a(long j) {
        C0686h c0686h = this.f2298b;
        if (c0686h == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!this.f2299c) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        }
        long j3 = c0686h.f2306c;
        if (j <= j3) {
            if (j < 0) {
                throw new IllegalArgumentException(("newSize < 0: " + j).toString());
            }
            long j4 = j3 - j;
            while (true) {
                if (j4 <= 0) {
                    break;
                }
                C0697s c0697s = c0686h.f2305b;
                AbstractC1547i.m3502b(c0697s);
                C0697s c0697s2 = c0697s.f2336g;
                AbstractC1547i.m3502b(c0697s2);
                int i = c0697s2.f2332c;
                long j5 = i - c0697s2.f2331b;
                if (j5 > j4) {
                    c0697s2.f2332c = i - ((int) j4);
                    break;
                } else {
                    c0686h.f2305b = c0697s2.m1526a();
                    AbstractC0698t.m1530a(c0697s2);
                    j4 -= j5;
                }
            }
            this.f2300d = null;
            this.f2301e = j;
            this.f2302f = null;
            this.f2303g = -1;
            this.f2304h = -1;
        } else if (j > j3) {
            long j6 = j - j3;
            int i3 = 1;
            boolean z2 = true;
            for (long j7 = 0; j6 > j7; j7 = 0) {
                C0697s m1481u = c0686h.m1481u(i3);
                int min = (int) Math.min(j6, 8192 - m1481u.f2332c);
                int i4 = m1481u.f2332c + min;
                m1481u.f2332c = i4;
                j6 -= min;
                if (z2) {
                    this.f2300d = m1481u;
                    this.f2301e = j3;
                    this.f2302f = m1481u.f2330a;
                    this.f2303g = i4 - min;
                    this.f2304h = i4;
                    z2 = false;
                }
                i3 = 1;
            }
        }
        c0686h.f2306c = j;
    }

    /* renamed from: b */
    public final int m1457b(long j) {
        C0686h c0686h = this.f2298b;
        if (c0686h == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (j >= -1) {
            long j3 = c0686h.f2306c;
            if (j <= j3) {
                if (j == -1 || j == j3) {
                    this.f2300d = null;
                    this.f2301e = j;
                    this.f2302f = null;
                    this.f2303g = -1;
                    this.f2304h = -1;
                    return -1;
                }
                C0697s c0697s = c0686h.f2305b;
                C0697s c0697s2 = this.f2300d;
                long j4 = 0;
                if (c0697s2 != null) {
                    long j5 = this.f2301e - (this.f2303g - c0697s2.f2331b);
                    if (j5 > j) {
                        j3 = j5;
                        c0697s2 = c0697s;
                        c0697s = c0697s2;
                    } else {
                        j4 = j5;
                    }
                } else {
                    c0697s2 = c0697s;
                }
                if (j3 - j > j - j4) {
                    while (true) {
                        AbstractC1547i.m3502b(c0697s2);
                        long j6 = (c0697s2.f2332c - c0697s2.f2331b) + j4;
                        if (j < j6) {
                            break;
                        }
                        c0697s2 = c0697s2.f2335f;
                        j4 = j6;
                    }
                } else {
                    while (j3 > j) {
                        AbstractC1547i.m3502b(c0697s);
                        c0697s = c0697s.f2336g;
                        AbstractC1547i.m3502b(c0697s);
                        j3 -= c0697s.f2332c - c0697s.f2331b;
                    }
                    c0697s2 = c0697s;
                    j4 = j3;
                }
                if (this.f2299c) {
                    AbstractC1547i.m3502b(c0697s2);
                    if (c0697s2.f2333d) {
                        byte[] bArr = c0697s2.f2330a;
                        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                        AbstractC1547i.m3504d("copyOf(this, size)", copyOf);
                        C0697s c0697s3 = new C0697s(copyOf, c0697s2.f2331b, c0697s2.f2332c, false, true);
                        if (c0686h.f2305b == c0697s2) {
                            c0686h.f2305b = c0697s3;
                        }
                        c0697s2.m1527b(c0697s3);
                        C0697s c0697s4 = c0697s3.f2336g;
                        AbstractC1547i.m3502b(c0697s4);
                        c0697s4.m1526a();
                        c0697s2 = c0697s3;
                    }
                }
                this.f2300d = c0697s2;
                this.f2301e = j;
                AbstractC1547i.m3502b(c0697s2);
                this.f2302f = c0697s2.f2330a;
                int i = c0697s2.f2331b + ((int) (j - j4));
                this.f2303g = i;
                int i3 = c0697s2.f2332c;
                this.f2304h = i3;
                return i3 - i;
            }
        }
        throw new ArrayIndexOutOfBoundsException("offset=" + j + " > size=" + c0686h.f2306c);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f2298b == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        this.f2298b = null;
        this.f2300d = null;
        this.f2301e = -1L;
        this.f2302f = null;
        this.f2303g = -1;
        this.f2304h = -1;
    }
}
