package com.jarvis.assistant.p104ui.memory;

import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.lifecycle.AbstractC1023Y;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.jarvis.assistant.p104ui.memory.MemoryActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p016E.AbstractC0172b;
import p026G1.C0241b;
import p034I1.C0341j;
import p042L0.C0429b;
import p043L1.C0433d;
import p065R1.C0712c;
import p065R1.C0716g;
import p065R1.C0717h;
import p065R1.C0722m;
import p070S2.AbstractC0730a;
import p085X1.C0908d;
import p085X1.C0911g;
import p088Y1.AbstractC0930j;
import p088Y1.C0938r;
import p120h.AbstractActivityC1430i;
import p120h.C1423b;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p167t2.AbstractC2168v;
import p170u1.AbstractC2197a;

/* loaded from: classes.dex */
public final class MemoryActivity extends AbstractActivityC1430i {

    /* renamed from: H */
    public static final /* synthetic */ int f4738H = 0;

    /* renamed from: B */
    public C0433d f4739B;

    /* renamed from: D */
    public C0722m f4741D;

    /* renamed from: C */
    public final C0911g f4740C = new C0911g(new C0241b(7));

    /* renamed from: E */
    public List f4742E = C0938r.f3124b;

    /* renamed from: F */
    public String f4743F = "All";

    /* renamed from: G */
    public String f4744G = GeminiConstants.RELEASE_API_KEY;

