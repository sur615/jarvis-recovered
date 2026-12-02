package p156q2;

import p040K2.AbstractC0415l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: q2.n */
/* loaded from: classes.dex */
public final class EnumC1969n {

    /* renamed from: b */
    public static final /* synthetic */ EnumC1969n[] f6627b;

    static {
        EnumC1969n[] enumC1969nArr = {new EnumC1969n("PUBLIC", 0), new EnumC1969n("PROTECTED", 1), new EnumC1969n("INTERNAL", 2), new EnumC1969n("PRIVATE", 3)};
        f6627b = enumC1969nArr;
        AbstractC0415l.m955Y(enumC1969nArr);
    }

    public static EnumC1969n valueOf(String str) {
        return (EnumC1969n) Enum.valueOf(EnumC1969n.class, str);
    }

    public static EnumC1969n[] values() {
        return (EnumC1969n[]) f6627b.clone();
    }
}
