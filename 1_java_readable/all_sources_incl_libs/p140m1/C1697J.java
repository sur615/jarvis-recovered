package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1267i;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.J */
/* loaded from: classes.dex */
public final class C1697J extends AbstractC1297z {
    private static final C1697J DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    private static volatile InterfaceC1252a0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC1269j keyValue_ = AbstractC1269j.f4524c;
    private int version_;

    static {
        C1697J c1697j = new C1697J();
        DEFAULT_INSTANCE = c1697j;
        AbstractC1297z.m2995v(C1697J.class, c1697j);
    }

    /* renamed from: C */
    public static C1696I m3809C() {
        return (C1696I) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: D */
    public static C1697J m3810D(AbstractC1269j abstractC1269j, C1285r c1285r) {
        return (C1697J) AbstractC1297z.m2993t(DEFAULT_INSTANCE, abstractC1269j, c1285r);
    }

    /* renamed from: y */
    public static void m3811y(C1697J c1697j) {
        c1697j.version_ = 0;
    }

    /* renamed from: z */
    public static void m3812z(C1697J c1697j, C1267i c1267i) {
        c1697j.getClass();
        c1697j.keyValue_ = c1267i;
    }

    /* renamed from: A */
    public final AbstractC1269j m3813A() {
        return this.keyValue_;
    }

    /* renamed from: B */
    public final int m3814B() {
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"version_", "keyValue_"});
            case 3:
                return new C1697J();
            case 4:
                return new C1696I(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1697J.class) {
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
