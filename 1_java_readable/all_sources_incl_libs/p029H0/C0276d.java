package p029H0;

import com.google.android.material.carousel.CarouselLayoutManager;

/* renamed from: H0.d */
/* loaded from: classes.dex */
public final class C0276d {

    /* renamed from: a */
    public final int f983a;

    /* renamed from: b */
    public final /* synthetic */ int f984b;

    /* renamed from: c */
    public final /* synthetic */ CarouselLayoutManager f985c;

    public C0276d(int i) {
        this.f983a = i;
    }

    /* renamed from: a */
    public final int m697a() {
        switch (this.f984b) {
            case 0:
                return 0;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f985c;
                if (carouselLayoutManager.m2588D0()) {
                    return carouselLayoutManager.f5691n;
                }
                return 0;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0276d(CarouselLayoutManager carouselLayoutManager, int i) {
        this(1);
        this.f984b = i;
        switch (i) {
            case 1:
                this.f985c = carouselLayoutManager;
                this(0);
                break;
            default:
                this.f985c = carouselLayoutManager;
                break;
        }
    }
}
