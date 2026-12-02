package p002A1;

import android.os.Build;
import android.util.Log;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import java.util.concurrent.Executors;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.C2138g;
import p167t2.InterfaceC2164t;

/* renamed from: A1.g */
/* loaded from: classes.dex */
public final class C0010g extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f25b;

    /* renamed from: c */
    public final /* synthetic */ JarvisAccessibilityService f26c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0010g(JarvisAccessibilityService jarvisAccessibilityService, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f26c = jarvisAccessibilityService;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0010g(this.f26c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0010g) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f25b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            JarvisAccessibilityService jarvisAccessibilityService = this.f26c;
            this.f25b = 1;
            C2138g c2138g = new C2138g(1, AbstractC0407d.m864S(this));
            c2138g.m4457r();
            C0009f c0009f = new C0009f(c2138g);
            jarvisAccessibilityService.getClass();
            if (Build.VERSION.SDK_INT >= 30) {
                try {
                    jarvisAccessibilityService.takeScreenshot(0, Executors.newSingleThreadExecutor(), new C0016m(c0009f));
                } catch (Exception e) {
                    Log.e("JarvisAccessibility", "takeScreenshot exception: " + e.getMessage());
                    c0009f.invoke(null);
                }
            } else {
                c0009f.invoke(null);
            }
            obj = c2138g.m4456q();
            EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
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
