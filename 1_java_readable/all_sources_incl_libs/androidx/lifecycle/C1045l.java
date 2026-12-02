package androidx.lifecycle;

import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: androidx.lifecycle.l */
/* loaded from: classes.dex */
public final class C1045l {
    /* renamed from: a */
    public static EnumC1047n m2236a(EnumC1048o enumC1048o) {
        AbstractC1547i.m3505e("state", enumC1048o);
        int ordinal = enumC1048o.ordinal();
        if (ordinal == 2) {
            return EnumC1047n.ON_DESTROY;
        }
        if (ordinal == 3) {
            return EnumC1047n.ON_STOP;
        }
        if (ordinal != 4) {
            return null;
        }
        return EnumC1047n.ON_PAUSE;
    }

    /* renamed from: b */
    public static EnumC1047n m2237b(EnumC1048o enumC1048o) {
        AbstractC1547i.m3505e("state", enumC1048o);
        int ordinal = enumC1048o.ordinal();
        if (ordinal == 1) {
            return EnumC1047n.ON_CREATE;
        }
        if (ordinal == 2) {
            return EnumC1047n.ON_START;
        }
        if (ordinal != 3) {
            return null;
        }
        return EnumC1047n.ON_RESUME;
    }
}
