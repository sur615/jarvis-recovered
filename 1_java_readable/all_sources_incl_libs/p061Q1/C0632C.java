package p061Q1;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.ConversationState;
import com.jarvis.assistant.p104ui.home.MainActivity;
import java.util.WeakHashMap;
import kotlin.jvm.internal.AbstractC1547i;
import p016E.AbstractC0172b;
import p043L1.C0432c;
import p055P.AbstractC0521P;
import p081W0.C0845j;
import p081W0.ViewOnAttachStateChangeListenerC0842g;
import p085X1.C0912h;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p178w2.InterfaceC2252e;

/* renamed from: Q1.C */
/* loaded from: classes.dex */
public final class C0632C implements InterfaceC2252e {

    /* renamed from: b */
    public final /* synthetic */ int f2158b;

    /* renamed from: c */
    public final /* synthetic */ MainActivity f2159c;

    public /* synthetic */ C0632C(MainActivity mainActivity, int i) {
        this.f2158b = i;
        this.f2159c = mainActivity;
    }

    @Override // p178w2.InterfaceC2252e
    /* renamed from: a */
    public final Object mo698a(Object obj, InterfaceC1170d interfaceC1170d) {
        C0914j c0914j = C0914j.f3069a;
        MainActivity mainActivity = this.f2159c;
        switch (this.f2158b) {
            case 0:
                C0912h c0912h = (C0912h) obj;
                boolean booleanValue = ((Boolean) c0912h.f3065b).booleanValue();
                ConversationState conversationState = (ConversationState) c0912h.f3066c;
                boolean booleanValue2 = ((Boolean) c0912h.f3067d).booleanValue();
                TypedValue typedValue = new TypedValue();
                mainActivity.getTheme().resolveAttribute(R.attr.themeAccent, typedValue, true);
                if (typedValue.data == 0) {
                    AbstractC0172b.m393a(mainActivity, R.color.accent_sapphire);
                }
                TypedValue typedValue2 = new TypedValue();
                mainActivity.getTheme().resolveAttribute(R.attr.themeTextMuted, typedValue2, true);
                if (typedValue2.data == 0) {
                    AbstractC0172b.m393a(mainActivity, R.color.text_subtle);
                }
                if (!booleanValue2) {
                    C0432c c0432c = mainActivity.f4724B;
                    if (c0432c == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((ImageView) c0432c.f1546n).setImageResource(R.drawable.ic_mic_jarvis);
                    C0432c c0432c2 = mainActivity.f4724B;
                    if (c0432c2 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((ImageView) c0432c2.f1546n).setImageTintList(ColorStateList.valueOf(Color.parseColor("#94A3B8")));
                    C0432c c0432c3 = mainActivity.f4724B;
                    if (c0432c3 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    c0432c3.f1537e.setTextColor(Color.parseColor("#94A3B8"));
                    C0432c c0432c4 = mainActivity.f4724B;
                    if (c0432c4 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((LinearLayout) c0432c4.f1541i).setBackgroundResource(R.drawable.bg_dock_mic_off);
                    C0432c c0432c5 = mainActivity.f4724B;
                    if (c0432c5 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((LinearLayout) c0432c5.f1541i).animate().cancel();
                    C0432c c0432c6 = mainActivity.f4724B;
                    if (c0432c6 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((LinearLayout) c0432c6.f1541i).setAlpha(0.85f);
                    C0432c c0432c7 = mainActivity.f4724B;
                    if (c0432c7 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((LinearLayout) c0432c7.f1541i).setScaleX(1.0f);
                    C0432c c0432c8 = mainActivity.f4724B;
                    if (c0432c8 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((LinearLayout) c0432c8.f1541i).setScaleY(1.0f);
                } else if (booleanValue) {
                    C0432c c0432c9 = mainActivity.f4724B;
                    if (c0432c9 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((ImageView) c0432c9.f1546n).setImageResource(R.drawable.ic_mic_mute_jarvis);
                    C0432c c0432c10 = mainActivity.f4724B;
                    if (c0432c10 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((ImageView) c0432c10.f1546n).setImageTintList(ColorStateList.valueOf(-1));
                    C0432c c0432c11 = mainActivity.f4724B;
                    if (c0432c11 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    c0432c11.f1537e.setTextColor(-1);
                    C0432c c0432c12 = mainActivity.f4724B;
                    if (c0432c12 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((LinearLayout) c0432c12.f1541i).setBackgroundResource(R.drawable.bg_dock_mic_muted);
                    C0432c c0432c13 = mainActivity.f4724B;
                    if (c0432c13 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((LinearLayout) c0432c13.f1541i).animate().cancel();
                    C0432c c0432c14 = mainActivity.f4724B;
                    if (c0432c14 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((LinearLayout) c0432c14.f1541i).setAlpha(1.0f);
                    C0432c c0432c15 = mainActivity.f4724B;
                    if (c0432c15 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((LinearLayout) c0432c15.f1541i).setScaleX(1.0f);
                    C0432c c0432c16 = mainActivity.f4724B;
                    if (c0432c16 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((LinearLayout) c0432c16.f1541i).setScaleY(1.0f);
                } else {
                    C0432c c0432c17 = mainActivity.f4724B;
                    if (c0432c17 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((ImageView) c0432c17.f1546n).setImageResource(R.drawable.ic_mic_jarvis);
                    C0432c c0432c18 = mainActivity.f4724B;
                    if (c0432c18 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((ImageView) c0432c18.f1546n).setImageTintList(ColorStateList.valueOf(-1));
                    C0432c c0432c19 = mainActivity.f4724B;
                    if (c0432c19 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    c0432c19.f1537e.setTextColor(-1);
                    C0432c c0432c20 = mainActivity.f4724B;
                    if (c0432c20 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((LinearLayout) c0432c20.f1541i).setBackgroundResource(R.drawable.bg_dock_mic_highlight);
                    C0432c c0432c21 = mainActivity.f4724B;
                    if (c0432c21 == null) {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                    ((LinearLayout) c0432c21.f1541i).setAlpha(1.0f);
                    if (conversationState == ConversationState.LISTENING || conversationState == ConversationState.SPEAKING) {
                        C0432c c0432c22 = mainActivity.f4724B;
                        if (c0432c22 == null) {
                            AbstractC1547i.m3508h("binding");
                            throw null;
                        }
                        ((LinearLayout) c0432c22.f1541i).animate().scaleX(1.08f).scaleY(1.08f).setDuration(300L).start();
                    } else {
                        C0432c c0432c23 = mainActivity.f4724B;
                        if (c0432c23 == null) {
                            AbstractC1547i.m3508h("binding");
                            throw null;
                        }
                        ((LinearLayout) c0432c23.f1541i).animate().cancel();
                        C0432c c0432c24 = mainActivity.f4724B;
                        if (c0432c24 == null) {
                            AbstractC1547i.m3508h("binding");
                            throw null;
                        }
                        ((LinearLayout) c0432c24.f1541i).setScaleX(1.0f);
                        C0432c c0432c25 = mainActivity.f4724B;
                        if (c0432c25 == null) {
                            AbstractC1547i.m3508h("binding");
                            throw null;
                        }
                        ((LinearLayout) c0432c25.f1541i).setScaleY(1.0f);
                    }
                }
                return c0914j;
            default:
                String str = (String) obj;
                C0845j c0845j = mainActivity.f4726D;
                if (c0845j != null) {
                    c0845j.m1730a(3);
                }
                C0432c c0432c26 = mainActivity.f4724B;
                if (c0432c26 == null) {
                    AbstractC1547i.m3508h("binding");
                    throw null;
                }
                C0845j m1736g = C0845j.m1736g((ConstraintLayout) c0432c26.f1549q, str, -1);
                C0432c c0432c27 = mainActivity.f4724B;
                if (c0432c27 == null) {
                    AbstractC1547i.m3508h("binding");
                    throw null;
                }
                ViewOnAttachStateChangeListenerC0842g viewOnAttachStateChangeListenerC0842g = m1736g.f2716l;
                if (viewOnAttachStateChangeListenerC0842g != null) {
                    viewOnAttachStateChangeListenerC0842g.m1728a();
                }
                LinearLayout linearLayout = c0432c27.f1533a;
                ViewOnAttachStateChangeListenerC0842g viewOnAttachStateChangeListenerC0842g2 = new ViewOnAttachStateChangeListenerC0842g(m1736g, linearLayout);
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                if (linearLayout.isAttachedToWindow()) {
                    linearLayout.getViewTreeObserver().addOnGlobalLayoutListener(viewOnAttachStateChangeListenerC0842g2);
                }
                linearLayout.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0842g2);
                m1736g.f2716l = viewOnAttachStateChangeListenerC0842g2;
                m1736g.m1737h();
                mainActivity.f4726D = m1736g;
                return c0914j;
        }
    }
}
