package p027G2;

import java.io.IOException;
import kotlin.jvm.internal.AbstractC1547i;
import p011C2.C0133t;
import p011C2.C0136w;
import p011C2.InterfaceC0130q;
import p031H2.C0326g;

/* renamed from: G2.a */
/* loaded from: classes.dex */
public final class C0249a implements InterfaceC0130q {

    /* renamed from: a */
    public static final C0249a f891a = new C0249a();

    @Override // p011C2.InterfaceC0130q
    /* renamed from: a */
    public final C0136w mo291a(C0326g c0326g) {
        C0258j c0258j = c0326g.f1123a;
        c0258j.getClass();
        synchronized (c0258j) {
            try {
                if (!c0258j.f941o) {
                    throw new IllegalStateException("released");
                }
                if (c0258j.f940n) {
                    throw new IllegalStateException("Check failed.");
                }
                if (c0258j.f939m) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C0254f c0254f = c0258j.f935i;
        AbstractC1547i.m3502b(c0254f);
        C0133t c0133t = c0258j.f928b;
        AbstractC1547i.m3505e("client", c0133t);
        try {
            C0253e c0253e = new C0253e(c0258j, c0254f, c0254f.m629a(c0326g.f1128f, c0326g.f1129g, c0326g.f1130h, c0133t.f549z, c0133t.f530g, !AbstractC1547i.m3501a((String) c0326g.f1127e.f1172d, "GET")).m652j(c0133t, c0326g));
            c0258j.f938l = c0253e;
            c0258j.f943q = c0253e;
            synchronized (c0258j) {
                c0258j.f939m = true;
                c0258j.f940n = true;
            }
            if (c0258j.f942p) {
                throw new IOException("Canceled");
            }
            return C0326g.m712a(c0326g, 0, c0253e, null, 61).m713b(c0326g.f1127e);
        } catch (C0263o e) {
            c0254f.m631c(e.f970c);
            throw e;
        } catch (IOException e3) {
            c0254f.m631c(e3);
            throw new C0263o(e3);
        }
    }
}
