package com.jarvis.assistant.p104ui.settings;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.jarvis.assistant.p104ui.settings.PersonaActivity;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p012D.RunnableC0140a;
import p026G1.C0241b;
import p038J1.C0373b;
import p043L1.C0435f;
import p065R1.C0717h;
import p070S2.AbstractC0730a;
import p085X1.C0911g;
import p120h.AbstractActivityC1430i;
import p163s2.AbstractC2049j;
import p170u1.AbstractC2197a;

/* loaded from: classes.dex */
public final class PersonaActivity extends AbstractActivityC1430i {

    /* renamed from: E */
    public static final /* synthetic */ int f4767E = 0;

    /* renamed from: B */
    public C0435f f4768B;

    /* renamed from: C */
    public final C0911g f4769C = new C0911g(new C0241b(9));

    /* renamed from: D */
    public String f4770D = GeminiConstants.PERSONALITY_ASSISTANT;

    /* JADX WARN: Code restructure failed: missing block: B:100:0x017d, code lost:
    
        if (r1.equals(com.jarvis.assistant.data.model.GeminiConstants.PERSONALITY_TECHGPT_X) == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0186, code lost:
    
        if (r1.equals(com.jarvis.assistant.data.model.GeminiConstants.PERSONALITY_BOYFRIEND) == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0174, code lost:
    
        if (r1.equals(com.jarvis.assistant.data.model.GeminiConstants.PERSONALITY_GIRLFRIEND) != false) goto L66;
     */
    @Override // p120h.AbstractActivityC1430i, p096b.AbstractActivityC1120o, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        String str;
        AbstractC0730a.m1577d(this);
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_persona, (ViewGroup) null, false);
        int i = R.id.btnActivatePersona;
        MaterialButton materialButton = (MaterialButton) AbstractC2197a.m4578c(inflate, R.id.btnActivatePersona);
        if (materialButton != null) {
            i = R.id.btnBack;
            ImageButton imageButton = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnBack);
            if (imageButton != null) {
                i = R.id.cardPersonaBoyfriend;
                LinearLayout linearLayout = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardPersonaBoyfriend);
                if (linearLayout != null) {
                    i = R.id.cardPersonaGirlfriend;
                    LinearLayout linearLayout2 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardPersonaGirlfriend);
                    if (linearLayout2 != null) {
                        i = R.id.cardPersonaJarvis;
                        LinearLayout linearLayout3 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardPersonaJarvis);
                        if (linearLayout3 != null) {
                            i = R.id.cardPersonaTechGpt;
                            LinearLayout linearLayout4 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardPersonaTechGpt);
                            if (linearLayout4 != null) {
                                i = R.id.etUserName;
                                TextInputEditText textInputEditText = (TextInputEditText) AbstractC2197a.m4578c(inflate, R.id.etUserName);
                                if (textInputEditText != null) {
                                    i = R.id.layoutBottomBar;
                                    if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.layoutBottomBar)) != null) {
                                        i = R.id.rbSelectBoyfriend;
                                        RadioButton radioButton = (RadioButton) AbstractC2197a.m4578c(inflate, R.id.rbSelectBoyfriend);
                                        if (radioButton != null) {
                                            i = R.id.rbSelectGirlfriend;
                                            RadioButton radioButton2 = (RadioButton) AbstractC2197a.m4578c(inflate, R.id.rbSelectGirlfriend);
                                            if (radioButton2 != null) {
                                                i = R.id.rbSelectJarvis;
                                                RadioButton radioButton3 = (RadioButton) AbstractC2197a.m4578c(inflate, R.id.rbSelectJarvis);
                                                if (radioButton3 != null) {
                                                    i = R.id.rbSelectTechGpt;
                                                    RadioButton radioButton4 = (RadioButton) AbstractC2197a.m4578c(inflate, R.id.rbSelectTechGpt);
                                                    if (radioButton4 != null) {
                                                        i = R.id.rbVoiceAoede;
                                                        RadioButton radioButton5 = (RadioButton) AbstractC2197a.m4578c(inflate, R.id.rbVoiceAoede);
                                                        if (radioButton5 != null) {
                                                            i = R.id.rbVoiceCharon;
                                                            RadioButton radioButton6 = (RadioButton) AbstractC2197a.m4578c(inflate, R.id.rbVoiceCharon);
                                                            if (radioButton6 != null) {
                                                                i = R.id.rbVoiceFenrir;
                                                                RadioButton radioButton7 = (RadioButton) AbstractC2197a.m4578c(inflate, R.id.rbVoiceFenrir);
                                                                if (radioButton7 != null) {
                                                                    i = R.id.rbVoiceKore;
                                                                    RadioButton radioButton8 = (RadioButton) AbstractC2197a.m4578c(inflate, R.id.rbVoiceKore);
                                                                    if (radioButton8 != null) {
                                                                        i = R.id.rbVoicePuck;
                                                                        RadioButton radioButton9 = (RadioButton) AbstractC2197a.m4578c(inflate, R.id.rbVoicePuck);
                                                                        if (radioButton9 != null) {
                                                                            i = R.id.rgVoiceGroup;
                                                                            if (((RadioGroup) AbstractC2197a.m4578c(inflate, R.id.rgVoiceGroup)) != null) {
                                                                                i = R.id.scrollPersona;
                                                                                ScrollView scrollView = (ScrollView) AbstractC2197a.m4578c(inflate, R.id.scrollPersona);
                                                                                if (scrollView != null) {
                                                                                    i = R.id.topBar;
                                                                                    if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.topBar)) != null) {
                                                                                        i = R.id.tvPersonaGreeting;
                                                                                        TextView textView = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvPersonaGreeting);
                                                                                        if (textView != null) {
                                                                                            i = R.id.tvPersonaPreview;
                                                                                            TextView textView2 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvPersonaPreview);
                                                                                            if (textView2 != null) {
                                                                                                ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                                                                                this.f4768B = new C0435f(constraintLayout, materialButton, imageButton, linearLayout, linearLayout2, linearLayout3, linearLayout4, textInputEditText, radioButton, radioButton2, radioButton3, radioButton4, radioButton5, radioButton6, radioButton7, radioButton8, radioButton9, scrollView, textView, textView2);
                                                                                                setContentView(constraintLayout);
                                                                                                C0435f c0435f = this.f4768B;
                                                                                                if (c0435f == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                ConstraintLayout constraintLayout2 = c0435f.f1582a;
                                                                                                AbstractC1547i.m3504d("getRoot(...)", constraintLayout2);
                                                                                                AbstractC0730a.m1576c(constraintLayout2);
                                                                                                C0435f c0435f2 = this.f4768B;
                                                                                                if (c0435f2 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                final int i3 = 0;
                                                                                                c0435f2.f1584c.setOnClickListener(new View.OnClickListener(this) { // from class: T1.i

                                                                                                    /* renamed from: c */
                                                                                                    public final /* synthetic */ PersonaActivity f2449c;

                                                                                                    {
                                                                                                        this.f2449c = this;
                                                                                                    }

                                                                                                    @Override // android.view.View.OnClickListener
                                                                                                    public final void onClick(View view) {
                                                                                                        String obj;
                                                                                                        String str2 = GeminiConstants.PERSONALITY_ASSISTANT;
                                                                                                        PersonaActivity personaActivity = this.f2449c;
                                                                                                        switch (i3) {
                                                                                                            case 0:
                                                                                                                int i4 = PersonaActivity.f4767E;
                                                                                                                personaActivity.finish();
                                                                                                                return;
                                                                                                            case 1:
                                                                                                                int i5 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_ASSISTANT, true);
                                                                                                                return;
                                                                                                            case 2:
                                                                                                                int i6 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_GIRLFRIEND, true);
                                                                                                                return;
                                                                                                            case 3:
                                                                                                                int i7 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_BOYFRIEND, true);
                                                                                                                return;
                                                                                                            case 4:
                                                                                                                int i8 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_TECHGPT_X, true);
                                                                                                                return;
                                                                                                            default:
                                                                                                                C0435f c0435f3 = personaActivity.f4768B;
                                                                                                                String str3 = null;
                                                                                                                if (c0435f3 == null) {
                                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                Editable text = c0435f3.f1589h.getText();
                                                                                                                if (text != null && (obj = text.toString()) != null) {
                                                                                                                    str3 = AbstractC2049j.m4303h1(obj).toString();
                                                                                                                }
                                                                                                                if (str3 == null || AbstractC2049j.m4286Q0(str3)) {
                                                                                                                    personaActivity.m3145v().m798u("jarvisxali");
                                                                                                                } else {
                                                                                                                    personaActivity.m3145v().m798u(str3);
                                                                                                                }
                                                                                                                String m3146w = personaActivity.m3146w();
                                                                                                                C0373b m3145v = personaActivity.m3145v();
                                                                                                                m3145v.getClass();
                                                                                                                m3145v.f1314a.edit().putString("key_voice", m3146w).apply();
                                                                                                                C0373b m3145v2 = personaActivity.m3145v();
                                                                                                                String str4 = personaActivity.f4770D;
                                                                                                                m3145v2.getClass();
                                                                                                                AbstractC1547i.m3505e("value", str4);
                                                                                                                m3145v2.f1314a.edit().putString("key_personality", str4).apply();
                                                                                                                String str5 = personaActivity.f4770D;
                                                                                                                int hashCode = str5.hashCode();
                                                                                                                if (hashCode != -1742045991) {
                                                                                                                    if (hashCode != 227578102) {
                                                                                                                        if (hashCode == 1414683081 && str5.equals(GeminiConstants.PERSONALITY_GIRLFRIEND)) {
                                                                                                                            str2 = "Pari (Girlfriend Mode)";
                                                                                                                        }
                                                                                                                    } else if (str5.equals(GeminiConstants.PERSONALITY_TECHGPT_X)) {
                                                                                                                        str2 = "jarvisxali Neural Core";
                                                                                                                    }
                                                                                                                } else if (str5.equals(GeminiConstants.PERSONALITY_BOYFRIEND)) {
                                                                                                                    str2 = "Kabir (Boyfriend Mode)";
                                                                                                                }
                                                                                                                Toast.makeText(personaActivity, AbstractC0087a.m225C("Activated: ", str2, " with ", m3146w, " Voice"), 1).show();
                                                                                                                personaActivity.finish();
                                                                                                                return;
                                                                                                        }
                                                                                                    }
                                                                                                });
                                                                                                String m786i = m3145v().m786i();
                                                                                                int hashCode = m786i.hashCode();
                                                                                                if (hashCode == -1742045991) {
                                                                                                    str = GeminiConstants.PERSONALITY_BOYFRIEND;
                                                                                                } else if (hashCode != 227578102) {
                                                                                                    if (hashCode == 1414683081) {
                                                                                                        str = GeminiConstants.PERSONALITY_GIRLFRIEND;
                                                                                                    }
                                                                                                    str = GeminiConstants.PERSONALITY_ASSISTANT;
                                                                                                } else {
                                                                                                    str = GeminiConstants.PERSONALITY_TECHGPT_X;
                                                                                                }
                                                                                                m3147x(str, false);
                                                                                                C0435f c0435f3 = this.f4768B;
                                                                                                if (c0435f3 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                String m791n = m3145v().m791n();
                                                                                                if (AbstractC2049j.m4286Q0(m791n)) {
                                                                                                    m791n = "jarvisxali";
                                                                                                }
                                                                                                c0435f3.f1589h.setText(m791n);
                                                                                                SharedPreferences sharedPreferences = m3145v().f1314a;
                                                                                                String str2 = GeminiConstants.DEFAULT_VOICE;
                                                                                                String string = sharedPreferences.getString("key_voice", GeminiConstants.DEFAULT_VOICE);
                                                                                                if (string != null) {
                                                                                                    str2 = string;
                                                                                                }
                                                                                                m3148y(str2);
                                                                                                m3149z();
                                                                                                C0435f c0435f4 = this.f4768B;
                                                                                                if (c0435f4 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0435f4.f1599r.post(new RunnableC0140a(5, this));
                                                                                                C0435f c0435f5 = this.f4768B;
                                                                                                if (c0435f5 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0435f5.f1589h.addTextChangedListener(new C0717h(this, 1));
                                                                                                C0435f c0435f6 = this.f4768B;
                                                                                                if (c0435f6 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                final int i4 = 1;
                                                                                                c0435f6.f1587f.setOnClickListener(new View.OnClickListener(this) { // from class: T1.i

                                                                                                    /* renamed from: c */
                                                                                                    public final /* synthetic */ PersonaActivity f2449c;

                                                                                                    {
                                                                                                        this.f2449c = this;
                                                                                                    }

                                                                                                    @Override // android.view.View.OnClickListener
                                                                                                    public final void onClick(View view) {
                                                                                                        String obj;
                                                                                                        String str22 = GeminiConstants.PERSONALITY_ASSISTANT;
                                                                                                        PersonaActivity personaActivity = this.f2449c;
                                                                                                        switch (i4) {
                                                                                                            case 0:
                                                                                                                int i42 = PersonaActivity.f4767E;
                                                                                                                personaActivity.finish();
                                                                                                                return;
                                                                                                            case 1:
                                                                                                                int i5 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_ASSISTANT, true);
                                                                                                                return;
                                                                                                            case 2:
                                                                                                                int i6 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_GIRLFRIEND, true);
                                                                                                                return;
                                                                                                            case 3:
                                                                                                                int i7 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_BOYFRIEND, true);
                                                                                                                return;
                                                                                                            case 4:
                                                                                                                int i8 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_TECHGPT_X, true);
                                                                                                                return;
                                                                                                            default:
                                                                                                                C0435f c0435f32 = personaActivity.f4768B;
                                                                                                                String str3 = null;
                                                                                                                if (c0435f32 == null) {
                                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                Editable text = c0435f32.f1589h.getText();
                                                                                                                if (text != null && (obj = text.toString()) != null) {
                                                                                                                    str3 = AbstractC2049j.m4303h1(obj).toString();
                                                                                                                }
                                                                                                                if (str3 == null || AbstractC2049j.m4286Q0(str3)) {
                                                                                                                    personaActivity.m3145v().m798u("jarvisxali");
                                                                                                                } else {
                                                                                                                    personaActivity.m3145v().m798u(str3);
                                                                                                                }
                                                                                                                String m3146w = personaActivity.m3146w();
                                                                                                                C0373b m3145v = personaActivity.m3145v();
                                                                                                                m3145v.getClass();
                                                                                                                m3145v.f1314a.edit().putString("key_voice", m3146w).apply();
                                                                                                                C0373b m3145v2 = personaActivity.m3145v();
                                                                                                                String str4 = personaActivity.f4770D;
                                                                                                                m3145v2.getClass();
                                                                                                                AbstractC1547i.m3505e("value", str4);
                                                                                                                m3145v2.f1314a.edit().putString("key_personality", str4).apply();
                                                                                                                String str5 = personaActivity.f4770D;
                                                                                                                int hashCode2 = str5.hashCode();
                                                                                                                if (hashCode2 != -1742045991) {
                                                                                                                    if (hashCode2 != 227578102) {
                                                                                                                        if (hashCode2 == 1414683081 && str5.equals(GeminiConstants.PERSONALITY_GIRLFRIEND)) {
                                                                                                                            str22 = "Pari (Girlfriend Mode)";
                                                                                                                        }
                                                                                                                    } else if (str5.equals(GeminiConstants.PERSONALITY_TECHGPT_X)) {
                                                                                                                        str22 = "jarvisxali Neural Core";
                                                                                                                    }
                                                                                                                } else if (str5.equals(GeminiConstants.PERSONALITY_BOYFRIEND)) {
                                                                                                                    str22 = "Kabir (Boyfriend Mode)";
                                                                                                                }
                                                                                                                Toast.makeText(personaActivity, AbstractC0087a.m225C("Activated: ", str22, " with ", m3146w, " Voice"), 1).show();
                                                                                                                personaActivity.finish();
                                                                                                                return;
                                                                                                        }
                                                                                                    }
                                                                                                });
                                                                                                C0435f c0435f7 = this.f4768B;
                                                                                                if (c0435f7 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                final int i5 = 2;
                                                                                                c0435f7.f1586e.setOnClickListener(new View.OnClickListener(this) { // from class: T1.i

                                                                                                    /* renamed from: c */
                                                                                                    public final /* synthetic */ PersonaActivity f2449c;

                                                                                                    {
                                                                                                        this.f2449c = this;
                                                                                                    }

                                                                                                    @Override // android.view.View.OnClickListener
                                                                                                    public final void onClick(View view) {
                                                                                                        String obj;
                                                                                                        String str22 = GeminiConstants.PERSONALITY_ASSISTANT;
                                                                                                        PersonaActivity personaActivity = this.f2449c;
                                                                                                        switch (i5) {
                                                                                                            case 0:
                                                                                                                int i42 = PersonaActivity.f4767E;
                                                                                                                personaActivity.finish();
                                                                                                                return;
                                                                                                            case 1:
                                                                                                                int i52 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_ASSISTANT, true);
                                                                                                                return;
                                                                                                            case 2:
                                                                                                                int i6 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_GIRLFRIEND, true);
                                                                                                                return;
                                                                                                            case 3:
                                                                                                                int i7 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_BOYFRIEND, true);
                                                                                                                return;
                                                                                                            case 4:
                                                                                                                int i8 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_TECHGPT_X, true);
                                                                                                                return;
                                                                                                            default:
                                                                                                                C0435f c0435f32 = personaActivity.f4768B;
                                                                                                                String str3 = null;
                                                                                                                if (c0435f32 == null) {
                                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                Editable text = c0435f32.f1589h.getText();
                                                                                                                if (text != null && (obj = text.toString()) != null) {
                                                                                                                    str3 = AbstractC2049j.m4303h1(obj).toString();
                                                                                                                }
                                                                                                                if (str3 == null || AbstractC2049j.m4286Q0(str3)) {
                                                                                                                    personaActivity.m3145v().m798u("jarvisxali");
                                                                                                                } else {
                                                                                                                    personaActivity.m3145v().m798u(str3);
                                                                                                                }
                                                                                                                String m3146w = personaActivity.m3146w();
                                                                                                                C0373b m3145v = personaActivity.m3145v();
                                                                                                                m3145v.getClass();
                                                                                                                m3145v.f1314a.edit().putString("key_voice", m3146w).apply();
                                                                                                                C0373b m3145v2 = personaActivity.m3145v();
                                                                                                                String str4 = personaActivity.f4770D;
                                                                                                                m3145v2.getClass();
                                                                                                                AbstractC1547i.m3505e("value", str4);
                                                                                                                m3145v2.f1314a.edit().putString("key_personality", str4).apply();
                                                                                                                String str5 = personaActivity.f4770D;
                                                                                                                int hashCode2 = str5.hashCode();
                                                                                                                if (hashCode2 != -1742045991) {
                                                                                                                    if (hashCode2 != 227578102) {
                                                                                                                        if (hashCode2 == 1414683081 && str5.equals(GeminiConstants.PERSONALITY_GIRLFRIEND)) {
                                                                                                                            str22 = "Pari (Girlfriend Mode)";
                                                                                                                        }
                                                                                                                    } else if (str5.equals(GeminiConstants.PERSONALITY_TECHGPT_X)) {
                                                                                                                        str22 = "jarvisxali Neural Core";
                                                                                                                    }
                                                                                                                } else if (str5.equals(GeminiConstants.PERSONALITY_BOYFRIEND)) {
                                                                                                                    str22 = "Kabir (Boyfriend Mode)";
                                                                                                                }
                                                                                                                Toast.makeText(personaActivity, AbstractC0087a.m225C("Activated: ", str22, " with ", m3146w, " Voice"), 1).show();
                                                                                                                personaActivity.finish();
                                                                                                                return;
                                                                                                        }
                                                                                                    }
                                                                                                });
                                                                                                C0435f c0435f8 = this.f4768B;
                                                                                                if (c0435f8 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                final int i6 = 3;
                                                                                                c0435f8.f1585d.setOnClickListener(new View.OnClickListener(this) { // from class: T1.i

                                                                                                    /* renamed from: c */
                                                                                                    public final /* synthetic */ PersonaActivity f2449c;

                                                                                                    {
                                                                                                        this.f2449c = this;
                                                                                                    }

                                                                                                    @Override // android.view.View.OnClickListener
                                                                                                    public final void onClick(View view) {
                                                                                                        String obj;
                                                                                                        String str22 = GeminiConstants.PERSONALITY_ASSISTANT;
                                                                                                        PersonaActivity personaActivity = this.f2449c;
                                                                                                        switch (i6) {
                                                                                                            case 0:
                                                                                                                int i42 = PersonaActivity.f4767E;
                                                                                                                personaActivity.finish();
                                                                                                                return;
                                                                                                            case 1:
                                                                                                                int i52 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_ASSISTANT, true);
                                                                                                                return;
                                                                                                            case 2:
                                                                                                                int i62 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_GIRLFRIEND, true);
                                                                                                                return;
                                                                                                            case 3:
                                                                                                                int i7 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_BOYFRIEND, true);
                                                                                                                return;
                                                                                                            case 4:
                                                                                                                int i8 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_TECHGPT_X, true);
                                                                                                                return;
                                                                                                            default:
                                                                                                                C0435f c0435f32 = personaActivity.f4768B;
                                                                                                                String str3 = null;
                                                                                                                if (c0435f32 == null) {
                                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                Editable text = c0435f32.f1589h.getText();
                                                                                                                if (text != null && (obj = text.toString()) != null) {
                                                                                                                    str3 = AbstractC2049j.m4303h1(obj).toString();
                                                                                                                }
                                                                                                                if (str3 == null || AbstractC2049j.m4286Q0(str3)) {
                                                                                                                    personaActivity.m3145v().m798u("jarvisxali");
                                                                                                                } else {
                                                                                                                    personaActivity.m3145v().m798u(str3);
                                                                                                                }
                                                                                                                String m3146w = personaActivity.m3146w();
                                                                                                                C0373b m3145v = personaActivity.m3145v();
                                                                                                                m3145v.getClass();
                                                                                                                m3145v.f1314a.edit().putString("key_voice", m3146w).apply();
                                                                                                                C0373b m3145v2 = personaActivity.m3145v();
                                                                                                                String str4 = personaActivity.f4770D;
                                                                                                                m3145v2.getClass();
                                                                                                                AbstractC1547i.m3505e("value", str4);
                                                                                                                m3145v2.f1314a.edit().putString("key_personality", str4).apply();
                                                                                                                String str5 = personaActivity.f4770D;
                                                                                                                int hashCode2 = str5.hashCode();
                                                                                                                if (hashCode2 != -1742045991) {
                                                                                                                    if (hashCode2 != 227578102) {
                                                                                                                        if (hashCode2 == 1414683081 && str5.equals(GeminiConstants.PERSONALITY_GIRLFRIEND)) {
                                                                                                                            str22 = "Pari (Girlfriend Mode)";
                                                                                                                        }
                                                                                                                    } else if (str5.equals(GeminiConstants.PERSONALITY_TECHGPT_X)) {
                                                                                                                        str22 = "jarvisxali Neural Core";
                                                                                                                    }
                                                                                                                } else if (str5.equals(GeminiConstants.PERSONALITY_BOYFRIEND)) {
                                                                                                                    str22 = "Kabir (Boyfriend Mode)";
                                                                                                                }
                                                                                                                Toast.makeText(personaActivity, AbstractC0087a.m225C("Activated: ", str22, " with ", m3146w, " Voice"), 1).show();
                                                                                                                personaActivity.finish();
                                                                                                                return;
                                                                                                        }
                                                                                                    }
                                                                                                });
                                                                                                C0435f c0435f9 = this.f4768B;
                                                                                                if (c0435f9 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                final int i7 = 4;
                                                                                                c0435f9.f1588g.setOnClickListener(new View.OnClickListener(this) { // from class: T1.i

                                                                                                    /* renamed from: c */
                                                                                                    public final /* synthetic */ PersonaActivity f2449c;

                                                                                                    {
                                                                                                        this.f2449c = this;
                                                                                                    }

                                                                                                    @Override // android.view.View.OnClickListener
                                                                                                    public final void onClick(View view) {
                                                                                                        String obj;
                                                                                                        String str22 = GeminiConstants.PERSONALITY_ASSISTANT;
                                                                                                        PersonaActivity personaActivity = this.f2449c;
                                                                                                        switch (i7) {
                                                                                                            case 0:
                                                                                                                int i42 = PersonaActivity.f4767E;
                                                                                                                personaActivity.finish();
                                                                                                                return;
                                                                                                            case 1:
                                                                                                                int i52 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_ASSISTANT, true);
                                                                                                                return;
                                                                                                            case 2:
                                                                                                                int i62 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_GIRLFRIEND, true);
                                                                                                                return;
                                                                                                            case 3:
                                                                                                                int i72 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_BOYFRIEND, true);
                                                                                                                return;
                                                                                                            case 4:
                                                                                                                int i8 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_TECHGPT_X, true);
                                                                                                                return;
                                                                                                            default:
                                                                                                                C0435f c0435f32 = personaActivity.f4768B;
                                                                                                                String str3 = null;
                                                                                                                if (c0435f32 == null) {
                                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                Editable text = c0435f32.f1589h.getText();
                                                                                                                if (text != null && (obj = text.toString()) != null) {
                                                                                                                    str3 = AbstractC2049j.m4303h1(obj).toString();
                                                                                                                }
                                                                                                                if (str3 == null || AbstractC2049j.m4286Q0(str3)) {
                                                                                                                    personaActivity.m3145v().m798u("jarvisxali");
                                                                                                                } else {
                                                                                                                    personaActivity.m3145v().m798u(str3);
                                                                                                                }
                                                                                                                String m3146w = personaActivity.m3146w();
                                                                                                                C0373b m3145v = personaActivity.m3145v();
                                                                                                                m3145v.getClass();
                                                                                                                m3145v.f1314a.edit().putString("key_voice", m3146w).apply();
                                                                                                                C0373b m3145v2 = personaActivity.m3145v();
                                                                                                                String str4 = personaActivity.f4770D;
                                                                                                                m3145v2.getClass();
                                                                                                                AbstractC1547i.m3505e("value", str4);
                                                                                                                m3145v2.f1314a.edit().putString("key_personality", str4).apply();
                                                                                                                String str5 = personaActivity.f4770D;
                                                                                                                int hashCode2 = str5.hashCode();
                                                                                                                if (hashCode2 != -1742045991) {
                                                                                                                    if (hashCode2 != 227578102) {
                                                                                                                        if (hashCode2 == 1414683081 && str5.equals(GeminiConstants.PERSONALITY_GIRLFRIEND)) {
                                                                                                                            str22 = "Pari (Girlfriend Mode)";
                                                                                                                        }
                                                                                                                    } else if (str5.equals(GeminiConstants.PERSONALITY_TECHGPT_X)) {
                                                                                                                        str22 = "jarvisxali Neural Core";
                                                                                                                    }
                                                                                                                } else if (str5.equals(GeminiConstants.PERSONALITY_BOYFRIEND)) {
                                                                                                                    str22 = "Kabir (Boyfriend Mode)";
                                                                                                                }
                                                                                                                Toast.makeText(personaActivity, AbstractC0087a.m225C("Activated: ", str22, " with ", m3146w, " Voice"), 1).show();
                                                                                                                personaActivity.finish();
                                                                                                                return;
                                                                                                        }
                                                                                                    }
                                                                                                });
                                                                                                C0435f c0435f10 = this.f4768B;
                                                                                                if (c0435f10 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                final int i8 = 5;
                                                                                                c0435f10.f1583b.setOnClickListener(new View.OnClickListener(this) { // from class: T1.i

                                                                                                    /* renamed from: c */
                                                                                                    public final /* synthetic */ PersonaActivity f2449c;

                                                                                                    {
                                                                                                        this.f2449c = this;
                                                                                                    }

                                                                                                    @Override // android.view.View.OnClickListener
                                                                                                    public final void onClick(View view) {
                                                                                                        String obj;
                                                                                                        String str22 = GeminiConstants.PERSONALITY_ASSISTANT;
                                                                                                        PersonaActivity personaActivity = this.f2449c;
                                                                                                        switch (i8) {
                                                                                                            case 0:
                                                                                                                int i42 = PersonaActivity.f4767E;
                                                                                                                personaActivity.finish();
                                                                                                                return;
                                                                                                            case 1:
                                                                                                                int i52 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_ASSISTANT, true);
                                                                                                                return;
                                                                                                            case 2:
                                                                                                                int i62 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_GIRLFRIEND, true);
                                                                                                                return;
                                                                                                            case 3:
                                                                                                                int i72 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_BOYFRIEND, true);
                                                                                                                return;
                                                                                                            case 4:
                                                                                                                int i82 = PersonaActivity.f4767E;
                                                                                                                personaActivity.m3147x(GeminiConstants.PERSONALITY_TECHGPT_X, true);
                                                                                                                return;
                                                                                                            default:
                                                                                                                C0435f c0435f32 = personaActivity.f4768B;
                                                                                                                String str3 = null;
                                                                                                                if (c0435f32 == null) {
                                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                Editable text = c0435f32.f1589h.getText();
                                                                                                                if (text != null && (obj = text.toString()) != null) {
                                                                                                                    str3 = AbstractC2049j.m4303h1(obj).toString();
                                                                                                                }
                                                                                                                if (str3 == null || AbstractC2049j.m4286Q0(str3)) {
                                                                                                                    personaActivity.m3145v().m798u("jarvisxali");
                                                                                                                } else {
                                                                                                                    personaActivity.m3145v().m798u(str3);
                                                                                                                }
                                                                                                                String m3146w = personaActivity.m3146w();
                                                                                                                C0373b m3145v = personaActivity.m3145v();
                                                                                                                m3145v.getClass();
                                                                                                                m3145v.f1314a.edit().putString("key_voice", m3146w).apply();
                                                                                                                C0373b m3145v2 = personaActivity.m3145v();
                                                                                                                String str4 = personaActivity.f4770D;
                                                                                                                m3145v2.getClass();
                                                                                                                AbstractC1547i.m3505e("value", str4);
                                                                                                                m3145v2.f1314a.edit().putString("key_personality", str4).apply();
                                                                                                                String str5 = personaActivity.f4770D;
                                                                                                                int hashCode2 = str5.hashCode();
                                                                                                                if (hashCode2 != -1742045991) {
                                                                                                                    if (hashCode2 != 227578102) {
                                                                                                                        if (hashCode2 == 1414683081 && str5.equals(GeminiConstants.PERSONALITY_GIRLFRIEND)) {
                                                                                                                            str22 = "Pari (Girlfriend Mode)";
                                                                                                                        }
                                                                                                                    } else if (str5.equals(GeminiConstants.PERSONALITY_TECHGPT_X)) {
                                                                                                                        str22 = "jarvisxali Neural Core";
                                                                                                                    }
                                                                                                                } else if (str5.equals(GeminiConstants.PERSONALITY_BOYFRIEND)) {
                                                                                                                    str22 = "Kabir (Boyfriend Mode)";
                                                                                                                }
                                                                                                                Toast.makeText(personaActivity, AbstractC0087a.m225C("Activated: ", str22, " with ", m3146w, " Voice"), 1).show();
                                                                                                                personaActivity.finish();
                                                                                                                return;
                                                                                                        }
                                                                                                    }
                                                                                                });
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
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    /* renamed from: v */
    public final C0373b m3145v() {
        return (C0373b) this.f4769C.getValue();
    }

    /* renamed from: w */
    public final String m3146w() {
        C0435f c0435f = this.f4768B;
        if (c0435f == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        if (c0435f.f1594m.isChecked()) {
            return "Aoede";
        }
        C0435f c0435f2 = this.f4768B;
        if (c0435f2 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        if (c0435f2.f1597p.isChecked()) {
            return "Kore";
        }
        C0435f c0435f3 = this.f4768B;
        if (c0435f3 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        if (c0435f3.f1596o.isChecked()) {
            return "Fenrir";
        }
        C0435f c0435f4 = this.f4768B;
        if (c0435f4 != null) {
            return c0435f4.f1595n.isChecked() ? "Charon" : GeminiConstants.DEFAULT_VOICE;
        }
        AbstractC1547i.m3508h("binding");
        throw null;
    }

    /* renamed from: x */
    public final void m3147x(String str, boolean z2) {
        this.f4770D = str;
        C0435f c0435f = this.f4768B;
        if (c0435f == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        c0435f.f1592k.setChecked(str.equals(GeminiConstants.PERSONALITY_ASSISTANT));
        C0435f c0435f2 = this.f4768B;
        if (c0435f2 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        c0435f2.f1591j.setChecked(str.equals(GeminiConstants.PERSONALITY_GIRLFRIEND));
        C0435f c0435f3 = this.f4768B;
        if (c0435f3 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        c0435f3.f1590i.setChecked(str.equals(GeminiConstants.PERSONALITY_BOYFRIEND));
        C0435f c0435f4 = this.f4768B;
        if (c0435f4 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        c0435f4.f1593l.setChecked(str.equals(GeminiConstants.PERSONALITY_TECHGPT_X));
        if (z2) {
            int hashCode = str.hashCode();
            if (hashCode == -1742045991) {
                if (str.equals(GeminiConstants.PERSONALITY_BOYFRIEND)) {
                    m3148y("Fenrir");
                }
                m3148y("Charon");
            } else if (hashCode != 227578102) {
                if (hashCode == 1414683081 && str.equals(GeminiConstants.PERSONALITY_GIRLFRIEND)) {
                    m3148y("Aoede");
                }
                m3148y("Charon");
            } else {
                if (str.equals(GeminiConstants.PERSONALITY_TECHGPT_X)) {
                    m3148y(GeminiConstants.DEFAULT_VOICE);
                }
                m3148y("Charon");
            }
        }
        if (this.f4768B != null) {
            m3149z();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: y */
    public final void m3148y(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        switch (lowerCase.hashCode()) {
            case -1361632331:
                if (lowerCase.equals("charon")) {
                    C0435f c0435f = this.f4768B;
                    if (c0435f != null) {
                        c0435f.f1595n.setChecked(true);
                        return;
                    } else {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                }
                break;
            case -1278128340:
                if (lowerCase.equals("fenrir")) {
                    C0435f c0435f2 = this.f4768B;
                    if (c0435f2 != null) {
                        c0435f2.f1596o.setChecked(true);
                        return;
                    } else {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                }
                break;
            case 3297943:
                if (lowerCase.equals("kore")) {
                    C0435f c0435f3 = this.f4768B;
                    if (c0435f3 != null) {
                        c0435f3.f1597p.setChecked(true);
                        return;
                    } else {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                }
                break;
            case 3452205:
                if (lowerCase.equals("puck")) {
                    C0435f c0435f4 = this.f4768B;
                    if (c0435f4 != null) {
                        c0435f4.f1598q.setChecked(true);
                        return;
                    } else {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                }
                break;
            case 92988600:
                if (lowerCase.equals("aoede")) {
                    C0435f c0435f5 = this.f4768B;
                    if (c0435f5 != null) {
                        c0435f5.f1594m.setChecked(true);
                        return;
                    } else {
                        AbstractC1547i.m3508h("binding");
                        throw null;
                    }
                }
                break;
        }
        C0435f c0435f6 = this.f4768B;
        if (c0435f6 != null) {
            c0435f6.f1598q.setChecked(true);
        } else {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
    }

    /* renamed from: z */
    public final void m3149z() {
        String str;
        String obj;
        if (this.f4768B == null) {
            return;
        }
        String str2 = this.f4770D;
        int hashCode = str2.hashCode();
        if (hashCode == -1742045991) {
            if (str2.equals(GeminiConstants.PERSONALITY_BOYFRIEND)) {
                str = "Kabir";
            }
            str = GeminiConstants.PERSONALITY_ASSISTANT;
        } else if (hashCode != 227578102) {
            if (hashCode == 1414683081 && str2.equals(GeminiConstants.PERSONALITY_GIRLFRIEND)) {
                str = "Pari";
            }
            str = GeminiConstants.PERSONALITY_ASSISTANT;
        } else {
            if (str2.equals(GeminiConstants.PERSONALITY_TECHGPT_X)) {
                str = "jarvisxali";
            }
            str = GeminiConstants.PERSONALITY_ASSISTANT;
        }
        C0435f c0435f = this.f4768B;
        if (c0435f == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        Editable text = c0435f.f1589h.getText();
        String obj2 = (text == null || (obj = text.toString()) == null) ? null : AbstractC2049j.m4303h1(obj).toString();
        if (obj2 == null || AbstractC2049j.m4286Q0(obj2)) {
            obj2 = null;
        }
        String str3 = obj2 != null ? obj2 : "jarvisxali";
        C0435f c0435f2 = this.f4768B;
        if (c0435f2 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        c0435f2.f1601t.setText(str + " · " + m3146w());
        C0435f c0435f3 = this.f4768B;
        if (c0435f3 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        c0435f3.f1600s.setText("Ready to help, " + str3 + ".");
    }
}
