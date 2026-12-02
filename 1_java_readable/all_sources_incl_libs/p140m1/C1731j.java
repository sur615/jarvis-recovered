package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.j */
/* loaded from: classes.dex */
public final class C1731j extends AbstractC1297z {
    public static final int AES_CTR_KEY_FORMAT_FIELD_NUMBER = 1;
    private static final C1731j DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FORMAT_FIELD_NUMBER = 2;
    private static volatile InterfaceC1252a0 PARSER;
    private C1739n aesCtrKeyFormat_;
    private C1706T hmacKeyFormat_;

    static {
        C1731j c1731j = new C1731j();
        DEFAULT_INSTANCE = c1731j;
        AbstractC1297z.m2995v(C1731j.class, c1731j);
    }

    /* renamed from: C */
    public static C1729i m3907C() {
        return (C1729i) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: D */
    public static C1731j m3908D(AbstractC1269j abstractC1269j, C1285r c1285r) {
        return (C1731j) AbstractC1297z.m2993t(DEFAULT_INSTANCE, abstractC1269j, c1285r);
    }

    /* renamed from: y */
    public static void m3909y(C1731j c1731j, C1739n c1739n) {
        c1731j.getClass();
        c1731j.aesCtrKeyFormat_ = c1739n;
    }

    /* renamed from: z */
    public static void m3910z(C1731j c1731j, C1706T c1706t) {
        c1731j.getClass();
        c1731j.hmacKeyFormat_ = c1706t;
    }

    /* renamed from: A */
    public final C1739n m3911A() {
        C1739n c1739n = this.aesCtrKeyFormat_;
        return c1739n == null ? C1739n.m3937A() : c1739n;
    }

    /* renamed from: B */
    public final C1706T m3912B() {
        C1706T c1706t = this.hmacKeyFormat_;
        return c1706t == null ? C1706T.m3832A() : c1706t;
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"aesCtrKeyFormat_", "hmacKeyFormat_"});
            case 3:
                return new C1731j();
            case 4:
                return new C1729i(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1731j.class) {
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
