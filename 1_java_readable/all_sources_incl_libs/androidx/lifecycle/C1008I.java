package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: androidx.lifecycle.I */
/* loaded from: classes.dex */
public final class C1008I extends AbstractC1039h {
    final /* synthetic */ C1010K this$0;

    /* renamed from: androidx.lifecycle.I$a */
    public static final class a extends AbstractC1039h {
        final /* synthetic */ C1010K this$0;

        public a(C1010K c1010k) {
            this.this$0 = c1010k;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            AbstractC1547i.m3505e("activity", activity);
            this.this$0.m2202a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            AbstractC1547i.m3505e("activity", activity);
            C1010K c1010k = this.this$0;
            int i = c1010k.f3575b + 1;
            c1010k.f3575b = i;
            if (i == 1 && c1010k.f3578e) {
                c1010k.f3580g.m2244d(EnumC1047n.ON_START);
                c1010k.f3578e = false;
            }
        }
    }

    public C1008I(C1010K c1010k) {
        this.this$0 = c1010k;
    }

    @Override // androidx.lifecycle.AbstractC1039h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        AbstractC1547i.m3505e("activity", activity);
        if (Build.VERSION.SDK_INT < 29) {
            int i = FragmentC1018T.f3608c;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            AbstractC1547i.m3503c("null cannot be cast to non-null type androidx.lifecycle.ReportFragment", findFragmentByTag);
            ((FragmentC1018T) findFragmentByTag).f3609b = this.this$0.f3582i;
        }
    }

    @Override // androidx.lifecycle.AbstractC1039h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        AbstractC1547i.m3505e("activity", activity);
        C1010K c1010k = this.this$0;
        int i = c1010k.f3576c - 1;
        c1010k.f3576c = i;
        if (i == 0) {
            Handler handler = c1010k.f3579f;
            AbstractC1547i.m3502b(handler);
            handler.postDelayed(c1010k.f3581h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        AbstractC1547i.m3505e("activity", activity);
        AbstractC1007H.m2200a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC1039h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        AbstractC1547i.m3505e("activity", activity);
        C1010K c1010k = this.this$0;
        int i = c1010k.f3575b - 1;
        c1010k.f3575b = i;
        if (i == 0 && c1010k.f3577d) {
            c1010k.f3580g.m2244d(EnumC1047n.ON_STOP);
            c1010k.f3578e = true;
        }
    }
}
