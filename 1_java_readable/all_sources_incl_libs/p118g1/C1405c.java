package p118g1;

import android.util.Log;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.ProviderException;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import p094a1.InterfaceC0982a;
import p164t.AbstractC2059a;

/* renamed from: g1.c */
/* loaded from: classes.dex */
public final class C1405c implements InterfaceC0982a {

    /* renamed from: a */
    public final SecretKey f5140a;

    public C1405c(String str, KeyStore keyStore) {
        SecretKey secretKey = (SecretKey) keyStore.getKey(str, null);
        this.f5140a = secretKey;
        if (secretKey == null) {
            throw new InvalidKeyException(AbstractC2059a.m4321e("Keystore cannot load the key with ID: ", str));
        }
    }

    @Override // p094a1.InterfaceC0982a
    /* renamed from: a */
    public final byte[] mo2065a(byte[] bArr, byte[] bArr2) {
        try {
            return m3314d(bArr, bArr2);
        } catch (GeneralSecurityException | ProviderException e) {
            Log.w("c", "encountered a potentially transient KeyStore error, will wait and retry", e);
            try {
                Thread.sleep((int) (Math.random() * 100.0d));
            } catch (InterruptedException unused) {
            }
            return m3314d(bArr, bArr2);
        }
    }

    @Override // p094a1.InterfaceC0982a
    /* renamed from: b */
    public final byte[] mo2066b(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        try {
            return m3313c(bArr, bArr2);
        } catch (ProviderException e) {
            e = e;
            Log.w("c", "encountered a potentially transient KeyStore error, will wait and retry", e);
            try {
                Thread.sleep((int) (Math.random() * 100.0d));
            } catch (InterruptedException unused) {
            }
            return m3313c(bArr, bArr2);
        } catch (AEADBadTagException e3) {
            throw e3;
        } catch (GeneralSecurityException e4) {
            e = e4;
            Log.w("c", "encountered a potentially transient KeyStore error, will wait and retry", e);
            Thread.sleep((int) (Math.random() * 100.0d));
            return m3313c(bArr, bArr2);
        }
    }

    /* renamed from: c */
    public final byte[] m3313c(byte[] bArr, byte[] bArr2) {
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, 0, 12);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, this.f5140a, gCMParameterSpec);
        cipher.updateAAD(bArr2);
        return cipher.doFinal(bArr, 12, bArr.length - 12);
    }

    /* renamed from: d */
    public final byte[] m3314d(byte[] bArr, byte[] bArr2) {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, this.f5140a);
        cipher.updateAAD(bArr2);
        cipher.doFinal(bArr, 0, bArr.length, bArr3, 12);
        System.arraycopy(cipher.getIV(), 0, bArr3, 0, 12);
        return bArr3;
    }
}
