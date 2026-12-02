package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.lang.reflect.InvocationTargetException;
import p028H.AbstractC0267c;
import p028H.AbstractC0269e;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k */
    public static final PorterDuff.Mode f3522k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    public Object f3524b;

    /* renamed from: j */
    public String f3532j;

    /* renamed from: a */
    public int f3523a = -1;

    /* renamed from: c */
    public byte[] f3525c = null;

    /* renamed from: d */
    public Parcelable f3526d = null;

    /* renamed from: e */
    public int f3527e = 0;

    /* renamed from: f */
    public int f3528f = 0;

    /* renamed from: g */
    public ColorStateList f3529g = null;

    /* renamed from: h */
    public PorterDuff.Mode f3530h = f3522k;

    /* renamed from: i */
    public String f3531i = null;

    /* renamed from: a */
    public static IconCompat m2171a(int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat();
        iconCompat.f3525c = null;
        iconCompat.f3526d = null;
        iconCompat.f3528f = 0;
        iconCompat.f3529g = null;
        iconCompat.f3530h = f3522k;
        iconCompat.f3531i = null;
        iconCompat.f3523a = 2;
        iconCompat.f3527e = i;
        iconCompat.f3524b = GeminiConstants.RELEASE_API_KEY;
        iconCompat.f3532j = GeminiConstants.RELEASE_API_KEY;
        return iconCompat;
    }

    /* renamed from: b */
    public final int m2172b() {
        int i = this.f3523a;
        if (i != -1) {
            if (i == 2) {
                return this.f3527e;
            }
            throw new IllegalStateException("called getResId() on " + this);
        }
        int i3 = Build.VERSION.SDK_INT;
        Object obj = this.f3524b;
        if (i3 >= 28) {
            return AbstractC0269e.m684a(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon resource", e);
            return 0;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon resource", e3);
            return 0;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon resource", e4);
            return 0;
        }
    }

    /* renamed from: c */
    public final Uri m2173c() {
        int i = this.f3523a;
        if (i == -1) {
            return AbstractC0267c.m679a(this.f3524b);
        }
        if (i == 4 || i == 6) {
            return Uri.parse((String) this.f3524b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public final String toString() {
        String str;
        if (this.f3523a == -1) {
            return String.valueOf(this.f3524b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f3523a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f3523a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f3524b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f3524b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f3532j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m2172b())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f3527e);
                if (this.f3528f != 0) {
                    sb.append(" off=");
                    sb.append(this.f3528f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f3524b);
                break;
        }
        if (this.f3529g != null) {
            sb.append(" tint=");
            sb.append(this.f3529g);
        }
        if (this.f3530h != f3522k) {
            sb.append(" mode=");
            sb.append(this.f3530h);
        }
        sb.append(")");
        return sb.toString();
    }
}
