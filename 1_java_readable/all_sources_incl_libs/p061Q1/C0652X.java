package p061Q1;

import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC1547i;
import p016E.AbstractC0171a;
import p019E2.C0197c;
import p070S2.AbstractC0730a;
import p088Y1.AbstractC0930j;
import p106d0.AbstractComponentCallbacksC1369t;
import p170u1.AbstractC2197a;

/* renamed from: Q1.X */
/* loaded from: classes.dex */
public final class C0652X extends AbstractComponentCallbacksC1369t {

    /* renamed from: V */
    public C0197c f2219V;

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: A */
    public final void mo1375A(boolean z2) {
        C0197c c0197c;
        C0197c c0197c2;
        if (z2 || (c0197c2 = this.f2219V) == null) {
            if (!z2 || (c0197c = this.f2219V) == null) {
                return;
            }
            ((ConstraintLayout) c0197c.f709c).setVisibility(8);
            return;
        }
        ((ConstraintLayout) c0197c2.f709c).setVisibility(0);
        C0197c c0197c3 = this.f2219V;
        AbstractC1547i.m3502b(c0197c3);
        ConstraintLayout constraintLayout = (ConstraintLayout) c0197c3.f709c;
        AbstractC1547i.m3504d("getRoot(...)", constraintLayout);
        AbstractC0730a.m1576c(constraintLayout);
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: C */
    public final void mo1376C() {
        this.f5016D = true;
        C0197c c0197c = this.f2219V;
        if (c0197c != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) c0197c.f709c;
            AbstractC1547i.m3504d("getRoot(...)", constraintLayout);
            AbstractC0730a.m1576c(constraintLayout);
        }
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: G */
    public final void mo1377G(View view) {
        AbstractC1547i.m3505e("view", view);
        C0197c c0197c = this.f2219V;
        AbstractC1547i.m3502b(c0197c);
        ConstraintLayout constraintLayout = (ConstraintLayout) c0197c.f709c;
        AbstractC1547i.m3504d("getRoot(...)", constraintLayout);
        AbstractC0730a.m1576c(constraintLayout);
    }

    /* renamed from: Q */
    public final int m1435Q(int i) {
        return (int) (i * m3287l().getDisplayMetrics().density);
    }

    /* renamed from: R */
    public final int m1436R(int i) {
        TypedValue typedValue = new TypedValue();
        m3275K().getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.data;
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: w */
    public final View mo1378w(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        AbstractC1547i.m3505e("inflater", layoutInflater);
        View inflate = layoutInflater.inflate(R.layout.fragment_updates, viewGroup, false);
        int i = R.id.layoutUpdatesHeader;
        if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.layoutUpdatesHeader)) != null) {
            i = R.id.updatesList;
            LinearLayout linearLayout = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.updatesList);
            if (linearLayout != null) {
                this.f2219V = new C0197c((ConstraintLayout) inflate, 3, linearLayout);
                List<C0651W> m1931g0 = AbstractC0930j.m1931g0(new C0651W("Agent tasks", "Verified actions and recovery", "JARVIS observes the current screen, checks action results, tracks progress, and stops safely when the UI is unclear.", "FEATURE"), new C0651W("Floating avatar", "Always-on or working-only display", "Choose an avatar, double-tap for compact task progress, drag it anywhere on screen, and choose a dock edge in Settings.", "FEATURE"), new C0651W("Task progress", "Four-step compact status", "The task HUD shows the goal, recent steps, a running indicator, completed checks, and a subdued dark progress line.", "FEATURE"), new C0651W("Silent execution", "Quiet task automation", "When enabled, task narration is muted while ordinary conversation stays audible.", "FEATURE"), new C0651W("WhatsApp", "Saved contact lookup", "Contact aliases are supported. Grant Contacts permission first; JARVIS will report a missing permission separately from a name mismatch.", "FEATURE"), new C0651W("Phone calls", "Permission-aware calling", "Normal calls require Contacts and Phone permissions. WhatsApp calls use WhatsApp and do not place a cellular call.", "FEATURE"), new C0651W("Google Flow / AI Studio", "Browser input diagnostics", "The captured Flow run could not verify the prompt input in Chrome. Some editor fields are not exposed to Accessibility; screen sharing must be active and have a fresh frame for visual targeting. The captured logs did not show a Google AI Studio page, so that failure still needs a fresh log capture.", "DIAGNOSTIC"), new C0651W("Instagram", "Bulk action safety", "Bulk tasks track list progress and require end-of-list evidence. The captured run repeatedly reached the action limit and did not establish completion; avoid treating an unverified result as done.", "DIAGNOSTIC"), new C0651W("Spotify", "Song search and playback checks", "Searches can inspect results and verify playback before reporting success; physical-device behavior still depends on the Spotify screen and account.", "FEATURE"), new C0651W("Permissions", "Per-feature access status", "The System Authorizations page lists microphone, location, notifications, overlay, Accessibility, contacts, phone, camera, Bluetooth, battery, and brightness access.", "FEATURE"), new C0651W("AI persona", "Operator profile preview", "Preview your selected assistant voice and the name it will use before activating the persona.", "FEATURE"), new C0651W("Appearance", "Sunset theme by default", "Fresh installs start with the sunset theme; you can still select other themes in Settings.", "FEATURE"));
                C0197c c0197c = this.f2219V;
                AbstractC1547i.m3502b(c0197c);
                LinearLayout linearLayout2 = (LinearLayout) c0197c.f710d;
                linearLayout2.removeAllViews();
                for (C0651W c0651w : m1931g0) {
                    LinearLayout linearLayout3 = new LinearLayout(m3275K());
                    linearLayout3.setOrientation(1);
                    linearLayout3.setBackground(AbstractC0171a.m391b(m3275K(), R.drawable.bg_jarvis_card));
                    linearLayout3.setPadding(m1435Q(18), m1435Q(18), m1435Q(18), m1435Q(18));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.bottomMargin = m1435Q(14);
                    linearLayout3.setLayoutParams(layoutParams);
                    TextView textView = new TextView(m3275K());
                    String upperCase = c0651w.f2215a.toUpperCase(Locale.ROOT);
                    AbstractC1547i.m3504d("toUpperCase(...)", upperCase);
                    textView.setText(upperCase.concat(AbstractC1547i.m3501a(c0651w.f2218d, "DIAGNOSTIC") ? "  ·  DIAGNOSTIC" : GeminiConstants.RELEASE_API_KEY));
                    textView.setTextSize(12.0f);
                    textView.setTypeface(textView.getTypeface(), 1);
                    textView.setTextColor(m1436R(R.attr.themeAccent));
                    linearLayout3.addView(textView);
                    TextView textView2 = new TextView(m3275K());
                    textView2.setText(c0651w.f2216b);
                    textView2.setTextSize(15.0f);
                    textView2.setTypeface(textView2.getTypeface(), 1);
                    textView2.setTextColor(m1436R(R.attr.themeTextPrimary));
                    textView2.setPadding(0, m1435Q(8), 0, m1435Q(5));
                    linearLayout3.addView(textView2);
                    TextView textView3 = new TextView(m3275K());
                    textView3.setText(c0651w.f2217c);
                    textView3.setTextSize(13.0f);
                    textView3.setTextColor(m1436R(R.attr.themeTextMuted));
                    textView3.setLineSpacing(m1435Q(2), 1.0f);
                    linearLayout3.addView(textView3);
                    linearLayout2.addView(linearLayout3);
                }
                C0197c c0197c2 = this.f2219V;
                AbstractC1547i.m3502b(c0197c2);
                ConstraintLayout constraintLayout = (ConstraintLayout) c0197c2.f709c;
                AbstractC1547i.m3504d("getRoot(...)", constraintLayout);
                return constraintLayout;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: x */
    public final void mo1379x() {
        this.f5016D = true;
        this.f2219V = null;
    }
}
