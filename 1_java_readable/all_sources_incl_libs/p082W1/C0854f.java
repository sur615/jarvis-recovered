package p082W1;

import android.graphics.Rect;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p088Y1.AbstractC0928h;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;

/* renamed from: W1.f */
/* loaded from: classes.dex */
public final class C0854f {

    /* renamed from: l */
    public static final Set f2774l = AbstractC0928h.m1908d0(new String[]{"framelayout", "linearlayout", "relativelayout", "viewgroup", "view", "viewpager", "recyclerview", "scrollview", "nestedscrollview", "cardview", "coordinatorlayout", "constraintlayout"});

    /* renamed from: a */
    public final int f2775a;

    /* renamed from: b */
    public final String f2776b;

    /* renamed from: c */
    public final String f2777c;

    /* renamed from: d */
    public final String f2778d;

    /* renamed from: e */
    public final String f2779e;

    /* renamed from: f */
    public final Rect f2780f;

    /* renamed from: g */
    public final boolean f2781g;

    /* renamed from: h */
    public final boolean f2782h;

    /* renamed from: i */
    public final boolean f2783i;

    /* renamed from: j */
    public final boolean f2784j;

    /* renamed from: k */
    public final boolean f2785k;

    public C0854f(int i, String str, String str2, String str3, String str4, Rect rect, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.f2775a = i;
        this.f2776b = str;
        this.f2777c = str2;
        this.f2778d = str3;
        this.f2779e = str4;
        this.f2780f = rect;
        this.f2781g = z2;
        this.f2782h = z3;
        this.f2783i = z4;
        this.f2784j = z5;
        this.f2785k = z6;
    }

    /* renamed from: a */
    public final Rect m1770a() {
        return this.f2780f;
    }

    /* renamed from: b */
    public final String m1771b() {
        return this.f2778d;
    }

    /* renamed from: c */
    public final String m1772c() {
        return this.f2777c;
    }

    /* renamed from: d */
    public final boolean m1773d() {
        return (AbstractC2049j.m4286Q0(this.f2776b) && AbstractC2049j.m4286Q0(this.f2777c)) ? false : true;
    }

    /* renamed from: e */
    public final int m1774e() {
        return this.f2775a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0854f)) {
            return false;
        }
        C0854f c0854f = (C0854f) obj;
        return this.f2775a == c0854f.f2775a && AbstractC1547i.m3501a(this.f2776b, c0854f.f2776b) && AbstractC1547i.m3501a(this.f2777c, c0854f.f2777c) && AbstractC1547i.m3501a(this.f2778d, c0854f.f2778d) && AbstractC1547i.m3501a(this.f2779e, c0854f.f2779e) && AbstractC1547i.m3501a(this.f2780f, c0854f.f2780f) && this.f2781g == c0854f.f2781g && this.f2782h == c0854f.f2782h && this.f2783i == c0854f.f2783i && this.f2784j == c0854f.f2784j && this.f2785k == c0854f.f2785k;
    }

    /* renamed from: f */
    public final String m1775f() {
        String str = this.f2776b;
        if (!AbstractC2049j.m4286Q0(str)) {
            return str;
        }
        String str2 = this.f2777c;
        if (!AbstractC2049j.m4286Q0(str2)) {
            return str2;
        }
        String str3 = this.f2779e;
        return !AbstractC2049j.m4286Q0(str3) ? AbstractC2049j.m4301f1(str3, "/") : AbstractC2049j.m4301f1(this.f2778d, ".");
    }

    /* renamed from: g */
    public final String m1776g() {
        return this.f2776b;
    }

    /* renamed from: h */
    public final String m1777h() {
        return this.f2779e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2785k) + ((Boolean.hashCode(this.f2784j) + ((Boolean.hashCode(this.f2783i) + ((Boolean.hashCode(this.f2782h) + ((Boolean.hashCode(this.f2781g) + ((this.f2780f.hashCode() + AbstractC0087a.m234g(this.f2779e, AbstractC0087a.m234g(this.f2778d, AbstractC0087a.m234g(this.f2777c, AbstractC0087a.m234g(this.f2776b, Integer.hashCode(this.f2775a) * 31, 31), 31), 31), 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    /* renamed from: i */
    public final boolean m1778i() {
        return this.f2781g;
    }

    /* renamed from: j */
    public final boolean m1779j() {
        return this.f2784j;
    }

    /* renamed from: k */
    public final boolean m1780k() {
        String m4301f1 = AbstractC2049j.m4301f1(this.f2778d, ".");
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", m4301f1, locale, "toLowerCase(...)");
        String lowerCase = AbstractC2049j.m4301f1(this.f2779e, "/").toLowerCase(locale);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        String lowerCase2 = m1775f().toLowerCase(locale);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
        boolean z2 = AbstractC2049j.m4276G0(m244q, "image", false) || AbstractC2049j.m4276G0(m244q, "photo", false) || AbstractC2049j.m4276G0(m244q, "thumb", false) || AbstractC2049j.m4276G0(m244q, "picture", false);
        boolean z3 = AbstractC2049j.m4276G0(lowerCase, "thumb", false) || AbstractC2049j.m4276G0(lowerCase, "image", false) || AbstractC2049j.m4276G0(lowerCase, "photo", false) || AbstractC2049j.m4276G0(lowerCase, "pic", false) || AbstractC2049j.m4276G0(lowerCase, "icon_thumbnail", false);
        boolean z4 = AbstractC2057r.m4315y0(lowerCase2, ".jpg") || AbstractC2057r.m4315y0(lowerCase2, ".jpeg") || AbstractC2057r.m4315y0(lowerCase2, ".png") || AbstractC2057r.m4315y0(lowerCase2, ".webp") || AbstractC2057r.m4312D0(lowerCase2, "img_", false) || AbstractC2057r.m4312D0(lowerCase2, "pxl_", false) || AbstractC2057r.m4312D0(lowerCase2, "photo", false) || lowerCase2.equals("image") || lowerCase2.equals("photo");
        if (!z2 && !z3 && !z4) {
            return false;
        }
        Rect rect = this.f2780f;
        return rect.width() >= 60 && rect.height() >= 60;
    }

    /* renamed from: l */
    public final boolean m1781l() {
        if (this.f2782h) {
            return true;
        }
        String str = this.f2778d;
        return AbstractC2049j.m4276G0(str, "Switch", true) || AbstractC2049j.m4276G0(str, "CheckBox", true) || AbstractC2049j.m4276G0(str, "ToggleButton", true);
    }

    public final String toString() {
        return "UiElementInfo(id=" + this.f2775a + ", text=" + this.f2776b + ", contentDescription=" + this.f2777c + ", className=" + this.f2778d + ", viewId=" + this.f2779e + ", bounds=" + this.f2780f + ", isClickable=" + this.f2781g + ", isCheckable=" + this.f2782h + ", isChecked=" + this.f2783i + ", isEditable=" + this.f2784j + ", isScrollable=" + this.f2785k + ")";
    }
}
