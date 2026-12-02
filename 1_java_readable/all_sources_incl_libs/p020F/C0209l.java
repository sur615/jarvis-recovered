package p020F;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* renamed from: F.l */
/* loaded from: classes.dex */
public final class C0209l {

    /* renamed from: a */
    public final ColorStateList f740a;

    /* renamed from: b */
    public final Configuration f741b;

    /* renamed from: c */
    public final int f742c;

    public C0209l(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f740a = colorStateList;
        this.f741b = configuration;
        this.f742c = theme == null ? 0 : theme.hashCode();
    }
}
