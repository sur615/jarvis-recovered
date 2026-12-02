package p187z;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* renamed from: z.p */
/* loaded from: classes.dex */
public final class C2392p extends View {

    /* renamed from: b */
    public boolean f8051b;

    public C2392p(Context context) {
        super(context);
        this.f8051b = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i3) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z2) {
        this.f8051b = z2;
    }

    public void setGuidelineBegin(int i) {
        C2381e c2381e = (C2381e) getLayoutParams();
        if (this.f8051b && c2381e.f7876a == i) {
            return;
        }
        c2381e.f7876a = i;
        setLayoutParams(c2381e);
    }

    public void setGuidelineEnd(int i) {
        C2381e c2381e = (C2381e) getLayoutParams();
        if (this.f8051b && c2381e.f7878b == i) {
            return;
        }
        c2381e.f7878b = i;
        setLayoutParams(c2381e);
    }

    public void setGuidelinePercent(float f3) {
        C2381e c2381e = (C2381e) getLayoutParams();
        if (this.f8051b && c2381e.f7880c == f3) {
            return;
        }
        c2381e.f7880c = f3;
        setLayoutParams(c2381e);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}
