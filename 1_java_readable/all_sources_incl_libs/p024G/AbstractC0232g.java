package p024G;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p004B.C0031a;
import p012D.RunnableC0142c;
import p019E2.C0197c;
import p020F.AbstractC0199b;
import p020F.C0204g;
import p020F.C0206i;
import p020F.InterfaceC0203f;
import p020F.RunnableC0211n;
import p034I1.C0338g;
import p040K2.AbstractC0415l;
import p045M.AbstractC0461g;
import p045M.C0459e;
import p045M.C0460f;
import p045M.CallableC0458d;
import p045M.RunnableC0455a;
import p045M.RunnableC0465k;
import p161s.C2016f;
import p161s.C2021k;

/* renamed from: G.g */
/* loaded from: classes.dex */
public abstract class AbstractC0232g {

    /* renamed from: a */
    public static final AbstractC0415l f828a;

    /* renamed from: b */
    public static final C2016f f829b;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            f828a = new C0235j();
        } else if (i >= 28) {
            f828a = new C0234i();
        } else {
            f828a = new C0233h();
        }
        f829b = new C2016f(16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        if (r4.equals(r5) == false) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface m554a(Context context, InterfaceC0203f interfaceC0203f, Resources resources, int i, String str, int i3, int i4, AbstractC0199b abstractC0199b, boolean z2) {
        Typeface mo566k;
        Typeface typeface;
        Typeface typeface2;
        int i5 = 1;
        int i6 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        int i7 = -3;
        if (interfaceC0203f instanceof C0206i) {
            C0206i c0206i = (C0206i) interfaceC0203f;
            String str2 = c0206i.f739d;
            mo566k = null;
            if (str2 != null && !str2.isEmpty()) {
                typeface = Typeface.create(str2, 0);
                Typeface create = Typeface.create(Typeface.DEFAULT, 0);
                if (typeface != null) {
                }
            }
            typeface = null;
            if (typeface != null) {
                if (abstractC0199b != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0211n(abstractC0199b, i6, typeface));
                }
                return typeface;
            }
            Object[] objArr5 = !z2 ? abstractC0199b != null : c0206i.f738c != 0;
            int i8 = z2 ? c0206i.f737b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            C0031a c0031a = new C0031a(6, (boolean) (objArr4 == true ? 1 : 0));
            c0031a.f95c = abstractC0199b;
            C0338g c0338g = c0206i.f736a;
            C0197c c0197c = new C0197c(c0031a, 4, handler);
            if (objArr5 == true) {
                C2016f c2016f = AbstractC0461g.f1714a;
                String str3 = ((String) c0338g.f1175g) + "-" + i4;
                typeface2 = (Typeface) AbstractC0461g.f1714a.m4247a(str3);
                if (typeface2 != null) {
                    handler.post(new RunnableC0142c(c0031a, 3, typeface2));
                } else if (i8 == -1) {
                    C0460f m1041a = AbstractC0461g.m1041a(str3, context, c0338g, i4);
                    c0197c.m463H(m1041a);
                    mo566k = m1041a.f1712a;
                } else {
                    try {
                        try {
                            C0460f c0460f = (C0460f) AbstractC0461g.f1715b.submit(new CallableC0458d(str3, context, c0338g, i4, 0)).get(i8, TimeUnit.MILLISECONDS);
                            c0197c.m463H(c0460f);
                            mo566k = c0460f.f1712a;
                        } catch (InterruptedException e) {
                            throw e;
                        } catch (ExecutionException e3) {
                            throw new RuntimeException(e3);
                        } catch (TimeoutException unused) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused2) {
                        ((Handler) c0197c.f710d).post(new RunnableC0455a(i7, (int) (objArr3 == true ? 1 : 0), c0197c.f709c));
                    }
                }
            } else {
                C2016f c2016f2 = AbstractC0461g.f1714a;
                String str4 = ((String) c0338g.f1175g) + "-" + i4;
                typeface2 = (Typeface) AbstractC0461g.f1714a.m4247a(str4);
                if (typeface2 != null) {
                    handler.post(new RunnableC0142c(c0031a, 3, typeface2));
                } else {
                    C0459e c0459e = new C0459e(objArr2 == true ? 1 : 0, c0197c);
                    synchronized (AbstractC0461g.f1716c) {
                        try {
                            C2021k c2021k = AbstractC0461g.f1717d;
                            ArrayList arrayList = (ArrayList) c2021k.getOrDefault(str4, null);
                            if (arrayList != null) {
                                arrayList.add(c0459e);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(c0459e);
                                c2021k.put(str4, arrayList2);
                                CallableC0458d callableC0458d = new CallableC0458d(str4, context, c0338g, i4, 1);
                                ThreadPoolExecutor threadPoolExecutor = AbstractC0461g.f1715b;
                                C0459e c0459e2 = new C0459e(i5, str4);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                RunnableC0465k runnableC0465k = new RunnableC0465k();
                                runnableC0465k.f1725c = callableC0458d;
                                runnableC0465k.f1726d = c0459e2;
                                runnableC0465k.f1727e = handler2;
                                threadPoolExecutor.execute(runnableC0465k);
                            }
                        } finally {
                        }
                    }
                }
            }
            mo566k = typeface2;
        } else {
            mo566k = f828a.mo566k(context, (C0204g) interfaceC0203f, resources, i4);
            if (abstractC0199b != null) {
                if (mo566k != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0211n(abstractC0199b, objArr == true ? 1 : 0, mo566k));
                } else {
                    abstractC0199b.m505a(-3);
                }
            }
        }
        if (mo566k != null) {
            f829b.m4248b(m555b(resources, i, str, i3, i4), mo566k);
        }
        return mo566k;
    }

    /* renamed from: b */
    public static String m555b(Resources resources, int i, String str, int i3, int i4) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i3 + '-' + i + '-' + i4;
    }
}
