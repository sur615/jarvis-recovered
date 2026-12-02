package p003A2;

import p040K2.AbstractC0415l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: A2.b */
/* loaded from: classes.dex */
public final class EnumC0018b {

    /* renamed from: b */
    public static final EnumC0018b f54b;

    /* renamed from: c */
    public static final EnumC0018b f55c;

    /* renamed from: d */
    public static final EnumC0018b f56d;

    /* renamed from: e */
    public static final EnumC0018b f57e;

    /* renamed from: f */
    public static final EnumC0018b f58f;

    /* renamed from: g */
    public static final /* synthetic */ EnumC0018b[] f59g;

    static {
        EnumC0018b enumC0018b = new EnumC0018b("CPU_ACQUIRED", 0);
        f54b = enumC0018b;
        EnumC0018b enumC0018b2 = new EnumC0018b("BLOCKING", 1);
        f55c = enumC0018b2;
        EnumC0018b enumC0018b3 = new EnumC0018b("PARKING", 2);
        f56d = enumC0018b3;
        EnumC0018b enumC0018b4 = new EnumC0018b("DORMANT", 3);
        f57e = enumC0018b4;
        EnumC0018b enumC0018b5 = new EnumC0018b("TERMINATED", 4);
        f58f = enumC0018b5;
        EnumC0018b[] enumC0018bArr = {enumC0018b, enumC0018b2, enumC0018b3, enumC0018b4, enumC0018b5};
        f59g = enumC0018bArr;
        AbstractC0415l.m955Y(enumC0018bArr);
    }

    public static EnumC0018b valueOf(String str) {
        return (EnumC0018b) Enum.valueOf(EnumC0018b.class, str);
    }

    public static EnumC0018b[] values() {
        return (EnumC0018b[]) f59g.clone();
    }
}
