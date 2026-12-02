package p102c1;

import android.os.Build;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Objects;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p010C1.AbstractC0087a;
import p031H2.C0322c;
import p122h1.AbstractC1470t;
import p143n1.AbstractC1888n;

/* renamed from: c1.b */
/* loaded from: classes.dex */
public final class C1182b {

    /* renamed from: c */
    public static final C0322c f4015c = new C0322c(1);

    /* renamed from: a */
    public final SecretKeySpec f4016a;

    /* renamed from: b */
    public final boolean f4017b;

    public C1182b(byte[] bArr) {
        if (!AbstractC0087a.m232e(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        AbstractC1888n.m4145a(bArr.length);
        this.f4016a = new SecretKeySpec(bArr, "AES");
        this.f4017b = true;
    }

    /* renamed from: a */
    public static AlgorithmParameterSpec m2511a(byte[] bArr) {
        int length = bArr.length;
        if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            int i = AbstractC1470t.f5408a;
            Integer valueOf = !Objects.equals(System.getProperty("java.vendor"), "The Android Project") ? null : Integer.valueOf(Build.VERSION.SDK_INT);
            if ((valueOf != null ? valueOf.intValue() : -1) <= 19) {
                return new IvParameterSpec(bArr, 0, length);
            }
        }
        return new GCMParameterSpec(128, bArr, 0, length);
    }
}
