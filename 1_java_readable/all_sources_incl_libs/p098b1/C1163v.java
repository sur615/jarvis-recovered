package p098b1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1251a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.C1231F;
import com.google.crypto.tink.shaded.protobuf.C1267i;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p094a1.AbstractC0995n;
import p094a1.C0986e;
import p094a1.InterfaceC0982a;
import p117g0.AbstractC1401b;
import p118g1.C1405c;
import p122h1.AbstractC1454d;
import p140m1.C1716b0;

/* renamed from: b1.v */
/* loaded from: classes.dex */
public final class C1163v implements InterfaceC0982a {

    /* renamed from: c */
    public static final byte[] f3993c = new byte[0];

    /* renamed from: a */
    public final C1716b0 f3994a;

    /* renamed from: b */
    public final C1405c f3995b;

    public C1163v(C1716b0 c1716b0, C1405c c1405c) {
        this.f3994a = c1716b0;
        this.f3995b = c1405c;
    }

    @Override // p094a1.InterfaceC0982a
    /* renamed from: a */
    public final byte[] mo2065a(byte[] bArr, byte[] bArr2) {
        AbstractC1251a mo2491a;
        C1716b0 c1716b0 = this.f3994a;
        AtomicReference atomicReference = AbstractC0995n.f3253a;
        synchronized (AbstractC0995n.class) {
            try {
                AbstractC1454d abstractC1454d = ((C0986e) AbstractC0995n.f3253a.get()).m2070a(c1716b0.m3868D()).f3233a;
                Class cls = (Class) abstractC1454d.f5376b;
                if (!((Map) abstractC1454d.f5377c).keySet().contains(cls) && !Void.class.equals(cls)) {
                    throw new IllegalArgumentException("Given internalKeyMananger " + abstractC1454d.toString() + " does not support primitive class " + cls.getName());
                }
                if (!((Boolean) AbstractC0995n.f3255c.get(c1716b0.m3868D())).booleanValue()) {
                    throw new GeneralSecurityException("newKey-operation not permitted for key type " + c1716b0.m3868D());
                }
                AbstractC1269j m3869E = c1716b0.m3869E();
                try {
                    AbstractC1401b mo2501n = abstractC1454d.mo2501n();
                    AbstractC1251a mo2493c = mo2501n.mo2493c(m3869E);
                    mo2501n.mo2494d(mo2493c);
                    mo2491a = mo2501n.mo2491a(mo2493c);
                } catch (C1231F e) {
                    throw new GeneralSecurityException("Failures parsing proto of type ".concat(((Class) abstractC1454d.mo2501n().f5130a).getName()), e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        byte[] m2780e = mo2491a.m2780e();
        byte[] mo2065a = this.f3995b.mo2065a(m2780e, f3993c);
        byte[] mo2065a2 = ((InterfaceC0982a) AbstractC0995n.m2086c(this.f3994a.m3868D(), AbstractC1269j.m2849h(0, m2780e.length, m2780e), InterfaceC0982a.class)).mo2065a(bArr, bArr2);
        return ByteBuffer.allocate(mo2065a.length + 4 + mo2065a2.length).putInt(mo2065a.length).put(mo2065a).put(mo2065a2).array();
    }

    @Override // p094a1.InterfaceC0982a
    /* renamed from: b */
    public final byte[] mo2066b(byte[] bArr, byte[] bArr2) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            int i = wrap.getInt();
            if (i <= 0 || i > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i];
            wrap.get(bArr3, 0, i);
            byte[] bArr4 = new byte[wrap.remaining()];
            wrap.get(bArr4, 0, wrap.remaining());
            byte[] mo2066b = this.f3995b.mo2066b(bArr3, f3993c);
            String m3868D = this.f3994a.m3868D();
            AtomicReference atomicReference = AbstractC0995n.f3253a;
            C1267i c1267i = AbstractC1269j.f4524c;
            return ((InterfaceC0982a) AbstractC0995n.m2086c(m3868D, AbstractC1269j.m2849h(0, mo2066b.length, mo2066b), InterfaceC0982a.class)).mo2066b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e) {
            e = e;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e3) {
            e = e3;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e4) {
            e = e4;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }
}
