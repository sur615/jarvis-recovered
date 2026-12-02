package p122h1;

import java.nio.charset.Charset;
import java.security.SecureRandom;
import p085X1.C0906b;
import p147o1.C1907a;

/* renamed from: h1.t */
/* loaded from: classes.dex */
public abstract class AbstractC1470t {

    /* renamed from: a */
    public static final /* synthetic */ int f5408a = 0;

    static {
        Charset.forName("UTF-8");
    }

    /* renamed from: a */
    public static int m3448a() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[4];
        int i = 0;
        while (i == 0) {
            secureRandom.nextBytes(bArr);
            i = ((bArr[0] & Byte.MAX_VALUE) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        return i;
    }

    /* renamed from: b */
    public static final C1907a m3449b(String str) {
        byte[] bArr = new byte[str.length()];
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt < '!' || charAt > '~') {
                throw new C0906b("Not a printable ASCII character: " + charAt);
            }
            bArr[i] = (byte) charAt;
        }
        return C1907a.m4156a(bArr);
    }
}
