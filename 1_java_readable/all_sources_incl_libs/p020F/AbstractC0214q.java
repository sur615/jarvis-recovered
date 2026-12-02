package p020F;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import p024G.AbstractC0232g;
import p161s.C2016f;

/* renamed from: F.q */
/* loaded from: classes.dex */
public abstract class AbstractC0214q {

    /* renamed from: a */
    public static final ThreadLocal f751a = new ThreadLocal();

    /* renamed from: b */
    public static final WeakHashMap f752b = new WeakHashMap(0);

    /* renamed from: c */
    public static final Object f753c = new Object();

    /* renamed from: a */
    public static Typeface m522a(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return m523b(context, i, new TypedValue(), 0, null, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00dd A[ADDED_TO_REGION] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface m523b(Context context, int i, TypedValue typedValue, int i3, AbstractC0199b abstractC0199b, boolean z2, boolean z3) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String charSequence2 = charSequence.toString();
        Typeface typeface = null;
        if (charSequence2.startsWith("res/")) {
            int i4 = typedValue.assetCookie;
            C2016f c2016f = AbstractC0232g.f829b;
            Typeface typeface2 = (Typeface) c2016f.m4247a(AbstractC0232g.m555b(resources, i, charSequence2, i4, i3));
            if (typeface2 != null) {
                if (abstractC0199b != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0211n(abstractC0199b, 0, typeface2));
                }
            } else if (!z3) {
                try {
                    if (charSequence2.toLowerCase().endsWith(".xml")) {
                        InterfaceC0203f m501i = AbstractC0199b.m501i(resources.getXml(i), resources);
                        if (m501i == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (abstractC0199b != null) {
                                abstractC0199b.m505a(-3);
                            }
                        } else {
                            typeface = AbstractC0232g.m554a(context, m501i, resources, i, charSequence2, typedValue.assetCookie, i3, abstractC0199b, z2);
                        }
                    } else {
                        int i5 = typedValue.assetCookie;
                        typeface2 = AbstractC0232g.f828a.mo568m(context, resources, i, charSequence2, i3);
                        if (typeface2 != null) {
                            c2016f.m4248b(AbstractC0232g.m555b(resources, i, charSequence2, i5, i3), typeface2);
                        }
                        if (abstractC0199b != null) {
                            if (typeface2 != null) {
                                new Handler(Looper.getMainLooper()).post(new RunnableC0211n(abstractC0199b, 0, typeface2));
                            } else {
                                abstractC0199b.m505a(-3);
                            }
                        }
                    }
                } catch (IOException e) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), e);
                    if (abstractC0199b != null) {
                        abstractC0199b.m505a(-3);
                    }
                    if (typeface == null) {
                    }
                    return typeface;
                } catch (XmlPullParserException e3) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), e3);
                    if (abstractC0199b != null) {
                    }
                    if (typeface == null) {
                    }
                    return typeface;
                }
            }
            typeface = typeface2;
        } else if (abstractC0199b != null) {
            abstractC0199b.m505a(-3);
        }
        if (typeface == null || abstractC0199b != null || z3) {
            return typeface;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }
}
