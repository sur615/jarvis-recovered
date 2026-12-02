package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.L */
/* loaded from: classes.dex */
public final class C1699L extends AbstractC1297z {
    private static final C1699L DEFAULT_INSTANCE;
    private static volatile InterfaceC1252a0 PARSER;

    static {
        C1699L c1699l = new C1699L();
        DEFAULT_INSTANCE = c1699l;
        AbstractC1297z.m2995v(C1699L.class, c1699l);
    }

    /* renamed from: y */
    public static C1699L m3815y() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: z */
    public static C1699L m3816z(AbstractC1269j abstractC1269j, C1285r c1285r) {
        return (C1699L) AbstractC1297z.m2993t(DEFAULT_INSTANCE, abstractC1269j, c1285r);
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0000", null);
            case 3:
                return new C1699L();
            case 4:
                return new C1698K(DEFAULT_INSTANCE, 0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1699L.class) {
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
