package p143n1;

import java.security.SecureRandom;
import p031H2.C0322c;

/* renamed from: n1.m */
/* loaded from: classes.dex */
public abstract class AbstractC1887m {

    /* renamed from: a */
    public static final C0322c f6517a = new C0322c(6);

    /* renamed from: a */
    public static byte[] m4144a(int i) {
        byte[] bArr = new byte[i];
        ((SecureRandom) f6517a.get()).nextBytes(bArr);
        return bArr;
    }
}
