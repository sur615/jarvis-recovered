package p142n0;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import p026G1.C0247h;
import p089Z.C0958p;
import p094a1.AbstractC0983b;
import p094a1.AbstractC0995n;
import p094a1.InterfaceC0982a;
import p094a1.InterfaceC0984c;
import p098b1.AbstractC1142a;
import p098b1.C1147f;
import p098b1.C1149h;
import p110e1.AbstractC1389a;
import p114f1.AbstractC1395a;
import p114f1.C1397c;
import p118g1.C1403a;
import p118g1.C1404b;
import p140m1.C1693F;
import p143n1.AbstractC1880f;
import p161s.C2013c;
import p164t.AbstractC2059a;
import p168u.AbstractC2179e;

/* renamed from: n0.b */
/* loaded from: classes.dex */
public final class SharedPreferencesC1873b implements SharedPreferences {

    /* renamed from: a */
    public final SharedPreferences f6480a;

    /* renamed from: b */
    public final CopyOnWriteArrayList f6481b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public final String f6482c;

    /* renamed from: d */
    public final InterfaceC0982a f6483d;

    /* renamed from: e */
    public final InterfaceC0984c f6484e;

    public SharedPreferencesC1873b(String str, SharedPreferences sharedPreferences, InterfaceC0982a interfaceC0982a, InterfaceC0984c interfaceC0984c) {
        this.f6482c = str;
        this.f6480a = sharedPreferences;
        this.f6483d = interfaceC0982a;
        this.f6484e = interfaceC0984c;
    }

