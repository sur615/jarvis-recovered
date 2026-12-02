package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.e0 */
/* loaded from: classes.dex */
public final class C1260e0 {

    /* renamed from: a */
    public final AbstractC1251a f4503a;

    /* renamed from: b */
    public final String f4504b;

    /* renamed from: c */
    public final Object[] f4505c;

    /* renamed from: d */
    public final int f4506d;

    public C1260e0(AbstractC1251a abstractC1251a, String str, Object[] objArr) {
        this.f4503a = abstractC1251a;
        this.f4504b = str;
        this.f4505c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f4506d = charAt;
            return;
        }
        int i = charAt & 8191;
        int i3 = 1;
        int i4 = 13;
        while (true) {
            int i5 = i3 + 1;
            char charAt2 = str.charAt(i3);
            if (charAt2 < 55296) {
                this.f4506d = i | (charAt2 << i4);
                return;
            } else {
                i |= (charAt2 & 8191) << i4;
                i4 += 13;
                i3 = i5;
            }
        }
    }

    /* renamed from: a */
    public final AbstractC1251a m2788a() {
        return this.f4503a;
    }

    /* renamed from: b */
    public final Object[] m2789b() {
        return this.f4505c;
    }

    /* renamed from: c */
    public final String m2790c() {
        return this.f4504b;
    }

    /* renamed from: d */
    public final int m2791d() {
        return (this.f4506d & 1) == 1 ? 1 : 2;
    }
}
