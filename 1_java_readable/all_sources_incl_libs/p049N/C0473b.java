package p049N;

import android.text.SpannableStringBuilder;
import androidx.room.RoomSQLiteQuery;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.win32.DLLCallback;
import p017E0.C0176c;

/* renamed from: N.b */
/* loaded from: classes.dex */
public final class C0473b {

    /* renamed from: b */
    public static final String f1755b;

    /* renamed from: c */
    public static final String f1756c;

    /* renamed from: d */
    public static final C0473b f1757d;

    /* renamed from: e */
    public static final C0473b f1758e;

    /* renamed from: a */
    public final boolean f1759a;

    static {
        C0176c c0176c = AbstractC0479h.f1767c;
        f1755b = Character.toString((char) 8206);
        f1756c = Character.toString((char) 8207);
        f1757d = new C0473b(false);
        f1758e = new C0473b(true);
    }

    public C0473b(boolean z2) {
        C0176c c0176c = AbstractC0479h.f1765a;
        this.f1759a = z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x008f, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0070, code lost:
    
        if (r1 != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0073, code lost:
    
        if (r2 == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0079, code lost:
    
        if (r0.f1753c <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x007f, code lost:
    
        switch(r0.m1053a()) {
            case 14: goto L66;
            case 15: goto L66;
            case 16: goto L65;
            case 17: goto L65;
            case 18: goto L64;
            default: goto L70;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0083, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0086, code lost:
    
        if (r1 != r3) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0089, code lost:
    
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x008c, code lost:
    
        if (r1 != r3) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:?, code lost:
    
        return 0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m1054a(CharSequence charSequence) {
        byte directionality;
        C0472a c0472a = new C0472a(charSequence);
        c0472a.f1753c = 0;
        int i = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = c0472a.f1753c;
            if (i5 < c0472a.f1752b && i == 0) {
                CharSequence charSequence2 = c0472a.f1751a;
                char charAt = charSequence2.charAt(i5);
                c0472a.f1754d = charAt;
                if (Character.isHighSurrogate(charAt)) {
                    int codePointAt = Character.codePointAt(charSequence2, c0472a.f1753c);
                    c0472a.f1753c = Character.charCount(codePointAt) + c0472a.f1753c;
                    directionality = Character.getDirectionality(codePointAt);
                } else {
                    c0472a.f1753c++;
                    char c3 = c0472a.f1754d;
                    directionality = c3 < 1792 ? C0472a.f1750e[c3] : Character.getDirectionality(c3);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i4 == 0) {
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                                i4++;
                                i3 = -1;
                                continue;
                            case DLLCallback.DLL_FPTRS /* 16 */:
                            case 17:
                                i4++;
                                i3 = 1;
                                continue;
                            case 18:
                                i4--;
                                i3 = 0;
                                continue;
                        }
                    }
                } else if (i4 == 0) {
                }
                i = i4;
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0041, code lost:
    
        return 1;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m1055b(CharSequence charSequence) {
        C0472a c0472a = new C0472a(charSequence);
        c0472a.f1753c = c0472a.f1752b;
        int i = 0;
        while (true) {
            int i3 = i;
            while (c0472a.f1753c > 0) {
                byte m1053a = c0472a.m1053a();
                if (m1053a != 0) {
                    if (m1053a == 1 || m1053a == 2) {
                        if (i != 0) {
                            if (i3 == 0) {
                                break;
                            }
                        }
                    } else if (m1053a != 9) {
                        switch (m1053a) {
                            case 14:
                            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                                if (i3 == i) {
                                    break;
                                }
                                i--;
                                break;
                            case DLLCallback.DLL_FPTRS /* 16 */:
                            case 17:
                                if (i3 == i) {
                                    break;
                                }
                                i--;
                                break;
                            case 18:
                                i++;
                                break;
                            default:
                                if (i3 != 0) {
                                    break;
                                } else {
                                    break;
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                } else if (i != 0) {
                    if (i3 == 0) {
                        break;
                    }
                }
            }
            return 0;
        }
        return -1;
    }

    /* renamed from: c */
    public final SpannableStringBuilder m1056c(CharSequence charSequence) {
        C0176c c0176c = AbstractC0479h.f1767c;
        if (charSequence == null) {
            return null;
        }
        boolean m419b = c0176c.m419b(charSequence, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean m419b2 = (m419b ? AbstractC0479h.f1766b : AbstractC0479h.f1765a).m419b(charSequence, charSequence.length());
        String str = GeminiConstants.RELEASE_API_KEY;
        String str2 = f1756c;
        String str3 = f1755b;
        boolean z2 = this.f1759a;
        spannableStringBuilder.append((CharSequence) ((z2 || !(m419b2 || m1054a(charSequence) == 1)) ? (!z2 || (m419b2 && m1054a(charSequence) != -1)) ? GeminiConstants.RELEASE_API_KEY : str2 : str3));
        if (m419b != z2) {
            spannableStringBuilder.append(m419b ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean m419b3 = (m419b ? AbstractC0479h.f1766b : AbstractC0479h.f1765a).m419b(charSequence, charSequence.length());
        if (!z2 && (m419b3 || m1055b(charSequence) == 1)) {
            str = str3;
        } else if (z2 && (!m419b3 || m1055b(charSequence) == -1)) {
            str = str2;
        }
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }
}
