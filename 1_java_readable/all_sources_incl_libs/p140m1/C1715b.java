package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1267i;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.b */
/* loaded from: classes.dex */
public final class C1715b extends AbstractC1297z {
    private static final C1715b DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile InterfaceC1252a0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC1269j keyValue_ = AbstractC1269j.f4524c;
    private C1723f params_;
    private int version_;

    static {
        C1715b c1715b = new C1715b();
        DEFAULT_INSTANCE = c1715b;
        AbstractC1297z.m2995v(C1715b.class, c1715b);
    }

    /* renamed from: A */
    public static void m3854A(C1715b c1715b, C1723f c1723f) {
        c1715b.getClass();
        c1723f.getClass();
        c1715b.params_ = c1723f;
    }

    /* renamed from: E */
    public static C1713a m3855E() {
        return (C1713a) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: F */
    public static C1715b m3856F(AbstractC1269j abstractC1269j, C1285r c1285r) {
        return (C1715b) AbstractC1297z.m2993t(DEFAULT_INSTANCE, abstractC1269j, c1285r);
    }

    /* renamed from: y */
    public static void m3857y(C1715b c1715b) {
        c1715b.version_ = 0;
    }

    /* renamed from: z */
    public static void m3858z(C1715b c1715b, C1267i c1267i) {
        c1715b.getClass();
        c1715b.keyValue_ = c1267i;
    }

    /* renamed from: B */
    public final AbstractC1269j m3859B() {
        return this.keyValue_;
    }

    /* renamed from: C */
    public final C1723f m3860C() {
        C1723f c1723f = this.params_;
        return c1723f == null ? C1723f.m3878z() : c1723f;
    }

    /* renamed from: D */
    public final int m3861D() {
        return this.version_;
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"version_", "keyValue_", "params_"});
            case 3:
                return new C1715b();
            case 4:
                return new C1713a(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1715b.class) {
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
