package p167t2;

import p040K2.AbstractC0415l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: t2.u */
/* loaded from: classes.dex */
public final class EnumC2166u {

    /* renamed from: b */
    public static final EnumC2166u f7086b;

    /* renamed from: c */
    public static final EnumC2166u f7087c;

    /* renamed from: d */
    public static final EnumC2166u f7088d;

    /* renamed from: e */
    public static final EnumC2166u f7089e;

    /* renamed from: f */
    public static final /* synthetic */ EnumC2166u[] f7090f;

    static {
        EnumC2166u enumC2166u = new EnumC2166u("DEFAULT", 0);
        f7086b = enumC2166u;
        EnumC2166u enumC2166u2 = new EnumC2166u("LAZY", 1);
        f7087c = enumC2166u2;
        EnumC2166u enumC2166u3 = new EnumC2166u("ATOMIC", 2);
        f7088d = enumC2166u3;
        EnumC2166u enumC2166u4 = new EnumC2166u("UNDISPATCHED", 3);
        f7089e = enumC2166u4;
        EnumC2166u[] enumC2166uArr = {enumC2166u, enumC2166u2, enumC2166u3, enumC2166u4};
        f7090f = enumC2166uArr;
        AbstractC0415l.m955Y(enumC2166uArr);
    }

    public static EnumC2166u valueOf(String str) {
        return (EnumC2166u) Enum.valueOf(EnumC2166u.class, str);
    }

    public static EnumC2166u[] values() {
        return (EnumC2166u[]) f7090f.clone();
    }
}
