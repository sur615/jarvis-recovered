package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1253b;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1231F;
import com.google.crypto.tink.shaded.protobuf.C1256c0;
import com.google.crypto.tink.shaded.protobuf.C1257d;
import com.google.crypto.tink.shaded.protobuf.C1258d0;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1266h0;
import com.google.crypto.tink.shaded.protobuf.C1273l;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1228C;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;
import p168u.AbstractC2179e;

/* renamed from: m1.g0 */
/* loaded from: classes.dex */
public final class C1726g0 extends AbstractC1297z {
    private static final C1726g0 DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile InterfaceC1252a0 PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private InterfaceC1228C key_ = C1258d0.f4500e;
    private int primaryKeyId_;

    static {
        C1726g0 c1726g0 = new C1726g0();
        DEFAULT_INSTANCE = c1726g0;
        AbstractC1297z.m2995v(C1726g0.class, c1726g0);
    }

    /* renamed from: E */
    public static C1720d0 m3890E() {
        return (C1720d0) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: F */
    public static C1726g0 m3891F(ByteArrayInputStream byteArrayInputStream, C1285r c1285r) {
        AbstractC1297z m2994u = AbstractC1297z.m2994u(DEFAULT_INSTANCE, new C1273l(byteArrayInputStream), c1285r);
        AbstractC1297z.m2989g(m2994u);
        return (C1726g0) m2994u;
    }

    /* renamed from: G */
    public static C1726g0 m3892G(byte[] bArr, C1285r c1285r) {
        C1726g0 c1726g0 = DEFAULT_INSTANCE;
        int length = bArr.length;
        AbstractC1297z m3004s = c1726g0.m3004s();
        try {
            C1256c0 c1256c0 = C1256c0.f4494c;
            c1256c0.getClass();
            InterfaceC1262f0 m2785a = c1256c0.m2785a(m3004s.getClass());
            C1257d c1257d = new C1257d();
            c1285r.getClass();
            m2785a.mo2759f(m3004s, bArr, 0, length, c1257d);
            m2785a.mo2763j(m3004s);
            AbstractC1297z.m2989g(m3004s);
            return (C1726g0) m3004s;
        } catch (C1231F e) {
            if (e.f4446b) {
                throw new C1231F(e.getMessage(), e);
            }
            throw e;
        } catch (C1266h0 e3) {
            throw new C1231F(e3.getMessage());
        } catch (IOException e4) {
            if (e4.getCause() instanceof C1231F) {
                throw ((C1231F) e4.getCause());
            }
            throw new C1231F(e4.getMessage(), e4);
        } catch (IndexOutOfBoundsException unused) {
            throw C1231F.m2682g();
        }
    }

    /* renamed from: y */
    public static void m3893y(C1726g0 c1726g0, int i) {
        c1726g0.primaryKeyId_ = i;
    }

    /* renamed from: z */
    public static void m3894z(C1726g0 c1726g0, C1724f0 c1724f0) {
        c1726g0.getClass();
        InterfaceC1228C interfaceC1228C = c1726g0.key_;
        if (!((AbstractC1253b) interfaceC1228C).f4491b) {
            int size = interfaceC1228C.size();
            c1726g0.key_ = interfaceC1228C.mo2673c(size == 0 ? 10 : size * 2);
        }
        c1726g0.key_.add(c1724f0);
    }

    /* renamed from: A */
    public final C1724f0 m3895A(int i) {
        return (C1724f0) this.key_.get(i);
    }

    /* renamed from: B */
    public final int m3896B() {
        return this.key_.size();
    }

    /* renamed from: C */
    public final List m3897C() {
        return this.key_;
    }

    /* renamed from: D */
    public final int m3898D() {
        return this.primaryKeyId_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1297z
    /* renamed from: k */
    public final Object mo2999k(int i) {
        switch (AbstractC2179e.m4564a(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", C1724f0.class});
            case 3:
                return new C1726g0();
            case 4:
                return new C1720d0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1726g0.class) {
                        try {
                            interfaceC1252a0 = PARSER;
                            if (interfaceC1252a0 == null) {
                                interfaceC1252a0 = new C1296y();
                                PARSER = interfaceC1252a0;
                            }
                        } finally {
                        }
                    }
                }
                return interfaceC1252a0;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
