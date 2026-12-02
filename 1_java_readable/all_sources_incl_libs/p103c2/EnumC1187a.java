package p103c2;

import p040K2.AbstractC0415l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: c2.a */
/* loaded from: classes.dex */
public final class EnumC1187a {

    /* renamed from: b */
    public static final EnumC1187a f4024b;

    /* renamed from: c */
    public static final EnumC1187a f4025c;

    /* renamed from: d */
    public static final EnumC1187a f4026d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC1187a[] f4027e;

    static {
        EnumC1187a enumC1187a = new EnumC1187a("COROUTINE_SUSPENDED", 0);
        f4024b = enumC1187a;
        EnumC1187a enumC1187a2 = new EnumC1187a("UNDECIDED", 1);
        f4025c = enumC1187a2;
        EnumC1187a enumC1187a3 = new EnumC1187a("RESUMED", 2);
        f4026d = enumC1187a3;
        EnumC1187a[] enumC1187aArr = {enumC1187a, enumC1187a2, enumC1187a3};
        f4027e = enumC1187aArr;
        AbstractC0415l.m955Y(enumC1187aArr);
    }

    public static EnumC1187a valueOf(String str) {
        return (EnumC1187a) Enum.valueOf(EnumC1187a.class, str);
    }

    public static EnumC1187a[] values() {
        return (EnumC1187a[]) f4027e.clone();
    }
}
