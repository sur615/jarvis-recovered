package com.google.crypto.tink.shaded.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import p102c1.AbstractC1184d;

/* renamed from: com.google.crypto.tink.shaded.protobuf.D */
/* loaded from: classes.dex */
public abstract class AbstractC1229D {

    /* renamed from: a */
    public static final Charset f4444a;

    /* renamed from: b */
    public static final byte[] f4445b;

    static {
        Charset.forName("US-ASCII");
        f4444a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f4445b = bArr;
        ByteBuffer.wrap(bArr);
        AbstractC1184d.m2516h(bArr, 0, 0, false);
    }

    /* renamed from: a */
    public static void m2674a(String str, Object obj) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: b */
    public static int m2675b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
