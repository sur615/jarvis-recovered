package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.o */
/* loaded from: classes.dex */
public final class EnumC1048o {

    /* renamed from: b */
    public static final EnumC1048o f3658b;

    /* renamed from: c */
    public static final EnumC1048o f3659c;

    /* renamed from: d */
    public static final EnumC1048o f3660d;

    /* renamed from: e */
    public static final EnumC1048o f3661e;

    /* renamed from: f */
    public static final EnumC1048o f3662f;

    /* renamed from: g */
    public static final /* synthetic */ EnumC1048o[] f3663g;

    static {
        EnumC1048o enumC1048o = new EnumC1048o("DESTROYED", 0);
        f3658b = enumC1048o;
        EnumC1048o enumC1048o2 = new EnumC1048o("INITIALIZED", 1);
        f3659c = enumC1048o2;
        EnumC1048o enumC1048o3 = new EnumC1048o("CREATED", 2);
        f3660d = enumC1048o3;
        EnumC1048o enumC1048o4 = new EnumC1048o("STARTED", 3);
        f3661e = enumC1048o4;
        EnumC1048o enumC1048o5 = new EnumC1048o("RESUMED", 4);
        f3662f = enumC1048o5;
        f3663g = new EnumC1048o[]{enumC1048o, enumC1048o2, enumC1048o3, enumC1048o4, enumC1048o5};
    }

    public static EnumC1048o valueOf(String str) {
        return (EnumC1048o) Enum.valueOf(EnumC1048o.class, str);
    }

    public static EnumC1048o[] values() {
        return (EnumC1048o[]) f3663g.clone();
    }
}
