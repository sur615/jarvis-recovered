package p096b;

import android.window.OnBackInvokedCallback;
import kotlin.jvm.internal.AbstractC1547i;
import p133k2.InterfaceC1517a;
import p133k2.InterfaceC1528l;

/* renamed from: b.v */
/* loaded from: classes.dex */
public final class C1127v {

    /* renamed from: a */
    public static final C1127v f3904a = new C1127v();

    /* renamed from: a */
    public final OnBackInvokedCallback m2482a(InterfaceC1528l interfaceC1528l, InterfaceC1528l interfaceC1528l2, InterfaceC1517a interfaceC1517a, InterfaceC1517a interfaceC1517a2) {
        AbstractC1547i.m3505e("onBackStarted", interfaceC1528l);
        AbstractC1547i.m3505e("onBackProgressed", interfaceC1528l2);
        AbstractC1547i.m3505e("onBackInvoked", interfaceC1517a);
        AbstractC1547i.m3505e("onBackCancelled", interfaceC1517a2);
        return new C1126u(interfaceC1528l, interfaceC1528l2, interfaceC1517a, interfaceC1517a2);
    }
}
