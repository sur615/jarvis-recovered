package p141n;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.jarvis.assistant.R;

/* renamed from: n.E */
/* loaded from: classes.dex */
public final class C1769E extends SeekBar {

    /* renamed from: b */
    public final C1771F f6179b;

    public C1769E(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        AbstractC1795R0.m4043a(this, getContext());
        C1771F c1771f = new C1771F(this);
        this.f6179b = c1771f;
        c1771f.mo4000b(attributeSet, R.attr.seekBarStyle);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1771F c1771f = this.f6179b;
        Drawable drawable = c1771f.f6209f;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        C1769E c1769e = c1771f.f6208e;
        if (drawable.setState(c1769e.getDrawableState())) {
            c1769e.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f6179b.f6209f;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f6179b.m4016g(canvas);
    }
}
