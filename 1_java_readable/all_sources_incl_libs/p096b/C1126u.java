package p096b;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import kotlin.jvm.internal.AbstractC1547i;
import p133k2.InterfaceC1517a;
import p133k2.InterfaceC1528l;

/* renamed from: b.u */
/* loaded from: classes.dex */
public final class C1126u implements OnBackAnimationCallback {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC1528l f3900a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC1528l f3901b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC1517a f3902c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC1517a f3903d;

    public C1126u(InterfaceC1528l interfaceC1528l, InterfaceC1528l interfaceC1528l2, InterfaceC1517a interfaceC1517a, InterfaceC1517a interfaceC1517a2) {
        this.f3900a = interfaceC1528l;
        this.f3901b = interfaceC1528l2;
        this.f3902c = interfaceC1517a;
        this.f3903d = interfaceC1517a2;
    }

    public final void onBackCancelled() {
        this.f3903d.invoke();
    }

    public final void onBackInvoked() {
        this.f3902c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractC1547i.m3505e("backEvent", backEvent);
        this.f3901b.invoke(new C1107b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractC1547i.m3505e("backEvent", backEvent);
        this.f3900a.invoke(new C1107b(backEvent));
    }
}
