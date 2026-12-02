package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import com.jarvis.assistant.data.model.GeminiConstants;
import p168u.AbstractC2179e;

/* renamed from: m1.j0 */
/* loaded from: classes.dex */
public final class C1732j0 extends AbstractC1297z {
    private static final C1732j0 DEFAULT_INSTANCE;
    public static final int KEY_ID_FIELD_NUMBER = 3;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
    private static volatile InterfaceC1252a0 PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    private int keyId_;
    private int outputPrefixType_;
    private int status_;
    private String typeUrl_ = GeminiConstants.RELEASE_API_KEY;

    static {
        C1732j0 c1732j0 = new C1732j0();
        DEFAULT_INSTANCE = c1732j0;
        AbstractC1297z.m2995v(C1732j0.class, c1732j0);
    }

    /* renamed from: A */
    public static void m3913A(C1732j0 c1732j0, EnumC1712Z enumC1712Z) {
        c1732j0.getClass();
        c1732j0.status_ = enumC1712Z.m3853a();
    }

    /* renamed from: B */
    public static void m3914B(C1732j0 c1732j0, int i) {
        c1732j0.keyId_ = i;
    }

    /* renamed from: D */
    public static C1730i0 m3915D() {
        return (C1730i0) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: y */
    public static void m3916y(C1732j0 c1732j0, String str) {
        c1732j0.getClass();
        str.getClass();
        c1732j0.typeUrl_ = str;
    }

    /* renamed from: z */
    public static void m3917z(C1732j0 c1732j0, EnumC1748r0 enumC1748r0) {
        c1732j0.getClass();
        c1732j0.outputPrefixType_ = enumC1748r0.m3970b();
    }

    /* renamed from: C */
    public final int m3918C() {
        return this.keyId_;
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"typeUrl_", "status_", "keyId_", "outputPrefixType_"});
            case 3:
                return new C1732j0();
            case 4:
                return new C1730i0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1732j0.class) {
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
