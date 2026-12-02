package p138m;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
import p134l.InterfaceC1563b;

/* renamed from: m.q */
/* loaded from: classes.dex */
public final class C1672q extends FrameLayout implements InterfaceC1563b {

    /* renamed from: b */
    public final CollapsibleActionView f6101b;

    /* JADX WARN: Multi-variable type inference failed */
    public C1672q(View view) {
        super(view.getContext());
        this.f6101b = (CollapsibleActionView) view;
        addView(view);
    }
}
