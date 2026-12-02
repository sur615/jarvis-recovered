package p024G;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import p020F.C0204g;
import p020F.C0205h;
import p040K2.AbstractC0415l;
import p045M.C0462h;

/* renamed from: G.j */
/* loaded from: classes.dex */
public final class C0235j extends AbstractC0415l {
    /* renamed from: K0 */
    public static Font m569K0(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int m570L0 = m570L0(fontStyle, font.getStyle());
        for (int i3 = 1; i3 < fontFamily.getSize(); i3++) {
            Font font2 = fontFamily.getFont(i3);
            int m570L02 = m570L0(fontStyle, font2.getStyle());
            if (m570L02 < m570L0) {
                font = font2;
                m570L0 = m570L02;
            }
        }
        return font;
    }

    /* renamed from: L0 */
    public static int m570L0(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: Z */
    public final C0462h mo571Z(int i, C0462h[] c0462hArr) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: k */
    public final Typeface mo566k(Context context, C0204g c0204g, Resources resources, int i) {
        try {
            FontFamily.Builder builder = null;
            for (C0205h c0205h : c0204g.f729a) {
                try {
                    Font build = new Font.Builder(resources, c0205h.f735f).setWeight(c0205h.f731b).setSlant(c0205h.f732c ? 1 : 0).setTtcIndex(c0205h.f734e).setFontVariationSettings(c0205h.f733d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(m569K0(build2, i).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: l */
    public final Typeface mo567l(Context context, C0462h[] c0462hArr, int i) {
        int i3;
        ParcelFileDescriptor openFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            int length = c0462hArr.length;
            FontFamily.Builder builder = null;
            while (i3 < length) {
                C0462h c0462h = c0462hArr[i3];
                try {
                    openFileDescriptor = contentResolver.openFileDescriptor(c0462h.f1718a, "r", null);
                } catch (IOException unused) {
                }
                if (openFileDescriptor == null) {
                    i3 = openFileDescriptor == null ? i3 + 1 : 0;
                } else {
                    try {
                        Font build = new Font.Builder(openFileDescriptor).setWeight(c0462h.f1720c).setSlant(c0462h.f1721d ? 1 : 0).setTtcIndex(c0462h.f1719b).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(build);
                        } else {
                            builder.addFont(build);
                        }
                    } catch (Throwable th) {
                        try {
                            openFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                openFileDescriptor.close();
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(m569K0(build2, i).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: m */
    public final Typeface mo568m(Context context, Resources resources, int i, String str, int i3) {
        try {
            Font build = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }
}
