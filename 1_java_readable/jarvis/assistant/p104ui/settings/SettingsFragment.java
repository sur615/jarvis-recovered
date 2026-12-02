package com.jarvis.assistant.p104ui.settings;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.room.RoomSQLiteQuery;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.jarvis.assistant.p104ui.memory.MemoryActivity;
import com.jarvis.assistant.p104ui.permission.PermissionActivity;
import com.jarvis.assistant.p104ui.settings.ApiConnectionActivity;
import com.jarvis.assistant.p104ui.settings.HandsFreeActivity;
import com.jarvis.assistant.p104ui.settings.OverlayAvatarActivity;
import com.jarvis.assistant.p104ui.settings.PersonaActivity;
import com.jarvis.assistant.p104ui.settings.PrivacyShieldActivity;
import com.jarvis.assistant.p104ui.settings.SettingsFragment;
import com.jarvis.assistant.p104ui.voice.VoiceEnrollmentActivity;
import com.sun.jna.Platform;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p016E.AbstractC0172b;
import p026G1.C0241b;
import p037J0.C0366a;
import p038J1.C0373b;
import p040K2.AbstractC0415l;
import p042L0.C0429b;
import p043L1.C0439j;
import p061Q1.DialogInterfaceOnClickListenerC0657e;
import p070S2.AbstractC0730a;
import p085X1.C0911g;
import p092a.AbstractC0979a;
import p106d0.AbstractComponentCallbacksC1369t;
import p106d0.C1337I;
import p106d0.C1350a;
import p120h.C1423b;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p170u1.AbstractC2197a;

/* loaded from: classes.dex */
public final class SettingsFragment extends AbstractComponentCallbacksC1369t {

    /* renamed from: V */
    public C0439j f4773V;

