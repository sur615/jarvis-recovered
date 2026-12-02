package com.jarvis.assistant.p104ui.settings;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.button.MaterialButton;
import com.jarvis.assistant.R;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.p104ui.permission.PermissionActivity;
import com.jarvis.assistant.p104ui.settings.ApiConnectionActivity;
import com.jarvis.assistant.p104ui.settings.HandsFreeActivity;
import com.sun.jna.Platform;
import kotlin.jvm.internal.AbstractC1547i;
import p016E.AbstractC0172b;
import p043L1.C0431b;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p120h.AbstractActivityC1430i;
import p163s2.AbstractC2049j;
import p164t.AbstractC2059a;
import p170u1.AbstractC2197a;

/* loaded from: classes.dex */
public final class HandsFreeActivity extends AbstractActivityC1430i {

    /* renamed from: C */
    public static final /* synthetic */ int f4761C = 0;

    /* renamed from: B */
    public C0431b f4762B;

    @Override // p120h.AbstractActivityC1430i, p096b.AbstractActivityC1120o, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AbstractC0730a.m1577d(this);
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_hands_free, (ViewGroup) null, false);
        int i = R.id.btnBack;
        ImageButton imageButton = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnBack);
        if (imageButton != null) {
            i = R.id.btnConfigureApi;
            MaterialButton materialButton = (MaterialButton) AbstractC2197a.m4578c(inflate, R.id.btnConfigureApi);
            if (materialButton != null) {
                i = R.id.btnHandsFreeDiscussion;
                LinearLayout linearLayout = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.btnHandsFreeDiscussion);
                if (linearLayout != null) {
                    i = R.id.btnHandsFreeInstagram;
                    LinearLayout linearLayout2 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.btnHandsFreeInstagram);
                    if (linearLayout2 != null) {
                        i = R.id.btnHandsFreeOfficialTelegram;
                        LinearLayout linearLayout3 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.btnHandsFreeOfficialTelegram);
                        if (linearLayout3 != null) {
                            i = R.id.btnOpenAccessibilitySettings;
                            MaterialButton materialButton2 = (MaterialButton) AbstractC2197a.m4578c(inflate, R.id.btnOpenAccessibilitySettings);
                            if (materialButton2 != null) {
                                i = R.id.btnOpenAllPermissions;
                                MaterialButton materialButton3 = (MaterialButton) AbstractC2197a.m4578c(inflate, R.id.btnOpenAllPermissions);
                                if (materialButton3 != null) {
                                    i = R.id.btnToggleAccessibility;
                                    MaterialButton materialButton4 = (MaterialButton) AbstractC2197a.m4578c(inflate, R.id.btnToggleAccessibility);
                                    if (materialButton4 != null) {
                                        i = R.id.dotAccessibilityStatus;
                                        View m4578c = AbstractC2197a.m4578c(inflate, R.id.dotAccessibilityStatus);
                                        if (m4578c != null) {
                                            i = R.id.tvAccessibilityStatus;
                                            TextView textView = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvAccessibilityStatus);
                                            if (textView != null) {
                                                i = R.id.tvFooterHandsFree;
                                                TextView textView2 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvFooterHandsFree);
                                                if (textView2 != null) {
                                                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) inflate;
                                                    C0431b c0431b = new C0431b();
                                                    c0431b.f1521a = coordinatorLayout;
                                                    c0431b.f1522b = imageButton;
                                                    c0431b.f1523c = materialButton;
                                                    c0431b.f1527g = linearLayout;
                                                    c0431b.f1528h = linearLayout2;
                                                    c0431b.f1529i = linearLayout3;
                                                    c0431b.f1524d = materialButton2;
                                                    c0431b.f1525e = materialButton3;
                                                    c0431b.f1526f = materialButton4;
                                                    c0431b.f1530j = m4578c;
                                                    c0431b.f1531k = textView;
                                                    c0431b.f1532l = textView2;
                                                    this.f4762B = c0431b;
                                                    setContentView(coordinatorLayout);
                                                    C0431b c0431b2 = this.f4762B;
                                                    if (c0431b2 == null) {
                                                        AbstractC1547i.m3508h("binding");
                                                        throw null;
                                                    }
                                                    CoordinatorLayout coordinatorLayout2 = (CoordinatorLayout) c0431b2.f1521a;
                                                    AbstractC1547i.m3504d("getRoot(...)", coordinatorLayout2);
                                                    AbstractC0730a.m1576c(coordinatorLayout2);
                                                    C0431b c0431b3 = this.f4762B;
                                                    if (c0431b3 == null) {
                                                        AbstractC1547i.m3508h("binding");
                                                        throw null;
                                                    }
                                                    final int i3 = 0;
                                                    ((ImageButton) c0431b3.f1522b).setOnClickListener(new View.OnClickListener(this) { // from class: T1.d

                                                        /* renamed from: c */
                                                        public final /* synthetic */ HandsFreeActivity f2438c;

                                                        {
                                                            this.f2438c = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            HandsFreeActivity handsFreeActivity = this.f2438c;
                                                            switch (i3) {
                                                                case 0:
                                                                    int i4 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i5 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent);
                                                                        break;
                                                                    } catch (Exception unused) {
                                                                        return;
                                                                    }
                                                                case 2:
                                                                    int i6 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent2.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent2);
                                                                        break;
                                                                    } catch (Exception unused2) {
                                                                        return;
                                                                    }
                                                                case 3:
                                                                    int i7 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) PermissionActivity.class));
                                                                    break;
                                                                case 4:
                                                                    int i8 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) ApiConnectionActivity.class));
                                                                    break;
                                                                case 5:
                                                                    int i9 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                                case 6:
                                                                    int i10 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://t.me/+DmyO7NFUia01YTVl");
                                                                    break;
                                                                case Platform.AIX /* 7 */:
                                                                    int i11 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://www.instagram.com/jarvisxali");
                                                                    break;
                                                                default:
                                                                    int i12 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    C0431b c0431b4 = this.f4762B;
                                                    if (c0431b4 == null) {
                                                        AbstractC1547i.m3508h("binding");
                                                        throw null;
                                                    }
                                                    final int i4 = 1;
                                                    ((MaterialButton) c0431b4.f1526f).setOnClickListener(new View.OnClickListener(this) { // from class: T1.d

                                                        /* renamed from: c */
                                                        public final /* synthetic */ HandsFreeActivity f2438c;

                                                        {
                                                            this.f2438c = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            HandsFreeActivity handsFreeActivity = this.f2438c;
                                                            switch (i4) {
                                                                case 0:
                                                                    int i42 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i5 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent);
                                                                        break;
                                                                    } catch (Exception unused) {
                                                                        return;
                                                                    }
                                                                case 2:
                                                                    int i6 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent2.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent2);
                                                                        break;
                                                                    } catch (Exception unused2) {
                                                                        return;
                                                                    }
                                                                case 3:
                                                                    int i7 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) PermissionActivity.class));
                                                                    break;
                                                                case 4:
                                                                    int i8 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) ApiConnectionActivity.class));
                                                                    break;
                                                                case 5:
                                                                    int i9 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                                case 6:
                                                                    int i10 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://t.me/+DmyO7NFUia01YTVl");
                                                                    break;
                                                                case Platform.AIX /* 7 */:
                                                                    int i11 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://www.instagram.com/jarvisxali");
                                                                    break;
                                                                default:
                                                                    int i12 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    C0431b c0431b5 = this.f4762B;
                                                    if (c0431b5 == null) {
                                                        AbstractC1547i.m3508h("binding");
                                                        throw null;
                                                    }
                                                    final int i5 = 2;
                                                    ((MaterialButton) c0431b5.f1524d).setOnClickListener(new View.OnClickListener(this) { // from class: T1.d

                                                        /* renamed from: c */
                                                        public final /* synthetic */ HandsFreeActivity f2438c;

                                                        {
                                                            this.f2438c = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            HandsFreeActivity handsFreeActivity = this.f2438c;
                                                            switch (i5) {
                                                                case 0:
                                                                    int i42 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i52 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent);
                                                                        break;
                                                                    } catch (Exception unused) {
                                                                        return;
                                                                    }
                                                                case 2:
                                                                    int i6 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent2.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent2);
                                                                        break;
                                                                    } catch (Exception unused2) {
                                                                        return;
                                                                    }
                                                                case 3:
                                                                    int i7 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) PermissionActivity.class));
                                                                    break;
                                                                case 4:
                                                                    int i8 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) ApiConnectionActivity.class));
                                                                    break;
                                                                case 5:
                                                                    int i9 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                                case 6:
                                                                    int i10 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://t.me/+DmyO7NFUia01YTVl");
                                                                    break;
                                                                case Platform.AIX /* 7 */:
                                                                    int i11 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://www.instagram.com/jarvisxali");
                                                                    break;
                                                                default:
                                                                    int i12 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    C0431b c0431b6 = this.f4762B;
                                                    if (c0431b6 == null) {
                                                        AbstractC1547i.m3508h("binding");
                                                        throw null;
                                                    }
                                                    final int i6 = 3;
                                                    ((MaterialButton) c0431b6.f1525e).setOnClickListener(new View.OnClickListener(this) { // from class: T1.d

                                                        /* renamed from: c */
                                                        public final /* synthetic */ HandsFreeActivity f2438c;

                                                        {
                                                            this.f2438c = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            HandsFreeActivity handsFreeActivity = this.f2438c;
                                                            switch (i6) {
                                                                case 0:
                                                                    int i42 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i52 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent);
                                                                        break;
                                                                    } catch (Exception unused) {
                                                                        return;
                                                                    }
                                                                case 2:
                                                                    int i62 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent2.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent2);
                                                                        break;
                                                                    } catch (Exception unused2) {
                                                                        return;
                                                                    }
                                                                case 3:
                                                                    int i7 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) PermissionActivity.class));
                                                                    break;
                                                                case 4:
                                                                    int i8 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) ApiConnectionActivity.class));
                                                                    break;
                                                                case 5:
                                                                    int i9 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                                case 6:
                                                                    int i10 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://t.me/+DmyO7NFUia01YTVl");
                                                                    break;
                                                                case Platform.AIX /* 7 */:
                                                                    int i11 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://www.instagram.com/jarvisxali");
                                                                    break;
                                                                default:
                                                                    int i12 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    C0431b c0431b7 = this.f4762B;
                                                    if (c0431b7 == null) {
                                                        AbstractC1547i.m3508h("binding");
                                                        throw null;
                                                    }
                                                    final int i7 = 4;
                                                    ((MaterialButton) c0431b7.f1523c).setOnClickListener(new View.OnClickListener(this) { // from class: T1.d

                                                        /* renamed from: c */
                                                        public final /* synthetic */ HandsFreeActivity f2438c;

                                                        {
                                                            this.f2438c = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            HandsFreeActivity handsFreeActivity = this.f2438c;
                                                            switch (i7) {
                                                                case 0:
                                                                    int i42 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i52 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent);
                                                                        break;
                                                                    } catch (Exception unused) {
                                                                        return;
                                                                    }
                                                                case 2:
                                                                    int i62 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent2.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent2);
                                                                        break;
                                                                    } catch (Exception unused2) {
                                                                        return;
                                                                    }
                                                                case 3:
                                                                    int i72 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) PermissionActivity.class));
                                                                    break;
                                                                case 4:
                                                                    int i8 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) ApiConnectionActivity.class));
                                                                    break;
                                                                case 5:
                                                                    int i9 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                                case 6:
                                                                    int i10 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://t.me/+DmyO7NFUia01YTVl");
                                                                    break;
                                                                case Platform.AIX /* 7 */:
                                                                    int i11 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://www.instagram.com/jarvisxali");
                                                                    break;
                                                                default:
                                                                    int i12 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    C0431b c0431b8 = this.f4762B;
                                                    if (c0431b8 == null) {
                                                        AbstractC1547i.m3508h("binding");
                                                        throw null;
                                                    }
                                                    final int i8 = 5;
                                                    ((LinearLayout) c0431b8.f1529i).setOnClickListener(new View.OnClickListener(this) { // from class: T1.d

                                                        /* renamed from: c */
                                                        public final /* synthetic */ HandsFreeActivity f2438c;

                                                        {
                                                            this.f2438c = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            HandsFreeActivity handsFreeActivity = this.f2438c;
                                                            switch (i8) {
                                                                case 0:
                                                                    int i42 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i52 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent);
                                                                        break;
                                                                    } catch (Exception unused) {
                                                                        return;
                                                                    }
                                                                case 2:
                                                                    int i62 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent2.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent2);
                                                                        break;
                                                                    } catch (Exception unused2) {
                                                                        return;
                                                                    }
                                                                case 3:
                                                                    int i72 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) PermissionActivity.class));
                                                                    break;
                                                                case 4:
                                                                    int i82 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) ApiConnectionActivity.class));
                                                                    break;
                                                                case 5:
                                                                    int i9 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                                case 6:
                                                                    int i10 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://t.me/+DmyO7NFUia01YTVl");
                                                                    break;
                                                                case Platform.AIX /* 7 */:
                                                                    int i11 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://www.instagram.com/jarvisxali");
                                                                    break;
                                                                default:
                                                                    int i12 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    C0431b c0431b9 = this.f4762B;
                                                    if (c0431b9 == null) {
                                                        AbstractC1547i.m3508h("binding");
                                                        throw null;
                                                    }
                                                    final int i9 = 6;
                                                    ((LinearLayout) c0431b9.f1527g).setOnClickListener(new View.OnClickListener(this) { // from class: T1.d

                                                        /* renamed from: c */
                                                        public final /* synthetic */ HandsFreeActivity f2438c;

                                                        {
                                                            this.f2438c = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            HandsFreeActivity handsFreeActivity = this.f2438c;
                                                            switch (i9) {
                                                                case 0:
                                                                    int i42 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i52 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent);
                                                                        break;
                                                                    } catch (Exception unused) {
                                                                        return;
                                                                    }
                                                                case 2:
                                                                    int i62 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent2.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent2);
                                                                        break;
                                                                    } catch (Exception unused2) {
                                                                        return;
                                                                    }
                                                                case 3:
                                                                    int i72 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) PermissionActivity.class));
                                                                    break;
                                                                case 4:
                                                                    int i82 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) ApiConnectionActivity.class));
                                                                    break;
                                                                case 5:
                                                                    int i92 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                                case 6:
                                                                    int i10 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://t.me/+DmyO7NFUia01YTVl");
                                                                    break;
                                                                case Platform.AIX /* 7 */:
                                                                    int i11 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://www.instagram.com/jarvisxali");
                                                                    break;
                                                                default:
                                                                    int i12 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    C0431b c0431b10 = this.f4762B;
                                                    if (c0431b10 == null) {
                                                        AbstractC1547i.m3508h("binding");
                                                        throw null;
                                                    }
                                                    final int i10 = 7;
                                                    ((LinearLayout) c0431b10.f1528h).setOnClickListener(new View.OnClickListener(this) { // from class: T1.d

                                                        /* renamed from: c */
                                                        public final /* synthetic */ HandsFreeActivity f2438c;

                                                        {
                                                            this.f2438c = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            HandsFreeActivity handsFreeActivity = this.f2438c;
                                                            switch (i10) {
                                                                case 0:
                                                                    int i42 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i52 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent);
                                                                        break;
                                                                    } catch (Exception unused) {
                                                                        return;
                                                                    }
                                                                case 2:
                                                                    int i62 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent2.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent2);
                                                                        break;
                                                                    } catch (Exception unused2) {
                                                                        return;
                                                                    }
                                                                case 3:
                                                                    int i72 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) PermissionActivity.class));
                                                                    break;
                                                                case 4:
                                                                    int i82 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) ApiConnectionActivity.class));
                                                                    break;
                                                                case 5:
                                                                    int i92 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                                case 6:
                                                                    int i102 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://t.me/+DmyO7NFUia01YTVl");
                                                                    break;
                                                                case Platform.AIX /* 7 */:
                                                                    int i11 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://www.instagram.com/jarvisxali");
                                                                    break;
                                                                default:
                                                                    int i12 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    C0431b c0431b11 = this.f4762B;
                                                    if (c0431b11 == null) {
                                                        AbstractC1547i.m3508h("binding");
                                                        throw null;
                                                    }
                                                    final int i11 = 8;
                                                    ((TextView) c0431b11.f1532l).setOnClickListener(new View.OnClickListener(this) { // from class: T1.d

                                                        /* renamed from: c */
                                                        public final /* synthetic */ HandsFreeActivity f2438c;

                                                        {
                                                            this.f2438c = this;
                                                        }

                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            HandsFreeActivity handsFreeActivity = this.f2438c;
                                                            switch (i11) {
                                                                case 0:
                                                                    int i42 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.finish();
                                                                    break;
                                                                case 1:
                                                                    int i52 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent);
                                                                        break;
                                                                    } catch (Exception unused) {
                                                                        return;
                                                                    }
                                                                case 2:
                                                                    int i62 = HandsFreeActivity.f4761C;
                                                                    AbstractC1547i.m3505e("context", handsFreeActivity);
                                                                    try {
                                                                        Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                        intent2.addFlags(268435456);
                                                                        handsFreeActivity.startActivity(intent2);
                                                                        break;
                                                                    } catch (Exception unused2) {
                                                                        return;
                                                                    }
                                                                case 3:
                                                                    int i72 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) PermissionActivity.class));
                                                                    break;
                                                                case 4:
                                                                    int i82 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.startActivity(new Intent(handsFreeActivity, (Class<?>) ApiConnectionActivity.class));
                                                                    break;
                                                                case 5:
                                                                    int i92 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
                                                                case 6:
                                                                    int i102 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://t.me/+DmyO7NFUia01YTVl");
                                                                    break;
                                                                case Platform.AIX /* 7 */:
                                                                    int i112 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("https://www.instagram.com/jarvisxali");
                                                                    break;
                                                                default:
                                                                    int i12 = HandsFreeActivity.f4761C;
                                                                    handsFreeActivity.m3141v("none");
                                                                    break;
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
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    @Override // p120h.AbstractActivityC1430i, android.app.Activity
    public final void onResume() {
        boolean m4276G0;
        super.onResume();
        C0752e c0752e = JarvisAccessibilityService.f4595v;
        if (JarvisAccessibilityService.f4598y != null) {
            m4276G0 = true;
        } else {
            String m4318b = AbstractC2059a.m4318b(getPackageName(), "/", JarvisAccessibilityService.class.getCanonicalName());
            String string = Settings.Secure.getString(getContentResolver(), "enabled_accessibility_services");
            m4276G0 = string == null ? false : AbstractC2049j.m4276G0(string, m4318b, false);
        }
        if (m4276G0) {
            C0431b c0431b = this.f4762B;
            if (c0431b == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((View) c0431b.f1530j).setBackgroundTintList(ColorStateList.valueOf(AbstractC0172b.m393a(this, R.color.status_green)));
            C0431b c0431b2 = this.f4762B;
            if (c0431b2 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((TextView) c0431b2.f1531k).setText("HANDS-FREE SERVICE: ACTIVE");
            C0431b c0431b3 = this.f4762B;
            if (c0431b3 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            ((TextView) c0431b3.f1531k).setTextColor(AbstractC0172b.m393a(this, R.color.status_green));
            C0431b c0431b4 = this.f4762B;
            if (c0431b4 != null) {
                ((MaterialButton) c0431b4.f1526f).setText("Accessibility Service is Active");
                return;
            } else {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
        }
        C0431b c0431b5 = this.f4762B;
        if (c0431b5 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        ((View) c0431b5.f1530j).setBackgroundTintList(ColorStateList.valueOf(AbstractC0172b.m393a(this, R.color.status_red)));
        C0431b c0431b6 = this.f4762B;
        if (c0431b6 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        ((TextView) c0431b6.f1531k).setText("SERVICE DISABLED • TAP TO ENABLE");
        C0431b c0431b7 = this.f4762B;
        if (c0431b7 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        ((TextView) c0431b7.f1531k).setTextColor(AbstractC0172b.m393a(this, R.color.status_red));
        C0431b c0431b8 = this.f4762B;
        if (c0431b8 != null) {
            ((MaterialButton) c0431b8.f1526f).setText("Enable Accessibility Service");
        } else {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
    }

    /* renamed from: v */
    public final void m3141v(String str) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception unused) {
            Toast.makeText(this, "Unable to open link", 0).show();
        }
    }
}
