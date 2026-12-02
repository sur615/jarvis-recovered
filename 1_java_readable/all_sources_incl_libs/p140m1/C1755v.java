package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.v */
/* loaded from: classes.dex */
public final class C1755v extends AbstractC1297z {
    private static final C1755v DEFAULT_INSTANCE;
    public static final int IV_SIZE_FIELD_NUMBER = 1;
    private static volatile InterfaceC1252a0 PARSER;
    private int ivSize_;

    static {
        C1755v c1755v = new C1755v();
        DEFAULT_INSTANCE = c1755v;
        AbstractC1297z.m2995v(C1755v.class, c1755v);
    }

    /* renamed from: B */
    public static C1753u m3983B() {
        return (C1753u) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: y */
    public static void m3984y(C1755v c1755v) {
        c1755v.ivSize_ = 16;
    }

    /* renamed from: z */
    public static C1755v m3985z() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: A */
    public final int m3986A() {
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
                return new C1755v();
            case 4:
                return new C1753u(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1755v.class) {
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
