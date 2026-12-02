package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.d */
/* loaded from: classes.dex */
public final class C1719d extends AbstractC1297z {
    private static final C1719d DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 1;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC1252a0 PARSER;
    private int keySize_;
    private C1723f params_;

    static {
        C1719d c1719d = new C1719d();
        DEFAULT_INSTANCE = c1719d;
        AbstractC1297z.m2995v(C1719d.class, c1719d);
    }

    /* renamed from: C */
    public static C1717c m3870C() {
        return (C1717c) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: D */
    public static C1719d m3871D(AbstractC1269j abstractC1269j, C1285r c1285r) {
        return (C1719d) AbstractC1297z.m2993t(DEFAULT_INSTANCE, abstractC1269j, c1285r);
    }

    /* renamed from: y */
    public static void m3872y(C1719d c1719d) {
        c1719d.keySize_ = 32;
    }

    /* renamed from: z */
    public static void m3873z(C1719d c1719d, C1723f c1723f) {
        c1719d.getClass();
        c1719d.params_ = c1723f;
    }

    /* renamed from: A */
    public final int m3874A() {
        return this.keySize_;
    }

    /* renamed from: B */
    public final C1723f m3875B() {
        C1723f c1723f = this.params_;
        return c1723f == null ? C1723f.m3878z() : c1723f;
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"keySize_", "params_"});
            case 3:
                return new C1719d();
            case 4:
                return new C1717c(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1719d.class) {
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
