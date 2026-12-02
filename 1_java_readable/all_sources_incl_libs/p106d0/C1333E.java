package p106d0;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0031a;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p085X1.C0908d;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0931k;
import p088Y1.AbstractC0942v;
import p088Y1.C0939s;
import p105d.C1320a;
import p105d.C1328i;
import p120h.AbstractActivityC1430i;

/* renamed from: d0.E */
/* loaded from: classes.dex */
public final class C1333E extends AbstractC0407d {

    /* renamed from: f */
    public final /* synthetic */ int f4817f;

    public /* synthetic */ C1333E(int i) {
        this.f4817f = i;
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: P */
    public C0031a mo907P(AbstractActivityC1430i abstractActivityC1430i, Object obj) {
        switch (this.f4817f) {
            case 1:
                String[] strArr = (String[]) obj;
                AbstractC1547i.m3505e("input", strArr);
                if (strArr.length == 0) {
                    return new C0031a(26, C0939s.f3125b);
                }
                for (String str : strArr) {
                    if (AbstractC0415l.m966h(abstractActivityC1430i, str) != 0) {
                        return null;
                    }
                }
                int m1938u0 = AbstractC0942v.m1938u0(strArr.length);
                if (m1938u0 < 16) {
                    m1938u0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m1938u0);
                for (String str2 : strArr) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new C0031a(26, linkedHashMap);
            case 2:
                String str3 = (String) obj;
                AbstractC1547i.m3505e("input", str3);
                if (AbstractC0415l.m966h(abstractActivityC1430i, str3) == 0) {
                    return new C0031a(26, Boolean.TRUE);
                }
                return null;
            default:
                return super.mo907P(abstractActivityC1430i, obj);
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: g0 */
    public final Object mo915g0(int i, Intent intent) {
        switch (this.f4817f) {
            case 0:
                return new C1320a(i, intent);
            case 1:
                C0939s c0939s = C0939s.f3125b;
                if (i != -1 || intent == null) {
                    return c0939s;
                }
                String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra == null || stringArrayExtra == null) {
                    return c0939s;
                }
                ArrayList arrayList = new ArrayList(intArrayExtra.length);
                for (int i3 : intArrayExtra) {
                    arrayList.add(Boolean.valueOf(i3 == 0));
                }
                ArrayList m1905a0 = AbstractC0928h.m1905a0(stringArrayExtra);
                Iterator it = m1905a0.iterator();
                Iterator it2 = arrayList.iterator();
                ArrayList arrayList2 = new ArrayList(Math.min(AbstractC0931k.m1935k0(m1905a0), AbstractC0931k.m1935k0(arrayList)));
                while (it.hasNext() && it2.hasNext()) {
                    arrayList2.add(new C0908d(it.next(), it2.next()));
                }
                return AbstractC0942v.m1940w0(arrayList2);
            case 2:
                if (intent == null || i != -1) {
                    return Boolean.FALSE;
                }
                int[] intArrayExtra2 = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                boolean z2 = false;
                if (intArrayExtra2 != null) {
                    int length = intArrayExtra2.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 < length) {
                            if (intArrayExtra2[i4] == 0) {
                                z2 = true;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z2);
            default:
                return new C1320a(i, intent);
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: q */
    public final Intent mo917q(AbstractActivityC1430i abstractActivityC1430i, Object obj) {
        Bundle bundleExtra;
        switch (this.f4817f) {
            case 0:
                C1328i c1328i = (C1328i) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = c1328i.f4808c;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        c1328i = new C1328i(c1328i.f4807b, null, c1328i.f4809d, c1328i.f4810e);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", c1328i);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
            case 1:
                String[] strArr = (String[]) obj;
                AbstractC1547i.m3505e("input", strArr);
                Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
                AbstractC1547i.m3504d("Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)", putExtra);
                return putExtra;
            case 2:
                String str = (String) obj;
                AbstractC1547i.m3505e("input", str);
                Intent putExtra2 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{str});
                AbstractC1547i.m3504d("Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)", putExtra2);
                return putExtra2;
            default:
                Intent intent3 = (Intent) obj;
                AbstractC1547i.m3505e("input", intent3);
                return intent3;
        }
    }
}
