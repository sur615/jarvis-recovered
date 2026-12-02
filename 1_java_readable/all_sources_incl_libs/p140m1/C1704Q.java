package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1267i;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.Q */
/* loaded from: classes.dex */
public final class C1704Q extends AbstractC1297z {
    private static final C1704Q DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC1252a0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC1269j keyValue_ = AbstractC1269j.f4524c;
    private C1708V params_;
    private int version_;

    static {
        C1704Q c1704q = new C1704Q();
        DEFAULT_INSTANCE = c1704q;
        AbstractC1297z.m2995v(C1704Q.class, c1704q);
    }

    /* renamed from: A */
    public static void m3823A(C1704Q c1704q, C1267i c1267i) {
        c1704q.getClass();
        c1704q.keyValue_ = c1267i;
    }

    /* renamed from: B */
    public static C1704Q m3824B() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: F */
    public static C1703P m3825F() {
        return (C1703P) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: G */
    public static C1704Q m3826G(AbstractC1269j abstractC1269j, C1285r c1285r) {
        return (C1704Q) AbstractC1297z.m2993t(DEFAULT_INSTANCE, abstractC1269j, c1285r);
    }

    /* renamed from: y */
    public static void m3827y(C1704Q c1704q) {
        c1704q.version_ = 0;
    }

    /* renamed from: z */
    public static void m3828z(C1704Q c1704q, C1708V c1708v) {
        c1704q.getClass();
        c1708v.getClass();
        c1704q.params_ = c1708v;
    }

    /* renamed from: C */
    public final AbstractC1269j m3829C() {
        return this.keyValue_;
    }

    /* renamed from: D */
    public final C1708V m3830D() {
        C1708V c1708v = this.params_;
        return c1708v == null ? C1708V.m3839A() : c1708v;
    }

    /* renamed from: E */
    public final int m3831E() {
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
                return new C1704Q();
            case 4:
                return new C1703P(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1704Q.class) {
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
