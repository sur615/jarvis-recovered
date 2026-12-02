package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.t */
/* loaded from: classes.dex */
public final class C1751t extends AbstractC1297z {
    private static final C1751t DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile InterfaceC1252a0 PARSER;
    private int keySize_;
    private C1755v params_;

    static {
        C1751t c1751t = new C1751t();
        DEFAULT_INSTANCE = c1751t;
        AbstractC1297z.m2995v(C1751t.class, c1751t);
    }

    /* renamed from: C */
    public static C1749s m3971C() {
        return (C1749s) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: D */
    public static C1751t m3972D(AbstractC1269j abstractC1269j, C1285r c1285r) {
        return (C1751t) AbstractC1297z.m2993t(DEFAULT_INSTANCE, abstractC1269j, c1285r);
    }

    /* renamed from: y */
    public static void m3973y(C1751t c1751t, C1755v c1755v) {
        c1751t.getClass();
        c1751t.params_ = c1755v;
    }

    /* renamed from: z */
    public static void m3974z(C1751t c1751t, int i) {
        c1751t.keySize_ = i;
    }

    /* renamed from: A */
    public final int m3975A() {
        return this.keySize_;
    }

    /* renamed from: B */
    public final C1755v m3976B() {
        C1755v c1755v = this.params_;
        return c1755v == null ? C1755v.m3985z() : c1755v;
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"params_", "keySize_"});
            case 3:
                return new C1751t();
            case 4:
                return new C1749s(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1751t.class) {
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
