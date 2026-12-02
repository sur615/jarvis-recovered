package p028H;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.sun.jna.Platform;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;

/* renamed from: H.c */
/* loaded from: classes.dex */
public abstract class AbstractC0267c {
    /* renamed from: a */
    public static Uri m679a(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC0269e.m687d(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon uri", e);
            return null;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon uri", e3);
            return null;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon uri", e4);
            return null;
        }
    }

    /* renamed from: b */
    public static Drawable m680b(Icon icon, Context context) {
        return icon.loadDrawable(context);
    }

    /* renamed from: c */
    public static Icon m681c(IconCompat iconCompat, Context context) {
        Icon createWithBitmap;
        int i = iconCompat.f3523a;
        String str = null;
        r1 = null;
        InputStream openInputStream = null;
        str = null;
        str = null;
        switch (i) {
            case Platform.UNSPECIFIED /* -1 */:
                return (Icon) iconCompat.f3524b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                createWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f3524b);
                break;
            case 2:
                if (i == -1) {
                    int i3 = Build.VERSION.SDK_INT;
                    Object obj = iconCompat.f3524b;
                    if (i3 >= 28) {
                        str = AbstractC0269e.m685b(obj);
                    } else {
                        try {
                            str = (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
                        } catch (IllegalAccessException e) {
                            Log.e("IconCompat", "Unable to get icon package", e);
                        } catch (NoSuchMethodException e3) {
                            Log.e("IconCompat", "Unable to get icon package", e3);
                        } catch (InvocationTargetException e4) {
                            Log.e("IconCompat", "Unable to get icon package", e4);
                        }
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("called getResPackage() on " + iconCompat);
                    }
                    String str2 = iconCompat.f3532j;
                    str = (str2 == null || TextUtils.isEmpty(str2)) ? ((String) iconCompat.f3524b).split(":", -1)[0] : iconCompat.f3532j;
                }
                createWithBitmap = Icon.createWithResource(str, iconCompat.f3527e);
                break;
            case 3:
                createWithBitmap = Icon.createWithData((byte[]) iconCompat.f3524b, iconCompat.f3527e, iconCompat.f3528f);
                break;
            case 4:
                createWithBitmap = Icon.createWithContentUri((String) iconCompat.f3524b);
                break;
            case 5:
                createWithBitmap = AbstractC0268d.m683b((Bitmap) iconCompat.f3524b);
                break;
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    createWithBitmap = AbstractC0270f.m688a(iconCompat.m2173c());
                    break;
                } else {
                    if (context == null) {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.m2173c());
                    }
                    Uri m2173c = iconCompat.m2173c();
                    String scheme = m2173c.getScheme();
                    if ("content".equals(scheme) || "file".equals(scheme)) {
                        try {
                            openInputStream = context.getContentResolver().openInputStream(m2173c);
                        } catch (Exception e5) {
                            Log.w("IconCompat", "Unable to load image from URI: " + m2173c, e5);
                        }
                    } else {
                        try {
                            openInputStream = new FileInputStream(new File((String) iconCompat.f3524b));
                        } catch (FileNotFoundException e6) {
                            Log.w("IconCompat", "Unable to load image from path: " + m2173c, e6);
                        }
                    }
                    if (openInputStream == null) {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.m2173c());
                    }
                    createWithBitmap = AbstractC0268d.m683b(BitmapFactory.decodeStream(openInputStream));
                    break;
                }
                break;
        }
        ColorStateList colorStateList = iconCompat.f3529g;
        if (colorStateList != null) {
            createWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = iconCompat.f3530h;
        if (mode != IconCompat.f3522k) {
            createWithBitmap.setTintMode(mode);
        }
        return createWithBitmap;
    }
}
