package p029H0;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.jarvis.assistant.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p024G.AbstractC0226a;
import p135l0.AbstractC1592S;

/* renamed from: H0.c */
/* loaded from: classes.dex */
public final class C0275c extends AbstractC1592S {

    /* renamed from: a */
    public final Paint f981a;

    /* renamed from: b */
    public final List f982b;

    public C0275c() {
        Paint paint = new Paint();
        this.f981a = paint;
        this.f982b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // p135l0.AbstractC1592S
    /* renamed from: b */
    public final void mo696b(Canvas canvas, RecyclerView recyclerView) {
        int i;
        int i3;
        int m3579E;
        int m3580F;
        Paint paint = this.f981a;
        paint.setStrokeWidth(recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width));
        Iterator it = this.f982b.iterator();
        while (it.hasNext()) {
            ((AbstractC0277e) it.next()).getClass();
            paint.setColor(AbstractC0226a.m542b(-65281, -16776961, 0.0f));
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).m2587C0()) {
                C0276d c0276d = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f4154q;
                switch (c0276d.f984b) {
                    case 0:
                        i = 0;
                        break;
                    default:
                        i = c0276d.f985c.m3581G();
                        break;
                }
                float f3 = i;
                C0276d c0276d2 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f4154q;
                switch (c0276d2.f984b) {
                    case 0:
                        i3 = c0276d2.f985c.f5692o;
                        break;
                    default:
                        CarouselLayoutManager carouselLayoutManager = c0276d2.f985c;
                        i3 = carouselLayoutManager.f5692o - carouselLayoutManager.m3578D();
                        break;
                }
                canvas.drawLine(0.0f, f3, 0.0f, i3, paint);
            } else {
                C0276d c0276d3 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f4154q;
                switch (c0276d3.f984b) {
                    case 0:
                        m3579E = c0276d3.f985c.m3579E();
                        break;
                    default:
                        m3579E = 0;
                        break;
                }
                float f4 = m3579E;
                C0276d c0276d4 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f4154q;
                switch (c0276d4.f984b) {
                    case 0:
                        CarouselLayoutManager carouselLayoutManager2 = c0276d4.f985c;
                        m3580F = carouselLayoutManager2.f5691n - carouselLayoutManager2.m3580F();
                        break;
                    default:
                        m3580F = c0276d4.f985c.f5691n;
                        break;
                }
                canvas.drawLine(f4, 0.0f, m3580F, 0.0f, paint);
            }
        }
    }
}
