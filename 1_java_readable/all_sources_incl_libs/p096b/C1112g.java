package p096b;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1561w;
import p100c.InterfaceC1179b;
import p106d0.C1371v;
import p120h.AbstractActivityC1430i;
import p137l2.InterfaceC1649a;
import p137l2.InterfaceC1650b;

/* renamed from: b.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C1112g implements InterfaceC1179b {

    /* renamed from: a */
    public final /* synthetic */ int f3845a;

    /* renamed from: b */
    public final /* synthetic */ AbstractActivityC1430i f3846b;

    public /* synthetic */ C1112g(AbstractActivityC1430i abstractActivityC1430i, int i) {
        this.f3845a = i;
        this.f3846b = abstractActivityC1430i;
    }

    @Override // p100c.InterfaceC1179b
    /* renamed from: a */
    public final void mo2460a(AbstractActivityC1120o abstractActivityC1120o) {
        switch (this.f3845a) {
            case 0:
                AbstractActivityC1430i abstractActivityC1430i = this.f3846b;
                AbstractC1547i.m3505e("it", abstractActivityC1120o);
                Bundle m3781c = abstractActivityC1430i.f3873e.f6130b.m3781c("android:support:activity-result");
                if (m3781c != null) {
                    C1118m c1118m = abstractActivityC1430i.f3878j;
                    c1118m.getClass();
                    ArrayList<Integer> integerArrayList = m3781c.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = m3781c.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList == null || integerArrayList == null) {
                        return;
                    }
                    ArrayList<String> stringArrayList2 = m3781c.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                    if (stringArrayList2 != null) {
                        c1118m.f3862d.addAll(stringArrayList2);
                    }
                    Bundle bundle = m3781c.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                    Bundle bundle2 = c1118m.f3865g;
                    if (bundle != null) {
                        bundle2.putAll(bundle);
                    }
                    int size = stringArrayList.size();
                    for (int i = 0; i < size; i++) {
                        String str = stringArrayList.get(i);
                        LinkedHashMap linkedHashMap = c1118m.f3860b;
                        boolean containsKey = linkedHashMap.containsKey(str);
                        LinkedHashMap linkedHashMap2 = c1118m.f3859a;
                        if (containsKey) {
                            Integer num = (Integer) linkedHashMap.remove(str);
                            if (bundle2.containsKey(str)) {
                                continue;
                            } else {
                                if ((linkedHashMap2 instanceof InterfaceC1649a) && !(linkedHashMap2 instanceof InterfaceC1650b)) {
                                    AbstractC1561w.m3516d("kotlin.collections.MutableMap", linkedHashMap2);
                                    throw null;
                                }
                                linkedHashMap2.remove(num);
                            }
                        }
                        Integer num2 = integerArrayList.get(i);
                        AbstractC1547i.m3504d("rcs[i]", num2);
                        int intValue = num2.intValue();
                        String str2 = stringArrayList.get(i);
                        AbstractC1547i.m3504d("keys[i]", str2);
                        String str3 = str2;
                        linkedHashMap2.put(Integer.valueOf(intValue), str3);
                        linkedHashMap.put(str3, Integer.valueOf(intValue));
                    }
                    return;
                }
                return;
            default:
                C1371v c1371v = (C1371v) this.f3846b.f5327v.f95c;
                c1371v.f5063j.m3195b(c1371v, c1371v, null);
                return;
        }
    }
}
