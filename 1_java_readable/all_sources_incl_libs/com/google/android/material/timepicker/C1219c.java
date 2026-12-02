package com.google.android.material.timepicker;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.jarvis.assistant.R;
import p055P.C0533b;
import p059Q.C0614d;
import p059Q.C0619i;

/* renamed from: com.google.android.material.timepicker.c */
/* loaded from: classes.dex */
public final class C1219c extends C0533b {

    /* renamed from: d */
    public final /* synthetic */ ClockFaceView f4436d;

    public C1219c(ClockFaceView clockFaceView) {
        this.f4436d = clockFaceView;
    }

    @Override // p055P.C0533b
    /* renamed from: d */
    public final void mo429d(View view, C0619i c0619i) {
        View.AccessibilityDelegate accessibilityDelegate = this.f1933a;
        AccessibilityNodeInfo accessibilityNodeInfo = c0619i.f2147a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        int intValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (intValue > 0) {
            accessibilityNodeInfo.setTraversalAfter((View) this.f4436d.f4404A.get(intValue - 1));
        }
        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, intValue, 1, false, view.isSelected()));
        accessibilityNodeInfo.setClickable(true);
        c0619i.m1427b(C0614d.f2135e);
    }

    @Override // p055P.C0533b
    /* renamed from: g */
    public final boolean mo430g(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.mo430g(view, i, bundle);
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        ClockFaceView clockFaceView = this.f4436d;
        view.getHitRect(clockFaceView.f4416x);
        float centerX = clockFaceView.f4416x.centerX();
        float centerY = clockFaceView.f4416x.centerY();
        clockFaceView.f4415w.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, centerX, centerY, 0));
        clockFaceView.f4415w.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 1, centerX, centerY, 0));
        return true;
    }
}
