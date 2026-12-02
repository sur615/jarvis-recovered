package p096b;

import kotlin.jvm.internal.AbstractC1547i;
import p120h.AbstractActivityC1430i;

/* renamed from: b.d */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1109d implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f3839b;

    /* renamed from: c */
    public final /* synthetic */ AbstractActivityC1430i f3840c;

    public /* synthetic */ RunnableC1109d(AbstractActivityC1430i abstractActivityC1430i, int i) {
        this.f3839b = i;
        this.f3840c = abstractActivityC1430i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3839b) {
            case 0:
                this.f3840c.invalidateOptionsMenu();
                return;
            default:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e) {
                    if (!AbstractC1547i.m3501a(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e;
                    }
                    return;
                } catch (NullPointerException e3) {
                    if (!AbstractC1547i.m3501a(e3.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e3;
                    }
                    return;
                }
        }
    }
}
