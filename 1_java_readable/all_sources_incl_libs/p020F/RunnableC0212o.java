package p020F;

import android.R;
import android.app.Activity;
import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* renamed from: F.o */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0212o implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f748b;

    /* renamed from: c */
    public final /* synthetic */ int f749c;

    /* renamed from: d */
    public final /* synthetic */ Object f750d;

    public /* synthetic */ RunnableC0212o(int i, int i3, Object obj) {
        this.f748b = i3;
        this.f750d = obj;
        this.f749c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f748b) {
            case 0:
                ((AbstractC0199b) this.f750d).mo506g(this.f749c);
                break;
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f750d;
                View view = (View) sideSheetBehavior.f4309p.get();
                if (view != null) {
                    sideSheetBehavior.m2633y(view, this.f749c, false);
                    break;
                }
                break;
            default:
                Activity activity = (Activity) this.f750d;
                int i = this.f749c;
                try {
                    View findViewById = activity.findViewById(R.id.content);
                    if (findViewById != null) {
                        findViewById.setBackgroundColor(i);
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }
}
