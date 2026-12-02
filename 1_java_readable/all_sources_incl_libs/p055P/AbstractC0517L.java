package p055P;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;
import p004B.C0031a;
import p017E0.AbstractC0174a;

/* renamed from: P.L */
/* loaded from: classes.dex */
public abstract class AbstractC0517L {
    /* renamed from: a */
    public static String[] m1209a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    /* renamed from: b */
    public static C0541f m1210b(View view, C0541f c0541f) {
        ContentInfo mo94i = c0541f.f1954a.mo94i();
        Objects.requireNonNull(mo94i);
        ContentInfo m407j = AbstractC0174a.m407j(mo94i);
        ContentInfo performReceiveContent = view.performReceiveContent(m407j);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == m407j ? c0541f : new C0541f(new C0031a(performReceiveContent));
    }

    /* renamed from: c */
    public static void m1211c(View view, String[] strArr, InterfaceC0563q interfaceC0563q) {
        if (interfaceC0563q == null) {
            view.setOnReceiveContentListener(strArr, null);
        } else {
            view.setOnReceiveContentListener(strArr, new OnReceiveContentListenerC0518M(interfaceC0563q));
        }
    }
}
