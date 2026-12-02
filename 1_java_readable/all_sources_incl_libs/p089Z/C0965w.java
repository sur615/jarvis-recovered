package p089Z;

import java.nio.ByteBuffer;
import p004B.C0040j;
import p093a0.C0980a;
import p093a0.C0981b;

/* renamed from: Z.w */
/* loaded from: classes.dex */
public final class C0965w {

    /* renamed from: d */
    public static final ThreadLocal f3178d = new ThreadLocal();

    /* renamed from: a */
    public final int f3179a;

    /* renamed from: b */
    public final C0040j f3180b;

    /* renamed from: c */
    public volatile int f3181c = 0;

    public C0965w(C0040j c0040j, int i) {
        this.f3180b = c0040j;
        this.f3179a = i;
    }

    /* renamed from: a */
    public final int m1983a(int i) {
        C0980a m1985c = m1985c();
        int m1132a = m1985c.m1132a(16);
        if (m1132a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) m1985c.f1907e;
        int i3 = m1132a + m1985c.f1904b;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i3) + i3 + 4);
    }

    /* renamed from: b */
    public final int m1984b() {
        C0980a m1985c = m1985c();
        int m1132a = m1985c.m1132a(16);
        if (m1132a == 0) {
            return 0;
        }
        int i = m1132a + m1985c.f1904b;
        return ((ByteBuffer) m1985c.f1907e).getInt(((ByteBuffer) m1985c.f1907e).getInt(i) + i);
    }

    /* renamed from: c */
    public final C0980a m1985c() {
        ThreadLocal threadLocal = f3178d;
        C0980a c0980a = (C0980a) threadLocal.get();
        if (c0980a == null) {
            c0980a = new C0980a();
            threadLocal.set(c0980a);
        }
        C0981b c0981b = (C0981b) this.f3180b.f117b;
        int m1132a = c0981b.m1132a(6);
        if (m1132a != 0) {
            int i = m1132a + c0981b.f1904b;
            int i3 = (this.f3179a * 4) + ((ByteBuffer) c0981b.f1907e).getInt(i) + i + 4;
            int i4 = ((ByteBuffer) c0981b.f1907e).getInt(i3) + i3;
            ByteBuffer byteBuffer = (ByteBuffer) c0981b.f1907e;
            c0980a.f1907e = byteBuffer;
            if (byteBuffer != null) {
                c0980a.f1904b = i4;
                int i5 = i4 - byteBuffer.getInt(i4);
                c0980a.f1905c = i5;
                c0980a.f1906d = ((ByteBuffer) c0980a.f1907e).getShort(i5);
            } else {
                c0980a.f1904b = 0;
                c0980a.f1905c = 0;
                c0980a.f1906d = 0;
            }
        }
        return c0980a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        C0980a m1985c = m1985c();
        int m1132a = m1985c.m1132a(4);
        sb.append(Integer.toHexString(m1132a != 0 ? ((ByteBuffer) m1985c.f1907e).getInt(m1132a + m1985c.f1904b) : 0));
        sb.append(", codepoints:");
        int m1984b = m1984b();
        for (int i = 0; i < m1984b; i++) {
            sb.append(Integer.toHexString(m1983a(i)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
