package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import com.jarvis.assistant.data.model.GeminiConstants;
import p168u.AbstractC2179e;

/* renamed from: m1.q0 */
/* loaded from: classes.dex */
public final class C1746q0 extends AbstractC1297z {
    private static final C1746q0 DEFAULT_INSTANCE;
    public static final int DEK_TEMPLATE_FIELD_NUMBER = 2;
    public static final int KEK_URI_FIELD_NUMBER = 1;
    private static volatile InterfaceC1252a0 PARSER;
    private C1716b0 dekTemplate_;
    private String kekUri_ = GeminiConstants.RELEASE_API_KEY;

    static {
        C1746q0 c1746q0 = new C1746q0();
        DEFAULT_INSTANCE = c1746q0;
        AbstractC1297z.m2995v(C1746q0.class, c1746q0);
    }

    /* renamed from: C */
    public static C1746q0 m3956C(AbstractC1269j abstractC1269j, C1285r c1285r) {
        return (C1746q0) AbstractC1297z.m2993t(DEFAULT_INSTANCE, abstractC1269j, c1285r);
    }

    /* renamed from: y */
    public static C1746q0 m3957y() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: A */
    public final String m3958A() {
        return this.kekUri_;
    }

    /* renamed from: B */
    public final boolean m3959B() {
        return this.dekTemplate_ != null;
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"kekUri_", "dekTemplate_"});
            case 3:
                return new C1746q0();
            case 4:
                return new C1698K(DEFAULT_INSTANCE, 3);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1746q0.class) {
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

    /* renamed from: z */
    public final C1716b0 m3960z() {
        C1716b0 c1716b0 = this.dekTemplate_;
        return c1716b0 == null ? C1716b0.m3863B() : c1716b0;
    }
}
