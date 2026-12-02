package p139m0;

import android.os.Bundle;
import androidx.lifecycle.C1057x;
import androidx.lifecycle.EnumC1048o;
import java.util.Map;
import kotlin.jvm.internal.AbstractC1547i;
import p096b.C1110e;
import p149p.C1918d;
import p149p.C1920f;

/* renamed from: m0.e */
/* loaded from: classes.dex */
public final class C1686e {

    /* renamed from: a */
    public final InterfaceC1687f f6129a;

    /* renamed from: b */
    public final C1685d f6130b = new C1685d();

    /* renamed from: c */
    public boolean f6131c;

    public C1686e(InterfaceC1687f interfaceC1687f) {
        this.f6129a = interfaceC1687f;
    }

    /* renamed from: a */
    public final void m3786a() {
        InterfaceC1687f interfaceC1687f = this.f6129a;
        C1057x mo2203e = interfaceC1687f.mo2203e();
        if (mo2203e.f3674d != EnumC1048o.f3659c) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        mo2203e.m2241a(new C1682a(interfaceC1687f, 0));
        C1685d c1685d = this.f6130b;
        c1685d.getClass();
        if (c1685d.f6123a) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        mo2203e.m2241a(new C1110e(2, c1685d));
        c1685d.f6123a = true;
        this.f6131c = true;
    }

    /* renamed from: b */
    public final void m3787b(Bundle bundle) {
        if (!this.f6131c) {
            m3786a();
        }
        C1057x mo2203e = this.f6129a.mo2203e();
        if (mo2203e.f3674d.compareTo(EnumC1048o.f3661e) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + mo2203e.f3674d).toString());
        }
        C1685d c1685d = this.f6130b;
        if (!c1685d.f6123a) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (c1685d.f6124b) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        c1685d.f6127e = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        c1685d.f6124b = true;
    }

    /* renamed from: c */
    public final void m3788c(Bundle bundle) {
        AbstractC1547i.m3505e("outBundle", bundle);
        C1685d c1685d = this.f6130b;
        c1685d.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) c1685d.f6127e;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C1920f c1920f = (C1920f) c1685d.f6126d;
        c1920f.getClass();
        C1918d c1918d = new C1918d(c1920f);
        c1920f.f6569d.put(c1918d, Boolean.FALSE);
        while (c1918d.hasNext()) {
            Map.Entry entry = (Map.Entry) c1918d.next();
            bundle2.putBundle((String) entry.getKey(), ((InterfaceC1684c) entry.getValue()).mo2207a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
