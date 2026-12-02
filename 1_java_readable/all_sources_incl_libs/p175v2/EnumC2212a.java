package p175v2;

import p040K2.AbstractC0415l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: v2.a */
/* loaded from: classes.dex */
public final class EnumC2212a {

    /* renamed from: b */
    public static final EnumC2212a f7271b;

    /* renamed from: c */
    public static final EnumC2212a f7272c;

    /* renamed from: d */
    public static final EnumC2212a f7273d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC2212a[] f7274e;

    static {
        EnumC2212a enumC2212a = new EnumC2212a("SUSPEND", 0);
        f7271b = enumC2212a;
        EnumC2212a enumC2212a2 = new EnumC2212a("DROP_OLDEST", 1);
        f7272c = enumC2212a2;
        EnumC2212a enumC2212a3 = new EnumC2212a("DROP_LATEST", 2);
        f7273d = enumC2212a3;
        EnumC2212a[] enumC2212aArr = {enumC2212a, enumC2212a2, enumC2212a3};
        f7274e = enumC2212aArr;
        AbstractC0415l.m955Y(enumC2212aArr);
    }

    public static EnumC2212a valueOf(String str) {
        return (EnumC2212a) Enum.valueOf(EnumC2212a.class, str);
    }

    public static EnumC2212a[] values() {
        return (EnumC2212a[]) f7274e.clone();
    }
}
