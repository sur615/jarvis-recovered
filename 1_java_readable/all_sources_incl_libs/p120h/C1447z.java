package p120h;

import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;
import p040K2.AbstractC0415l;
import p134l.C1564c;

/* renamed from: h.z */
/* loaded from: classes.dex */
public final class C1447z extends ContentFrameLayout {

    /* renamed from: j */
    public final /* synthetic */ LayoutInflaterFactory2C1409B f5363j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1447z(LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B, C1564c c1564c) {
        super(c1564c, null);
        this.f5363j = layoutInflaterFactory2C1409B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f5363j.m3344t(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x3 = (int) motionEvent.getX();
            int y3 = (int) motionEvent.getY();
            if (x3 < -5 || y3 < -5 || x3 > getWidth() + 5 || y3 > getHeight() + 5) {
                LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = this.f5363j;
                layoutInflaterFactory2C1409B.m3343r(layoutInflaterFactory2C1409B.m3349y(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        setBackgroundDrawable(AbstractC0415l.m962d0(getContext(), i));
    }
}
