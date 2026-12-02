package p106d0;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
import p105d.C1320a;
import p105d.InterfaceC1321b;

/* renamed from: d0.A */
/* loaded from: classes.dex */
public final class C1329A implements InterfaceC1321b {

    /* renamed from: a */
    public final /* synthetic */ int f4811a;

    /* renamed from: b */
    public final /* synthetic */ C1337I f4812b;

    public /* synthetic */ C1329A(C1337I c1337i, int i) {
        this.f4811a = i;
        this.f4812b = c1337i;
    }

    @Override // p105d.InterfaceC1321b
    /* renamed from: a */
    public final void mo1433a(Object obj) {
        switch (this.f4811a) {
            case 0:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i = 0; i < arrayList.size(); i++) {
                    iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
                }
                C1337I c1337i = this.f4812b;
                C1334F c1334f = (C1334F) c1337i.f4824C.pollFirst();
                if (c1334f == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                    break;
                } else {
                    String str = c1334f.f4818b;
                    if (c1337i.f4837c.m146j(str) == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                        break;
                    }
                }
                break;
            case 1:
                C1320a c1320a = (C1320a) obj;
                C1337I c1337i2 = this.f4812b;
                C1334F c1334f2 = (C1334F) c1337i2.f4824C.pollFirst();
                if (c1334f2 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                    break;
                } else {
                    String str2 = c1334f2.f4818b;
                    AbstractComponentCallbacksC1369t m146j = c1337i2.f4837c.m146j(str2);
                    if (m146j == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                        break;
                    } else {
                        m146j.m3294t(c1334f2.f4819c, c1320a.f4792b, c1320a.f4793c);
                        break;
                    }
                }
            default:
                C1320a c1320a2 = (C1320a) obj;
                C1337I c1337i3 = this.f4812b;
                C1334F c1334f3 = (C1334F) c1337i3.f4824C.pollFirst();
                if (c1334f3 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                    break;
                } else {
                    String str3 = c1334f3.f4818b;
                    AbstractComponentCallbacksC1369t m146j2 = c1337i3.f4837c.m146j(str3);
                    if (m146j2 == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                        break;
                    } else {
                        m146j2.m3294t(c1334f3.f4819c, c1320a2.f4792b, c1320a2.f4793c);
                        break;
                    }
                }
        }
    }
}
