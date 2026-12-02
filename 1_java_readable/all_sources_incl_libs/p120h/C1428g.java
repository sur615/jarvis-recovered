package p120h;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.AbstractC1547i;
import p139m0.C1685d;
import p139m0.InterfaceC1684c;

/* renamed from: h.g */
/* loaded from: classes.dex */
public final class C1428g implements InterfaceC1684c {

    /* renamed from: a */
    public final /* synthetic */ int f5323a = 0;

    /* renamed from: b */
    public final Object f5324b;

    public C1428g(C1685d c1685d) {
        AbstractC1547i.m3505e("registry", c1685d);
        this.f5324b = new LinkedHashSet();
        c1685d.m3784f("androidx.savedstate.Restarter", this);
    }

    @Override // p139m0.InterfaceC1684c
    /* renamed from: a */
    public final Bundle mo2207a() {
        switch (this.f5323a) {
            case 0:
                Bundle bundle = new Bundle();
                ((AbstractActivityC1430i) this.f5324b).m3382m().getClass();
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                bundle2.putStringArrayList("classes_to_restore", new ArrayList<>((LinkedHashSet) this.f5324b));
                return bundle2;
        }
    }

    public C1428g(AbstractActivityC1430i abstractActivityC1430i) {
        this.f5324b = abstractActivityC1430i;
    }
}
