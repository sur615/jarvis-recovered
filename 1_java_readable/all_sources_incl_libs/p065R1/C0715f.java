package p065R1;

import com.jarvis.assistant.p104ui.memory.MemoryActivity;
import java.util.List;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;

/* renamed from: R1.f */
/* loaded from: classes.dex */
public final class C0715f extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public /* synthetic */ Object f2385b;

    /* renamed from: c */
    public final /* synthetic */ MemoryActivity f2386c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0715f(MemoryActivity memoryActivity, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2386c = memoryActivity;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C0715f c0715f = new C0715f(this.f2386c, interfaceC1170d);
        c0715f.f2385b = obj;
        return c0715f;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        C0715f c0715f = (C0715f) create((List) obj, (InterfaceC1170d) obj2);
        C0914j c0914j = C0914j.f3069a;
        c0715f.invokeSuspend(c0914j);
        return c0914j;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        List list = (List) this.f2385b;
        MemoryActivity memoryActivity = this.f2386c;
        memoryActivity.f4742E = list;
        memoryActivity.m3133v();
        return C0914j.f3069a;
    }
}
