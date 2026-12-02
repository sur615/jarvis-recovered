package p092a;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.TextView;
import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.R;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Platform;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p002A1.RunnableC0006c;
import p004B.C0040j;
import p010C1.AbstractC0087a;
import p011C2.C0131r;
import p011C2.EnumC0134u;
import p020F.C0201d;
import p023F2.AbstractC0222a;
import p023F2.C0224c;
import p023F2.C0225d;
import p026G1.AbstractC0244e;
import p026G1.C0243d;
import p026G1.C0247h;
import p026G1.C0248i;
import p040K2.AbstractC0415l;
import p041L.AbstractC0419b;
import p049N.C0476e;
import p051O.AbstractC0485e;
import p055P.AbstractC0521P;
import p055P.C0520O;
import p055P.InterfaceC0549j;
import p075U0.C0752e;
import p077V.AbstractC0788m;
import p077V.AbstractC0789n;
import p077V.AbstractC0790o;
import p077V.ActionModeCallbackC0792q;
import p085X1.C0911g;
import p088Y1.AbstractC0930j;
import p091Z1.C0972c;
import p105d.C1320a;
import p141n.C1810Z;
import p152p2.C1949a;
import p152p2.C1951c;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p163s2.C2044e;
import p163s2.C2047h;
import p163s2.EnumC2048i;
import p164t.AbstractC2059a;
import p165t0.AbstractC2094u;
import p165t0.AbstractC2097x;
import p178w2.C2269v;

/* renamed from: a.a */
/* loaded from: classes.dex */
public abstract class AbstractC0979a {

    /* renamed from: b */
    public static boolean f3227b = false;

    /* renamed from: c */
    public static Method f3228c = null;

    /* renamed from: d */
    public static boolean f3229d = false;

    /* renamed from: e */
    public static Field f3230e = null;

    /* renamed from: f */
    public static boolean f3231f = true;

