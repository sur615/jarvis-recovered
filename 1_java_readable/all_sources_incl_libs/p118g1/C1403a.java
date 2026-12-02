package p118g1;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.C1231F;
import com.google.crypto.tink.shaded.protobuf.C1267i;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import p010C1.AbstractC0087a;
import p026G1.C0247h;
import p092a.AbstractC0979a;
import p094a1.AbstractC0997p;
import p094a1.C0987f;
import p094a1.C0988g;
import p140m1.C1700M;
import p140m1.C1701N;
import p140m1.C1720d0;
import p140m1.C1724f0;
import p140m1.C1726g0;
import p140m1.C1734k0;
import p140m1.EnumC1712Z;

/* renamed from: g1.a */
/* loaded from: classes.dex */
public final class C1403a {

    /* renamed from: a */
    public Context f5131a = null;

    /* renamed from: b */
    public String f5132b = null;

    /* renamed from: c */
    public String f5133c = null;

    /* renamed from: d */
    public String f5134d = null;

    /* renamed from: e */
    public C1405c f5135e = null;

    /* renamed from: f */
    public C0988g f5136f = null;

    /* renamed from: g */
    public C0987f f5137g;

    /* renamed from: c */
    public static byte[] m3307c(Context context, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        try {
            String string = (str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0)).getString(str, null);
            if (string == null) {
                return null;
            }
            return AbstractC0979a.m2054q(string);
        } catch (ClassCastException | IllegalArgumentException unused) {
            throw new CharConversionException(AbstractC0087a.m241n("can't read keyset; the pref value ", str, " is not a valid hex string"));
        }
    }

    /* renamed from: d */
    public static C0987f m3308d(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            C1726g0 m3891F = C1726g0.m3891F(byteArrayInputStream, C1285r.m2953a());
            byteArrayInputStream.close();
            return new C0987f(3, (C1720d0) ((C1726g0) C0247h.m588j(m3891F).f885b).m3006x());
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    /* renamed from: a */
    public final synchronized C1404b m3309a() {
        C1404b c1404b;
        try {
            if (this.f5132b == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            synchronized (C1404b.f5138b) {
                try {
                    byte[] m3307c = m3307c(this.f5131a, this.f5132b, this.f5133c);
                    if (m3307c == null) {
                        if (this.f5134d != null) {
                            this.f5135e = m3312f();
                        }
                        this.f5137g = m3310b();
                    } else if (this.f5134d != null) {
                        this.f5137g = m3311e(m3307c);
                    } else {
                        this.f5137g = m3308d(m3307c);
                    }
                    c1404b = new C1404b(this);
                } finally {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return c1404b;
    }

    /* renamed from: b */
    public final C0987f m3310b() {
        if (this.f5136f == null) {
            throw new GeneralSecurityException("cannot read or generate keyset");
        }
        C0987f c0987f = new C0987f(3, C1726g0.m3890E());
        C0988g c0988g = this.f5136f;
        synchronized (c0987f) {
            c0987f.m2073a(c0988g.f3241a);
        }
        int m3918C = AbstractC0997p.m2091a((C1726g0) c0987f.m2075c().f885b).m3922A().m3918C();
        synchronized (c0987f) {
            for (int i = 0; i < ((C1726g0) ((C1720d0) c0987f.f3240b).f4579c).m3896B(); i++) {
                try {
                    C1724f0 m3895A = ((C1726g0) ((C1720d0) c0987f.f3240b).f4579c).m3895A(i);
                    if (m3895A.m3886D() == m3918C) {
                        if (!m3895A.m3888F().equals(EnumC1712Z.ENABLED)) {
                            throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + m3918C);
                        }
                        C1720d0 c1720d0 = (C1720d0) c0987f.f3240b;
                        c1720d0.m2988e();
                        C1726g0.m3893y((C1726g0) c1720d0.f4579c, m3918C);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            throw new GeneralSecurityException("key not found: " + m3918C);
        }
        Context context = this.f5131a;
        String str = this.f5132b;
        String str2 = this.f5133c;
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        SharedPreferences.Editor edit = str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext).edit() : applicationContext.getSharedPreferences(str2, 0).edit();
        if (this.f5135e != null) {
            C0247h m2075c = c0987f.m2075c();
            C1405c c1405c = this.f5135e;
            byte[] bArr = new byte[0];
            C1726g0 c1726g0 = (C1726g0) m2075c.f885b;
            byte[] mo2065a = c1405c.mo2065a(c1726g0.m2780e(), bArr);
            try {
                if (!C1726g0.m3892G(c1405c.mo2066b(mo2065a, bArr), C1285r.m2953a()).equals(c1726g0)) {
                    throw new GeneralSecurityException("cannot encrypt keyset");
                }
                C1700M m3817B = C1701N.m3817B();
                C1267i m2849h = AbstractC1269j.m2849h(0, mo2065a.length, mo2065a);
                m3817B.m2988e();
                C1701N.m3819y((C1701N) m3817B.f4579c, m2849h);
                C1734k0 m2091a = AbstractC0997p.m2091a(c1726g0);
                m3817B.m2988e();
                C1701N.m3820z((C1701N) m3817B.f4579c, m2091a);
                if (!edit.putString(str, AbstractC0979a.m2057t(((C1701N) m3817B.m2985b()).m2780e())).commit()) {
                    throw new IOException("Failed to write to SharedPreferences");
                }
            } catch (C1231F unused) {
                throw new GeneralSecurityException("invalid keyset, corrupted key material");
            }
        } else if (!edit.putString(str, AbstractC0979a.m2057t(((C1726g0) c0987f.m2075c().f885b).m2780e())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
        return c0987f;
    }

    /* renamed from: e */
    public final C0987f m3311e(byte[] bArr) {
        try {
            this.f5135e = new C1406d().m3317c(this.f5134d);
            try {
                return new C0987f(3, (C1720d0) ((C1726g0) C0247h.m590v(new C0987f(1, new ByteArrayInputStream(bArr)), this.f5135e).f885b).m3006x());
            } catch (IOException | GeneralSecurityException e) {
                try {
                    return m3308d(bArr);
                } catch (IOException unused) {
                    throw e;
                }
            }
        } catch (GeneralSecurityException | ProviderException e3) {
            try {
                C0987f m3308d = m3308d(bArr);
                Log.w("b", "cannot use Android Keystore, it'll be disabled", e3);
                return m3308d;
            } catch (IOException unused2) {
                throw e3;
            }
        }
    }

    /* renamed from: f */
    public final C1405c m3312f() {
        C1406d c1406d = new C1406d();
        try {
            boolean m3315a = C1406d.m3315a(this.f5134d);
            try {
                return c1406d.m3317c(this.f5134d);
            } catch (GeneralSecurityException | ProviderException e) {
                if (!m3315a) {
                    throw new KeyStoreException(AbstractC0087a.m241n("the master key ", this.f5134d, " exists but is unusable"), e);
                }
                Log.w("b", "cannot use Android Keystore, it'll be disabled", e);
                return null;
            }
        } catch (GeneralSecurityException | ProviderException e3) {
            Log.w("b", "cannot use Android Keystore, it'll be disabled", e3);
            return null;
        }
    }
}
