package p118g1;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import com.sun.jna.Function;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;
import p143n1.AbstractC1887m;
import p143n1.AbstractC1888n;

/* renamed from: g1.d */
/* loaded from: classes.dex */
public final class C1406d {

    /* renamed from: b */
    public static final Object f5141b = new Object();

    /* renamed from: a */
    public KeyStore f5142a;

    public C1406d() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            this.f5142a = keyStore;
        } catch (IOException | GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: a */
    public static boolean m3315a(String str) {
        C1406d c1406d = new C1406d();
        synchronized (f5141b) {
            try {
                if (c1406d.m3318d(str)) {
                    return false;
                }
                m3316b(str);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public static void m3316b(String str) {
        String m4146b = AbstractC1888n.m4146b(str);
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(m4146b, 3).setKeySize(Function.MAX_NARGS).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
        keyGenerator.generateKey();
    }

    /* renamed from: c */
    public final synchronized C1405c m3317c(String str) {
        C1405c c1405c;
        c1405c = new C1405c(AbstractC1888n.m4146b(str), this.f5142a);
        byte[] m4144a = AbstractC1887m.m4144a(10);
        byte[] bArr = new byte[0];
        if (!Arrays.equals(m4144a, c1405c.mo2066b(c1405c.mo2065a(m4144a, bArr), bArr))) {
            throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
        }
        return c1405c;
    }

    /* renamed from: d */
    public final synchronized boolean m3318d(String str) {
        String m4146b;
        m4146b = AbstractC1888n.m4146b(str);
        try {
        } catch (NullPointerException unused) {
            Log.w("d", "Keystore is temporarily unavailable, wait, reinitialize Keystore and try again.");
            try {
                try {
                    Thread.sleep((int) (Math.random() * 40.0d));
                } catch (InterruptedException unused2) {
                }
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f5142a = keyStore;
                keyStore.load(null);
                return this.f5142a.containsAlias(m4146b);
            } catch (IOException e) {
                throw new GeneralSecurityException(e);
            }
        }
        return this.f5142a.containsAlias(m4146b);
    }
}
