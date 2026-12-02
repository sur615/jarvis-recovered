package com.google.crypto.tink.shaded.protobuf;

import p168u.AbstractC2179e;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: com.google.crypto.tink.shaded.protobuf.u */
/* loaded from: classes.dex */
public final class EnumC1291u {

    /* renamed from: c */
    public static final EnumC1291u f4570c;

    /* renamed from: d */
    public static final EnumC1291u f4571d;

    /* renamed from: e */
    public static final EnumC1291u[] f4572e;

    /* renamed from: f */
    public static final /* synthetic */ EnumC1291u[] f4573f;

    /* renamed from: b */
    public final int f4574b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1291u EF0;

    static {
        EnumC1232G enumC1232G = EnumC1232G.DOUBLE;
        EnumC1291u enumC1291u = new EnumC1291u("DOUBLE", 0, 0, 1, enumC1232G);
        EnumC1232G enumC1232G2 = EnumC1232G.FLOAT;
        EnumC1291u enumC1291u2 = new EnumC1291u("FLOAT", 1, 1, 1, enumC1232G2);
        EnumC1232G enumC1232G3 = EnumC1232G.LONG;
        EnumC1291u enumC1291u3 = new EnumC1291u("INT64", 2, 2, 1, enumC1232G3);
        EnumC1291u enumC1291u4 = new EnumC1291u("UINT64", 3, 3, 1, enumC1232G3);
        EnumC1232G enumC1232G4 = EnumC1232G.INT;
        EnumC1291u enumC1291u5 = new EnumC1291u("INT32", 4, 4, 1, enumC1232G4);
        EnumC1291u enumC1291u6 = new EnumC1291u("FIXED64", 5, 5, 1, enumC1232G3);
        EnumC1291u enumC1291u7 = new EnumC1291u("FIXED32", 6, 6, 1, enumC1232G4);
        EnumC1232G enumC1232G5 = EnumC1232G.BOOLEAN;
        EnumC1291u enumC1291u8 = new EnumC1291u("BOOL", 7, 7, 1, enumC1232G5);
        EnumC1232G enumC1232G6 = EnumC1232G.STRING;
        EnumC1291u enumC1291u9 = new EnumC1291u("STRING", 8, 8, 1, enumC1232G6);
        EnumC1232G enumC1232G7 = EnumC1232G.MESSAGE;
        EnumC1291u enumC1291u10 = new EnumC1291u("MESSAGE", 9, 9, 1, enumC1232G7);
        EnumC1232G enumC1232G8 = EnumC1232G.BYTE_STRING;
        EnumC1291u enumC1291u11 = new EnumC1291u("BYTES", 10, 10, 1, enumC1232G8);
        EnumC1291u enumC1291u12 = new EnumC1291u("UINT32", 11, 11, 1, enumC1232G4);
        EnumC1232G enumC1232G9 = EnumC1232G.ENUM;
        EnumC1291u enumC1291u13 = new EnumC1291u("ENUM", 12, 12, 1, enumC1232G9);
        EnumC1291u enumC1291u14 = new EnumC1291u("SFIXED32", 13, 13, 1, enumC1232G4);
        EnumC1291u enumC1291u15 = new EnumC1291u("SFIXED64", 14, 14, 1, enumC1232G3);
        EnumC1291u enumC1291u16 = new EnumC1291u("SINT32", 15, 15, 1, enumC1232G4);
        EnumC1291u enumC1291u17 = new EnumC1291u("SINT64", 16, 16, 1, enumC1232G3);
        EnumC1291u enumC1291u18 = new EnumC1291u("GROUP", 17, 17, 1, enumC1232G7);
        EnumC1291u enumC1291u19 = new EnumC1291u("DOUBLE_LIST", 18, 18, 2, enumC1232G);
        EnumC1291u enumC1291u20 = new EnumC1291u("FLOAT_LIST", 19, 19, 2, enumC1232G2);
        EnumC1291u enumC1291u21 = new EnumC1291u("INT64_LIST", 20, 20, 2, enumC1232G3);
        EnumC1291u enumC1291u22 = new EnumC1291u("UINT64_LIST", 21, 21, 2, enumC1232G3);
        EnumC1291u enumC1291u23 = new EnumC1291u("INT32_LIST", 22, 22, 2, enumC1232G4);
        EnumC1291u enumC1291u24 = new EnumC1291u("FIXED64_LIST", 23, 23, 2, enumC1232G3);
        EnumC1291u enumC1291u25 = new EnumC1291u("FIXED32_LIST", 24, 24, 2, enumC1232G4);
        EnumC1291u enumC1291u26 = new EnumC1291u("BOOL_LIST", 25, 25, 2, enumC1232G5);
        EnumC1291u enumC1291u27 = new EnumC1291u("STRING_LIST", 26, 26, 2, enumC1232G6);
        EnumC1291u enumC1291u28 = new EnumC1291u("MESSAGE_LIST", 27, 27, 2, enumC1232G7);
        EnumC1291u enumC1291u29 = new EnumC1291u("BYTES_LIST", 28, 28, 2, enumC1232G8);
        EnumC1291u enumC1291u30 = new EnumC1291u("UINT32_LIST", 29, 29, 2, enumC1232G4);
        EnumC1291u enumC1291u31 = new EnumC1291u("ENUM_LIST", 30, 30, 2, enumC1232G9);
        EnumC1291u enumC1291u32 = new EnumC1291u("SFIXED32_LIST", 31, 31, 2, enumC1232G4);
        EnumC1291u enumC1291u33 = new EnumC1291u("SFIXED64_LIST", 32, 32, 2, enumC1232G3);
        EnumC1291u enumC1291u34 = new EnumC1291u("SINT32_LIST", 33, 33, 2, enumC1232G4);
        EnumC1291u enumC1291u35 = new EnumC1291u("SINT64_LIST", 34, 34, 2, enumC1232G3);
        EnumC1291u enumC1291u36 = new EnumC1291u("DOUBLE_LIST_PACKED", 35, 35, 3, enumC1232G);
        f4570c = enumC1291u36;
        EnumC1291u enumC1291u37 = new EnumC1291u("FLOAT_LIST_PACKED", 36, 36, 3, enumC1232G2);
        EnumC1291u enumC1291u38 = new EnumC1291u("INT64_LIST_PACKED", 37, 37, 3, enumC1232G3);
        EnumC1291u enumC1291u39 = new EnumC1291u("UINT64_LIST_PACKED", 38, 38, 3, enumC1232G3);
        EnumC1291u enumC1291u40 = new EnumC1291u("INT32_LIST_PACKED", 39, 39, 3, enumC1232G4);
        EnumC1291u enumC1291u41 = new EnumC1291u("FIXED64_LIST_PACKED", 40, 40, 3, enumC1232G3);
        EnumC1291u enumC1291u42 = new EnumC1291u("FIXED32_LIST_PACKED", 41, 41, 3, enumC1232G4);
        EnumC1291u enumC1291u43 = new EnumC1291u("BOOL_LIST_PACKED", 42, 42, 3, enumC1232G5);
        EnumC1291u enumC1291u44 = new EnumC1291u("UINT32_LIST_PACKED", 43, 43, 3, enumC1232G4);
        EnumC1291u enumC1291u45 = new EnumC1291u("ENUM_LIST_PACKED", 44, 44, 3, enumC1232G9);
        EnumC1291u enumC1291u46 = new EnumC1291u("SFIXED32_LIST_PACKED", 45, 45, 3, enumC1232G4);
        EnumC1291u enumC1291u47 = new EnumC1291u("SFIXED64_LIST_PACKED", 46, 46, 3, enumC1232G3);
        EnumC1291u enumC1291u48 = new EnumC1291u("SINT32_LIST_PACKED", 47, 47, 3, enumC1232G4);
        EnumC1291u enumC1291u49 = new EnumC1291u("SINT64_LIST_PACKED", 48, 48, 3, enumC1232G3);
        f4571d = enumC1291u49;
        f4573f = new EnumC1291u[]{enumC1291u, enumC1291u2, enumC1291u3, enumC1291u4, enumC1291u5, enumC1291u6, enumC1291u7, enumC1291u8, enumC1291u9, enumC1291u10, enumC1291u11, enumC1291u12, enumC1291u13, enumC1291u14, enumC1291u15, enumC1291u16, enumC1291u17, enumC1291u18, enumC1291u19, enumC1291u20, enumC1291u21, enumC1291u22, enumC1291u23, enumC1291u24, enumC1291u25, enumC1291u26, enumC1291u27, enumC1291u28, enumC1291u29, enumC1291u30, enumC1291u31, enumC1291u32, enumC1291u33, enumC1291u34, enumC1291u35, enumC1291u36, enumC1291u37, enumC1291u38, enumC1291u39, enumC1291u40, enumC1291u41, enumC1291u42, enumC1291u43, enumC1291u44, enumC1291u45, enumC1291u46, enumC1291u47, enumC1291u48, enumC1291u49, new EnumC1291u("GROUP_LIST", 49, 49, 2, enumC1232G7), new EnumC1291u("MAP", 50, 50, 4, EnumC1232G.VOID)};
        EnumC1291u[] values = values();
        f4572e = new EnumC1291u[values.length];
        for (EnumC1291u enumC1291u50 : values) {
            f4572e[enumC1291u50.f4574b] = enumC1291u50;
        }
    }

    public EnumC1291u(String str, int i, int i3, int i4, EnumC1232G enumC1232G) {
        this.f4574b = i3;
        int m4564a = AbstractC2179e.m4564a(i4);
        if (m4564a == 1) {
            enumC1232G.getClass();
        } else if (m4564a == 3) {
            enumC1232G.getClass();
        }
        if (i4 == 1) {
            enumC1232G.ordinal();
        }
    }

    public static EnumC1291u valueOf(String str) {
        return (EnumC1291u) Enum.valueOf(EnumC1291u.class, str);
    }

    public static EnumC1291u[] values() {
        return (EnumC1291u[]) f4573f.clone();
    }

    /* renamed from: a */
    public final int m2977a() {
        return this.f4574b;
    }
}
