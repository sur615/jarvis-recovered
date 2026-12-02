package p042L0;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: L0.a */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC0428a implements View.OnTouchListener {

    /* renamed from: b */
    public final Dialog f1499b;

    /* renamed from: c */
    public final int f1500c;

    /* renamed from: d */
    public final int f1501d;

    /* renamed from: e */
    public final int f1502e;

    public ViewOnTouchListenerC0428a(Dialog dialog, Rect rect) {
        this.f1499b = dialog;
        this.f1500c = rect.left;
        this.f1501d = rect.top;
        this.f1502e = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View findViewById = view.findViewById(R.id.content);
        int left = findViewById.getLeft() + this.f1500c;
        int width = findViewById.getWidth() + left;
        if (new RectF(left, findViewById.getTop() + this.f1501d, width, findViewById.getHeight() + r4).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            int i = this.f1502e;
            obtain.setLocation((-i) - 1, (-i) - 1);
        }
        view.performClick();
        return this.f1499b.onTouchEvent(obtain);
    }
}
