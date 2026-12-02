package p106d0;

import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.C1009J;
import androidx.lifecycle.C1019U;
import androidx.lifecycle.EnumC1048o;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Platform;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1559u;
import p004B.C0040j;
import p010C1.AbstractC0087a;
import p012D.C0148i;
import p012D.C0160u;
import p017E0.RunnableC0181h;
import p019E2.C0197c;
import p026G1.C0247h;
import p051O.InterfaceC0481a;
import p061Q1.C0637H;
import p075U0.C0752e;
import p092a.AbstractC0979a;
import p096b.C1118m;
import p096b.C1131z;
import p096b.InterfaceC1108c;
import p105d.C1327h;
import p109e0.AbstractC1388d;
import p120h.AbstractActivityC1430i;
import p124i0.C1472a;
import p139m0.C1685d;
import p161s.C2022l;
import p164t.AbstractC2059a;

/* renamed from: d0.I */
/* loaded from: classes.dex */
public final class C1337I {

    /* renamed from: A */
    public C1327h f4822A;

    /* renamed from: B */
    public C1327h f4823B;

    /* renamed from: C */
    public ArrayDeque f4824C;

    /* renamed from: D */
    public boolean f4825D;

    /* renamed from: E */
    public boolean f4826E;

    /* renamed from: F */
    public boolean f4827F;

    /* renamed from: G */
    public boolean f4828G;

    /* renamed from: H */
    public boolean f4829H;

    /* renamed from: I */
    public ArrayList f4830I;

    /* renamed from: J */
    public ArrayList f4831J;

    /* renamed from: K */
    public ArrayList f4832K;

    /* renamed from: L */
    public C1340L f4833L;

    /* renamed from: M */
    public final RunnableC0181h f4834M;

    /* renamed from: b */
    public boolean f4836b;

    /* renamed from: d */
    public ArrayList f4838d;

    /* renamed from: e */
    public ArrayList f4839e;

    /* renamed from: g */
    public C1131z f4841g;

    /* renamed from: l */
    public final C0197c f4846l;

    /* renamed from: m */
    public final CopyOnWriteArrayList f4847m;

    /* renamed from: n */
    public final C1375z f4848n;

    /* renamed from: o */
    public final C1375z f4849o;

    /* renamed from: p */
    public final C1375z f4850p;

    /* renamed from: q */
    public final C1375z f4851q;

    /* renamed from: r */
    public final C1330B f4852r;

    /* renamed from: s */
    public int f4853s;

    /* renamed from: t */
    public C1371v f4854t;

    /* renamed from: u */
    public AbstractC0979a f4855u;

    /* renamed from: v */
    public AbstractComponentCallbacksC1369t f4856v;

    /* renamed from: w */
    public AbstractComponentCallbacksC1369t f4857w;

    /* renamed from: x */
    public final C1331C f4858x;

    /* renamed from: y */
    public final C0752e f4859y;

    /* renamed from: z */
    public C1327h f4860z;

    /* renamed from: a */
    public final ArrayList f4835a = new ArrayList();

    /* renamed from: c */
    public final C0040j f4837c = new C0040j(9);

    /* renamed from: f */
    public final LayoutInflaterFactory2C1374y f4840f = new LayoutInflaterFactory2C1374y(this);

    /* renamed from: h */
    public final C0637H f4842h = new C0637H(this);

    /* renamed from: i */
    public final AtomicInteger f4843i = new AtomicInteger();

    /* renamed from: j */
    public final Map f4844j = Collections.synchronizedMap(new HashMap());

