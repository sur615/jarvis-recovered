package p026G1;

import com.jarvis.assistant.JarvisApp;
import p019E2.C0197c;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p092a.AbstractC0979a;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

/* renamed from: G1.f */
/* loaded from: classes.dex */
public final class C0245f extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public final /* synthetic */ C0247h f879b;

    /* renamed from: c */
    public final /* synthetic */ String f880c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0245f(C0247h c0247h, String str, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f879b = c0247h;
        this.f880c = str;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0245f(this.f879b, this.f880c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0245f) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        C0247h c0247h = this.f879b;
        C0248i m2029P = AbstractC0979a.m2029P((JarvisApp) c0247h.f885b, this.f880c, ((C0197c) c0247h.f886c).m492z());
        String str = m2029P.f890c;
        return str == null ? m2029P.f888a ? "Playing on YouTube." : "Failed to play on YouTube." : str;
    }
}
