package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import p168u.AbstractC2179e;

/* renamed from: m1.h */
/* loaded from: classes.dex */
public final class C1727h extends AbstractC1297z {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final C1727h DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile InterfaceC1252a0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C1735l aesCtrKey_;
    private C1704Q hmacKey_;
    private int version_;

    static {
        C1727h c1727h = new C1727h();
        DEFAULT_INSTANCE = c1727h;
        AbstractC1297z.m2995v(C1727h.class, c1727h);
    }

    /* renamed from: A */
    public static void m3899A(C1727h c1727h, C1704Q c1704q) {
        c1727h.getClass();
        c1704q.getClass();
        c1727h.hmacKey_ = c1704q;
    }

    /* renamed from: E */
    public static C1725g m3900E() {
        return (C1725g) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: F */
    public static C1727h m3901F(AbstractC1269j abstractC1269j, C1285r c1285r) {
        return (C1727h) AbstractC1297z.m2993t(DEFAULT_INSTANCE, abstractC1269j, c1285r);
    }

    /* renamed from: y */
    public static void m3902y(C1727h c1727h) {
        c1727h.version_ = 0;
    }

    /* renamed from: z */
    public static void m3903z(C1727h c1727h, C1735l c1735l) {
        c1727h.getClass();
        c1735l.getClass();
        c1727h.aesCtrKey_ = c1735l;
    }

    /* renamed from: B */
    public final C1735l m3904B() {
        C1735l c1735l = this.aesCtrKey_;
        return c1735l == null ? C1735l.m3924B() : c1735l;
    }

    /* renamed from: C */
    public final C1704Q m3905C() {
        C1704Q c1704q = this.hmacKey_;
        return c1704q == null ? C1704Q.m3824B() : c1704q;
    }

    /* renamed from: D */
    public final int m3906D() {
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"version_", "aesCtrKey_", "hmacKey_"});
            case 3:
                return new C1727h();
            case 4:
                return new C1725g(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1727h.class) {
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
