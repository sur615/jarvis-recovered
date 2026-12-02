package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import com.sun.jna.Platform;
import java.nio.charset.Charset;
import p173v0.AbstractC2207a;
import p173v0.C2208b;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(AbstractC2207a abstractC2207a) {
        IconCompat iconCompat = new IconCompat();
        int i = iconCompat.f3523a;
        if (abstractC2207a.mo4596e(1)) {
            i = ((C2208b) abstractC2207a).f7255e.readInt();
        }
        iconCompat.f3523a = i;
        byte[] bArr = iconCompat.f3525c;
        if (abstractC2207a.mo4596e(2)) {
            Parcel parcel = ((C2208b) abstractC2207a).f7255e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f3525c = bArr;
        iconCompat.f3526d = abstractC2207a.m4597f(iconCompat.f3526d, 3);
        int i3 = iconCompat.f3527e;
        if (abstractC2207a.mo4596e(4)) {
            i3 = ((C2208b) abstractC2207a).f7255e.readInt();
        }
        iconCompat.f3527e = i3;
        int i4 = iconCompat.f3528f;
        if (abstractC2207a.mo4596e(5)) {
            i4 = ((C2208b) abstractC2207a).f7255e.readInt();
        }
        iconCompat.f3528f = i4;
        iconCompat.f3529g = (ColorStateList) abstractC2207a.m4597f(iconCompat.f3529g, 6);
        String str = iconCompat.f3531i;
        if (abstractC2207a.mo4596e(7)) {
            str = ((C2208b) abstractC2207a).f7255e.readString();
        }
        iconCompat.f3531i = str;
        String str2 = iconCompat.f3532j;
        if (abstractC2207a.mo4596e(8)) {
            str2 = ((C2208b) abstractC2207a).f7255e.readString();
        }
        iconCompat.f3532j = str2;
        iconCompat.f3530h = PorterDuff.Mode.valueOf(iconCompat.f3531i);
        switch (iconCompat.f3523a) {
            case Platform.UNSPECIFIED /* -1 */:
                Parcelable parcelable = iconCompat.f3526d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f3524b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f3526d;
                if (parcelable2 != null) {
                    iconCompat.f3524b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.f3525c;
                    iconCompat.f3524b = bArr3;
                    iconCompat.f3523a = 3;
                    iconCompat.f3527e = 0;
                    iconCompat.f3528f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.f3525c, Charset.forName("UTF-16"));
                iconCompat.f3524b = str3;
                if (iconCompat.f3523a == 2 && iconCompat.f3532j == null) {
                    iconCompat.f3532j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f3524b = iconCompat.f3525c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, AbstractC2207a abstractC2207a) {
        abstractC2207a.getClass();
        iconCompat.f3531i = iconCompat.f3530h.name();
        switch (iconCompat.f3523a) {
            case Platform.UNSPECIFIED /* -1 */:
                iconCompat.f3526d = (Parcelable) iconCompat.f3524b;
                break;
            case 1:
            case 5:
                iconCompat.f3526d = (Parcelable) iconCompat.f3524b;
                break;
            case 2:
                iconCompat.f3525c = ((String) iconCompat.f3524b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f3525c = (byte[]) iconCompat.f3524b;
                break;
            case 4:
            case 6:
                iconCompat.f3525c = iconCompat.f3524b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.f3523a;
        if (-1 != i) {
            abstractC2207a.mo4599h(1);
            ((C2208b) abstractC2207a).f7255e.writeInt(i);
        }
        byte[] bArr = iconCompat.f3525c;
        if (bArr != null) {
            abstractC2207a.mo4599h(2);
            int length = bArr.length;
            Parcel parcel = ((C2208b) abstractC2207a).f7255e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f3526d;
        if (parcelable != null) {
            abstractC2207a.mo4599h(3);
            ((C2208b) abstractC2207a).f7255e.writeParcelable(parcelable, 0);
        }
        int i3 = iconCompat.f3527e;
        if (i3 != 0) {
            abstractC2207a.mo4599h(4);
            ((C2208b) abstractC2207a).f7255e.writeInt(i3);
        }
        int i4 = iconCompat.f3528f;
        if (i4 != 0) {
            abstractC2207a.mo4599h(5);
            ((C2208b) abstractC2207a).f7255e.writeInt(i4);
        }
        ColorStateList colorStateList = iconCompat.f3529g;
        if (colorStateList != null) {
            abstractC2207a.mo4599h(6);
            ((C2208b) abstractC2207a).f7255e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f3531i;
        if (str != null) {
            abstractC2207a.mo4599h(7);
            ((C2208b) abstractC2207a).f7255e.writeString(str);
        }
        String str2 = iconCompat.f3532j;
        if (str2 != null) {
            abstractC2207a.mo4599h(8);
            ((C2208b) abstractC2207a).f7255e.writeString(str2);
        }
    }
}
