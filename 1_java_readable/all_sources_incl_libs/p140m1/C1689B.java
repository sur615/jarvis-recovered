package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1267i;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.B */
/* loaded from: classes.dex */
public final class C1689B extends AbstractC1297z {
    private static final C1689B DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    private static volatile InterfaceC1252a0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC1269j keyValue_ = AbstractC1269j.f4524c;
    private int version_;

    static {
        C1689B c1689b = new C1689B();
        DEFAULT_INSTANCE = c1689b;
        AbstractC1297z.m2995v(C1689B.class, c1689b);
    }

    /* renamed from: C */
    public static C1688A m3789C() {
        return (C1688A) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: D */
    public static C1689B m3790D(AbstractC1269j abstractC1269j, C1285r c1285r) {
        return (C1689B) AbstractC1297z.m2993t(DEFAULT_INSTANCE, abstractC1269j, c1285r);
    }

    /* renamed from: y */
    public static void m3791y(C1689B c1689b) {
        c1689b.version_ = 0;
    }

    /* renamed from: z */
    public static void m3792z(C1689B c1689b, C1267i c1267i) {
        c1689b.getClass();
        c1689b.keyValue_ = c1267i;
    }

    /* renamed from: A */
    public final AbstractC1269j m3793A() {
        return this.keyValue_;
    }

    /* renamed from: B */
    public final int m3794B() {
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
                return new C1689B();
            case 4:
                return new C1688A(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1689B.class) {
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
