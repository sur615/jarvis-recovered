package com.google.crypto.tink.shaded.protobuf;

import p010C1.AbstractC0087a;

/* renamed from: com.google.crypto.tink.shaded.protobuf.h */
/* loaded from: classes.dex */
public final class C1265h extends C1267i {

    /* renamed from: f */
    public final int f4515f;

    /* renamed from: g */
    public final int f4516g;

    public C1265h(int i, int i3, byte[] bArr) {
        super(bArr);
        AbstractC1269j.m2848g(i, i + i3, bArr.length);
        this.f4515f = i;
        this.f4516g = i3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C1267i, com.google.crypto.tink.shaded.protobuf.AbstractC1269j
    /* renamed from: f */
    public final byte mo2839f(int i) {
        int i3 = this.f4516g;
        if (((i3 - (i + 1)) | i) >= 0) {
            return this.f4517e[this.f4515f + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC0087a.m237j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "Index > length: ", ", "));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C1267i, com.google.crypto.tink.shaded.protobuf.AbstractC1269j
    /* renamed from: i */
    public final void mo2840i(int i, byte[] bArr) {
        System.arraycopy(this.f4517e, this.f4515f, bArr, 0, i);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C1267i
    /* renamed from: k */
    public final int mo2841k() {
        return this.f4515f;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C1267i
    /* renamed from: l */
    public final byte mo2842l(int i) {
        return this.f4517e[this.f4515f + i];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C1267i, com.google.crypto.tink.shaded.protobuf.AbstractC1269j
    public final int size() {
        return this.f4516g;
    }
}
