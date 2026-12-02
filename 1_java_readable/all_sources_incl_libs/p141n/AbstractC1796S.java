package p141n;

import android.os.LocaleList;
import android.widget.TextView;

/* renamed from: n.S */
/* loaded from: classes.dex */
public abstract class AbstractC1796S {
    /* renamed from: a */
    public static LocaleList m4047a(String str) {
        return LocaleList.forLanguageTags(str);
    }

    /* renamed from: b */
    public static void m4048b(TextView textView, LocaleList localeList) {
        textView.setTextLocales(localeList);
    }
}
