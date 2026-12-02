package com.google.android.material.timepicker;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;

/* renamed from: com.google.android.material.timepicker.i */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC1225i implements View.OnTouchListener {

    /* renamed from: b */
    public final /* synthetic */ GestureDetector f4443b;

    public ViewOnTouchListenerC1225i(GestureDetector gestureDetector) {
        this.f4443b = gestureDetector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (((Checkable) view).isChecked()) {
            return this.f4443b.onTouchEvent(motionEvent);
        }
        return false;
    }
}
