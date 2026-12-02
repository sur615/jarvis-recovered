package p065R1;

import android.widget.Toast;
import androidx.room.CoroutinesRoom;
import com.jarvis.assistant.data.memory.MemoryDatabase_Impl;
import com.jarvis.assistant.p104ui.memory.MemoryActivity;
import p034I1.C0338g;
import p034I1.C0341j;
import p034I1.C0351t;
import p034I1.CallableC0332a;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

/* renamed from: R1.e */
/* loaded from: classes.dex */
public final class C0714e extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2382b;

    /* renamed from: c */
    public final /* synthetic */ MemoryActivity f2383c;

    /* renamed from: d */
    public final /* synthetic */ C0341j f2384d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0714e(MemoryActivity memoryActivity, C0341j c0341j, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2383c = memoryActivity;
        this.f2384d = c0341j;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0714e(this.f2383c, this.f2384d, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0714e) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2382b;
        C0914j c0914j = C0914j.f3069a;
        MemoryActivity memoryActivity = this.f2383c;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C0351t c0351t = (C0351t) memoryActivity.f4740C.getValue();
            long j = this.f2384d.f1178a;
            this.f2382b = 1;
            C0338g c0338g = c0351t.f1221a;
            c0338g.getClass();
            Object execute = CoroutinesRoom.execute((MemoryDatabase_Impl) c0338g.f1171c, true, new CallableC0332a(c0338g, j), this);
            if (execute != enumC1187a) {
                execute = c0914j;
            }
            if (execute == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        Toast.makeText(memoryActivity, "Memory deleted", 0).show();
        return c0914j;
    }
}
