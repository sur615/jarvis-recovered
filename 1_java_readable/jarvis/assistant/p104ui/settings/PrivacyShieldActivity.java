package com.jarvis.assistant.p104ui.settings;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.jarvis.assistant.R;
import com.jarvis.assistant.p104ui.settings.PrivacyShieldActivity;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;
import p120h.AbstractActivityC1430i;
import p122h1.C1465o;
import p170u1.AbstractC2197a;

/* loaded from: classes.dex */
public final class PrivacyShieldActivity extends AbstractActivityC1430i {

    /* renamed from: C */
    public static final /* synthetic */ int f4771C = 0;

    /* renamed from: B */
    public C1465o f4772B;

    @Override // p120h.AbstractActivityC1430i, p096b.AbstractActivityC1120o, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AbstractC0730a.m1577d(this);
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_privacy_shield, (ViewGroup) null, false);
        int i = R.id.btnBack;
        ImageButton imageButton = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnBack);
        if (imageButton != null) {
            i = R.id.btnJoinInstagram;
            LinearLayout linearLayout = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.btnJoinInstagram);
            if (linearLayout != null) {
                i = R.id.btnJoinOfficialTelegram;
                LinearLayout linearLayout2 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.btnJoinOfficialTelegram);
                if (linearLayout2 != null) {
                    i = R.id.btnJoinTelegram;
                    LinearLayout linearLayout3 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.btnJoinTelegram);
                    if (linearLayout3 != null) {
                        i = R.id.btnJoinYoutube;
                        LinearLayout linearLayout4 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.btnJoinYoutube);
                        if (linearLayout4 != null) {
                            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) inflate;
                            this.f4772B = new C1465o(coordinatorLayout, imageButton, linearLayout, linearLayout2, linearLayout3, linearLayout4);
                            setContentView(coordinatorLayout);
                            C1465o c1465o = this.f4772B;
                            if (c1465o == null) {
                                AbstractC1547i.m3508h("binding");
                                throw null;
                            }
                            CoordinatorLayout coordinatorLayout2 = (CoordinatorLayout) c1465o.f5393a;
                            AbstractC1547i.m3504d("getRoot(...)", coordinatorLayout2);
                            AbstractC0730a.m1576c(coordinatorLayout2);
                            C1465o c1465o2 = this.f4772B;
                            if (c1465o2 == null) {
                                AbstractC1547i.m3508h("binding");
                                throw null;
                            }
                            final int i3 = 0;
                            ((ImageButton) c1465o2.f5394b).setOnClickListener(new View.OnClickListener(this) { // from class: T1.j

                                /* renamed from: c */
                                public final /* synthetic */ PrivacyShieldActivity f2451c;

                                {
                                    this.f2451c = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    PrivacyShieldActivity privacyShieldActivity = this.f2451c;
                                    switch (i3) {
                                        case 0:
                                            int i4 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.finish();
                                            break;
                                        case 1:
                                            int i5 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("none");
                                            break;
                                        case 2:
                                            int i6 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("https://t.me/+DmyO7NFUia01YTVl");
                                            break;
                                        case 3:
                                            int i7 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("https://www.instagram.com/jarvisxali");
                                            break;
                                        default:
                                            int i8 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("https://youtube.com/@jarvisxali");
                                            break;
                                    }
                                }
                            });
                            C1465o c1465o3 = this.f4772B;
                            if (c1465o3 == null) {
                                AbstractC1547i.m3508h("binding");
                                throw null;
                            }
                            final int i4 = 1;
                            ((LinearLayout) c1465o3.f5396d).setOnClickListener(new View.OnClickListener(this) { // from class: T1.j

                                /* renamed from: c */
                                public final /* synthetic */ PrivacyShieldActivity f2451c;

                                {
                                    this.f2451c = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    PrivacyShieldActivity privacyShieldActivity = this.f2451c;
                                    switch (i4) {
                                        case 0:
                                            int i42 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.finish();
                                            break;
                                        case 1:
                                            int i5 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("none");
                                            break;
                                        case 2:
                                            int i6 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("https://t.me/+DmyO7NFUia01YTVl");
                                            break;
                                        case 3:
                                            int i7 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("https://www.instagram.com/jarvisxali");
                                            break;
                                        default:
                                            int i8 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("https://youtube.com/@jarvisxali");
                                            break;
                                    }
                                }
                            });
                            C1465o c1465o4 = this.f4772B;
                            if (c1465o4 == null) {
                                AbstractC1547i.m3508h("binding");
                                throw null;
                            }
                            final int i5 = 2;
                            ((LinearLayout) c1465o4.f5397e).setOnClickListener(new View.OnClickListener(this) { // from class: T1.j

                                /* renamed from: c */
                                public final /* synthetic */ PrivacyShieldActivity f2451c;

                                {
                                    this.f2451c = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    PrivacyShieldActivity privacyShieldActivity = this.f2451c;
                                    switch (i5) {
                                        case 0:
                                            int i42 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.finish();
                                            break;
                                        case 1:
                                            int i52 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("none");
                                            break;
                                        case 2:
                                            int i6 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("https://t.me/+DmyO7NFUia01YTVl");
                                            break;
                                        case 3:
                                            int i7 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("https://www.instagram.com/jarvisxali");
                                            break;
                                        default:
                                            int i8 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("https://youtube.com/@jarvisxali");
                                            break;
                                    }
                                }
                            });
                            C1465o c1465o5 = this.f4772B;
                            if (c1465o5 == null) {
                                AbstractC1547i.m3508h("binding");
                                throw null;
                            }
                            final int i6 = 3;
                            ((LinearLayout) c1465o5.f5395c).setOnClickListener(new View.OnClickListener(this) { // from class: T1.j

                                /* renamed from: c */
                                public final /* synthetic */ PrivacyShieldActivity f2451c;

                                {
                                    this.f2451c = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    PrivacyShieldActivity privacyShieldActivity = this.f2451c;
                                    switch (i6) {
                                        case 0:
                                            int i42 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.finish();
                                            break;
                                        case 1:
                                            int i52 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("none");
                                            break;
                                        case 2:
                                            int i62 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("https://t.me/+DmyO7NFUia01YTVl");
                                            break;
                                        case 3:
                                            int i7 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("https://www.instagram.com/jarvisxali");
                                            break;
                                        default:
                                            int i8 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("https://youtube.com/@jarvisxali");
                                            break;
                                    }
                                }
                            });
                            C1465o c1465o6 = this.f4772B;
                            if (c1465o6 == null) {
                                AbstractC1547i.m3508h("binding");
                                throw null;
                            }
                            final int i7 = 4;
                            ((LinearLayout) c1465o6.f5398f).setOnClickListener(new View.OnClickListener(this) { // from class: T1.j

                                /* renamed from: c */
                                public final /* synthetic */ PrivacyShieldActivity f2451c;

                                {
                                    this.f2451c = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    PrivacyShieldActivity privacyShieldActivity = this.f2451c;
                                    switch (i7) {
                                        case 0:
                                            int i42 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.finish();
                                            break;
                                        case 1:
                                            int i52 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("none");
                                            break;
                                        case 2:
                                            int i62 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("https://t.me/+DmyO7NFUia01YTVl");
                                            break;
                                        case 3:
                                            int i72 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("https://www.instagram.com/jarvisxali");
                                            break;
                                        default:
                                            int i8 = PrivacyShieldActivity.f4771C;
                                            privacyShieldActivity.m3150v("https://youtube.com/@jarvisxali");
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
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    /* renamed from: v */
    public final void m3150v(String str) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception unused) {
        }
    }
}
