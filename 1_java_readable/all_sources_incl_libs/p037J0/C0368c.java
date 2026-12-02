package p037J0;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;

/* renamed from: J0.c */
/* loaded from: classes.dex */
public final class C0368c extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ Chip f1250a;

    public C0368c(Chip chip) {
        this.f1250a = chip;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        C0371f c0371f = this.f1250a.f4159f;
        if (c0371f != null) {
            c0371f.getOutline(outline);
        } else {
            outline.setAlpha(0.0f);
        }
    }
}
