package p126i2;

import p040K2.AbstractC0415l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i2.h */
/* loaded from: classes.dex */
public final class EnumC1496h {

    /* renamed from: b */
    public static final EnumC1496h f5475b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC1496h[] f5476c;

    static {
        EnumC1496h enumC1496h = new EnumC1496h("TOP_DOWN", 0);
        EnumC1496h enumC1496h2 = new EnumC1496h("BOTTOM_UP", 1);
        f5475b = enumC1496h2;
        EnumC1496h[] enumC1496hArr = {enumC1496h, enumC1496h2};
        f5476c = enumC1496hArr;
        AbstractC0415l.m955Y(enumC1496hArr);
    }

    public static EnumC1496h valueOf(String str) {
        return (EnumC1496h) Enum.valueOf(EnumC1496h.class, str);
    }

    public static EnumC1496h[] values() {
        return (EnumC1496h[]) f5476c.clone();
    }
}
