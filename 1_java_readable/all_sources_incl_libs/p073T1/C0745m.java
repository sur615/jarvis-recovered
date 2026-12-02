package p073T1;

import android.app.Dialog;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.button.MaterialButton;
import com.jarvis.assistant.R;
import com.jarvis.assistant.p104ui.home.MainActivity;
import com.sun.jna.Platform;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p017E0.C0189p;
import p017E0.DialogC0188o;
import p026G1.C0241b;
import p038J1.C0373b;
import p043L1.C0436g;
import p061Q1.C0674v;
import p085X1.C0911g;
import p088Y1.AbstractC0929i;
import p106d0.C1337I;
import p120h.AbstractActivityC1430i;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p170u1.AbstractC2197a;

/* renamed from: T1.m */
/* loaded from: classes.dex */
public final class C0745m extends C0189p {

    /* renamed from: l0 */
    public C0436g f2456l0;

    /* renamed from: m0 */
    public final C0911g f2457m0 = new C0911g(new C0241b(11));

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: G */
    public final void mo1377G(View view) {
        AbstractC1547i.m3505e("view", view);
        C0911g c0911g = this.f2457m0;
        m1602V(((C0373b) c0911g.getValue()).m780c());
        String m781d = ((C0373b) c0911g.getValue()).m781d();
        C0436g c0436g = this.f2456l0;
        AbstractC1547i.m3502b(c0436g);
        c0436g.f1607f.setText(m781d);
        try {
            C0436g c0436g2 = this.f2456l0;
            AbstractC1547i.m3502b(c0436g2);
            c0436g2.f1619r.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(m781d)));
        } catch (Exception unused) {
        }
        C0436g c0436g3 = this.f2456l0;
        AbstractC1547i.m3502b(c0436g3);
        final int i = 2;
        c0436g3.f1604c.setOnClickListener(new View.OnClickListener(this) { // from class: T1.l

            /* renamed from: c */
            public final /* synthetic */ C0745m f2455c;

            {
                this.f2455c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i) {
                    case 0:
                        this.f2455c.m1600T("#451A03");
                        break;
                    case 1:
                        this.f2455c.m1600T("#F0FDF4");
                        break;
                    case 2:
                        this.f2455c.m1601U("light", "Light");
                        break;
                    case 3:
                        this.f2455c.m1600T("#FAF5FF");
                        break;
                    case 4:
                        this.f2455c.m1601U("dark", "Dark");
                        break;
                    case 5:
                        this.f2455c.m1601U("red", "Red");
                        break;
                    case 6:
                        this.f2455c.m1601U("sunset", "Sunset");
                        break;
                    case Platform.AIX /* 7 */:
                        C0745m c0745m = this.f2455c;
                        C0436g c0436g4 = c0745m.f2456l0;
                        AbstractC1547i.m3502b(c0436g4);
                        c0745m.m1600T(AbstractC2049j.m4303h1(c0436g4.f1607f.getText().toString()).toString());
                        break;
                    case Platform.ANDROID /* 8 */:
                        this.f2455c.m1600T("#000000");
                        break;
                    case Platform.GNU /* 9 */:
                        this.f2455c.m1600T("#1E1B4B");
                        break;
                    default:
                        this.f2455c.m1600T("#042F2E");
                        break;
                }
            }
        });
        C0436g c0436g4 = this.f2456l0;
        AbstractC1547i.m3502b(c0436g4);
        final int i3 = 4;
        c0436g4.f1603b.setOnClickListener(new View.OnClickListener(this) { // from class: T1.l

            /* renamed from: c */
            public final /* synthetic */ C0745m f2455c;

            {
                this.f2455c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i3) {
                    case 0:
                        this.f2455c.m1600T("#451A03");
                        break;
                    case 1:
                        this.f2455c.m1600T("#F0FDF4");
                        break;
                    case 2:
                        this.f2455c.m1601U("light", "Light");
                        break;
                    case 3:
                        this.f2455c.m1600T("#FAF5FF");
                        break;
                    case 4:
                        this.f2455c.m1601U("dark", "Dark");
                        break;
                    case 5:
                        this.f2455c.m1601U("red", "Red");
                        break;
                    case 6:
                        this.f2455c.m1601U("sunset", "Sunset");
                        break;
                    case Platform.AIX /* 7 */:
                        C0745m c0745m = this.f2455c;
                        C0436g c0436g42 = c0745m.f2456l0;
                        AbstractC1547i.m3502b(c0436g42);
                        c0745m.m1600T(AbstractC2049j.m4303h1(c0436g42.f1607f.getText().toString()).toString());
                        break;
                    case Platform.ANDROID /* 8 */:
                        this.f2455c.m1600T("#000000");
                        break;
                    case Platform.GNU /* 9 */:
                        this.f2455c.m1600T("#1E1B4B");
                        break;
                    default:
                        this.f2455c.m1600T("#042F2E");
                        break;
                }
            }
        });
        C0436g c0436g5 = this.f2456l0;
        AbstractC1547i.m3502b(c0436g5);
        final int i4 = 5;
        c0436g5.f1605d.setOnClickListener(new View.OnClickListener(this) { // from class: T1.l

            /* renamed from: c */
            public final /* synthetic */ C0745m f2455c;

            {
                this.f2455c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i4) {
                    case 0:
                        this.f2455c.m1600T("#451A03");
                        break;
                    case 1:
                        this.f2455c.m1600T("#F0FDF4");
                        break;
                    case 2:
                        this.f2455c.m1601U("light", "Light");
                        break;
                    case 3:
                        this.f2455c.m1600T("#FAF5FF");
                        break;
                    case 4:
                        this.f2455c.m1601U("dark", "Dark");
                        break;
                    case 5:
                        this.f2455c.m1601U("red", "Red");
                        break;
                    case 6:
                        this.f2455c.m1601U("sunset", "Sunset");
                        break;
                    case Platform.AIX /* 7 */:
                        C0745m c0745m = this.f2455c;
                        C0436g c0436g42 = c0745m.f2456l0;
                        AbstractC1547i.m3502b(c0436g42);
                        c0745m.m1600T(AbstractC2049j.m4303h1(c0436g42.f1607f.getText().toString()).toString());
                        break;
                    case Platform.ANDROID /* 8 */:
                        this.f2455c.m1600T("#000000");
                        break;
                    case Platform.GNU /* 9 */:
                        this.f2455c.m1600T("#1E1B4B");
                        break;
                    default:
                        this.f2455c.m1600T("#042F2E");
                        break;
                }
            }
        });
        C0436g c0436g6 = this.f2456l0;
        AbstractC1547i.m3502b(c0436g6);
        final int i5 = 6;
        c0436g6.f1606e.setOnClickListener(new View.OnClickListener(this) { // from class: T1.l

            /* renamed from: c */
            public final /* synthetic */ C0745m f2455c;

            {
                this.f2455c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i5) {
                    case 0:
                        this.f2455c.m1600T("#451A03");
                        break;
                    case 1:
                        this.f2455c.m1600T("#F0FDF4");
                        break;
                    case 2:
                        this.f2455c.m1601U("light", "Light");
                        break;
                    case 3:
                        this.f2455c.m1600T("#FAF5FF");
                        break;
                    case 4:
                        this.f2455c.m1601U("dark", "Dark");
                        break;
                    case 5:
                        this.f2455c.m1601U("red", "Red");
                        break;
                    case 6:
                        this.f2455c.m1601U("sunset", "Sunset");
                        break;
                    case Platform.AIX /* 7 */:
                        C0745m c0745m = this.f2455c;
                        C0436g c0436g42 = c0745m.f2456l0;
                        AbstractC1547i.m3502b(c0436g42);
                        c0745m.m1600T(AbstractC2049j.m4303h1(c0436g42.f1607f.getText().toString()).toString());
                        break;
                    case Platform.ANDROID /* 8 */:
                        this.f2455c.m1600T("#000000");
                        break;
                    case Platform.GNU /* 9 */:
                        this.f2455c.m1600T("#1E1B4B");
                        break;
                    default:
                        this.f2455c.m1600T("#042F2E");
                        break;
                }
            }
        });
        C0436g c0436g7 = this.f2456l0;
        AbstractC1547i.m3502b(c0436g7);
        final int i6 = 7;
        c0436g7.f1602a.setOnClickListener(new View.OnClickListener(this) { // from class: T1.l

            /* renamed from: c */
            public final /* synthetic */ C0745m f2455c;

            {
                this.f2455c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i6) {
                    case 0:
                        this.f2455c.m1600T("#451A03");
                        break;
                    case 1:
                        this.f2455c.m1600T("#F0FDF4");
                        break;
                    case 2:
                        this.f2455c.m1601U("light", "Light");
                        break;
                    case 3:
                        this.f2455c.m1600T("#FAF5FF");
                        break;
                    case 4:
                        this.f2455c.m1601U("dark", "Dark");
                        break;
                    case 5:
                        this.f2455c.m1601U("red", "Red");
                        break;
                    case 6:
                        this.f2455c.m1601U("sunset", "Sunset");
                        break;
                    case Platform.AIX /* 7 */:
                        C0745m c0745m = this.f2455c;
                        C0436g c0436g42 = c0745m.f2456l0;
                        AbstractC1547i.m3502b(c0436g42);
                        c0745m.m1600T(AbstractC2049j.m4303h1(c0436g42.f1607f.getText().toString()).toString());
                        break;
                    case Platform.ANDROID /* 8 */:
                        this.f2455c.m1600T("#000000");
                        break;
                    case Platform.GNU /* 9 */:
                        this.f2455c.m1600T("#1E1B4B");
                        break;
                    default:
                        this.f2455c.m1600T("#042F2E");
                        break;
                }
            }
        });
        C0436g c0436g8 = this.f2456l0;
        AbstractC1547i.m3502b(c0436g8);
        final int i7 = 8;
        c0436g8.f1613l.setOnClickListener(new View.OnClickListener(this) { // from class: T1.l

            /* renamed from: c */
            public final /* synthetic */ C0745m f2455c;

            {
                this.f2455c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i7) {
                    case 0:
                        this.f2455c.m1600T("#451A03");
                        break;
                    case 1:
                        this.f2455c.m1600T("#F0FDF4");
                        break;
                    case 2:
                        this.f2455c.m1601U("light", "Light");
                        break;
                    case 3:
                        this.f2455c.m1600T("#FAF5FF");
                        break;
                    case 4:
                        this.f2455c.m1601U("dark", "Dark");
                        break;
                    case 5:
                        this.f2455c.m1601U("red", "Red");
                        break;
                    case 6:
                        this.f2455c.m1601U("sunset", "Sunset");
                        break;
                    case Platform.AIX /* 7 */:
                        C0745m c0745m = this.f2455c;
                        C0436g c0436g42 = c0745m.f2456l0;
                        AbstractC1547i.m3502b(c0436g42);
                        c0745m.m1600T(AbstractC2049j.m4303h1(c0436g42.f1607f.getText().toString()).toString());
                        break;
                    case Platform.ANDROID /* 8 */:
                        this.f2455c.m1600T("#000000");
                        break;
                    case Platform.GNU /* 9 */:
                        this.f2455c.m1600T("#1E1B4B");
                        break;
                    default:
                        this.f2455c.m1600T("#042F2E");
                        break;
                }
            }
        });
        C0436g c0436g9 = this.f2456l0;
        AbstractC1547i.m3502b(c0436g9);
        final int i8 = 9;
        c0436g9.f1614m.setOnClickListener(new View.OnClickListener(this) { // from class: T1.l

            /* renamed from: c */
            public final /* synthetic */ C0745m f2455c;

            {
                this.f2455c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i8) {
                    case 0:
                        this.f2455c.m1600T("#451A03");
                        break;
                    case 1:
                        this.f2455c.m1600T("#F0FDF4");
                        break;
                    case 2:
                        this.f2455c.m1601U("light", "Light");
                        break;
                    case 3:
                        this.f2455c.m1600T("#FAF5FF");
                        break;
                    case 4:
                        this.f2455c.m1601U("dark", "Dark");
                        break;
                    case 5:
                        this.f2455c.m1601U("red", "Red");
                        break;
                    case 6:
                        this.f2455c.m1601U("sunset", "Sunset");
                        break;
                    case Platform.AIX /* 7 */:
                        C0745m c0745m = this.f2455c;
                        C0436g c0436g42 = c0745m.f2456l0;
                        AbstractC1547i.m3502b(c0436g42);
                        c0745m.m1600T(AbstractC2049j.m4303h1(c0436g42.f1607f.getText().toString()).toString());
                        break;
                    case Platform.ANDROID /* 8 */:
                        this.f2455c.m1600T("#000000");
                        break;
                    case Platform.GNU /* 9 */:
                        this.f2455c.m1600T("#1E1B4B");
                        break;
                    default:
                        this.f2455c.m1600T("#042F2E");
                        break;
                }
            }
        });
        C0436g c0436g10 = this.f2456l0;
        AbstractC1547i.m3502b(c0436g10);
        final int i9 = 10;
        c0436g10.f1615n.setOnClickListener(new View.OnClickListener(this) { // from class: T1.l

            /* renamed from: c */
            public final /* synthetic */ C0745m f2455c;

            {
                this.f2455c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i9) {
                    case 0:
                        this.f2455c.m1600T("#451A03");
                        break;
                    case 1:
                        this.f2455c.m1600T("#F0FDF4");
                        break;
                    case 2:
                        this.f2455c.m1601U("light", "Light");
                        break;
                    case 3:
                        this.f2455c.m1600T("#FAF5FF");
                        break;
                    case 4:
                        this.f2455c.m1601U("dark", "Dark");
                        break;
                    case 5:
                        this.f2455c.m1601U("red", "Red");
                        break;
                    case 6:
                        this.f2455c.m1601U("sunset", "Sunset");
                        break;
                    case Platform.AIX /* 7 */:
                        C0745m c0745m = this.f2455c;
                        C0436g c0436g42 = c0745m.f2456l0;
                        AbstractC1547i.m3502b(c0436g42);
                        c0745m.m1600T(AbstractC2049j.m4303h1(c0436g42.f1607f.getText().toString()).toString());
                        break;
                    case Platform.ANDROID /* 8 */:
                        this.f2455c.m1600T("#000000");
                        break;
                    case Platform.GNU /* 9 */:
                        this.f2455c.m1600T("#1E1B4B");
                        break;
                    default:
                        this.f2455c.m1600T("#042F2E");
                        break;
                }
            }
        });
        C0436g c0436g11 = this.f2456l0;
        AbstractC1547i.m3502b(c0436g11);
        final int i10 = 0;
        c0436g11.f1616o.setOnClickListener(new View.OnClickListener(this) { // from class: T1.l

            /* renamed from: c */
            public final /* synthetic */ C0745m f2455c;

            {
                this.f2455c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i10) {
                    case 0:
                        this.f2455c.m1600T("#451A03");
                        break;
                    case 1:
                        this.f2455c.m1600T("#F0FDF4");
                        break;
                    case 2:
                        this.f2455c.m1601U("light", "Light");
                        break;
                    case 3:
                        this.f2455c.m1600T("#FAF5FF");
                        break;
                    case 4:
                        this.f2455c.m1601U("dark", "Dark");
                        break;
                    case 5:
                        this.f2455c.m1601U("red", "Red");
                        break;
                    case 6:
                        this.f2455c.m1601U("sunset", "Sunset");
                        break;
                    case Platform.AIX /* 7 */:
                        C0745m c0745m = this.f2455c;
                        C0436g c0436g42 = c0745m.f2456l0;
                        AbstractC1547i.m3502b(c0436g42);
                        c0745m.m1600T(AbstractC2049j.m4303h1(c0436g42.f1607f.getText().toString()).toString());
                        break;
                    case Platform.ANDROID /* 8 */:
                        this.f2455c.m1600T("#000000");
                        break;
                    case Platform.GNU /* 9 */:
                        this.f2455c.m1600T("#1E1B4B");
                        break;
                    default:
                        this.f2455c.m1600T("#042F2E");
                        break;
                }
            }
        });
        C0436g c0436g12 = this.f2456l0;
        AbstractC1547i.m3502b(c0436g12);
        final int i11 = 1;
        c0436g12.f1617p.setOnClickListener(new View.OnClickListener(this) { // from class: T1.l

            /* renamed from: c */
            public final /* synthetic */ C0745m f2455c;

            {
                this.f2455c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i11) {
                    case 0:
                        this.f2455c.m1600T("#451A03");
                        break;
                    case 1:
                        this.f2455c.m1600T("#F0FDF4");
                        break;
                    case 2:
                        this.f2455c.m1601U("light", "Light");
                        break;
                    case 3:
                        this.f2455c.m1600T("#FAF5FF");
                        break;
                    case 4:
                        this.f2455c.m1601U("dark", "Dark");
                        break;
                    case 5:
                        this.f2455c.m1601U("red", "Red");
                        break;
                    case 6:
                        this.f2455c.m1601U("sunset", "Sunset");
                        break;
                    case Platform.AIX /* 7 */:
                        C0745m c0745m = this.f2455c;
                        C0436g c0436g42 = c0745m.f2456l0;
                        AbstractC1547i.m3502b(c0436g42);
                        c0745m.m1600T(AbstractC2049j.m4303h1(c0436g42.f1607f.getText().toString()).toString());
                        break;
                    case Platform.ANDROID /* 8 */:
                        this.f2455c.m1600T("#000000");
                        break;
                    case Platform.GNU /* 9 */:
                        this.f2455c.m1600T("#1E1B4B");
                        break;
                    default:
                        this.f2455c.m1600T("#042F2E");
                        break;
                }
            }
        });
        C0436g c0436g13 = this.f2456l0;
        AbstractC1547i.m3502b(c0436g13);
        final int i12 = 3;
        c0436g13.f1618q.setOnClickListener(new View.OnClickListener(this) { // from class: T1.l

            /* renamed from: c */
            public final /* synthetic */ C0745m f2455c;

            {
                this.f2455c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i12) {
                    case 0:
                        this.f2455c.m1600T("#451A03");
                        break;
                    case 1:
                        this.f2455c.m1600T("#F0FDF4");
                        break;
                    case 2:
                        this.f2455c.m1601U("light", "Light");
                        break;
                    case 3:
                        this.f2455c.m1600T("#FAF5FF");
                        break;
                    case 4:
                        this.f2455c.m1601U("dark", "Dark");
                        break;
                    case 5:
                        this.f2455c.m1601U("red", "Red");
                        break;
                    case 6:
                        this.f2455c.m1601U("sunset", "Sunset");
                        break;
                    case Platform.AIX /* 7 */:
                        C0745m c0745m = this.f2455c;
                        C0436g c0436g42 = c0745m.f2456l0;
                        AbstractC1547i.m3502b(c0436g42);
                        c0745m.m1600T(AbstractC2049j.m4303h1(c0436g42.f1607f.getText().toString()).toString());
                        break;
                    case Platform.ANDROID /* 8 */:
                        this.f2455c.m1600T("#000000");
                        break;
                    case Platform.GNU /* 9 */:
                        this.f2455c.m1600T("#1E1B4B");
                        break;
                    default:
                        this.f2455c.m1600T("#042F2E");
                        break;
                }
            }
        });
    }

    /* renamed from: T */
    public final void m1600T(String str) {
        C1337I m3383n;
        List m152q;
        if (!AbstractC2057r.m4312D0(str, "#", false)) {
            str = "#".concat(str);
        }
        try {
            Color.parseColor(str);
            C0911g c0911g = this.f2457m0;
            C0373b c0373b = (C0373b) c0911g.getValue();
            c0373b.getClass();
            AbstractC1547i.m3505e("value", str);
            c0373b.f1314a.edit().putString("key_custom_theme_color", AbstractC2049j.m4303h1(str).toString()).apply();
            ((C0373b) c0911g.getValue()).f1314a.edit().putString("key_app_theme", "custom").apply();
            m1602V("custom");
            Toast.makeText(m3275K(), "Custom theme set to ".concat(str), 0).show();
            AbstractActivityC1430i m3282g = m3282g();
            C0674v c0674v = null;
            MainActivity mainActivity = m3282g instanceof MainActivity ? (MainActivity) m3282g : null;
            if (mainActivity != null && (m3383n = mainActivity.m3383n()) != null && (m152q = m3383n.f4837c.m152q()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : m152q) {
                    if (obj instanceof C0674v) {
                        arrayList.add(obj);
                    }
                }
                c0674v = (C0674v) AbstractC0929i.m1919q0(arrayList);
            }
            if (c0674v != null) {
                c0674v.m1445X("custom", str);
            }
            Dialog dialog = this.f4988g0;
            if (dialog instanceof DialogC0188o) {
                DialogC0188o dialogC0188o = (DialogC0188o) dialog;
                if (dialogC0188o.f677g == null) {
                    dialogC0188o.m433i();
                }
                boolean z2 = dialogC0188o.f677g.f4070I;
            }
            m3266Q(false, false);
            AbstractActivityC1430i m3282g2 = m3282g();
            if (m3282g2 != null) {
                m3282g2.recreate();
            }
        } catch (Exception unused) {
            Toast.makeText(m3275K(), "Invalid HEX color format (e.g. #1E1B4B)", 0).show();
        }
    }

    /* renamed from: U */
    public final void m1601U(String str, String str2) {
        C0674v c0674v;
        C1337I m3383n;
        List m152q;
        ((C0373b) this.f2457m0.getValue()).f1314a.edit().putString("key_app_theme", str).apply();
        m1602V(str);
        Toast.makeText(m3275K(), "Theme set to ".concat(str2), 0).show();
        AbstractActivityC1430i m3282g = m3282g();
        MainActivity mainActivity = m3282g instanceof MainActivity ? (MainActivity) m3282g : null;
        if (mainActivity == null || (m3383n = mainActivity.m3383n()) == null || (m152q = m3383n.f4837c.m152q()) == null) {
            c0674v = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : m152q) {
                if (obj instanceof C0674v) {
                    arrayList.add(obj);
                }
            }
            c0674v = (C0674v) AbstractC0929i.m1919q0(arrayList);
        }
        if (c0674v != null) {
            c0674v.m1445X(str, null);
        }
        Dialog dialog = this.f4988g0;
        if (dialog instanceof DialogC0188o) {
            DialogC0188o dialogC0188o = (DialogC0188o) dialog;
            if (dialogC0188o.f677g == null) {
                dialogC0188o.m433i();
            }
            boolean z2 = dialogC0188o.f677g.f4070I;
        }
        m3266Q(false, false);
        AbstractActivityC1430i m3282g2 = m3282g();
        if (m3282g2 != null) {
            m3282g2.recreate();
        }
    }

    /* renamed from: V */
    public final void m1602V(String str) {
        C0436g c0436g = this.f2456l0;
        AbstractC1547i.m3502b(c0436g);
        c0436g.f1610i.setVisibility(str.equals("light") ? 0 : 8);
        C0436g c0436g2 = this.f2456l0;
        AbstractC1547i.m3502b(c0436g2);
        c0436g2.f1609h.setVisibility(str.equals("dark") ? 0 : 8);
        C0436g c0436g3 = this.f2456l0;
        AbstractC1547i.m3502b(c0436g3);
        c0436g3.f1611j.setVisibility(str.equals("red") ? 0 : 8);
        C0436g c0436g4 = this.f2456l0;
        AbstractC1547i.m3502b(c0436g4);
        c0436g4.f1612k.setVisibility(str.equals("sunset") ? 0 : 8);
        C0436g c0436g5 = this.f2456l0;
        AbstractC1547i.m3502b(c0436g5);
        c0436g5.f1608g.setVisibility(str.equals("custom") ? 0 : 8);
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: w */
    public final View mo1378w(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        AbstractC1547i.m3505e("inflater", layoutInflater);
        View inflate = layoutInflater.inflate(R.layout.bottom_sheet_theme_selection, viewGroup, false);
        int i = R.id.btnApplyCustom;
        MaterialButton materialButton = (MaterialButton) AbstractC2197a.m4578c(inflate, R.id.btnApplyCustom);
        if (materialButton != null) {
            i = R.id.cardThemeCustom;
            if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardThemeCustom)) != null) {
                i = R.id.cardThemeDark;
                LinearLayout linearLayout = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardThemeDark);
                if (linearLayout != null) {
                    i = R.id.cardThemeLight;
                    LinearLayout linearLayout2 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardThemeLight);
                    if (linearLayout2 != null) {
                        i = R.id.cardThemeRed;
                        LinearLayout linearLayout3 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardThemeRed);
                        if (linearLayout3 != null) {
                            i = R.id.cardThemeSunset;
                            LinearLayout linearLayout4 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardThemeSunset);
                            if (linearLayout4 != null) {
                                i = R.id.etCustomHex;
                                EditText editText = (EditText) AbstractC2197a.m4578c(inflate, R.id.etCustomHex);
                                if (editText != null) {
                                    i = R.id.ivCheckCustom;
                                    ImageView imageView = (ImageView) AbstractC2197a.m4578c(inflate, R.id.ivCheckCustom);
                                    if (imageView != null) {
                                        i = R.id.ivCheckDark;
                                        ImageView imageView2 = (ImageView) AbstractC2197a.m4578c(inflate, R.id.ivCheckDark);
                                        if (imageView2 != null) {
                                            i = R.id.ivCheckLight;
                                            ImageView imageView3 = (ImageView) AbstractC2197a.m4578c(inflate, R.id.ivCheckLight);
                                            if (imageView3 != null) {
                                                i = R.id.ivCheckRed;
                                                ImageView imageView4 = (ImageView) AbstractC2197a.m4578c(inflate, R.id.ivCheckRed);
                                                if (imageView4 != null) {
                                                    i = R.id.ivCheckSunset;
                                                    ImageView imageView5 = (ImageView) AbstractC2197a.m4578c(inflate, R.id.ivCheckSunset);
                                                    if (imageView5 != null) {
                                                        i = R.id.swatch1;
                                                        View m4578c = AbstractC2197a.m4578c(inflate, R.id.swatch1);
                                                        if (m4578c != null) {
                                                            i = R.id.swatch2;
                                                            View m4578c2 = AbstractC2197a.m4578c(inflate, R.id.swatch2);
                                                            if (m4578c2 != null) {
                                                                i = R.id.swatch3;
                                                                View m4578c3 = AbstractC2197a.m4578c(inflate, R.id.swatch3);
                                                                if (m4578c3 != null) {
                                                                    i = R.id.swatch4;
                                                                    View m4578c4 = AbstractC2197a.m4578c(inflate, R.id.swatch4);
                                                                    if (m4578c4 != null) {
                                                                        i = R.id.swatch5;
                                                                        View m4578c5 = AbstractC2197a.m4578c(inflate, R.id.swatch5);
                                                                        if (m4578c5 != null) {
                                                                            i = R.id.swatch6;
                                                                            View m4578c6 = AbstractC2197a.m4578c(inflate, R.id.swatch6);
                                                                            if (m4578c6 != null) {
                                                                                i = R.id.tvCustomSubtitle;
                                                                                if (((TextView) AbstractC2197a.m4578c(inflate, R.id.tvCustomSubtitle)) != null) {
                                                                                    i = R.id.viewCustomPreview;
                                                                                    View m4578c7 = AbstractC2197a.m4578c(inflate, R.id.viewCustomPreview);
                                                                                    if (m4578c7 != null) {
                                                                                        LinearLayout linearLayout5 = (LinearLayout) inflate;
                                                                                        this.f2456l0 = new C0436g(linearLayout5, materialButton, linearLayout, linearLayout2, linearLayout3, linearLayout4, editText, imageView, imageView2, imageView3, imageView4, imageView5, m4578c, m4578c2, m4578c3, m4578c4, m4578c5, m4578c6, m4578c7);
                                                                                        AbstractC1547i.m3504d("getRoot(...)", linearLayout5);
                                                                                        return linearLayout5;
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

    @Override // p106d0.DialogInterfaceOnCancelListenerC1362m, p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: x */
    public final void mo1379x() {
        super.mo1379x();
        this.f2456l0 = null;
    }
}
