package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* renamed from: com.google.crypto.tink.shaded.protobuf.a */
/* loaded from: classes.dex */
public abstract class AbstractC1251a implements InterfaceC1245U {
    protected int memoizedHashCode;

    /* renamed from: b */
    public abstract int mo2777b(InterfaceC1262f0 interfaceC1262f0);

    /* renamed from: c */
    public final String m2778c(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    /* renamed from: d */
    public abstract AbstractC1295x mo2779d();

    /* renamed from: e */
    public final byte[] m2780e() {
        try {
            int mo2777b = ((AbstractC1297z) this).mo2777b(null);
            byte[] bArr = new byte[mo2777b];
            C1277n c1277n = new C1277n(mo2777b, bArr);
            mo2781f(c1277n);
            if (mo2777b - c1277n.f4554d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(m2778c("byte array"), e);
        }
    }

    /* renamed from: f */
    public abstract void mo2781f(C1277n c1277n);
}
