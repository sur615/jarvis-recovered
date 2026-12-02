package androidx.lifecycle;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import androidx.lifecycle.FragmentC1018T;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: androidx.lifecycle.Q */
/* loaded from: classes.dex */
public abstract class AbstractC1016Q {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m2204a(Activity activity, EnumC1047n enumC1047n) {
        C1057x mo2203e;
        AbstractC1547i.m3505e("activity", activity);
        AbstractC1547i.m3505e("event", enumC1047n);
        if (!(activity instanceof InterfaceC1055v) || (mo2203e = ((InterfaceC1055v) activity).mo2203e()) == null) {
            return;
        }
        mo2203e.m2244d(enumC1047n);
    }

    /* renamed from: b */
    public static void m2205b(Activity activity) {
        AbstractC1547i.m3505e("activity", activity);
        if (Build.VERSION.SDK_INT >= 29) {
            FragmentC1018T.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new FragmentC1018T.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new FragmentC1018T(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
