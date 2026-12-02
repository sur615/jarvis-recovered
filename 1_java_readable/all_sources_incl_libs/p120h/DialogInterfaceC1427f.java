package p120h;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.jarvis.assistant.R;
import java.util.WeakHashMap;
import p017E0.ViewOnClickListenerC0183j;
import p055P.AbstractC0511F;
import p055P.AbstractC0521P;
import p141n.C1863v0;

/* renamed from: h.f */
/* loaded from: classes.dex */
public final class DialogInterfaceC1427f extends DialogC1411D implements DialogInterface {

    /* renamed from: g */
    public final C1426e f5322g;

    public DialogInterfaceC1427f(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, m3380i(contextThemeWrapper, i));
        this.f5322g = new C1426e(getContext(), this, getWindow());
    }

    /* renamed from: i */
    public static int m3380i(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c2  */
    @Override // p120h.DialogC1411D, p096b.DialogC1121p, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        int i;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        AlertController$RecycleListView alertController$RecycleListView;
        AlertController$RecycleListView alertController$RecycleListView2;
        ListAdapter listAdapter;
        View findViewById;
        super.onCreate(bundle);
        C1426e c1426e = this.f5322g;
        c1426e.f5297b.setContentView(c1426e.f5321z);
        Window window = c1426e.f5298c;
        View findViewById2 = window.findViewById(R.id.parentPanel);
        View findViewById3 = findViewById2.findViewById(R.id.topPanel);
        View findViewById4 = findViewById2.findViewById(R.id.contentPanel);
        View findViewById5 = findViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById2.findViewById(R.id.customPanel);
        View view = c1426e.f5302g;
        if (view == null) {
            view = null;
        }
        boolean z4 = view != null;
        if (!z4 || !C1426e.m3377a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z4) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (c1426e.f5303h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (c1426e.f5301f != null) {
                ((LinearLayout.LayoutParams) ((C1863v0) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View findViewById6 = viewGroup.findViewById(R.id.topPanel);
        View findViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View findViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup m3378b = C1426e.m3378b(findViewById6, findViewById3);
        ViewGroup m3378b2 = C1426e.m3378b(findViewById7, findViewById4);
        ViewGroup m3378b3 = C1426e.m3378b(findViewById8, findViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        c1426e.f5313r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        c1426e.f5313r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) m3378b2.findViewById(android.R.id.message);
        c1426e.f5317v = textView;
        if (textView != null) {
            String str = c1426e.f5300e;
            if (str != null) {
                textView.setText(str);
            } else {
                textView.setVisibility(8);
                c1426e.f5313r.removeView(c1426e.f5317v);
                if (c1426e.f5301f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) c1426e.f5313r.getParent();
                    int indexOfChild = viewGroup2.indexOfChild(c1426e.f5313r);
                    viewGroup2.removeViewAt(indexOfChild);
                    viewGroup2.addView(c1426e.f5301f, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    m3378b2.setVisibility(8);
                }
            }
        }
        Button button = (Button) m3378b3.findViewById(android.R.id.button1);
        c1426e.f5304i = button;
        ViewOnClickListenerC0183j viewOnClickListenerC0183j = c1426e.f5295F;
        button.setOnClickListener(viewOnClickListenerC0183j);
        if (TextUtils.isEmpty(c1426e.f5305j)) {
            c1426e.f5304i.setVisibility(8);
            i = 0;
        } else {
            c1426e.f5304i.setText(c1426e.f5305j);
            c1426e.f5304i.setVisibility(0);
            i = 1;
        }
        Button button2 = (Button) m3378b3.findViewById(android.R.id.button2);
        c1426e.f5307l = button2;
        button2.setOnClickListener(viewOnClickListenerC0183j);
        if (TextUtils.isEmpty(c1426e.f5308m)) {
            c1426e.f5307l.setVisibility(8);
        } else {
            c1426e.f5307l.setText(c1426e.f5308m);
            c1426e.f5307l.setVisibility(0);
            i |= 2;
        }
        Button button3 = (Button) m3378b3.findViewById(android.R.id.button3);
        c1426e.f5310o = button3;
        button3.setOnClickListener(viewOnClickListenerC0183j);
        if (TextUtils.isEmpty(c1426e.f5311p)) {
            c1426e.f5310o.setVisibility(8);
        } else {
            c1426e.f5310o.setText(c1426e.f5311p);
            c1426e.f5310o.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        c1426e.f5296a.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i != 1) {
                i3 = 2;
                if (i == 2) {
                    Button button4 = c1426e.f5307l;
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                    layoutParams.gravity = 1;
                    layoutParams.weight = 0.5f;
                    button4.setLayoutParams(layoutParams);
                } else if (i == 4) {
                    Button button5 = c1426e.f5310o;
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                    layoutParams2.gravity = 1;
                    layoutParams2.weight = 0.5f;
                    button5.setLayoutParams(layoutParams2);
                }
                if (i == 0) {
                    m3378b3.setVisibility(8);
                }
                if (c1426e.f5318w == null) {
                    m3378b.addView(c1426e.f5318w, 0, new ViewGroup.LayoutParams(-1, -2));
                    window.findViewById(R.id.title_template).setVisibility(8);
                } else {
                    c1426e.f5315t = (ImageView) window.findViewById(android.R.id.icon);
                    if (TextUtils.isEmpty(c1426e.f5299d) || !c1426e.f5293D) {
                        window.findViewById(R.id.title_template).setVisibility(8);
                        c1426e.f5315t.setVisibility(8);
                        m3378b.setVisibility(8);
                    } else {
                        TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                        c1426e.f5316u = textView2;
                        textView2.setText(c1426e.f5299d);
                        Drawable drawable = c1426e.f5314s;
                        if (drawable != null) {
                            c1426e.f5315t.setImageDrawable(drawable);
                        } else {
                            c1426e.f5316u.setPadding(c1426e.f5315t.getPaddingLeft(), c1426e.f5315t.getPaddingTop(), c1426e.f5315t.getPaddingRight(), c1426e.f5315t.getPaddingBottom());
                            c1426e.f5315t.setVisibility(8);
                        }
                    }
                }
                z2 = viewGroup.getVisibility() == 8;
                i4 = (m3378b != null || m3378b.getVisibility() == 8) ? 0 : 1;
                z3 = m3378b3.getVisibility() == 8;
                if (!z3 && (findViewById = m3378b2.findViewById(R.id.textSpacerNoButtons)) != null) {
                    findViewById.setVisibility(0);
                }
                if (i4 == 0) {
                    NestedScrollView nestedScrollView2 = c1426e.f5313r;
                    if (nestedScrollView2 != null) {
                        nestedScrollView2.setClipToPadding(true);
                    }
                    View findViewById9 = (c1426e.f5300e == null && c1426e.f5301f == null) ? null : m3378b.findViewById(R.id.titleDividerNoCustom);
                    if (findViewById9 != null) {
                        findViewById9.setVisibility(0);
                    }
                } else {
                    View findViewById10 = m3378b2.findViewById(R.id.textSpacerNoTitle);
                    if (findViewById10 != null) {
                        findViewById10.setVisibility(0);
                    }
                }
                alertController$RecycleListView = c1426e.f5301f;
                if (alertController$RecycleListView != null) {
                    alertController$RecycleListView.getClass();
                    if (!z3 || i4 == 0) {
                        alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i4 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f3263b, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f3264c);
                    }
                }
                if (!z2) {
                    View view2 = c1426e.f5301f;
                    if (view2 == null) {
                        view2 = c1426e.f5313r;
                    }
                    if (view2 != null) {
                        int i5 = z3 ? i3 : 0;
                        View findViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                        View findViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                        AbstractC0511F.m1171d(view2, i4 | i5, 3);
                        if (findViewById11 != null) {
                            m3378b2.removeView(findViewById11);
                        }
                        if (findViewById12 != null) {
                            m3378b2.removeView(findViewById12);
                        }
                    }
                }
                alertController$RecycleListView2 = c1426e.f5301f;
                if (alertController$RecycleListView2 != null || (listAdapter = c1426e.f5319x) == null) {
                }
                alertController$RecycleListView2.setAdapter(listAdapter);
                int i6 = c1426e.f5320y;
                if (i6 > -1) {
                    alertController$RecycleListView2.setItemChecked(i6, true);
                    alertController$RecycleListView2.setSelection(i6);
                    return;
                }
                return;
            }
            Button button6 = c1426e.f5304i;
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
            layoutParams3.gravity = 1;
            layoutParams3.weight = 0.5f;
            button6.setLayoutParams(layoutParams3);
        }
        i3 = 2;
        if (i == 0) {
        }
        if (c1426e.f5318w == null) {
        }
        if (viewGroup.getVisibility() == 8) {
        }
        if (m3378b != null) {
        }
        if (m3378b3.getVisibility() == 8) {
        }
        if (!z3) {
            findViewById.setVisibility(0);
        }
        if (i4 == 0) {
        }
        alertController$RecycleListView = c1426e.f5301f;
        if (alertController$RecycleListView != null) {
        }
        if (!z2) {
        }
        alertController$RecycleListView2 = c1426e.f5301f;
        if (alertController$RecycleListView2 != null) {
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f5322g.f5313r;
        if (nestedScrollView == null || !nestedScrollView.m2177i(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f5322g.f5313r;
        if (nestedScrollView == null || !nestedScrollView.m2177i(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // p120h.DialogC1411D, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C1426e c1426e = this.f5322g;
        c1426e.f5299d = charSequence;
        TextView textView = c1426e.f5316u;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
