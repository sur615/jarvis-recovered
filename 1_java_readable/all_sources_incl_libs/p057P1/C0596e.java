package p057P1;

import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.AbstractC1023Y;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.R;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.jarvis.assistant.p104ui.home.MainActivity;
import kotlin.jvm.internal.AbstractC1547i;
import p017E0.C0178e;
import p030H1.C0296c;
import p043L1.C0437h;
import p047M1.C0470c;
import p070S2.AbstractC0730a;
import p106d0.AbstractComponentCallbacksC1369t;
import p120h.AbstractActivityC1430i;
import p120h.C1423b;
import p163s2.AbstractC2049j;
import p165t0.AbstractC2097x;
import p167t2.AbstractC2168v;
import p170u1.AbstractC2197a;
import p178w2.C2269v;

/* renamed from: P1.e */
/* loaded from: classes.dex */
public final class C0596e extends AbstractComponentCallbacksC1369t {

    /* renamed from: V */
    public C0437h f2054V;

    /* renamed from: W */
    public final C0601j f2055W = new C0601j(new C0296c(2, this));

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: A */
    public final void mo1375A(boolean z2) {
        C0437h c0437h;
        C0437h c0437h2;
        if (z2 || (c0437h2 = this.f2054V) == null) {
            if (!z2 || (c0437h = this.f2054V) == null) {
                return;
            }
            ((ConstraintLayout) c0437h.f1622c).setVisibility(8);
            return;
        }
        ((ConstraintLayout) c0437h2.f1622c).setVisibility(0);
        C0437h c0437h3 = this.f2054V;
        AbstractC1547i.m3502b(c0437h3);
        ConstraintLayout constraintLayout = (ConstraintLayout) c0437h3.f1622c;
        AbstractC1547i.m3504d("getRoot(...)", constraintLayout);
        AbstractC0730a.m1576c(constraintLayout);
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: C */
    public final void mo1376C() {
        this.f5016D = true;
        C0437h c0437h = this.f2054V;
        if (c0437h != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) c0437h.f1622c;
            AbstractC1547i.m3504d("getRoot(...)", constraintLayout);
            AbstractC0730a.m1576c(constraintLayout);
        }
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: G */
    public final void mo1377G(View view) {
        AbstractC1547i.m3505e("view", view);
        C0437h c0437h = this.f2054V;
        AbstractC1547i.m3502b(c0437h);
        ConstraintLayout constraintLayout = (ConstraintLayout) c0437h.f1622c;
        AbstractC1547i.m3504d("getRoot(...)", constraintLayout);
        AbstractC0730a.m1576c(constraintLayout);
        C0437h c0437h2 = this.f2054V;
        AbstractC1547i.m3502b(c0437h2);
        m3275K();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.mo2265c1(true);
        ((RecyclerView) c0437h2.f1628i).setLayoutManager(linearLayoutManager);
        C0437h c0437h3 = this.f2054V;
        AbstractC1547i.m3502b(c0437h3);
        ((RecyclerView) c0437h3.f1628i).setAdapter(this.f2055W);
        C0437h c0437h4 = this.f2054V;
        AbstractC1547i.m3502b(c0437h4);
        final int i = 0;
        ((ImageButton) c0437h4.f1626g).setOnClickListener(new View.OnClickListener(this) { // from class: P1.a

            /* renamed from: c */
            public final /* synthetic */ C0596e f2049c;

            {
                this.f2049c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str;
                MainActivity mainActivity;
                String obj;
                switch (i) {
                    case 0:
                        C0596e c0596e = this.f2049c;
                        C0437h c0437h5 = c0596e.f2054V;
                        AbstractC1547i.m3502b(c0437h5);
                        Editable text = ((EditText) c0437h5.f1627h).getText();
                        if (text == null || (obj = text.toString()) == null || (str = AbstractC2049j.m4303h1(obj).toString()) == null) {
                            str = GeminiConstants.RELEASE_API_KEY;
                        }
                        if (!AbstractC2049j.m4286Q0(str)) {
                            JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                            if (JarvisConversationService.f4620C0 == null) {
                                AbstractActivityC1430i m3282g = c0596e.m3282g();
                                mainActivity = m3282g instanceof MainActivity ? (MainActivity) m3282g : null;
                                if (mainActivity != null) {
                                    mainActivity.m3131y();
                                }
                            }
                            JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
                            if (jarvisConversationService2 != null) {
                                C0470c c0470c = jarvisConversationService2.f4683i;
                                if (c0470c != null) {
                                    c0470c.m1049f(str);
                                }
                                C2269v c2269v = JarvisApp.f4580n;
                                AbstractC2097x.m4394a().m3007a().m593b(str, GeminiConstants.RELEASE_API_KEY);
                            }
                            C0437h c0437h6 = c0596e.f2054V;
                            AbstractC1547i.m3502b(c0437h6);
                            Editable text2 = ((EditText) c0437h6.f1627h).getText();
                            if (text2 != null) {
                                text2.clear();
                                break;
                            }
                        }
                        break;
                    case 1:
                        C0178e c0178e = new C0178e(this.f2049c.m3275K());
                        C1423b c1423b = (C1423b) c0178e.f654c;
                        c1423b.f5273d = "New Conversation";
                        c1423b.f5275f = "Start a new conversation and clear current history?";
                        DialogInterfaceOnClickListenerC0593b dialogInterfaceOnClickListenerC0593b = new DialogInterfaceOnClickListenerC0593b();
                        c1423b.f5276g = "New Chat";
                        c1423b.f5277h = dialogInterfaceOnClickListenerC0593b;
                        c1423b.f5278i = "Cancel";
                        c0178e.m423d();
                        break;
                    case 2:
                        AbstractActivityC1430i m3282g2 = this.f2049c.m3282g();
                        mainActivity = m3282g2 instanceof MainActivity ? (MainActivity) m3282g2 : null;
                        if (mainActivity != null) {
                            mainActivity.m3132z(0);
                            break;
                        }
                        break;
                    case 3:
                        Toast.makeText(this.f2049c.m3275K(), "Persona: Jarvis Active", 0).show();
                        break;
                    case 4:
                        Toast.makeText(this.f2049c.m3275K(), "Mode: Code & Assistant", 0).show();
                        break;
                    default:
                        Toast.makeText(this.f2049c.m3275K(), "Attachment options", 0).show();
                        break;
                }
            }
        });
        C0437h c0437h5 = this.f2054V;
        AbstractC1547i.m3502b(c0437h5);
        final int i3 = 1;
        ((ImageButton) c0437h5.f1625f).setOnClickListener(new View.OnClickListener(this) { // from class: P1.a

            /* renamed from: c */
            public final /* synthetic */ C0596e f2049c;

            {
                this.f2049c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str;
                MainActivity mainActivity;
                String obj;
                switch (i3) {
                    case 0:
                        C0596e c0596e = this.f2049c;
                        C0437h c0437h52 = c0596e.f2054V;
                        AbstractC1547i.m3502b(c0437h52);
                        Editable text = ((EditText) c0437h52.f1627h).getText();
                        if (text == null || (obj = text.toString()) == null || (str = AbstractC2049j.m4303h1(obj).toString()) == null) {
                            str = GeminiConstants.RELEASE_API_KEY;
                        }
                        if (!AbstractC2049j.m4286Q0(str)) {
                            JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                            if (JarvisConversationService.f4620C0 == null) {
                                AbstractActivityC1430i m3282g = c0596e.m3282g();
                                mainActivity = m3282g instanceof MainActivity ? (MainActivity) m3282g : null;
                                if (mainActivity != null) {
                                    mainActivity.m3131y();
                                }
                            }
                            JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
                            if (jarvisConversationService2 != null) {
                                C0470c c0470c = jarvisConversationService2.f4683i;
                                if (c0470c != null) {
                                    c0470c.m1049f(str);
                                }
                                C2269v c2269v = JarvisApp.f4580n;
                                AbstractC2097x.m4394a().m3007a().m593b(str, GeminiConstants.RELEASE_API_KEY);
                            }
                            C0437h c0437h6 = c0596e.f2054V;
                            AbstractC1547i.m3502b(c0437h6);
                            Editable text2 = ((EditText) c0437h6.f1627h).getText();
                            if (text2 != null) {
                                text2.clear();
                                break;
                            }
                        }
                        break;
                    case 1:
                        C0178e c0178e = new C0178e(this.f2049c.m3275K());
                        C1423b c1423b = (C1423b) c0178e.f654c;
                        c1423b.f5273d = "New Conversation";
                        c1423b.f5275f = "Start a new conversation and clear current history?";
                        DialogInterfaceOnClickListenerC0593b dialogInterfaceOnClickListenerC0593b = new DialogInterfaceOnClickListenerC0593b();
                        c1423b.f5276g = "New Chat";
                        c1423b.f5277h = dialogInterfaceOnClickListenerC0593b;
                        c1423b.f5278i = "Cancel";
                        c0178e.m423d();
                        break;
                    case 2:
                        AbstractActivityC1430i m3282g2 = this.f2049c.m3282g();
                        mainActivity = m3282g2 instanceof MainActivity ? (MainActivity) m3282g2 : null;
                        if (mainActivity != null) {
                            mainActivity.m3132z(0);
                            break;
                        }
                        break;
                    case 3:
                        Toast.makeText(this.f2049c.m3275K(), "Persona: Jarvis Active", 0).show();
                        break;
                    case 4:
                        Toast.makeText(this.f2049c.m3275K(), "Mode: Code & Assistant", 0).show();
                        break;
                    default:
                        Toast.makeText(this.f2049c.m3275K(), "Attachment options", 0).show();
                        break;
                }
            }
        });
        C0437h c0437h6 = this.f2054V;
        AbstractC1547i.m3502b(c0437h6);
        final int i4 = 2;
        ((ImageButton) c0437h6.f1624e).setOnClickListener(new View.OnClickListener(this) { // from class: P1.a

            /* renamed from: c */
            public final /* synthetic */ C0596e f2049c;

            {
                this.f2049c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str;
                MainActivity mainActivity;
                String obj;
                switch (i4) {
                    case 0:
                        C0596e c0596e = this.f2049c;
                        C0437h c0437h52 = c0596e.f2054V;
                        AbstractC1547i.m3502b(c0437h52);
                        Editable text = ((EditText) c0437h52.f1627h).getText();
                        if (text == null || (obj = text.toString()) == null || (str = AbstractC2049j.m4303h1(obj).toString()) == null) {
                            str = GeminiConstants.RELEASE_API_KEY;
                        }
                        if (!AbstractC2049j.m4286Q0(str)) {
                            JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                            if (JarvisConversationService.f4620C0 == null) {
                                AbstractActivityC1430i m3282g = c0596e.m3282g();
                                mainActivity = m3282g instanceof MainActivity ? (MainActivity) m3282g : null;
                                if (mainActivity != null) {
                                    mainActivity.m3131y();
                                }
                            }
                            JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
                            if (jarvisConversationService2 != null) {
                                C0470c c0470c = jarvisConversationService2.f4683i;
                                if (c0470c != null) {
                                    c0470c.m1049f(str);
                                }
                                C2269v c2269v = JarvisApp.f4580n;
                                AbstractC2097x.m4394a().m3007a().m593b(str, GeminiConstants.RELEASE_API_KEY);
                            }
                            C0437h c0437h62 = c0596e.f2054V;
                            AbstractC1547i.m3502b(c0437h62);
                            Editable text2 = ((EditText) c0437h62.f1627h).getText();
                            if (text2 != null) {
                                text2.clear();
                                break;
                            }
                        }
                        break;
                    case 1:
                        C0178e c0178e = new C0178e(this.f2049c.m3275K());
                        C1423b c1423b = (C1423b) c0178e.f654c;
                        c1423b.f5273d = "New Conversation";
                        c1423b.f5275f = "Start a new conversation and clear current history?";
                        DialogInterfaceOnClickListenerC0593b dialogInterfaceOnClickListenerC0593b = new DialogInterfaceOnClickListenerC0593b();
                        c1423b.f5276g = "New Chat";
                        c1423b.f5277h = dialogInterfaceOnClickListenerC0593b;
                        c1423b.f5278i = "Cancel";
                        c0178e.m423d();
                        break;
                    case 2:
                        AbstractActivityC1430i m3282g2 = this.f2049c.m3282g();
                        mainActivity = m3282g2 instanceof MainActivity ? (MainActivity) m3282g2 : null;
                        if (mainActivity != null) {
                            mainActivity.m3132z(0);
                            break;
                        }
                        break;
                    case 3:
                        Toast.makeText(this.f2049c.m3275K(), "Persona: Jarvis Active", 0).show();
                        break;
                    case 4:
                        Toast.makeText(this.f2049c.m3275K(), "Mode: Code & Assistant", 0).show();
                        break;
                    default:
                        Toast.makeText(this.f2049c.m3275K(), "Attachment options", 0).show();
                        break;
                }
            }
        });
        C0437h c0437h7 = this.f2054V;
        AbstractC1547i.m3502b(c0437h7);
        final int i5 = 3;
        ((LinearLayout) c0437h7.f1621b).setOnClickListener(new View.OnClickListener(this) { // from class: P1.a

            /* renamed from: c */
            public final /* synthetic */ C0596e f2049c;

            {
                this.f2049c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str;
                MainActivity mainActivity;
                String obj;
                switch (i5) {
                    case 0:
                        C0596e c0596e = this.f2049c;
                        C0437h c0437h52 = c0596e.f2054V;
                        AbstractC1547i.m3502b(c0437h52);
                        Editable text = ((EditText) c0437h52.f1627h).getText();
                        if (text == null || (obj = text.toString()) == null || (str = AbstractC2049j.m4303h1(obj).toString()) == null) {
                            str = GeminiConstants.RELEASE_API_KEY;
                        }
                        if (!AbstractC2049j.m4286Q0(str)) {
                            JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                            if (JarvisConversationService.f4620C0 == null) {
                                AbstractActivityC1430i m3282g = c0596e.m3282g();
                                mainActivity = m3282g instanceof MainActivity ? (MainActivity) m3282g : null;
                                if (mainActivity != null) {
                                    mainActivity.m3131y();
                                }
                            }
                            JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
                            if (jarvisConversationService2 != null) {
                                C0470c c0470c = jarvisConversationService2.f4683i;
                                if (c0470c != null) {
                                    c0470c.m1049f(str);
                                }
                                C2269v c2269v = JarvisApp.f4580n;
                                AbstractC2097x.m4394a().m3007a().m593b(str, GeminiConstants.RELEASE_API_KEY);
                            }
                            C0437h c0437h62 = c0596e.f2054V;
                            AbstractC1547i.m3502b(c0437h62);
                            Editable text2 = ((EditText) c0437h62.f1627h).getText();
                            if (text2 != null) {
                                text2.clear();
                                break;
                            }
                        }
                        break;
                    case 1:
                        C0178e c0178e = new C0178e(this.f2049c.m3275K());
                        C1423b c1423b = (C1423b) c0178e.f654c;
                        c1423b.f5273d = "New Conversation";
                        c1423b.f5275f = "Start a new conversation and clear current history?";
                        DialogInterfaceOnClickListenerC0593b dialogInterfaceOnClickListenerC0593b = new DialogInterfaceOnClickListenerC0593b();
                        c1423b.f5276g = "New Chat";
                        c1423b.f5277h = dialogInterfaceOnClickListenerC0593b;
                        c1423b.f5278i = "Cancel";
                        c0178e.m423d();
                        break;
                    case 2:
                        AbstractActivityC1430i m3282g2 = this.f2049c.m3282g();
                        mainActivity = m3282g2 instanceof MainActivity ? (MainActivity) m3282g2 : null;
                        if (mainActivity != null) {
                            mainActivity.m3132z(0);
                            break;
                        }
                        break;
                    case 3:
                        Toast.makeText(this.f2049c.m3275K(), "Persona: Jarvis Active", 0).show();
                        break;
                    case 4:
                        Toast.makeText(this.f2049c.m3275K(), "Mode: Code & Assistant", 0).show();
                        break;
                    default:
                        Toast.makeText(this.f2049c.m3275K(), "Attachment options", 0).show();
                        break;
                }
            }
        });
        C0437h c0437h8 = this.f2054V;
        AbstractC1547i.m3502b(c0437h8);
        final int i6 = 4;
        ((LinearLayout) c0437h8.f1620a).setOnClickListener(new View.OnClickListener(this) { // from class: P1.a

            /* renamed from: c */
            public final /* synthetic */ C0596e f2049c;

            {
                this.f2049c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str;
                MainActivity mainActivity;
                String obj;
                switch (i6) {
                    case 0:
                        C0596e c0596e = this.f2049c;
                        C0437h c0437h52 = c0596e.f2054V;
                        AbstractC1547i.m3502b(c0437h52);
                        Editable text = ((EditText) c0437h52.f1627h).getText();
                        if (text == null || (obj = text.toString()) == null || (str = AbstractC2049j.m4303h1(obj).toString()) == null) {
                            str = GeminiConstants.RELEASE_API_KEY;
                        }
                        if (!AbstractC2049j.m4286Q0(str)) {
                            JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                            if (JarvisConversationService.f4620C0 == null) {
                                AbstractActivityC1430i m3282g = c0596e.m3282g();
                                mainActivity = m3282g instanceof MainActivity ? (MainActivity) m3282g : null;
                                if (mainActivity != null) {
                                    mainActivity.m3131y();
                                }
                            }
                            JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
                            if (jarvisConversationService2 != null) {
                                C0470c c0470c = jarvisConversationService2.f4683i;
                                if (c0470c != null) {
                                    c0470c.m1049f(str);
                                }
                                C2269v c2269v = JarvisApp.f4580n;
                                AbstractC2097x.m4394a().m3007a().m593b(str, GeminiConstants.RELEASE_API_KEY);
                            }
                            C0437h c0437h62 = c0596e.f2054V;
                            AbstractC1547i.m3502b(c0437h62);
                            Editable text2 = ((EditText) c0437h62.f1627h).getText();
                            if (text2 != null) {
                                text2.clear();
                                break;
                            }
                        }
                        break;
                    case 1:
                        C0178e c0178e = new C0178e(this.f2049c.m3275K());
                        C1423b c1423b = (C1423b) c0178e.f654c;
                        c1423b.f5273d = "New Conversation";
                        c1423b.f5275f = "Start a new conversation and clear current history?";
                        DialogInterfaceOnClickListenerC0593b dialogInterfaceOnClickListenerC0593b = new DialogInterfaceOnClickListenerC0593b();
                        c1423b.f5276g = "New Chat";
                        c1423b.f5277h = dialogInterfaceOnClickListenerC0593b;
                        c1423b.f5278i = "Cancel";
                        c0178e.m423d();
                        break;
                    case 2:
                        AbstractActivityC1430i m3282g2 = this.f2049c.m3282g();
                        mainActivity = m3282g2 instanceof MainActivity ? (MainActivity) m3282g2 : null;
                        if (mainActivity != null) {
                            mainActivity.m3132z(0);
                            break;
                        }
                        break;
                    case 3:
                        Toast.makeText(this.f2049c.m3275K(), "Persona: Jarvis Active", 0).show();
                        break;
                    case 4:
                        Toast.makeText(this.f2049c.m3275K(), "Mode: Code & Assistant", 0).show();
                        break;
                    default:
                        Toast.makeText(this.f2049c.m3275K(), "Attachment options", 0).show();
                        break;
                }
            }
        });
        C0437h c0437h9 = this.f2054V;
        AbstractC1547i.m3502b(c0437h9);
        final int i7 = 5;
        ((ImageButton) c0437h9.f1623d).setOnClickListener(new View.OnClickListener(this) { // from class: P1.a

            /* renamed from: c */
            public final /* synthetic */ C0596e f2049c;

            {
                this.f2049c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str;
                MainActivity mainActivity;
                String obj;
                switch (i7) {
                    case 0:
                        C0596e c0596e = this.f2049c;
                        C0437h c0437h52 = c0596e.f2054V;
                        AbstractC1547i.m3502b(c0437h52);
                        Editable text = ((EditText) c0437h52.f1627h).getText();
                        if (text == null || (obj = text.toString()) == null || (str = AbstractC2049j.m4303h1(obj).toString()) == null) {
                            str = GeminiConstants.RELEASE_API_KEY;
                        }
                        if (!AbstractC2049j.m4286Q0(str)) {
                            JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                            if (JarvisConversationService.f4620C0 == null) {
                                AbstractActivityC1430i m3282g = c0596e.m3282g();
                                mainActivity = m3282g instanceof MainActivity ? (MainActivity) m3282g : null;
                                if (mainActivity != null) {
                                    mainActivity.m3131y();
                                }
                            }
                            JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
                            if (jarvisConversationService2 != null) {
                                C0470c c0470c = jarvisConversationService2.f4683i;
                                if (c0470c != null) {
                                    c0470c.m1049f(str);
                                }
                                C2269v c2269v = JarvisApp.f4580n;
                                AbstractC2097x.m4394a().m3007a().m593b(str, GeminiConstants.RELEASE_API_KEY);
                            }
                            C0437h c0437h62 = c0596e.f2054V;
                            AbstractC1547i.m3502b(c0437h62);
                            Editable text2 = ((EditText) c0437h62.f1627h).getText();
                            if (text2 != null) {
                                text2.clear();
                                break;
                            }
                        }
                        break;
                    case 1:
                        C0178e c0178e = new C0178e(this.f2049c.m3275K());
                        C1423b c1423b = (C1423b) c0178e.f654c;
                        c1423b.f5273d = "New Conversation";
                        c1423b.f5275f = "Start a new conversation and clear current history?";
                        DialogInterfaceOnClickListenerC0593b dialogInterfaceOnClickListenerC0593b = new DialogInterfaceOnClickListenerC0593b();
                        c1423b.f5276g = "New Chat";
                        c1423b.f5277h = dialogInterfaceOnClickListenerC0593b;
                        c1423b.f5278i = "Cancel";
                        c0178e.m423d();
                        break;
                    case 2:
                        AbstractActivityC1430i m3282g2 = this.f2049c.m3282g();
                        mainActivity = m3282g2 instanceof MainActivity ? (MainActivity) m3282g2 : null;
                        if (mainActivity != null) {
                            mainActivity.m3132z(0);
                            break;
                        }
                        break;
                    case 3:
                        Toast.makeText(this.f2049c.m3275K(), "Persona: Jarvis Active", 0).show();
                        break;
                    case 4:
                        Toast.makeText(this.f2049c.m3275K(), "Mode: Code & Assistant", 0).show();
                        break;
                    default:
                        Toast.makeText(this.f2049c.m3275K(), "Attachment options", 0).show();
                        break;
                }
            }
        });
        AbstractC2168v.m4514q(AbstractC1023Y.m2215e(m3288m()), null, null, new C0595d(this, null), 3);
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: w */
    public final View mo1378w(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        AbstractC1547i.m3505e("inflater", layoutInflater);
        View inflate = layoutInflater.inflate(R.layout.fragment_chat, viewGroup, false);
        int i = R.id.btnAttach;
        ImageButton imageButton = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnAttach);
        if (imageButton != null) {
            i = R.id.btnChatMenu;
            ImageButton imageButton2 = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnChatMenu);
            if (imageButton2 != null) {
                i = R.id.btnChatNew;
                ImageButton imageButton3 = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnChatNew);
                if (imageButton3 != null) {
                    i = R.id.btnSendMessage;
                    ImageButton imageButton4 = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnSendMessage);
                    if (imageButton4 != null) {
                        i = R.id.cardInputContainer;
                        if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardInputContainer)) != null) {
                            i = R.id.chipMode;
                            LinearLayout linearLayout = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.chipMode);
                            if (linearLayout != null) {
                                i = R.id.chipPersona;
                                LinearLayout linearLayout2 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.chipPersona);
                                if (linearLayout2 != null) {
                                    i = R.id.etMessageInput;
                                    EditText editText = (EditText) AbstractC2197a.m4578c(inflate, R.id.etMessageInput);
                                    if (editText != null) {
                                        i = R.id.layoutChatHeader;
                                        if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.layoutChatHeader)) != null) {
                                            i = R.id.rvChatMessages;
                                            RecyclerView recyclerView = (RecyclerView) AbstractC2197a.m4578c(inflate, R.id.rvChatMessages);
                                            if (recyclerView != null) {
                                                i = R.id.tvChatSubtitle;
                                                if (((TextView) AbstractC2197a.m4578c(inflate, R.id.tvChatSubtitle)) != null) {
                                                    i = R.id.tvChatTitle;
                                                    if (((TextView) AbstractC2197a.m4578c(inflate, R.id.tvChatTitle)) != null) {
                                                        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                                        this.f2054V = new C0437h(constraintLayout, imageButton, imageButton2, imageButton3, imageButton4, linearLayout, linearLayout2, editText, recyclerView);
                                                        AbstractC1547i.m3504d("getRoot(...)", constraintLayout);
                                                        return constraintLayout;
                                                    }
                                                }
                                            }
                                        }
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

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: x */
    public final void mo1379x() {
        this.f5016D = true;
        this.f2054V = null;
    }
}