    /* renamed from: k */
    public final Map f4845k = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v12, types: [d0.z] */
    /* JADX WARN: Type inference failed for: r0v13, types: [d0.z] */
    /* JADX WARN: Type inference failed for: r0v14, types: [d0.z] */
    /* JADX WARN: Type inference failed for: r0v15, types: [d0.z] */
    public C1337I() {
        Collections.synchronizedMap(new HashMap());
        this.f4846l = new C0197c(this);
        this.f4847m = new CopyOnWriteArrayList();
        final int i = 0;
        this.f4848n = new InterfaceC0481a(this) { // from class: d0.z

            /* renamed from: b */
            public final /* synthetic */ C1337I f5074b;

            {
                this.f5074b = this;
            }

            @Override // p051O.InterfaceC0481a
            /* renamed from: a */
            public final void mo1040a(Object obj) {
                switch (i) {
                    case 0:
                        C1337I c1337i = this.f5074b;
                        if (c1337i.m3177H()) {
                            c1337i.m3202h(false);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        C1337I c1337i2 = this.f5074b;
                        if (c1337i2.m3177H() && num.intValue() == 80) {
                            c1337i2.m3206l(false);
                            break;
                        }
                        break;
                    case 2:
                        C0148i c0148i = (C0148i) obj;
                        C1337I c1337i3 = this.f5074b;
                        if (c1337i3.m3177H()) {
                            c1337i3.m3207m(c0148i.f617a, false);
                            break;
                        }
                        break;
                    default:
                        C0160u c0160u = (C0160u) obj;
                        C1337I c1337i4 = this.f5074b;
                        if (c1337i4.m3177H()) {
                            c1337i4.m3212r(c0160u.f625a, false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i3 = 1;
        this.f4849o = new InterfaceC0481a(this) { // from class: d0.z

            /* renamed from: b */
            public final /* synthetic */ C1337I f5074b;

            {
                this.f5074b = this;
            }

            @Override // p051O.InterfaceC0481a
            /* renamed from: a */
            public final void mo1040a(Object obj) {
                switch (i3) {
                    case 0:
                        C1337I c1337i = this.f5074b;
                        if (c1337i.m3177H()) {
                            c1337i.m3202h(false);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        C1337I c1337i2 = this.f5074b;
                        if (c1337i2.m3177H() && num.intValue() == 80) {
                            c1337i2.m3206l(false);
                            break;
                        }
                        break;
                    case 2:
                        C0148i c0148i = (C0148i) obj;
                        C1337I c1337i3 = this.f5074b;
                        if (c1337i3.m3177H()) {
                            c1337i3.m3207m(c0148i.f617a, false);
                            break;
                        }
                        break;
                    default:
                        C0160u c0160u = (C0160u) obj;
                        C1337I c1337i4 = this.f5074b;
                        if (c1337i4.m3177H()) {
                            c1337i4.m3212r(c0160u.f625a, false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i4 = 2;
        this.f4850p = new InterfaceC0481a(this) { // from class: d0.z

            /* renamed from: b */
            public final /* synthetic */ C1337I f5074b;

            {
                this.f5074b = this;
            }

            @Override // p051O.InterfaceC0481a
            /* renamed from: a */
            public final void mo1040a(Object obj) {
                switch (i4) {
                    case 0:
                        C1337I c1337i = this.f5074b;
                        if (c1337i.m3177H()) {
                            c1337i.m3202h(false);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        C1337I c1337i2 = this.f5074b;
                        if (c1337i2.m3177H() && num.intValue() == 80) {
                            c1337i2.m3206l(false);
                            break;
                        }
                        break;
                    case 2:
                        C0148i c0148i = (C0148i) obj;
                        C1337I c1337i3 = this.f5074b;
                        if (c1337i3.m3177H()) {
                            c1337i3.m3207m(c0148i.f617a, false);
                            break;
                        }
                        break;
                    default:
                        C0160u c0160u = (C0160u) obj;
                        C1337I c1337i4 = this.f5074b;
                        if (c1337i4.m3177H()) {
                            c1337i4.m3212r(c0160u.f625a, false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i5 = 3;
        this.f4851q = new InterfaceC0481a(this) { // from class: d0.z

            /* renamed from: b */
            public final /* synthetic */ C1337I f5074b;

            {
                this.f5074b = this;
            }

            @Override // p051O.InterfaceC0481a
            /* renamed from: a */
            public final void mo1040a(Object obj) {
                switch (i5) {
                    case 0:
                        C1337I c1337i = this.f5074b;
                        if (c1337i.m3177H()) {
                            c1337i.m3202h(false);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        C1337I c1337i2 = this.f5074b;
                        if (c1337i2.m3177H() && num.intValue() == 80) {
                            c1337i2.m3206l(false);
                            break;
                        }
                        break;
                    case 2:
                        C0148i c0148i = (C0148i) obj;
                        C1337I c1337i3 = this.f5074b;
                        if (c1337i3.m3177H()) {
                            c1337i3.m3207m(c0148i.f617a, false);
                            break;
                        }
                        break;
                    default:
                        C0160u c0160u = (C0160u) obj;
                        C1337I c1337i4 = this.f5074b;
                        if (c1337i4.m3177H()) {
                            c1337i4.m3212r(c0160u.f625a, false);
                            break;
                        }
                        break;
                }
            }
        };
        this.f4852r = new C1330B(this);
        this.f4853s = -1;
        this.f4858x = new C1331C(this);
        this.f4859y = new C0752e();
        this.f4824C = new ArrayDeque();
        this.f4834M = new RunnableC0181h(7, this);
    }

    /* renamed from: G */
    public static boolean m3167G(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        abstractComponentCallbacksC1369t.getClass();
        Iterator it = abstractComponentCallbacksC1369t.f5052u.f4837c.m151p().iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t2 = (AbstractComponentCallbacksC1369t) it.next();
            if (abstractComponentCallbacksC1369t2 != null) {
                z2 = m3167G(abstractComponentCallbacksC1369t2);
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: I */
    public static boolean m3168I(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        if (abstractComponentCallbacksC1369t == null) {
            return true;
        }
        return abstractComponentCallbacksC1369t.f5015C && (abstractComponentCallbacksC1369t.f5050s == null || m3168I(abstractComponentCallbacksC1369t.f5053v));
    }

    /* renamed from: J */
    public static boolean m3169J(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        if (abstractComponentCallbacksC1369t == null) {
            return true;
        }
        C1337I c1337i = abstractComponentCallbacksC1369t.f5050s;
        return abstractComponentCallbacksC1369t.equals(c1337i.f4857w) && m3169J(c1337i.f4856v);
    }

    /* renamed from: Y */
    public static void m3170Y(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "show: " + abstractComponentCallbacksC1369t);
        }
        if (abstractComponentCallbacksC1369t.f5057z) {
            abstractComponentCallbacksC1369t.f5057z = false;
            abstractComponentCallbacksC1369t.f5022J = !abstractComponentCallbacksC1369t.f5022J;
        }
    }

    /* renamed from: A */
    public final void m3171A(ArrayList arrayList, ArrayList arrayList2, int i, int i3) {
        ViewGroup viewGroup;
        C0040j c0040j;
        C0040j c0040j2;
        C0040j c0040j3;
        int i4;
        int i5;
        int i6;
        ArrayList arrayList3 = arrayList;
        ArrayList arrayList4 = arrayList2;
        boolean z2 = ((C1350a) arrayList3.get(i)).f4935o;
        ArrayList arrayList5 = this.f4832K;
        if (arrayList5 == null) {
            this.f4832K = new ArrayList();
        } else {
            arrayList5.clear();
        }
        ArrayList arrayList6 = this.f4832K;
        C0040j c0040j4 = this.f4837c;
        arrayList6.addAll(c0040j4.m152q());
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4857w;
        int i7 = i;
        boolean z3 = false;
        while (true) {
            int i8 = 1;
            if (i7 >= i3) {
                C0040j c0040j5 = c0040j4;
                this.f4832K.clear();
                if (!z2 && this.f4853s >= 1) {
                    for (int i9 = i; i9 < i3; i9++) {
                        Iterator it = ((C1350a) arrayList.get(i9)).f4921a.iterator();
                        while (it.hasNext()) {
                            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t2 = ((C1344P) it.next()).f4896b;
                            if (abstractComponentCallbacksC1369t2 == null || abstractComponentCallbacksC1369t2.f5050s == null) {
                                c0040j = c0040j5;
                            } else {
                                c0040j = c0040j5;
                                c0040j.m156v(m3200f(abstractComponentCallbacksC1369t2));
                            }
                            c0040j5 = c0040j;
                        }
                    }
                }
                for (int i10 = i; i10 < i3; i10++) {
                    C1350a c1350a = (C1350a) arrayList.get(i10);
                    if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                        c1350a.m3249c(-1);
                        ArrayList arrayList7 = c1350a.f4921a;
                        boolean z4 = true;
                        for (int size = arrayList7.size() - 1; size >= 0; size--) {
                            C1344P c1344p = (C1344P) arrayList7.get(size);
                            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t3 = c1344p.f4896b;
                            if (abstractComponentCallbacksC1369t3 != null) {
                                if (abstractComponentCallbacksC1369t3.f5021I != null) {
                                    abstractComponentCallbacksC1369t3.m3281f().f5001a = z4;
                                }
                                int i11 = c1350a.f4926f;
                                int i12 = 8194;
                                int i13 = 4097;
                                if (i11 != 4097) {
                                    if (i11 != 8194) {
                                        i12 = 4100;
                                        i13 = 8197;
                                        if (i11 != 8197) {
                                            if (i11 == 4099) {
                                                i12 = 4099;
                                            } else if (i11 != 4100) {
                                                i12 = 0;
                                            }
                                        }
                                    }
                                    i12 = i13;
                                }
                                if (abstractComponentCallbacksC1369t3.f5021I != null || i12 != 0) {
                                    abstractComponentCallbacksC1369t3.m3281f();
                                    abstractComponentCallbacksC1369t3.f5021I.f5006f = i12;
                                }
                                abstractComponentCallbacksC1369t3.m3281f();
                                abstractComponentCallbacksC1369t3.f5021I.getClass();
                            }
                            int i14 = c1344p.f4895a;
                            C1337I c1337i = c1350a.f4936p;
                            switch (i14) {
                                case 1:
                                    abstractComponentCallbacksC1369t3.m3278N(c1344p.f4898d, c1344p.f4899e, c1344p.f4900f, c1344p.f4901g);
                                    z4 = true;
                                    c1337i.m3188U(abstractComponentCallbacksC1369t3, true);
                                    c1337i.m3183P(abstractComponentCallbacksC1369t3);
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + c1344p.f4895a);
                                case 3:
                                    abstractComponentCallbacksC1369t3.m3278N(c1344p.f4898d, c1344p.f4899e, c1344p.f4900f, c1344p.f4901g);
                                    c1337i.m3193a(abstractComponentCallbacksC1369t3);
                                    z4 = true;
                                case 4:
                                    abstractComponentCallbacksC1369t3.m3278N(c1344p.f4898d, c1344p.f4899e, c1344p.f4900f, c1344p.f4901g);
                                    c1337i.getClass();
                                    m3170Y(abstractComponentCallbacksC1369t3);
                                    z4 = true;
                                case 5:
                                    abstractComponentCallbacksC1369t3.m3278N(c1344p.f4898d, c1344p.f4899e, c1344p.f4900f, c1344p.f4901g);
                                    c1337i.m3188U(abstractComponentCallbacksC1369t3, true);
                                    c1337i.m3176F(abstractComponentCallbacksC1369t3);
                                    z4 = true;
                                case 6:
                                    abstractComponentCallbacksC1369t3.m3278N(c1344p.f4898d, c1344p.f4899e, c1344p.f4900f, c1344p.f4901g);
                                    c1337i.m3197c(abstractComponentCallbacksC1369t3);
                                    z4 = true;
                                case Platform.AIX /* 7 */:
                                    abstractComponentCallbacksC1369t3.m3278N(c1344p.f4898d, c1344p.f4899e, c1344p.f4900f, c1344p.f4901g);
                                    c1337i.m3188U(abstractComponentCallbacksC1369t3, true);
                                    c1337i.m3201g(abstractComponentCallbacksC1369t3);
                                    z4 = true;
                                case Platform.ANDROID /* 8 */:
                                    c1337i.m3190W(null);
                                    z4 = true;
                                case Platform.GNU /* 9 */:
                                    c1337i.m3190W(abstractComponentCallbacksC1369t3);
                                    z4 = true;
                                case 10:
                                    c1337i.m3189V(abstractComponentCallbacksC1369t3, c1344p.f4902h);
                                    z4 = true;
                            }
                        }
                    } else {
                        c1350a.m3249c(1);
                        ArrayList arrayList8 = c1350a.f4921a;
                        int size2 = arrayList8.size();
                        for (int i15 = 0; i15 < size2; i15++) {
                            C1344P c1344p2 = (C1344P) arrayList8.get(i15);
                            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t4 = c1344p2.f4896b;
                            if (abstractComponentCallbacksC1369t4 != null) {
                                if (abstractComponentCallbacksC1369t4.f5021I != null) {
                                    abstractComponentCallbacksC1369t4.m3281f().f5001a = false;
                                }
                                int i16 = c1350a.f4926f;
                                if (abstractComponentCallbacksC1369t4.f5021I != null || i16 != 0) {
                                    abstractComponentCallbacksC1369t4.m3281f();
                                    abstractComponentCallbacksC1369t4.f5021I.f5006f = i16;
                                }
                                abstractComponentCallbacksC1369t4.m3281f();
                                abstractComponentCallbacksC1369t4.f5021I.getClass();
                            }
                            int i17 = c1344p2.f4895a;
                            C1337I c1337i2 = c1350a.f4936p;
                            switch (i17) {
                                case 1:
                                    abstractComponentCallbacksC1369t4.m3278N(c1344p2.f4898d, c1344p2.f4899e, c1344p2.f4900f, c1344p2.f4901g);
                                    c1337i2.m3188U(abstractComponentCallbacksC1369t4, false);
                                    c1337i2.m3193a(abstractComponentCallbacksC1369t4);
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + c1344p2.f4895a);
                                case 3:
                                    abstractComponentCallbacksC1369t4.m3278N(c1344p2.f4898d, c1344p2.f4899e, c1344p2.f4900f, c1344p2.f4901g);
                                    c1337i2.m3183P(abstractComponentCallbacksC1369t4);
                                case 4:
                                    abstractComponentCallbacksC1369t4.m3278N(c1344p2.f4898d, c1344p2.f4899e, c1344p2.f4900f, c1344p2.f4901g);
                                    c1337i2.m3176F(abstractComponentCallbacksC1369t4);
                                case 5:
                                    abstractComponentCallbacksC1369t4.m3278N(c1344p2.f4898d, c1344p2.f4899e, c1344p2.f4900f, c1344p2.f4901g);
                                    c1337i2.m3188U(abstractComponentCallbacksC1369t4, false);
                                    m3170Y(abstractComponentCallbacksC1369t4);
                                case 6:
                                    abstractComponentCallbacksC1369t4.m3278N(c1344p2.f4898d, c1344p2.f4899e, c1344p2.f4900f, c1344p2.f4901g);
                                    c1337i2.m3201g(abstractComponentCallbacksC1369t4);
                                case Platform.AIX /* 7 */:
                                    abstractComponentCallbacksC1369t4.m3278N(c1344p2.f4898d, c1344p2.f4899e, c1344p2.f4900f, c1344p2.f4901g);
                                    c1337i2.m3188U(abstractComponentCallbacksC1369t4, false);
                                    c1337i2.m3197c(abstractComponentCallbacksC1369t4);
                                case Platform.ANDROID /* 8 */:
                                    c1337i2.m3190W(abstractComponentCallbacksC1369t4);
                                case Platform.GNU /* 9 */:
                                    c1337i2.m3190W(null);
                                case 10:
                                    c1337i2.m3189V(abstractComponentCallbacksC1369t4, c1344p2.f4903i);
                            }
                        }
                    }
                }
                boolean booleanValue = ((Boolean) arrayList2.get(i3 - 1)).booleanValue();
                for (int i18 = i; i18 < i3; i18++) {
                    C1350a c1350a2 = (C1350a) arrayList.get(i18);
                    if (booleanValue) {
                        for (int size3 = c1350a2.f4921a.size() - 1; size3 >= 0; size3--) {
                            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t5 = ((C1344P) c1350a2.f4921a.get(size3)).f4896b;
                            if (abstractComponentCallbacksC1369t5 != null) {
                                m3200f(abstractComponentCallbacksC1369t5).m3234k();
                            }
                        }
                    } else {
                        Iterator it2 = c1350a2.f4921a.iterator();
                        while (it2.hasNext()) {
                            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t6 = ((C1344P) it2.next()).f4896b;
                            if (abstractComponentCallbacksC1369t6 != null) {
                                m3200f(abstractComponentCallbacksC1369t6).m3234k();
                            }
                        }
                    }
                }
                m3178K(this.f4853s, true);
                HashSet hashSet = new HashSet();
                for (int i19 = i; i19 < i3; i19++) {
                    Iterator it3 = ((C1350a) arrayList.get(i19)).f4921a.iterator();
                    while (it3.hasNext()) {
                        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t7 = ((C1344P) it3.next()).f4896b;
                        if (abstractComponentCallbacksC1369t7 != null && (viewGroup = abstractComponentCallbacksC1369t7.f5017E) != null) {
                            hashSet.add(C1357h.m3257f(viewGroup, m3175E()));
                        }
                    }
                }
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    C1357h c1357h = (C1357h) it4.next();
                    c1357h.f4970d = booleanValue;
                    synchronized (c1357h.f4968b) {
                        try {
                            c1357h.m3263g();
                            c1357h.f4971e = false;
                            int size4 = c1357h.f4968b.size() - 1;
                            while (true) {
                                if (size4 >= 0) {
                                    C1348U c1348u = (C1348U) c1357h.f4968b.get(size4);
                                    int m230c = AbstractC0087a.m230c(c1348u.f4915c.f5018F);
                                    if (c1348u.f4913a != 2 || m230c == 2) {
                                        size4--;
                                    } else {
                                        C1367r c1367r = c1348u.f4915c.f5021I;
                                        c1357h.f4971e = false;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    c1357h.m3260c();
                }
                for (int i20 = i; i20 < i3; i20++) {
                    C1350a c1350a3 = (C1350a) arrayList.get(i20);
                    if (((Boolean) arrayList2.get(i20)).booleanValue() && c1350a3.f4938r >= 0) {
                        c1350a3.f4938r = -1;
                    }
                    c1350a3.getClass();
                }
                return;
            }
            C1350a c1350a4 = (C1350a) arrayList3.get(i7);
            if (((Boolean) arrayList4.get(i7)).booleanValue()) {
                c0040j2 = c0040j4;
                int i21 = 1;
                ArrayList arrayList9 = this.f4832K;
                ArrayList arrayList10 = c1350a4.f4921a;
                int size5 = arrayList10.size() - 1;
                while (size5 >= 0) {
                    C1344P c1344p3 = (C1344P) arrayList10.get(size5);
                    int i22 = c1344p3.f4895a;
                    if (i22 != i21) {
                        if (i22 != 3) {
                            switch (i22) {
                                case Platform.ANDROID /* 8 */:
                                    abstractComponentCallbacksC1369t = null;
                                    break;
                                case Platform.GNU /* 9 */:
                                    abstractComponentCallbacksC1369t = c1344p3.f4896b;
                                    break;
                                case 10:
                                    c1344p3.f4903i = c1344p3.f4902h;
                                    break;
                            }
                            size5--;
                            i21 = 1;
                        }
                        arrayList9.add(c1344p3.f4896b);
                        size5--;
                        i21 = 1;
                    }
                    arrayList9.remove(c1344p3.f4896b);
                    size5--;
                    i21 = 1;
                }
            } else {
                ArrayList arrayList11 = this.f4832K;
                int i23 = 0;
                while (true) {
                    ArrayList arrayList12 = c1350a4.f4921a;
                    if (i23 < arrayList12.size()) {
                        C1344P c1344p4 = (C1344P) arrayList12.get(i23);
                        int i24 = c1344p4.f4895a;
                        if (i24 != i8) {
                            if (i24 != 2) {
                                if (i24 == 3 || i24 == 6) {
                                    arrayList11.remove(c1344p4.f4896b);
                                    AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t8 = c1344p4.f4896b;
                                    if (abstractComponentCallbacksC1369t8 == abstractComponentCallbacksC1369t) {
                                        arrayList12.add(i23, new C1344P(9, abstractComponentCallbacksC1369t8));
                                        i23++;
                                        c0040j3 = c0040j4;
                                        i4 = 1;
                                        abstractComponentCallbacksC1369t = null;
                                    }
                                } else if (i24 == 7) {
                                    c0040j3 = c0040j4;
                                    i4 = 1;
                                } else if (i24 == 8) {
                                    arrayList12.add(i23, new C1344P(9, abstractComponentCallbacksC1369t, 0));
                                    c1344p4.f4897c = true;
                                    i23++;
                                    abstractComponentCallbacksC1369t = c1344p4.f4896b;
                                }
                                c0040j3 = c0040j4;
                                i4 = 1;
                            } else {
                                AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t9 = c1344p4.f4896b;
                                int i25 = abstractComponentCallbacksC1369t9.f5055x;
                                int size6 = arrayList11.size() - 1;
                                boolean z5 = false;
                                while (size6 >= 0) {
                                    C0040j c0040j6 = c0040j4;
                                    AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t10 = (AbstractComponentCallbacksC1369t) arrayList11.get(size6);
                                    if (abstractComponentCallbacksC1369t10.f5055x != i25) {
                                        i5 = i25;
                                    } else if (abstractComponentCallbacksC1369t10 == abstractComponentCallbacksC1369t9) {
                                        i5 = i25;
                                        z5 = true;
                                    } else {
                                        if (abstractComponentCallbacksC1369t10 == abstractComponentCallbacksC1369t) {
                                            i5 = i25;
                                            arrayList12.add(i23, new C1344P(9, abstractComponentCallbacksC1369t10, 0));
                                            i23++;
                                            i6 = 0;
                                            abstractComponentCallbacksC1369t = null;
                                        } else {
                                            i5 = i25;
                                            i6 = 0;
                                        }
                                        C1344P c1344p5 = new C1344P(3, abstractComponentCallbacksC1369t10, i6);
                                        c1344p5.f4898d = c1344p4.f4898d;
                                        c1344p5.f4900f = c1344p4.f4900f;
                                        c1344p5.f4899e = c1344p4.f4899e;
                                        c1344p5.f4901g = c1344p4.f4901g;
                                        arrayList12.add(i23, c1344p5);
                                        arrayList11.remove(abstractComponentCallbacksC1369t10);
                                        i23++;
                                        abstractComponentCallbacksC1369t = abstractComponentCallbacksC1369t;
                                    }
                                    size6--;
                                    i25 = i5;
                                    c0040j4 = c0040j6;
                                }
                                c0040j3 = c0040j4;
                                i4 = 1;
                                if (z5) {
                                    arrayList12.remove(i23);
                                    i23--;
                                } else {
                                    c1344p4.f4895a = 1;
                                    c1344p4.f4897c = true;
                                    arrayList11.add(abstractComponentCallbacksC1369t9);
                                }
                            }
                            i23 += i4;
                            i8 = i4;
                            c0040j4 = c0040j3;
                        } else {
                            c0040j3 = c0040j4;
                            i4 = i8;
                        }
                        arrayList11.add(c1344p4.f4896b);
                        i23 += i4;
                        i8 = i4;
                        c0040j4 = c0040j3;
                    } else {
                        c0040j2 = c0040j4;
                    }
                }
            }
            z3 = z3 || c1350a4.f4927g;
            i7++;
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
            c0040j4 = c0040j2;
        }
    }

    /* renamed from: B */
    public final AbstractComponentCallbacksC1369t m3172B(int i) {
        C0040j c0040j = this.f4837c;
        ArrayList arrayList = (ArrayList) c0040j.f119d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = (AbstractComponentCallbacksC1369t) arrayList.get(size);
            if (abstractComponentCallbacksC1369t != null && abstractComponentCallbacksC1369t.f5054w == i) {
                return abstractComponentCallbacksC1369t;
            }
        }
        for (C1343O c1343o : ((HashMap) c0040j.f117b).values()) {
            if (c1343o != null) {
                AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t2 = c1343o.f4892c;
                if (abstractComponentCallbacksC1369t2.f5054w == i) {
                    return abstractComponentCallbacksC1369t2;
                }
            }
        }
        return null;
    }

    /* renamed from: C */
    public final ViewGroup m3173C(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        ViewGroup viewGroup = abstractComponentCallbacksC1369t.f5017E;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (abstractComponentCallbacksC1369t.f5055x > 0 && this.f4855u.mo2064I()) {
            View mo2063H = this.f4855u.mo2063H(abstractComponentCallbacksC1369t.f5055x);
            if (mo2063H instanceof ViewGroup) {
                return (ViewGroup) mo2063H;
            }
        }
        return null;
    }

    /* renamed from: D */
    public final C1331C m3174D() {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4856v;
        return abstractComponentCallbacksC1369t != null ? abstractComponentCallbacksC1369t.f5050s.m3174D() : this.f4858x;
    }

    /* renamed from: E */
    public final C0752e m3175E() {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4856v;
        return abstractComponentCallbacksC1369t != null ? abstractComponentCallbacksC1369t.f5050s.m3175E() : this.f4859y;
    }

    /* renamed from: F */
    public final void m3176F(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "hide: " + abstractComponentCallbacksC1369t);
        }
        if (abstractComponentCallbacksC1369t.f5057z) {
            return;
        }
        abstractComponentCallbacksC1369t.f5057z = true;
        abstractComponentCallbacksC1369t.f5022J = true ^ abstractComponentCallbacksC1369t.f5022J;
        m3191X(abstractComponentCallbacksC1369t);
    }

    /* renamed from: H */
    public final boolean m3177H() {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4856v;
        if (abstractComponentCallbacksC1369t == null) {
            return true;
        }
        return abstractComponentCallbacksC1369t.m3291p() && this.f4856v.m3286k().m3177H();
    }

    /* renamed from: K */
    public final void m3178K(int i, boolean z2) {
        HashMap hashMap;
        C1371v c1371v;
        if (this.f4854t == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z2 || i != this.f4853s) {
            this.f4853s = i;
            C0040j c0040j = this.f4837c;
            Iterator it = ((ArrayList) c0040j.f119d).iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                hashMap = (HashMap) c0040j.f117b;
                if (!hasNext) {
                    break;
                }
                C1343O c1343o = (C1343O) hashMap.get(((AbstractComponentCallbacksC1369t) it.next()).f5037f);
                if (c1343o != null) {
                    c1343o.m3234k();
                }
            }
            for (C1343O c1343o2 : hashMap.values()) {
                if (c1343o2 != null) {
                    c1343o2.m3234k();
                    AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1343o2.f4892c;
                    if (abstractComponentCallbacksC1369t.f5044m && !abstractComponentCallbacksC1369t.m3293r()) {
                        c0040j.m157w(c1343o2);
                    }
                }
            }
            m3192Z();
            if (this.f4825D && (c1371v = this.f4854t) != null && this.f4853s == 7) {
                c1371v.f5064k.invalidateOptionsMenu();
                this.f4825D = false;
            }
        }
    }

    /* renamed from: L */
    public final void m3179L() {
        if (this.f4854t == null) {
            return;
        }
        this.f4826E = false;
        this.f4827F = false;
        this.f4833L.f4876g = false;
        for (AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t : this.f4837c.m152q()) {
            if (abstractComponentCallbacksC1369t != null) {
                abstractComponentCallbacksC1369t.f5052u.m3179L();
            }
        }
    }

    /* renamed from: M */
    public final boolean m3180M() {
        return m3181N(-1, 0);
    }

    /* renamed from: N */
    public final boolean m3181N(int i, int i3) {
        m3219y(false);
        m3218x(true);
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4857w;
        if (abstractComponentCallbacksC1369t != null && i < 0 && abstractComponentCallbacksC1369t.m3283h().m3180M()) {
            return true;
        }
        boolean m3182O = m3182O(this.f4830I, this.f4831J, i, i3);
        if (m3182O) {
            this.f4836b = true;
            try {
                m3184Q(this.f4830I, this.f4831J);
            } finally {
                m3198d();
            }
        }
        m3196b0();
        m3215u();
        ((HashMap) this.f4837c.f117b).values().removeAll(Collections.singleton(null));
        return m3182O;
    }

    /* renamed from: O */
    public final boolean m3182O(ArrayList arrayList, ArrayList arrayList2, int i, int i3) {
        boolean z2 = (i3 & 1) != 0;
        ArrayList arrayList3 = this.f4838d;
        int i4 = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i < 0) {
                i4 = z2 ? 0 : this.f4838d.size() - 1;
            } else {
                int size = this.f4838d.size() - 1;
                while (size >= 0) {
                    C1350a c1350a = (C1350a) this.f4838d.get(size);
                    if (i >= 0 && i == c1350a.f4938r) {
                        break;
                    }
                    size--;
                }
                if (size >= 0) {
                    if (z2) {
                        while (size > 0) {
                            C1350a c1350a2 = (C1350a) this.f4838d.get(size - 1);
                            if (i < 0 || i != c1350a2.f4938r) {
                                break;
                            }
                            size--;
                        }
                    } else if (size != this.f4838d.size() - 1) {
                        size++;
                    }
                }
                i4 = size;
            }
        }
        if (i4 < 0) {
            return false;
        }
        for (int size2 = this.f4838d.size() - 1; size2 >= i4; size2--) {
            arrayList.add((C1350a) this.f4838d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* renamed from: P */
    public final void m3183P(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "remove: " + abstractComponentCallbacksC1369t + " nesting=" + abstractComponentCallbacksC1369t.f5049r);
        }
        boolean m3293r = abstractComponentCallbacksC1369t.m3293r();
        if (abstractComponentCallbacksC1369t.f5013A && m3293r) {
            return;
        }
        C0040j c0040j = this.f4837c;
        synchronized (((ArrayList) c0040j.f119d)) {
            ((ArrayList) c0040j.f119d).remove(abstractComponentCallbacksC1369t);
        }
        abstractComponentCallbacksC1369t.f5043l = false;
        if (m3167G(abstractComponentCallbacksC1369t)) {
            this.f4825D = true;
        }
        abstractComponentCallbacksC1369t.f5044m = true;
        m3191X(abstractComponentCallbacksC1369t);
    }

    /* renamed from: Q */
    public final void m3184Q(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i = 0;
        int i3 = 0;
        while (i < size) {
            if (!((C1350a) arrayList.get(i)).f4935o) {
                if (i3 != i) {
                    m3171A(arrayList, arrayList2, i3, i);
                }
                i3 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i3 < size && ((Boolean) arrayList2.get(i3)).booleanValue() && !((C1350a) arrayList.get(i3)).f4935o) {
                        i3++;
                    }
                }
                m3171A(arrayList, arrayList2, i, i3);
                i = i3 - 1;
            }
            i++;
        }
        if (i3 != size) {
            m3171A(arrayList, arrayList2, i3, size);
        }
    }

    /* renamed from: R */
    public final void m3185R(Parcelable parcelable) {
        int i;
        C0197c c0197c;
        int i3;
        C1343O c1343o;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f4854t.f5061h.getClassLoader());
                this.f4845k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f4854t.f5061h.getClassLoader());
                arrayList.add((C1342N) bundle.getParcelable("state"));
            }
        }
        C0040j c0040j = this.f4837c;
        HashMap hashMap = (HashMap) c0040j.f118c;
        hashMap.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1342N c1342n = (C1342N) it.next();
            hashMap.put(c1342n.f4878c, c1342n);
        }
        C1338J c1338j = (C1338J) bundle3.getParcelable("state");
        if (c1338j == null) {
            return;
        }
        HashMap hashMap2 = (HashMap) c0040j.f117b;
        hashMap2.clear();
        Iterator it2 = c1338j.f4861b.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            i = 2;
            c0197c = this.f4846l;
            if (!hasNext) {
                break;
            }
            C1342N c1342n2 = (C1342N) ((HashMap) c0040j.f118c).remove((String) it2.next());
            if (c1342n2 != null) {
                AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = (AbstractComponentCallbacksC1369t) this.f4833L.f4871b.get(c1342n2.f4878c);
                if (abstractComponentCallbacksC1369t != null) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + abstractComponentCallbacksC1369t);
                    }
                    c1343o = new C1343O(c0197c, c0040j, abstractComponentCallbacksC1369t, c1342n2);
                } else {
                    c1343o = new C1343O(this.f4846l, this.f4837c, this.f4854t.f5061h.getClassLoader(), m3174D(), c1342n2);
                }
                AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t2 = c1343o.f4892c;
                abstractComponentCallbacksC1369t2.f5050s = this;
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + abstractComponentCallbacksC1369t2.f5037f + "): " + abstractComponentCallbacksC1369t2);
                }
                c1343o.m3236m(this.f4854t.f5061h.getClassLoader());
                c0040j.m156v(c1343o);
                c1343o.f4894e = this.f4853s;
            }
        }
        C1340L c1340l = this.f4833L;
        c1340l.getClass();
        Iterator it3 = new ArrayList(c1340l.f4871b.values()).iterator();
        while (it3.hasNext()) {
            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t3 = (AbstractComponentCallbacksC1369t) it3.next();
            if (hashMap2.get(abstractComponentCallbacksC1369t3.f5037f) == null) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + abstractComponentCallbacksC1369t3 + " that was not found in the set of active Fragments " + c1338j.f4861b);
                }
                this.f4833L.m3223g(abstractComponentCallbacksC1369t3);
                abstractComponentCallbacksC1369t3.f5050s = this;
                C1343O c1343o2 = new C1343O(c0197c, c0040j, abstractComponentCallbacksC1369t3);
                c1343o2.f4894e = 1;
                c1343o2.m3234k();
                abstractComponentCallbacksC1369t3.f5044m = true;
                c1343o2.m3234k();
            }
        }
        ArrayList<String> arrayList2 = c1338j.f4862c;
        ((ArrayList) c0040j.f119d).clear();
        if (arrayList2 != null) {
            for (String str3 : arrayList2) {
                AbstractComponentCallbacksC1369t m145i = c0040j.m145i(str3);
                if (m145i == null) {
                    throw new IllegalStateException(AbstractC0087a.m241n("No instantiated fragment for (", str3, ")"));
                }
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + m145i);
                }
                c0040j.m137a(m145i);
            }
        }
        if (c1338j.f4863d != null) {
            this.f4838d = new ArrayList(c1338j.f4863d.length);
            int i4 = 0;
            while (true) {
                C1351b[] c1351bArr = c1338j.f4863d;
                if (i4 >= c1351bArr.length) {
                    break;
                }
                C1351b c1351b = c1351bArr[i4];
                c1351b.getClass();
                C1350a c1350a = new C1350a(this);
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    int[] iArr = c1351b.f4939b;
                    if (i5 >= iArr.length) {
                        break;
                    }
                    C1344P c1344p = new C1344P();
                    int i7 = i5 + 1;
                    c1344p.f4895a = iArr[i5];
                    if (Log.isLoggable("FragmentManager", i)) {
                        Log.v("FragmentManager", "Instantiate " + c1350a + " op #" + i6 + " base fragment #" + iArr[i7]);
                    }
                    c1344p.f4902h = EnumC1048o.values()[c1351b.f4941d[i6]];
                    c1344p.f4903i = EnumC1048o.values()[c1351b.f4942e[i6]];
                    int i8 = i5 + 2;
                    c1344p.f4897c = iArr[i7] != 0;
                    int i9 = iArr[i8];
                    c1344p.f4898d = i9;
                    int i10 = iArr[i5 + 3];
                    c1344p.f4899e = i10;
                    int i11 = i5 + 5;
                    int i12 = iArr[i5 + 4];
                    c1344p.f4900f = i12;
                    i5 += 6;
                    int i13 = iArr[i11];
                    c1344p.f4901g = i13;
                    c1350a.f4922b = i9;
                    c1350a.f4923c = i10;
                    c1350a.f4924d = i12;
                    c1350a.f4925e = i13;
                    c1350a.m3248b(c1344p);
                    i6++;
                    i = 2;
                }
                c1350a.f4926f = c1351b.f4943f;
                c1350a.f4928h = c1351b.f4944g;
                c1350a.f4927g = true;
                c1350a.f4929i = c1351b.f4946i;
                c1350a.f4930j = c1351b.f4947j;
                c1350a.f4931k = c1351b.f4948k;
                c1350a.f4932l = c1351b.f4949l;
                c1350a.f4933m = c1351b.f4950m;
                c1350a.f4934n = c1351b.f4951n;
                c1350a.f4935o = c1351b.f4952o;
                c1350a.f4938r = c1351b.f4945h;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList3 = c1351b.f4940c;
                    if (i14 >= arrayList3.size()) {
                        break;
                    }
                    String str4 = (String) arrayList3.get(i14);
                    if (str4 != null) {
                        ((C1344P) c1350a.f4921a.get(i14)).f4896b = c0040j.m145i(str4);
                    }
                    i14++;
                }
                c1350a.m3249c(1);
                if (Log.isLoggable("FragmentManager", 2)) {
                    StringBuilder m245r = AbstractC0087a.m245r(i4, "restoreAllState: back stack #", " (index ");
                    m245r.append(c1350a.f4938r);
                    m245r.append("): ");
                    m245r.append(c1350a);
                    Log.v("FragmentManager", m245r.toString());
                    PrintWriter printWriter = new PrintWriter(new C1346S());
                    c1350a.m3252f("  ", printWriter, false);
                    printWriter.close();
                }
                this.f4838d.add(c1350a);
                i4++;
                i = 2;
            }
            i3 = 0;
        } else {
            i3 = 0;
            this.f4838d = null;
        }
        this.f4843i.set(c1338j.f4864e);
        String str5 = c1338j.f4865f;
        if (str5 != null) {
            AbstractComponentCallbacksC1369t m145i2 = c0040j.m145i(str5);
            this.f4857w = m145i2;
            m3211q(m145i2);
        }
        ArrayList arrayList4 = c1338j.f4866g;
        if (arrayList4 != null) {
            for (int i15 = i3; i15 < arrayList4.size(); i15++) {
                this.f4844j.put((String) arrayList4.get(i15), (C1352c) c1338j.f4867h.get(i15));
            }
        }
        this.f4824C = new ArrayDeque(c1338j.f4868i);
    }

    /* renamed from: S */
    public final Bundle m3186S() {
        int i;
        ArrayList arrayList;
        C1351b[] c1351bArr;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = m3199e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C1357h c1357h = (C1357h) it.next();
            if (c1357h.f4971e) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                c1357h.f4971e = false;
                c1357h.m3260c();
            }
        }
        Iterator it2 = m3199e().iterator();
        while (it2.hasNext()) {
            ((C1357h) it2.next()).m3262e();
        }
        m3219y(true);
        this.f4826E = true;
        this.f4833L.f4876g = true;
        C0040j c0040j = this.f4837c;
        c0040j.getClass();
        HashMap hashMap = (HashMap) c0040j.f117b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it3 = hashMap.values().iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            C1343O c1343o = (C1343O) it3.next();
            if (c1343o != null) {
                AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1343o.f4892c;
                C1342N c1342n = new C1342N(abstractComponentCallbacksC1369t);
                if (abstractComponentCallbacksC1369t.f5033b <= -1 || c1342n.f4889n != null) {
                    c1342n.f4889n = abstractComponentCallbacksC1369t.f5034c;
                } else {
                    Bundle bundle2 = new Bundle();
                    abstractComponentCallbacksC1369t.mo2605D(bundle2);
                    abstractComponentCallbacksC1369t.f5029Q.m3788c(bundle2);
                    bundle2.putParcelable("android:support:fragments", abstractComponentCallbacksC1369t.f5052u.m3186S());
                    c1343o.f4890a.m484q(false);
                    Bundle bundle3 = bundle2.isEmpty() ? null : bundle2;
                    if (abstractComponentCallbacksC1369t.f5018F != null) {
                        c1343o.m3238o();
                    }
                    if (abstractComponentCallbacksC1369t.f5035d != null) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putSparseParcelableArray("android:view_state", abstractComponentCallbacksC1369t.f5035d);
                    }
                    if (abstractComponentCallbacksC1369t.f5036e != null) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putBundle("android:view_registry_state", abstractComponentCallbacksC1369t.f5036e);
                    }
                    if (!abstractComponentCallbacksC1369t.f5020H) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putBoolean("android:user_visible_hint", abstractComponentCallbacksC1369t.f5020H);
                    }
                    c1342n.f4889n = bundle3;
                    if (abstractComponentCallbacksC1369t.f5040i != null) {
                        if (bundle3 == null) {
                            c1342n.f4889n = new Bundle();
                        }
                        c1342n.f4889n.putString("android:target_state", abstractComponentCallbacksC1369t.f5040i);
                        int i3 = abstractComponentCallbacksC1369t.f5041j;
                        if (i3 != 0) {
                            c1342n.f4889n.putInt("android:target_req_state", i3);
                        }
                    }
                }
                AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t2 = c1343o.f4892c;
                arrayList2.add(abstractComponentCallbacksC1369t2.f5037f);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Saved state of " + abstractComponentCallbacksC1369t2 + ": " + abstractComponentCallbacksC1369t2.f5034c);
                }
            }
        }
        C0040j c0040j2 = this.f4837c;
        c0040j2.getClass();
        ArrayList arrayList3 = new ArrayList(((HashMap) c0040j2.f118c).values());
        if (!arrayList3.isEmpty()) {
            C0040j c0040j3 = this.f4837c;
            synchronized (((ArrayList) c0040j3.f119d)) {
                try {
                    if (((ArrayList) c0040j3.f119d).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) c0040j3.f119d).size());
                        Iterator it4 = ((ArrayList) c0040j3.f119d).iterator();
                        while (it4.hasNext()) {
                            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t3 = (AbstractComponentCallbacksC1369t) it4.next();
                            arrayList.add(abstractComponentCallbacksC1369t3.f5037f);
                            if (Log.isLoggable("FragmentManager", 2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + abstractComponentCallbacksC1369t3.f5037f + "): " + abstractComponentCallbacksC1369t3);
                            }
                        }
                    }
                } finally {
                }
            }
            ArrayList arrayList4 = this.f4838d;
            if (arrayList4 == null || (size = arrayList4.size()) <= 0) {
                c1351bArr = null;
            } else {
                c1351bArr = new C1351b[size];
                for (i = 0; i < size; i++) {
                    c1351bArr[i] = new C1351b((C1350a) this.f4838d.get(i));
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder m245r = AbstractC0087a.m245r(i, "saveAllState: adding back stack #", ": ");
                        m245r.append(this.f4838d.get(i));
                        Log.v("FragmentManager", m245r.toString());
                    }
                }
            }
            C1338J c1338j = new C1338J();
            c1338j.f4865f = null;
            ArrayList arrayList5 = new ArrayList();
            c1338j.f4866g = arrayList5;
            ArrayList arrayList6 = new ArrayList();
            c1338j.f4867h = arrayList6;
            c1338j.f4861b = arrayList2;
            c1338j.f4862c = arrayList;
            c1338j.f4863d = c1351bArr;
            c1338j.f4864e = this.f4843i.get();
            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t4 = this.f4857w;
            if (abstractComponentCallbacksC1369t4 != null) {
                c1338j.f4865f = abstractComponentCallbacksC1369t4.f5037f;
            }
            arrayList5.addAll(this.f4844j.keySet());
            arrayList6.addAll(this.f4844j.values());
            c1338j.f4868i = new ArrayList(this.f4824C);
            bundle.putParcelable("state", c1338j);
            for (String str : this.f4845k.keySet()) {
                bundle.putBundle(AbstractC2059a.m4321e("result_", str), (Bundle) this.f4845k.get(str));
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                C1342N c1342n2 = (C1342N) it5.next();
                Bundle bundle4 = new Bundle();
                bundle4.putParcelable("state", c1342n2);
                bundle.putBundle("fragment_" + c1342n2.f4878c, bundle4);
            }
        } else if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
        }
        return bundle;
    }

    /* renamed from: T */
    public final void m3187T() {
        synchronized (this.f4835a) {
            try {
                if (this.f4835a.size() == 1) {
                    this.f4854t.f5062i.removeCallbacks(this.f4834M);
                    this.f4854t.f5062i.post(this.f4834M);
                    m3196b0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: U */
    public final void m3188U(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t, boolean z2) {
        ViewGroup m3173C = m3173C(abstractComponentCallbacksC1369t);
        if (m3173C == null || !(m3173C instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) m3173C).setDrawDisappearingViewsLast(!z2);
    }

    /* renamed from: V */
    public final void m3189V(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t, EnumC1048o enumC1048o) {
        if (abstractComponentCallbacksC1369t.equals(this.f4837c.m145i(abstractComponentCallbacksC1369t.f5037f)) && (abstractComponentCallbacksC1369t.f5051t == null || abstractComponentCallbacksC1369t.f5050s == this)) {
            abstractComponentCallbacksC1369t.f5025M = enumC1048o;
            return;
        }
        throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC1369t + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: W */
    public final void m3190W(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        if (abstractComponentCallbacksC1369t != null) {
            if (!abstractComponentCallbacksC1369t.equals(this.f4837c.m145i(abstractComponentCallbacksC1369t.f5037f)) || (abstractComponentCallbacksC1369t.f5051t != null && abstractComponentCallbacksC1369t.f5050s != this)) {
                throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC1369t + " is not an active fragment of FragmentManager " + this);
            }
        }
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t2 = this.f4857w;
        this.f4857w = abstractComponentCallbacksC1369t;
        m3211q(abstractComponentCallbacksC1369t2);
        m3211q(this.f4857w);
    }

    /* renamed from: X */
    public final void m3191X(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        ViewGroup m3173C = m3173C(abstractComponentCallbacksC1369t);
        if (m3173C != null) {
            C1367r c1367r = abstractComponentCallbacksC1369t.f5021I;
            if ((c1367r == null ? 0 : c1367r.f5005e) + (c1367r == null ? 0 : c1367r.f5004d) + (c1367r == null ? 0 : c1367r.f5003c) + (c1367r == null ? 0 : c1367r.f5002b) > 0) {
                if (m3173C.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    m3173C.setTag(R.id.visible_removing_fragment_view_tag, abstractComponentCallbacksC1369t);
                }
                AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t2 = (AbstractComponentCallbacksC1369t) m3173C.getTag(R.id.visible_removing_fragment_view_tag);
                C1367r c1367r2 = abstractComponentCallbacksC1369t.f5021I;
                boolean z2 = c1367r2 != null ? c1367r2.f5001a : false;
                if (abstractComponentCallbacksC1369t2.f5021I == null) {
                    return;
                }
                abstractComponentCallbacksC1369t2.m3281f().f5001a = z2;
            }
        }
    }

    /* renamed from: Z */
    public final void m3192Z() {
        Iterator it = this.f4837c.m150o().iterator();
        while (it.hasNext()) {
            C1343O c1343o = (C1343O) it.next();
            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1343o.f4892c;
            if (abstractComponentCallbacksC1369t.f5019G) {
                if (this.f4836b) {
                    this.f4829H = true;
                } else {
                    abstractComponentCallbacksC1369t.f5019G = false;
                    c1343o.m3234k();
                }
            }
        }
    }

    /* renamed from: a */
    public final C1343O m3193a(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        String str = abstractComponentCallbacksC1369t.f5024L;
        if (str != null) {
            AbstractC1388d.m3306c(abstractComponentCallbacksC1369t, str);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "add: " + abstractComponentCallbacksC1369t);
        }
        C1343O m3200f = m3200f(abstractComponentCallbacksC1369t);
        abstractComponentCallbacksC1369t.f5050s = this;
        C0040j c0040j = this.f4837c;
        c0040j.m156v(m3200f);
        if (!abstractComponentCallbacksC1369t.f5013A) {
            c0040j.m137a(abstractComponentCallbacksC1369t);
            abstractComponentCallbacksC1369t.f5044m = false;
            if (abstractComponentCallbacksC1369t.f5018F == null) {
                abstractComponentCallbacksC1369t.f5022J = false;
            }
            if (m3167G(abstractComponentCallbacksC1369t)) {
                this.f4825D = true;
            }
        }
        return m3200f;
    }

    /* renamed from: a0 */
    public final void m3194a0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C1346S());
        C1371v c1371v = this.f4854t;
        if (c1371v == null) {
            try {
                m3216v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            c1371v.f5064k.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e3) {
            Log.e("FragmentManager", "Failed dumping state", e3);
            throw illegalStateException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m3195b(C1371v c1371v, AbstractC0979a abstractC0979a, AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        if (this.f4854t != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f4854t = c1371v;
        this.f4855u = abstractC0979a;
        this.f4856v = abstractComponentCallbacksC1369t;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f4847m;
        if (abstractComponentCallbacksC1369t != 0) {
            copyOnWriteArrayList.add(new C1332D(abstractComponentCallbacksC1369t));
        } else if (c1371v != null) {
            copyOnWriteArrayList.add(c1371v);
        }
        if (this.f4856v != null) {
            m3196b0();
        }
        if (c1371v != null) {
            C1131z m2472i = c1371v.f5064k.m2472i();
            this.f4841g = m2472i;
            m2472i.m2483a(abstractComponentCallbacksC1369t != 0 ? abstractComponentCallbacksC1369t : c1371v, this.f4842h);
        }
        if (abstractComponentCallbacksC1369t != 0) {
            C1340L c1340l = abstractComponentCallbacksC1369t.f5050s.f4833L;
            HashMap hashMap = c1340l.f4872c;
            C1340L c1340l2 = (C1340L) hashMap.get(abstractComponentCallbacksC1369t.f5037f);
            if (c1340l2 == null) {
                c1340l2 = new C1340L(c1340l.f4874e);
                hashMap.put(abstractComponentCallbacksC1369t.f5037f, c1340l2);
            }
            this.f4833L = c1340l2;
        } else if (c1371v != null) {
            this.f4833L = (C1340L) new C1009J(c1371v.f5064k.mo2234d(), C1340L.f4870h).m2201a(AbstractC1559u.m3511a(C1340L.class));
        } else {
            this.f4833L = new C1340L(false);
        }
        C1340L c1340l3 = this.f4833L;
        c1340l3.f4876g = this.f4826E || this.f4827F;
        this.f4837c.f120e = c1340l3;
        C1371v c1371v2 = this.f4854t;
        if (c1371v2 != null && abstractComponentCallbacksC1369t == 0) {
            C1685d mo2469b = c1371v2.mo2469b();
            mo2469b.m3784f("android:support:fragments", new C1019U(1, this));
            Bundle m3781c = mo2469b.m3781c("android:support:fragments");
            if (m3781c != null) {
                m3185R(m3781c);
            }
        }
        C1371v c1371v3 = this.f4854t;
        if (c1371v3 != null) {
            AbstractActivityC1430i abstractActivityC1430i = c1371v3.f5064k;
            String m4321e = AbstractC2059a.m4321e("FragmentManager:", abstractComponentCallbacksC1369t != 0 ? AbstractC0087a.m243p(new StringBuilder(), abstractComponentCallbacksC1369t.f5037f, ":") : GeminiConstants.RELEASE_API_KEY);
            String m4317a = AbstractC2059a.m4317a(m4321e, "StartActivityForResult");
            C1333E c1333e = new C1333E(3);
            C1329A c1329a = new C1329A(this, 1);
            C1118m c1118m = abstractActivityC1430i.f3878j;
            this.f4860z = c1118m.m2464c(m4317a, c1333e, c1329a);
            this.f4822A = c1118m.m2464c(AbstractC2059a.m4317a(m4321e, "StartIntentSenderForResult"), new C1333E(0), new C1329A(this, 2));
            this.f4823B = c1118m.m2464c(AbstractC2059a.m4317a(m4321e, "RequestPermissions"), new C1333E(1), new C1329A(this, 0));
        }
        C1371v c1371v4 = this.f4854t;
        if (c1371v4 != null) {
            c1371v4.f5064k.m2470g(this.f4848n);
        }
        C1371v c1371v5 = this.f4854t;
        if (c1371v5 != null) {
            AbstractActivityC1430i abstractActivityC1430i2 = c1371v5.f5064k;
            C1375z c1375z = this.f4849o;
            abstractActivityC1430i2.getClass();
            AbstractC1547i.m3505e("listener", c1375z);
            abstractActivityC1430i2.f3880l.add(c1375z);
        }
        C1371v c1371v6 = this.f4854t;
        if (c1371v6 != null) {
            AbstractActivityC1430i abstractActivityC1430i3 = c1371v6.f5064k;
            C1375z c1375z2 = this.f4850p;
            abstractActivityC1430i3.getClass();
            AbstractC1547i.m3505e("listener", c1375z2);
            abstractActivityC1430i3.f3882n.add(c1375z2);
        }
        C1371v c1371v7 = this.f4854t;
        if (c1371v7 != null) {
            AbstractActivityC1430i abstractActivityC1430i4 = c1371v7.f5064k;
            C1375z c1375z3 = this.f4851q;
            abstractActivityC1430i4.getClass();
            AbstractC1547i.m3505e("listener", c1375z3);
            abstractActivityC1430i4.f3883o.add(c1375z3);
        }
        C1371v c1371v8 = this.f4854t;
        if (c1371v8 == null || abstractComponentCallbacksC1369t != 0) {
            return;
        }
        AbstractActivityC1430i abstractActivityC1430i5 = c1371v8.f5064k;
        C1330B c1330b = this.f4852r;
        abstractActivityC1430i5.getClass();
        AbstractC1547i.m3505e("provider", c1330b);
        C0247h c0247h = abstractActivityC1430i5.f3872d;
        ((CopyOnWriteArrayList) c0247h.f886c).add(c1330b);
        ((Runnable) c0247h.f885b).run();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [k2.a, kotlin.jvm.internal.h] */
    /* JADX WARN: Type inference failed for: r1v10, types: [k2.a, kotlin.jvm.internal.h] */
    /* renamed from: b0 */
    public final void m3196b0() {
        synchronized (this.f4835a) {
            try {
                if (!this.f4835a.isEmpty()) {
                    C0637H c0637h = this.f4842h;
                    c0637h.f2168a = true;
                    ?? r12 = c0637h.f2170c;
                    if (r12 != 0) {
                        r12.invoke();
                    }
                    return;
                }
                C0637H c0637h2 = this.f4842h;
                ArrayList arrayList = this.f4838d;
                c0637h2.f2168a = (arrayList != null ? arrayList.size() : 0) > 0 && m3169J(this.f4856v);
                ?? r02 = c0637h2.f2170c;
                if (r02 != 0) {
                    r02.invoke();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final void m3197c(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "attach: " + abstractComponentCallbacksC1369t);
        }
        if (abstractComponentCallbacksC1369t.f5013A) {
            abstractComponentCallbacksC1369t.f5013A = false;
            if (abstractComponentCallbacksC1369t.f5043l) {
                return;
            }
            this.f4837c.m137a(abstractComponentCallbacksC1369t);
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "add from attach: " + abstractComponentCallbacksC1369t);
            }
            if (m3167G(abstractComponentCallbacksC1369t)) {
                this.f4825D = true;
            }
        }
    }

    /* renamed from: d */
    public final void m3198d() {
        this.f4836b = false;
        this.f4831J.clear();
        this.f4830I.clear();
    }

    /* renamed from: e */
    public final HashSet m3199e() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f4837c.m150o().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((C1343O) it.next()).f4892c.f5017E;
            if (viewGroup != null) {
                hashSet.add(C1357h.m3257f(viewGroup, m3175E()));
            }
        }
        return hashSet;
    }

    /* renamed from: f */
    public final C1343O m3200f(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        String str = abstractComponentCallbacksC1369t.f5037f;
        C0040j c0040j = this.f4837c;
        C1343O c1343o = (C1343O) ((HashMap) c0040j.f117b).get(str);
        if (c1343o != null) {
            return c1343o;
        }
        C1343O c1343o2 = new C1343O(this.f4846l, c0040j, abstractComponentCallbacksC1369t);
        c1343o2.m3236m(this.f4854t.f5061h.getClassLoader());
        c1343o2.f4894e = this.f4853s;
        return c1343o2;
    }

    /* renamed from: g */
    public final void m3201g(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "detach: " + abstractComponentCallbacksC1369t);
        }
        if (abstractComponentCallbacksC1369t.f5013A) {
            return;
        }
        abstractComponentCallbacksC1369t.f5013A = true;
        if (abstractComponentCallbacksC1369t.f5043l) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "remove from detach: " + abstractComponentCallbacksC1369t);
            }
            C0040j c0040j = this.f4837c;
            synchronized (((ArrayList) c0040j.f119d)) {
                ((ArrayList) c0040j.f119d).remove(abstractComponentCallbacksC1369t);
            }
            abstractComponentCallbacksC1369t.f5043l = false;
            if (m3167G(abstractComponentCallbacksC1369t)) {
                this.f4825D = true;
            }
            m3191X(abstractComponentCallbacksC1369t);
        }
    }

    /* renamed from: h */
    public final void m3202h(boolean z2) {
        if (z2 && this.f4854t != null) {
            m3194a0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t : this.f4837c.m152q()) {
            if (abstractComponentCallbacksC1369t != null) {
                abstractComponentCallbacksC1369t.f5016D = true;
                if (z2) {
                    abstractComponentCallbacksC1369t.f5052u.m3202h(true);
                }
            }
        }
    }

    /* renamed from: i */
    public final boolean m3203i() {
        if (this.f4853s < 1) {
            return false;
        }
        for (AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t : this.f4837c.m152q()) {
            if (abstractComponentCallbacksC1369t != null) {
                if (!abstractComponentCallbacksC1369t.f5057z ? abstractComponentCallbacksC1369t.f5052u.m3203i() : false) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: j */
    public final boolean m3204j() {
        if (this.f4853s < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z2 = false;
        for (AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t : this.f4837c.m152q()) {
            if (abstractComponentCallbacksC1369t != null && m3168I(abstractComponentCallbacksC1369t)) {
                if (!abstractComponentCallbacksC1369t.f5057z ? abstractComponentCallbacksC1369t.f5052u.m3204j() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(abstractComponentCallbacksC1369t);
                    z2 = true;
                }
            }
        }
        if (this.f4839e != null) {
            for (int i = 0; i < this.f4839e.size(); i++) {
                AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t2 = (AbstractComponentCallbacksC1369t) this.f4839e.get(i);
                if (arrayList == null || !arrayList.contains(abstractComponentCallbacksC1369t2)) {
                    abstractComponentCallbacksC1369t2.getClass();
                }
            }
        }
        this.f4839e = arrayList;
        return z2;
    }

    /* renamed from: k */
    public final void m3205k() {
        boolean z2 = true;
        this.f4828G = true;
        m3219y(true);
        Iterator it = m3199e().iterator();
        while (it.hasNext()) {
            ((C1357h) it.next()).m3262e();
        }
        C1371v c1371v = this.f4854t;
        C0040j c0040j = this.f4837c;
        if (c1371v != null) {
            z2 = ((C1340L) c0040j.f120e).f4875f;
        } else {
            AbstractActivityC1430i abstractActivityC1430i = c1371v.f5061h;
            if (abstractActivityC1430i != null) {
                z2 = true ^ abstractActivityC1430i.isChangingConfigurations();
            }
        }
        if (z2) {
            Iterator it2 = this.f4844j.values().iterator();
            while (it2.hasNext()) {
                for (String str : ((C1352c) it2.next()).f4953b) {
                    C1340L c1340l = (C1340L) c0040j.f120e;
                    c1340l.getClass();
                    if (Log.isLoggable("FragmentManager", 3)) {
                        Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
                    }
                    c1340l.m3222f(str);
                }
            }
        }
        m3214t(-1);
        C1371v c1371v2 = this.f4854t;
        if (c1371v2 != null) {
            AbstractActivityC1430i abstractActivityC1430i2 = c1371v2.f5064k;
            C1375z c1375z = this.f4849o;
            abstractActivityC1430i2.getClass();
            AbstractC1547i.m3505e("listener", c1375z);
            abstractActivityC1430i2.f3880l.remove(c1375z);
        }
        C1371v c1371v3 = this.f4854t;
        if (c1371v3 != null) {
            AbstractActivityC1430i abstractActivityC1430i3 = c1371v3.f5064k;
            C1375z c1375z2 = this.f4848n;
            abstractActivityC1430i3.getClass();
            AbstractC1547i.m3505e("listener", c1375z2);
            abstractActivityC1430i3.f3879k.remove(c1375z2);
        }
        C1371v c1371v4 = this.f4854t;
        if (c1371v4 != null) {
            AbstractActivityC1430i abstractActivityC1430i4 = c1371v4.f5064k;
            C1375z c1375z3 = this.f4850p;
            abstractActivityC1430i4.getClass();
            AbstractC1547i.m3505e("listener", c1375z3);
            abstractActivityC1430i4.f3882n.remove(c1375z3);
        }
        C1371v c1371v5 = this.f4854t;
        if (c1371v5 != null) {
            AbstractActivityC1430i abstractActivityC1430i5 = c1371v5.f5064k;
            C1375z c1375z4 = this.f4851q;
            abstractActivityC1430i5.getClass();
            AbstractC1547i.m3505e("listener", c1375z4);
            abstractActivityC1430i5.f3883o.remove(c1375z4);
        }
        C1371v c1371v6 = this.f4854t;
        if (c1371v6 != null) {
            AbstractActivityC1430i abstractActivityC1430i6 = c1371v6.f5064k;
            C1330B c1330b = this.f4852r;
            abstractActivityC1430i6.getClass();
            AbstractC1547i.m3505e("provider", c1330b);
            C0247h c0247h = abstractActivityC1430i6.f3872d;
            ((CopyOnWriteArrayList) c0247h.f886c).remove(c1330b);
            if (((HashMap) c0247h.f887d).remove(c1330b) != null) {
                throw new ClassCastException();
            }
            ((Runnable) c0247h.f885b).run();
        }
        this.f4854t = null;
        this.f4855u = null;
        this.f4856v = null;
        if (this.f4841g != null) {
            Iterator it3 = this.f4842h.f2169b.iterator();
            while (it3.hasNext()) {
                ((InterfaceC1108c) it3.next()).cancel();
            }
            this.f4841g = null;
        }
        C1327h c1327h = this.f4860z;
        if (c1327h != null) {
            c1327h.m3161b();
            this.f4822A.m3161b();
            this.f4823B.m3161b();
        }
    }

    /* renamed from: l */
    public final void m3206l(boolean z2) {
        if (z2 && this.f4854t != null) {
            m3194a0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t : this.f4837c.m152q()) {
            if (abstractComponentCallbacksC1369t != null) {
                abstractComponentCallbacksC1369t.f5016D = true;
                if (z2) {
                    abstractComponentCallbacksC1369t.f5052u.m3206l(true);
                }
            }
        }
    }

    /* renamed from: m */
    public final void m3207m(boolean z2, boolean z3) {
        if (z3 && this.f4854t != null) {
            m3194a0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t : this.f4837c.m152q()) {
            if (abstractComponentCallbacksC1369t != null && z3) {
                abstractComponentCallbacksC1369t.f5052u.m3207m(z2, true);
            }
        }
    }

    /* renamed from: n */
    public final void m3208n() {
        Iterator it = this.f4837c.m151p().iterator();
        while (it.hasNext()) {
            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = (AbstractComponentCallbacksC1369t) it.next();
            if (abstractComponentCallbacksC1369t != null) {
                abstractComponentCallbacksC1369t.mo1375A(abstractComponentCallbacksC1369t.m3292q());
                abstractComponentCallbacksC1369t.f5052u.m3208n();
            }
        }
    }

    /* renamed from: o */
    public final boolean m3209o() {
        if (this.f4853s < 1) {
            return false;
        }
        for (AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t : this.f4837c.m152q()) {
            if (abstractComponentCallbacksC1369t != null) {
                if (!abstractComponentCallbacksC1369t.f5057z ? abstractComponentCallbacksC1369t.f5052u.m3209o() : false) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: p */
    public final void m3210p() {
        if (this.f4853s < 1) {
            return;
        }
        for (AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t : this.f4837c.m152q()) {
            if (abstractComponentCallbacksC1369t != null && !abstractComponentCallbacksC1369t.f5057z) {
                abstractComponentCallbacksC1369t.f5052u.m3210p();
            }
        }
    }

    /* renamed from: q */
    public final void m3211q(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        if (abstractComponentCallbacksC1369t != null) {
            if (abstractComponentCallbacksC1369t.equals(this.f4837c.m145i(abstractComponentCallbacksC1369t.f5037f))) {
                abstractComponentCallbacksC1369t.f5050s.getClass();
                boolean m3169J = m3169J(abstractComponentCallbacksC1369t);
                Boolean bool = abstractComponentCallbacksC1369t.f5042k;
                if (bool == null || bool.booleanValue() != m3169J) {
                    abstractComponentCallbacksC1369t.f5042k = Boolean.valueOf(m3169J);
                    C1337I c1337i = abstractComponentCallbacksC1369t.f5052u;
                    c1337i.m3196b0();
                    c1337i.m3211q(c1337i.f4857w);
                }
            }
        }
    }

    /* renamed from: r */
    public final void m3212r(boolean z2, boolean z3) {
        if (z3 && this.f4854t != null) {
            m3194a0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t : this.f4837c.m152q()) {
            if (abstractComponentCallbacksC1369t != null && z3) {
                abstractComponentCallbacksC1369t.f5052u.m3212r(z2, true);
            }
        }
    }

    /* renamed from: s */
    public final boolean m3213s() {
        if (this.f4853s < 1) {
            return false;
        }
        boolean z2 = false;
        for (AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t : this.f4837c.m152q()) {
            if (abstractComponentCallbacksC1369t != null && m3168I(abstractComponentCallbacksC1369t)) {
                if (!abstractComponentCallbacksC1369t.f5057z ? abstractComponentCallbacksC1369t.f5052u.m3213s() : false) {
                    z2 = true;
                }
            }
        }
        return z2;
    }

    /* renamed from: t */
    public final void m3214t(int i) {
        try {
            this.f4836b = true;
            for (C1343O c1343o : ((HashMap) this.f4837c.f117b).values()) {
                if (c1343o != null) {
                    c1343o.f4894e = i;
                }
            }
            m3178K(i, false);
            Iterator it = m3199e().iterator();
            while (it.hasNext()) {
                ((C1357h) it.next()).m3262e();
            }
            this.f4836b = false;
            m3219y(true);
        } catch (Throwable th) {
            this.f4836b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4856v;
        if (abstractComponentCallbacksC1369t != null) {
            sb.append(abstractComponentCallbacksC1369t.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f4856v)));
            sb.append("}");
        } else {
            C1371v c1371v = this.f4854t;
            if (c1371v != null) {
                sb.append(c1371v.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f4854t)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* renamed from: u */
    public final void m3215u() {
        if (this.f4829H) {
            this.f4829H = false;
            m3192Z();
        }
    }

    /* renamed from: v */
    public final void m3216v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2;
        String m4317a = AbstractC2059a.m4317a(str, "    ");
        C0040j c0040j = this.f4837c;
        c0040j.getClass();
        String str3 = str + "    ";
        HashMap hashMap = (HashMap) c0040j.f117b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C1343O c1343o : hashMap.values()) {
                printWriter.print(str);
                if (c1343o != null) {
                    AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1343o.f4892c;
                    printWriter.println(abstractComponentCallbacksC1369t);
                    abstractComponentCallbacksC1369t.getClass();
                    printWriter.print(str3);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(abstractComponentCallbacksC1369t.f5054w));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(abstractComponentCallbacksC1369t.f5055x));
                    printWriter.print(" mTag=");
                    printWriter.println(abstractComponentCallbacksC1369t.f5056y);
                    printWriter.print(str3);
                    printWriter.print("mState=");
                    printWriter.print(abstractComponentCallbacksC1369t.f5033b);
                    printWriter.print(" mWho=");
                    printWriter.print(abstractComponentCallbacksC1369t.f5037f);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(abstractComponentCallbacksC1369t.f5049r);
                    printWriter.print(str3);
                    printWriter.print("mAdded=");
                    printWriter.print(abstractComponentCallbacksC1369t.f5043l);
                    printWriter.print(" mRemoving=");
                    printWriter.print(abstractComponentCallbacksC1369t.f5044m);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(abstractComponentCallbacksC1369t.f5045n);
                    printWriter.print(" mInLayout=");
                    printWriter.println(abstractComponentCallbacksC1369t.f5046o);
                    printWriter.print(str3);
                    printWriter.print("mHidden=");
                    printWriter.print(abstractComponentCallbacksC1369t.f5057z);
                    printWriter.print(" mDetached=");
                    printWriter.print(abstractComponentCallbacksC1369t.f5013A);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(abstractComponentCallbacksC1369t.f5015C);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(str3);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(abstractComponentCallbacksC1369t.f5014B);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(abstractComponentCallbacksC1369t.f5020H);
                    if (abstractComponentCallbacksC1369t.f5050s != null) {
                        printWriter.print(str3);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(abstractComponentCallbacksC1369t.f5050s);
                    }
                    if (abstractComponentCallbacksC1369t.f5051t != null) {
                        printWriter.print(str3);
                        printWriter.print("mHost=");
                        printWriter.println(abstractComponentCallbacksC1369t.f5051t);
                    }
                    if (abstractComponentCallbacksC1369t.f5053v != null) {
                        printWriter.print(str3);
                        printWriter.print("mParentFragment=");
                        printWriter.println(abstractComponentCallbacksC1369t.f5053v);
                    }
                    if (abstractComponentCallbacksC1369t.f5038g != null) {
                        printWriter.print(str3);
                        printWriter.print("mArguments=");
                        printWriter.println(abstractComponentCallbacksC1369t.f5038g);
                    }
                    if (abstractComponentCallbacksC1369t.f5034c != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(abstractComponentCallbacksC1369t.f5034c);
                    }
                    if (abstractComponentCallbacksC1369t.f5035d != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(abstractComponentCallbacksC1369t.f5035d);
                    }
                    if (abstractComponentCallbacksC1369t.f5036e != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(abstractComponentCallbacksC1369t.f5036e);
                    }
                    Object obj = abstractComponentCallbacksC1369t.f5039h;
                    if (obj == null) {
                        C1337I c1337i = abstractComponentCallbacksC1369t.f5050s;
                        obj = (c1337i == null || (str2 = abstractComponentCallbacksC1369t.f5040i) == null) ? null : c1337i.f4837c.m145i(str2);
                    }
                    if (obj != null) {
                        printWriter.print(str3);
                        printWriter.print("mTarget=");
                        printWriter.print(obj);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(abstractComponentCallbacksC1369t.f5041j);
                    }
                    printWriter.print(str3);
                    printWriter.print("mPopDirection=");
                    C1367r c1367r = abstractComponentCallbacksC1369t.f5021I;
                    printWriter.println(c1367r == null ? false : c1367r.f5001a);
                    C1367r c1367r2 = abstractComponentCallbacksC1369t.f5021I;
                    if ((c1367r2 == null ? 0 : c1367r2.f5002b) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getEnterAnim=");
                        C1367r c1367r3 = abstractComponentCallbacksC1369t.f5021I;
                        printWriter.println(c1367r3 == null ? 0 : c1367r3.f5002b);
                    }
                    C1367r c1367r4 = abstractComponentCallbacksC1369t.f5021I;
                    if ((c1367r4 == null ? 0 : c1367r4.f5003c) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getExitAnim=");
                        C1367r c1367r5 = abstractComponentCallbacksC1369t.f5021I;
                        printWriter.println(c1367r5 == null ? 0 : c1367r5.f5003c);
                    }
                    C1367r c1367r6 = abstractComponentCallbacksC1369t.f5021I;
                    if ((c1367r6 == null ? 0 : c1367r6.f5004d) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getPopEnterAnim=");
                        C1367r c1367r7 = abstractComponentCallbacksC1369t.f5021I;
                        printWriter.println(c1367r7 == null ? 0 : c1367r7.f5004d);
                    }
                    C1367r c1367r8 = abstractComponentCallbacksC1369t.f5021I;
                    if ((c1367r8 == null ? 0 : c1367r8.f5005e) != 0) {
                        printWriter.print(str3);
                        printWriter.print("getPopExitAnim=");
                        C1367r c1367r9 = abstractComponentCallbacksC1369t.f5021I;
                        printWriter.println(c1367r9 == null ? 0 : c1367r9.f5005e);
                    }
                    if (abstractComponentCallbacksC1369t.f5017E != null) {
                        printWriter.print(str3);
                        printWriter.print("mContainer=");
                        printWriter.println(abstractComponentCallbacksC1369t.f5017E);
                    }
                    if (abstractComponentCallbacksC1369t.f5018F != null) {
                        printWriter.print(str3);
                        printWriter.print("mView=");
                        printWriter.println(abstractComponentCallbacksC1369t.f5018F);
                    }
                    if (abstractComponentCallbacksC1369t.m3284i() != null) {
                        C2022l c2022l = ((C1472a) new C1009J(abstractComponentCallbacksC1369t.mo2234d(), C1472a.f5410c).m2201a(AbstractC1559u.m3511a(C1472a.class))).f5411b;
                        if (c2022l.f6773d > 0) {
                            printWriter.print(str3);
                            printWriter.println("Loaders:");
                            if (c2022l.f6773d > 0) {
                                if (c2022l.f6772c[0] != null) {
                                    throw new ClassCastException();
                                }
                                printWriter.print(str3);
                                printWriter.print("  #");
                                printWriter.print(c2022l.f6771b[0]);
                                printWriter.print(": ");
                                throw null;
                            }
                        }
                    }
                    printWriter.print(str3);
                    printWriter.println("Child " + abstractComponentCallbacksC1369t.f5052u + ":");
                    abstractComponentCallbacksC1369t.f5052u.m3216v(AbstractC2059a.m4317a(str3, "  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = (ArrayList) c0040j.f119d;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t2 = (AbstractComponentCallbacksC1369t) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC1369t2.toString());
            }
        }
        ArrayList arrayList2 = this.f4839e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size2; i3++) {
                AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t3 = (AbstractComponentCallbacksC1369t) this.f4839e.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC1369t3.toString());
            }
        }
        ArrayList arrayList3 = this.f4838d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size; i4++) {
                C1350a c1350a = (C1350a) this.f4838d.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(c1350a.toString());
                c1350a.m3252f(m4317a, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f4843i.get());
        synchronized (this.f4835a) {
            try {
                int size4 = this.f4835a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i5 = 0; i5 < size4; i5++) {
                        Object obj2 = (InterfaceC1335G) this.f4835a.get(i5);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i5);
                        printWriter.print(": ");
                        printWriter.println(obj2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f4854t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f4855u);
        if (this.f4856v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f4856v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f4853s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f4826E);
        printWriter.print(" mStopped=");
        printWriter.print(this.f4827F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f4828G);
        if (this.f4825D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f4825D);
        }
    }

    /* renamed from: w */
    public final void m3217w(InterfaceC1335G interfaceC1335G, boolean z2) {
        if (!z2) {
            if (this.f4854t == null) {
                if (!this.f4828G) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.f4826E || this.f4827F) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f4835a) {
            try {
                if (this.f4854t == null) {
                    if (!z2) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f4835a.add(interfaceC1335G);
                    m3187T();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: x */
    public final void m3218x(boolean z2) {
        if (this.f4836b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f4854t == null) {
            if (!this.f4828G) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f4854t.f5062i.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z2 && (this.f4826E || this.f4827F)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f4830I == null) {
            this.f4830I = new ArrayList();
            this.f4831J = new ArrayList();
        }
    }

    /* renamed from: y */
    public final boolean m3219y(boolean z2) {
        boolean z3;
        m3218x(z2);
        boolean z4 = false;
        while (true) {
            ArrayList arrayList = this.f4830I;
            ArrayList arrayList2 = this.f4831J;
            synchronized (this.f4835a) {
                if (this.f4835a.isEmpty()) {
                    z3 = false;
                } else {
                    try {
                        int size = this.f4835a.size();
                        z3 = false;
                        for (int i = 0; i < size; i++) {
                            z3 |= ((InterfaceC1335G) this.f4835a.get(i)).mo3166a(arrayList, arrayList2);
                        }
                    } finally {
                    }
                }
            }
            if (!z3) {
                m3196b0();
                m3215u();
                ((HashMap) this.f4837c.f117b).values().removeAll(Collections.singleton(null));
                return z4;
            }
            z4 = true;
            this.f4836b = true;
            try {
                m3184Q(this.f4830I, this.f4831J);
            } finally {
                m3198d();
            }
        }
    }

    /* renamed from: z */
    public final void m3220z(C1350a c1350a, boolean z2) {
        if (z2 && (this.f4854t == null || this.f4828G)) {
            return;
        }
        m3218x(z2);
        c1350a.mo3166a(this.f4830I, this.f4831J);
        this.f4836b = true;
        try {
            m3184Q(this.f4830I, this.f4831J);
            m3198d();
            m3196b0();
            m3215u();
            ((HashMap) this.f4837c.f117b).values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            m3198d();
            throw th;
        }
    }
}
