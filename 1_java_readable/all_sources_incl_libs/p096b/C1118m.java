package p096b;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.C1057x;
import androidx.lifecycle.EnumC1047n;
import androidx.lifecycle.EnumC1048o;
import androidx.lifecycle.InterfaceC1053t;
import androidx.lifecycle.InterfaceC1055v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0031a;
import p010C1.AbstractC0087a;
import p012D.AbstractC0141b;
import p040K2.AbstractC0407d;
import p092a.AbstractC0979a;
import p096b.C1118m;
import p105d.C1320a;
import p105d.C1324e;
import p105d.C1325f;
import p105d.C1326g;
import p105d.C1327h;
import p105d.C1328i;
import p105d.InterfaceC1321b;
import p120h.AbstractActivityC1430i;
import p126i2.C1495g;
import p160r2.C1997a;
import p160r2.C2007k;

/* renamed from: b.m */
/* loaded from: classes.dex */
public final class C1118m {

    /* renamed from: a */
    public final LinkedHashMap f3859a = new LinkedHashMap();

    /* renamed from: b */
    public final LinkedHashMap f3860b = new LinkedHashMap();

    /* renamed from: c */
    public final LinkedHashMap f3861c = new LinkedHashMap();

    /* renamed from: d */
    public final ArrayList f3862d = new ArrayList();

    /* renamed from: e */
    public final transient LinkedHashMap f3863e = new LinkedHashMap();

    /* renamed from: f */
    public final LinkedHashMap f3864f = new LinkedHashMap();

    /* renamed from: g */
    public final Bundle f3865g = new Bundle();

    /* renamed from: h */
    public final /* synthetic */ AbstractActivityC1430i f3866h;

    public C1118m(AbstractActivityC1430i abstractActivityC1430i) {
        this.f3866h = abstractActivityC1430i;
    }

    /* renamed from: a */
    public final boolean m2462a(int i, int i3, Intent intent) {
        String str = (String) this.f3859a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        C1324e c1324e = (C1324e) this.f3863e.get(str);
        if ((c1324e != null ? c1324e.f4798a : null) != null) {
            ArrayList arrayList = this.f3862d;
            if (arrayList.contains(str)) {
                c1324e.f4798a.mo1433a(c1324e.f4799b.mo915g0(i3, intent));
                arrayList.remove(str);
                return true;
            }
        }
        this.f3864f.remove(str);
        this.f3865g.putParcelable(str, new C1320a(i3, intent));
        return true;
    }