    /* renamed from: A */
    public static boolean m2018A(int i, Rect rect, Rect rect2) {
        if (i == 17) {
            int i3 = rect.right;
            int i4 = rect2.right;
            return (i3 > i4 || rect.left >= i4) && rect.left > rect2.left;
        }
        if (i == 33) {
            int i5 = rect.bottom;
            int i6 = rect2.bottom;
            return (i5 > i6 || rect.top >= i6) && rect.top > rect2.top;
        }
        if (i == 66) {
            int i7 = rect.left;
            int i8 = rect2.left;
            return (i7 < i8 || rect.right <= i8) && rect.right < rect2.right;
        }
        if (i != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i9 = rect.top;
        int i10 = rect2.top;
        return (i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom;
    }

    /* renamed from: B */
    public static boolean m2019B(EditText editText) {
        return editText.getInputType() != 0;
    }

    /* renamed from: C */
    public static List m2020C(Object obj) {
        List singletonList = Collections.singletonList(obj);
        AbstractC1547i.m3504d("singletonList(...)", singletonList);
        return singletonList;
    }

    /* renamed from: D */
    public static long m2021D(int i, byte[] bArr) {
        return (((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16)) & 4294967295L;
    }

    /* renamed from: E */
    public static int m2022E(int i, Rect rect, Rect rect2) {
        int i3;
        int i4;
        if (i == 17) {
            i3 = rect.left;
            i4 = rect2.right;
        } else if (i == 33) {
            i3 = rect.top;
            i4 = rect2.bottom;
        } else if (i == 66) {
            i3 = rect2.left;
            i4 = rect.right;
        } else {
            if (i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i3 = rect2.top;
            i4 = rect.bottom;
        }
        return Math.max(0, i3 - i4);
    }

    /* renamed from: F */
    public static int m2023F(int i, Rect rect, Rect rect2) {
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    /* renamed from: K */
    public static C0201d m2024K(String str) {
        int i;
        String str2;
        AbstractC1547i.m3505e("statusLine", str);
        boolean m4312D0 = AbstractC2057r.m4312D0(str, "HTTP/1.", false);
        EnumC0134u enumC0134u = EnumC0134u.f550c;
        if (m4312D0) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int charAt = str.charAt(7) - '0';
            if (charAt != 0) {
                if (charAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                enumC0134u = EnumC0134u.f551d;
            }
        } else {
            if (!AbstractC2057r.m4312D0(str, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i = 4;
        }
        int i3 = i + 3;
        if (str.length() < i3) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            String substring = str.substring(i, i3);
            AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
            int parseInt = Integer.parseInt(substring);
            if (str.length() <= i3) {
                str2 = GeminiConstants.RELEASE_API_KEY;
            } else {
                if (str.charAt(i3) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                str2 = str.substring(i + 4);
                AbstractC1547i.m3504d("this as java.lang.String).substring(startIndex)", str2);
            }
            return new C0201d(enumC0134u, parseInt, str2);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    /* renamed from: L */
    public static TypedValue m2025L(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* renamed from: M */
    public static boolean m2026M(Context context, int i, boolean z2) {
        TypedValue m2025L = m2025L(context, i);
        return (m2025L == null || m2025L.type != 18) ? z2 : m2025L.data != 0;
    }

    /* renamed from: N */
    public static TypedValue m2027N(Context context, int i, String str) {
        TypedValue m2025L = m2025L(context, i);
        if (m2025L != null) {
            return m2025L;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    /* renamed from: O */
    public static int m2028O(double d3) {
        if (Double.isNaN(d3)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d3 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d3 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d3);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(3:33|(1:35)|(7:37|38|39|40|(2:47|(1:49)(2:50|(2:44|45)))|42|(0)))|59|38|39|40|(0)|42|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0191, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0192, code lost:
    
        android.util.Log.e("YouTubeController", "Deep link play failed, trying web fallback", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0197, code lost:
    
        r0 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("https://www.youtube.com/watch?v=".concat(r11)));
        r0.addFlags(268435456);
        r0 = p040K2.AbstractC0415l.m937G0(r17, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01ae, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01af, code lost:
    
        android.util.Log.e("YouTubeController", "Web fallback also failed", r0);
        r0 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015e A[Catch: Exception -> 0x0191, TryCatch #5 {Exception -> 0x0191, blocks: (B:40:0x0141, B:47:0x015e, B:50:0x017a), top: B:39:0x0141 }] */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0248i m2029P(Context context, String str, final String str2) {
        C0243d c0243d;
        String str3;
        boolean z2;
        Intent intent;
        String str4;
        String str5;
        final String m2047j = m2047j(str);
        if (AbstractC2049j.m4286Q0(m2047j) || m2047j.equalsIgnoreCase("video") || m2047j.equalsIgnoreCase("song") || m2047j.equalsIgnoreCase("a video") || m2047j.equalsIgnoreCase("a song") || m2047j.equalsIgnoreCase("music") || m2047j.equalsIgnoreCase("songs")) {
            try {
                C2269v c2269v = JarvisApp.f4580n;
                m2047j = AbstractC2097x.m4394a().m3008b().m3445n("my favorite song");
            } catch (Exception unused) {
                m2047j = "Arijit Singh top hits";
            }
            if (AbstractC2049j.m4286Q0(m2047j)) {
                m2047j = "Trending music";
            }
        }
        Log.i("YouTubeController", "searchAndPlay STRICT PLAY requested for: \"" + str + "\" -> clean: \"" + m2047j + "\" (apiKey present: " + (!AbstractC2049j.m4286Q0(str2)) + ")");
        C0911g c0911g = AbstractC0244e.f877a;
        if (AbstractC1547i.m3501a(Looper.myLooper(), Looper.getMainLooper())) {
            try {
                c0243d = (C0243d) AbstractC0244e.f878b.submit(new Callable() { // from class: G1.c
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C0911g c0911g2 = AbstractC0244e.f877a;
                        return AbstractC0244e.m586b(str2, m2047j);
                    }
                }).get(8L, TimeUnit.SECONDS);
            } catch (Exception e) {
                AbstractC2059a.m4319c("Background worker searchTopVideo failed: ", e.getMessage(), "YouTubeApiClient");
                c0243d = null;
            }
        } else {
            c0243d = AbstractC0244e.m586b(str2, m2047j);
        }
        C0243d c0243d2 = c0243d;
        String str6 = (c0243d2 == null || (str5 = c0243d2.f874a) == null || AbstractC2049j.m4286Q0(str5)) ? null : str5;
        if (str6 == null) {
            try {
                C2269v c2269v2 = JarvisApp.f4580n;
                C0247h c0247h = AbstractC2097x.m4394a().f4589h;
                if (c0247h == null) {
                    AbstractC1547i.m3508h("youTubeAutomationManager");
                    throw null;
                }
                str6 = c0247h.m611x(m2047j);
                if (str6 != null && !AbstractC2049j.m4286Q0(str6)) {
                    Log.i("YouTubeController", "YouTubeAutomationManager scraper found videoId: ".concat(str6));
                }
            } catch (Exception e3) {
                Log.w("YouTubeController", "Secondary scraper exception: " + e3.getMessage());
            }
        }
        if (str6 != null && !AbstractC2049j.m4286Q0(str6)) {
            if (c0243d2 != null && (str4 = c0243d2.f875b) != null) {
                if (AbstractC2049j.m4286Q0(str4)) {
                    str4 = null;
                }
                if (str4 != null) {
                    str3 = str4;
                    intent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.youtube.com/watch?v=".concat(str6)));
                    intent.setPackage("com.google.android.youtube");
                    intent.addFlags(335544320);
                    if (!AbstractC0415l.m937G0(context, intent)) {
                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("vnd.youtube:".concat(str6)));
                        intent2.setPackage("com.google.android.youtube");
                        intent2.addFlags(335544320);
                        if (!AbstractC0415l.m937G0(context, intent2)) {
                            Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("https://www.youtube.com/watch?v=".concat(str6)));
                            intent3.addFlags(268435456);
                            z2 = AbstractC0415l.m937G0(context, intent3);
                            if (z2) {
                                Log.i("YouTubeController", AbstractC0087a.m225C("Successfully launched direct video playback for ", str6, " (", str3, ")"));
                                return new C0248i(str3, AbstractC0087a.m241n("Playing \"", str3, "\" on YouTube."), true);
                            }
                        }
                    }
                    z2 = true;
                    if (z2) {
                    }
                }
            }
            str3 = m2047j;
            intent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.youtube.com/watch?v=".concat(str6)));
            intent.setPackage("com.google.android.youtube");
            intent.addFlags(335544320);
            if (!AbstractC0415l.m937G0(context, intent)) {
            }
            z2 = true;
            if (z2) {
            }
        }
        try {
            Log.i("YouTubeController", "Arming accessibility auto-play fallback for \"" + m2047j + "\"");
            C0752e c0752e = JarvisAccessibilityService.f4595v;
            JarvisAccessibilityService jarvisAccessibilityService = JarvisAccessibilityService.f4598y;
            if (jarvisAccessibilityService != null) {
                jarvisAccessibilityService.f4609k = true;
                jarvisAccessibilityService.f4610l = System.currentTimeMillis();
                Log.i("JarvisAccessibility", "Armed for YouTube auto-play");
                jarvisAccessibilityService.f4600b.postDelayed(new RunnableC0006c(jarvisAccessibilityService, 3), 1000L);
            }
            Intent intent4 = new Intent("android.intent.action.VIEW", Uri.parse("https://www.youtube.com/results?search_query=" + Uri.encode(m2047j) + "&gl=IN&hl=en"));
            intent4.setPackage("com.google.android.youtube");
            intent4.addFlags(335544320);
            AbstractC0415l.m937G0(context, intent4);
            return new C0248i(m2047j, "Playing \"" + m2047j + "\" on YouTube.", true);
        } catch (Exception e4) {
            Log.e("YouTubeController", "Playback fallback failed", e4);
            return new C0248i(null, "Couldn't open YouTube.", false);
        }
    }

    /* renamed from: Q */
    public static C0248i m2030Q(Context context, String str) {
        C0248i c0248i;
        AbstractC1547i.m3505e("query", str);
        String m2047j = m2047j(str);
        try {
            String encode = Uri.encode(m2047j);
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.youtube.com/results?search_query=" + encode + "&gl=IN&hl=en"));
            intent.setPackage("com.google.android.youtube");
            intent.addFlags(268435456);
            if (AbstractC0415l.m937G0(context, intent)) {
                c0248i = new C0248i(null, "Showing YouTube search results for \"" + m2047j + "\".", true);
            } else {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://www.youtube.com/results?search_query=" + encode + "&gl=IN&hl=en"));
                intent2.addFlags(268435456);
                AbstractC0415l.m937G0(context, intent2);
                c0248i = new C0248i(null, "Showing YouTube search results for \"" + m2047j + "\".", true);
            }
            return c0248i;
        } catch (Exception e) {
            Log.e("YouTubeController", "YouTube search intent failed", e);
            return new C0248i(null, "Couldn't open YouTube.", false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002a, code lost:
    
        if (r4.equals("play_pause") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0085, code lost:
    
        r4 = 85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        if (r4.equals("skip_previous") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
    
        r4 = 88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003d, code lost:
    
        if (r4.equals("pause") != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0052, code lost:
    
        if (r4.equals("skip") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x005b, code lost:
    
        if (r4.equals("play") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0064, code lost:
    
        if (r4.equals("next") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0070, code lost:
    
        if (r4.equals("back") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0079, code lost:
    
        if (r4.equals("toggle") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0082, code lost:
    
        if (r4.equals("resume") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008e, code lost:
    
        if (r4.equals("previous") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0020, code lost:
    
        if (r4.equals("skip_next") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0067, code lost:
    
        r4 = 87;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m2031R(Context context, String str) {
        AbstractC1547i.m3505e("action", str);
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        switch (lowerCase.hashCode()) {
            case -1273775369:
                break;
            case -934426579:
                break;
            case -868304044:
                break;
            case 3015911:
                break;
            case 3377907:
                break;
            case 3443508:
                break;
            case 3532159:
                break;
            case 3540994:
                if (lowerCase.equals("stop")) {
                    int i = 86;
                    Object systemService = context.getSystemService("audio");
                    AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                    if (audioManager != null) {
                        try {
                            audioManager.dispatchMediaKeyEvent(new KeyEvent(0, i));
                            audioManager.dispatchMediaKeyEvent(new KeyEvent(1, i));
                            break;
                        } catch (Exception e) {
                            Log.e("YouTubeController", "Media key dispatch failed", e);
                            return false;
                        }
                    }
                }
                break;
            case 106440182:
                break;
            case 126076343:
                break;
            case 1922620715:
                break;
            case 2094462387:
                break;
        }
        return false;
    }

    /* renamed from: U */
    public static void m2032U(TextView textView, int i) {
        AbstractC0485e.m1094c(i);
        if (Build.VERSION.SDK_INT >= 28) {
            AbstractC0790o.m1702d(textView, i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), i + i3, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* renamed from: V */
    public static void m2033V(TextView textView, int i) {
        AbstractC0485e.m1094c(i);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i3);
        }
    }

    /* renamed from: W */
    public static void m2034W(TextView textView, int i) {
        AbstractC0485e.m1094c(i);
        if (i != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i - r0, 1.0f);
        }
    }

    /* renamed from: X */
    public static void m2035X(EditorInfo editorInfo, CharSequence charSequence, int i, int i3) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i3);
    }

    /* renamed from: Y */
    public static C1949a m2036Y(C1951c c1951c, int i) {
        AbstractC1547i.m3505e("<this>", c1951c);
        boolean z2 = i > 0;
        Integer valueOf = Integer.valueOf(i);
        if (z2) {
            if (c1951c.f6615d <= 0) {
                i = -i;
            }
            return new C1949a(c1951c.f6613b, c1951c.f6614c, i);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + valueOf + '.');
    }

    /* renamed from: Z */
    public static void m2037Z(ViewGroup viewGroup, boolean z2) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC2094u.m4389b(viewGroup, z2);
        } else if (f3231f) {
            try {
                AbstractC2094u.m4389b(viewGroup, z2);
            } catch (NoSuchMethodError unused) {
                f3231f = false;
            }
        }
    }

    /* renamed from: a0 */
    public static void m2038a0(byte[] bArr, long j, int i) {
        int i3 = 0;
        while (i3 < 4) {
            bArr[i + i3] = (byte) (255 & j);
            i3++;
            j >>= 8;
        }
    }

    /* renamed from: b0 */
    public static C1951c m2039b0(int i, int i3) {
        if (i3 > Integer.MIN_VALUE) {
            return new C1951c(i, i3 - 1, 1);
        }
        C1951c c1951c = C1951c.f6620e;
        return C1951c.f6620e;
    }

    /* renamed from: c */
    public static final C2044e m2040c(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new C2044e(matcher, charSequence);
        }
        return null;
    }

    /* renamed from: c0 */
    public static ActionMode.Callback m2041c0(ActionMode.Callback callback) {
        return callback instanceof ActionModeCallbackC0792q ? ((ActionModeCallbackC0792q) callback).f2599a : callback;
    }

    /* renamed from: d0 */
    public static ActionMode.Callback m2042d0(ActionMode.Callback callback, TextView textView) {
        return (Build.VERSION.SDK_INT > 27 || (callback instanceof ActionModeCallbackC0792q) || callback == null) ? callback : new ActionModeCallbackC0792q(callback, textView);
    }

    /* renamed from: f */
    public static final void m2043f(AbstractC0222a abstractC0222a, C0224c c0224c, String str) {
        C0225d.f809h.getClass();
        C0225d.f811j.fine(c0224c.f804b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + abstractC0222a.f797a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (r10.bottom <= r12.top) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        if (r9 == 17) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        if (r9 != 66) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        r11 = m2022E(r9, r10, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (r9 == 17) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        if (r9 == 33) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (r9 == 66) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (r9 != 130) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r9 = r12.bottom;
        r10 = r10.bottom;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        if (r11 >= java.lang.Math.max(1, r9 - r10)) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        throw new java.lang.IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        r9 = r12.right;
        r10 = r10.right;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0065, code lost:
    
        r9 = r10.top;
        r10 = r12.top;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        r9 = r10.left;
        r10 = r12.left;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0033, code lost:
    
        if (r10.right <= r12.left) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x003a, code lost:
    
        if (r10.top >= r12.bottom) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0041, code lost:
    
        if (r10.left >= r12.right) goto L24;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m2044g(int i, Rect rect, Rect rect2, Rect rect3) {
        boolean m2045h = m2045h(i, rect, rect2);
        if (m2045h(i, rect, rect3) || !m2045h) {
            return false;
        }
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: h */
    public static boolean m2045h(int i, Rect rect, Rect rect2) {
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* renamed from: i */
    public static C0972c m2046i(C0972c c0972c) {
        c0972c.m2001k();
        c0972c.f3204d = true;
        return c0972c.f3203c > 0 ? c0972c : C0972c.f3201e;
    }

    /* renamed from: j */
    public static String m2047j(String str) {
        AbstractC1547i.m3505e("rawQuery", str);
        String obj = AbstractC2049j.m4303h1(str).toString();
        EnumC2048i[] enumC2048iArr = EnumC2048i.f6873b;
        for (C2047h c2047h : AbstractC0930j.m1931g0(new C2047h("\\b(on|in|from|or|and)\\s+(youtube|yt)\\b", 0), new C2047h("\\b(youtube|yt)\\s+(pe|par|mein|video|song|songs|audio)\\b", 0), new C2047h("\\b(youtube|yt)\\b", 0), new C2047h("^\\s*(play|open|search|listen\\s+to)\\b", 0), new C2047h("\\b(chalao|chala\\s+do|karo|kar\\s+do|lagao|laga\\s+do|sunao|suna\\s+do|bajao|baja\\s+do|dikhao|dikha\\s+do)\\b", 0))) {
            c2047h.getClass();
            AbstractC1547i.m3505e("input", obj);
            obj = c2047h.f6872b.matcher(obj).replaceAll(" ");
            AbstractC1547i.m3504d("replaceAll(...)", obj);
        }
        Pattern compile = Pattern.compile("(?i)\\s+(song|songs|video|videos|gana|gane|track)$");
        AbstractC1547i.m3504d("compile(...)", compile);
        AbstractC1547i.m3505e("input", obj);
        String replaceAll = compile.matcher(obj).replaceAll(GeminiConstants.RELEASE_API_KEY);
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
        Pattern compile2 = Pattern.compile("\\s+");
        AbstractC1547i.m3504d("compile(...)", compile2);
        String replaceAll2 = compile2.matcher(replaceAll).replaceAll(" ");
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll2);
        String obj2 = AbstractC2049j.m4303h1(replaceAll2).toString();
        return !AbstractC2049j.m4286Q0(obj2) ? obj2 : AbstractC2049j.m4303h1(str).toString();
    }

    /* renamed from: k */
    public static double m2048k(double d3, double d4) {
        if (d4 > 1.0d) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum 1.0 is less than minimum " + d4 + '.');
        }
        if (d3 < d4) {
            return d4;
        }
        if (d3 > 1.0d) {
            return 1.0d;
        }
        return d3;
    }

    /* renamed from: l */
    public static float m2049l(float f3, float f4, float f5) {
        if (f4 <= f5) {
            return f3 < f4 ? f4 : f3 > f5 ? f5 : f3;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f5 + " is less than minimum " + f4 + '.');
    }

    /* renamed from: m */
    public static int m2050m(int i, int i3, int i4) {
        if (i3 <= i4) {
            return i < i3 ? i3 : i > i4 ? i4 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i4 + " is less than minimum " + i3 + '.');
    }

    /* renamed from: n */
    public static int m2051n(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* renamed from: o */
    public static byte[] m2052o(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        byte b3 = 0;
        long m2021D = m2021D(0, bArr) & 67108863;
        long m2021D2 = (m2021D(3, bArr) >> 2) & 67108611;
        long m2021D3 = (m2021D(6, bArr) >> 4) & 67092735;
        long m2021D4 = (m2021D(9, bArr) >> 6) & 66076671;
        long m2021D5 = (m2021D(12, bArr) >> 8) & 1048575;
        long j = m2021D2 * 5;
        long j3 = m2021D3 * 5;
        long j4 = m2021D4 * 5;
        long j5 = m2021D5 * 5;
        int i = 17;
        byte[] bArr3 = new byte[17];
        long j6 = 0;
        int i3 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        while (i3 < bArr2.length) {
            int min = Math.min(16, bArr2.length - i3);
            System.arraycopy(bArr2, i3, bArr3, b3, min);
            bArr3[min] = 1;
            if (min != 16) {
                Arrays.fill(bArr3, min + 1, i, b3);
            }
            long m2021D6 = j10 + (m2021D(b3, bArr3) & 67108863);
            long m2021D7 = j6 + ((m2021D(3, bArr3) >> 2) & 67108863);
            long m2021D8 = j7 + ((m2021D(6, bArr3) >> 4) & 67108863);
            long m2021D9 = j8 + ((m2021D(9, bArr3) >> 6) & 67108863);
            long m2021D10 = j9 + (((m2021D(12, bArr3) >> 8) & 67108863) | (bArr3[16] << 24));
            long j11 = (m2021D10 * j) + (m2021D9 * j3) + (m2021D8 * j4) + (m2021D7 * j5) + (m2021D6 * m2021D);
            long j12 = (m2021D10 * j3) + (m2021D9 * j4) + (m2021D8 * j5) + (m2021D7 * m2021D) + (m2021D6 * m2021D2);
            long j13 = (m2021D10 * j4) + (m2021D9 * j5) + (m2021D8 * m2021D) + (m2021D7 * m2021D2) + (m2021D6 * m2021D3);
            long j14 = (m2021D10 * j5) + (m2021D9 * m2021D) + (m2021D8 * m2021D2) + (m2021D7 * m2021D3) + (m2021D6 * m2021D4);
            long j15 = m2021D9 * m2021D2;
            long j16 = m2021D10 * m2021D;
            long j17 = j12 + (j11 >> 26);
            long j18 = j13 + (j17 >> 26);
            long j19 = j14 + (j18 >> 26);
            long j20 = j16 + j15 + (m2021D8 * m2021D3) + (m2021D7 * m2021D4) + (m2021D6 * m2021D5) + (j19 >> 26);
            long j21 = j20 >> 26;
            j9 = j20 & 67108863;
            long j22 = (j21 * 5) + (j11 & 67108863);
            long j23 = j22 & 67108863;
            j6 = (j17 & 67108863) + (j22 >> 26);
            i3 += 16;
            j7 = j18 & 67108863;
            j8 = j19 & 67108863;
            b3 = 0;
            i = 17;
            j10 = j23;
        }
        long j24 = j7 + (j6 >> 26);
        long j25 = j24 & 67108863;
        long j26 = j8 + (j24 >> 26);
        long j27 = j26 & 67108863;
        long j28 = j9 + (j26 >> 26);
        long j29 = j28 & 67108863;
        long j30 = ((j28 >> 26) * 5) + j10;
        long j31 = j30 >> 26;
        long j32 = j30 & 67108863;
        long j33 = (j6 & 67108863) + j31;
        long j34 = j32 + 5;
        long j35 = j34 & 67108863;
        long j36 = j33 + (j34 >> 26);
        long j37 = j25 + (j36 >> 26);
        long j38 = j27 + (j37 >> 26);
        long j39 = (j29 + (j38 >> 26)) - 67108864;
        long j40 = j39 >> 63;
        long j41 = ~j40;
        long j42 = (j33 & j40) | (j36 & 67108863 & j41);
        long j43 = (j25 & j40) | (j37 & 67108863 & j41);
        long j44 = (j27 & j40) | (j38 & 67108863 & j41);
        long j45 = ((j32 & j40) | (j35 & j41) | (j42 << 26)) & 4294967295L;
        long j46 = ((j42 >> 6) | (j43 << 20)) & 4294967295L;
        long j47 = ((j43 >> 12) | (j44 << 14)) & 4294967295L;
        long j48 = ((((j39 & j41) | (j29 & j40)) << 8) | (j44 >> 18)) & 4294967295L;
        long m2021D11 = m2021D(16, bArr) + j45;
        long m2021D12 = m2021D(20, bArr) + j46 + (m2021D11 >> 32);
        long m2021D13 = m2021D(24, bArr) + j47 + (m2021D12 >> 32);
        long m2021D14 = (m2021D(28, bArr) + j48 + (m2021D13 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        m2038a0(bArr4, m2021D11 & 4294967295L, 0);
        m2038a0(bArr4, m2021D12 & 4294967295L, 4);
        m2038a0(bArr4, m2021D13 & 4294967295L, 8);
        m2038a0(bArr4, m2021D14, 12);
        return bArr4;
    }

    /* renamed from: p */
    public static C0972c m2053p() {
        return new C0972c(10);
    }

    /* renamed from: q */
    public static byte[] m2054q(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Expected a string of even length");
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i3 = i * 2;
            int digit = Character.digit(str.charAt(i3), 16);
            int digit2 = Character.digit(str.charAt(i3 + 1), 16);
            if (digit == -1 || digit2 == -1) {
                throw new IllegalArgumentException("input is not hexadecimal");
            }
            bArr[i] = (byte) ((digit * 16) + digit2);
        }
        return bArr;
    }

    /* renamed from: r */
    public static boolean m2055r(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int indexOfKey;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = C0520O.f1912d;
        C0520O c0520o = (C0520O) view.getTag(R.id.tag_unhandled_key_event_manager);
        WeakReference weakReference = null;
        if (c0520o == null) {
            c0520o = new C0520O();
            c0520o.f1913a = null;
            c0520o.f1914b = null;
            c0520o.f1915c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, c0520o);
        }
        WeakReference weakReference2 = c0520o.f1915c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        c0520o.f1915c = new WeakReference(keyEvent);
        if (c0520o.f1914b == null) {
            c0520o.f1914b = new SparseArray();
        }
        SparseArray sparseArray = c0520o.f1914b;
        if (keyEvent.getAction() == 1 && (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
            sparseArray.removeAt(indexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m2056s(InterfaceC0549j interfaceC0549j, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        Window window;
        boolean z2 = false;
        if (interfaceC0549j == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return interfaceC0549j.mo1270c(keyEvent);
        }
        if (callback instanceof Activity) {
            Activity activity = (Activity) callback;
            activity.onUserInteraction();
            Window window2 = activity.getWindow();
            if (window2.hasFeature(8)) {
                ActionBar actionBar = activity.getActionBar();
                if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                    if (!f3227b) {
                        try {
                            f3228c = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                        } catch (NoSuchMethodException unused) {
                        }
                        f3227b = true;
                    }
                    Method method = f3228c;
                    if (method != null) {
                        try {
                            Object invoke = method.invoke(actionBar, keyEvent);
                            if (invoke != null) {
                                z2 = ((Boolean) invoke).booleanValue();
                            }
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                        }
                    }
                    if (z2) {
                        return true;
                    }
                }
            }
            if (window2.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView = window2.getDecorView();
            if (AbstractC0521P.m1214b(decorView, keyEvent)) {
                return true;
            }
            return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
        }
        if (!(callback instanceof Dialog)) {
            return (view != null && AbstractC0521P.m1214b(view, keyEvent)) || interfaceC0549j.mo1270c(keyEvent);
        }
        Dialog dialog = (Dialog) callback;
        if (!f3229d) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                f3230e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused3) {
            }
            f3229d = true;
        }
        Field field = f3230e;
        if (field != null) {
            try {
                onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
            } catch (IllegalAccessException unused4) {
            }
            if (onKeyListener == null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                return true;
            }
            window = dialog.getWindow();
            if (!window.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView2 = window.getDecorView();
            if (AbstractC0521P.m1214b(decorView2, keyEvent)) {
                return true;
            }
            return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
        }
        onKeyListener = null;
        if (onKeyListener == null) {
        }
        window = dialog.getWindow();
        if (!window.superDispatchKeyEvent(keyEvent)) {
        }
    }

    /* renamed from: t */
    public static String m2057t(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b3 : bArr) {
            int i = b3 & 255;
            sb.append("0123456789abcdef".charAt(i / 16));
            sb.append("0123456789abcdef".charAt(i % 16));
        }
        return sb.toString();
    }

    /* renamed from: u */
    public static String m2058u(AbstractC1269j abstractC1269j) {
        StringBuilder sb = new StringBuilder(abstractC1269j.size());
        for (int i = 0; i < abstractC1269j.size(); i++) {
            byte mo2839f = abstractC1269j.mo2839f(i);
            if (mo2839f == 34) {
                sb.append("\\\"");
            } else if (mo2839f == 39) {
                sb.append("\\'");
            } else if (mo2839f != 92) {
                switch (mo2839f) {
                    case Platform.AIX /* 7 */:
                        sb.append("\\a");
                        break;
                    case Platform.ANDROID /* 8 */:
                        sb.append("\\b");
                        break;
                    case Platform.GNU /* 9 */:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case Platform.NETBSD /* 11 */:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (mo2839f < 32 || mo2839f > 126) {
                            sb.append('\\');
                            sb.append((char) (((mo2839f >>> 6) & 3) + 48));
                            sb.append((char) (((mo2839f >>> 3) & 7) + 48));
                            sb.append((char) ((mo2839f & 7) + 48));
                            break;
                        } else {
                            sb.append((char) mo2839f);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* renamed from: v */
    public static final String m2059v(long j) {
        String str;
        if (j <= -999500000) {
            str = ((j - 500000000) / 1000000000) + " s ";
        } else if (j <= -999500) {
            str = ((j - 500000) / 1000000) + " ms";
        } else if (j <= 0) {
            str = ((j - 500) / 1000) + " µs";
        } else if (j < 999500) {
            str = ((j + 500) / 1000) + " µs";
        } else if (j < 999500000) {
            str = ((j + 500000) / 1000000) + " ms";
        } else {
            str = ((j + 500000000) / 1000000000) + " s ";
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
    }

    /* renamed from: w */
    public static C0131r m2060w(String str) {
        AbstractC1547i.m3505e("<this>", str);
        Matcher matcher = C0131r.f490c.matcher(str);
        if (!matcher.lookingAt()) {
            throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
        }
        String group = matcher.group(1);
        AbstractC1547i.m3504d("typeSubtype.group(1)", group);
        Locale locale = Locale.US;
        AbstractC1547i.m3504d("US", locale);
        AbstractC1547i.m3504d("this as java.lang.String).toLowerCase(locale)", group.toLowerCase(locale));
        String group2 = matcher.group(2);
        AbstractC1547i.m3504d("typeSubtype.group(2)", group2);
        AbstractC1547i.m3504d("this as java.lang.String).toLowerCase(locale)", group2.toLowerCase(locale));
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = C0131r.f491d.matcher(str);
        int end = matcher.end();
        while (end < str.length()) {
            matcher2.region(end, str.length());
            if (!matcher2.lookingAt()) {
                StringBuilder sb = new StringBuilder("Parameter is not formatted correctly: \"");
                String substring = str.substring(end);
                AbstractC1547i.m3504d("this as java.lang.String).substring(startIndex)", substring);
                sb.append(substring);
                sb.append("\" for: \"");
                sb.append(str);
                sb.append('\"');
                throw new IllegalArgumentException(sb.toString().toString());
            }
            String group3 = matcher2.group(1);
            if (group3 == null) {
                end = matcher2.end();
            } else {
                String group4 = matcher2.group(2);
                if (group4 == null) {
                    group4 = matcher2.group(3);
                } else if (AbstractC2057r.m4312D0(group4, "'", false) && AbstractC2057r.m4315y0(group4, "'") && group4.length() > 2) {
                    group4 = group4.substring(1, group4.length() - 1);
                    AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", group4);
                }
                arrayList.add(group3);
                arrayList.add(group4);
                end = matcher2.end();
            }
        }
        return new C0131r(str, (String[]) arrayList.toArray(new String[0]));
    }

    /* renamed from: x */
    public static Object m2061x(Bundle bundle, String str) {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC0419b.m1011a(bundle, str, C1320a.class);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (C1320a.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    /* renamed from: y */
    public static C0476e m2062y(C1810Z c1810z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new C0476e(AbstractC0790o.m1701c(c1810z));
        }
        TextPaint textPaint = new TextPaint(c1810z.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int m1690a = AbstractC0788m.m1690a(c1810z);
        int m1693d = AbstractC0788m.m1693d(c1810z);
        if (c1810z.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else {
            if (i < 28 || (c1810z.getInputType() & 15) != 3) {
                boolean z2 = c1810z.getLayoutDirection() == 1;
                switch (c1810z.getTextDirection()) {
                    case 2:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case 3:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case 4:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case 5:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case 6:
                        break;
                    case Platform.AIX /* 7 */:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    default:
                        if (z2) {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                            break;
                        }
                        break;
                }
            } else {
                byte directionality = Character.getDirectionality(AbstractC0790o.m1700b(AbstractC0789n.m1698a(c1810z.getTextLocale()))[0].codePointAt(0));
                textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            }
        }
        return new C0476e(textPaint, textDirectionHeuristic, m1690a, m1693d);
    }

    /* renamed from: G */
    public abstract void mo1943G(Throwable th);

    /* renamed from: H */
    public abstract View mo2063H(int i);

    /* renamed from: I */
    public abstract boolean mo2064I();

    /* renamed from: J */
    public abstract void mo1944J(C0040j c0040j);

    /* renamed from: S */
    public abstract void mo1344S(boolean z2);

    /* renamed from: T */
    public abstract void mo1345T(boolean z2);

    /* renamed from: z */
    public abstract boolean mo1347z();
}
