package p120h;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
import p019E2.C0197c;
import p040K2.AbstractC0407d;
import p055P.AbstractC0508C;
import p055P.AbstractC0521P;

/* renamed from: h.s */
/* loaded from: classes.dex */
public final class C1440s extends AbstractC0407d {

    /* renamed from: f */
    public final /* synthetic */ int f5351f;

    /* renamed from: g */
    public final /* synthetic */ Object f5352g;

    public /* synthetic */ C1440s(int i, Object obj) {
        this.f5351f = i;
        this.f5352g = obj;
    }

    @Override // p055P.InterfaceC0530Z
    /* renamed from: a */
    public final void mo1244a() {
        Object obj = this.f5352g;
        switch (this.f5351f) {
            case 0:
                RunnableC1438q runnableC1438q = (RunnableC1438q) obj;
                runnableC1438q.f5348c.f5209w.setAlpha(1.0f);
                LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = runnableC1438q.f5348c;
                layoutInflaterFactory2C1409B.f5212z.m1242d(null);
                layoutInflaterFactory2C1409B.f5212z = null;
                break;
            case 1:
                LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B2 = (LayoutInflaterFactory2C1409B) obj;
                layoutInflaterFactory2C1409B2.f5209w.setAlpha(1.0f);
                layoutInflaterFactory2C1409B2.f5212z.m1242d(null);
                layoutInflaterFactory2C1409B2.f5212z = null;
                break;
            default:
                C0197c c0197c = (C0197c) obj;
                ((LayoutInflaterFactory2C1409B) c0197c.f710d).f5209w.setVisibility(8);
                LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B3 = (LayoutInflaterFactory2C1409B) c0197c.f710d;
                PopupWindow popupWindow = layoutInflaterFactory2C1409B3.f5210x;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflaterFactory2C1409B3.f5209w.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C1409B3.f5209w.getParent();
                    WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                    AbstractC0508C.m1141c(view);
                }
                layoutInflaterFactory2C1409B3.f5209w.m2105e();
                layoutInflaterFactory2C1409B3.f5212z.m1242d(null);
                layoutInflaterFactory2C1409B3.f5212z = null;
                ViewGroup viewGroup = layoutInflaterFactory2C1409B3.f5164B;
                WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
                AbstractC0508C.m1141c(viewGroup);
                break;
        }
    }

    @Override // p040K2.AbstractC0407d, p055P.InterfaceC0530Z
    /* renamed from: c */
    public void mo912c() {
        Object obj = this.f5352g;
        switch (this.f5351f) {
            case 0:
                ((RunnableC1438q) obj).f5348c.f5209w.setVisibility(0);
                break;
            case 1:
                LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = (LayoutInflaterFactory2C1409B) obj;
                layoutInflaterFactory2C1409B.f5209w.setVisibility(0);
                if (layoutInflaterFactory2C1409B.f5209w.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C1409B.f5209w.getParent();
                    WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                    AbstractC0508C.m1141c(view);
                    break;
                }
                break;
        }
    }
}
