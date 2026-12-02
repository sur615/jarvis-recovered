package p006B1;

import p040K2.AbstractC0415l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: B1.v */
/* loaded from: classes.dex */
public final class EnumC0065v {

    /* renamed from: b */
    public static final EnumC0065v f293b;

    /* renamed from: c */
    public static final EnumC0065v f294c;

    /* renamed from: d */
    public static final EnumC0065v f295d;

    /* renamed from: e */
    public static final EnumC0065v f296e;

    /* renamed from: f */
    public static final EnumC0065v f297f;

    /* renamed from: g */
    public static final EnumC0065v f298g;

    /* renamed from: h */
    public static final EnumC0065v f299h;

    /* renamed from: i */
    public static final EnumC0065v f300i;

    /* renamed from: j */
    public static final EnumC0065v f301j;

    /* renamed from: k */
    public static final EnumC0065v f302k;

    /* renamed from: l */
    public static final /* synthetic */ EnumC0065v[] f303l;

    static {
        EnumC0065v enumC0065v = new EnumC0065v("PENDING", 0);
        f293b = enumC0065v;
        EnumC0065v enumC0065v2 = new EnumC0065v("READY", 1);
        f294c = enumC0065v2;
        EnumC0065v enumC0065v3 = new EnumC0065v("RUNNING", 2);
        f295d = enumC0065v3;
        EnumC0065v enumC0065v4 = new EnumC0065v("WAITING_FOR_UI", 3);
        f296e = enumC0065v4;
        EnumC0065v enumC0065v5 = new EnumC0065v("VERIFYING", 4);
        f297f = enumC0065v5;
        EnumC0065v enumC0065v6 = new EnumC0065v("COMPLETED", 5);
        f298g = enumC0065v6;
        EnumC0065v enumC0065v7 = new EnumC0065v("RECOVERING", 6);
        f299h = enumC0065v7;
        EnumC0065v enumC0065v8 = new EnumC0065v("BLOCKED", 7);
        f300i = enumC0065v8;
        EnumC0065v enumC0065v9 = new EnumC0065v("FAILED", 8);
        f301j = enumC0065v9;
        EnumC0065v enumC0065v10 = new EnumC0065v("CANCELLED", 9);
        f302k = enumC0065v10;
        EnumC0065v[] enumC0065vArr = {enumC0065v, enumC0065v2, enumC0065v3, enumC0065v4, enumC0065v5, enumC0065v6, enumC0065v7, enumC0065v8, enumC0065v9, enumC0065v10};
        f303l = enumC0065vArr;
        AbstractC0415l.m955Y(enumC0065vArr);
    }

    public static EnumC0065v valueOf(String str) {
        return (EnumC0065v) Enum.valueOf(EnumC0065v.class, str);
    }

    public static EnumC0065v[] values() {
        return (EnumC0065v[]) f303l.clone();
    }
}
