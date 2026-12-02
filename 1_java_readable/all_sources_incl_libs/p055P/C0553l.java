package p055P;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* renamed from: P.l */
/* loaded from: classes.dex */
public final class C0553l {

    /* renamed from: a */
    public ViewParent f1984a;

    /* renamed from: b */
    public ViewParent f1985b;

    /* renamed from: c */
    public final ViewGroup f1986c;

    /* renamed from: d */
    public boolean f1987d;

    /* renamed from: e */
    public int[] f1988e;

    public C0553l(ViewGroup viewGroup) {
        this.f1986c = viewGroup;
    }

    /* renamed from: a */
    public final boolean m1288a(float f3, float f4, boolean z2) {
        ViewParent m1292e;
        if (!this.f1987d || (m1292e = m1292e(0)) == null) {
            return false;
        }
        try {
            return AbstractC0528X.m1232a(m1292e, this.f1986c, f3, f4, z2);
        } catch (AbstractMethodError e) {
            Log.e("ViewParentCompat", "ViewParent " + m1292e + " does not implement interface method onNestedFling", e);
            return false;
        }
    }

    /* renamed from: b */
    public final boolean m1289b(float f3, float f4) {
        ViewParent m1292e;
        if (!this.f1987d || (m1292e = m1292e(0)) == null) {
            return false;
        }
        try {
            return AbstractC0528X.m1233b(m1292e, this.f1986c, f3, f4);
        } catch (AbstractMethodError e) {
            Log.e("ViewParentCompat", "ViewParent " + m1292e + " does not implement interface method onNestedPreFling", e);
            return false;
        }
    }

    /* renamed from: c */
    public final boolean m1290c(int i, int i3, int[] iArr, int[] iArr2, int i4) {
        ViewParent m1292e;
        int i5;
        int i6;
        int[] iArr3;
        if (!this.f1987d || (m1292e = m1292e(i4)) == null) {
            return false;
        }
        if (i == 0 && i3 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f1986c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i5 = iArr2[0];
            i6 = iArr2[1];
        } else {
            i5 = 0;
            i6 = 0;
        }
        if (iArr == null) {
            if (this.f1988e == null) {
                this.f1988e = new int[2];
            }
            iArr3 = this.f1988e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        if (m1292e instanceof InterfaceC0555m) {
            ((InterfaceC0555m) m1292e).mo1301c(viewGroup, i, i3, iArr3, i4);
        } else if (i4 == 0) {
            try {
                AbstractC0528X.m1234c(m1292e, viewGroup, i, i3, iArr3);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + m1292e + " does not implement interface method onNestedPreScroll", e);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i5;
            iArr2[1] = iArr2[1] - i6;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* renamed from: d */
    public final boolean m1291d(int i, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        ViewParent m1292e;
        int i7;
        int i8;
        int[] iArr3;
        if (!this.f1987d || (m1292e = m1292e(i6)) == null) {
            return false;
        }
        if (i == 0 && i3 == 0 && i4 == 0 && i5 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        ViewGroup viewGroup = this.f1986c;
        if (iArr != null) {
            viewGroup.getLocationInWindow(iArr);
            i7 = iArr[0];
            i8 = iArr[1];
        } else {
            i7 = 0;
            i8 = 0;
        }
        if (iArr2 == null) {
            if (this.f1988e == null) {
                this.f1988e = new int[2];
            }
            int[] iArr4 = this.f1988e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        if (m1292e instanceof InterfaceC0557n) {
            ((InterfaceC0557n) m1292e).mo1305d(viewGroup, i, i3, i4, i5, i6, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i4;
            iArr3[1] = iArr3[1] + i5;
            if (m1292e instanceof InterfaceC0555m) {
                ((InterfaceC0555m) m1292e).mo1302e(viewGroup, i, i3, i4, i5, i6);
            } else if (i6 == 0) {
                try {
                    AbstractC0528X.m1235d(m1292e, viewGroup, i, i3, i4, i5);
                } catch (AbstractMethodError e) {
                    Log.e("ViewParentCompat", "ViewParent " + m1292e + " does not implement interface method onNestedScroll", e);
                }
            }
        }
        if (iArr != null) {
            viewGroup.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i7;
            iArr[1] = iArr[1] - i8;
        }
        return true;
    }

    /* renamed from: e */
    public final ViewParent m1292e(int i) {
        if (i == 0) {
            return this.f1984a;
        }
        if (i != 1) {
            return null;
        }
        return this.f1985b;
    }

    /* renamed from: f */
    public final boolean m1293f(int i) {
        return m1292e(i) != null;
    }

    /* renamed from: g */
    public final boolean m1294g(int i, int i3) {
        boolean m1237f;
        if (m1293f(i3)) {
            return true;
        }
        if (this.f1987d) {
            ViewGroup viewGroup = this.f1986c;
            View view = viewGroup;
            for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
                boolean z2 = parent instanceof InterfaceC0555m;
                if (z2) {
                    m1237f = ((InterfaceC0555m) parent).mo1303f(view, viewGroup, i, i3);
                } else {
                    if (i3 == 0) {
                        try {
                            m1237f = AbstractC0528X.m1237f(parent, view, viewGroup, i);
                        } catch (AbstractMethodError e) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e);
                        }
                    }
                    m1237f = false;
                }
                if (m1237f) {
                    if (i3 == 0) {
                        this.f1984a = parent;
                    } else if (i3 == 1) {
                        this.f1985b = parent;
                    }
                    if (z2) {
                        ((InterfaceC0555m) parent).mo1299a(view, viewGroup, i, i3);
                    } else if (i3 == 0) {
                        try {
                            AbstractC0528X.m1236e(parent, view, viewGroup, i);
                        } catch (AbstractMethodError e3) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e3);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
            }
        }
        return false;
    }

    /* renamed from: h */
    public final void m1295h(int i) {
        ViewParent m1292e = m1292e(i);
        if (m1292e != null) {
            boolean z2 = m1292e instanceof InterfaceC0555m;
            ViewGroup viewGroup = this.f1986c;
            if (z2) {
                ((InterfaceC0555m) m1292e).mo1300b(viewGroup, i);
            } else if (i == 0) {
                try {
                    AbstractC0528X.m1238g(m1292e, viewGroup);
                } catch (AbstractMethodError e) {
                    Log.e("ViewParentCompat", "ViewParent " + m1292e + " does not implement interface method onStopNestedScroll", e);
                }
            }
            if (i == 0) {
                this.f1984a = null;
            } else {
                if (i != 1) {
                    return;
                }
                this.f1985b = null;
            }
        }
    }
}
