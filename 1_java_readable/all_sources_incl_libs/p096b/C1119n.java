package p096b;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.C1028b0;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p020F.RunnableC0211n;
import p085X1.C0914j;
import p120h.AbstractActivityC1430i;
import p133k2.InterfaceC1517a;

/* renamed from: b.n */
/* loaded from: classes.dex */
public final class C1119n extends AbstractC1548j implements InterfaceC1517a {

    /* renamed from: b */
    public final /* synthetic */ int f3867b;

    /* renamed from: c */
    public final /* synthetic */ AbstractActivityC1430i f3868c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1119n(AbstractActivityC1430i abstractActivityC1430i, int i) {
        super(0);
        this.f3867b = i;
        this.f3868c = abstractActivityC1430i;
    }

    @Override // p133k2.InterfaceC1517a
    public final Object invoke() {
        switch (this.f3867b) {
            case 0:
                AbstractActivityC1430i abstractActivityC1430i = this.f3868c;
                return new C1028b0(abstractActivityC1430i.getApplication(), abstractActivityC1430i, abstractActivityC1430i.getIntent() != null ? abstractActivityC1430i.getIntent().getExtras() : null);
            case 1:
                this.f3868c.reportFullyDrawn();
                return C0914j.f3069a;
            case 2:
                AbstractActivityC1430i abstractActivityC1430i2 = this.f3868c;
                return new C1122q(abstractActivityC1430i2.f3875g, new C1119n(abstractActivityC1430i2, 1));
            default:
                AbstractActivityC1430i abstractActivityC1430i3 = this.f3868c;
                C1131z c1131z = new C1131z(new RunnableC1109d(abstractActivityC1430i3, 1));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (AbstractC1547i.m3501a(Looper.myLooper(), Looper.getMainLooper())) {
                        abstractActivityC1430i3.f3870b.m2241a(new C1113h(c1131z, abstractActivityC1430i3));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new RunnableC0211n(abstractActivityC1430i3, 6, c1131z));
                    }
                }
                return c1131z;
        }
    }
}
