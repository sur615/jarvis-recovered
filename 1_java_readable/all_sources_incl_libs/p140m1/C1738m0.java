package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.m0 */
/* loaded from: classes.dex */
public final class C1738m0 extends AbstractC1297z {
    private static final C1738m0 DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC1252a0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C1740n0 params_;
    private int version_;

    static {
        C1738m0 c1738m0 = new C1738m0();
        DEFAULT_INSTANCE = c1738m0;
        AbstractC1297z.m2995v(C1738m0.class, c1738m0);
    }

    /* renamed from: C */
    public static C1736l0 m3931C() {
        return (C1736l0) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: D */
    public static C1738m0 m3932D(AbstractC1269j abstractC1269j, C1285r c1285r) {
        return (C1738m0) AbstractC1297z.m2993t(DEFAULT_INSTANCE, abstractC1269j, c1285r);
    }

    /* renamed from: y */
    public static void m3933y(C1738m0 c1738m0) {
        c1738m0.version_ = 0;
    }

    /* renamed from: z */
    public static void m3934z(C1738m0 c1738m0, C1740n0 c1740n0) {
        c1738m0.getClass();
        c1740n0.getClass();
        c1738m0.params_ = c1740n0;
    }

    /* renamed from: A */
    public final C1740n0 m3935A() {
        C1740n0 c1740n0 = this.params_;
        return c1740n0 == null ? C1740n0.m3944y() : c1740n0;
    }

    /* renamed from: B */
    public final int m3936B() {
        return this.version_;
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"version_", "params_"});
            case 3:
                return new C1738m0();
            case 4:
                return new C1736l0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1738m0.class) {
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
