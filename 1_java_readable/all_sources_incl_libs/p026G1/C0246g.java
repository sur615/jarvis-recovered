package p026G1;

import com.jarvis.assistant.JarvisApp;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p092a.AbstractC0979a;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

/* renamed from: G1.g */
/* loaded from: classes.dex */
public final class C0246g extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public final /* synthetic */ C0247h f881b;

    /* renamed from: c */
    public final /* synthetic */ String f882c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0246g(C0247h c0247h, String str, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f881b = c0247h;
        this.f882c = str;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0246g(this.f881b, this.f882c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0246g) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        String str = AbstractC0979a.m2030Q((JarvisApp) this.f881b.f885b, this.f882c).f890c;
        return str == null ? "Opening YouTube search." : str;
    }
}
