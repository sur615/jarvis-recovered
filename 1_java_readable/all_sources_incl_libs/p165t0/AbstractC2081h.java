package p165t0;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.util.Property;

/* renamed from: t0.h */
/* loaded from: classes.dex */
public abstract class AbstractC2081h {
    /* renamed from: a */
    public static <T, V> ObjectAnimator m4370a(T t3, Property<T, V> property, Path path) {
        return ObjectAnimator.ofObject(t3, property, (TypeConverter) null, path);
    }
}
