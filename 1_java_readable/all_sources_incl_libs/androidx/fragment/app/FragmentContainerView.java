package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p055P.AbstractC0508C;
import p055P.AbstractC0521P;
import p055P.C0574v0;
import p101c0.AbstractC1180a;
import p106d0.AbstractComponentCallbacksC1369t;
import p106d0.C1331C;
import p106d0.C1337I;
import p106d0.C1343O;
import p106d0.C1350a;
import p106d0.C1371v;
import p120h.AbstractActivityC1430i;

/* loaded from: classes.dex */
public final class FragmentContainerView extends FrameLayout {

    /* renamed from: b */
    public final ArrayList f3563b;

    /* renamed from: c */
    public final ArrayList f3564c;

    /* renamed from: d */
    public View.OnApplyWindowInsetsListener f3565d;

    /* renamed from: e */
    public boolean f3566e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        String str;
        AbstractC1547i.m3505e("context", context);
        this.f3563b = new ArrayList();
        this.f3564c = new ArrayList();
        this.f3566e = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1180a.f4013b, 0, 0);
            if (classAttribute == null) {
                classAttribute = obtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            obtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
        }
    }

    /* renamed from: a */
    public final void m2193a(View view) {
        if (this.f3564c.contains(view)) {
            this.f3563b.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        AbstractC1547i.m3505e("child", view);
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof AbstractComponentCallbacksC1369t ? (AbstractComponentCallbacksC1369t) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        C0574v0 c0574v0;
        AbstractC1547i.m3505e("insets", windowInsets);
        C0574v0 m1338g = C0574v0.m1338g(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f3565d;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            AbstractC1547i.m3504d("onApplyWindowInsetsListe…lyWindowInsets(v, insets)", onApplyWindowInsets);
            c0574v0 = C0574v0.m1338g(null, onApplyWindowInsets);
        } else {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            WindowInsets m1343f = m1338g.m1343f();
            if (m1343f != null) {
                WindowInsets m1140b = AbstractC0508C.m1140b(this, m1343f);
                if (!m1140b.equals(m1343f)) {
                    m1338g = C0574v0.m1338g(this, m1140b);
                }
            }
            c0574v0 = m1338g;
        }
        if (!c0574v0.f2018a.mo1324m()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
                WindowInsets m1343f2 = c0574v0.m1343f();
                if (m1343f2 != null) {
                    WindowInsets m1139a = AbstractC0508C.m1139a(childAt, m1343f2);
                    if (!m1139a.equals(m1343f2)) {
                        C0574v0.m1338g(childAt, m1139a);
                    }
                }
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        AbstractC1547i.m3505e("canvas", canvas);
        if (this.f3566e) {
            Iterator it = this.f3563b.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        AbstractC1547i.m3505e("canvas", canvas);
        AbstractC1547i.m3505e("child", view);
        if (this.f3566e) {
            ArrayList arrayList = this.f3563b;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        AbstractC1547i.m3505e("view", view);
        this.f3564c.remove(view);
        if (this.f3563b.remove(view)) {
            this.f3566e = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends AbstractComponentCallbacksC1369t> F getFragment() {
        AbstractActivityC1430i abstractActivityC1430i;
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t;
        C1337I m3383n;
        View view = this;
        while (true) {
            abstractActivityC1430i = null;
            if (view == null) {
                abstractComponentCallbacksC1369t = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            abstractComponentCallbacksC1369t = tag instanceof AbstractComponentCallbacksC1369t ? (AbstractComponentCallbacksC1369t) tag : null;
            if (abstractComponentCallbacksC1369t != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (abstractComponentCallbacksC1369t == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
                if (context instanceof AbstractActivityC1430i) {
                    abstractActivityC1430i = (AbstractActivityC1430i) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (abstractActivityC1430i == null) {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
            m3383n = abstractActivityC1430i.m3383n();
        } else {
            if (!abstractComponentCallbacksC1369t.m3291p()) {
                throw new IllegalStateException("The Fragment " + abstractComponentCallbacksC1369t + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            m3383n = abstractComponentCallbacksC1369t.m3283h();
        }
        return (F) m3383n.m3172B(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        AbstractC1547i.m3505e("insets", windowInsets);
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                AbstractC1547i.m3504d("view", childAt);
                m2193a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        AbstractC1547i.m3505e("view", view);
        m2193a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        AbstractC1547i.m3504d("view", childAt);
        m2193a(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        AbstractC1547i.m3505e("view", view);
        m2193a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i3) {
        int i4 = i + i3;
        for (int i5 = i; i5 < i4; i5++) {
            View childAt = getChildAt(i5);
            AbstractC1547i.m3504d("view", childAt);
            m2193a(childAt);
        }
        super.removeViews(i, i3);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i3) {
        int i4 = i + i3;
        for (int i5 = i; i5 < i4; i5++) {
            View childAt = getChildAt(i5);
            AbstractC1547i.m3504d("view", childAt);
            m2193a(childAt);
        }
        super.removeViewsInLayout(i, i3);
    }

    public final void setDrawDisappearingViewsLast(boolean z2) {
        this.f3566e = z2;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        AbstractC1547i.m3505e("listener", onApplyWindowInsetsListener);
        this.f3565d = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        AbstractC1547i.m3505e("view", view);
        if (view.getParent() == this) {
            this.f3564c.add(view);
        }
        super.startViewTransition(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, C1337I c1337i) {
        super(context, attributeSet);
        View view;
        AbstractC1547i.m3505e("context", context);
        AbstractC1547i.m3505e("attrs", attributeSet);
        AbstractC1547i.m3505e("fm", c1337i);
        this.f3563b = new ArrayList();
        this.f3564c = new ArrayList();
        this.f3566e = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1180a.f4013b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        AbstractComponentCallbacksC1369t m3172B = c1337i.m3172B(id);
        if (classAttribute != null && m3172B == null) {
            if (id == -1) {
                throw new IllegalStateException(AbstractC0087a.m241n("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : GeminiConstants.RELEASE_API_KEY));
            }
            C1331C m3174D = c1337i.m3174D();
            context.getClassLoader();
            AbstractComponentCallbacksC1369t m3164a = m3174D.m3164a(classAttribute);
            AbstractC1547i.m3504d("fm.fragmentFactory.insta…ontext.classLoader, name)", m3164a);
            m3164a.f5016D = true;
            C1371v c1371v = m3164a.f5051t;
            if ((c1371v == null ? null : c1371v.f5060g) != null) {
                m3164a.f5016D = true;
            }
            C1350a c1350a = new C1350a(c1337i);
            c1350a.f4935o = true;
            m3164a.f5017E = this;
            c1350a.m3251e(getId(), m3164a, string, 1);
            if (!c1350a.f4927g) {
                c1350a.f4936p.m3220z(c1350a, true);
            } else {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        Iterator it = c1337i.f4837c.m150o().iterator();
        while (it.hasNext()) {
            C1343O c1343o = (C1343O) it.next();
            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1343o.f4892c;
            if (abstractComponentCallbacksC1369t.f5055x == getId() && (view = abstractComponentCallbacksC1369t.f5018F) != null && view.getParent() == null) {
                abstractComponentCallbacksC1369t.f5017E = this;
                c1343o.m3225b();
            }
        }
    }
}
