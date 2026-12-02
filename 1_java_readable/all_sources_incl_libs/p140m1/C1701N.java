package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1267i;
import com.google.crypto.tink.shaded.protobuf.C1273l;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import java.io.ByteArrayInputStream;
import p168u.AbstractC2179e;

/* renamed from: m1.N */
/* loaded from: classes.dex */
public final class C1701N extends AbstractC1297z {
    private static final C1701N DEFAULT_INSTANCE;
    public static final int ENCRYPTED_KEYSET_FIELD_NUMBER = 2;
    public static final int KEYSET_INFO_FIELD_NUMBER = 3;
    private static volatile InterfaceC1252a0 PARSER;
    private AbstractC1269j encryptedKeyset_ = AbstractC1269j.f4524c;
    private C1734k0 keysetInfo_;

    static {
        C1701N c1701n = new C1701N();
        DEFAULT_INSTANCE = c1701n;
        AbstractC1297z.m2995v(C1701N.class, c1701n);
    }

    /* renamed from: B */
    public static C1700M m3817B() {
        return (C1700M) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: C */
    public static C1701N m3818C(ByteArrayInputStream byteArrayInputStream, C1285r c1285r) {
        AbstractC1297z m2994u = AbstractC1297z.m2994u(DEFAULT_INSTANCE, new C1273l(byteArrayInputStream), c1285r);
        AbstractC1297z.m2989g(m2994u);
        return (C1701N) m2994u;
    }

    /* renamed from: y */
    public static void m3819y(C1701N c1701n, C1267i c1267i) {
        c1701n.getClass();
        c1701n.encryptedKeyset_ = c1267i;
    }

    /* renamed from: z */
    public static void m3820z(C1701N c1701n, C1734k0 c1734k0) {
        c1701n.getClass();
        c1701n.keysetInfo_ = c1734k0;
    }

    /* renamed from: A */
    public final AbstractC1269j m3821A() {
        return this.encryptedKeyset_;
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\t", new Object[]{"encryptedKeyset_", "keysetInfo_"});
            case 3:
                return new C1701N();
            case 4:
                return new C1700M(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1701N.class) {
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
