package p030H1;

import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.data.model.ConversationState;
import p006B1.C0058o;
import p061Q1.C0675w;
import p070S2.AbstractC0730a;
import p085X1.C0908d;
import p085X1.InterfaceC0905a;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p165t0.AbstractC2097x;
import p178w2.C2269v;

/* renamed from: H1.D */
/* loaded from: classes.dex */
public final class C0282D extends AbstractC1384h implements InterfaceC0905a {

    /* renamed from: b */
    public final /* synthetic */ int f1011b;

    /* renamed from: c */
    public /* synthetic */ boolean f1012c;

    /* renamed from: d */
    public /* synthetic */ boolean f1013d;

    /* renamed from: e */
    public /* synthetic */ boolean f1014e;

    /* renamed from: f */
    public /* synthetic */ Object f1015f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0282D(int i, InterfaceC1170d interfaceC1170d, int i3) {
        super(i, interfaceC1170d);
        this.f1011b = i3;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        switch (this.f1011b) {
            case 0:
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                AbstractC0730a.m1569P(obj);
                C0058o c0058o = (C0058o) this.f1015f;
                boolean z2 = this.f1012c;
                boolean z3 = this.f1013d;
                boolean z4 = this.f1014e;
                C2269v c2269v = JarvisApp.f4580n;
                return new C0908d(c0058o, Boolean.valueOf(AbstractC2097x.m4394a().m3010d().m790m().equals("always") || (!z2 && (z3 || z4))));
            default:
                EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
                AbstractC0730a.m1569P(obj);
                return new C0675w(this.f1012c, this.f1013d, (ConversationState) this.f1015f, this.f1014e);
        }
    }
}
