package p065R1;

import android.widget.Toast;
import androidx.room.CoroutinesRoom;
import com.jarvis.assistant.data.memory.MemoryDatabase_Impl;
import com.jarvis.assistant.p104ui.memory.MemoryActivity;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p034I1.C0338g;
import p034I1.C0341j;
import p034I1.C0351t;
import p034I1.CallableC0337f;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

/* renamed from: R1.j */
/* loaded from: classes.dex */
public final class C0719j extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2395b;

    /* renamed from: c */
    public final /* synthetic */ MemoryActivity f2396c;

    /* renamed from: d */
    public final /* synthetic */ C0341j f2397d;

    /* renamed from: e */
    public final /* synthetic */ String f2398e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0719j(MemoryActivity memoryActivity, C0341j c0341j, String str, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2396c = memoryActivity;
        this.f2397d = c0341j;
        this.f2398e = str;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0719j(this.f2396c, this.f2397d, this.f2398e, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0719j) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        int i = 1;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i3 = this.f2395b;
        C0914j c0914j = C0914j.f3069a;
        MemoryActivity memoryActivity = this.f2396c;
        if (i3 == 0) {
            AbstractC0730a.m1569P(obj);
            C0351t c0351t = (C0351t) memoryActivity.f4740C.getValue();
            long currentTimeMillis = System.currentTimeMillis();
            C0341j c0341j = this.f2397d;
            long j = c0341j.f1178a;
            List list = C0341j.f1177g;
            String str = c0341j.f1179b;
            AbstractC1547i.m3505e("category", str);
            String str2 = c0341j.f1180c;
            AbstractC1547i.m3505e("key", str2);
            String str3 = this.f2398e;
            AbstractC1547i.m3505e("value", str3);
            C0341j c0341j2 = new C0341j(j, str, str2, str3, str3, currentTimeMillis);
            this.f2395b = 1;
            C0338g c0338g = c0351t.f1221a;
            c0338g.getClass();
            Object execute = CoroutinesRoom.execute((MemoryDatabase_Impl) c0338g.f1171c, true, new CallableC0337f(c0338g, c0341j2, i), this);
            if (execute != enumC1187a) {
                execute = c0914j;
            }
            if (execute == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        Toast.makeText(memoryActivity, "Memory updated", 0).show();
        return c0914j;
    }
}