    @Override // p120h.AbstractActivityC1430i, p096b.AbstractActivityC1120o, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AbstractC0730a.m1577d(this);
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_memory, (ViewGroup) null, false);
        int i = R.id.btnAddMemory;
        Button button = (Button) AbstractC2197a.m4578c(inflate, R.id.btnAddMemory);
        if (button != null) {
            i = R.id.btnBack;
            ImageButton imageButton = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnBack);
            if (imageButton != null) {
                i = R.id.chipCategoryAll;
                TextView textView = (TextView) AbstractC2197a.m4578c(inflate, R.id.chipCategoryAll);
                if (textView != null) {
                    i = R.id.chipCategoryContacts;
                    TextView textView2 = (TextView) AbstractC2197a.m4578c(inflate, R.id.chipCategoryContacts);
                    if (textView2 != null) {
                        i = R.id.chipCategoryNotes;
                        TextView textView3 = (TextView) AbstractC2197a.m4578c(inflate, R.id.chipCategoryNotes);
                        if (textView3 != null) {
                            i = R.id.chipCategoryPersonal;
                            TextView textView4 = (TextView) AbstractC2197a.m4578c(inflate, R.id.chipCategoryPersonal);
                            if (textView4 != null) {
                                i = R.id.chipCategoryPreferences;
                                TextView textView5 = (TextView) AbstractC2197a.m4578c(inflate, R.id.chipCategoryPreferences);
                                if (textView5 != null) {
                                    i = R.id.chipCategoryRoutines;
                                    TextView textView6 = (TextView) AbstractC2197a.m4578c(inflate, R.id.chipCategoryRoutines);
                                    if (textView6 != null) {
                                        i = R.id.etSearch;
                                        TextInputEditText textInputEditText = (TextInputEditText) AbstractC2197a.m4578c(inflate, R.id.etSearch);
                                        if (textInputEditText != null) {
                                            i = R.id.layoutCategories;
                                            if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.layoutCategories)) != null) {
                                                i = R.id.rvMemories;
                                                RecyclerView recyclerView = (RecyclerView) AbstractC2197a.m4578c(inflate, R.id.rvMemories);
                                                if (recyclerView != null) {
                                                    i = R.id.tilSearch;
                                                    if (((TextInputLayout) AbstractC2197a.m4578c(inflate, R.id.tilSearch)) != null) {
                                                        i = R.id.tvMemoryCount;
                                                        TextView textView7 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvMemoryCount);
                                                        if (textView7 != null) {
                                                            i = R.id.tvNoMemories;
                                                            TextView textView8 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvNoMemories);
                                                            if (textView8 != null) {
                                                                LinearLayout linearLayout = (LinearLayout) inflate;
                                                                this.f4739B = new C0433d(linearLayout, button, imageButton, textView, textView2, textView3, textView4, textView5, textView6, textInputEditText, recyclerView, textView7, textView8);
                                                                setContentView(linearLayout);
                                                                C0433d c0433d = this.f4739B;
                                                                if (c0433d == null) {
                                                                    AbstractC1547i.m3508h("binding");
                                                                    throw null;
                                                                }
                                                                LinearLayout linearLayout2 = c0433d.f1555a;
                                                                AbstractC1547i.m3504d("getRoot(...)", linearLayout2);
                                                                AbstractC0730a.m1576c(linearLayout2);
                                                                C0433d c0433d2 = this.f4739B;
                                                                if (c0433d2 == null) {
                                                                    AbstractC1547i.m3508h("binding");
                                                                    throw null;
                                                                }
                                                                final int i3 = 0;
                                                                c0433d2.f1557c.setOnClickListener(new View.OnClickListener(this) { // from class: R1.a

                                                                    /* renamed from: c */
                                                                    public final /* synthetic */ MemoryActivity f2371c;

                                                                    {
                                                                        this.f2371c = this;
                                                                    }

                                                                    @Override // android.view.View.OnClickListener
                                                                    public final void onClick(View view) {
                                                                        MemoryActivity memoryActivity = this.f2371c;
                                                                        switch (i3) {
                                                                            case 0:
                                                                                int i4 = MemoryActivity.f4738H;
                                                                                memoryActivity.finish();
                                                                                break;
                                                                            default:
                                                                                int i5 = MemoryActivity.f4738H;
                                                                                memoryActivity.getClass();
                                                                                LinearLayout linearLayout3 = new LinearLayout(memoryActivity);
                                                                                linearLayout3.setOrientation(1);
                                                                                linearLayout3.setPadding(48, 24, 48, 16);
                                                                                Spinner spinner = new Spinner(memoryActivity);
                                                                                spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(memoryActivity, android.R.layout.simple_spinner_dropdown_item, C0341j.f1177g));
                                                                                spinner.setBackgroundResource(R.drawable.bg_input_field);
                                                                                spinner.setPadding(16, 16, 16, 16);
                                                                                TypedValue typedValue = new TypedValue();
                                                                                memoryActivity.getTheme().resolveAttribute(R.attr.themeTextPrimary, typedValue, true);
                                                                                int i6 = typedValue.data;
                                                                                if (i6 == 0) {
                                                                                    i6 = AbstractC0172b.m393a(memoryActivity, R.color.text_primary);
                                                                                }
                                                                                TypedValue typedValue2 = new TypedValue();
                                                                                memoryActivity.getTheme().resolveAttribute(R.attr.themeTextMuted, typedValue2, true);
                                                                                int i7 = typedValue2.data;
                                                                                if (i7 == 0) {
                                                                                    i7 = AbstractC0172b.m393a(memoryActivity, R.color.text_muted);
                                                                                }
                                                                                EditText editText = new EditText(memoryActivity);
                                                                                editText.setHint("e.g., My favorite song is Believer");
                                                                                editText.setTextColor(i6);
                                                                                editText.setHintTextColor(i7);
                                                                                editText.setBackgroundResource(R.drawable.bg_input_field);
                                                                                editText.setPadding(24, 24, 24, 24);
                                                                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                                                                                layoutParams.topMargin = 24;
                                                                                editText.setLayoutParams(layoutParams);
                                                                                linearLayout3.addView(spinner);
                                                                                linearLayout3.addView(editText);
                                                                                C0429b c0429b = new C0429b(memoryActivity);
                                                                                C1423b c1423b = (C1423b) c0429b.f654c;
                                                                                c1423b.f5273d = "Add New Memory";
                                                                                c1423b.f5286q = linearLayout3;
                                                                                c0429b.m1023e("SAVE", new DialogInterfaceOnClickListenerC0713d(editText, spinner, memoryActivity));
                                                                                c1423b.f5278i = "CANCEL";
                                                                                c0429b.m423d();
                                                                                break;
                                                                        }
                                                                    }
                                                                });
                                                                C0433d c0433d3 = this.f4739B;
                                                                if (c0433d3 == null) {
                                                                    AbstractC1547i.m3508h("binding");
                                                                    throw null;
                                                                }
                                                                final int i4 = 1;
                                                                c0433d3.f1556b.setOnClickListener(new View.OnClickListener(this) { // from class: R1.a

                                                                    /* renamed from: c */
                                                                    public final /* synthetic */ MemoryActivity f2371c;

                                                                    {
                                                                        this.f2371c = this;
                                                                    }

                                                                    @Override // android.view.View.OnClickListener
                                                                    public final void onClick(View view) {
                                                                        MemoryActivity memoryActivity = this.f2371c;
                                                                        switch (i4) {
                                                                            case 0:
                                                                                int i42 = MemoryActivity.f4738H;
                                                                                memoryActivity.finish();
                                                                                break;
                                                                            default:
                                                                                int i5 = MemoryActivity.f4738H;
                                                                                memoryActivity.getClass();
                                                                                LinearLayout linearLayout3 = new LinearLayout(memoryActivity);
                                                                                linearLayout3.setOrientation(1);
                                                                                linearLayout3.setPadding(48, 24, 48, 16);
                                                                                Spinner spinner = new Spinner(memoryActivity);
                                                                                spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(memoryActivity, android.R.layout.simple_spinner_dropdown_item, C0341j.f1177g));
                                                                                spinner.setBackgroundResource(R.drawable.bg_input_field);
                                                                                spinner.setPadding(16, 16, 16, 16);
                                                                                TypedValue typedValue = new TypedValue();
                                                                                memoryActivity.getTheme().resolveAttribute(R.attr.themeTextPrimary, typedValue, true);
                                                                                int i6 = typedValue.data;
                                                                                if (i6 == 0) {
                                                                                    i6 = AbstractC0172b.m393a(memoryActivity, R.color.text_primary);
                                                                                }
                                                                                TypedValue typedValue2 = new TypedValue();
                                                                                memoryActivity.getTheme().resolveAttribute(R.attr.themeTextMuted, typedValue2, true);
                                                                                int i7 = typedValue2.data;
                                                                                if (i7 == 0) {
                                                                                    i7 = AbstractC0172b.m393a(memoryActivity, R.color.text_muted);
                                                                                }
                                                                                EditText editText = new EditText(memoryActivity);
                                                                                editText.setHint("e.g., My favorite song is Believer");
                                                                                editText.setTextColor(i6);
                                                                                editText.setHintTextColor(i7);
                                                                                editText.setBackgroundResource(R.drawable.bg_input_field);
                                                                                editText.setPadding(24, 24, 24, 24);
                                                                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                                                                                layoutParams.topMargin = 24;
                                                                                editText.setLayoutParams(layoutParams);
                                                                                linearLayout3.addView(spinner);
                                                                                linearLayout3.addView(editText);
                                                                                C0429b c0429b = new C0429b(memoryActivity);
                                                                                C1423b c1423b = (C1423b) c0429b.f654c;
                                                                                c1423b.f5273d = "Add New Memory";
                                                                                c1423b.f5286q = linearLayout3;
                                                                                c0429b.m1023e("SAVE", new DialogInterfaceOnClickListenerC0713d(editText, spinner, memoryActivity));
                                                                                c1423b.f5278i = "CANCEL";
                                                                                c0429b.m423d();
                                                                                break;
                                                                        }
                                                                    }
                                                                });
                                                                this.f4741D = new C0722m(new C0712c(this, 0), new C0712c(this, 1));
                                                                C0433d c0433d4 = this.f4739B;
                                                                if (c0433d4 == null) {
                                                                    AbstractC1547i.m3508h("binding");
                                                                    throw null;
                                                                }
                                                                c0433d4.f1565k.setLayoutManager(new LinearLayoutManager(1));
                                                                C0433d c0433d5 = this.f4739B;
                                                                if (c0433d5 == null) {
                                                                    AbstractC1547i.m3508h("binding");
                                                                    throw null;
                                                                }
                                                                C0722m c0722m = this.f4741D;
                                                                if (c0722m == null) {
                                                                    AbstractC1547i.m3508h("adapter");
                                                                    throw null;
                                                                }
                                                                c0433d5.f1565k.setAdapter(c0722m);
                                                                C0433d c0433d6 = this.f4739B;
                                                                if (c0433d6 == null) {
                                                                    AbstractC1547i.m3508h("binding");
                                                                    throw null;
                                                                }
                                                                final List<C0908d> m1931g0 = AbstractC0930j.m1931g0(new C0908d(c0433d6.f1558d, "All"), new C0908d(c0433d6.f1561g, "Personal"), new C0908d(c0433d6.f1562h, "Preferences"), new C0908d(c0433d6.f1559e, "Contacts"), new C0908d(c0433d6.f1563i, "Routines"), new C0908d(c0433d6.f1560f, "Notes"));
                                                                for (C0908d c0908d : m1931g0) {
                                                                    Object obj = c0908d.f3059b;
                                                                    AbstractC1547i.m3504d("component1(...)", obj);
                                                                    final TextView textView9 = (TextView) obj;
                                                                    final String str = (String) c0908d.f3060c;
                                                                    textView9.setOnClickListener(new View.OnClickListener() { // from class: R1.b
                                                                        @Override // android.view.View.OnClickListener
                                                                        public final void onClick(View view) {
                                                                            MemoryActivity memoryActivity = MemoryActivity.this;
                                                                            memoryActivity.f4743F = str;
                                                                            TypedValue typedValue = new TypedValue();
                                                                            memoryActivity.getTheme().resolveAttribute(R.attr.themeAccent, typedValue, true);
                                                                            int i5 = typedValue.data;
                                                                            if (i5 == 0) {
                                                                                i5 = AbstractC0172b.m393a(memoryActivity, R.color.primary_cyan);
                                                                            }
                                                                            TypedValue typedValue2 = new TypedValue();
                                                                            memoryActivity.getTheme().resolveAttribute(R.attr.themeTextSecondary, typedValue2, true);
                                                                            int i6 = typedValue2.data;
                                                                            if (i6 == 0) {
                                                                                i6 = AbstractC0172b.m393a(memoryActivity, R.color.text_secondary);
                                                                            }
                                                                            Iterator it = m1931g0.iterator();
                                                                            while (it.hasNext()) {
                                                                                Object obj2 = ((C0908d) it.next()).f3059b;
                                                                                AbstractC1547i.m3504d("component1(...)", obj2);
                                                                                TextView textView10 = (TextView) obj2;
                                                                                if (textView10.equals(textView9)) {
                                                                                    textView10.setBackgroundResource(R.drawable.bg_chip_selected);
                                                                                    textView10.setTextColor(i5);
                                                                                } else {
                                                                                    textView10.setBackgroundResource(R.drawable.bg_chip_unselected);
                                                                                    textView10.setTextColor(i6);
                                                                                }
                                                                            }
                                                                            memoryActivity.m3133v();
                                                                        }
                                                                    });
                                                                }
                                                                C0433d c0433d7 = this.f4739B;
                                                                if (c0433d7 == null) {
                                                                    AbstractC1547i.m3508h("binding");
                                                                    throw null;
                                                                }
                                                                c0433d7.f1564j.addTextChangedListener(new C0717h(this, 0));
                                                                AbstractC2168v.m4514q(AbstractC1023Y.m2215e(this), null, null, new C0716g(this, null), 3);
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
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        if (p163s2.AbstractC2049j.m4276G0(r4.f1179b, r9.f4744G, true) != false) goto L14;
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3133v() {
        List list = this.f4742E;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean z2 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C0341j c0341j = (C0341j) next;
            boolean z3 = AbstractC1547i.m3501a(this.f4743F, "All") || AbstractC2057r.m4316z0(c0341j.f1179b, this.f4743F);
            if (!AbstractC2049j.m4286Q0(this.f4744G) && !AbstractC2049j.m4276G0(c0341j.f1182e, this.f4744G, true)) {
                if (!AbstractC2049j.m4276G0(c0341j.f1180c, this.f4744G, true)) {
                }
            }
            z2 = true;
            if (z3 && z2) {
                arrayList.add(next);
            }
        }
        C0433d c0433d = this.f4739B;
        if (c0433d == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        c0433d.f1566l.setText(AbstractC0087a.m238k(arrayList.size(), "SAVED MEMORIES (", ")"));
        C0722m c0722m = this.f4741D;
        if (c0722m == null) {
            AbstractC1547i.m3508h("adapter");
            throw null;
        }
        c0722m.f5654d.m3651b(arrayList, null);
        if (arrayList.isEmpty()) {
            C0433d c0433d2 = this.f4739B;
            if (c0433d2 != null) {
                c0433d2.f1567m.setVisibility(0);
                return;
            } else {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
        }
        C0433d c0433d3 = this.f4739B;
        if (c0433d3 != null) {
            c0433d3.f1567m.setVisibility(8);
        } else {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
    }
}
