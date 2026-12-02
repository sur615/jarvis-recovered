package p030H1;

import android.util.Log;
import com.jarvis.assistant.JarvisApp;
import kotlin.jvm.internal.AbstractC1547i;
import p003A2.C0021e;
import p004B.C0040j;
import p010C1.C0088b;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p164t.AbstractC2059a;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;
import p186y2.AbstractC2365o;

/* renamed from: H1.t */
/* loaded from: classes.dex */
public final class C0313t extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f1096b;

    /* renamed from: c */
    public final /* synthetic */ JarvisApp f1097c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC0730a f1098d;

    /* renamed from: e */
    public final /* synthetic */ String f1099e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0313t(JarvisApp jarvisApp, AbstractC0730a abstractC0730a, String str, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1097c = jarvisApp;
        this.f1098d = abstractC0730a;
        this.f1099e = str;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0313t(this.f1097c, this.f1098d, this.f1099e, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0313t) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        String str = this.f1099e;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f1096b;
        JarvisApp jarvisApp = this.f1097c;
        try {
            if (i == 0) {
                AbstractC0730a.m1569P(obj);
                C0040j c0040j = jarvisApp.f4593l;
                if (c0040j == null) {
                    AbstractC1547i.m3508h("commandExecutor");
                    throw null;
                }
                AbstractC0730a abstractC0730a = this.f1098d;
                this.f1096b = 1;
                C0021e c0021e = AbstractC2103C.f7000a;
                obj = AbstractC2168v.m4522y(AbstractC2365o.f7814a, new C0088b(abstractC0730a, c0040j, null), this);
                if (obj == enumC1187a) {
                    return enumC1187a;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0730a.m1569P(obj);
            }
            String str2 = (String) obj;
            Log.i("JarvisService", "Command executed successfully: " + str2 + " (source: " + str + ")");
            jarvisApp.m3008b().m3436a(str, str2);
        } catch (Exception e) {
            AbstractC2059a.m4320d("Command execution FAILED: ", e.getMessage(), "JarvisService", e);
        }
        return C0914j.f3069a;
    }
}
