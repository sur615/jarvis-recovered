package p140m1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1260e0;
import com.google.crypto.tink.shaded.protobuf.C1267i;
import com.google.crypto.tink.shaded.protobuf.C1296y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1252a0;
import com.jarvis.assistant.data.model.GeminiConstants;
import p168u.AbstractC2179e;

/* renamed from: m1.Y */
/* loaded from: classes.dex */
public final class C1711Y extends AbstractC1297z {
    private static final C1711Y DEFAULT_INSTANCE;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile InterfaceC1252a0 PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private String typeUrl_ = GeminiConstants.RELEASE_API_KEY;
    private AbstractC1269j value_ = AbstractC1269j.f4524c;

    static {
        C1711Y c1711y = new C1711Y();
        DEFAULT_INSTANCE = c1711y;
        AbstractC1297z.m2995v(C1711Y.class, c1711y);
    }

    /* renamed from: A */
    public static void m3845A(C1711Y c1711y, EnumC1710X enumC1710X) {
        c1711y.getClass();
        if (enumC1710X != EnumC1710X.UNRECOGNIZED) {
            c1711y.keyMaterialType_ = enumC1710X.f6149b;
        } else {
            enumC1710X.getClass();
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    /* renamed from: B */
    public static C1711Y m3846B() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: F */
    public static C1709W m3847F() {
        return (C1709W) DEFAULT_INSTANCE.m2998j();
    }

    /* renamed from: y */
    public static void m3848y(C1711Y c1711y, String str) {
        c1711y.getClass();
        str.getClass();
        c1711y.typeUrl_ = str;
    }

    /* renamed from: z */
    public static void m3849z(C1711Y c1711y, C1267i c1267i) {
        c1711y.getClass();
        c1711y.value_ = c1267i;
    }

    /* renamed from: C */
    public final EnumC1710X m3850C() {
        int i = this.keyMaterialType_;
        EnumC1710X enumC1710X = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : EnumC1710X.REMOTE : EnumC1710X.ASYMMETRIC_PUBLIC : EnumC1710X.ASYMMETRIC_PRIVATE : EnumC1710X.SYMMETRIC : EnumC1710X.UNKNOWN_KEYMATERIAL;
        return enumC1710X == null ? EnumC1710X.UNRECOGNIZED : enumC1710X;
    }

    /* renamed from: D */
    public final String m3851D() {
        return this.typeUrl_;
    }

    /* renamed from: E */
    public final AbstractC1269j m3852E() {
        return this.value_;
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
                return new C1260e0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "keyMaterialType_"});
            case 3:
                return new C1711Y();
            case 4:
                return new C1709W(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC1252a0 interfaceC1252a0 = PARSER;
                if (interfaceC1252a0 == null) {
                    synchronized (C1711Y.class) {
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
