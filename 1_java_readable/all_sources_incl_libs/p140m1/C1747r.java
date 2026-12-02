package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1267i;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.r */
/* loaded from: classes.dex */
public final class C1747r extends AbstractC1297z {
    private static final C1747r DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC1252a0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC1269j keyValue_ = AbstractC1269j.f4524c;
    private C1755v params_;
    private int version_;

    static {
        C1747r c1747r = new C1747r();
        DEFAULT_INSTANCE = c1747r;
        AbstractC1297z.m2995v(C1747r.class, c1747r);
    }

    /* renamed from: A */
    public static void m3961A(C1747r c1747r, C1267i c1267i) {
        c1747r.getClass();
        c1747r.keyValue_ = c1267i;
    }

    /* renamed from: E */
    public static C1745q m3962E() {
        return (C1745q) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: F */
    public static C1747r m3963F(AbstractC1269j abstractC1269j, C1285r c1285r) {
        return (C1747r) AbstractC1297z.m2993t(DEFAULT_INSTANCE, abstractC1269j, c1285r);
    }

    /* renamed from: y */
    public static void m3964y(C1747r c1747r) {
        c1747r.version_ = 0;
    }

    /* renamed from: z */
    public static void m3965z(C1747r c1747r, C1755v c1755v) {
        c1747r.getClass();
        c1755v.getClass();
        c1747r.params_ = c1755v;
    }

    /* renamed from: B */
    public final AbstractC1269j m3966B() {
        return this.keyValue_;
    }

    /* renamed from: C */
    public final C1755v m3967C() {
        C1755v c1755v = this.params_;
        return c1755v == null ? C1755v.m3985z() : c1755v;
    }

    /* renamed from: D */
    public final int m3968D() {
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 3:
                return new C1747r();
            case 4:
                return new C1745q(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1747r.class) {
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
