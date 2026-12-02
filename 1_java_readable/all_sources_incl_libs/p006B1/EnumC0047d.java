package p006B1;

import p040K2.AbstractC0415l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: B1.d */
/* loaded from: classes.dex */
public final class EnumC0047d {

    /* renamed from: b */
    public static final EnumC0047d f137b;

    /* renamed from: c */
    public static final EnumC0047d f138c;

    /* renamed from: d */
    public static final EnumC0047d f139d;

    /* renamed from: e */
    public static final EnumC0047d f140e;

    /* renamed from: f */
    public static final EnumC0047d f141f;

    /* renamed from: g */
    public static final EnumC0047d f142g;

    /* renamed from: h */
    public static final EnumC0047d f143h;

    /* renamed from: i */
    public static final /* synthetic */ EnumC0047d[] f144i;

    static {
        EnumC0047d enumC0047d = new EnumC0047d("UNKNOWN", 0);
        f137b = enumC0047d;
        EnumC0047d enumC0047d2 = new EnumC0047d("VERIFIED_GOAL", 1);
        f138c = enumC0047d2;
        EnumC0047d enumC0047d3 = new EnumC0047d("TARGET_NOT_FOUND", 2);
        f139d = enumC0047d3;
        EnumC0047d enumC0047d4 = new EnumC0047d("END_REACHED", 3);
        f140e = enumC0047d4;
        EnumC0047d enumC0047d5 = new EnumC0047d("NO_PROGRESS", 4);
        f141f = enumC0047d5;
        EnumC0047d enumC0047d6 = new EnumC0047d("LOADING", 5);
        EnumC0047d enumC0047d7 = new EnumC0047d("NEEDS_LOGIN", 6);
        EnumC0047d enumC0047d8 = new EnumC0047d("AMBIGUOUS", 7);
        f142g = enumC0047d8;
        EnumC0047d enumC0047d9 = new EnumC0047d("SAFETY_LIMIT", 8);
        f143h = enumC0047d9;
        EnumC0047d[] enumC0047dArr = {enumC0047d, enumC0047d2, enumC0047d3, enumC0047d4, enumC0047d5, enumC0047d6, enumC0047d7, enumC0047d8, enumC0047d9, new EnumC0047d("CANCELLED", 9)};
        f144i = enumC0047dArr;
        AbstractC0415l.m955Y(enumC0047dArr);
    }

    public static EnumC0047d valueOf(String str) {
        return (EnumC0047d) Enum.valueOf(EnumC0047d.class, str);
    }

    public static EnumC0047d[] values() {
        return (EnumC0047d[]) f144i.clone();
    }
}
