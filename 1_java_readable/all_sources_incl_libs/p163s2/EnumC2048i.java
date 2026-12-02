package p163s2;

import p040K2.AbstractC0415l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: s2.i */
/* loaded from: classes.dex */
public final class EnumC2048i {

    /* renamed from: b */
    public static final /* synthetic */ EnumC2048i[] f6873b;

    static {
        EnumC2048i[] enumC2048iArr = {new EnumC2048i("IGNORE_CASE", 0, 2), new EnumC2048i("MULTILINE", 1, 8), new EnumC2048i("LITERAL", 2, 16), new EnumC2048i("UNIX_LINES", 3, 1), new EnumC2048i("COMMENTS", 4, 4), new EnumC2048i("DOT_MATCHES_ALL", 5, 32), new EnumC2048i("CANON_EQ", 6, 128)};
        f6873b = enumC2048iArr;
        AbstractC0415l.m955Y(enumC2048iArr);
    }

    public EnumC2048i(String str, int i, int i3) {
    }

    public static EnumC2048i valueOf(String str) {
        return (EnumC2048i) Enum.valueOf(EnumC2048i.class, str);
    }

    public static EnumC2048i[] values() {
        return (EnumC2048i[]) f6873b.clone();
    }
}
