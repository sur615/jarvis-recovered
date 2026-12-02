package p017E0;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import p045M.C0462h;
import p059Q.InterfaceC0628r;
import p120h.C1422a;
import p120h.C1423b;
import p120h.C1425d;
import p120h.C1426e;
import p120h.DialogInterfaceC1427f;
import p138m.DialogInterfaceOnKeyListenerC1669n;

/* renamed from: E0.e */
/* loaded from: classes.dex */
public class C0178e implements InterfaceC0628r {

    /* renamed from: b */
    public int f653b;

    /* renamed from: c */
    public final Object f654c;

    public C0178e(ArrayList arrayList) {
        this.f654c = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.widget.ListAdapter] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* renamed from: a */
    public DialogInterfaceC1427f mo421a() {
        C1423b c1423b = (C1423b) this.f654c;
        DialogInterfaceC1427f dialogInterfaceC1427f = new DialogInterfaceC1427f(c1423b.f5270a, this.f653b);
        View view = c1423b.f5274e;
        C1426e c1426e = dialogInterfaceC1427f.f5322g;
        if (view != null) {
            c1426e.f5318w = view;
        } else {
            CharSequence charSequence = c1423b.f5273d;
            if (charSequence != null) {
                c1426e.f5299d = charSequence;
                TextView textView = c1426e.f5316u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = c1423b.f5272c;
            if (drawable != null) {
                c1426e.f5314s = drawable;
                ImageView imageView = c1426e.f5315t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    c1426e.f5315t.setImageDrawable(drawable);
                }
            }
        }
        String str = c1423b.f5275f;
        if (str != null) {
            c1426e.f5300e = str;
            TextView textView2 = c1426e.f5317v;
            if (textView2 != null) {
                textView2.setText(str);
            }
        }
        String str2 = c1423b.f5276g;
        if (str2 != null) {
            c1426e.m3379c(-1, str2, c1423b.f5277h);
        }
        String str3 = c1423b.f5278i;
        if (str3 != null) {
            c1426e.m3379c(-2, str3, null);
        }
        String str4 = c1423b.f5279j;
        if (str4 != null) {
            c1426e.m3379c(-3, str4, c1423b.f5280k);
        }
        if (c1423b.f5283n != null || c1423b.f5284o != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) c1423b.f5271b.inflate(c1426e.f5290A, (ViewGroup) null);
            int i = c1423b.f5287r ? c1426e.f5291B : c1426e.f5292C;
            Object obj = c1423b.f5284o;
            ?? r8 = obj;
            if (obj == null) {
                r8 = new C1425d(c1423b.f5270a, i, R.id.text1, c1423b.f5283n);
            }
            c1426e.f5319x = r8;
            c1426e.f5320y = c1423b.f5288s;
            if (c1423b.f5285p != null) {
                alertController$RecycleListView.setOnItemClickListener(new C1422a(c1423b, c1426e));
            }
            if (c1423b.f5287r) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            c1426e.f5301f = alertController$RecycleListView;
        }
        View view2 = c1423b.f5286q;
        if (view2 != null) {
            c1426e.f5302g = view2;
            c1426e.f5303h = false;
        }
        dialogInterfaceC1427f.setCancelable(c1423b.f5281l);
        if (c1423b.f5281l) {
            dialogInterfaceC1427f.setCanceledOnTouchOutside(true);
        }
        dialogInterfaceC1427f.setOnCancelListener(null);
        dialogInterfaceC1427f.setOnDismissListener(null);
        DialogInterfaceOnKeyListenerC1669n dialogInterfaceOnKeyListenerC1669n = c1423b.f5282m;
        if (dialogInterfaceOnKeyListenerC1669n != null) {
            dialogInterfaceC1427f.setOnKeyListener(dialogInterfaceOnKeyListenerC1669n);
        }
        return dialogInterfaceC1427f;
    }

    /* renamed from: b */
    public boolean m422b() {
        return this.f653b < ((ArrayList) this.f654c).size();
    }

    @Override // p059Q.InterfaceC0628r
    /* renamed from: c */
    public boolean mo88c(View view) {
        ((BottomSheetBehavior) this.f654c).m2564H(this.f653b);
        return true;
    }

    /* renamed from: d */
    public void m423d() {
        mo421a().show();
    }

    public C0178e(Context context) {
        this(context, DialogInterfaceC1427f.m3380i(context, 0));
    }

    public C0178e(Context context, int i) {
        this.f654c = new C1423b(new ContextThemeWrapper(context, DialogInterfaceC1427f.m3380i(context, i)));
        this.f653b = i;
    }

    public C0178e(int i, C0462h[] c0462hArr) {
        this.f653b = i;
        this.f654c = c0462hArr;
    }

    public C0178e(BottomSheetBehavior bottomSheetBehavior, int i) {
        this.f654c = bottomSheetBehavior;
        this.f653b = i;
    }
}
