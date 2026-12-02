package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.n */
/* loaded from: classes.dex */
public final class C1739n extends AbstractC1297z {
    private static final C1739n DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile InterfaceC1252a0 PARSER;
    private int keySize_;
    private C1743p params_;

    static {
        C1739n c1739n = new C1739n();
        DEFAULT_INSTANCE = c1739n;
        AbstractC1297z.m2995v(C1739n.class, c1739n);
    }

    /* renamed from: A */
    public static C1739n m3937A() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: D */
    public static C1737m m3938D() {
        return (C1737m) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: y */
    public static void m3939y(C1739n c1739n, C1743p c1743p) {
        c1739n.getClass();
        c1739n.params_ = c1743p;
    }

    /* renamed from: z */
    public static void m3940z(C1739n c1739n, int i) {
        c1739n.keySize_ = i;
    }

    /* renamed from: B */
    public final int m3941B() {
        return this.keySize_;
    }

    /* renamed from: C */
    public final C1743p m3942C() {
        C1743p c1743p = this.params_;
        return c1743p == null ? C1743p.m3948z() : c1743p;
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"params_", "keySize_"});
            case 3:
                return new C1739n();
            case 4:
                return new C1737m(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1739n.class) {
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
