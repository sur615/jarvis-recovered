package p096b;

import android.os.Bundle;
import androidx.lifecycle.EnumC1047n;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p120h.AbstractActivityC1430i;
import p139m0.InterfaceC1684c;

/* renamed from: b.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C1111f implements InterfaceC1684c {

    /* renamed from: a */
    public final /* synthetic */ int f3843a;

    /* renamed from: b */
    public final /* synthetic */ AbstractActivityC1430i f3844b;

    public /* synthetic */ C1111f(AbstractActivityC1430i abstractActivityC1430i, int i) {
        this.f3843a = i;
        this.f3844b = abstractActivityC1430i;
    }

    @Override // p139m0.InterfaceC1684c
    /* renamed from: a */
    public final Bundle mo2207a() {
        switch (this.f3843a) {
            case 0:
                AbstractActivityC1430i abstractActivityC1430i = this.f3844b;
                Bundle bundle = new Bundle();
                C1118m c1118m = abstractActivityC1430i.f3878j;
                c1118m.getClass();
                LinkedHashMap linkedHashMap = c1118m.f3860b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(c1118m.f3862d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(c1118m.f3865g));
                return bundle;
            default:
                AbstractActivityC1430i abstractActivityC1430i2 = this.f3844b;
                while (AbstractActivityC1430i.m3381p(abstractActivityC1430i2.m3383n())) {
                }
                abstractActivityC1430i2.f5328w.m2244d(EnumC1047n.ON_STOP);
                return new Bundle();
        }
    }
}