    /* renamed from: W */
    public final C0911g f4774W = new C0911g(new C0241b(10));

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: A */
    public final void mo1375A(boolean z2) {
        C0439j c0439j;
        C0439j c0439j2;
        if (z2 || (c0439j2 = this.f4773V) == null) {
            if (!z2 || (c0439j = this.f4773V) == null) {
                return;
            }
            c0439j.f1657a.setVisibility(8);
            return;
        }
        c0439j2.f1657a.setVisibility(0);
        C0439j c0439j3 = this.f4773V;
        AbstractC1547i.m3502b(c0439j3);
        ConstraintLayout constraintLayout = c0439j3.f1657a;
        AbstractC1547i.m3504d("getRoot(...)", constraintLayout);
        AbstractC0730a.m1576c(constraintLayout);
        m3152R();
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: C */
    public final void mo1376C() {
        this.f5016D = true;
        C0439j c0439j = this.f4773V;
        if (c0439j != null) {
            ConstraintLayout constraintLayout = c0439j.f1657a;
            AbstractC1547i.m3504d("getRoot(...)", constraintLayout);
            AbstractC0730a.m1576c(constraintLayout);
            m3152R();
        }
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: G */
    public final void mo1377G(View view) {
        AbstractC1547i.m3505e("view", view);
        C0439j c0439j = this.f4773V;
        AbstractC1547i.m3502b(c0439j);
        ConstraintLayout constraintLayout = c0439j.f1657a;
        AbstractC1547i.m3504d("getRoot(...)", constraintLayout);
        AbstractC0730a.m1576c(constraintLayout);
        m3152R();
        C0439j c0439j2 = this.f4773V;
        AbstractC1547i.m3502b(c0439j2);
        final int i = 8;
        c0439j2.f1661e.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                i3 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i3], settingsFragment3.m3151Q().m784g())) {
                                i3++;
                            }
                        }
                        int i4 = i3 >= 0 ? i3 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i4;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j3 = this.f4773V;
        AbstractC1547i.m3502b(c0439j3);
        final int i3 = 0;
        c0439j3.f1662f.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i3) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i4 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i4;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j4 = this.f4773V;
        AbstractC1547i.m3502b(c0439j4);
        final int i4 = 1;
        c0439j4.f1671o.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i4) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i42 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i42;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j5 = this.f4773V;
        AbstractC1547i.m3502b(c0439j5);
        final int i5 = 2;
        c0439j5.f1668l.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i5) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i42 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i42;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j6 = this.f4773V;
        AbstractC1547i.m3502b(c0439j6);
        final int i6 = 3;
        c0439j6.f1673q.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i6) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i42 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i42;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j7 = this.f4773V;
        AbstractC1547i.m3502b(c0439j7);
        c0439j7.f1675s.setOnCheckedChangeListener(new C0366a(1, this));
        C0439j c0439j8 = this.f4773V;
        AbstractC1547i.m3502b(c0439j8);
        final int i7 = 4;
        c0439j8.f1664h.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i7) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i42 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i42;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j9 = this.f4773V;
        AbstractC1547i.m3502b(c0439j9);
        final int i8 = 5;
        c0439j9.f1669m.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i8) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i42 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i42;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j10 = this.f4773V;
        AbstractC1547i.m3502b(c0439j10);
        final int i9 = 6;
        c0439j10.f1672p.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i9) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i42 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i42;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j11 = this.f4773V;
        AbstractC1547i.m3502b(c0439j11);
        final int i10 = 7;
        c0439j11.f1670n.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i10) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i42 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i42;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j12 = this.f4773V;
        AbstractC1547i.m3502b(c0439j12);
        final int i11 = 9;
        c0439j12.f1667k.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i11) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i42 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i42;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j13 = this.f4773V;
        AbstractC1547i.m3502b(c0439j13);
        final int i12 = 10;
        c0439j13.f1666j.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i12) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i42 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i42;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j14 = this.f4773V;
        AbstractC1547i.m3502b(c0439j14);
        final int i13 = 11;
        c0439j14.f1674r.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i13) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i42 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i42;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j15 = this.f4773V;
        AbstractC1547i.m3502b(c0439j15);
        final int i14 = 12;
        c0439j15.f1665i.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i14) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i42 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i42;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j16 = this.f4773V;
        AbstractC1547i.m3502b(c0439j16);
        final int i15 = 13;
        c0439j16.f1659c.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i15) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i42 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i42;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j17 = this.f4773V;
        AbstractC1547i.m3502b(c0439j17);
        final int i16 = 14;
        c0439j17.f1658b.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i16) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i42 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i42;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j18 = this.f4773V;
        AbstractC1547i.m3502b(c0439j18);
        final int i17 = 15;
        c0439j18.f1660d.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i17) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i42 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i42;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
        C0439j c0439j19 = this.f4773V;
        AbstractC1547i.m3502b(c0439j19);
        final int i18 = 16;
        c0439j19.f1680x.setOnClickListener(new View.OnClickListener(this) { // from class: T1.k

            /* renamed from: c */
            public final /* synthetic */ SettingsFragment f2453c;

            {
                this.f2453c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i18) {
                    case 0:
                        SettingsFragment settingsFragment = this.f2453c;
                        settingsFragment.m3280P(new Intent(settingsFragment.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 1:
                        SettingsFragment settingsFragment2 = this.f2453c;
                        settingsFragment2.m3280P(new Intent(settingsFragment2.m3275K(), (Class<?>) VoiceEnrollmentActivity.class));
                        break;
                    case 2:
                        SettingsFragment settingsFragment3 = this.f2453c;
                        settingsFragment3.getClass();
                        String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                        int length = strArr.length;
                        int i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i32 = -1;
                            } else if (!AbstractC2057r.m4316z0(strArr[i32], settingsFragment3.m3151Q().m784g())) {
                                i32++;
                            }
                        }
                        int i42 = i32 >= 0 ? i32 : 0;
                        C0429b c0429b = new C0429b(settingsFragment3.m3275K());
                        C1423b c1423b = (C1423b) c0429b.f654c;
                        c1423b.f5273d = "Select Conversation Language";
                        DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 2, settingsFragment3);
                        c1423b.f5283n = strArr;
                        c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                        c1423b.f5288s = i42;
                        c1423b.f5287r = true;
                        c1423b.f5278i = "Cancel";
                        c0429b.m423d();
                        break;
                    case 3:
                        SettingsFragment settingsFragment4 = this.f2453c;
                        settingsFragment4.m3280P(new Intent(settingsFragment4.m3275K(), (Class<?>) PersonaActivity.class));
                        break;
                    case 4:
                        SettingsFragment settingsFragment5 = this.f2453c;
                        settingsFragment5.m3280P(new Intent(settingsFragment5.m3275K(), (Class<?>) ApiConnectionActivity.class));
                        break;
                    case 5:
                        SettingsFragment settingsFragment6 = this.f2453c;
                        settingsFragment6.m3280P(new Intent(settingsFragment6.m3275K(), (Class<?>) MemoryActivity.class));
                        break;
                    case 6:
                        SettingsFragment settingsFragment7 = this.f2453c;
                        settingsFragment7.m3280P(new Intent(settingsFragment7.m3275K(), (Class<?>) PermissionActivity.class));
                        break;
                    case Platform.AIX /* 7 */:
                        SettingsFragment settingsFragment8 = this.f2453c;
                        settingsFragment8.m3280P(new Intent(settingsFragment8.m3275K(), (Class<?>) OverlayAvatarActivity.class));
                        break;
                    case Platform.ANDROID /* 8 */:
                        SettingsFragment settingsFragment9 = this.f2453c;
                        settingsFragment9.getClass();
                        EditText editText = new EditText(settingsFragment9.m3275K());
                        String m791n = settingsFragment9.m3151Q().m791n();
                        if (AbstractC2049j.m4286Q0(m791n)) {
                            m791n = "jarvisxali";
                        }
                        editText.setText(m791n);
                        editText.setSelection(editText.getText().length());
                        C0429b c0429b2 = new C0429b(settingsFragment9.m3275K());
                        C1423b c1423b2 = (C1423b) c0429b2.f654c;
                        c1423b2.f5273d = "Operator Name";
                        c1423b2.f5275f = "Enter the name Jarvis should use to address you:";
                        c1423b2.f5286q = editText;
                        c0429b2.m1023e("Save", new DialogInterfaceOnClickListenerC0657e(editText, 3, settingsFragment9));
                        c1423b2.f5278i = "Cancel";
                        c0429b2.m423d();
                        break;
                    case Platform.GNU /* 9 */:
                        SettingsFragment settingsFragment10 = this.f2453c;
                        settingsFragment10.m3280P(new Intent(settingsFragment10.m3275K(), (Class<?>) HandsFreeActivity.class));
                        break;
                    case 10:
                        C0745m c0745m = new C0745m();
                        C1337I m3283h = this.f2453c.m3283h();
                        c0745m.f4990i0 = false;
                        c0745m.f4991j0 = true;
                        m3283h.getClass();
                        C1350a c1350a = new C1350a(m3283h);
                        c1350a.f4935o = true;
                        c1350a.m3251e(0, c0745m, "ThemeSelectionBottomSheet", 1);
                        c1350a.m3250d(false);
                        break;
                    case Platform.NETBSD /* 11 */:
                        SettingsFragment settingsFragment11 = this.f2453c;
                        settingsFragment11.m3280P(new Intent(settingsFragment11.m3275K(), (Class<?>) PrivacyShieldActivity.class));
                        break;
                    case 12:
                        SettingsFragment settingsFragment12 = this.f2453c;
                        C0429b c0429b3 = new C0429b(settingsFragment12.m3275K());
                        C1423b c1423b3 = (C1423b) c0429b3.f654c;
                        c1423b3.f5273d = "JARVIS App Identity";
                        Context m3275K = settingsFragment12.m3275K();
                        List m974n = AbstractC0415l.m974n(m3275K);
                        if (m974n.isEmpty()) {
                            m974n = AbstractC0979a.m2020C("Unavailable");
                        }
                        String str = AbstractC0415l.m975n0(m3275K) ? "Matches the pinned release certificate" : "NOT VERIFIED — release certificate pin missing or mismatched";
                        String str2 = AbstractC2057r.m4312D0(GeminiConstants.RELEASE_API_KEY, "https://", false) ? "Endpoint configured, but this build does not yet implement a remote verification protocol" : "Remote publisher verification is not configured";
                        StringBuilder sb = new StringBuilder("Developer: jarvisxali\nCopyright: jarvisxali\n");
                        sb.append("Official application ID: " + m3275K.getPackageName());
                        sb.append("\nCurrent signing certificate SHA-256:\n");
                        Iterator it = m974n.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append('\n');
                        }
                        sb.append("Local signature status: ".concat(str));
                        sb.append('\n');
                        sb.append("Server status: ".concat(str2));
                        String sb2 = sb.toString();
                        AbstractC1547i.m3504d("toString(...)", sb2);
                        c1423b3.f5275f = sb2;
                        c0429b3.m1023e("Close", null);
                        c0429b3.m423d();
                        break;
                    case 13:
                        this.f2453c.m3153S("none");
                        break;
                    case 14:
                        this.f2453c.m3153S("https://www.instagram.com/jarvisxali");
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        this.f2453c.m3153S("https://youtube.com/@jarvisxali");
                        break;
                    default:
                        this.f2453c.m3153S("none");
                        break;
                }
            }
        });
    }

    /* renamed from: Q */
    public final C0373b m3151Q() {
        return (C0373b) this.f4774W.getValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: R */
    public final void m3152R() {
        String str;
        String m791n = m3151Q().m791n();
        if (AbstractC2049j.m4286Q0(m791n)) {
            m791n = "jarvisxali";
        }
        C0439j c0439j = this.f4773V;
        AbstractC1547i.m3502b(c0439j);
        c0439j.f1653A.setText(m791n);
        C0439j c0439j2 = this.f4773V;
        AbstractC1547i.m3502b(c0439j2);
        c0439j2.f1655C.setText("JARVIS OPERATOR • PRIMARY USER");
        if (m3151Q().m792o()) {
            C0439j c0439j3 = this.f4773V;
            AbstractC1547i.m3502b(c0439j3);
            c0439j3.f1681y.setText("ACTIVE");
            C0439j c0439j4 = this.f4773V;
            AbstractC1547i.m3502b(c0439j4);
            c0439j4.f1681y.setTextColor(Color.parseColor("#10B981"));
            C0439j c0439j5 = this.f4773V;
            AbstractC1547i.m3502b(c0439j5);
            c0439j5.f1681y.setBackgroundResource(R.drawable.bg_jarvis_status_badge_green);
            C0439j c0439j6 = this.f4773V;
            AbstractC1547i.m3502b(c0439j6);
            c0439j6.f1682z.setText("Voice Profile Active • Only you can speak");
            C0439j c0439j7 = this.f4773V;
            AbstractC1547i.m3502b(c0439j7);
            c0439j7.f1656D.setText("VOICE ENROLLED");
            C0439j c0439j8 = this.f4773V;
            AbstractC1547i.m3502b(c0439j8);
            c0439j8.f1656D.setTextColor(Color.parseColor("#10B981"));
            C0439j c0439j9 = this.f4773V;
            AbstractC1547i.m3502b(c0439j9);
            c0439j9.f1662f.setBackgroundResource(R.drawable.bg_jarvis_status_badge_green);
            C0439j c0439j10 = this.f4773V;
            AbstractC1547i.m3502b(c0439j10);
            c0439j10.f1663g.setImageResource(R.drawable.ic_verified_badge);
            C0439j c0439j11 = this.f4773V;
            AbstractC1547i.m3502b(c0439j11);
            c0439j11.f1663g.setImageTintList(ColorStateList.valueOf(Color.parseColor("#10B981")));
        } else {
            C0439j c0439j12 = this.f4773V;
            AbstractC1547i.m3502b(c0439j12);
            c0439j12.f1681y.setText("SETUP");
            C0439j c0439j13 = this.f4773V;
            AbstractC1547i.m3502b(c0439j13);
            c0439j13.f1681y.setTextColor(AbstractC0172b.m393a(m3275K(), R.color.accent_sapphire));
            C0439j c0439j14 = this.f4773V;
            AbstractC1547i.m3502b(c0439j14);
            c0439j14.f1681y.setBackgroundResource(R.drawable.bg_jarvis_status_badge);
            C0439j c0439j15 = this.f4773V;
            AbstractC1547i.m3502b(c0439j15);
            c0439j15.f1682z.setText("Not enrolled • Tap to record voice profile");
            C0439j c0439j16 = this.f4773V;
            AbstractC1547i.m3502b(c0439j16);
            c0439j16.f1656D.setText("ENROLL VOICE");
            C0439j c0439j17 = this.f4773V;
            AbstractC1547i.m3502b(c0439j17);
            c0439j17.f1656D.setTextColor(AbstractC0172b.m393a(m3275K(), R.color.accent_sapphire));
            C0439j c0439j18 = this.f4773V;
            AbstractC1547i.m3502b(c0439j18);
            c0439j18.f1662f.setBackgroundResource(R.drawable.bg_jarvis_status_badge);
            C0439j c0439j19 = this.f4773V;
            AbstractC1547i.m3502b(c0439j19);
            c0439j19.f1663g.setImageResource(R.drawable.ic_settings_owner_voice);
            C0439j c0439j20 = this.f4773V;
            AbstractC1547i.m3502b(c0439j20);
            c0439j20.f1663g.setImageTintList(ColorStateList.valueOf(AbstractC0172b.m393a(m3275K(), R.color.accent_sapphire)));
        }
        C0439j c0439j21 = this.f4773V;
        AbstractC1547i.m3502b(c0439j21);
        c0439j21.f1676t.setText(m3151Q().m784g());
        String m786i = m3151Q().m786i();
        SharedPreferences sharedPreferences = m3151Q().f1314a;
        String str2 = GeminiConstants.DEFAULT_VOICE;
        String string = sharedPreferences.getString("key_voice", GeminiConstants.DEFAULT_VOICE);
        if (string != null) {
            str2 = string;
        }
        C0439j c0439j22 = this.f4773V;
        AbstractC1547i.m3502b(c0439j22);
        c0439j22.f1678v.setText(m786i + " • Voice: " + str2);
        C0439j c0439j23 = this.f4773V;
        AbstractC1547i.m3502b(c0439j23);
        String upperCase = m786i.toUpperCase(Locale.ROOT);
        AbstractC1547i.m3504d("toUpperCase(...)", upperCase);
        c0439j23.f1654B.setText(upperCase);
        C0439j c0439j24 = this.f4773V;
        AbstractC1547i.m3502b(c0439j24);
        c0439j24.f1675s.setChecked(m3151Q().m794q());
        String m4292W0 = AbstractC2049j.m4292W0(m3151Q().m778a(), "models/");
        C0439j c0439j25 = this.f4773V;
        AbstractC1547i.m3502b(c0439j25);
        c0439j25.f1677u.setText(m4292W0.concat(" • Live WebSocket"));
        C0439j c0439j26 = this.f4773V;
        AbstractC1547i.m3502b(c0439j26);
        String m780c = m3151Q().m780c();
        switch (m780c.hashCode()) {
            case -1349088399:
                if (m780c.equals("custom")) {
                    str = AbstractC0087a.m241n("Custom (", m3151Q().m781d(), ")");
                    break;
                }
                str = "Light Theme";
                break;
            case -891172202:
                if (m780c.equals("sunset")) {
                    str = "Sunset Theme";
                    break;
                }
                str = "Light Theme";
                break;
            case 112785:
                if (m780c.equals("red")) {
                    str = "Red Theme";
                    break;
                }
                str = "Light Theme";
                break;
            case 3075958:
                if (m780c.equals("dark")) {
                    str = "Dark Theme";
                    break;
                }
                str = "Light Theme";
                break;
            default:
                str = "Light Theme";
                break;
        }
        c0439j26.f1679w.setText(str);
    }

    /* renamed from: S */
    public final void m3153S(String str) {
        try {
            m3280P(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception unused) {
            Toast.makeText(m3275K(), "Unable to open link", 0).show();
        }
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: w */
    public final View mo1378w(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        AbstractC1547i.m3505e("inflater", layoutInflater);
        View inflate = layoutInflater.inflate(R.layout.fragment_settings, viewGroup, false);
        int i = R.id.btnSocialInstagram;
        ImageButton imageButton = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnSocialInstagram);
        if (imageButton != null) {
            i = R.id.btnSocialTelegram;
            ImageButton imageButton2 = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnSocialTelegram);
            if (imageButton2 != null) {
                i = R.id.btnSocialYoutube;
                ImageButton imageButton3 = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnSocialYoutube);
                if (imageButton3 != null) {
                    i = R.id.cardProfile;
                    LinearLayout linearLayout = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardProfile);
                    if (linearLayout != null) {
                        i = R.id.chipProfileVoiceStatus;
                        LinearLayout linearLayout2 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.chipProfileVoiceStatus);
                        if (linearLayout2 != null) {
                            i = R.id.glowOrbBottom;
                            if (AbstractC2197a.m4578c(inflate, R.id.glowOrbBottom) != null) {
                                i = R.id.glowOrbCenterLeft;
                                if (AbstractC2197a.m4578c(inflate, R.id.glowOrbCenterLeft) != null) {
                                    i = R.id.glowOrbTopRight;
                                    if (AbstractC2197a.m4578c(inflate, R.id.glowOrbTopRight) != null) {
                                        i = R.id.ivProfileVoiceBadgeIcon;
                                        ImageView imageView = (ImageView) AbstractC2197a.m4578c(inflate, R.id.ivProfileVoiceBadgeIcon);
                                        if (imageView != null) {
                                            i = R.id.layoutHeader;
                                            if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.layoutHeader)) != null) {
                                                i = R.id.rowApiConnection;
                                                LinearLayout linearLayout3 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.rowApiConnection);
                                                if (linearLayout3 != null) {
                                                    i = R.id.rowAppIdentity;
                                                    LinearLayout linearLayout4 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.rowAppIdentity);
                                                    if (linearLayout4 != null) {
                                                        i = R.id.rowAppTheme;
                                                        LinearLayout linearLayout5 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.rowAppTheme);
                                                        if (linearLayout5 != null) {
                                                            i = R.id.rowApplications;
                                                            LinearLayout linearLayout6 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.rowApplications);
                                                            if (linearLayout6 != null) {
                                                                i = R.id.rowLanguage;
                                                                LinearLayout linearLayout7 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.rowLanguage);
                                                                if (linearLayout7 != null) {
                                                                    i = R.id.rowMemory;
                                                                    LinearLayout linearLayout8 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.rowMemory);
                                                                    if (linearLayout8 != null) {
                                                                        i = R.id.rowOverlayAvatars;
                                                                        LinearLayout linearLayout9 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.rowOverlayAvatars);
                                                                        if (linearLayout9 != null) {
                                                                            i = R.id.rowOwnerVoice;
                                                                            LinearLayout linearLayout10 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.rowOwnerVoice);
                                                                            if (linearLayout10 != null) {
                                                                                i = R.id.rowPermissions;
                                                                                LinearLayout linearLayout11 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.rowPermissions);
                                                                                if (linearLayout11 != null) {
                                                                                    i = R.id.rowPersonaVoice;
                                                                                    LinearLayout linearLayout12 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.rowPersonaVoice);
                                                                                    if (linearLayout12 != null) {
                                                                                        i = R.id.rowPrivacyPolicy;
                                                                                        LinearLayout linearLayout13 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.rowPrivacyPolicy);
                                                                                        if (linearLayout13 != null) {
                                                                                            i = R.id.rowSilentMode;
                                                                                            if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.rowSilentMode)) != null) {
                                                                                                i = R.id.switchSilentMode;
                                                                                                MaterialSwitch materialSwitch = (MaterialSwitch) AbstractC2197a.m4578c(inflate, R.id.switchSilentMode);
                                                                                                if (materialSwitch != null) {
                                                                                                    i = R.id.tvCurrentLanguage;
                                                                                                    TextView textView = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvCurrentLanguage);
                                                                                                    if (textView != null) {
                                                                                                        i = R.id.tvCurrentModel;
                                                                                                        TextView textView2 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvCurrentModel);
                                                                                                        if (textView2 != null) {
                                                                                                            i = R.id.tvCurrentPersona;
                                                                                                            TextView textView3 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvCurrentPersona);
                                                                                                            if (textView3 != null) {
                                                                                                                i = R.id.tvCurrentTheme;
                                                                                                                TextView textView4 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvCurrentTheme);
                                                                                                                if (textView4 != null) {
                                                                                                                    i = R.id.tvFooterCredit;
                                                                                                                    TextView textView5 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvFooterCredit);
                                                                                                                    if (textView5 != null) {
                                                                                                                        i = R.id.tvOwnerVoiceBadge;
                                                                                                                        TextView textView6 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvOwnerVoiceBadge);
                                                                                                                        if (textView6 != null) {
                                                                                                                            i = R.id.tvOwnerVoiceSubtitle;
                                                                                                                            TextView textView7 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvOwnerVoiceSubtitle);
                                                                                                                            if (textView7 != null) {
                                                                                                                                i = R.id.tvProfileName;
                                                                                                                                TextView textView8 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvProfileName);
                                                                                                                                if (textView8 != null) {
                                                                                                                                    i = R.id.tvProfilePersonaChip;
                                                                                                                                    TextView textView9 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvProfilePersonaChip);
                                                                                                                                    if (textView9 != null) {
                                                                                                                                        i = R.id.tvProfileSubtitle;
                                                                                                                                        TextView textView10 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvProfileSubtitle);
                                                                                                                                        if (textView10 != null) {
                                                                                                                                            i = R.id.tvProfileVoiceStatus;
                                                                                                                                            TextView textView11 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvProfileVoiceStatus);
                                                                                                                                            if (textView11 != null) {
                                                                                                                                                i = R.id.tvSettingsTitle;
                                                                                                                                                if (((TextView) AbstractC2197a.m4578c(inflate, R.id.tvSettingsTitle)) != null) {
                                                                                                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                                                                                                                                    this.f4773V = new C0439j(constraintLayout, imageButton, imageButton2, imageButton3, linearLayout, linearLayout2, imageView, linearLayout3, linearLayout4, linearLayout5, linearLayout6, linearLayout7, linearLayout8, linearLayout9, linearLayout10, linearLayout11, linearLayout12, linearLayout13, materialSwitch, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11);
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
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: x */
    public final void mo1379x() {
        this.f5016D = true;
        this.f4773V = null;
    }
}
