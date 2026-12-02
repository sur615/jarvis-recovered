package p140m1;

import com.google.crypto.tink.shaded.protobuf.InterfaceC1227B;

/* renamed from: m1.Z */
/* loaded from: classes.dex */
public enum EnumC1712Z implements InterfaceC1227B {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);


    /* renamed from: b */
    public final int f6156b;

    EnumC1712Z(int i) {
        this.f6156b = i;
    }

    /* renamed from: a */
    public final int m3853a() {
        if (this != UNRECOGNIZED) {
            return this.f6156b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
