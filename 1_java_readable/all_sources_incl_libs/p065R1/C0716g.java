package p065R1;

import androidx.room.CoroutinesRoom;
import androidx.room.RoomSQLiteQuery;
import com.jarvis.assistant.data.memory.MemoryDatabase_Impl;
import com.jarvis.assistant.p104ui.memory.MemoryActivity;
import kotlin.jvm.internal.AbstractC1547i;
import p034I1.C0338g;
import p034I1.C0351t;
import p034I1.CallableC0333b;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.C1176j;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p175v2.EnumC2212a;
import p178w2.AbstractC2255h;
import p178w2.C2254g;
import p178w2.InterfaceC2251d;
import p182x2.C2311l;
import p182x2.C2320u;

/* renamed from: R1.g */
/* loaded from: classes.dex */
public final class C0716g extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2387b;

    /* renamed from: c */
    public final /* synthetic */ MemoryActivity f2388c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0716g(MemoryActivity memoryActivity, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2388c = memoryActivity;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0716g(this.f2388c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0716g) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2387b;
        C0914j c0914j = C0914j.f3069a;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            MemoryActivity memoryActivity = this.f2388c;
            C0338g c0338g = ((C0351t) memoryActivity.f4740C.getValue()).f1221a;
            c0338g.getClass();
            CallableC0333b callableC0333b = new CallableC0333b(c0338g, RoomSQLiteQuery.acquire("SELECT * FROM memories ORDER BY timestamp DESC", 0), 0);
            InterfaceC2251d createFlow = CoroutinesRoom.createFlow((MemoryDatabase_Impl) c0338g.f1171c, false, new String[]{"memories"}, callableC0333b);
            C0715f c0715f = new C0715f(memoryActivity, null);
            this.f2387b = 1;
            int i3 = AbstractC2255h.f7536a;
            C2254g c2254g = new C2254g(c0715f, (InterfaceC1170d) null);
            InterfaceC1175i interfaceC1175i = C1176j.f4007b;
            EnumC2212a enumC2212a = EnumC2212a.f7271b;
            interfaceC1175i.plus(interfaceC1175i);
            AbstractC1547i.m3501a(interfaceC1175i, interfaceC1175i);
            Object mo1952h = new C2311l(c2254g, createFlow, interfaceC1175i, 0, enumC2212a).mo1952h(C2320u.f7744b, this);
            if (mo1952h != enumC1187a) {
                mo1952h = c0914j;
            }
            if (mo1952h != enumC1187a) {
                mo1952h = c0914j;
            }
            if (mo1952h == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        return c0914j;
    }
}
