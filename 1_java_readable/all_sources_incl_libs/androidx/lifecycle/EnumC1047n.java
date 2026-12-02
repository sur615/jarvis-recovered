package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.n */
/* loaded from: classes.dex */
public final class EnumC1047n {
    private static final /* synthetic */ EnumC1047n[] $VALUES;
    public static final C1045l Companion;
    public static final EnumC1047n ON_ANY;
    public static final EnumC1047n ON_CREATE;
    public static final EnumC1047n ON_DESTROY;
    public static final EnumC1047n ON_PAUSE;
    public static final EnumC1047n ON_RESUME;
    public static final EnumC1047n ON_START;
    public static final EnumC1047n ON_STOP;

    static {
        EnumC1047n enumC1047n = new EnumC1047n("ON_CREATE", 0);
        ON_CREATE = enumC1047n;
        EnumC1047n enumC1047n2 = new EnumC1047n("ON_START", 1);
        ON_START = enumC1047n2;
        EnumC1047n enumC1047n3 = new EnumC1047n("ON_RESUME", 2);
        ON_RESUME = enumC1047n3;
        EnumC1047n enumC1047n4 = new EnumC1047n("ON_PAUSE", 3);
        ON_PAUSE = enumC1047n4;
        EnumC1047n enumC1047n5 = new EnumC1047n("ON_STOP", 4);
        ON_STOP = enumC1047n5;
        EnumC1047n enumC1047n6 = new EnumC1047n("ON_DESTROY", 5);
        ON_DESTROY = enumC1047n6;
        EnumC1047n enumC1047n7 = new EnumC1047n("ON_ANY", 6);
        ON_ANY = enumC1047n7;
        $VALUES = new EnumC1047n[]{enumC1047n, enumC1047n2, enumC1047n3, enumC1047n4, enumC1047n5, enumC1047n6, enumC1047n7};
        Companion = new C1045l();
    }

    public static EnumC1047n valueOf(String str) {
        return (EnumC1047n) Enum.valueOf(EnumC1047n.class, str);
    }

    public static EnumC1047n[] values() {
        return (EnumC1047n[]) $VALUES.clone();
    }

    /* renamed from: a */
    public final EnumC1048o m2238a() {
        switch (AbstractC1046m.f3657a[ordinal()]) {
            case 1:
            case 2:
                return EnumC1048o.f3660d;
            case 3:
            case 4:
                return EnumC1048o.f3661e;
            case 5:
                return EnumC1048o.f3662f;
            case 6:
                return EnumC1048o.f3658b;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
