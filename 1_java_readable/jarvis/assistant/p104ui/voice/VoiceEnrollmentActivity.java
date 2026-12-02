package com.jarvis.assistant.p104ui.voice;

import android.content.Context;
import android.content.res.ColorStateList;
import android.media.AudioRecord;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.AbstractC1023Y;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.jarvis.assistant.R;
import com.jarvis.assistant.p104ui.voice.VoiceEnrollmentActivity;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p016E.AbstractC0172b;
import p026G1.C0241b;
import p037J0.C0366a;
import p038J1.C0373b;
import p040K2.AbstractC0415l;
import p042L0.C0429b;
import p043L1.C0432c;
import p061Q1.C0654b;
import p061Q1.DialogInterfaceOnClickListenerC0676x;
import p070S2.AbstractC0730a;
import p073T1.C0737e;
import p085X1.C0911g;
import p085X1.C0914j;
import p088Y1.AbstractC0930j;
import p105d.C1327h;
import p106d0.C1333E;
import p120h.AbstractActivityC1430i;
import p120h.C1423b;
import p133k2.InterfaceC1528l;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.C2151m0;
import p170u1.AbstractC2197a;
import p178w2.C2269v;
import p189z1.AbstractC2407j;

/* loaded from: classes.dex */
public final class VoiceEnrollmentActivity extends AbstractActivityC1430i {

    /* renamed from: M */
    public static final /* synthetic */ int f4775M = 0;

    /* renamed from: B */
    public C0432c f4776B;

    /* renamed from: F */
    public int f4780F;

    /* renamed from: G */
    public boolean f4781G;

    /* renamed from: H */
    public boolean f4782H;

    /* renamed from: I */
    public C2151m0 f4783I;

    /* renamed from: J */
    public AudioRecord f4784J;

    /* renamed from: C */
    public final C0911g f4777C = new C0911g(new C0241b(12));

    /* renamed from: D */
    public final List f4778D = AbstractC0930j.m1931g0("\"Hey Jarvis, wake up\"", "\"Jarvis, turn on the flashlight\"", "\"Jarvis, what is the weather today?\"");

    /* renamed from: E */
    public final ArrayList f4779E = new ArrayList();

    /* renamed from: K */
    public final ByteArrayOutputStream f4785K = new ByteArrayOutputStream();

    /* renamed from: L */
    public final C1327h f4786L = m2475l(new C1333E(2), new C0654b(2, this));

