package p089Z;

import android.text.TextUtils;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import p151p1.C1938g;
import p159r1.InterfaceC1988n;

/* renamed from: Z.p */
/* loaded from: classes.dex */
public final class C0958p implements InterfaceC0957o, InterfaceC1988n {

    /* renamed from: b */
    public final /* synthetic */ int f3155b;

    /* renamed from: c */
    public final String f3156c;

    public /* synthetic */ C0958p(String str, int i) {
        this.f3155b = i;
        this.f3156c = str;
    }

    @Override // p089Z.InterfaceC0957o
    /* renamed from: a */
    public Object mo471a() {
        return this;
    }

    @Override // p089Z.InterfaceC0957o
    /* renamed from: b */
    public boolean mo472b(CharSequence charSequence, int i, int i3, C0965w c0965w) {
        if (!TextUtils.equals(charSequence.subSequence(i, i3), this.f3156c)) {
            return true;
        }
        c0965w.f3181c = (c0965w.f3181c & 3) | 4;
        return false;
    }

    @Override // p159r1.InterfaceC1988n
    /* renamed from: i */
    public Object mo1972i() {
        switch (this.f3155b) {
            case 2:
                throw new C1938g(this.f3156c);
            default:
                throw new C1938g(this.f3156c);
        }
    }

    public String toString() {
        boolean z2;
        switch (this.f3155b) {
            case 1:
                StringBuilder sb = new StringBuilder("MasterKey{keyAlias=");
                String str = this.f3156c;
                sb.append(str);
                sb.append(", isKeyStoreBacked=");
                try {
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    keyStore.load(null);
                    z2 = keyStore.containsAlias(str);
                } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException unused) {
                    z2 = false;
                }
                sb.append(z2);
                sb.append("}");
                return sb.toString();
            case 4:
                return "<" + this.f3156c + '>';
            default:
                return super.toString();
        }
    }

    public C0958p(String str, Object obj) {
        this.f3155b = 1;
        this.f3156c = str;
    }
}
