package p057P1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.ChatTurn;
import kotlin.jvm.internal.AbstractC1547i;
import p030H1.C0296c;
import p043L1.C0437h;
import p135l0.AbstractC1582H;
import p135l0.AbstractC1623l0;
import p163s2.AbstractC2049j;
import p170u1.AbstractC2197a;

/* renamed from: P1.j */
/* loaded from: classes.dex */
public final class C0601j extends AbstractC1582H {

    /* renamed from: f */
    public static final C0597f f2064f = new C0597f(0);

    /* renamed from: e */
    public final C0296c f2065e;

    public C0601j(C0296c c0296c) {
        super(f2064f);
        this.f2065e = c0296c;
    }

    @Override // p135l0.AbstractC1587M
    /* renamed from: c */
    public final void mo1382c(AbstractC1623l0 abstractC1623l0, int i) {
        C0600i c0600i = (C0600i) abstractC1623l0;
        Object obj = this.f5654d.f5740f.get(i);
        AbstractC1547i.m3504d("getItem(...)", obj);
        ChatTurn chatTurn = (ChatTurn) obj;
        C0437h c0437h = c0600i.f2062u;
        Context context = ((LinearLayout) c0437h.f1620a).getContext();
        boolean m4286Q0 = AbstractC2049j.m4286Q0(chatTurn.getUserTranscript());
        LinearLayout linearLayout = (LinearLayout) c0437h.f1626g;
        if (m4286Q0) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            ((TextView) c0437h.f1628i).setText(chatTurn.getUserTranscript());
            ((ImageView) c0437h.f1624e).setOnClickListener(new ViewOnClickListenerC0598g(c0600i, context, chatTurn, 0));
            ((ImageView) c0437h.f1625f).setOnClickListener(new ViewOnClickListenerC0598g(c0600i.f2063v, chatTurn));
        }
        boolean m4286Q02 = AbstractC2049j.m4286Q0(chatTurn.getJarvisResponse());
        LinearLayout linearLayout2 = (LinearLayout) c0437h.f1621b;
        if (m4286Q02) {
            linearLayout2.setVisibility(8);
            return;
        }
        linearLayout2.setVisibility(0);
        ((TextView) c0437h.f1627h).setText(chatTurn.getJarvisResponse());
        ((ImageView) c0437h.f1622c).setOnClickListener(new ViewOnClickListenerC0598g(c0600i, context, chatTurn, 1));
        ((ImageView) c0437h.f1623d).setOnClickListener(new ViewOnClickListenerC0599h(0, context));
    }

    @Override // p135l0.AbstractC1587M
    /* renamed from: d */
    public final AbstractC1623l0 mo1383d(ViewGroup viewGroup) {
        AbstractC1547i.m3505e("parent", viewGroup);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_naira_chat_message, viewGroup, false);
        int i = R.id.btnAssistantCopy;
        ImageView imageView = (ImageView) AbstractC2197a.m4578c(inflate, R.id.btnAssistantCopy);
        if (imageView != null) {
            i = R.id.btnAssistantPlay;
            ImageView imageView2 = (ImageView) AbstractC2197a.m4578c(inflate, R.id.btnAssistantPlay);
            if (imageView2 != null) {
                i = R.id.btnUserCopy;
                ImageView imageView3 = (ImageView) AbstractC2197a.m4578c(inflate, R.id.btnUserCopy);
                if (imageView3 != null) {
                    i = R.id.btnUserEdit;
                    ImageView imageView4 = (ImageView) AbstractC2197a.m4578c(inflate, R.id.btnUserEdit);
                    if (imageView4 != null) {
                        i = R.id.layoutAssistantContainer;
                        LinearLayout linearLayout = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.layoutAssistantContainer);
                        if (linearLayout != null) {
                            i = R.id.layoutUserContainer;
                            LinearLayout linearLayout2 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.layoutUserContainer);
                            if (linearLayout2 != null) {
                                i = R.id.tvAssistantMessage;
                                TextView textView = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvAssistantMessage);
                                if (textView != null) {
                                    i = R.id.tvUserMessage;
                                    TextView textView2 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvUserMessage);
                                    if (textView2 != null) {
                                        return new C0600i(this, new C0437h((LinearLayout) inflate, imageView, imageView2, imageView3, imageView4, linearLayout, linearLayout2, textView, textView2));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }
}
