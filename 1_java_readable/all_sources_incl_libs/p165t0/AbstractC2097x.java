package p165t0;

import android.util.Log;
import android.view.View;
import com.jarvis.assistant.JarvisApp;
import java.lang.reflect.Field;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: t0.x */
/* loaded from: classes.dex */
public abstract class AbstractC2097x {

    /* renamed from: a */
    public static boolean f6994a = true;

    /* renamed from: b */
    public static Field f6995b;

    /* renamed from: c */
    public static boolean f6996c;

    /* renamed from: a */
    public static JarvisApp m4394a() {
        JarvisApp jarvisApp = JarvisApp.f4582p;
        if (jarvisApp != null) {
            return jarvisApp;
        }
        AbstractC1547i.m3508h("instance");
        throw null;
    }

    /* renamed from: b */
    public float mo4334b(View view) {
        if (f6994a) {
            try {
                return AbstractC2096w.m4392a(view);
            } catch (NoSuchMethodError unused) {
                f6994a = false;
            }
        }
        return view.getAlpha();
    }

    /* renamed from: c */
    public void mo4335c(View view, float f3) {
        if (f6994a) {
            try {
                AbstractC2096w.m4393b(view, f3);
                return;
            } catch (NoSuchMethodError unused) {
                f6994a = false;
            }
        }
        view.setAlpha(f3);
    }

    /* renamed from: d */
    public void mo4330d(View view, int i) {
        if (!f6996c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f6995b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            f6996c = true;
        }
        Field field = f6995b;
        if (field != null) {
            try {
                f6995b.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }
}
