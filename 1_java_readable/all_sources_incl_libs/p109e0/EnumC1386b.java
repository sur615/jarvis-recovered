package p109e0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: e0.b */
/* loaded from: classes.dex */
public final class EnumC1386b {

    /* renamed from: b */
    public static final EnumC1386b f5081b;

    /* renamed from: c */
    public static final EnumC1386b f5082c;

    /* renamed from: d */
    public static final EnumC1386b f5083d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC1386b[] f5084e;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1386b EF0;

    static {
        EnumC1386b enumC1386b = new EnumC1386b("PENALTY_LOG", 0);
        EnumC1386b enumC1386b2 = new EnumC1386b("PENALTY_DEATH", 1);
        EnumC1386b enumC1386b3 = new EnumC1386b("DETECT_FRAGMENT_REUSE", 2);
        f5081b = enumC1386b3;
        EnumC1386b enumC1386b4 = new EnumC1386b("DETECT_FRAGMENT_TAG_USAGE", 3);
        f5082c = enumC1386b4;
        EnumC1386b enumC1386b5 = new EnumC1386b("DETECT_RETAIN_INSTANCE_USAGE", 4);
        EnumC1386b enumC1386b6 = new EnumC1386b("DETECT_SET_USER_VISIBLE_HINT", 5);
        EnumC1386b enumC1386b7 = new EnumC1386b("DETECT_TARGET_FRAGMENT_USAGE", 6);
        EnumC1386b enumC1386b8 = new EnumC1386b("DETECT_WRONG_FRAGMENT_CONTAINER", 7);
        f5083d = enumC1386b8;
        f5084e = new EnumC1386b[]{enumC1386b, enumC1386b2, enumC1386b3, enumC1386b4, enumC1386b5, enumC1386b6, enumC1386b7, enumC1386b8};
    }

    public static EnumC1386b valueOf(String str) {
        return (EnumC1386b) Enum.valueOf(EnumC1386b.class, str);
    }

    public static EnumC1386b[] values() {
        return (EnumC1386b[]) f5084e.clone();
    }
}
