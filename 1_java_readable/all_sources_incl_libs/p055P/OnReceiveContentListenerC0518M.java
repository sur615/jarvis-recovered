package p055P;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import java.util.Objects;
import p004B.C0031a;
import p017E0.AbstractC0174a;
import p077V.C0793r;

/* renamed from: P.M */
/* loaded from: classes.dex */
public final class OnReceiveContentListenerC0518M implements OnReceiveContentListener {

    /* renamed from: a */
    public final InterfaceC0563q f1911a;

    public OnReceiveContentListenerC0518M(InterfaceC0563q interfaceC0563q) {
        this.f1911a = interfaceC0563q;
    }

    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        C0541f c0541f = new C0541f(new C0031a(contentInfo));
        C0541f m1704a = ((C0793r) this.f1911a).m1704a(view, c0541f);
        if (m1704a == null) {
            return null;
        }
        if (m1704a == c0541f) {
            return contentInfo;
        }
        ContentInfo mo94i = m1704a.f1954a.mo94i();
        Objects.requireNonNull(mo94i);
        return AbstractC0174a.m407j(mo94i);
    }
}
