package p096b;

import android.content.Intent;
import android.content.IntentSender;
import java.io.Serializable;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0031a;
import p105d.C1324e;
import p105d.InterfaceC1321b;
import p127j0.C1498a;

/* renamed from: b.l */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1117l implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f3855b;

    /* renamed from: c */
    public final /* synthetic */ Object f3856c;

    /* renamed from: d */
    public final /* synthetic */ int f3857d;

    /* renamed from: e */
    public final /* synthetic */ Object f3858e;

    public /* synthetic */ RunnableC1117l(int i, int i3, Object obj, Object obj2) {
        this.f3855b = i3;
        this.f3856c = obj;
        this.f3857d = i;
        this.f3858e = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3855b) {
            case 0:
                C1118m c1118m = (C1118m) this.f3856c;
                AbstractC1547i.m3505e("this$0", c1118m);
                Serializable serializable = (Serializable) ((C0031a) this.f3858e).f95c;
                String str = (String) c1118m.f3859a.get(Integer.valueOf(this.f3857d));
                if (str != null) {
                    C1324e c1324e = (C1324e) c1118m.f3863e.get(str);
                    if ((c1324e != null ? c1324e.f4798a : null) != null) {
                        InterfaceC1321b interfaceC1321b = c1324e.f4798a;
                        if (c1118m.f3862d.remove(str)) {
                            interfaceC1321b.mo1433a(serializable);
                            break;
                        }
                    } else {
                        c1118m.f3865g.remove(str);
                        c1118m.f3864f.put(str, serializable);
                        break;
                    }
                }
                break;
            case 1:
                C1118m c1118m2 = (C1118m) this.f3856c;
                AbstractC1547i.m3505e("this$0", c1118m2);
                IntentSender.SendIntentException sendIntentException = (IntentSender.SendIntentException) this.f3858e;
                AbstractC1547i.m3505e("$e", sendIntentException);
                c1118m2.m2462a(this.f3857d, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
                break;
            default:
                ((C1498a) this.f3856c).f5478b.mo90e(this.f3857d, (Serializable) this.f3858e);
                break;
        }
    }
}
