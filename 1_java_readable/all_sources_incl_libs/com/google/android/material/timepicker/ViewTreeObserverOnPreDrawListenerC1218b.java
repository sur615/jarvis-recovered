package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* renamed from: com.google.android.material.timepicker.b */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC1218b implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: b */
    public final /* synthetic */ ClockFaceView f4435b;

    public ViewTreeObserverOnPreDrawListenerC1218b(ClockFaceView clockFaceView) {
        this.f4435b = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f4435b;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f4415w.f4422e) - clockFaceView.f4408E;
        if (height != clockFaceView.f4438u) {
            clockFaceView.f4438u = height;
            clockFaceView.mo2666l();
            int i = clockFaceView.f4438u;
            ClockHandView clockHandView = clockFaceView.f4415w;
            clockHandView.f4430m = i;
            clockHandView.invalidate();
        }
        return true;
    }
}
