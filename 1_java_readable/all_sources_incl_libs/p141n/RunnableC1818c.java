package p141n;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* renamed from: n.c */
/* loaded from: classes.dex */
public final class RunnableC1818c implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f6312b;

    /* renamed from: c */
    public final /* synthetic */ ActionBarOverlayLayout f6313c;

    public /* synthetic */ RunnableC1818c(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.f6312b = i;
        this.f6313c = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6312b) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f6313c;
                actionBarOverlayLayout.m2109h();
                actionBarOverlayLayout.f3352x = actionBarOverlayLayout.f3333e.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f3353y);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f6313c;
                actionBarOverlayLayout2.m2109h();
                actionBarOverlayLayout2.f3352x = actionBarOverlayLayout2.f3333e.animate().translationY(-actionBarOverlayLayout2.f3333e.getHeight()).setListener(actionBarOverlayLayout2.f3353y);
                break;
        }
    }
}
