package p120h;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.jarvis.assistant.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import p004B.C0040j;
import p019E2.C0197c;
import p055P.AbstractC0508C;
import p055P.AbstractC0521P;
import p055P.C0529Y;
import p077V.AbstractC0787l;
import p134l.AbstractC1562a;
import p134l.AbstractC1572k;
import p134l.AbstractC1573l;
import p134l.AbstractC1574m;
import p134l.C1564c;
import p134l.C1565d;
import p138m.MenuC1668m;
import p161s.C2021k;

/* renamed from: h.w */
/* loaded from: classes.dex */
public final class WindowCallbackC1444w implements Window.Callback {

    /* renamed from: b */
    public final Window.Callback f5353b;

    /* renamed from: c */
    public boolean f5354c;

    /* renamed from: d */
    public boolean f5355d;

    /* renamed from: e */
    public boolean f5356e;

    /* renamed from: f */
    public final /* synthetic */ LayoutInflaterFactory2C1409B f5357f;

    public WindowCallbackC1444w(LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B, Window.Callback callback) {
        this.f5357f = layoutInflaterFactory2C1409B;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f5353b = callback;
    }

    /* renamed from: a */
    public final void m3407a(Window.Callback callback) {
        try {
            this.f5354c = true;
            callback.onContentChanged();
        } finally {
            this.f5354c = false;
        }
    }

    /* renamed from: b */
    public final boolean m3408b(int i, Menu menu) {
        return this.f5353b.onMenuOpened(i, menu);
    }

    /* renamed from: c */
    public final void m3409c(int i, Menu menu) {
        this.f5353b.onPanelClosed(i, menu);
    }

