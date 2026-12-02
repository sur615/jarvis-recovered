package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p088Y1.C0938r;
import p158r0.C1973a;
import p158r0.InterfaceC1974b;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements InterfaceC1974b {
    @Override // p158r0.InterfaceC1974b
    /* renamed from: a */
    public final List mo2191a() {
        return C0938r.f3124b;
    }

    @Override // p158r0.InterfaceC1974b
    /* renamed from: b */
    public final Object mo2192b(Context context) {
        AbstractC1547i.m3505e("context", context);
        C1973a m4203c = C1973a.m4203c(context);
        AbstractC1547i.m3504d("getInstance(context)", m4203c);
        if (!m4203c.f6650b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!AbstractC1052s.f3668a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            AbstractC1547i.m3503c("null cannot be cast to non-null type android.app.Application", applicationContext);
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C1051r());
        }
        C1010K c1010k = C1010K.f3574j;
        c1010k.getClass();
        c1010k.f3579f = new Handler();
        c1010k.f3580g.m2244d(EnumC1047n.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        AbstractC1547i.m3503c("null cannot be cast to non-null type android.app.Application", applicationContext2);
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new C1008I(c1010k));
        return c1010k;
    }
}
