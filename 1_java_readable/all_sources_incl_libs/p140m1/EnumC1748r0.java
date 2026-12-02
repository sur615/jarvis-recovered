package p140m1;

import com.google.crypto.tink.shaded.protobuf.InterfaceC1227B;

/* renamed from: m1.r0 */
/* loaded from: classes.dex */
public enum EnumC1748r0 implements InterfaceC1227B {
    UNKNOWN_PREFIX(0),
    TINK(1),
    LEGACY(2),
    RAW(3),
    CRUNCHY(4),
    UNRECOGNIZED(-1);


    /* renamed from: b */
    public final int f6164b;

    EnumC1748r0(int i) {
        this.f6164b = i;
    }

    /* renamed from: a */
    public static EnumC1748r0 m3969a(int i) {
        if (i == 0) {
            return UNKNOWN_PREFIX;
        }
        if (i == 1) {
            return TINK;
        }
        if (i == 2) {
            return LEGACY;
        }
        if (i == 3) {
            return RAW;
        }
        if (i != 4) {
            return null;
        }
        return CRUNCHY;
    }

    /* renamed from: b */
    public final int m3970b() {
        if (this != UNRECOGNIZED) {
            return this.f6164b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
