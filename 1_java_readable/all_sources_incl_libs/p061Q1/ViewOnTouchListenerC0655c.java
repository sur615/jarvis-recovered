package p061Q1;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import p084X0.C0887i;

/* renamed from: Q1.c */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnTouchListenerC0655c implements View.OnTouchListener {

    /* renamed from: b */
    public final /* synthetic */ int f2226b;

    /* renamed from: c */
    public final /* synthetic */ Object f2227c;

    public /* synthetic */ ViewOnTouchListenerC0655c(int i, Object obj) {
        this.f2226b = i;
        this.f2227c = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f2226b) {
            case 0:
                ((GestureDetector) this.f2227c).onTouchEvent(motionEvent);
                return view.onTouchEvent(motionEvent);
            default:
                C0887i c0887i = (C0887i) this.f2227c;
                c0887i.getClass();
                if (motionEvent.getAction() == 1) {
                    long currentTimeMillis = System.currentTimeMillis() - c0887i.f2957o;
                    if (currentTimeMillis < 0 || currentTimeMillis > 300) {
                        c0887i.f2955m = false;
                    }
                    c0887i.m1804u();
                    c0887i.f2955m = true;
                    c0887i.f2957o = System.currentTimeMillis();
                }
                return false;
        }
    }
}
