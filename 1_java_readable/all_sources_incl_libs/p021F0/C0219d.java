package p021F0;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.Comparator;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p082W1.C0854f;
import p092a.AbstractC0979a;

/* renamed from: F0.d */
/* loaded from: classes.dex */
public final class C0219d implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ int f786a;

    /* renamed from: b */
    public final /* synthetic */ Object f787b;

    public /* synthetic */ C0219d(int i, Object obj) {
        this.f786a = i;
        this.f787b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f786a) {
            case 0:
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                int compareTo = Boolean.valueOf(materialButton.f4132p).compareTo(Boolean.valueOf(materialButton2.f4132p));
                if (compareTo != 0) {
                    return compareTo;
                }
                int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                if (compareTo2 != 0) {
                    return compareTo2;
                }
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.f787b;
                return Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton2)));
            case 1:
                C0854f c0854f = (C0854f) obj;
                String str = c0854f.f2776b;
                Locale locale = Locale.ROOT;
                String m242o = AbstractC0087a.m242o("[^a-zA-Z0-9]", "compile(...)", AbstractC0087a.m244q(locale, "ROOT", str, locale, "toLowerCase(...)"), GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
                String lowerCase = c0854f.f2777c.toLowerCase(locale);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
                Pattern compile = Pattern.compile("[^a-zA-Z0-9]");
                AbstractC1547i.m3504d("compile(...)", compile);
                String replaceAll = compile.matcher(lowerCase).replaceAll(GeminiConstants.RELEASE_API_KEY);
                AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
                String str2 = (String) this.f787b;
                int valueOf = (m242o.equals(str2) || replaceAll.equals(str2)) ? 0 : Integer.valueOf(c0854f.m1775f().length());
                C0854f c0854f2 = (C0854f) obj2;
                String lowerCase2 = c0854f2.f2776b.toLowerCase(locale);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
                Pattern compile2 = Pattern.compile("[^a-zA-Z0-9]");
                AbstractC1547i.m3504d("compile(...)", compile2);
                String replaceAll2 = compile2.matcher(lowerCase2).replaceAll(GeminiConstants.RELEASE_API_KEY);
                AbstractC1547i.m3504d("replaceAll(...)", replaceAll2);
                String lowerCase3 = c0854f2.f2777c.toLowerCase(locale);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase3);
                Pattern compile3 = Pattern.compile("[^a-zA-Z0-9]");
                AbstractC1547i.m3504d("compile(...)", compile3);
                String replaceAll3 = compile3.matcher(lowerCase3).replaceAll(GeminiConstants.RELEASE_API_KEY);
                AbstractC1547i.m3504d("replaceAll(...)", replaceAll3);
                return AbstractC0979a.m2051n(valueOf, (replaceAll2.equals(str2) || replaceAll3.equals(str2)) ? 0 : Integer.valueOf(c0854f2.m1775f().length()));
            default:
                int compare = ((C0219d) this.f787b).compare(obj, obj2);
                if (compare != 0) {
                    return compare;
                }
                C0854f c0854f3 = (C0854f) obj;
                C0854f c0854f4 = (C0854f) obj2;
                return AbstractC0979a.m2051n(Long.valueOf(c0854f3.f2780f.width() * c0854f3.f2780f.height()), Long.valueOf(c0854f4.f2780f.width() * c0854f4.f2780f.height()));
        }
    }
}
