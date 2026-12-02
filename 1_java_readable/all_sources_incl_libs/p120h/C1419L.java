package p120h;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
import p019E2.C0197c;
import p040K2.AbstractC0407d;
import p055P.AbstractC0508C;
import p055P.AbstractC0521P;

/* renamed from: h.L */
/* loaded from: classes.dex */
public final class C1419L extends AbstractC0407d {

    /* renamed from: f */
    public final /* synthetic */ int f5235f;

    /* renamed from: g */
    public final /* synthetic */ C1421N f5236g;

    public /* synthetic */ C1419L(C1421N c1421n, int i) {
        this.f5235f = i;
        this.f5236g = c1421n;
    }

    @Override // p055P.InterfaceC0530Z
    /* renamed from: a */
    public final void mo1244a() {
        View view;
        C1421N c1421n = this.f5236g;
        switch (this.f5235f) {
            case 0:
                if (c1421n.f5262u && (view = c1421n.f5254m) != null) {
                    view.setTranslationY(0.0f);
                    c1421n.f5251j.setTranslationY(0.0f);
                }
                c1421n.f5251j.setVisibility(8);
                c1421n.f5251j.setTransitioning(false);
                c1421n.f5266y = null;
                C0197c c0197c = c1421n.f5258q;
                if (c0197c != null) {
                    c0197c.m460E(c1421n.f5257p);
                    c1421n.f5257p = null;
                    c1421n.f5258q = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = c1421n.f5250i;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                    AbstractC0508C.m1141c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                c1421n.f5266y = null;
                c1421n.f5251j.requestLayout();
                break;
        }
    }
}
