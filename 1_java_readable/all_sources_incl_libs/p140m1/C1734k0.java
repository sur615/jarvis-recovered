package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1253b;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1258d0;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1228C;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.k0 */
/* loaded from: classes.dex */
public final class C1734k0 extends AbstractC1297z {
    private static final C1734k0 DEFAULT_INSTANCE;
    public static final int KEY_INFO_FIELD_NUMBER = 2;
    private static volatile InterfaceC1252a0 PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private InterfaceC1228C keyInfo_ = C1258d0.f4500e;
    private int primaryKeyId_;

    static {
        C1734k0 c1734k0 = new C1734k0();
        DEFAULT_INSTANCE = c1734k0;
        AbstractC1297z.m2995v(C1734k0.class, c1734k0);
    }

    /* renamed from: B */
    public static C1728h0 m3919B() {
        return (C1728h0) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: y */
    public static void m3920y(C1734k0 c1734k0, int i) {
        c1734k0.primaryKeyId_ = i;
    }

    /* renamed from: z */
    public static void m3921z(C1734k0 c1734k0, C1732j0 c1732j0) {
        c1734k0.getClass();
        InterfaceC1228C interfaceC1228C = c1734k0.keyInfo_;
        if (!((AbstractC1253b) interfaceC1228C).f4491b) {
            int size = interfaceC1228C.size();
            c1734k0.keyInfo_ = interfaceC1228C.mo2673c(size == 0 ? 10 : size * 2);
        }
        c1734k0.keyInfo_.add(c1732j0);
    }

    /* renamed from: A */
    public final C1732j0 m3922A() {
        return (C1732j0) this.keyInfo_.get(0);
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "keyInfo_", C1732j0.class});
            case 3:
                return new C1734k0();
            case 4:
                return new C1728h0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1734k0.class) {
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
