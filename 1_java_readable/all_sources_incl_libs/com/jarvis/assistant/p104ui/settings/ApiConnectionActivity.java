package com.jarvis.assistant.p104ui.settings;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.AbstractC1023Y;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.jarvis.assistant.R;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.jarvis.assistant.p104ui.settings.ApiConnectionActivity;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC1547i;
import p011C2.C0132s;
import p011C2.C0133t;
import p026G1.C0241b;
import p038J1.C0373b;
import p043L1.C0430a;
import p070S2.AbstractC0730a;
import p081W0.C0845j;
import p085X1.C0911g;
import p120h.AbstractActivityC1430i;
import p163s2.AbstractC2049j;
import p167t2.AbstractC2168v;
import p170u1.AbstractC2197a;

/* loaded from: classes.dex */
public final class ApiConnectionActivity extends AbstractActivityC1430i {

    /* renamed from: E */
    public static final /* synthetic */ int f4757E = 0;

    /* renamed from: B */
    public C0430a f4758B;

    /* renamed from: C */
    public final C0911g f4759C = new C0911g(new C0241b(8));

    /* renamed from: D */
    public final C0133t f4760D;

    public ApiConnectionActivity() {
        C0132s c0132s = new C0132s();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0132s.m292a(5L, timeUnit);
        c0132s.m293b(5L, timeUnit);
        this.f4760D = new C0133t(c0132s);
    }