    /* renamed from: a */
    public static SharedPreferencesC1873b m4132a(Context context, String str, C0958p c0958p) {
        C0247h m2075c;
        C0247h m2075c2;
        String str2 = c0958p.f3156c;
        int i = AbstractC1395a.f5095a;
        AbstractC0995n.m2090g(C1397c.f5100b);
        if (!AbstractC1389a.f5088b.get()) {
            AbstractC0995n.m2088e(new C1149h(C1693F.class, new C1147f[]{new C1147f(InterfaceC0984c.class, 9)}, 8), true);
        }
        AbstractC1142a.m2489a();
        Context applicationContext = context.getApplicationContext();
        C1403a c1403a = new C1403a();
        c1403a.f5136f = AbstractC0983b.m2067a("AES256_SIV");
        if (applicationContext == null) {
            throw new IllegalArgumentException("need an Android context");
        }
        c1403a.f5131a = applicationContext;
        c1403a.f5132b = "__androidx_security_crypto_encrypted_prefs_key_keyset__";
        c1403a.f5133c = str;
        String m4321e = AbstractC2059a.m4321e("android-keystore://", str2);
        if (!m4321e.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        c1403a.f5134d = m4321e;
        C1404b m3309a = c1403a.m3309a();
        synchronized (m3309a) {
            m2075c = m3309a.f5139a.m2075c();
        }
        C1403a c1403a2 = new C1403a();
        c1403a2.f5136f = AbstractC0983b.m2067a("AES256_GCM");
        c1403a2.f5131a = applicationContext;
        c1403a2.f5132b = "__androidx_security_crypto_encrypted_prefs_value_keyset__";
        c1403a2.f5133c = str;
        String m4321e2 = AbstractC2059a.m4321e("android-keystore://", str2);
        if (!m4321e2.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        c1403a2.f5134d = m4321e2;
        C1404b m3309a2 = c1403a2.m3309a();
        synchronized (m3309a2) {
            m2075c2 = m3309a2.f5139a.m2075c();
        }
        InterfaceC0984c interfaceC0984c = (InterfaceC0984c) m2075c.m604o(InterfaceC0984c.class);
        return new SharedPreferencesC1873b(str, applicationContext.getSharedPreferences(str, 0), (InterfaceC0982a) m2075c2.m604o(InterfaceC0982a.class), interfaceC0984c);
    }

    /* renamed from: d */
    public static boolean m4133d(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    /* renamed from: b */
    public final String m4134b(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            try {
                return new String(AbstractC1880f.m4142b(this.f6484e.mo2068a(str.getBytes(StandardCharsets.UTF_8), this.f6482c.getBytes())), "US-ASCII");
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        } catch (GeneralSecurityException e3) {
            throw new SecurityException("Could not encrypt key. " + e3.getMessage(), e3);
        }
    }

    /* renamed from: c */
    public final Object m4135c(String str) {
        String str2;
        if (m4133d(str)) {
            throw new SecurityException(AbstractC2059a.m4317a(str, " is a reserved key for the encryption keyset."));
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String m4134b = m4134b(str);
            String string = this.f6480a.getString(m4134b, null);
            if (string == null) {
                return null;
            }
            byte[] m4141a = AbstractC1880f.m4141a(string);
            InterfaceC0982a interfaceC0982a = this.f6483d;
            Charset charset = StandardCharsets.UTF_8;
            ByteBuffer wrap = ByteBuffer.wrap(interfaceC0982a.mo2066b(m4141a, m4134b.getBytes(charset)));
            wrap.position(0);
            int i = wrap.getInt();
            int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? 0 : 6 : 5 : 4 : 3 : 2 : 1;
            if (i3 == 0) {
                throw new SecurityException("Unknown type ID for encrypted pref value: " + i);
            }
            int m4564a = AbstractC2179e.m4564a(i3);
            if (m4564a == 0) {
                int i4 = wrap.getInt();
                ByteBuffer slice = wrap.slice();
                wrap.limit(i4);
                String charBuffer = charset.decode(slice).toString();
                if (charBuffer.equals("__NULL__")) {
                    return null;
                }
                return charBuffer;
            }
            if (m4564a == 1) {
                C2013c c2013c = new C2013c(0);
                while (wrap.hasRemaining()) {
                    int i5 = wrap.getInt();
                    ByteBuffer slice2 = wrap.slice();
                    slice2.limit(i5);
                    wrap.position(wrap.position() + i5);
                    c2013c.add(StandardCharsets.UTF_8.decode(slice2).toString());
                }
                if (c2013c.f6736d == 1 && "__NULL__".equals(c2013c.f6735c[0])) {
                    return null;
                }
                return c2013c;
            }
            if (m4564a == 2) {
                return Integer.valueOf(wrap.getInt());
            }
            if (m4564a == 3) {
                return Long.valueOf(wrap.getLong());
            }
            if (m4564a == 4) {
                return Float.valueOf(wrap.getFloat());
            }
            if (m4564a == 5) {
                return Boolean.valueOf(wrap.get() != 0);
            }
            switch (i3) {
                case 1:
                    str2 = "STRING";
                    break;
                case 2:
                    str2 = "STRING_SET";
                    break;
                case 3:
                    str2 = "INT";
                    break;
                case 4:
                    str2 = "LONG";
                    break;
                case 5:
                    str2 = "FLOAT";
                    break;
                case 6:
                    str2 = "BOOLEAN";
                    break;
                default:
                    str2 = "null";
                    break;
            }
            throw new SecurityException("Unhandled type for encrypted pref value: ".concat(str2));
        } catch (GeneralSecurityException e) {
            throw new SecurityException("Could not decrypt value. " + e.getMessage(), e);
        }
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        if (m4133d(str)) {
            throw new SecurityException(AbstractC2059a.m4317a(str, " is a reserved key for the encryption keyset."));
        }
        return this.f6480a.contains(m4134b(str));
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new SharedPreferencesEditorC1872a(this, this.f6480a.edit());
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, ?> entry : this.f6480a.getAll().entrySet()) {
            if (!m4133d(entry.getKey())) {
                try {
                    String str = new String(this.f6484e.mo2069b(AbstractC1880f.m4141a(entry.getKey()), this.f6482c.getBytes()), StandardCharsets.UTF_8);
                    if (str.equals("__NULL__")) {
                        str = null;
                    }
                    hashMap.put(str, m4135c(str));
                } catch (GeneralSecurityException e) {
                    throw new SecurityException("Could not decrypt key. " + e.getMessage(), e);
                }
            }
        }
        return hashMap;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z2) {
        Object m4135c = m4135c(str);
        return m4135c instanceof Boolean ? ((Boolean) m4135c).booleanValue() : z2;
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f3) {
        Object m4135c = m4135c(str);
        return m4135c instanceof Float ? ((Float) m4135c).floatValue() : f3;
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i) {
        Object m4135c = m4135c(str);
        return m4135c instanceof Integer ? ((Integer) m4135c).intValue() : i;
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j) {
        Object m4135c = m4135c(str);
        return m4135c instanceof Long ? ((Long) m4135c).longValue() : j;
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        Object m4135c = m4135c(str);
        return m4135c instanceof String ? (String) m4135c : str2;
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        Object m4135c = m4135c(str);
        Set c2013c = m4135c instanceof Set ? (Set) m4135c : new C2013c(0);
        return c2013c.size() > 0 ? c2013c : set;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f6481b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f6481b.remove(onSharedPreferenceChangeListener);
    }
}
