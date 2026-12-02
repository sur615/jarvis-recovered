package p138m;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.jarvis.assistant.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import p084X0.ViewOnAttachStateChangeListenerC0890l;
import p135l0.C1606d;
import p141n.AbstractC1774G0;
import p141n.AbstractC1776H0;
import p141n.C1780J0;
import p141n.C1855r0;
import p141n.C1870z;

/* renamed from: m.g */
/* loaded from: classes.dex */
public final class ViewOnKeyListenerC1662g extends AbstractC1676u implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: A */
    public boolean f6002A;

    /* renamed from: c */
    public final Context f6003c;

    /* renamed from: d */
    public final int f6004d;

    /* renamed from: e */
    public final int f6005e;

    /* renamed from: f */
    public final boolean f6006f;

    /* renamed from: g */
    public final Handler f6007g;

    /* renamed from: k */
    public final ViewOnAttachStateChangeListenerC0890l f6011k;

    /* renamed from: l */
    public final C1606d f6012l;

    /* renamed from: o */
    public View f6015o;

    /* renamed from: p */
    public View f6016p;

    /* renamed from: q */
    public int f6017q;

    /* renamed from: r */
    public boolean f6018r;

    /* renamed from: s */
    public boolean f6019s;

    /* renamed from: t */
    public int f6020t;

    /* renamed from: u */
    public int f6021u;

    /* renamed from: w */
    public boolean f6023w;

    /* renamed from: x */
    public InterfaceC1679x f6024x;

    /* renamed from: y */
    public ViewTreeObserver f6025y;

    /* renamed from: z */
    public C1677v f6026z;

    /* renamed from: h */
    public final ArrayList f6008h = new ArrayList();

    /* renamed from: i */
    public final ArrayList f6009i = new ArrayList();

    /* renamed from: j */
    public final ViewTreeObserverOnGlobalLayoutListenerC1659d f6010j = new ViewTreeObserverOnGlobalLayoutListenerC1659d(0, this);

    /* renamed from: m */
    public int f6013m = 0;

    /* renamed from: n */
    public int f6014n = 0;

    /* renamed from: v */
    public boolean f6022v = false;

    public ViewOnKeyListenerC1662g(Context context, View view, int i, boolean z2) {
        int i3 = 2;
        this.f6011k = new ViewOnAttachStateChangeListenerC0890l(i3, this);
        this.f6012l = new C1606d(i3, this);
        this.f6003c = context;
        this.f6015o = view;
        this.f6005e = i;
        this.f6006f = z2;
        this.f6017q = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f6004d = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f6007g = new Handler();
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: a */
    public final void mo3720a(MenuC1668m menuC1668m, boolean z2) {
        ArrayList arrayList = this.f6009i;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (menuC1668m == ((C1661f) arrayList.get(i)).f6000b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i3 = i + 1;
        if (i3 < arrayList.size()) {
            ((C1661f) arrayList.get(i3)).f6000b.m3755c(false);
        }
        C1661f c1661f = (C1661f) arrayList.remove(i);
        c1661f.f6000b.m3762r(this);
        boolean z3 = this.f6002A;
        C1780J0 c1780j0 = c1661f.f5999a;
        if (z3) {
            AbstractC1774G0.m4018b(c1780j0.f6182A, null);
            c1780j0.f6182A.setAnimationStyle(0);
        }
        c1780j0.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f6017q = ((C1661f) arrayList.get(size2 - 1)).f6001c;
        } else {
            this.f6017q = this.f6015o.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z2) {
                ((C1661f) arrayList.get(0)).f6000b.m3755c(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC1679x interfaceC1679x = this.f6024x;
        if (interfaceC1679x != null) {
            interfaceC1679x.mo3396a(menuC1668m, true);
        }
        ViewTreeObserver viewTreeObserver = this.f6025y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f6025y.removeGlobalOnLayoutListener(this.f6010j);
            }
            this.f6025y = null;
        }
        this.f6016p.removeOnAttachStateChangeListener(this.f6011k);
        this.f6026z.onDismiss();
    }

    @Override // p138m.InterfaceC1653C
    /* renamed from: b */
    public final boolean mo3717b() {
        ArrayList arrayList = this.f6009i;
        return arrayList.size() > 0 && ((C1661f) arrayList.get(0)).f5999a.f6182A.isShowing();
    }

    @Override // p138m.InterfaceC1653C
    public final void dismiss() {
        ArrayList arrayList = this.f6009i;
        int size = arrayList.size();
        if (size > 0) {
            C1661f[] c1661fArr = (C1661f[]) arrayList.toArray(new C1661f[size]);
            for (int i = size - 1; i >= 0; i--) {
                C1661f c1661f = c1661fArr[i];
                if (c1661f.f5999a.f6182A.isShowing()) {
                    c1661f.f5999a.dismiss();
                }
            }
        }
    }

    @Override // p138m.InterfaceC1653C
    /* renamed from: e */
    public final void mo3718e() {
        if (mo3717b()) {
            return;
        }
        ArrayList arrayList = this.f6008h;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m3745v((MenuC1668m) it.next());
        }
        arrayList.clear();
        View view = this.f6015o;
        this.f6016p = view;
        if (view != null) {
            boolean z2 = this.f6025y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f6025y = viewTreeObserver;
            if (z2) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f6010j);
            }
            this.f6016p.addOnAttachStateChangeListener(this.f6011k);
        }
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: f */
    public final boolean mo3721f() {
        return false;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: g */
    public final boolean mo3722g(SubMenuC1655E subMenuC1655E) {
        Iterator it = this.f6009i.iterator();
        while (it.hasNext()) {
            C1661f c1661f = (C1661f) it.next();
            if (subMenuC1655E == c1661f.f6000b) {
                c1661f.f5999a.f6185d.requestFocus();
                return true;
            }
        }
        if (!subMenuC1655E.hasVisibleItems()) {
            return false;
        }
        mo3725l(subMenuC1655E);
        InterfaceC1679x interfaceC1679x = this.f6024x;
        if (interfaceC1679x != null) {
            interfaceC1679x.mo3397b(subMenuC1655E);
        }
        return true;
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: h */
    public final void mo3723h() {
        Iterator it = this.f6009i.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((C1661f) it.next()).f5999a.f6185d.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C1665j) adapter).notifyDataSetChanged();
        }
    }

    @Override // p138m.InterfaceC1680y
    /* renamed from: i */
    public final void mo3724i(InterfaceC1679x interfaceC1679x) {
        this.f6024x = interfaceC1679x;
    }

    @Override // p138m.InterfaceC1653C
    /* renamed from: j */
    public final C1855r0 mo3719j() {
        ArrayList arrayList = this.f6009i;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C1661f) arrayList.get(arrayList.size() - 1)).f5999a.f6185d;
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: l */
    public final void mo3725l(MenuC1668m menuC1668m) {
        menuC1668m.m3754b(this, this.f6003c);
        if (mo3717b()) {
            m3745v(menuC1668m);
        } else {
            this.f6008h.add(menuC1668m);
        }
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: n */
    public final void mo3726n(View view) {
        if (this.f6015o != view) {
            this.f6015o = view;
            this.f6014n = Gravity.getAbsoluteGravity(this.f6013m, view.getLayoutDirection());
        }
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: o */
    public final void mo3727o(boolean z2) {
        this.f6022v = z2;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C1661f c1661f;
        ArrayList arrayList = this.f6009i;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c1661f = null;
                break;
            }
            c1661f = (C1661f) arrayList.get(i);
            if (!c1661f.f5999a.f6182A.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (c1661f != null) {
            c1661f.f6000b.m3755c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: p */
    public final void mo3728p(int i) {
        if (this.f6013m != i) {
            this.f6013m = i;
            this.f6014n = Gravity.getAbsoluteGravity(i, this.f6015o.getLayoutDirection());
        }
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: q */
    public final void mo3729q(int i) {
        this.f6018r = true;
        this.f6020t = i;
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: r */
    public final void mo3730r(PopupWindow.OnDismissListener onDismissListener) {
        this.f6026z = (C1677v) onDismissListener;
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: s */
    public final void mo3731s(boolean z2) {
        this.f6023w = z2;
    }

    @Override // p138m.AbstractC1676u
    /* renamed from: t */
    public final void mo3732t(int i) {
        this.f6019s = true;
        this.f6021u = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x013f, code lost:
    
        if (((r8.getWidth() + r9[0]) + r5) > r11.right) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0141, code lost:
    
        r9 = 0;
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0144, code lost:
    
        r8 = 1;
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x014a, code lost:
    
        if ((r9[0] - r5) < 0) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017a  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3745v(MenuC1668m menuC1668m) {
        C1661f c1661f;
        View view;
        int i;
        int i3;
        MenuItem menuItem;
        C1665j c1665j;
        int i4;
        int firstVisiblePosition;
        Context context = this.f6003c;
        LayoutInflater from = LayoutInflater.from(context);
        C1665j c1665j2 = new C1665j(menuC1668m, from, this.f6006f, R.layout.abc_cascading_menu_item_layout);
        if (!mo3717b() && this.f6022v) {
            c1665j2.f6037c = true;
        } else if (mo3717b()) {
            c1665j2.f6037c = AbstractC1676u.m3774u(menuC1668m);
        }
        int m3773m = AbstractC1676u.m3773m(c1665j2, context, this.f6004d);
        C1780J0 c1780j0 = new C1780J0(context, null, this.f6005e);
        c1780j0.f6227D = this.f6012l;
        c1780j0.f6198q = this;
        c1780j0.f6182A.setOnDismissListener(this);
        c1780j0.f6197p = this.f6015o;
        c1780j0.f6194m = this.f6014n;
        c1780j0.f6207z = true;
        c1780j0.f6182A.setFocusable(true);
        c1780j0.f6182A.setInputMethodMode(2);
        c1780j0.mo4012o(c1665j2);
        c1780j0.m4014r(m3773m);
        c1780j0.f6194m = this.f6014n;
        ArrayList arrayList = this.f6009i;
        if (arrayList.size() > 0) {
            c1661f = (C1661f) arrayList.get(arrayList.size() - 1);
            MenuC1668m menuC1668m2 = c1661f.f6000b;
            int size = menuC1668m2.f6047f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    menuItem = null;
                    break;
                }
                menuItem = menuC1668m2.getItem(i5);
                if (menuItem.hasSubMenu() && menuC1668m == menuItem.getSubMenu()) {
                    break;
                } else {
                    i5++;
                }
            }
            if (menuItem == null) {
                view = null;
            } else {
                C1855r0 c1855r0 = c1661f.f5999a.f6185d;
                ListAdapter adapter = c1855r0.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    c1665j = (C1665j) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c1665j = (C1665j) adapter;
                    i4 = 0;
                }
                int count = c1665j.getCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= count) {
                        i6 = -1;
                        break;
                    } else if (menuItem == c1665j.getItem(i6)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (i6 != -1 && (firstVisiblePosition = (i6 + i4) - c1855r0.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < c1855r0.getChildCount()) {
                    view = c1855r0.getChildAt(firstVisiblePosition);
                }
            }
            if (view == null) {
                int i7 = Build.VERSION.SDK_INT;
                C1870z c1870z = c1780j0.f6182A;
                if (i7 <= 28) {
                    Method method = C1780J0.f6226E;
                    if (method != null) {
                        try {
                            method.invoke(c1870z, Boolean.FALSE);
                        } catch (Exception unused) {
                            Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                        }
                    }
                } else {
                    AbstractC1776H0.m4020a(c1870z, false);
                }
                AbstractC1774G0.m4017a(c1780j0.f6182A, null);
                C1855r0 c1855r02 = ((C1661f) arrayList.get(arrayList.size() - 1)).f5999a.f6185d;
                int[] iArr = new int[2];
                c1855r02.getLocationOnScreen(iArr);
                Rect rect = new Rect();
                this.f6016p.getWindowVisibleDisplayFrame(rect);
                if (this.f6017q == 1) {
                }
                boolean z2 = i3 == i;
                this.f6017q = i3;
                c1780j0.f6197p = view;
                if ((this.f6014n & 5) != 5) {
                    m3773m = z2 ? view.getWidth() : 0 - m3773m;
                } else if (!z2) {
                    m3773m = 0 - view.getWidth();
                }
                c1780j0.f6188g = m3773m;
                c1780j0.f6193l = true;
                c1780j0.f6192k = true;
                c1780j0.m4011n(0);
            } else {
                if (this.f6018r) {
                    c1780j0.f6188g = this.f6020t;
                }
                if (this.f6019s) {
                    c1780j0.m4011n(this.f6021u);
                }
                Rect rect2 = this.f6108b;
                c1780j0.f6206y = rect2 != null ? new Rect(rect2) : null;
            }
            arrayList.add(new C1661f(c1780j0, menuC1668m, this.f6017q));
            c1780j0.mo3718e();
            C1855r0 c1855r03 = c1780j0.f6185d;
            c1855r03.setOnKeyListener(this);
            if (c1661f == null || !this.f6023w || menuC1668m.f6054m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c1855r03, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(menuC1668m.f6054m);
            c1855r03.addHeaderView(frameLayout, null, false);
            c1780j0.mo3718e();
            return;
        }
        c1661f = null;
        view = null;
        if (view == null) {
        }
        arrayList.add(new C1661f(c1780j0, menuC1668m, this.f6017q));
        c1780j0.mo3718e();
        C1855r0 c1855r032 = c1780j0.f6185d;
        c1855r032.setOnKeyListener(this);
        if (c1661f == null) {
        }
    }
}