    @Override // p120h.AbstractActivityC1430i, p096b.AbstractActivityC1120o, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AbstractC0730a.m1577d(this);
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_api_connection, (ViewGroup) null, false);
        int i = R.id.btnBack;
        ImageButton imageButton = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnBack);
        if (imageButton != null) {
            i = R.id.btnClearKey;
            MaterialButton materialButton = (MaterialButton) AbstractC2197a.m4578c(inflate, R.id.btnClearKey);
            if (materialButton != null) {
                i = R.id.btnPasteKey;
                MaterialButton materialButton2 = (MaterialButton) AbstractC2197a.m4578c(inflate, R.id.btnPasteKey);
                if (materialButton2 != null) {
                    i = R.id.btnSaveConnection;
                    MaterialButton materialButton3 = (MaterialButton) AbstractC2197a.m4578c(inflate, R.id.btnSaveConnection);
                    if (materialButton3 != null) {
                        i = R.id.btnTestConnection;
                        MaterialButton materialButton4 = (MaterialButton) AbstractC2197a.m4578c(inflate, R.id.btnTestConnection);
                        if (materialButton4 != null) {
                            i = R.id.etApiKey;
                            TextInputEditText textInputEditText = (TextInputEditText) AbstractC2197a.m4578c(inflate, R.id.etApiKey);
                            if (textInputEditText != null) {
                                i = R.id.etCustomEndpoint;
                                TextInputEditText textInputEditText2 = (TextInputEditText) AbstractC2197a.m4578c(inflate, R.id.etCustomEndpoint);
                                if (textInputEditText2 != null) {
                                    i = R.id.layoutBottomBar;
                                    if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.layoutBottomBar)) != null) {
                                        i = R.id.rbModelFlash15;
                                        RadioButton radioButton = (RadioButton) AbstractC2197a.m4578c(inflate, R.id.rbModelFlash15);
                                        if (radioButton != null) {
                                            i = R.id.rbModelFlash20;
                                            RadioButton radioButton2 = (RadioButton) AbstractC2197a.m4578c(inflate, R.id.rbModelFlash20);
                                            if (radioButton2 != null) {
                                                i = R.id.rbModelFlashThinking;
                                                RadioButton radioButton3 = (RadioButton) AbstractC2197a.m4578c(inflate, R.id.rbModelFlashThinking);
                                                if (radioButton3 != null) {
                                                    i = R.id.rgModelGroup;
                                                    RadioGroup radioGroup = (RadioGroup) AbstractC2197a.m4578c(inflate, R.id.rgModelGroup);
                                                    if (radioGroup != null) {
                                                        i = R.id.tilApiKey;
                                                        if (((TextInputLayout) AbstractC2197a.m4578c(inflate, R.id.tilApiKey)) != null) {
                                                            i = R.id.topBar;
                                                            if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.topBar)) != null) {
                                                                i = R.id.tvEndpointSummary;
                                                                TextView textView = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvEndpointSummary);
                                                                if (textView != null) {
                                                                    i = R.id.tvLiveStatus;
                                                                    TextView textView2 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvLiveStatus);
                                                                    if (textView2 != null) {
                                                                        i = R.id.tvPingResult;
                                                                        TextView textView3 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvPingResult);
                                                                        if (textView3 != null) {
                                                                            i = R.id.viewStatusDot;
                                                                            View m4578c = AbstractC2197a.m4578c(inflate, R.id.viewStatusDot);
                                                                            if (m4578c != null) {
                                                                                ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                                                                this.f4758B = new C0430a(constraintLayout, imageButton, materialButton, materialButton2, materialButton3, materialButton4, textInputEditText, textInputEditText2, radioButton, radioButton2, radioButton3, radioGroup, textView, textView2, textView3, m4578c);
                                                                                setContentView(constraintLayout);
                                                                                C0430a c0430a = this.f4758B;
                                                                                if (c0430a == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                ConstraintLayout constraintLayout2 = c0430a.f1505a;
                                                                                AbstractC1547i.m3504d("getRoot(...)", constraintLayout2);
                                                                                AbstractC0730a.m1576c(constraintLayout2);
                                                                                C0430a c0430a2 = this.f4758B;
                                                                                if (c0430a2 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                final int i3 = 0;
                                                                                c0430a2.f1506b.setOnClickListener(new View.OnClickListener(this) { // from class: T1.a

                                                                                    /* renamed from: c */
                                                                                    public final /* synthetic */ ApiConnectionActivity f2430c;

                                                                                    {
                                                                                        this.f2430c = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        CharSequence text;
                                                                                        String obj;
                                                                                        String obj2;
                                                                                        String obj3;
                                                                                        String obj4;
                                                                                        String str;
                                                                                        String str2;
                                                                                        String obj5;
                                                                                        String obj6;
                                                                                        String obj7;
                                                                                        String str3 = GeminiConstants.RELEASE_API_KEY;
                                                                                        switch (i3) {
                                                                                            case 0:
                                                                                                int i4 = ApiConnectionActivity.f4757E;
                                                                                                this.f2430c.finish();
                                                                                                return;
                                                                                            case 1:
                                                                                                int i5 = ApiConnectionActivity.f4757E;
                                                                                                ApiConnectionActivity apiConnectionActivity = this.f2430c;
                                                                                                Object systemService = apiConnectionActivity.getSystemService("clipboard");
                                                                                                AbstractC1547i.m3503c("null cannot be cast to non-null type android.content.ClipboardManager", systemService);
                                                                                                ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
                                                                                                ClipData.Item itemAt = primaryClip != null ? primaryClip.getItemAt(0) : null;
                                                                                                if (itemAt != null && (text = itemAt.getText()) != null && (obj = text.toString()) != null && (obj2 = AbstractC2049j.m4303h1(obj).toString()) != null) {
                                                                                                    str3 = obj2;
                                                                                                }
                                                                                                if (AbstractC2049j.m4286Q0(str3)) {
                                                                                                    Toast.makeText(apiConnectionActivity, "Clipboard is empty", 0).show();
                                                                                                    return;
                                                                                                }
                                                                                                C0430a c0430a3 = apiConnectionActivity.f4758B;
                                                                                                if (c0430a3 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a3.f1511g.setText(str3);
                                                                                                Toast.makeText(apiConnectionActivity, "API Key pasted from clipboard", 0).show();
                                                                                                return;
                                                                                            case 2:
                                                                                                C0430a c0430a4 = this.f2430c.f4758B;
                                                                                                if (c0430a4 != null) {
                                                                                                    c0430a4.f1511g.setText(GeminiConstants.RELEASE_API_KEY);
                                                                                                    return;
                                                                                                } else {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                            case 3:
                                                                                                ApiConnectionActivity apiConnectionActivity2 = this.f2430c;
                                                                                                C0430a c0430a5 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a5 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Editable text2 = c0430a5.f1511g.getText();
                                                                                                if (text2 != null && (obj3 = text2.toString()) != null && (obj4 = AbstractC2049j.m4303h1(obj3).toString()) != null) {
                                                                                                    str3 = obj4;
                                                                                                }
                                                                                                if (AbstractC2049j.m4286Q0(str3)) {
                                                                                                    C0430a c0430a6 = apiConnectionActivity2.f4758B;
                                                                                                    if (c0430a6 != null) {
                                                                                                        C0845j.m1736g(c0430a6.f1505a, "Please enter an API key first", 0).m1737h();
                                                                                                        return;
                                                                                                    } else {
                                                                                                        AbstractC1547i.m3508h("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                }
                                                                                                C0430a c0430a7 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a7 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a7.f1510f.setEnabled(false);
                                                                                                C0430a c0430a8 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a8 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a8.f1519o.setText("Testing ping...");
                                                                                                C0430a c0430a9 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a9 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a9.f1520p.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#3B82F6")));
                                                                                                AbstractC2168v.m4514q(AbstractC1023Y.m2215e(apiConnectionActivity2), null, null, new C0735c(apiConnectionActivity2, str3, null), 3);
                                                                                                return;
                                                                                            default:
                                                                                                ApiConnectionActivity apiConnectionActivity3 = this.f2430c;
                                                                                                C0430a c0430a10 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a10 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Editable text3 = c0430a10.f1511g.getText();
                                                                                                if (text3 == null || (obj7 = text3.toString()) == null || (str = AbstractC2049j.m4303h1(obj7).toString()) == null) {
                                                                                                    str = GeminiConstants.RELEASE_API_KEY;
                                                                                                }
                                                                                                C0430a c0430a11 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a11 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Editable text4 = c0430a11.f1512h.getText();
                                                                                                if (text4 != null && (obj5 = text4.toString()) != null && (obj6 = AbstractC2049j.m4303h1(obj5).toString()) != null) {
                                                                                                    str3 = obj6;
                                                                                                }
                                                                                                C0430a c0430a12 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a12 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                int checkedRadioButtonId = c0430a12.f1516l.getCheckedRadioButtonId();
                                                                                                C0430a c0430a13 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a13 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                if (checkedRadioButtonId == c0430a13.f1514j.getId()) {
                                                                                                    str2 = GeminiConstants.MODEL_3_8_LIVE;
                                                                                                } else {
                                                                                                    C0430a c0430a14 = apiConnectionActivity3.f4758B;
                                                                                                    if (c0430a14 == null) {
                                                                                                        AbstractC1547i.m3508h("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    str2 = checkedRadioButtonId == c0430a14.f1513i.getId() ? GeminiConstants.MODEL_3_1_FLASH_AGENT : "models/gemini-3.1-flash-live-preview";
                                                                                                }
                                                                                                try {
                                                                                                    apiConnectionActivity3.m3140v().m796s(str);
                                                                                                    C0373b m3140v = apiConnectionActivity3.m3140v();
                                                                                                    m3140v.getClass();
                                                                                                    m3140v.f1314a.edit().putString("key_model", GeminiConstants.INSTANCE.getSUPPORTED_MODELS().contains(str2) ? str2 : "models/gemini-3.1-flash-live-preview").apply();
                                                                                                    C0373b m3140v2 = apiConnectionActivity3.m3140v();
                                                                                                    m3140v2.getClass();
                                                                                                    m3140v2.f1314a.edit().putString("key_custom_endpoint", AbstractC2049j.m4303h1(str3).toString()).apply();
                                                                                                    JarvisConversationService.f4625H0.m4751g(null);
                                                                                                    JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                                                                                                    if (jarvisConversationService != null && ((Boolean) JarvisConversationService.f4621D0.m4750f()).booleanValue()) {
                                                                                                        jarvisConversationService.m3121g0();
                                                                                                        jarvisConversationService.m3104N(false);
                                                                                                    }
                                                                                                    Toast.makeText(apiConnectionActivity3, "API & Connection settings saved!", 0).show();
                                                                                                    apiConnectionActivity3.finish();
                                                                                                    return;
                                                                                                } catch (IllegalStateException e) {
                                                                                                    C0430a c0430a15 = apiConnectionActivity3.f4758B;
                                                                                                    if (c0430a15 == null) {
                                                                                                        AbstractC1547i.m3508h("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    ConstraintLayout constraintLayout3 = c0430a15.f1505a;
                                                                                                    String message = e.getMessage();
                                                                                                    if (message == null) {
                                                                                                        message = "Secure key storage is unavailable.";
                                                                                                    }
                                                                                                    C0845j.m1736g(constraintLayout3, message, 0).m1737h();
                                                                                                    return;
                                                                                                }
                                                                                        }
                                                                                    }
                                                                                });
                                                                                C0430a c0430a3 = this.f4758B;
                                                                                if (c0430a3 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                c0430a3.f1511g.setText(m3140v().m779b());
                                                                                C0430a c0430a4 = this.f4758B;
                                                                                if (c0430a4 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                SharedPreferences sharedPreferences = m3140v().f1314a;
                                                                                String str = GeminiConstants.RELEASE_API_KEY;
                                                                                String string = sharedPreferences.getString("key_custom_endpoint", GeminiConstants.RELEASE_API_KEY);
                                                                                if (string == null) {
                                                                                    string = GeminiConstants.RELEASE_API_KEY;
                                                                                }
                                                                                c0430a4.f1512h.setText(string);
                                                                                if (m3140v().f1315b == null) {
                                                                                    C0430a c0430a5 = this.f4758B;
                                                                                    if (c0430a5 == null) {
                                                                                        AbstractC1547i.m3508h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    c0430a5.f1518n.setText("SECURE STORAGE UNAVAILABLE • API KEY DISABLED");
                                                                                    C0430a c0430a6 = this.f4758B;
                                                                                    if (c0430a6 == null) {
                                                                                        AbstractC1547i.m3508h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    c0430a6.f1520p.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#EF4444")));
                                                                                }
                                                                                String m778a = m3140v().m778a();
                                                                                if (m778a.equals(GeminiConstants.MODEL_3_8_LIVE)) {
                                                                                    C0430a c0430a7 = this.f4758B;
                                                                                    if (c0430a7 == null) {
                                                                                        AbstractC1547i.m3508h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    c0430a7.f1514j.setChecked(true);
                                                                                } else if (m778a.equals(GeminiConstants.MODEL_3_1_FLASH_AGENT)) {
                                                                                    C0430a c0430a8 = this.f4758B;
                                                                                    if (c0430a8 == null) {
                                                                                        AbstractC1547i.m3508h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    c0430a8.f1513i.setChecked(true);
                                                                                } else {
                                                                                    C0430a c0430a9 = this.f4758B;
                                                                                    if (c0430a9 == null) {
                                                                                        AbstractC1547i.m3508h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    c0430a9.f1515k.setChecked(true);
                                                                                }
                                                                                if (m3140v().f1315b != null) {
                                                                                    if (AbstractC2049j.m4286Q0(m3140v().m779b())) {
                                                                                        C0430a c0430a10 = this.f4758B;
                                                                                        if (c0430a10 == null) {
                                                                                            AbstractC1547i.m3508h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        c0430a10.f1518n.setText("NO API KEY • ENTER KEY BELOW");
                                                                                        C0430a c0430a11 = this.f4758B;
                                                                                        if (c0430a11 == null) {
                                                                                            AbstractC1547i.m3508h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        c0430a11.f1520p.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#EAB308")));
                                                                                    } else {
                                                                                        C0430a c0430a12 = this.f4758B;
                                                                                        if (c0430a12 == null) {
                                                                                            AbstractC1547i.m3508h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        c0430a12.f1518n.setText("KEY CONFIGURED • READY");
                                                                                        C0430a c0430a13 = this.f4758B;
                                                                                        if (c0430a13 == null) {
                                                                                            AbstractC1547i.m3508h("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        c0430a13.f1520p.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#22C55E")));
                                                                                    }
                                                                                }
                                                                                String string2 = m3140v().f1314a.getString("key_custom_endpoint", GeminiConstants.RELEASE_API_KEY);
                                                                                if (string2 == null) {
                                                                                    string2 = GeminiConstants.RELEASE_API_KEY;
                                                                                }
                                                                                if (!AbstractC2049j.m4286Q0(string2)) {
                                                                                    C0430a c0430a14 = this.f4758B;
                                                                                    if (c0430a14 == null) {
                                                                                        AbstractC1547i.m3508h("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    String string3 = m3140v().f1314a.getString("key_custom_endpoint", GeminiConstants.RELEASE_API_KEY);
                                                                                    if (string3 != null) {
                                                                                        str = string3;
                                                                                    }
                                                                                    c0430a14.f1517m.setText("Active Endpoint: ".concat(str));
                                                                                }
                                                                                C0430a c0430a15 = this.f4758B;
                                                                                if (c0430a15 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                final int i4 = 1;
                                                                                c0430a15.f1508d.setOnClickListener(new View.OnClickListener(this) { // from class: T1.a

                                                                                    /* renamed from: c */
                                                                                    public final /* synthetic */ ApiConnectionActivity f2430c;

                                                                                    {
                                                                                        this.f2430c = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        CharSequence text;
                                                                                        String obj;
                                                                                        String obj2;
                                                                                        String obj3;
                                                                                        String obj4;
                                                                                        String str2;
                                                                                        String str22;
                                                                                        String obj5;
                                                                                        String obj6;
                                                                                        String obj7;
                                                                                        String str3 = GeminiConstants.RELEASE_API_KEY;
                                                                                        switch (i4) {
                                                                                            case 0:
                                                                                                int i42 = ApiConnectionActivity.f4757E;
                                                                                                this.f2430c.finish();
                                                                                                return;
                                                                                            case 1:
                                                                                                int i5 = ApiConnectionActivity.f4757E;
                                                                                                ApiConnectionActivity apiConnectionActivity = this.f2430c;
                                                                                                Object systemService = apiConnectionActivity.getSystemService("clipboard");
                                                                                                AbstractC1547i.m3503c("null cannot be cast to non-null type android.content.ClipboardManager", systemService);
                                                                                                ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
                                                                                                ClipData.Item itemAt = primaryClip != null ? primaryClip.getItemAt(0) : null;
                                                                                                if (itemAt != null && (text = itemAt.getText()) != null && (obj = text.toString()) != null && (obj2 = AbstractC2049j.m4303h1(obj).toString()) != null) {
                                                                                                    str3 = obj2;
                                                                                                }
                                                                                                if (AbstractC2049j.m4286Q0(str3)) {
                                                                                                    Toast.makeText(apiConnectionActivity, "Clipboard is empty", 0).show();
                                                                                                    return;
                                                                                                }
                                                                                                C0430a c0430a32 = apiConnectionActivity.f4758B;
                                                                                                if (c0430a32 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a32.f1511g.setText(str3);
                                                                                                Toast.makeText(apiConnectionActivity, "API Key pasted from clipboard", 0).show();
                                                                                                return;
                                                                                            case 2:
                                                                                                C0430a c0430a42 = this.f2430c.f4758B;
                                                                                                if (c0430a42 != null) {
                                                                                                    c0430a42.f1511g.setText(GeminiConstants.RELEASE_API_KEY);
                                                                                                    return;
                                                                                                } else {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                            case 3:
                                                                                                ApiConnectionActivity apiConnectionActivity2 = this.f2430c;
                                                                                                C0430a c0430a52 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a52 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Editable text2 = c0430a52.f1511g.getText();
                                                                                                if (text2 != null && (obj3 = text2.toString()) != null && (obj4 = AbstractC2049j.m4303h1(obj3).toString()) != null) {
                                                                                                    str3 = obj4;
                                                                                                }
                                                                                                if (AbstractC2049j.m4286Q0(str3)) {
                                                                                                    C0430a c0430a62 = apiConnectionActivity2.f4758B;
                                                                                                    if (c0430a62 != null) {
                                                                                                        C0845j.m1736g(c0430a62.f1505a, "Please enter an API key first", 0).m1737h();
                                                                                                        return;
                                                                                                    } else {
                                                                                                        AbstractC1547i.m3508h("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                }
                                                                                                C0430a c0430a72 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a72 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a72.f1510f.setEnabled(false);
                                                                                                C0430a c0430a82 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a82 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a82.f1519o.setText("Testing ping...");
                                                                                                C0430a c0430a92 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a92 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a92.f1520p.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#3B82F6")));
                                                                                                AbstractC2168v.m4514q(AbstractC1023Y.m2215e(apiConnectionActivity2), null, null, new C0735c(apiConnectionActivity2, str3, null), 3);
                                                                                                return;
                                                                                            default:
                                                                                                ApiConnectionActivity apiConnectionActivity3 = this.f2430c;
                                                                                                C0430a c0430a102 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a102 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Editable text3 = c0430a102.f1511g.getText();
                                                                                                if (text3 == null || (obj7 = text3.toString()) == null || (str2 = AbstractC2049j.m4303h1(obj7).toString()) == null) {
                                                                                                    str2 = GeminiConstants.RELEASE_API_KEY;
                                                                                                }
                                                                                                C0430a c0430a112 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a112 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Editable text4 = c0430a112.f1512h.getText();
                                                                                                if (text4 != null && (obj5 = text4.toString()) != null && (obj6 = AbstractC2049j.m4303h1(obj5).toString()) != null) {
                                                                                                    str3 = obj6;
                                                                                                }
                                                                                                C0430a c0430a122 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a122 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                int checkedRadioButtonId = c0430a122.f1516l.getCheckedRadioButtonId();
                                                                                                C0430a c0430a132 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a132 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                if (checkedRadioButtonId == c0430a132.f1514j.getId()) {
                                                                                                    str22 = GeminiConstants.MODEL_3_8_LIVE;
                                                                                                } else {
                                                                                                    C0430a c0430a142 = apiConnectionActivity3.f4758B;
                                                                                                    if (c0430a142 == null) {
                                                                                                        AbstractC1547i.m3508h("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    str22 = checkedRadioButtonId == c0430a142.f1513i.getId() ? GeminiConstants.MODEL_3_1_FLASH_AGENT : "models/gemini-3.1-flash-live-preview";
                                                                                                }
                                                                                                try {
                                                                                                    apiConnectionActivity3.m3140v().m796s(str2);
                                                                                                    C0373b m3140v = apiConnectionActivity3.m3140v();
                                                                                                    m3140v.getClass();
                                                                                                    m3140v.f1314a.edit().putString("key_model", GeminiConstants.INSTANCE.getSUPPORTED_MODELS().contains(str22) ? str22 : "models/gemini-3.1-flash-live-preview").apply();
                                                                                                    C0373b m3140v2 = apiConnectionActivity3.m3140v();
                                                                                                    m3140v2.getClass();
                                                                                                    m3140v2.f1314a.edit().putString("key_custom_endpoint", AbstractC2049j.m4303h1(str3).toString()).apply();
                                                                                                    JarvisConversationService.f4625H0.m4751g(null);
                                                                                                    JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                                                                                                    if (jarvisConversationService != null && ((Boolean) JarvisConversationService.f4621D0.m4750f()).booleanValue()) {
                                                                                                        jarvisConversationService.m3121g0();
                                                                                                        jarvisConversationService.m3104N(false);
                                                                                                    }
                                                                                                    Toast.makeText(apiConnectionActivity3, "API & Connection settings saved!", 0).show();
                                                                                                    apiConnectionActivity3.finish();
                                                                                                    return;
                                                                                                } catch (IllegalStateException e) {
                                                                                                    C0430a c0430a152 = apiConnectionActivity3.f4758B;
                                                                                                    if (c0430a152 == null) {
                                                                                                        AbstractC1547i.m3508h("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    ConstraintLayout constraintLayout3 = c0430a152.f1505a;
                                                                                                    String message = e.getMessage();
                                                                                                    if (message == null) {
                                                                                                        message = "Secure key storage is unavailable.";
                                                                                                    }
                                                                                                    C0845j.m1736g(constraintLayout3, message, 0).m1737h();
                                                                                                    return;
                                                                                                }
                                                                                        }
                                                                                    }
                                                                                });
                                                                                C0430a c0430a16 = this.f4758B;
                                                                                if (c0430a16 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                final int i5 = 2;
                                                                                c0430a16.f1507c.setOnClickListener(new View.OnClickListener(this) { // from class: T1.a

                                                                                    /* renamed from: c */
                                                                                    public final /* synthetic */ ApiConnectionActivity f2430c;

                                                                                    {
                                                                                        this.f2430c = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        CharSequence text;
                                                                                        String obj;
                                                                                        String obj2;
                                                                                        String obj3;
                                                                                        String obj4;
                                                                                        String str2;
                                                                                        String str22;
                                                                                        String obj5;
                                                                                        String obj6;
                                                                                        String obj7;
                                                                                        String str3 = GeminiConstants.RELEASE_API_KEY;
                                                                                        switch (i5) {
                                                                                            case 0:
                                                                                                int i42 = ApiConnectionActivity.f4757E;
                                                                                                this.f2430c.finish();
                                                                                                return;
                                                                                            case 1:
                                                                                                int i52 = ApiConnectionActivity.f4757E;
                                                                                                ApiConnectionActivity apiConnectionActivity = this.f2430c;
                                                                                                Object systemService = apiConnectionActivity.getSystemService("clipboard");
                                                                                                AbstractC1547i.m3503c("null cannot be cast to non-null type android.content.ClipboardManager", systemService);
                                                                                                ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
                                                                                                ClipData.Item itemAt = primaryClip != null ? primaryClip.getItemAt(0) : null;
                                                                                                if (itemAt != null && (text = itemAt.getText()) != null && (obj = text.toString()) != null && (obj2 = AbstractC2049j.m4303h1(obj).toString()) != null) {
                                                                                                    str3 = obj2;
                                                                                                }
                                                                                                if (AbstractC2049j.m4286Q0(str3)) {
                                                                                                    Toast.makeText(apiConnectionActivity, "Clipboard is empty", 0).show();
                                                                                                    return;
                                                                                                }
                                                                                                C0430a c0430a32 = apiConnectionActivity.f4758B;
                                                                                                if (c0430a32 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a32.f1511g.setText(str3);
                                                                                                Toast.makeText(apiConnectionActivity, "API Key pasted from clipboard", 0).show();
                                                                                                return;
                                                                                            case 2:
                                                                                                C0430a c0430a42 = this.f2430c.f4758B;
                                                                                                if (c0430a42 != null) {
                                                                                                    c0430a42.f1511g.setText(GeminiConstants.RELEASE_API_KEY);
                                                                                                    return;
                                                                                                } else {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                            case 3:
                                                                                                ApiConnectionActivity apiConnectionActivity2 = this.f2430c;
                                                                                                C0430a c0430a52 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a52 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Editable text2 = c0430a52.f1511g.getText();
                                                                                                if (text2 != null && (obj3 = text2.toString()) != null && (obj4 = AbstractC2049j.m4303h1(obj3).toString()) != null) {
                                                                                                    str3 = obj4;
                                                                                                }
                                                                                                if (AbstractC2049j.m4286Q0(str3)) {
                                                                                                    C0430a c0430a62 = apiConnectionActivity2.f4758B;
                                                                                                    if (c0430a62 != null) {
                                                                                                        C0845j.m1736g(c0430a62.f1505a, "Please enter an API key first", 0).m1737h();
                                                                                                        return;
                                                                                                    } else {
                                                                                                        AbstractC1547i.m3508h("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                }
                                                                                                C0430a c0430a72 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a72 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a72.f1510f.setEnabled(false);
                                                                                                C0430a c0430a82 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a82 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a82.f1519o.setText("Testing ping...");
                                                                                                C0430a c0430a92 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a92 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a92.f1520p.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#3B82F6")));
                                                                                                AbstractC2168v.m4514q(AbstractC1023Y.m2215e(apiConnectionActivity2), null, null, new C0735c(apiConnectionActivity2, str3, null), 3);
                                                                                                return;
                                                                                            default:
                                                                                                ApiConnectionActivity apiConnectionActivity3 = this.f2430c;
                                                                                                C0430a c0430a102 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a102 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Editable text3 = c0430a102.f1511g.getText();
                                                                                                if (text3 == null || (obj7 = text3.toString()) == null || (str2 = AbstractC2049j.m4303h1(obj7).toString()) == null) {
                                                                                                    str2 = GeminiConstants.RELEASE_API_KEY;
                                                                                                }
                                                                                                C0430a c0430a112 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a112 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Editable text4 = c0430a112.f1512h.getText();
                                                                                                if (text4 != null && (obj5 = text4.toString()) != null && (obj6 = AbstractC2049j.m4303h1(obj5).toString()) != null) {
                                                                                                    str3 = obj6;
                                                                                                }
                                                                                                C0430a c0430a122 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a122 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                int checkedRadioButtonId = c0430a122.f1516l.getCheckedRadioButtonId();
                                                                                                C0430a c0430a132 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a132 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                if (checkedRadioButtonId == c0430a132.f1514j.getId()) {
                                                                                                    str22 = GeminiConstants.MODEL_3_8_LIVE;
                                                                                                } else {
                                                                                                    C0430a c0430a142 = apiConnectionActivity3.f4758B;
                                                                                                    if (c0430a142 == null) {
                                                                                                        AbstractC1547i.m3508h("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    str22 = checkedRadioButtonId == c0430a142.f1513i.getId() ? GeminiConstants.MODEL_3_1_FLASH_AGENT : "models/gemini-3.1-flash-live-preview";
                                                                                                }
                                                                                                try {
                                                                                                    apiConnectionActivity3.m3140v().m796s(str2);
                                                                                                    C0373b m3140v = apiConnectionActivity3.m3140v();
                                                                                                    m3140v.getClass();
                                                                                                    m3140v.f1314a.edit().putString("key_model", GeminiConstants.INSTANCE.getSUPPORTED_MODELS().contains(str22) ? str22 : "models/gemini-3.1-flash-live-preview").apply();
                                                                                                    C0373b m3140v2 = apiConnectionActivity3.m3140v();
                                                                                                    m3140v2.getClass();
                                                                                                    m3140v2.f1314a.edit().putString("key_custom_endpoint", AbstractC2049j.m4303h1(str3).toString()).apply();
                                                                                                    JarvisConversationService.f4625H0.m4751g(null);
                                                                                                    JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                                                                                                    if (jarvisConversationService != null && ((Boolean) JarvisConversationService.f4621D0.m4750f()).booleanValue()) {
                                                                                                        jarvisConversationService.m3121g0();
                                                                                                        jarvisConversationService.m3104N(false);
                                                                                                    }
                                                                                                    Toast.makeText(apiConnectionActivity3, "API & Connection settings saved!", 0).show();
                                                                                                    apiConnectionActivity3.finish();
                                                                                                    return;
                                                                                                } catch (IllegalStateException e) {
                                                                                                    C0430a c0430a152 = apiConnectionActivity3.f4758B;
                                                                                                    if (c0430a152 == null) {
                                                                                                        AbstractC1547i.m3508h("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    ConstraintLayout constraintLayout3 = c0430a152.f1505a;
                                                                                                    String message = e.getMessage();
                                                                                                    if (message == null) {
                                                                                                        message = "Secure key storage is unavailable.";
                                                                                                    }
                                                                                                    C0845j.m1736g(constraintLayout3, message, 0).m1737h();
                                                                                                    return;
                                                                                                }
                                                                                        }
                                                                                    }
                                                                                });
                                                                                C0430a c0430a17 = this.f4758B;
                                                                                if (c0430a17 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                final int i6 = 3;
                                                                                c0430a17.f1510f.setOnClickListener(new View.OnClickListener(this) { // from class: T1.a

                                                                                    /* renamed from: c */
                                                                                    public final /* synthetic */ ApiConnectionActivity f2430c;

                                                                                    {
                                                                                        this.f2430c = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        CharSequence text;
                                                                                        String obj;
                                                                                        String obj2;
                                                                                        String obj3;
                                                                                        String obj4;
                                                                                        String str2;
                                                                                        String str22;
                                                                                        String obj5;
                                                                                        String obj6;
                                                                                        String obj7;
                                                                                        String str3 = GeminiConstants.RELEASE_API_KEY;
                                                                                        switch (i6) {
                                                                                            case 0:
                                                                                                int i42 = ApiConnectionActivity.f4757E;
                                                                                                this.f2430c.finish();
                                                                                                return;
                                                                                            case 1:
                                                                                                int i52 = ApiConnectionActivity.f4757E;
                                                                                                ApiConnectionActivity apiConnectionActivity = this.f2430c;
                                                                                                Object systemService = apiConnectionActivity.getSystemService("clipboard");
                                                                                                AbstractC1547i.m3503c("null cannot be cast to non-null type android.content.ClipboardManager", systemService);
                                                                                                ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
                                                                                                ClipData.Item itemAt = primaryClip != null ? primaryClip.getItemAt(0) : null;
                                                                                                if (itemAt != null && (text = itemAt.getText()) != null && (obj = text.toString()) != null && (obj2 = AbstractC2049j.m4303h1(obj).toString()) != null) {
                                                                                                    str3 = obj2;
                                                                                                }
                                                                                                if (AbstractC2049j.m4286Q0(str3)) {
                                                                                                    Toast.makeText(apiConnectionActivity, "Clipboard is empty", 0).show();
                                                                                                    return;
                                                                                                }
                                                                                                C0430a c0430a32 = apiConnectionActivity.f4758B;
                                                                                                if (c0430a32 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a32.f1511g.setText(str3);
                                                                                                Toast.makeText(apiConnectionActivity, "API Key pasted from clipboard", 0).show();
                                                                                                return;
                                                                                            case 2:
                                                                                                C0430a c0430a42 = this.f2430c.f4758B;
                                                                                                if (c0430a42 != null) {
                                                                                                    c0430a42.f1511g.setText(GeminiConstants.RELEASE_API_KEY);
                                                                                                    return;
                                                                                                } else {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                            case 3:
                                                                                                ApiConnectionActivity apiConnectionActivity2 = this.f2430c;
                                                                                                C0430a c0430a52 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a52 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Editable text2 = c0430a52.f1511g.getText();
                                                                                                if (text2 != null && (obj3 = text2.toString()) != null && (obj4 = AbstractC2049j.m4303h1(obj3).toString()) != null) {
                                                                                                    str3 = obj4;
                                                                                                }
                                                                                                if (AbstractC2049j.m4286Q0(str3)) {
                                                                                                    C0430a c0430a62 = apiConnectionActivity2.f4758B;
                                                                                                    if (c0430a62 != null) {
                                                                                                        C0845j.m1736g(c0430a62.f1505a, "Please enter an API key first", 0).m1737h();
                                                                                                        return;
                                                                                                    } else {
                                                                                                        AbstractC1547i.m3508h("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                }
                                                                                                C0430a c0430a72 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a72 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a72.f1510f.setEnabled(false);
                                                                                                C0430a c0430a82 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a82 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a82.f1519o.setText("Testing ping...");
                                                                                                C0430a c0430a92 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a92 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a92.f1520p.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#3B82F6")));
                                                                                                AbstractC2168v.m4514q(AbstractC1023Y.m2215e(apiConnectionActivity2), null, null, new C0735c(apiConnectionActivity2, str3, null), 3);
                                                                                                return;
                                                                                            default:
                                                                                                ApiConnectionActivity apiConnectionActivity3 = this.f2430c;
                                                                                                C0430a c0430a102 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a102 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Editable text3 = c0430a102.f1511g.getText();
                                                                                                if (text3 == null || (obj7 = text3.toString()) == null || (str2 = AbstractC2049j.m4303h1(obj7).toString()) == null) {
                                                                                                    str2 = GeminiConstants.RELEASE_API_KEY;
                                                                                                }
                                                                                                C0430a c0430a112 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a112 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Editable text4 = c0430a112.f1512h.getText();
                                                                                                if (text4 != null && (obj5 = text4.toString()) != null && (obj6 = AbstractC2049j.m4303h1(obj5).toString()) != null) {
                                                                                                    str3 = obj6;
                                                                                                }
                                                                                                C0430a c0430a122 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a122 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                int checkedRadioButtonId = c0430a122.f1516l.getCheckedRadioButtonId();
                                                                                                C0430a c0430a132 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a132 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                if (checkedRadioButtonId == c0430a132.f1514j.getId()) {
                                                                                                    str22 = GeminiConstants.MODEL_3_8_LIVE;
                                                                                                } else {
                                                                                                    C0430a c0430a142 = apiConnectionActivity3.f4758B;
                                                                                                    if (c0430a142 == null) {
                                                                                                        AbstractC1547i.m3508h("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    str22 = checkedRadioButtonId == c0430a142.f1513i.getId() ? GeminiConstants.MODEL_3_1_FLASH_AGENT : "models/gemini-3.1-flash-live-preview";
                                                                                                }
                                                                                                try {
                                                                                                    apiConnectionActivity3.m3140v().m796s(str2);
                                                                                                    C0373b m3140v = apiConnectionActivity3.m3140v();
                                                                                                    m3140v.getClass();
                                                                                                    m3140v.f1314a.edit().putString("key_model", GeminiConstants.INSTANCE.getSUPPORTED_MODELS().contains(str22) ? str22 : "models/gemini-3.1-flash-live-preview").apply();
                                                                                                    C0373b m3140v2 = apiConnectionActivity3.m3140v();
                                                                                                    m3140v2.getClass();
                                                                                                    m3140v2.f1314a.edit().putString("key_custom_endpoint", AbstractC2049j.m4303h1(str3).toString()).apply();
                                                                                                    JarvisConversationService.f4625H0.m4751g(null);
                                                                                                    JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                                                                                                    if (jarvisConversationService != null && ((Boolean) JarvisConversationService.f4621D0.m4750f()).booleanValue()) {
                                                                                                        jarvisConversationService.m3121g0();
                                                                                                        jarvisConversationService.m3104N(false);
                                                                                                    }
                                                                                                    Toast.makeText(apiConnectionActivity3, "API & Connection settings saved!", 0).show();
                                                                                                    apiConnectionActivity3.finish();
                                                                                                    return;
                                                                                                } catch (IllegalStateException e) {
                                                                                                    C0430a c0430a152 = apiConnectionActivity3.f4758B;
                                                                                                    if (c0430a152 == null) {
                                                                                                        AbstractC1547i.m3508h("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    ConstraintLayout constraintLayout3 = c0430a152.f1505a;
                                                                                                    String message = e.getMessage();
                                                                                                    if (message == null) {
                                                                                                        message = "Secure key storage is unavailable.";
                                                                                                    }
                                                                                                    C0845j.m1736g(constraintLayout3, message, 0).m1737h();
                                                                                                    return;
                                                                                                }
                                                                                        }
                                                                                    }
                                                                                });
                                                                                C0430a c0430a18 = this.f4758B;
                                                                                if (c0430a18 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                final int i7 = 4;
                                                                                c0430a18.f1509e.setOnClickListener(new View.OnClickListener(this) { // from class: T1.a

                                                                                    /* renamed from: c */
                                                                                    public final /* synthetic */ ApiConnectionActivity f2430c;

                                                                                    {
                                                                                        this.f2430c = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        CharSequence text;
                                                                                        String obj;
                                                                                        String obj2;
                                                                                        String obj3;
                                                                                        String obj4;
                                                                                        String str2;
                                                                                        String str22;
                                                                                        String obj5;
                                                                                        String obj6;
                                                                                        String obj7;
                                                                                        String str3 = GeminiConstants.RELEASE_API_KEY;
                                                                                        switch (i7) {
                                                                                            case 0:
                                                                                                int i42 = ApiConnectionActivity.f4757E;
                                                                                                this.f2430c.finish();
                                                                                                return;
                                                                                            case 1:
                                                                                                int i52 = ApiConnectionActivity.f4757E;
                                                                                                ApiConnectionActivity apiConnectionActivity = this.f2430c;
                                                                                                Object systemService = apiConnectionActivity.getSystemService("clipboard");
                                                                                                AbstractC1547i.m3503c("null cannot be cast to non-null type android.content.ClipboardManager", systemService);
                                                                                                ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
                                                                                                ClipData.Item itemAt = primaryClip != null ? primaryClip.getItemAt(0) : null;
                                                                                                if (itemAt != null && (text = itemAt.getText()) != null && (obj = text.toString()) != null && (obj2 = AbstractC2049j.m4303h1(obj).toString()) != null) {
                                                                                                    str3 = obj2;
                                                                                                }
                                                                                                if (AbstractC2049j.m4286Q0(str3)) {
                                                                                                    Toast.makeText(apiConnectionActivity, "Clipboard is empty", 0).show();
                                                                                                    return;
                                                                                                }
                                                                                                C0430a c0430a32 = apiConnectionActivity.f4758B;
                                                                                                if (c0430a32 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a32.f1511g.setText(str3);
                                                                                                Toast.makeText(apiConnectionActivity, "API Key pasted from clipboard", 0).show();
                                                                                                return;
                                                                                            case 2:
                                                                                                C0430a c0430a42 = this.f2430c.f4758B;
                                                                                                if (c0430a42 != null) {
                                                                                                    c0430a42.f1511g.setText(GeminiConstants.RELEASE_API_KEY);
                                                                                                    return;
                                                                                                } else {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                            case 3:
                                                                                                ApiConnectionActivity apiConnectionActivity2 = this.f2430c;
                                                                                                C0430a c0430a52 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a52 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Editable text2 = c0430a52.f1511g.getText();
                                                                                                if (text2 != null && (obj3 = text2.toString()) != null && (obj4 = AbstractC2049j.m4303h1(obj3).toString()) != null) {
                                                                                                    str3 = obj4;
                                                                                                }
                                                                                                if (AbstractC2049j.m4286Q0(str3)) {
                                                                                                    C0430a c0430a62 = apiConnectionActivity2.f4758B;
                                                                                                    if (c0430a62 != null) {
                                                                                                        C0845j.m1736g(c0430a62.f1505a, "Please enter an API key first", 0).m1737h();
                                                                                                        return;
                                                                                                    } else {
                                                                                                        AbstractC1547i.m3508h("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                }
                                                                                                C0430a c0430a72 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a72 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a72.f1510f.setEnabled(false);
                                                                                                C0430a c0430a82 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a82 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a82.f1519o.setText("Testing ping...");
                                                                                                C0430a c0430a92 = apiConnectionActivity2.f4758B;
                                                                                                if (c0430a92 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                c0430a92.f1520p.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#3B82F6")));
                                                                                                AbstractC2168v.m4514q(AbstractC1023Y.m2215e(apiConnectionActivity2), null, null, new C0735c(apiConnectionActivity2, str3, null), 3);
                                                                                                return;
                                                                                            default:
                                                                                                ApiConnectionActivity apiConnectionActivity3 = this.f2430c;
                                                                                                C0430a c0430a102 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a102 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Editable text3 = c0430a102.f1511g.getText();
                                                                                                if (text3 == null || (obj7 = text3.toString()) == null || (str2 = AbstractC2049j.m4303h1(obj7).toString()) == null) {
                                                                                                    str2 = GeminiConstants.RELEASE_API_KEY;
                                                                                                }
                                                                                                C0430a c0430a112 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a112 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Editable text4 = c0430a112.f1512h.getText();
                                                                                                if (text4 != null && (obj5 = text4.toString()) != null && (obj6 = AbstractC2049j.m4303h1(obj5).toString()) != null) {
                                                                                                    str3 = obj6;
                                                                                                }
                                                                                                C0430a c0430a122 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a122 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                int checkedRadioButtonId = c0430a122.f1516l.getCheckedRadioButtonId();
                                                                                                C0430a c0430a132 = apiConnectionActivity3.f4758B;
                                                                                                if (c0430a132 == null) {
                                                                                                    AbstractC1547i.m3508h("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                if (checkedRadioButtonId == c0430a132.f1514j.getId()) {
                                                                                                    str22 = GeminiConstants.MODEL_3_8_LIVE;
                                                                                                } else {
                                                                                                    C0430a c0430a142 = apiConnectionActivity3.f4758B;
                                                                                                    if (c0430a142 == null) {
                                                                                                        AbstractC1547i.m3508h("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    str22 = checkedRadioButtonId == c0430a142.f1513i.getId() ? GeminiConstants.MODEL_3_1_FLASH_AGENT : "models/gemini-3.1-flash-live-preview";
                                                                                                }
                                                                                                try {
                                                                                                    apiConnectionActivity3.m3140v().m796s(str2);
                                                                                                    C0373b m3140v = apiConnectionActivity3.m3140v();
                                                                                                    m3140v.getClass();
                                                                                                    m3140v.f1314a.edit().putString("key_model", GeminiConstants.INSTANCE.getSUPPORTED_MODELS().contains(str22) ? str22 : "models/gemini-3.1-flash-live-preview").apply();
                                                                                                    C0373b m3140v2 = apiConnectionActivity3.m3140v();
                                                                                                    m3140v2.getClass();
                                                                                                    m3140v2.f1314a.edit().putString("key_custom_endpoint", AbstractC2049j.m4303h1(str3).toString()).apply();
                                                                                                    JarvisConversationService.f4625H0.m4751g(null);
                                                                                                    JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                                                                                                    if (jarvisConversationService != null && ((Boolean) JarvisConversationService.f4621D0.m4750f()).booleanValue()) {
                                                                                                        jarvisConversationService.m3121g0();
                                                                                                        jarvisConversationService.m3104N(false);
                                                                                                    }
                                                                                                    Toast.makeText(apiConnectionActivity3, "API & Connection settings saved!", 0).show();
                                                                                                    apiConnectionActivity3.finish();
                                                                                                    return;
                                                                                                } catch (IllegalStateException e) {
                                                                                                    C0430a c0430a152 = apiConnectionActivity3.f4758B;
                                                                                                    if (c0430a152 == null) {
                                                                                                        AbstractC1547i.m3508h("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    ConstraintLayout constraintLayout3 = c0430a152.f1505a;
                                                                                                    String message = e.getMessage();
                                                                                                    if (message == null) {
                                                                                                        message = "Secure key storage is unavailable.";
                                                                                                    }
                                                                                                    C0845j.m1736g(constraintLayout3, message, 0).m1737h();
                                                                                                    return;
                                                                                                }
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
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    /* renamed from: v */
    public final C0373b m3140v() {
        return (C0373b) this.f4759C.getValue();
    }
}
