package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.f0 */
/* loaded from: classes.dex */
public final class C1724f0 extends AbstractC1297z {
    private static final C1724f0 DEFAULT_INSTANCE;
    public static final int KEY_DATA_FIELD_NUMBER = 1;
    public static final int KEY_ID_FIELD_NUMBER = 3;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
    private static volatile InterfaceC1252a0 PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    private C1711Y keyData_;
    private int keyId_;
    private int outputPrefixType_;
    private int status_;

    static {
        C1724f0 c1724f0 = new C1724f0();
        DEFAULT_INSTANCE = c1724f0;
        AbstractC1297z.m2995v(C1724f0.class, c1724f0);
    }

    /* renamed from: A */
    public static void m3880A(C1724f0 c1724f0) {
        EnumC1712Z enumC1712Z = EnumC1712Z.ENABLED;
        c1724f0.getClass();
        c1724f0.status_ = enumC1712Z.m3853a();
    }

    /* renamed from: B */
    public static void m3881B(C1724f0 c1724f0, int i) {
        c1724f0.keyId_ = i;
    }

    /* renamed from: H */
    public static C1722e0 m3882H() {
        return (C1722e0) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: y */
    public static void m3883y(C1724f0 c1724f0, C1711Y c1711y) {
        c1724f0.getClass();
        c1724f0.keyData_ = c1711y;
    }

    /* renamed from: z */
    public static void m3884z(C1724f0 c1724f0, EnumC1748r0 enumC1748r0) {
        c1724f0.getClass();
        c1724f0.outputPrefixType_ = enumC1748r0.m3970b();
    }

    /* renamed from: C */
    public final C1711Y m3885C() {
        C1711Y c1711y = this.keyData_;
        return c1711y == null ? C1711Y.m3846B() : c1711y;
    }

    /* renamed from: D */
    public final int m3886D() {
        return this.keyId_;
    }

    /* renamed from: E */
    public final EnumC1748r0 m3887E() {
        EnumC1748r0 m3969a = EnumC1748r0.m3969a(this.outputPrefixType_);
        return m3969a == null ? EnumC1748r0.UNRECOGNIZED : m3969a;
    }

    /* renamed from: F */
    public final EnumC1712Z m3888F() {
        int i = this.status_;
        EnumC1712Z enumC1712Z = i != 0 ? i != 1 ? i != 2 ? i != 3 ? null : EnumC1712Z.DESTROYED : EnumC1712Z.DISABLED : EnumC1712Z.ENABLED : EnumC1712Z.UNKNOWN_STATUS;
        return enumC1712Z == null ? EnumC1712Z.UNRECOGNIZED : enumC1712Z;
    }

    /* renamed from: G */
    public final boolean m3889G() {
        return this.keyData_ != null;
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"keyData_", "status_", "keyId_", "outputPrefixType_"});
            case 3:
                return new C1724f0();
            case 4:
                return new C1722e0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1724f0.class) {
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
