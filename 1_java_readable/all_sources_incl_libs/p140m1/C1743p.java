package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.p */
/* loaded from: classes.dex */
public final class C1743p extends AbstractC1297z {
    private static final C1743p DEFAULT_INSTANCE;
    public static final int IV_SIZE_FIELD_NUMBER = 1;
    private static volatile InterfaceC1252a0 PARSER;
    private int ivSize_;

    static {
        C1743p c1743p = new C1743p();
        DEFAULT_INSTANCE = c1743p;
        AbstractC1297z.m2995v(C1743p.class, c1743p);
    }

    /* renamed from: B */
    public static C1741o m3946B() {
        return (C1741o) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: y */
    public static void m3947y(C1743p c1743p) {
        c1743p.ivSize_ = 16;
    }

    /* renamed from: z */
    public static C1743p m3948z() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: A */
    public final int m3949A() {
        return this.ivSize_;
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"ivSize_"});
            case 3:
                return new C1743p();
            case 4:
                return new C1741o(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1743p.class) {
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
