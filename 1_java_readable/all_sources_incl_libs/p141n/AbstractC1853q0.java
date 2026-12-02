package p141n;

import android.widget.AbsListView;
import java.lang.reflect.Field;

/* renamed from: n.q0 */
/* loaded from: classes.dex */
public abstract class AbstractC1853q0 {

    /* renamed from: a */
    public static final Field f6410a;

    static {
        Field field = null;
        try {
            field = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            field.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
        f6410a = field;
    }
}
