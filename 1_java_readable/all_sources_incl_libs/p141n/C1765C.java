package p141n;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import com.jarvis.assistant.R;

/* renamed from: n.C */
/* loaded from: classes.dex */
public final class C1765C extends RatingBar {

    /* renamed from: b */
    public final C1761A f6176b;

    public C1765C(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.ratingBarStyle);
        AbstractC1795R0.m4043a(this, getContext());
        C1761A c1761a = new C1761A(this);
        this.f6176b = c1761a;
        c1761a.mo4000b(attributeSet, R.attr.ratingBarStyle);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i, int i3) {
        super.onMeasure(i, i3);
        Bitmap bitmap = (Bitmap) this.f6176b.f6168c;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }
}
