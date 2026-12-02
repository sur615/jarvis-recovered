package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1258d0;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1228C;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import com.jarvis.assistant.data.model.GeminiConstants;
import p168u.AbstractC2179e;

/* renamed from: m1.s0 */
/* loaded from: classes.dex */
public final class C1750s0 extends AbstractC1297z {
    public static final int CONFIG_NAME_FIELD_NUMBER = 1;
    private static final C1750s0 DEFAULT_INSTANCE;
    public static final int ENTRY_FIELD_NUMBER = 2;
    private static volatile InterfaceC1252a0 PARSER;
    private String configName_ = GeminiConstants.RELEASE_API_KEY;
    private InterfaceC1228C entry_ = C1258d0.f4500e;

    static {
        C1750s0 c1750s0 = new C1750s0();
        DEFAULT_INSTANCE = c1750s0;
        AbstractC1297z.m2995v(C1750s0.class, c1750s0);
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"configName_", "entry_", C1718c0.class});
            case 3:
                return new C1750s0();
            case 4:
                return new C1698K(DEFAULT_INSTANCE, 4);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1750s0.class) {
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
