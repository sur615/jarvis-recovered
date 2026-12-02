package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.T */
/* loaded from: classes.dex */
public final class C1706T extends AbstractC1297z {
    private static final C1706T DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile InterfaceC1252a0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 3;
    private int keySize_;
    private C1708V params_;
    private int version_;

    static {
        C1706T c1706t = new C1706T();
        DEFAULT_INSTANCE = c1706t;
        AbstractC1297z.m2995v(C1706T.class, c1706t);
    }

    /* renamed from: A */
    public static C1706T m3832A() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: D */
    public static C1705S m3833D() {
        return (C1705S) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: E */
    public static C1706T m3834E(AbstractC1269j abstractC1269j, C1285r c1285r) {
        return (C1706T) AbstractC1297z.m2993t(DEFAULT_INSTANCE, abstractC1269j, c1285r);
    }

    /* renamed from: y */
    public static void m3835y(C1706T c1706t, C1708V c1708v) {
        c1706t.getClass();
        c1706t.params_ = c1708v;
    }

    /* renamed from: z */
    public static void m3836z(C1706T c1706t, int i) {
        c1706t.keySize_ = i;
    }

    /* renamed from: B */
    public final int m3837B() {
        return this.keySize_;
    }

    /* renamed from: C */
    public final C1708V m3838C() {
        C1708V c1708v = this.params_;
        return c1708v == null ? C1708V.m3839A() : c1708v;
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u000b\u0003\u000b", new Object[]{"params_", "keySize_", "version_"});
            case 3:
                return new C1706T();
            case 4:
                return new C1705S(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1706T.class) {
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
