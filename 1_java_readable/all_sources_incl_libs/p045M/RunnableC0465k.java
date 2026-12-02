package p045M;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;
import java.util.ArrayList;
import p010C1.AbstractC0087a;
import p012D.RunnableC0142c;
import p019E2.C0197c;
import p055P.C0540e0;
import p055P.C0548i0;
import p106d0.C1348U;
import p106d0.C1357h;

/* renamed from: M.k */
/* loaded from: classes.dex */
public final class RunnableC0465k implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f1724b = 0;

    /* renamed from: c */
    public Object f1725c;

    /* renamed from: d */
    public Object f1726d;

    /* renamed from: e */
    public Object f1727e;

    public /* synthetic */ RunnableC0465k() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        switch (this.f1724b) {
            case 0:
                try {
                    obj = ((CallableC0458d) this.f1725c).call();
                } catch (Exception unused) {
                    obj = null;
                }
                ((Handler) this.f1727e).post(new RunnableC0142c((C0459e) this.f1726d, 4, obj));
                break;
            case 1:
                C0540e0.m1256h((View) this.f1725c, (C0197c) this.f1726d);
                ((ValueAnimator) this.f1727e).start();
                break;
            default:
                ArrayList arrayList = (ArrayList) this.f1725c;
                C1348U c1348u = (C1348U) this.f1726d;
                if (arrayList.contains(c1348u)) {
                    arrayList.remove(c1348u);
                    ((C1357h) this.f1727e).getClass();
                    AbstractC0087a.m228a(c1348u.f4915c.f5018F, c1348u.f4913a);
                    break;
                }
                break;
        }
    }

    public RunnableC0465k(C1357h c1357h, ArrayList arrayList, C1348U c1348u) {
        this.f1727e = c1357h;
        this.f1725c = arrayList;
        this.f1726d = c1348u;
    }

    public RunnableC0465k(View view, C0548i0 c0548i0, C0197c c0197c, ValueAnimator valueAnimator) {
        this.f1725c = view;
        this.f1726d = c0197c;
        this.f1727e = valueAnimator;
    }
}
