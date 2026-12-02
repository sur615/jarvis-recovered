package p140m1;

import com.google.crypto.tink.shaded.protobuf.InterfaceC1227B;

/* renamed from: m1.O */
/* loaded from: classes.dex */
public enum EnumC1702O implements InterfaceC1227B {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    SHA224(5),
    UNRECOGNIZED(-1);


    /* renamed from: b */
    public final int f6141b;

    EnumC1702O(int i) {
        this.f6141b = i;
    }

    /* renamed from: a */
    public final int m3822a() {
        if (this != UNRECOGNIZED) {
            return this.f6141b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
