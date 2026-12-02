package p134l;

import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Iterator;
import p040K2.AbstractC0407d;
import p055P.C0529Y;

/* renamed from: l.j */
/* loaded from: classes.dex */
public final class C1571j {

    /* renamed from: c */
    public BaseInterpolator f5600c;

    /* renamed from: d */
    public AbstractC0407d f5601d;

    /* renamed from: e */
    public boolean f5602e;

    /* renamed from: b */
    public long f5599b = -1;

    /* renamed from: f */
    public final C1570i f5603f = new C1570i(this);

    /* renamed from: a */
    public final ArrayList f5598a = new ArrayList();

    /* renamed from: a */
    public final void m3523a() {
        if (this.f5602e) {
            Iterator it = this.f5598a.iterator();
            while (it.hasNext()) {
                ((C0529Y) it.next()).m1240b();
            }
            this.f5602e = false;
        }
    }

    /* renamed from: b */
    public final void m3524b() {
        View view;
        if (this.f5602e) {
            return;
        }
        Iterator it = this.f5598a.iterator();
        while (it.hasNext()) {
            C0529Y c0529y = (C0529Y) it.next();
            long j = this.f5599b;
            if (j >= 0) {
                c0529y.m1241c(j);
            }
            BaseInterpolator baseInterpolator = this.f5600c;
            if (baseInterpolator != null && (view = (View) c0529y.f1930a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (this.f5601d != null) {
                c0529y.m1242d(this.f5603f);
            }
            View view2 = (View) c0529y.f1930a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f5602e = true;
    }
}
