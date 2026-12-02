package p012D;

import android.app.Application;
import android.graphics.Typeface;
import android.util.Log;
import com.sun.jna.Platform;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p003A2.C0029m;
import p004B.C0031a;
import p020F.AbstractC0199b;
import p045M.C0459e;
import p099b2.C1176j;
import p135l0.C1606d;
import p135l0.C1610f;
import p135l0.C1612g;
import p135l0.C1630p;
import p135l0.C1632q;
import p135l0.C1634r;
import p135l0.RunnableC1608e;
import p167t2.AbstractC2168v;
import p167t2.C2115O;
import p167t2.C2138g;
import p171u2.C2204d;
import p186y2.C2359i;

/* renamed from: D.c */
/* loaded from: classes.dex */
public final class RunnableC0142c implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f600b;

    /* renamed from: c */
    public Object f601c;

    /* renamed from: d */
    public final Object f602d;

    public /* synthetic */ RunnableC0142c(Object obj, int i, Object obj2) {
        this.f600b = i;
        this.f601c = obj;
        this.f602d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1632q c1632q;
        int i;
        int i3;
        int i4;
        int i5;
        int i6;
        C2359i c2359i;
        switch (this.f600b) {
            case 0:
                ((C0143d) this.f601c).f603a = this.f602d;
                return;
            case 1:
                ((Application) this.f602d).unregisterActivityLifecycleCallbacks((C0143d) this.f601c);
                return;
            case 2:
                try {
                    Method method = AbstractC0144e.f612d;
                    Object obj = this.f601c;
                    Object obj2 = this.f602d;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        AbstractC0144e.f613e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e) {
                    if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                        throw e;
                    }
                    return;
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                    return;
                }
            case 3:
                AbstractC0199b abstractC0199b = (AbstractC0199b) ((C0031a) this.f601c).f95c;
                if (abstractC0199b != null) {
                    abstractC0199b.mo507h((Typeface) this.f602d);
                    return;
                }
                return;
            case 4:
                ((C0459e) this.f601c).mo1040a(this.f602d);
                return;
            case 5:
                RunnableC1608e runnableC1608e = (RunnableC1608e) this.f602d;
                C1610f c1610f = runnableC1608e.f5732f;
                if (c1610f.f5741g == runnableC1608e.f5730d) {
                    List list = runnableC1608e.f5729c;
                    c1610f.f5739e = list;
                    c1610f.f5740f = Collections.unmodifiableList(list);
                    C1632q c1632q2 = (C1632q) this.f601c;
                    C1612g c1612g = new C1612g(c1610f.f5735a);
                    ArrayDeque arrayDeque = new ArrayDeque();
                    ArrayList arrayList = c1632q2.f5858a;
                    int size = arrayList.size() - 1;
                    int i7 = c1632q2.f5862e;
                    int i8 = c1632q2.f5863f;
                    int i9 = i7;
                    while (size >= 0) {
                        C1630p c1630p = (C1630p) arrayList.get(size);
                        int i10 = c1630p.f5848a;
                        int i11 = c1630p.f5850c;
                        int i12 = i10 + i11;
                        int i13 = c1630p.f5849b;
                        int i14 = i13 + i11;
                        ArrayList arrayList2 = arrayList;
                        while (true) {
                            int[] iArr = c1632q2.f5859b;
                            int i15 = i8;
                            C1606d c1606d = c1632q2.f5861d;
                            int i16 = i13;
                            int i17 = 0;
                            if (i9 > i12) {
                                i9--;
                                int i18 = iArr[i9];
                                if ((i18 & 12) != 0) {
                                    i5 = i12;
                                    int i19 = i18 >> 4;
                                    C1634r m3695a = C1632q.m3695a(arrayDeque, i19, false);
                                    if (m3695a != null) {
                                        int i20 = (i7 - m3695a.f5867b) - 1;
                                        c1612g.m3655c(i9, i20);
                                        if ((i18 & 4) != 0) {
                                            c1606d.m3647p(i9, i19);
                                            c1612g.m3654b(i20, 1);
                                        }
                                    } else {
                                        arrayDeque.add(new C1634r(i9, (i7 - i9) - 1, true));
                                    }
                                } else {
                                    i5 = i12;
                                    if (c1612g.f5750b != 2 || (i6 = c1612g.f5751c) < i9 || i6 > i9 + 1) {
                                        c1612g.m3653a();
                                        c1612g.f5751c = i9;
                                        c1612g.f5752d = 1;
                                        c1612g.f5750b = 2;
                                    } else {
                                        c1612g.f5752d++;
                                        c1612g.f5751c = i9;
                                    }
                                    i7--;
                                }
                                i8 = i15;
                                i13 = i16;
                                i12 = i5;
                            } else {
                                int i21 = i15;
                                while (i21 > i14) {
                                    i21--;
                                    int i22 = c1632q2.f5860c[i21];
                                    if ((i22 & 12) != 0) {
                                        int i23 = i22 >> 4;
                                        c1632q = c1632q2;
                                        i = i14;
                                        C1634r m3695a2 = C1632q.m3695a(arrayDeque, i23, true);
                                        if (m3695a2 == null) {
                                            arrayDeque.add(new C1634r(i21, i7 - i9, false));
                                            i3 = 0;
                                        } else {
                                            i3 = 0;
                                            c1612g.m3655c((i7 - m3695a2.f5867b) - 1, i9);
                                            if ((i22 & 4) != 0) {
                                                c1606d.m3647p(i23, i21);
                                                c1612g.m3654b(i9, 1);
                                            }
                                        }
                                    } else {
                                        c1632q = c1632q2;
                                        i = i14;
                                        i3 = i17;
                                        if (c1612g.f5750b == 1 && i9 >= (i4 = c1612g.f5751c)) {
                                            int i24 = c1612g.f5752d;
                                            if (i9 <= i4 + i24) {
                                                c1612g.f5752d = i24 + 1;
                                                c1612g.f5751c = Math.min(i9, i4);
                                                i7++;
                                            }
                                        }
                                        c1612g.m3653a();
                                        c1612g.f5751c = i9;
                                        c1612g.f5752d = 1;
                                        c1612g.f5750b = 1;
                                        i7++;
                                    }
                                    i17 = i3;
                                    c1632q2 = c1632q;
                                    i14 = i;
                                }
                                C1632q c1632q3 = c1632q2;
                                i9 = c1630p.f5848a;
                                int i25 = i9;
                                int i26 = i16;
                                while (i17 < i11) {
                                    if ((iArr[i25] & 15) == 2) {
                                        c1606d.m3647p(i25, i26);
                                        c1612g.m3654b(i25, 1);
                                    }
                                    i25++;
                                    i26++;
                                    i17++;
                                }
                                size--;
                                arrayList = arrayList2;
                                i8 = i16;
                                c1632q2 = c1632q3;
                            }
                        }
                    }
                    c1612g.m3653a();
                    c1610f.m3650a(runnableC1608e.f5731e);
                    return;
                }
                return;
            case 6:
                ((C2138g) this.f602d).m4464z((C2115O) this.f601c);
                return;
            case Platform.AIX /* 7 */:
                ((C2138g) this.f601c).m4464z((C2204d) this.f602d);
                return;
            default:
                int i27 = 0;
                do {
                    try {
                        ((Runnable) this.f601c).run();
                    } catch (Throwable th2) {
                        AbstractC2168v.m4510m(C1176j.f4007b, th2);
                    }
                    c2359i = (C2359i) this.f602d;
                    Runnable m4913n = c2359i.m4913n();
                    if (m4913n == null) {
                        return;
                    }
                    this.f601c = m4913n;
                    i27++;
                } while (i27 < 16);
                C0029m c0029m = c2359i.f7797d;
                c0029m.getClass();
                c0029m.mo81k(c2359i, this);
                return;
        }
    }

    public /* synthetic */ RunnableC0142c(Object obj, Object obj2, int i, boolean z2) {
        this.f600b = i;
        this.f602d = obj;
        this.f601c = obj2;
    }
}
