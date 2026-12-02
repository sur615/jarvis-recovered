package p169u0;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import p009C0.C0079a;
import p020F.AbstractC0199b;
import p020F.AbstractC0207j;
import p020F.AbstractC0214q;
import p028H.AbstractC0265a;
import p040K2.AbstractC0407d;
import p161s.C2012b;

/* renamed from: u0.f */
/* loaded from: classes.dex */
public final class C2186f extends AbstractC2187g implements Animatable {

    /* renamed from: d */
    public final Context f7171d;

    /* renamed from: e */
    public C0079a f7172e = null;

    /* renamed from: f */
    public ArrayList f7173f = null;

    /* renamed from: g */
    public final C2183c f7174g = new C2183c(this);

    /* renamed from: c */
    public final C2184d f7170c = new C2184d();

    public C2186f(Context context) {
        this.f7171d = context;
    }

    @Override // p169u0.AbstractC2187g, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            AbstractC0265a.m668a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            return AbstractC0265a.m669b(drawable);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        C2184d c2184d = this.f7170c;
        c2184d.f7165a.draw(canvas);
        if (c2184d.f7166b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f7175b;
        return drawable != null ? drawable.getAlpha() : this.f7170c.f7165a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f7170c.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f7175b;
        return drawable != null ? AbstractC0265a.m670c(drawable) : this.f7170c.f7165a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f7175b != null) {
            return new C2185e(this.f7175b.getConstantState());
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f7175b;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f7170c.f7165a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f7175b;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f7170c.f7165a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f7175b;
        return drawable != null ? drawable.getOpacity() : this.f7170c.f7165a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        C2184d c2184d;
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            AbstractC0265a.m671d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            c2184d = this.f7170c;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray m500f = AbstractC0199b.m500f(resources, theme, attributeSet, AbstractC2181a.f7161e);
                    int resourceId = m500f.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C2196p c2196p = new C2196p();
                        ThreadLocal threadLocal = AbstractC0214q.f751a;
                        c2196p.f7175b = AbstractC0207j.m517a(resources, resourceId, theme);
                        new C2195o(c2196p.f7175b.getConstantState());
                        c2196p.f7235g = false;
                        c2196p.setCallback(this.f7174g);
                        C2196p c2196p2 = c2184d.f7165a;
                        if (c2196p2 != null) {
                            c2196p2.setCallback(null);
                        }
                        c2184d.f7165a = c2196p;
                    }
                    m500f.recycle();
                } else if ("target".equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, AbstractC2181a.f7162f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f7171d;
                        if (context == null) {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        Animator loadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        loadAnimator.setTarget(c2184d.f7165a.f7231c.f7218b.f7216o.getOrDefault(string, null));
                        if (c2184d.f7167c == null) {
                            c2184d.f7167c = new ArrayList();
                            c2184d.f7168d = new C2012b();
                        }
                        c2184d.f7167c.add(loadAnimator);
                        c2184d.f7168d.put(loadAnimator, string);
                    }
                    obtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (c2184d.f7166b == null) {
            c2184d.f7166b = new AnimatorSet();
        }
        c2184d.f7166b.playTogether(c2184d.f7167c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f7175b;
        return drawable != null ? drawable.isAutoMirrored() : this.f7170c.f7165a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f7175b;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f7170c.f7166b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f7175b;
        return drawable != null ? drawable.isStateful() : this.f7170c.f7165a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f7170c.f7165a.setBounds(rect);
        }
    }

    @Override // p169u0.AbstractC2187g, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        Drawable drawable = this.f7175b;
        return drawable != null ? drawable.setLevel(i) : this.f7170c.f7165a.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f7175b;
        return drawable != null ? drawable.setState(iArr) : this.f7170c.f7165a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f7170c.f7165a.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z2) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.setAutoMirrored(z2);
        } else {
            this.f7170c.f7165a.setAutoMirrored(z2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f7170c.f7165a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            AbstractC0407d.m884n0(drawable, i);
        } else {
            this.f7170c.f7165a.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            AbstractC0265a.m675h(drawable, colorStateList);
        } else {
            this.f7170c.f7165a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            AbstractC0265a.m676i(drawable, mode);
        } else {
            this.f7170c.f7165a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z2, boolean z3) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            return drawable.setVisible(z2, z3);
        }
        this.f7170c.f7165a.setVisible(z2, z3);
        return super.setVisible(z2, z3);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        C2184d c2184d = this.f7170c;
        if (c2184d.f7166b.isStarted()) {
            return;
        }
        c2184d.f7166b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f7170c.f7166b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
