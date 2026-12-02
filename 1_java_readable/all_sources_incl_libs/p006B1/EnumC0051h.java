package p006B1;

import p040K2.AbstractC0415l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: B1.h */
/* loaded from: classes.dex */
public final class EnumC0051h {

    /* renamed from: b */
    public static final EnumC0051h f200b;

    /* renamed from: c */
    public static final EnumC0051h f201c;

    /* renamed from: d */
    public static final EnumC0051h f202d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC0051h[] f203e;

    static {
        EnumC0051h enumC0051h = new EnumC0051h("SINGLE_TARGET", 0);
        f200b = enumC0051h;
        EnumC0051h enumC0051h2 = new EnumC0051h("ALL_MATCHING", 1);
        f201c = enumC0051h2;
        EnumC0051h enumC0051h3 = new EnumC0051h("SEARCH_UNTIL_FOUND", 2);
        f202d = enumC0051h3;
        EnumC0051h[] enumC0051hArr = {enumC0051h, enumC0051h2, enumC0051h3};
        f203e = enumC0051hArr;
        AbstractC0415l.m955Y(enumC0051hArr);
    }

    public static EnumC0051h valueOf(String str) {
        return (EnumC0051h) Enum.valueOf(EnumC0051h.class, str);
    }

    public static EnumC0051h[] values() {
        return (EnumC0051h[]) f203e.clone();
    }
}
