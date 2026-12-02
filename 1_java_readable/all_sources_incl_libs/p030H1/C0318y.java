package p030H1;

import com.jarvis.assistant.JarvisApp;
import java.util.List;
import p018E1.C0194e;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p092a.AbstractC0979a;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1528l;

/* renamed from: H1.y */
/* loaded from: classes.dex */
public final class C0318y extends AbstractC1384h implements InterfaceC1528l {

    /* renamed from: b */
    public int f1112b;

    /* renamed from: c */
    public final /* synthetic */ JarvisApp f1113c;

    /* renamed from: d */
    public final /* synthetic */ String f1114d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0318y(JarvisApp jarvisApp, String str, InterfaceC1170d interfaceC1170d) {
        super(1, interfaceC1170d);
        this.f1113c = jarvisApp;
        this.f1114d = str;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(InterfaceC1170d interfaceC1170d) {
        return new C0318y(this.f1113c, this.f1114d, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(Object obj) {
        return ((C0318y) create((InterfaceC1170d) obj)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f1112b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C0194e m3009c = this.f1113c.m3009c();
            List m2020C = AbstractC0979a.m2020C(this.f1114d);
            this.f1112b = 1;
            obj = m3009c.m447g(m2020C, this);
            if (obj == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        return obj;
    }
}
