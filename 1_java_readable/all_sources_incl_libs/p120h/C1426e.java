package p120h;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.jarvis.assistant.R;
import java.lang.ref.WeakReference;
import p017E0.ViewOnClickListenerC0183j;
import p116g.AbstractC1399a;

/* renamed from: h.e */
/* loaded from: classes.dex */
public final class C1426e {

    /* renamed from: A */
    public final int f5290A;

    /* renamed from: B */
    public final int f5291B;

    /* renamed from: C */
    public final int f5292C;

    /* renamed from: D */
    public final boolean f5293D;

    /* renamed from: E */
    public final HandlerC1424c f5294E;

    /* renamed from: a */
    public final Context f5296a;

    /* renamed from: b */
    public final DialogInterfaceC1427f f5297b;

    /* renamed from: c */
    public final Window f5298c;

    /* renamed from: d */
    public CharSequence f5299d;

    /* renamed from: e */
    public String f5300e;

    /* renamed from: f */
    public AlertController$RecycleListView f5301f;

    /* renamed from: g */
    public View f5302g;

    /* renamed from: i */
    public Button f5304i;

    /* renamed from: j */
    public String f5305j;

    /* renamed from: k */
    public Message f5306k;

    /* renamed from: l */
    public Button f5307l;

    /* renamed from: m */
    public String f5308m;

    /* renamed from: n */
    public Message f5309n;

    /* renamed from: o */
    public Button f5310o;

    /* renamed from: p */
    public String f5311p;

    /* renamed from: q */
    public Message f5312q;

    /* renamed from: r */
    public NestedScrollView f5313r;

    /* renamed from: s */
    public Drawable f5314s;

    /* renamed from: t */
    public ImageView f5315t;

    /* renamed from: u */
    public TextView f5316u;

    /* renamed from: v */
    public TextView f5317v;

    /* renamed from: w */
    public View f5318w;

    /* renamed from: x */
    public ListAdapter f5319x;

    /* renamed from: z */
    public final int f5321z;

    /* renamed from: h */
    public boolean f5303h = false;

    /* renamed from: y */
    public int f5320y = -1;

    /* renamed from: F */
    public final ViewOnClickListenerC0183j f5295F = new ViewOnClickListenerC0183j(2, this);

    public C1426e(Context context, DialogInterfaceC1427f dialogInterfaceC1427f, Window window) {
        this.f5296a = context;
        this.f5297b = dialogInterfaceC1427f;
        this.f5298c = window;
        HandlerC1424c handlerC1424c = new HandlerC1424c();
        handlerC1424c.f5289a = new WeakReference(dialogInterfaceC1427f);
        this.f5294E = handlerC1424c;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC1399a.f5107e, R.attr.alertDialogStyle, 0);
        this.f5321z = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.getResourceId(2, 0);
        this.f5290A = obtainStyledAttributes.getResourceId(4, 0);
        obtainStyledAttributes.getResourceId(5, 0);
        this.f5291B = obtainStyledAttributes.getResourceId(7, 0);
        this.f5292C = obtainStyledAttributes.getResourceId(3, 0);
        this.f5293D = obtainStyledAttributes.getBoolean(6, true);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        dialogInterfaceC1427f.m3351f().mo3333g(1);
    }

    /* renamed from: a */
    public static boolean m3377a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m3377a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static ViewGroup m3378b(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* renamed from: c */
    public final void m3379c(int i, String str, DialogInterface.OnClickListener onClickListener) {
        Message obtainMessage = onClickListener != null ? this.f5294E.obtainMessage(i, onClickListener) : null;
        if (i == -3) {
            this.f5311p = str;
            this.f5312q = obtainMessage;
        } else if (i == -2) {
            this.f5308m = str;
            this.f5309n = obtainMessage;
        } else {
            if (i != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f5305j = str;
            this.f5306k = obtainMessage;
        }
    }
}