    /* renamed from: d */
    public final void m3410d(List list, Menu menu, int i) {
        AbstractC1573l.m3527a(this.f5353b, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f5353b.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z2 = this.f5355d;
        Window.Callback callback = this.f5353b;
        return z2 ? callback.dispatchKeyEvent(keyEvent) : this.f5357f.m3344t(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
    
        if (r7 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0039, code lost:
    
        if (r0 != false) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        boolean z2;
        MenuC1668m menuC1668m;
        boolean performShortcut;
        if (this.f5353b.dispatchKeyShortcutEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = this.f5357f;
        layoutInflaterFactory2C1409B.m3350z();
        C1421N c1421n = layoutInflaterFactory2C1409B.f5202p;
        if (c1421n != null) {
            C1420M c1420m = c1421n.f5256o;
            if (c1420m == null || (menuC1668m = c1420m.f5238e) == null) {
                performShortcut = false;
            } else {
                menuC1668m.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                performShortcut = menuC1668m.performShortcut(keyCode, keyEvent, 0);
            }
        }
        C1408A c1408a = layoutInflaterFactory2C1409B.f5176N;
        if (c1408a == null || !layoutInflaterFactory2C1409B.m3325E(c1408a, keyEvent.getKeyCode(), keyEvent)) {
            if (layoutInflaterFactory2C1409B.f5176N == null) {
                C1408A m3349y = layoutInflaterFactory2C1409B.m3349y(0);
                layoutInflaterFactory2C1409B.m3326F(m3349y, keyEvent);
                boolean m3325E = layoutInflaterFactory2C1409B.m3325E(m3349y, keyEvent.getKeyCode(), keyEvent);
                m3349y.f5154k = false;
            }
            z2 = false;
            return !z2;
        }
        C1408A c1408a2 = layoutInflaterFactory2C1409B.f5176N;
        if (c1408a2 != null) {
            c1408a2.f5155l = true;
        }
        z2 = true;
        if (!z2) {
        }
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f5353b.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f5353b.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f5353b.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f5353b.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f5353b.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f5353b.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f5354c) {
            this.f5353b.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof MenuC1668m)) {
            return this.f5353b.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.f5353b.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f5353b.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.f5353b.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        m3408b(i, menu);
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = this.f5357f;
        if (i == 108) {
            layoutInflaterFactory2C1409B.m3350z();
            C1421N c1421n = layoutInflaterFactory2C1409B.f5202p;
            if (c1421n != null && true != c1421n.f5259r) {
                c1421n.f5259r = true;
                ArrayList arrayList = c1421n.f5260s;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    throw new ClassCastException();
                }
            }
        } else {
            layoutInflaterFactory2C1409B.getClass();
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.f5356e) {
            this.f5353b.onPanelClosed(i, menu);
            return;
        }
        m3409c(i, menu);
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = this.f5357f;
        if (i != 108) {
            if (i != 0) {
                layoutInflaterFactory2C1409B.getClass();
                return;
            }
            C1408A m3349y = layoutInflaterFactory2C1409B.m3349y(i);
            if (m3349y.f5156m) {
                layoutInflaterFactory2C1409B.m3343r(m3349y, false);
                return;
            }
            return;
        }
        layoutInflaterFactory2C1409B.m3350z();
        C1421N c1421n = layoutInflaterFactory2C1409B.f5202p;
        if (c1421n == null || !c1421n.f5259r) {
            return;
        }
        c1421n.f5259r = false;
        ArrayList arrayList = c1421n.f5260s;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z2) {
        AbstractC1574m.m3528a(this.f5353b, z2);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        MenuC1668m menuC1668m = menu instanceof MenuC1668m ? (MenuC1668m) menu : null;
        if (i == 0 && menuC1668m == null) {
            return false;
        }
        if (menuC1668m != null) {
            menuC1668m.f6065x = true;
        }
        boolean onPreparePanel = this.f5353b.onPreparePanel(i, view, menu);
        if (menuC1668m != null) {
            menuC1668m.f6065x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        MenuC1668m menuC1668m = this.f5357f.m3349y(0).f5151h;
        if (menuC1668m != null) {
            m3410d(list, menuC1668m, i);
        } else {
            m3410d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return AbstractC1572k.m3525a(this.f5353b, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f5353b.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z2) {
        this.f5353b.onWindowFocusChanged(z2);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        ViewGroup viewGroup;
        boolean z2 = false;
        int i3 = 1;
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = this.f5357f;
        layoutInflaterFactory2C1409B.getClass();
        if (i != 0) {
            return AbstractC1572k.m3526b(this.f5353b, callback, i);
        }
        Context context = layoutInflaterFactory2C1409B.f5198l;
        C0040j c0040j = new C0040j();
        c0040j.f120e = context;
        c0040j.f117b = callback;
        c0040j.f119d = new ArrayList();
        c0040j.f118c = new C2021k();
        AbstractC1562a abstractC1562a = layoutInflaterFactory2C1409B.f5208v;
        if (abstractC1562a != null) {
            abstractC1562a.mo3357a();
        }
        C0197c c0197c = new C0197c(layoutInflaterFactory2C1409B, c0040j, 13, z2);
        layoutInflaterFactory2C1409B.m3350z();
        C1421N c1421n = layoutInflaterFactory2C1409B.f5202p;
        if (c1421n != null) {
            C1420M c1420m = c1421n.f5256o;
            if (c1420m != null) {
                c1420m.mo3357a();
            }
            c1421n.f5250i.setHideOnContentScrollEnabled(false);
            c1421n.f5253l.m2105e();
            C1420M c1420m2 = new C1420M(c1421n, c1421n.f5253l.getContext(), c0197c);
            MenuC1668m menuC1668m = c1420m2.f5238e;
            menuC1668m.m3767w();
            try {
                if (((C0040j) c1420m2.f5239f.f709c).m160z(c1420m2, menuC1668m)) {
                    c1421n.f5256o = c1420m2;
                    c1420m2.mo3363h();
                    c1421n.f5253l.m2103c(c1420m2);
                    c1421n.m3371e0(true);
                } else {
                    c1420m2 = null;
                }
                layoutInflaterFactory2C1409B.f5208v = c1420m2;
            } finally {
                menuC1668m.m3766v();
            }
        }
        if (layoutInflaterFactory2C1409B.f5208v == null) {
            C0529Y c0529y = layoutInflaterFactory2C1409B.f5212z;
            if (c0529y != null) {
                c0529y.m1240b();
            }
            AbstractC1562a abstractC1562a2 = layoutInflaterFactory2C1409B.f5208v;
            if (abstractC1562a2 != null) {
                abstractC1562a2.mo3357a();
            }
            if (layoutInflaterFactory2C1409B.f5209w == null) {
                boolean z3 = layoutInflaterFactory2C1409B.f5172J;
                Context context2 = layoutInflaterFactory2C1409B.f5198l;
                if (z3) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context2.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context2.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        C1564c c1564c = new C1564c(context2, 0);
                        c1564c.getTheme().setTo(newTheme);
                        context2 = c1564c;
                    }
                    layoutInflaterFactory2C1409B.f5209w = new ActionBarContextView(context2, null);
                    PopupWindow popupWindow = new PopupWindow(context2, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    layoutInflaterFactory2C1409B.f5210x = popupWindow;
                    AbstractC0787l.m1689d(popupWindow, 2);
                    layoutInflaterFactory2C1409B.f5210x.setContentView(layoutInflaterFactory2C1409B.f5209w);
                    layoutInflaterFactory2C1409B.f5210x.setWidth(-1);
                    context2.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    layoutInflaterFactory2C1409B.f5209w.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context2.getResources().getDisplayMetrics()));
                    layoutInflaterFactory2C1409B.f5210x.setHeight(-2);
                    layoutInflaterFactory2C1409B.f5211y = new RunnableC1438q(layoutInflaterFactory2C1409B, i3);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) layoutInflaterFactory2C1409B.f5164B.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        layoutInflaterFactory2C1409B.m3350z();
                        C1421N c1421n2 = layoutInflaterFactory2C1409B.f5202p;
                        Context m3372f0 = c1421n2 != null ? c1421n2.m3372f0() : null;
                        if (m3372f0 != null) {
                            context2 = m3372f0;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context2));
                        layoutInflaterFactory2C1409B.f5209w = (ActionBarContextView) viewStubCompat.m2146a();
                    }
                }
            }
            if (layoutInflaterFactory2C1409B.f5209w != null) {
                C0529Y c0529y2 = layoutInflaterFactory2C1409B.f5212z;
                if (c0529y2 != null) {
                    c0529y2.m1240b();
                }
                layoutInflaterFactory2C1409B.f5209w.m2105e();
                Context context3 = layoutInflaterFactory2C1409B.f5209w.getContext();
                ActionBarContextView actionBarContextView = layoutInflaterFactory2C1409B.f5209w;
                C1565d c1565d = new C1565d();
                c1565d.f5546d = context3;
                c1565d.f5547e = actionBarContextView;
                c1565d.f5548f = c0197c;
                MenuC1668m menuC1668m2 = new MenuC1668m(actionBarContextView.getContext());
                menuC1668m2.f6053l = 1;
                c1565d.f5551i = menuC1668m2;
                menuC1668m2.f6046e = c1565d;
                if (((C0040j) c0197c.f709c).m160z(c1565d, menuC1668m2)) {
                    c1565d.mo3363h();
                    layoutInflaterFactory2C1409B.f5209w.m2103c(c1565d);
                    layoutInflaterFactory2C1409B.f5208v = c1565d;
                    if (layoutInflaterFactory2C1409B.f5163A && (viewGroup = layoutInflaterFactory2C1409B.f5164B) != null && viewGroup.isLaidOut()) {
                        layoutInflaterFactory2C1409B.f5209w.setAlpha(0.0f);
                        C0529Y m1213a = AbstractC0521P.m1213a(layoutInflaterFactory2C1409B.f5209w);
                        m1213a.m1239a(1.0f);
                        layoutInflaterFactory2C1409B.f5212z = m1213a;
                        m1213a.m1242d(new C1440s(i3, layoutInflaterFactory2C1409B));
                    } else {
                        layoutInflaterFactory2C1409B.f5209w.setAlpha(1.0f);
                        layoutInflaterFactory2C1409B.f5209w.setVisibility(0);
                        if (layoutInflaterFactory2C1409B.f5209w.getParent() instanceof View) {
                            View view = (View) layoutInflaterFactory2C1409B.f5209w.getParent();
                            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                            AbstractC0508C.m1141c(view);
                        }
                    }
                    if (layoutInflaterFactory2C1409B.f5210x != null) {
                        layoutInflaterFactory2C1409B.f5199m.getDecorView().post(layoutInflaterFactory2C1409B.f5211y);
                    }
                } else {
                    layoutInflaterFactory2C1409B.f5208v = null;
                }
            }
            layoutInflaterFactory2C1409B.m3328H();
            layoutInflaterFactory2C1409B.f5208v = layoutInflaterFactory2C1409B.f5208v;
        }
        layoutInflaterFactory2C1409B.m3328H();
        AbstractC1562a abstractC1562a3 = layoutInflaterFactory2C1409B.f5208v;
        if (abstractC1562a3 != null) {
            return c0040j.m149n(abstractC1562a3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f5353b.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
