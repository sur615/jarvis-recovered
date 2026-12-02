package p049N;

/* renamed from: N.a */
/* loaded from: classes.dex */
public final class C0472a {

    /* renamed from: e */
    public static final byte[] f1750e = new byte[1792];

    /* renamed from: a */
    public final CharSequence f1751a;

    /* renamed from: b */
    public final int f1752b;

    /* renamed from: c */
    public int f1753c;

    /* renamed from: d */
    public char f1754d;

    static {
        for (int i = 0; i < 1792; i++) {
            f1750e[i] = Character.getDirectionality(i);
        }
    }

    public C0472a(CharSequence charSequence) {
        this.f1751a = charSequence;
        this.f1752b = charSequence.length();
    }

    /* renamed from: a */
    public final byte m1053a() {
        int i = this.f1753c - 1;
        CharSequence charSequence = this.f1751a;
        char charAt = charSequence.charAt(i);
        this.f1754d = charAt;
        if (Character.isLowSurrogate(charAt)) {
            int codePointBefore = Character.codePointBefore(charSequence, this.f1753c);
            this.f1753c -= Character.charCount(codePointBefore);
            return Character.getDirectionality(codePointBefore);
        }
        this.f1753c--;
        char c3 = this.f1754d;
        return c3 < 1792 ? f1750e[c3] : Character.getDirectionality(c3);
    }
}
