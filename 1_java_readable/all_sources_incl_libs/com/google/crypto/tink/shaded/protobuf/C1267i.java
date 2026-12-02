package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import p010C1.AbstractC0087a;

/* renamed from: com.google.crypto.tink.shaded.protobuf.i */
/* loaded from: classes.dex */
public class C1267i extends AbstractC1269j {

    /* renamed from: e */
    public final byte[] f4517e;

    public C1267i(byte[] bArr) {
        this.f4526b = 0;
        bArr.getClass();
        this.f4517e = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1269j) || size() != ((AbstractC1269j) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C1267i)) {
            return obj.equals(this);
        }
        C1267i c1267i = (C1267i) obj;
        int i = this.f4526b;
        int i3 = c1267i.f4526b;
        if (i != 0 && i3 != 0 && i != i3) {
            return false;
        }
        int size = size();
        if (size > c1267i.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c1267i.size()) {
            StringBuilder m245r = AbstractC0087a.m245r(size, "Ran off end of other: 0, ", ", ");
            m245r.append(c1267i.size());
            throw new IllegalArgumentException(m245r.toString());
        }
        int mo2841k = mo2841k() + size;
        int mo2841k2 = mo2841k();
        int mo2841k3 = c1267i.mo2841k();
        while (mo2841k2 < mo2841k) {
            if (this.f4517e[mo2841k2] != c1267i.f4517e[mo2841k3]) {
                return false;
            }
            mo2841k2++;
            mo2841k3++;
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1269j
    /* renamed from: f */
    public byte mo2839f(int i) {
        return this.f4517e[i];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1269j
    /* renamed from: i */
    public void mo2840i(int i, byte[] bArr) {
        System.arraycopy(this.f4517e, 0, bArr, 0, i);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1261f(this);
    }

    /* renamed from: k */
    public int mo2841k() {
        return 0;
    }

    /* renamed from: l */
    public byte mo2842l(int i) {
        return this.f4517e[i];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1269j
    public int size() {
        return this.f4517e.length;
    }
}
