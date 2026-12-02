package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.V */
/* loaded from: classes.dex */
public final class C1708V extends AbstractC1297z {
    private static final C1708V DEFAULT_INSTANCE;
    public static final int HASH_FIELD_NUMBER = 1;
    private static volatile InterfaceC1252a0 PARSER = null;
    public static final int TAG_SIZE_FIELD_NUMBER = 2;
    private int hash_;
    private int tagSize_;

    static {
        C1708V c1708v = new C1708V();
        DEFAULT_INSTANCE = c1708v;
        AbstractC1297z.m2995v(C1708V.class, c1708v);
    }

    /* renamed from: A */
    public static C1708V m3839A() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: D */
    public static C1707U m3840D() {
        return (C1707U) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: y */
    public static void m3841y(C1708V c1708v, EnumC1702O enumC1702O) {
        c1708v.getClass();
        c1708v.hash_ = enumC1702O.m3822a();
    }

    /* renamed from: z */
    public static void m3842z(C1708V c1708v, int i) {
        c1708v.tagSize_ = i;
    }

    /* renamed from: B */
    public final EnumC1702O m3843B() {
        int i = this.hash_;
        EnumC1702O enumC1702O = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? null : EnumC1702O.SHA224 : EnumC1702O.SHA512 : EnumC1702O.SHA256 : EnumC1702O.SHA384 : EnumC1702O.SHA1 : EnumC1702O.UNKNOWN_HASH;
        return enumC1702O == null ? EnumC1702O.UNRECOGNIZED : enumC1702O;
    }

    /* renamed from: C */
    public final int m3844C() {
        return this.tagSize_;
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"hash_", "tagSize_"});
            case 3:
                return new C1708V();
            case 4:
                return new C1707U(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1708V.class) {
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
