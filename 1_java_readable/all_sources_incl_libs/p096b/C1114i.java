package p096b;

import android.app.Activity;
import android.window.OnBackInvokedDispatcher;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: b.i */
/* loaded from: classes.dex */
public final class C1114i {

    /* renamed from: a */
    public static final C1114i f3849a = new C1114i();

    /* renamed from: a */
    public final OnBackInvokedDispatcher m2461a(Activity activity) {
        AbstractC1547i.m3505e("activity", activity);
        OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
        AbstractC1547i.m3504d("activity.getOnBackInvokedDispatcher()", onBackInvokedDispatcher);
        return onBackInvokedDispatcher;
    }
}
