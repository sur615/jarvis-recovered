package p073T1;

import android.content.res.ColorStateList;
import android.graphics.Color;
import com.jarvis.assistant.p104ui.settings.ApiConnectionActivity;
import kotlin.jvm.internal.AbstractC1547i;
import p003A2.ExecutorC0020d;
import p043L1.C0430a;
import p070S2.AbstractC0730a;
import p081W0.C0845j;
import p085X1.C0908d;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: T1.c */
/* loaded from: classes.dex */
public final class C0735c extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2434b;

    /* renamed from: c */
    public final /* synthetic */ ApiConnectionActivity f2435c;

    /* renamed from: d */
    public final /* synthetic */ String f2436d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0735c(ApiConnectionActivity apiConnectionActivity, String str, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2435c = apiConnectionActivity;
        this.f2436d = str;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0735c(this.f2435c, this.f2436d, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0735c) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        String str;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2434b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            long currentTimeMillis = System.currentTimeMillis();
            ExecutorC0020d executorC0020d = AbstractC2103C.f7001b;
            C0734b c0734b = new C0734b(this.f2436d, this.f2435c, currentTimeMillis, null);
            this.f2434b = 1;
            obj = AbstractC2168v.m4522y(executorC0020d, c0734b, this);
            if (obj == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        C0908d c0908d = (C0908d) obj;
        ApiConnectionActivity apiConnectionActivity = this.f2435c;
        C0430a c0430a = apiConnectionActivity.f4758B;
        if (c0430a == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        c0430a.f1510f.setEnabled(true);
        boolean booleanValue = ((Boolean) c0908d.f3059b).booleanValue();
        Object obj2 = c0908d.f3060c;
        if (booleanValue) {
            C0430a c0430a2 = apiConnectionActivity.f4758B;
            if (c0430a2 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0430a2.f1519o.setText("Ping: " + obj2 + "ms • Valid");
            C0430a c0430a3 = apiConnectionActivity.f4758B;
            if (c0430a3 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0430a3.f1518n.setText("CONNECTED • HANDSHAKE OK");
            C0430a c0430a4 = apiConnectionActivity.f4758B;
            if (c0430a4 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0430a4.f1520p.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#22C55E")));
            C0430a c0430a5 = apiConnectionActivity.f4758B;
            if (c0430a5 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            C0845j.m1736g(c0430a5.f1505a, "Connection verified! Ping: " + obj2 + "ms", 0).m1737h();
        } else {
            C0430a c0430a6 = apiConnectionActivity.f4758B;
            if (c0430a6 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            if (AbstractC1547i.m3501a(obj2, new Integer(-1))) {
                str = "Network Timeout";
            } else {
                str = "HTTP " + obj2 + " Error";
            }
            c0430a6.f1519o.setText(str);
            C0430a c0430a7 = apiConnectionActivity.f4758B;
            if (c0430a7 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0430a7.f1518n.setText("FAILED • INVALID KEY OR NETWORK");
            C0430a c0430a8 = apiConnectionActivity.f4758B;
            if (c0430a8 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0430a8.f1520p.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#EF4444")));
            C0430a c0430a9 = apiConnectionActivity.f4758B;
            if (c0430a9 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            C0845j.m1736g(c0430a9.f1505a, "Connection failed. Please verify API key.", 0).m1737h();
        }
        return C0914j.f3069a;
    }
}
