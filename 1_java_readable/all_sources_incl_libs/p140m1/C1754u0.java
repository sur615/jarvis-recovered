package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1267i;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.u0 */
/* loaded from: classes.dex */
public final class C1754u0 extends AbstractC1297z {
    private static final C1754u0 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    private static volatile InterfaceC1252a0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC1269j keyValue_ = AbstractC1269j.f4524c;
    private int version_;

    static {
        C1754u0 c1754u0 = new C1754u0();
        DEFAULT_INSTANCE = c1754u0;
        AbstractC1297z.m2995v(C1754u0.class, c1754u0);
    }

    /* renamed from: C */
    public static C1752t0 m3977C() {
        return (C1752t0) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: D */
    public static C1754u0 m3978D(AbstractC1269j abstractC1269j, C1285r c1285r) {
        return (C1754u0) AbstractC1297z.m2993t(DEFAULT_INSTANCE, abstractC1269j, c1285r);
    }

    /* renamed from: y */
    public static void m3979y(C1754u0 c1754u0) {
        c1754u0.version_ = 0;
    }

    /* renamed from: z */
    public static void m3980z(C1754u0 c1754u0, C1267i c1267i) {
        c1754u0.getClass();
        c1754u0.keyValue_ = c1267i;
    }

    /* renamed from: A */
    public final AbstractC1269j m3981A() {
        return this.keyValue_;
    }

    /* renamed from: B */
    public final int m3982B() {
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"version_", "keyValue_"});
            case 3:
                return new C1754u0();
            case 4:
                return new C1752t0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1754u0.class) {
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
