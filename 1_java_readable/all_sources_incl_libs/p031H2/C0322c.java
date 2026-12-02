package p031H2;

import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;
import javax.crypto.Cipher;
import p015D2.AbstractC0170c;
import p143n1.C1883i;

/* renamed from: H2.c */
/* loaded from: classes.dex */
public final class C0322c extends ThreadLocal {

    /* renamed from: a */
    public final /* synthetic */ int f1121a;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f1121a) {
            case 0:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(AbstractC0170c.f644e);
                return simpleDateFormat;
            case 1:
                try {
                    return (Cipher) C1883i.f6511b.f6513a.m4143a("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e) {
                    throw new IllegalStateException(e);
                }
            case 2:
                try {
                    return (Cipher) C1883i.f6511b.f6513a.m4143a("AES/GCM-SIV/NoPadding");
                } catch (GeneralSecurityException e3) {
                    throw new IllegalStateException(e3);
                }
            case 3:
                try {
                    return (Cipher) C1883i.f6511b.f6513a.m4143a("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e4) {
                    throw new IllegalStateException(e4);
                }
            case 4:
                try {
                    return (Cipher) C1883i.f6511b.f6513a.m4143a("AES/ECB/NOPADDING");
                } catch (GeneralSecurityException e5) {
                    throw new IllegalStateException(e5);
                }
            case 5:
                try {
                    return (Cipher) C1883i.f6511b.f6513a.m4143a("AES/CTR/NOPADDING");
                } catch (GeneralSecurityException e6) {
                    throw new IllegalStateException(e6);
                }
            case 6:
                SecureRandom secureRandom = new SecureRandom();
                secureRandom.nextLong();
                return secureRandom;
            default:
                return new Random();
        }
    }
}
