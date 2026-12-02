package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.GeminiConstants;
import p026G1.C0247h;
import p116g.AbstractC1399a;
import p138m.C1670o;
import p138m.InterfaceC1681z;
import p138m.MenuC1668m;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC1681z, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: b */
    public C1670o f3278b;

    /* renamed from: c */
    public ImageView f3279c;

    /* renamed from: d */
    public RadioButton f3280d;

    /* renamed from: e */
    public TextView f3281e;

    /* renamed from: f */
    public CheckBox f3282f;

    /* renamed from: g */
    public TextView f3283g;

    /* renamed from: h */
    public ImageView f3284h;

    /* renamed from: i */
    public ImageView f3285i;

    /* renamed from: j */
    public LinearLayout f3286j;

    /* renamed from: k */
    public final Drawable f3287k;

    /* renamed from: l */
    public final int f3288l;

    /* renamed from: m */
    public final Context f3289m;

    /* renamed from: n */
    public boolean f3290n;

    /* renamed from: o */
    public final Drawable f3291o;

    /* renamed from: p */
    public final boolean f3292p;

    /* renamed from: q */
    public LayoutInflater f3293q;

    /* renamed from: r */
    public boolean f3294r;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0247h m589t = C0247h.m589t(getContext(), attributeSet, AbstractC1399a.f5120r, R.attr.listMenuViewStyle);
        this.f3287k = m589t.m601l(5);
        TypedArray typedArray = (TypedArray) m589t.f886c;
        this.f3288l = typedArray.getResourceId(1, -1);
        this.f3290n = typedArray.getBoolean(7, false);
        this.f3289m = context;
        this.f3291o = m589t.m601l(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f3292p = obtainStyledAttributes.hasValue(0);
        m589t.m610w();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f3293q == null) {
            this.f3293q = LayoutInflater.from(getContext());
        }
        return this.f3293q;
    }

    private void setSubMenuArrowVisible(boolean z2) {
        ImageView imageView = this.f3284h;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f3285i;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f3285i.getLayoutParams();
        rect.top = this.f3285i.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        if (r0 == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0125  */
    @Override // p138m.InterfaceC1681z
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo2093b(C1670o c1670o) {
        boolean z2;
        String sb;
        boolean z3;
        this.f3278b = c1670o;
        int i = 0;
        setVisibility(c1670o.isVisible() ? 0 : 8);
        setTitle(c1670o.f6076e);
        setCheckable(c1670o.isCheckable());
        if (c1670o.f6085n.mo3740o()) {
            if ((c1670o.f6085n.mo3739n() ? c1670o.f6081j : c1670o.f6079h) != 0) {
                z2 = true;
                c1670o.f6085n.mo3739n();
                if (z2) {
                    C1670o c1670o2 = this.f3278b;
                    if (c1670o2.f6085n.mo3740o()) {
                        if ((c1670o2.f6085n.mo3739n() ? c1670o2.f6081j : c1670o2.f6079h) != 0) {
                            z3 = true;
                        }
                    }
                    z3 = false;
                }
                i = 8;
                if (i == 0) {
                    TextView textView = this.f3283g;
                    C1670o c1670o3 = this.f3278b;
                    char c3 = c1670o3.f6085n.mo3739n() ? c1670o3.f6081j : c1670o3.f6079h;
                    if (c3 == 0) {
                        sb = GeminiConstants.RELEASE_API_KEY;
                    } else {
                        MenuC1668m menuC1668m = c1670o3.f6085n;
                        Resources resources = menuC1668m.f6042a.getResources();
                        StringBuilder sb2 = new StringBuilder();
                        if (ViewConfiguration.get(menuC1668m.f6042a).hasPermanentMenuKey()) {
                            sb2.append(resources.getString(R.string.abc_prepend_shortcut_label));
                        }
                        int i3 = menuC1668m.mo3739n() ? c1670o3.f6082k : c1670o3.f6080i;
                        C1670o.m3768c(i3, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label), sb2);
                        C1670o.m3768c(i3, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb2);
                        C1670o.m3768c(i3, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb2);
                        C1670o.m3768c(i3, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb2);
                        C1670o.m3768c(i3, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb2);
                        C1670o.m3768c(i3, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb2);
                        if (c3 == '\b') {
                            sb2.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                        } else if (c3 == '\n') {
                            sb2.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                        } else if (c3 != ' ') {
                            sb2.append(c3);
                        } else {
                            sb2.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                        }
                        sb = sb2.toString();
                    }
                    textView.setText(sb);
                }
                if (this.f3283g.getVisibility() != i) {
                    this.f3283g.setVisibility(i);
                }
                setIcon(c1670o.getIcon());
                setEnabled(c1670o.isEnabled());
                setSubMenuArrowVisible(c1670o.hasSubMenu());
                setContentDescription(c1670o.f6088q);
            }
        }
        z2 = false;
        c1670o.f6085n.mo3739n();
        if (z2) {
        }
        i = 8;
        if (i == 0) {
        }
        if (this.f3283g.getVisibility() != i) {
        }
        setIcon(c1670o.getIcon());
        setEnabled(c1670o.isEnabled());
        setSubMenuArrowVisible(c1670o.hasSubMenu());
        setContentDescription(c1670o.f6088q);
    }

    @Override // p138m.InterfaceC1681z
    public C1670o getItemData() {
        return this.f3278b;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f3287k);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f3281e = textView;
        int i = this.f3288l;
        if (i != -1) {
            textView.setTextAppearance(this.f3289m, i);
        }
        this.f3283g = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f3284h = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f3291o);
        }
        this.f3285i = (ImageView) findViewById(R.id.group_divider);
        this.f3286j = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i3) {
        if (this.f3279c != null && this.f3290n) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f3279c.getLayoutParams();
            int i4 = layoutParams.height;
            if (i4 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i4;
            }
        }
        super.onMeasure(i, i3);
    }

    public void setCheckable(boolean z2) {
        CompoundButton compoundButton;
        View view;
        if (!z2 && this.f3280d == null && this.f3282f == null) {
            return;
        }
        if ((this.f3278b.f6095x & 4) != 0) {
            if (this.f3280d == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f3280d = radioButton;
                LinearLayout linearLayout = this.f3286j;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f3280d;
            view = this.f3282f;
        } else {
            if (this.f3282f == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f3282f = checkBox;
                LinearLayout linearLayout2 = this.f3286j;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f3282f;
            view = this.f3280d;
        }
        if (z2) {
            compoundButton.setChecked(this.f3278b.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f3282f;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f3280d;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z2) {
        CompoundButton compoundButton;
        if ((this.f3278b.f6095x & 4) != 0) {
            if (this.f3280d == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f3280d = radioButton;
                LinearLayout linearLayout = this.f3286j;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f3280d;
        } else {
            if (this.f3282f == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f3282f = checkBox;
                LinearLayout linearLayout2 = this.f3286j;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f3282f;
        }
        compoundButton.setChecked(z2);
    }

    public void setForceShowIcon(boolean z2) {
        this.f3294r = z2;
        this.f3290n = z2;
    }

    public void setGroupDividerEnabled(boolean z2) {
        ImageView imageView = this.f3285i;
        if (imageView != null) {
            imageView.setVisibility((this.f3292p || !z2) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f3278b.f6085n.getClass();
        boolean z2 = this.f3294r;
        if (z2 || this.f3290n) {
            ImageView imageView = this.f3279c;
            if (imageView == null && drawable == null && !this.f3290n) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f3279c = imageView2;
                LinearLayout linearLayout = this.f3286j;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f3290n) {
                this.f3279c.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f3279c;
            if (!z2) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f3279c.getVisibility() != 0) {
                this.f3279c.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f3281e.getVisibility() != 8) {
                this.f3281e.setVisibility(8);
            }
        } else {
            this.f3281e.setText(charSequence);
            if (this.f3281e.getVisibility() != 0) {
                this.f3281e.setVisibility(0);
            }
        }
    }
}
