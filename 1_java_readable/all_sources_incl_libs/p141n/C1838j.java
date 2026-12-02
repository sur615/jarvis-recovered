package p141n;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.jarvis.assistant.R;
import p028H.AbstractC0265a;
import p138m.C1657b;

/* renamed from: n.j */
/* loaded from: classes.dex */
public final class C1838j extends C1866x implements InterfaceC1842l {

    /* renamed from: e */
    public final /* synthetic */ C1840k f6354e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1838j(C1840k c1840k, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.f6354e = c1840k;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        AbstractC1823d1.m4083a(this, getContentDescription());
        setOnTouchListener(new C1657b(this, this));
    }

    @Override // p141n.InterfaceC1842l
    /* renamed from: a */
    public final boolean mo2092a() {
        return false;
    }

    @Override // p141n.InterfaceC1842l
    /* renamed from: c */
    public final boolean mo2094c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f6354e.m4099l();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i3, int i4, int i5) {
        boolean frame = super.setFrame(i, i3, i4, i5);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int max = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            AbstractC0265a.m673f(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
        }
        return frame;
    }
}