    @Override // p120h.AbstractActivityC1430i, p096b.AbstractActivityC1120o, android.app.Activity
    public final void onCreate(Bundle bundle) {
        final int i = 1;
        final int i3 = 2;
        final int i4 = 0;
        AbstractC0730a.m1577d(this);
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_voice_enrollment, (ViewGroup) null, false);
        int i5 = R.id.btnBack;
        ImageButton imageButton = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnBack);
        if (imageButton != null) {
            i5 = R.id.btnClearProfile;
            MaterialButton materialButton = (MaterialButton) AbstractC2197a.m4578c(inflate, R.id.btnClearProfile);
            if (materialButton != null) {
                i5 = R.id.btnRecordSample;
                MaterialButton materialButton2 = (MaterialButton) AbstractC2197a.m4578c(inflate, R.id.btnRecordSample);
                if (materialButton2 != null) {
                    i5 = R.id.btnTestVoice;
                    MaterialButton materialButton3 = (MaterialButton) AbstractC2197a.m4578c(inflate, R.id.btnTestVoice);
                    if (materialButton3 != null) {
                        i5 = R.id.cardEnrollment;
                        if (((MaterialCardView) AbstractC2197a.m4578c(inflate, R.id.cardEnrollment)) != null) {
                            i5 = R.id.layoutTestResult;
                            LinearLayout linearLayout = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.layoutTestResult);
                            if (linearLayout != null) {
                                i5 = R.id.rbBalanced;
                                RadioButton radioButton = (RadioButton) AbstractC2197a.m4578c(inflate, R.id.rbBalanced);
                                if (radioButton != null) {
                                    i5 = R.id.rbRelaxed;
                                    RadioButton radioButton2 = (RadioButton) AbstractC2197a.m4578c(inflate, R.id.rbRelaxed);
                                    if (radioButton2 != null) {
                                        i5 = R.id.rbStrict;
                                        RadioButton radioButton3 = (RadioButton) AbstractC2197a.m4578c(inflate, R.id.rbStrict);
                                        if (radioButton3 != null) {
                                            i5 = R.id.rgSensitivity;
                                            RadioGroup radioGroup = (RadioGroup) AbstractC2197a.m4578c(inflate, R.id.rgSensitivity);
                                            if (radioGroup != null) {
                                                i5 = R.id.switchOwnerOnly;
                                                MaterialSwitch materialSwitch = (MaterialSwitch) AbstractC2197a.m4578c(inflate, R.id.switchOwnerOnly);
                                                if (materialSwitch != null) {
                                                    i5 = R.id.tvEnrollmentStatus;
                                                    TextView textView = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvEnrollmentStatus);
                                                    if (textView != null) {
                                                        i5 = R.id.tvHeaderTitle;
                                                        if (((TextView) AbstractC2197a.m4578c(inflate, R.id.tvHeaderTitle)) != null) {
                                                            i5 = R.id.tvPromptInstruction;
                                                            if (((TextView) AbstractC2197a.m4578c(inflate, R.id.tvPromptInstruction)) != null) {
                                                                i5 = R.id.tvPromptPhrase;
                                                                TextView textView2 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvPromptPhrase);
                                                                if (textView2 != null) {
                                                                    i5 = R.id.tvRecordFeedback;
                                                                    TextView textView3 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvRecordFeedback);
                                                                    if (textView3 != null) {
                                                                        i5 = R.id.tvStatusDescription;
                                                                        TextView textView4 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvStatusDescription);
                                                                        if (textView4 != null) {
                                                                            i5 = R.id.tvStep1Dot;
                                                                            TextView textView5 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvStep1Dot);
                                                                            if (textView5 != null) {
                                                                                i5 = R.id.tvStep2Dot;
                                                                                TextView textView6 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvStep2Dot);
                                                                                if (textView6 != null) {
                                                                                    i5 = R.id.tvStep3Dot;
                                                                                    TextView textView7 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvStep3Dot);
                                                                                    if (textView7 != null) {
                                                                                        i5 = R.id.tvStepIndicator;
                                                                                        TextView textView8 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvStepIndicator);
                                                                                        if (textView8 != null) {
                                                                                            i5 = R.id.tvTestDetails;
                                                                                            TextView textView9 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvTestDetails);
                                                                                            if (textView9 != null) {
                                                                                                i5 = R.id.tvTestVerdict;
                                                                                                TextView textView10 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvTestVerdict);
                                                                                                if (textView10 != null) {
                                                                                                    i5 = R.id.viewStatusDot;
                                                                                                    View m4578c = AbstractC2197a.m4578c(inflate, R.id.viewStatusDot);
                                                                                                    if (m4578c != null) {
                                                                                                        LinearLayout linearLayout2 = (LinearLayout) inflate;
                                                                                                        this.f4776B = new C0432c(linearLayout2, imageButton, materialButton, materialButton2, materialButton3, linearLayout, radioButton, radioButton2, radioButton3, radioGroup, materialSwitch, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, m4578c);
                                                                                                        setContentView(linearLayout2);
                                                                                                        C0432c c0432c = this.f4776B;
                                                                                                        if (c0432c == null) {
                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        LinearLayout linearLayout3 = c0432c.f1533a;
                                                                                                        AbstractC1547i.m3504d("getRoot(...)", linearLayout3);
                                                                                                        AbstractC0730a.m1576c(linearLayout3);
                                                                                                        C0432c c0432c2 = this.f4776B;
                                                                                                        if (c0432c2 == null) {
                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((ImageButton) c0432c2.f1540h).setOnClickListener(new View.OnClickListener(this) { // from class: U1.a

                                                                                                            /* renamed from: c */
                                                                                                            public final /* synthetic */ VoiceEnrollmentActivity f2554c;

                                                                                                            {
                                                                                                                this.f2554c = this;
                                                                                                            }

                                                                                                            @Override // android.view.View.OnClickListener
                                                                                                            public final void onClick(View view) {
                                                                                                                final int i6 = 0;
                                                                                                                final int i7 = 1;
                                                                                                                final VoiceEnrollmentActivity voiceEnrollmentActivity = this.f2554c;
                                                                                                                switch (i4) {
                                                                                                                    case 0:
                                                                                                                        int i8 = VoiceEnrollmentActivity.f4775M;
                                                                                                                        voiceEnrollmentActivity.finish();
                                                                                                                        return;
                                                                                                                    case 1:
                                                                                                                        boolean z2 = voiceEnrollmentActivity.f4781G;
                                                                                                                        ByteArrayOutputStream byteArrayOutputStream = voiceEnrollmentActivity.f4785K;
                                                                                                                        if (!z2) {
                                                                                                                            if (voiceEnrollmentActivity.f4780F >= voiceEnrollmentActivity.f4778D.size()) {
                                                                                                                                voiceEnrollmentActivity.f4779E.clear();
                                                                                                                                voiceEnrollmentActivity.f4780F = 0;
                                                                                                                                voiceEnrollmentActivity.m3157y();
                                                                                                                            }
                                                                                                                            if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                    voiceEnrollmentActivity.f4786L.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            voiceEnrollmentActivity.f4781G = true;
                                                                                                                            C0432c c0432c3 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c3 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c3.f1542j).setText("STOP & PROCESS");
                                                                                                                            C0432c c0432c4 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c4 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c4.f1542j).setBackgroundColor(voiceEnrollmentActivity.getColor(R.color.status_amber));
                                                                                                                            C0432c c0432c5 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c5 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            c0432c5.f1537e.setText("Listening... Speak the phrase above now!");
                                                                                                                            InterfaceC1528l interfaceC1528l = new InterfaceC1528l() { // from class: U1.b
                                                                                                                                @Override // p133k2.InterfaceC1528l
                                                                                                                                public final Object invoke(Object obj) {
                                                                                                                                    C0914j c0914j = C0914j.f3069a;
                                                                                                                                    VoiceEnrollmentActivity voiceEnrollmentActivity2 = voiceEnrollmentActivity;
                                                                                                                                    byte[] bArr = (byte[]) obj;
                                                                                                                                    switch (i6) {
                                                                                                                                        case 0:
                                                                                                                                            int i9 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            int i10 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                    return c0914j;
                                                                                                                                }
                                                                                                                            };
                                                                                                                            voiceEnrollmentActivity.m3156x();
                                                                                                                            byteArrayOutputStream.reset();
                                                                                                                            voiceEnrollmentActivity.f4783I = AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7001b, null, new C0771c(voiceEnrollmentActivity, interfaceC1528l, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        voiceEnrollmentActivity.f4781G = false;
                                                                                                                        voiceEnrollmentActivity.m3156x();
                                                                                                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                                                                                        byteArrayOutputStream.reset();
                                                                                                                        if (byteArray.length >= 12800.0d) {
                                                                                                                            C0432c c0432c6 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c6 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c6.f1542j).setEnabled(false);
                                                                                                                            C0432c c0432c7 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c7 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            c0432c7.f1537e.setText("Analyzing vocal acoustic signature...");
                                                                                                                            AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7000a, null, new C0773e(byteArray, voiceEnrollmentActivity, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        C0432c c0432c8 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c8 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c8.f1542j).setEnabled(true);
                                                                                                                        C0432c c0432c9 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c9 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c9.f1542j).setBackgroundColor(voiceEnrollmentActivity.getColor(R.color.primary_cyan));
                                                                                                                        C0432c c0432c10 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c10 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        c0432c10.f1537e.setText("Recording was too short. Please speak the full phrase and tap Stop.");
                                                                                                                        C0432c c0432c11 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c11 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c11.f1542j).setText(AbstractC0087a.m237j(voiceEnrollmentActivity.f4780F + 1, "RETRY SAMPLE "));
                                                                                                                        return;
                                                                                                                    case 2:
                                                                                                                        boolean z3 = voiceEnrollmentActivity.f4782H;
                                                                                                                        ByteArrayOutputStream byteArrayOutputStream2 = voiceEnrollmentActivity.f4785K;
                                                                                                                        if (!z3) {
                                                                                                                            if (!voiceEnrollmentActivity.m3154v().m792o()) {
                                                                                                                                Toast.makeText(voiceEnrollmentActivity, "Please enroll your voice samples first!", 0).show();
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                    voiceEnrollmentActivity.f4786L.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            voiceEnrollmentActivity.f4782H = true;
                                                                                                                            C0432c c0432c12 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c12 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c12.f1543k).setText("STOP & VERIFY NOW");
                                                                                                                            int m393a = AbstractC0172b.m393a(voiceEnrollmentActivity, R.color.status_amber);
                                                                                                                            C0432c c0432c13 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c13 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c13.f1543k).setTextColor(m393a);
                                                                                                                            C0432c c0432c14 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c14 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c14.f1543k).setStrokeColor(ColorStateList.valueOf(m393a));
                                                                                                                            C0432c c0432c15 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c15 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            c0432c15.f1534b.setVisibility(8);
                                                                                                                            InterfaceC1528l interfaceC1528l2 = new InterfaceC1528l() { // from class: U1.b
                                                                                                                                @Override // p133k2.InterfaceC1528l
                                                                                                                                public final Object invoke(Object obj) {
                                                                                                                                    C0914j c0914j = C0914j.f3069a;
                                                                                                                                    VoiceEnrollmentActivity voiceEnrollmentActivity2 = voiceEnrollmentActivity;
                                                                                                                                    byte[] bArr = (byte[]) obj;
                                                                                                                                    switch (i7) {
                                                                                                                                        case 0:
                                                                                                                                            int i9 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            int i10 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                    return c0914j;
                                                                                                                                }
                                                                                                                            };
                                                                                                                            voiceEnrollmentActivity.m3156x();
                                                                                                                            byteArrayOutputStream2.reset();
                                                                                                                            voiceEnrollmentActivity.f4783I = AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7001b, null, new C0771c(voiceEnrollmentActivity, interfaceC1528l2, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        voiceEnrollmentActivity.f4782H = false;
                                                                                                                        voiceEnrollmentActivity.m3156x();
                                                                                                                        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                                                                                                        byteArrayOutputStream2.reset();
                                                                                                                        C0432c c0432c16 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c16 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c16.f1543k).setText("TEST VOICE MATCH (SPEAK NOW)");
                                                                                                                        TypedValue typedValue = new TypedValue();
                                                                                                                        voiceEnrollmentActivity.getTheme().resolveAttribute(R.attr.themeAccent, typedValue, true);
                                                                                                                        int i9 = typedValue.data;
                                                                                                                        if (i9 == 0) {
                                                                                                                            i9 = AbstractC0172b.m393a(voiceEnrollmentActivity, R.color.primary_cyan);
                                                                                                                        }
                                                                                                                        C0432c c0432c17 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c17 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c17.f1543k).setTextColor(i9);
                                                                                                                        C0432c c0432c18 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c18 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c18.f1543k).setStrokeColor(ColorStateList.valueOf(i9));
                                                                                                                        if (byteArray2.length >= 12800.0d) {
                                                                                                                            C0432c c0432c19 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c19 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c19.f1543k).setEnabled(false);
                                                                                                                            AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7000a, null, new C0775g(byteArray2, voiceEnrollmentActivity, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        C0432c c0432c20 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c20 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        c0432c20.f1534b.setVisibility(0);
                                                                                                                        C0432c c0432c21 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c21 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((TextView) c0432c21.f1553u).setText("RECORDING TOO SHORT");
                                                                                                                        C0432c c0432c22 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c22 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((TextView) c0432c22.f1553u).setTextColor(voiceEnrollmentActivity.getColor(R.color.status_amber));
                                                                                                                        C0432c c0432c23 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c23 != null) {
                                                                                                                            ((TextView) c0432c23.f1552t).setText("Please speak a full sentence (at least 1-2 seconds) to verify voice match.");
                                                                                                                            return;
                                                                                                                        } else {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                    default:
                                                                                                                        int i10 = VoiceEnrollmentActivity.f4775M;
                                                                                                                        C0429b c0429b = new C0429b(voiceEnrollmentActivity);
                                                                                                                        C1423b c1423b = (C1423b) c0429b.f654c;
                                                                                                                        c1423b.f5273d = "Reset Voice Profile?";
                                                                                                                        c1423b.f5275f = "This will remove your enrolled voiceprint. Jarvis will respond to all voices until you re-train.";
                                                                                                                        c0429b.m1023e("RESET", new DialogInterfaceOnClickListenerC0676x(voiceEnrollmentActivity, 3));
                                                                                                                        c1423b.f5278i = "CANCEL";
                                                                                                                        c0429b.m423d();
                                                                                                                        return;
                                                                                                                }
                                                                                                            }
                                                                                                        });
                                                                                                        C2269v c2269v = AbstractC2407j.f8134a;
                                                                                                        Context applicationContext = getApplicationContext();
                                                                                                        AbstractC1547i.m3504d("getApplicationContext(...)", applicationContext);
                                                                                                        AbstractC2407j.m4972b(applicationContext, AbstractC1023Y.m2215e(this));
                                                                                                        m3155w();
                                                                                                        C0432c c0432c3 = this.f4776B;
                                                                                                        if (c0432c3 == null) {
                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((MaterialSwitch) c0432c3.f1548p).setOnCheckedChangeListener(new C0366a(i3, this));
                                                                                                        C0432c c0432c4 = this.f4776B;
                                                                                                        if (c0432c4 == null) {
                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((MaterialButton) c0432c4.f1542j).setOnClickListener(new View.OnClickListener(this) { // from class: U1.a

                                                                                                            /* renamed from: c */
                                                                                                            public final /* synthetic */ VoiceEnrollmentActivity f2554c;

                                                                                                            {
                                                                                                                this.f2554c = this;
                                                                                                            }

                                                                                                            @Override // android.view.View.OnClickListener
                                                                                                            public final void onClick(View view) {
                                                                                                                final int i6 = 0;
                                                                                                                final int i7 = 1;
                                                                                                                final VoiceEnrollmentActivity voiceEnrollmentActivity = this.f2554c;
                                                                                                                switch (i) {
                                                                                                                    case 0:
                                                                                                                        int i8 = VoiceEnrollmentActivity.f4775M;
                                                                                                                        voiceEnrollmentActivity.finish();
                                                                                                                        return;
                                                                                                                    case 1:
                                                                                                                        boolean z2 = voiceEnrollmentActivity.f4781G;
                                                                                                                        ByteArrayOutputStream byteArrayOutputStream = voiceEnrollmentActivity.f4785K;
                                                                                                                        if (!z2) {
                                                                                                                            if (voiceEnrollmentActivity.f4780F >= voiceEnrollmentActivity.f4778D.size()) {
                                                                                                                                voiceEnrollmentActivity.f4779E.clear();
                                                                                                                                voiceEnrollmentActivity.f4780F = 0;
                                                                                                                                voiceEnrollmentActivity.m3157y();
                                                                                                                            }
                                                                                                                            if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                    voiceEnrollmentActivity.f4786L.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            voiceEnrollmentActivity.f4781G = true;
                                                                                                                            C0432c c0432c32 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c32 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c32.f1542j).setText("STOP & PROCESS");
                                                                                                                            C0432c c0432c42 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c42 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c42.f1542j).setBackgroundColor(voiceEnrollmentActivity.getColor(R.color.status_amber));
                                                                                                                            C0432c c0432c5 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c5 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            c0432c5.f1537e.setText("Listening... Speak the phrase above now!");
                                                                                                                            InterfaceC1528l interfaceC1528l = new InterfaceC1528l() { // from class: U1.b
                                                                                                                                @Override // p133k2.InterfaceC1528l
                                                                                                                                public final Object invoke(Object obj) {
                                                                                                                                    C0914j c0914j = C0914j.f3069a;
                                                                                                                                    VoiceEnrollmentActivity voiceEnrollmentActivity2 = voiceEnrollmentActivity;
                                                                                                                                    byte[] bArr = (byte[]) obj;
                                                                                                                                    switch (i6) {
                                                                                                                                        case 0:
                                                                                                                                            int i9 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            int i10 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                    return c0914j;
                                                                                                                                }
                                                                                                                            };
                                                                                                                            voiceEnrollmentActivity.m3156x();
                                                                                                                            byteArrayOutputStream.reset();
                                                                                                                            voiceEnrollmentActivity.f4783I = AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7001b, null, new C0771c(voiceEnrollmentActivity, interfaceC1528l, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        voiceEnrollmentActivity.f4781G = false;
                                                                                                                        voiceEnrollmentActivity.m3156x();
                                                                                                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                                                                                        byteArrayOutputStream.reset();
                                                                                                                        if (byteArray.length >= 12800.0d) {
                                                                                                                            C0432c c0432c6 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c6 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c6.f1542j).setEnabled(false);
                                                                                                                            C0432c c0432c7 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c7 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            c0432c7.f1537e.setText("Analyzing vocal acoustic signature...");
                                                                                                                            AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7000a, null, new C0773e(byteArray, voiceEnrollmentActivity, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        C0432c c0432c8 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c8 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c8.f1542j).setEnabled(true);
                                                                                                                        C0432c c0432c9 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c9 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c9.f1542j).setBackgroundColor(voiceEnrollmentActivity.getColor(R.color.primary_cyan));
                                                                                                                        C0432c c0432c10 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c10 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        c0432c10.f1537e.setText("Recording was too short. Please speak the full phrase and tap Stop.");
                                                                                                                        C0432c c0432c11 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c11 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c11.f1542j).setText(AbstractC0087a.m237j(voiceEnrollmentActivity.f4780F + 1, "RETRY SAMPLE "));
                                                                                                                        return;
                                                                                                                    case 2:
                                                                                                                        boolean z3 = voiceEnrollmentActivity.f4782H;
                                                                                                                        ByteArrayOutputStream byteArrayOutputStream2 = voiceEnrollmentActivity.f4785K;
                                                                                                                        if (!z3) {
                                                                                                                            if (!voiceEnrollmentActivity.m3154v().m792o()) {
                                                                                                                                Toast.makeText(voiceEnrollmentActivity, "Please enroll your voice samples first!", 0).show();
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                    voiceEnrollmentActivity.f4786L.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            voiceEnrollmentActivity.f4782H = true;
                                                                                                                            C0432c c0432c12 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c12 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c12.f1543k).setText("STOP & VERIFY NOW");
                                                                                                                            int m393a = AbstractC0172b.m393a(voiceEnrollmentActivity, R.color.status_amber);
                                                                                                                            C0432c c0432c13 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c13 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c13.f1543k).setTextColor(m393a);
                                                                                                                            C0432c c0432c14 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c14 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c14.f1543k).setStrokeColor(ColorStateList.valueOf(m393a));
                                                                                                                            C0432c c0432c15 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c15 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            c0432c15.f1534b.setVisibility(8);
                                                                                                                            InterfaceC1528l interfaceC1528l2 = new InterfaceC1528l() { // from class: U1.b
                                                                                                                                @Override // p133k2.InterfaceC1528l
                                                                                                                                public final Object invoke(Object obj) {
                                                                                                                                    C0914j c0914j = C0914j.f3069a;
                                                                                                                                    VoiceEnrollmentActivity voiceEnrollmentActivity2 = voiceEnrollmentActivity;
                                                                                                                                    byte[] bArr = (byte[]) obj;
                                                                                                                                    switch (i7) {
                                                                                                                                        case 0:
                                                                                                                                            int i9 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            int i10 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                    return c0914j;
                                                                                                                                }
                                                                                                                            };
                                                                                                                            voiceEnrollmentActivity.m3156x();
                                                                                                                            byteArrayOutputStream2.reset();
                                                                                                                            voiceEnrollmentActivity.f4783I = AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7001b, null, new C0771c(voiceEnrollmentActivity, interfaceC1528l2, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        voiceEnrollmentActivity.f4782H = false;
                                                                                                                        voiceEnrollmentActivity.m3156x();
                                                                                                                        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                                                                                                        byteArrayOutputStream2.reset();
                                                                                                                        C0432c c0432c16 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c16 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c16.f1543k).setText("TEST VOICE MATCH (SPEAK NOW)");
                                                                                                                        TypedValue typedValue = new TypedValue();
                                                                                                                        voiceEnrollmentActivity.getTheme().resolveAttribute(R.attr.themeAccent, typedValue, true);
                                                                                                                        int i9 = typedValue.data;
                                                                                                                        if (i9 == 0) {
                                                                                                                            i9 = AbstractC0172b.m393a(voiceEnrollmentActivity, R.color.primary_cyan);
                                                                                                                        }
                                                                                                                        C0432c c0432c17 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c17 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c17.f1543k).setTextColor(i9);
                                                                                                                        C0432c c0432c18 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c18 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c18.f1543k).setStrokeColor(ColorStateList.valueOf(i9));
                                                                                                                        if (byteArray2.length >= 12800.0d) {
                                                                                                                            C0432c c0432c19 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c19 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c19.f1543k).setEnabled(false);
                                                                                                                            AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7000a, null, new C0775g(byteArray2, voiceEnrollmentActivity, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        C0432c c0432c20 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c20 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        c0432c20.f1534b.setVisibility(0);
                                                                                                                        C0432c c0432c21 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c21 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((TextView) c0432c21.f1553u).setText("RECORDING TOO SHORT");
                                                                                                                        C0432c c0432c22 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c22 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((TextView) c0432c22.f1553u).setTextColor(voiceEnrollmentActivity.getColor(R.color.status_amber));
                                                                                                                        C0432c c0432c23 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c23 != null) {
                                                                                                                            ((TextView) c0432c23.f1552t).setText("Please speak a full sentence (at least 1-2 seconds) to verify voice match.");
                                                                                                                            return;
                                                                                                                        } else {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                    default:
                                                                                                                        int i10 = VoiceEnrollmentActivity.f4775M;
                                                                                                                        C0429b c0429b = new C0429b(voiceEnrollmentActivity);
                                                                                                                        C1423b c1423b = (C1423b) c0429b.f654c;
                                                                                                                        c1423b.f5273d = "Reset Voice Profile?";
                                                                                                                        c1423b.f5275f = "This will remove your enrolled voiceprint. Jarvis will respond to all voices until you re-train.";
                                                                                                                        c0429b.m1023e("RESET", new DialogInterfaceOnClickListenerC0676x(voiceEnrollmentActivity, 3));
                                                                                                                        c1423b.f5278i = "CANCEL";
                                                                                                                        c0429b.m423d();
                                                                                                                        return;
                                                                                                                }
                                                                                                            }
                                                                                                        });
                                                                                                        C0432c c0432c5 = this.f4776B;
                                                                                                        if (c0432c5 == null) {
                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((MaterialButton) c0432c5.f1543k).setOnClickListener(new View.OnClickListener(this) { // from class: U1.a

                                                                                                            /* renamed from: c */
                                                                                                            public final /* synthetic */ VoiceEnrollmentActivity f2554c;

                                                                                                            {
                                                                                                                this.f2554c = this;
                                                                                                            }

                                                                                                            @Override // android.view.View.OnClickListener
                                                                                                            public final void onClick(View view) {
                                                                                                                final int i6 = 0;
                                                                                                                final int i7 = 1;
                                                                                                                final VoiceEnrollmentActivity voiceEnrollmentActivity = this.f2554c;
                                                                                                                switch (i3) {
                                                                                                                    case 0:
                                                                                                                        int i8 = VoiceEnrollmentActivity.f4775M;
                                                                                                                        voiceEnrollmentActivity.finish();
                                                                                                                        return;
                                                                                                                    case 1:
                                                                                                                        boolean z2 = voiceEnrollmentActivity.f4781G;
                                                                                                                        ByteArrayOutputStream byteArrayOutputStream = voiceEnrollmentActivity.f4785K;
                                                                                                                        if (!z2) {
                                                                                                                            if (voiceEnrollmentActivity.f4780F >= voiceEnrollmentActivity.f4778D.size()) {
                                                                                                                                voiceEnrollmentActivity.f4779E.clear();
                                                                                                                                voiceEnrollmentActivity.f4780F = 0;
                                                                                                                                voiceEnrollmentActivity.m3157y();
                                                                                                                            }
                                                                                                                            if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                    voiceEnrollmentActivity.f4786L.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            voiceEnrollmentActivity.f4781G = true;
                                                                                                                            C0432c c0432c32 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c32 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c32.f1542j).setText("STOP & PROCESS");
                                                                                                                            C0432c c0432c42 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c42 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c42.f1542j).setBackgroundColor(voiceEnrollmentActivity.getColor(R.color.status_amber));
                                                                                                                            C0432c c0432c52 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c52 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            c0432c52.f1537e.setText("Listening... Speak the phrase above now!");
                                                                                                                            InterfaceC1528l interfaceC1528l = new InterfaceC1528l() { // from class: U1.b
                                                                                                                                @Override // p133k2.InterfaceC1528l
                                                                                                                                public final Object invoke(Object obj) {
                                                                                                                                    C0914j c0914j = C0914j.f3069a;
                                                                                                                                    VoiceEnrollmentActivity voiceEnrollmentActivity2 = voiceEnrollmentActivity;
                                                                                                                                    byte[] bArr = (byte[]) obj;
                                                                                                                                    switch (i6) {
                                                                                                                                        case 0:
                                                                                                                                            int i9 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            int i10 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                    return c0914j;
                                                                                                                                }
                                                                                                                            };
                                                                                                                            voiceEnrollmentActivity.m3156x();
                                                                                                                            byteArrayOutputStream.reset();
                                                                                                                            voiceEnrollmentActivity.f4783I = AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7001b, null, new C0771c(voiceEnrollmentActivity, interfaceC1528l, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        voiceEnrollmentActivity.f4781G = false;
                                                                                                                        voiceEnrollmentActivity.m3156x();
                                                                                                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                                                                                        byteArrayOutputStream.reset();
                                                                                                                        if (byteArray.length >= 12800.0d) {
                                                                                                                            C0432c c0432c6 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c6 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c6.f1542j).setEnabled(false);
                                                                                                                            C0432c c0432c7 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c7 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            c0432c7.f1537e.setText("Analyzing vocal acoustic signature...");
                                                                                                                            AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7000a, null, new C0773e(byteArray, voiceEnrollmentActivity, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        C0432c c0432c8 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c8 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c8.f1542j).setEnabled(true);
                                                                                                                        C0432c c0432c9 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c9 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c9.f1542j).setBackgroundColor(voiceEnrollmentActivity.getColor(R.color.primary_cyan));
                                                                                                                        C0432c c0432c10 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c10 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        c0432c10.f1537e.setText("Recording was too short. Please speak the full phrase and tap Stop.");
                                                                                                                        C0432c c0432c11 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c11 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c11.f1542j).setText(AbstractC0087a.m237j(voiceEnrollmentActivity.f4780F + 1, "RETRY SAMPLE "));
                                                                                                                        return;
                                                                                                                    case 2:
                                                                                                                        boolean z3 = voiceEnrollmentActivity.f4782H;
                                                                                                                        ByteArrayOutputStream byteArrayOutputStream2 = voiceEnrollmentActivity.f4785K;
                                                                                                                        if (!z3) {
                                                                                                                            if (!voiceEnrollmentActivity.m3154v().m792o()) {
                                                                                                                                Toast.makeText(voiceEnrollmentActivity, "Please enroll your voice samples first!", 0).show();
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                    voiceEnrollmentActivity.f4786L.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            voiceEnrollmentActivity.f4782H = true;
                                                                                                                            C0432c c0432c12 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c12 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c12.f1543k).setText("STOP & VERIFY NOW");
                                                                                                                            int m393a = AbstractC0172b.m393a(voiceEnrollmentActivity, R.color.status_amber);
                                                                                                                            C0432c c0432c13 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c13 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c13.f1543k).setTextColor(m393a);
                                                                                                                            C0432c c0432c14 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c14 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c14.f1543k).setStrokeColor(ColorStateList.valueOf(m393a));
                                                                                                                            C0432c c0432c15 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c15 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            c0432c15.f1534b.setVisibility(8);
                                                                                                                            InterfaceC1528l interfaceC1528l2 = new InterfaceC1528l() { // from class: U1.b
                                                                                                                                @Override // p133k2.InterfaceC1528l
                                                                                                                                public final Object invoke(Object obj) {
                                                                                                                                    C0914j c0914j = C0914j.f3069a;
                                                                                                                                    VoiceEnrollmentActivity voiceEnrollmentActivity2 = voiceEnrollmentActivity;
                                                                                                                                    byte[] bArr = (byte[]) obj;
                                                                                                                                    switch (i7) {
                                                                                                                                        case 0:
                                                                                                                                            int i9 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            int i10 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                    return c0914j;
                                                                                                                                }
                                                                                                                            };
                                                                                                                            voiceEnrollmentActivity.m3156x();
                                                                                                                            byteArrayOutputStream2.reset();
                                                                                                                            voiceEnrollmentActivity.f4783I = AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7001b, null, new C0771c(voiceEnrollmentActivity, interfaceC1528l2, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        voiceEnrollmentActivity.f4782H = false;
                                                                                                                        voiceEnrollmentActivity.m3156x();
                                                                                                                        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                                                                                                        byteArrayOutputStream2.reset();
                                                                                                                        C0432c c0432c16 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c16 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c16.f1543k).setText("TEST VOICE MATCH (SPEAK NOW)");
                                                                                                                        TypedValue typedValue = new TypedValue();
                                                                                                                        voiceEnrollmentActivity.getTheme().resolveAttribute(R.attr.themeAccent, typedValue, true);
                                                                                                                        int i9 = typedValue.data;
                                                                                                                        if (i9 == 0) {
                                                                                                                            i9 = AbstractC0172b.m393a(voiceEnrollmentActivity, R.color.primary_cyan);
                                                                                                                        }
                                                                                                                        C0432c c0432c17 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c17 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c17.f1543k).setTextColor(i9);
                                                                                                                        C0432c c0432c18 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c18 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c18.f1543k).setStrokeColor(ColorStateList.valueOf(i9));
                                                                                                                        if (byteArray2.length >= 12800.0d) {
                                                                                                                            C0432c c0432c19 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c19 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c19.f1543k).setEnabled(false);
                                                                                                                            AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7000a, null, new C0775g(byteArray2, voiceEnrollmentActivity, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        C0432c c0432c20 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c20 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        c0432c20.f1534b.setVisibility(0);
                                                                                                                        C0432c c0432c21 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c21 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((TextView) c0432c21.f1553u).setText("RECORDING TOO SHORT");
                                                                                                                        C0432c c0432c22 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c22 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((TextView) c0432c22.f1553u).setTextColor(voiceEnrollmentActivity.getColor(R.color.status_amber));
                                                                                                                        C0432c c0432c23 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c23 != null) {
                                                                                                                            ((TextView) c0432c23.f1552t).setText("Please speak a full sentence (at least 1-2 seconds) to verify voice match.");
                                                                                                                            return;
                                                                                                                        } else {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                    default:
                                                                                                                        int i10 = VoiceEnrollmentActivity.f4775M;
                                                                                                                        C0429b c0429b = new C0429b(voiceEnrollmentActivity);
                                                                                                                        C1423b c1423b = (C1423b) c0429b.f654c;
                                                                                                                        c1423b.f5273d = "Reset Voice Profile?";
                                                                                                                        c1423b.f5275f = "This will remove your enrolled voiceprint. Jarvis will respond to all voices until you re-train.";
                                                                                                                        c0429b.m1023e("RESET", new DialogInterfaceOnClickListenerC0676x(voiceEnrollmentActivity, 3));
                                                                                                                        c1423b.f5278i = "CANCEL";
                                                                                                                        c0429b.m423d();
                                                                                                                        return;
                                                                                                                }
                                                                                                            }
                                                                                                        });
                                                                                                        C0432c c0432c6 = this.f4776B;
                                                                                                        if (c0432c6 == null) {
                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((RadioGroup) c0432c6.f1547o).setOnCheckedChangeListener(new C0737e(this, i));
                                                                                                        C0432c c0432c7 = this.f4776B;
                                                                                                        if (c0432c7 == null) {
                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        final int i6 = 3;
                                                                                                        ((MaterialButton) c0432c7.f1541i).setOnClickListener(new View.OnClickListener(this) { // from class: U1.a

                                                                                                            /* renamed from: c */
                                                                                                            public final /* synthetic */ VoiceEnrollmentActivity f2554c;

                                                                                                            {
                                                                                                                this.f2554c = this;
                                                                                                            }

                                                                                                            @Override // android.view.View.OnClickListener
                                                                                                            public final void onClick(View view) {
                                                                                                                final int i62 = 0;
                                                                                                                final int i7 = 1;
                                                                                                                final VoiceEnrollmentActivity voiceEnrollmentActivity = this.f2554c;
                                                                                                                switch (i6) {
                                                                                                                    case 0:
                                                                                                                        int i8 = VoiceEnrollmentActivity.f4775M;
                                                                                                                        voiceEnrollmentActivity.finish();
                                                                                                                        return;
                                                                                                                    case 1:
                                                                                                                        boolean z2 = voiceEnrollmentActivity.f4781G;
                                                                                                                        ByteArrayOutputStream byteArrayOutputStream = voiceEnrollmentActivity.f4785K;
                                                                                                                        if (!z2) {
                                                                                                                            if (voiceEnrollmentActivity.f4780F >= voiceEnrollmentActivity.f4778D.size()) {
                                                                                                                                voiceEnrollmentActivity.f4779E.clear();
                                                                                                                                voiceEnrollmentActivity.f4780F = 0;
                                                                                                                                voiceEnrollmentActivity.m3157y();
                                                                                                                            }
                                                                                                                            if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                    voiceEnrollmentActivity.f4786L.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            voiceEnrollmentActivity.f4781G = true;
                                                                                                                            C0432c c0432c32 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c32 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c32.f1542j).setText("STOP & PROCESS");
                                                                                                                            C0432c c0432c42 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c42 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c42.f1542j).setBackgroundColor(voiceEnrollmentActivity.getColor(R.color.status_amber));
                                                                                                                            C0432c c0432c52 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c52 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            c0432c52.f1537e.setText("Listening... Speak the phrase above now!");
                                                                                                                            InterfaceC1528l interfaceC1528l = new InterfaceC1528l() { // from class: U1.b
                                                                                                                                @Override // p133k2.InterfaceC1528l
                                                                                                                                public final Object invoke(Object obj) {
                                                                                                                                    C0914j c0914j = C0914j.f3069a;
                                                                                                                                    VoiceEnrollmentActivity voiceEnrollmentActivity2 = voiceEnrollmentActivity;
                                                                                                                                    byte[] bArr = (byte[]) obj;
                                                                                                                                    switch (i62) {
                                                                                                                                        case 0:
                                                                                                                                            int i9 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            int i10 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                    return c0914j;
                                                                                                                                }
                                                                                                                            };
                                                                                                                            voiceEnrollmentActivity.m3156x();
                                                                                                                            byteArrayOutputStream.reset();
                                                                                                                            voiceEnrollmentActivity.f4783I = AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7001b, null, new C0771c(voiceEnrollmentActivity, interfaceC1528l, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        voiceEnrollmentActivity.f4781G = false;
                                                                                                                        voiceEnrollmentActivity.m3156x();
                                                                                                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                                                                                        byteArrayOutputStream.reset();
                                                                                                                        if (byteArray.length >= 12800.0d) {
                                                                                                                            C0432c c0432c62 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c62 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c62.f1542j).setEnabled(false);
                                                                                                                            C0432c c0432c72 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c72 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            c0432c72.f1537e.setText("Analyzing vocal acoustic signature...");
                                                                                                                            AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7000a, null, new C0773e(byteArray, voiceEnrollmentActivity, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        C0432c c0432c8 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c8 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c8.f1542j).setEnabled(true);
                                                                                                                        C0432c c0432c9 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c9 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c9.f1542j).setBackgroundColor(voiceEnrollmentActivity.getColor(R.color.primary_cyan));
                                                                                                                        C0432c c0432c10 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c10 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        c0432c10.f1537e.setText("Recording was too short. Please speak the full phrase and tap Stop.");
                                                                                                                        C0432c c0432c11 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c11 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c11.f1542j).setText(AbstractC0087a.m237j(voiceEnrollmentActivity.f4780F + 1, "RETRY SAMPLE "));
                                                                                                                        return;
                                                                                                                    case 2:
                                                                                                                        boolean z3 = voiceEnrollmentActivity.f4782H;
                                                                                                                        ByteArrayOutputStream byteArrayOutputStream2 = voiceEnrollmentActivity.f4785K;
                                                                                                                        if (!z3) {
                                                                                                                            if (!voiceEnrollmentActivity.m3154v().m792o()) {
                                                                                                                                Toast.makeText(voiceEnrollmentActivity, "Please enroll your voice samples first!", 0).show();
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                if (AbstractC0415l.m966h(voiceEnrollmentActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                                                    voiceEnrollmentActivity.f4786L.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            voiceEnrollmentActivity.f4782H = true;
                                                                                                                            C0432c c0432c12 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c12 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c12.f1543k).setText("STOP & VERIFY NOW");
                                                                                                                            int m393a = AbstractC0172b.m393a(voiceEnrollmentActivity, R.color.status_amber);
                                                                                                                            C0432c c0432c13 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c13 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c13.f1543k).setTextColor(m393a);
                                                                                                                            C0432c c0432c14 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c14 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c14.f1543k).setStrokeColor(ColorStateList.valueOf(m393a));
                                                                                                                            C0432c c0432c15 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c15 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            c0432c15.f1534b.setVisibility(8);
                                                                                                                            InterfaceC1528l interfaceC1528l2 = new InterfaceC1528l() { // from class: U1.b
                                                                                                                                @Override // p133k2.InterfaceC1528l
                                                                                                                                public final Object invoke(Object obj) {
                                                                                                                                    C0914j c0914j = C0914j.f3069a;
                                                                                                                                    VoiceEnrollmentActivity voiceEnrollmentActivity2 = voiceEnrollmentActivity;
                                                                                                                                    byte[] bArr = (byte[]) obj;
                                                                                                                                    switch (i7) {
                                                                                                                                        case 0:
                                                                                                                                            int i9 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            int i10 = VoiceEnrollmentActivity.f4775M;
                                                                                                                                            AbstractC1547i.m3505e("pcmChunk", bArr);
                                                                                                                                            voiceEnrollmentActivity2.f4785K.write(bArr);
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                    return c0914j;
                                                                                                                                }
                                                                                                                            };
                                                                                                                            voiceEnrollmentActivity.m3156x();
                                                                                                                            byteArrayOutputStream2.reset();
                                                                                                                            voiceEnrollmentActivity.f4783I = AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7001b, null, new C0771c(voiceEnrollmentActivity, interfaceC1528l2, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        voiceEnrollmentActivity.f4782H = false;
                                                                                                                        voiceEnrollmentActivity.m3156x();
                                                                                                                        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                                                                                                        byteArrayOutputStream2.reset();
                                                                                                                        C0432c c0432c16 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c16 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c16.f1543k).setText("TEST VOICE MATCH (SPEAK NOW)");
                                                                                                                        TypedValue typedValue = new TypedValue();
                                                                                                                        voiceEnrollmentActivity.getTheme().resolveAttribute(R.attr.themeAccent, typedValue, true);
                                                                                                                        int i9 = typedValue.data;
                                                                                                                        if (i9 == 0) {
                                                                                                                            i9 = AbstractC0172b.m393a(voiceEnrollmentActivity, R.color.primary_cyan);
                                                                                                                        }
                                                                                                                        C0432c c0432c17 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c17 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c17.f1543k).setTextColor(i9);
                                                                                                                        C0432c c0432c18 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c18 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((MaterialButton) c0432c18.f1543k).setStrokeColor(ColorStateList.valueOf(i9));
                                                                                                                        if (byteArray2.length >= 12800.0d) {
                                                                                                                            C0432c c0432c19 = voiceEnrollmentActivity.f4776B;
                                                                                                                            if (c0432c19 == null) {
                                                                                                                                AbstractC1547i.m3508h("binding");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            ((MaterialButton) c0432c19.f1543k).setEnabled(false);
                                                                                                                            AbstractC2168v.m4514q(AbstractC1023Y.m2215e(voiceEnrollmentActivity), AbstractC2103C.f7000a, null, new C0775g(byteArray2, voiceEnrollmentActivity, null), 2);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        C0432c c0432c20 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c20 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        c0432c20.f1534b.setVisibility(0);
                                                                                                                        C0432c c0432c21 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c21 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((TextView) c0432c21.f1553u).setText("RECORDING TOO SHORT");
                                                                                                                        C0432c c0432c22 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c22 == null) {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        ((TextView) c0432c22.f1553u).setTextColor(voiceEnrollmentActivity.getColor(R.color.status_amber));
                                                                                                                        C0432c c0432c23 = voiceEnrollmentActivity.f4776B;
                                                                                                                        if (c0432c23 != null) {
                                                                                                                            ((TextView) c0432c23.f1552t).setText("Please speak a full sentence (at least 1-2 seconds) to verify voice match.");
                                                                                                                            return;
                                                                                                                        } else {
                                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                    default:
                                                                                                                        int i10 = VoiceEnrollmentActivity.f4775M;
                                                                                                                        C0429b c0429b = new C0429b(voiceEnrollmentActivity);
                                                                                                                        C1423b c1423b = (C1423b) c0429b.f654c;
                                                                                                                        c1423b.f5273d = "Reset Voice Profile?";
                                                                                                                        c1423b.f5275f = "This will remove your enrolled voiceprint. Jarvis will respond to all voices until you re-train.";
                                                                                                                        c0429b.m1023e("RESET", new DialogInterfaceOnClickListenerC0676x(voiceEnrollmentActivity, 3));
                                                                                                                        c1423b.f5278i = "CANCEL";
                                                                                                                        c0429b.m423d();
                                                                                                                        return;
                                                                                                                }
                                                                                                            }
                                                                                                        });
                                                                                                        if (AbstractC0415l.m966h(this, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                            this.f4786L.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                            return;
                                                                                                        }
                                                                                                        return;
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
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i5)));
    }

    @Override // p120h.AbstractActivityC1430i, android.app.Activity
    public final void onDestroy() {
        m3156x();
        super.onDestroy();
    }

    /* renamed from: v */
    public final C0373b m3154v() {
        return (C0373b) this.f4777C.getValue();
    }

    /* renamed from: w */
    public final void m3155w() {
        boolean m792o = m3154v().m792o();
        boolean z2 = m3154v().m793p() && m792o;
        C0432c c0432c = this.f4776B;
        if (c0432c == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        ((MaterialSwitch) c0432c.f1548p).setChecked(z2);
        C0432c c0432c2 = this.f4776B;
        if (c0432c2 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        ((MaterialSwitch) c0432c2.f1548p).setEnabled(m792o);
        if (m792o) {
            C0432c c0432c3 = this.f4776B;
            if (c0432c3 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0432c3.f1535c.setText(z2 ? "OWNER VOICE: ACTIVE" : "OWNER VOICE: PAUSED");
            C0432c c0432c4 = this.f4776B;
            if (c0432c4 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0432c4.f1535c.setTextColor(getColor(z2 ? R.color.primary_cyan : R.color.text_secondary));
            C0432c c0432c5 = this.f4776B;
            if (c0432c5 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0432c5.f1538f.setText("Jarvis is calibrated to your voice. Any speech or commands from other people are automatically blocked.");
            C0432c c0432c6 = this.f4776B;
            if (c0432c6 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0432c6.f1554v.setBackgroundResource(R.drawable.circle_cyan);
        } else {
            C0432c c0432c7 = this.f4776B;
            if (c0432c7 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0432c7.f1535c.setText("OWNER VOICE: NOT ENROLLED");
            C0432c c0432c8 = this.f4776B;
            if (c0432c8 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0432c8.f1535c.setTextColor(getColor(R.color.status_amber));
            C0432c c0432c9 = this.f4776B;
            if (c0432c9 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0432c9.f1538f.setText("Enroll 3 voice samples below. Once saved, Jarvis will respond ONLY to you and ignore anyone else.");
        }
        float m785h = m3154v().m785h();
        if (m785h <= 0.64f) {
            C0432c c0432c10 = this.f4776B;
            if (c0432c10 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((RadioButton) c0432c10.f1546n).setChecked(true);
        } else if (m785h >= 0.76f) {
            C0432c c0432c11 = this.f4776B;
            if (c0432c11 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((RadioButton) c0432c11.f1545m).setChecked(true);
        } else {
            C0432c c0432c12 = this.f4776B;
            if (c0432c12 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((RadioButton) c0432c12.f1544l).setChecked(true);
        }
        m3157y();
    }

    /* renamed from: x */
    public final void m3156x() {
        C2151m0 c2151m0 = this.f4783I;
        if (c2151m0 != null) {
            c2151m0.mo4431a(null);
        }
        this.f4783I = null;
        try {
            AudioRecord audioRecord = this.f4784J;
            if (audioRecord != null) {
                audioRecord.stop();
            }
            AudioRecord audioRecord2 = this.f4784J;
            if (audioRecord2 != null) {
                audioRecord2.release();
            }
        } catch (Exception unused) {
        }
        this.f4784J = null;
    }

    /* renamed from: y */
    public final void m3157y() {
        int i = this.f4780F;
        List list = this.f4778D;
        if (i < list.size()) {
            C0432c c0432c = this.f4776B;
            if (c0432c == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((TextView) c0432c.f1551s).setText(AbstractC0087a.m238k(this.f4780F + 1, "TRAIN STEP ", " OF 3"));
            C0432c c0432c2 = this.f4776B;
            if (c0432c2 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0432c2.f1536d.setText((CharSequence) list.get(this.f4780F));
            C0432c c0432c3 = this.f4776B;
            if (c0432c3 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((MaterialButton) c0432c3.f1542j).setText("TAP & SPEAK PHRASE");
            C0432c c0432c4 = this.f4776B;
            if (c0432c4 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0432c4.f1537e.setText(AbstractC0087a.m237j(this.f4780F + 1, "Tap to start recording sample "));
        } else {
            C0432c c0432c5 = this.f4776B;
            if (c0432c5 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((TextView) c0432c5.f1551s).setText("ENROLLMENT COMPLETE");
            C0432c c0432c6 = this.f4776B;
            if (c0432c6 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0432c6.f1536d.setText("All 3 samples registered!");
            C0432c c0432c7 = this.f4776B;
            if (c0432c7 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((MaterialButton) c0432c7.f1542j).setText("RE-RECORD SAMPLES");
            C0432c c0432c8 = this.f4776B;
            if (c0432c8 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0432c8.f1537e.setText("Owner voice profile is active and secured.");
        }
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(R.attr.themeAccent, typedValue, true);
        int i3 = typedValue.data;
        if (i3 == 0) {
            i3 = AbstractC0172b.m393a(this, R.color.primary_cyan);
        }
        TypedValue typedValue2 = new TypedValue();
        getTheme().resolveAttribute(R.attr.themeTextMuted, typedValue2, true);
        int i4 = typedValue2.data;
        if (i4 == 0) {
            i4 = AbstractC0172b.m393a(this, R.color.text_muted);
        }
        int m393a = AbstractC0172b.m393a(this, R.color.status_green);
        C0432c c0432c9 = this.f4776B;
        if (c0432c9 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        ArrayList arrayList = this.f4779E;
        c0432c9.f1539g.setTextColor(arrayList.size() >= 1 ? m393a : this.f4780F == 0 ? i3 : i4);
        C0432c c0432c10 = this.f4776B;
        if (c0432c10 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        ((TextView) c0432c10.f1549q).setTextColor(arrayList.size() >= 2 ? m393a : this.f4780F == 1 ? i3 : i4);
        C0432c c0432c11 = this.f4776B;
        if (c0432c11 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        if (arrayList.size() >= 3) {
            i3 = m393a;
        } else if (this.f4780F != 2) {
            i3 = i4;
        }
        ((TextView) c0432c11.f1550r).setTextColor(i3);
    }
}