    /* renamed from: b */
    public final void m2463b(int i, AbstractC0407d abstractC0407d, Object obj) {
        Bundle bundle;
        AbstractActivityC1430i abstractActivityC1430i = this.f3866h;
        C0031a mo907P = abstractC0407d.mo907P(abstractActivityC1430i, obj);
        if (mo907P != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC1117l(i, 0, this, mo907P));
            return;
        }
        Intent mo917q = abstractC0407d.mo917q(abstractActivityC1430i, obj);
        if (mo917q.getExtras() != null) {
            Bundle extras = mo917q.getExtras();
            AbstractC1547i.m3502b(extras);
            if (extras.getClassLoader() == null) {
                mo917q.setExtrasClassLoader(abstractActivityC1430i.getClassLoader());
            }
        }
        if (mo917q.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = mo917q.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            mo917q.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra;
        } else {
            bundle = null;
        }
        if (!"androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(mo917q.getAction())) {
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(mo917q.getAction())) {
                abstractActivityC1430i.startActivityForResult(mo917q, i, bundle);
                return;
            }
            C1328i c1328i = (C1328i) mo917q.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                AbstractC1547i.m3502b(c1328i);
                abstractActivityC1430i.startIntentSenderForResult(c1328i.f4807b, i, c1328i.f4808c, c1328i.f4809d, c1328i.f4810e, 0, bundle);
                return;
            } catch (IntentSender.SendIntentException e) {
                new Handler(Looper.getMainLooper()).post(new RunnableC1117l(i, 1, this, e));
                return;
            }
        }
        String[] stringArrayExtra = mo917q.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        if (stringArrayExtra == null) {
            stringArrayExtra = new String[0];
        }
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < stringArrayExtra.length; i3++) {
            if (TextUtils.isEmpty(stringArrayExtra[i3])) {
                throw new IllegalArgumentException(AbstractC0087a.m243p(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i3], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i3));
            }
        }
        int size = hashSet.size();
        String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
        if (size > 0) {
            if (size == stringArrayExtra.length) {
                return;
            }
            int i4 = 0;
            for (int i5 = 0; i5 < stringArrayExtra.length; i5++) {
                if (!hashSet.contains(Integer.valueOf(i5))) {
                    strArr[i4] = stringArrayExtra[i5];
                    i4++;
                }
            }
        }
        AbstractC0141b.m305b(abstractActivityC1430i, stringArrayExtra, i);
    }

    /* renamed from: c */
    public final C1327h m2464c(String str, AbstractC0407d abstractC0407d, InterfaceC1321b interfaceC1321b) {
        AbstractC1547i.m3505e("key", str);
        m2466e(str);
        this.f3863e.put(str, new C1324e(abstractC0407d, interfaceC1321b));
        LinkedHashMap linkedHashMap = this.f3864f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            interfaceC1321b.mo1433a(obj);
        }
        Bundle bundle = this.f3865g;
        C1320a c1320a = (C1320a) AbstractC0979a.m2061x(bundle, str);
        if (c1320a != null) {
            bundle.remove(str);
            interfaceC1321b.mo1433a(abstractC0407d.mo915g0(c1320a.f4792b, c1320a.f4793c));
        }
        return new C1327h(this, str, abstractC0407d, 1);
    }

    /* renamed from: d */
    public final C1327h m2465d(final String str, InterfaceC1055v interfaceC1055v, final AbstractC0407d abstractC0407d, final InterfaceC1321b interfaceC1321b) {
        AbstractC1547i.m3505e("key", str);
        C1057x mo2203e = interfaceC1055v.mo2203e();
        if (mo2203e.f3674d.compareTo(EnumC1048o.f3661e) >= 0) {
            throw new IllegalStateException(("LifecycleOwner " + interfaceC1055v + " is attempting to register while current state is " + mo2203e.f3674d + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        m2466e(str);
        LinkedHashMap linkedHashMap = this.f3861c;
        C1325f c1325f = (C1325f) linkedHashMap.get(str);
        if (c1325f == null) {
            c1325f = new C1325f(mo2203e);
        }
        InterfaceC1053t interfaceC1053t = new InterfaceC1053t() { // from class: d.d
            @Override // androidx.lifecycle.InterfaceC1053t
            /* renamed from: a */
            public final void mo2195a(InterfaceC1055v interfaceC1055v2, EnumC1047n enumC1047n) {
                C1118m c1118m = C1118m.this;
                AbstractC1547i.m3505e("this$0", c1118m);
                String str2 = str;
                AbstractC1547i.m3505e("$key", str2);
                InterfaceC1321b interfaceC1321b2 = interfaceC1321b;
                AbstractC0407d abstractC0407d2 = abstractC0407d;
                EnumC1047n enumC1047n2 = EnumC1047n.ON_START;
                LinkedHashMap linkedHashMap2 = c1118m.f3863e;
                if (enumC1047n2 != enumC1047n) {
                    if (EnumC1047n.ON_STOP == enumC1047n) {
                        linkedHashMap2.remove(str2);
                        return;
                    } else {
                        if (EnumC1047n.ON_DESTROY == enumC1047n) {
                            c1118m.m2467f(str2);
                            return;
                        }
                        return;
                    }
                }
                linkedHashMap2.put(str2, new C1324e(abstractC0407d2, interfaceC1321b2));
                LinkedHashMap linkedHashMap3 = c1118m.f3864f;
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    interfaceC1321b2.mo1433a(obj);
                }
                Bundle bundle = c1118m.f3865g;
                C1320a c1320a = (C1320a) AbstractC0979a.m2061x(bundle, str2);
                if (c1320a != null) {
                    bundle.remove(str2);
                    interfaceC1321b2.mo1433a(abstractC0407d2.mo915g0(c1320a.f4792b, c1320a.f4793c));
                }
            }
        };
        c1325f.f4800a.m2241a(interfaceC1053t);
        c1325f.f4801b.add(interfaceC1053t);
        linkedHashMap.put(str, c1325f);
        return new C1327h(this, str, abstractC0407d, 0);
    }

    /* renamed from: e */
    public final void m2466e(String str) {
        LinkedHashMap linkedHashMap = this.f3860b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        Iterator it = new C1997a(new C1495g(C1326g.f4802b, new C2007k(1))).iterator();
        while (it.hasNext()) {
            Number number = (Number) it.next();
            int intValue = number.intValue();
            LinkedHashMap linkedHashMap2 = this.f3859a;
            if (!linkedHashMap2.containsKey(Integer.valueOf(intValue))) {
                int intValue2 = number.intValue();
                linkedHashMap2.put(Integer.valueOf(intValue2), str);
                linkedHashMap.put(str, Integer.valueOf(intValue2));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* renamed from: f */
    public final void m2467f(String str) {
        Integer num;
        AbstractC1547i.m3505e("key", str);
        if (!this.f3862d.contains(str) && (num = (Integer) this.f3860b.remove(str)) != null) {
            this.f3859a.remove(num);
        }
        this.f3863e.remove(str);
        LinkedHashMap linkedHashMap = this.f3864f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder m246s = AbstractC0087a.m246s("Dropping pending result for request ", str, ": ");
            m246s.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", m246s.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.f3865g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((C1320a) AbstractC0979a.m2061x(bundle, str)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.f3861c;
        C1325f c1325f = (C1325f) linkedHashMap2.get(str);
        if (c1325f != null) {
            ArrayList arrayList = c1325f.f4801b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c1325f.f4800a.m2246f((InterfaceC1053t) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
