package p065R1;

import android.widget.Toast;
import com.jarvis.assistant.p104ui.memory.MemoryActivity;
import p034I1.C0351t;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p163s2.AbstractC2049j;
import p167t2.InterfaceC2164t;

/* renamed from: R1.i */
/* loaded from: classes.dex */
public final class C0718i extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2391b;

    /* renamed from: c */
    public final /* synthetic */ MemoryActivity f2392c;

    /* renamed from: d */
    public final /* synthetic */ String f2393d;

    /* renamed from: e */
    public final /* synthetic */ String f2394e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0718i(MemoryActivity memoryActivity, String str, String str2, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2392c = memoryActivity;
        this.f2393d = str;
        this.f2394e = str2;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0718i(this.f2392c, this.f2393d, this.f2394e, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0718i) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2391b;
        MemoryActivity memoryActivity = this.f2392c;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C0351t c0351t = (C0351t) memoryActivity.f4740C.getValue();
            String str = this.f2393d;
            String obj2 = AbstractC2049j.m4303h1(AbstractC2049j.m4302g1(30, str)).toString();
            this.f2391b = 1;
            if (c0351t.m720c(str, this.f2394e, obj2, this.f2393d, this) == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        Toast.makeText(memoryActivity, "Memory saved", 0).show();
        return C0914j.f3069a;
    }
}
