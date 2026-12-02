package p079V1;

import android.location.LocationManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.WeakHashMap;
import p036J.AbstractC0360b;
import p036J.AbstractC0361c;
import p036J.AbstractC0363e;
import p036J.AbstractC0364f;
import p036J.C0365g;
import p040K2.AbstractC0407d;
import p041L.ExecutorC0422e;
import p051O.AbstractC0485e;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.C1177k;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

/* renamed from: V1.t */
/* loaded from: classes.dex */
public final class C0828t extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2663b;

    /* renamed from: c */
    public final /* synthetic */ LocationManager f2664c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0828t(LocationManager locationManager, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2664c = locationManager;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0828t(this.f2664c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0828t) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        String str = "gps";
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2663b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            LocationManager locationManager = this.f2664c;
            this.f2663b = 1;
            C1177k c1177k = new C1177k(AbstractC0407d.m864S(this));
            try {
                AbstractC0485e.m1093b(1, 1, Integer.MAX_VALUE, "maxUpdates");
                C0365g c0365g = new C0365g(Math.min(-1L, 1000L));
                C0827s c0827s = new C0827s(locationManager, c1177k);
                if (locationManager.isProviderEnabled("network")) {
                    str = "network";
                } else if (!locationManager.isProviderEnabled("gps")) {
                    str = null;
                }
                if (str != null) {
                    Looper mainLooper = Looper.getMainLooper();
                    WeakHashMap weakHashMap = AbstractC0363e.f1244a;
                    if (Build.VERSION.SDK_INT >= 31) {
                        AbstractC0361c.m736c(locationManager, str, AbstractC0364f.m737a(c0365g), new ExecutorC0422e(new Handler(mainLooper)), c0827s);
                    } else if (!AbstractC0360b.m732a(locationManager, str, c0365g, c0827s, mainLooper)) {
                        locationManager.requestLocationUpdates(str, 1000L, 0.0f, c0827s, mainLooper);
                    }
                } else {
                    c1177k.resumeWith(null);
                }
            } catch (Exception unused) {
                c1177k.resumeWith(null);
            }
            obj = c1177k.m2507a();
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
