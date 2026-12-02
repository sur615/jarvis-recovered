package p187z;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.room.RoomSQLiteQuery;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;

/* renamed from: z.j */
/* loaded from: classes.dex */
public final class C2386j {

    /* renamed from: p0 */
    public static final SparseIntArray f7949p0;

    /* renamed from: A */
    public int f7950A;

    /* renamed from: B */
    public float f7951B;

    /* renamed from: C */
    public int f7952C;

    /* renamed from: D */
    public int f7953D;

    /* renamed from: E */
    public int f7954E;

    /* renamed from: F */
    public int f7955F;

    /* renamed from: G */
    public int f7956G;

    /* renamed from: H */
    public int f7957H;

    /* renamed from: I */
    public int f7958I;

    /* renamed from: J */
    public int f7959J;

    /* renamed from: K */
    public int f7960K;

    /* renamed from: L */
    public int f7961L;

    /* renamed from: M */
    public int f7962M;

    /* renamed from: N */
    public int f7963N;

    /* renamed from: O */
    public int f7964O;

    /* renamed from: P */
    public int f7965P;

    /* renamed from: Q */
    public int f7966Q;

    /* renamed from: R */
    public int f7967R;

    /* renamed from: S */
    public int f7968S;

    /* renamed from: T */
    public float f7969T;

    /* renamed from: U */
    public float f7970U;

    /* renamed from: V */
    public int f7971V;

    /* renamed from: W */
    public int f7972W;

    /* renamed from: X */
    public int f7973X;

    /* renamed from: Y */
    public int f7974Y;

    /* renamed from: Z */
    public int f7975Z;

    /* renamed from: a */
    public boolean f7976a;

    /* renamed from: a0 */
    public int f7977a0;

    /* renamed from: b */
    public int f7978b;

    /* renamed from: b0 */
    public int f7979b0;

    /* renamed from: c */
    public int f7980c;

    /* renamed from: c0 */
    public int f7981c0;

    /* renamed from: d */
    public int f7982d;

    /* renamed from: d0 */
    public float f7983d0;

    /* renamed from: e */
    public int f7984e;

    /* renamed from: e0 */
    public float f7985e0;

    /* renamed from: f */
    public float f7986f;

    /* renamed from: f0 */
    public int f7987f0;

    /* renamed from: g */
    public boolean f7988g;

    /* renamed from: g0 */
    public int f7989g0;

    /* renamed from: h */
    public int f7990h;

    /* renamed from: h0 */
    public int f7991h0;

    /* renamed from: i */
    public int f7992i;

    /* renamed from: i0 */
    public int[] f7993i0;

    /* renamed from: j */
    public int f7994j;

    /* renamed from: j0 */
    public String f7995j0;

    /* renamed from: k */
    public int f7996k;

    /* renamed from: k0 */
    public String f7997k0;

    /* renamed from: l */
    public int f7998l;

    /* renamed from: l0 */
    public boolean f7999l0;

    /* renamed from: m */
    public int f8000m;

    /* renamed from: m0 */
    public boolean f8001m0;

    /* renamed from: n */
    public int f8002n;

    /* renamed from: n0 */
    public boolean f8003n0;

    /* renamed from: o */
    public int f8004o;

    /* renamed from: o0 */
    public int f8005o0;

    /* renamed from: p */
    public int f8006p;

    /* renamed from: q */
    public int f8007q;

    /* renamed from: r */
    public int f8008r;

    /* renamed from: s */
    public int f8009s;

    /* renamed from: t */
    public int f8010t;

    /* renamed from: u */
    public int f8011u;

    /* renamed from: v */
    public int f8012v;

    /* renamed from: w */
    public float f8013w;

    /* renamed from: x */
    public float f8014x;

    /* renamed from: y */
    public String f8015y;

    /* renamed from: z */
    public int f8016z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7949p0 = sparseIntArray;
        sparseIntArray.append(43, 24);
        sparseIntArray.append(44, 25);
        sparseIntArray.append(46, 28);
        sparseIntArray.append(47, 29);
        sparseIntArray.append(52, 35);
        sparseIntArray.append(51, 34);
        sparseIntArray.append(24, 4);
        sparseIntArray.append(23, 3);
        sparseIntArray.append(19, 1);
        sparseIntArray.append(61, 6);
        sparseIntArray.append(62, 7);
        sparseIntArray.append(31, 17);
        sparseIntArray.append(32, 18);
        sparseIntArray.append(33, 19);
        sparseIntArray.append(15, 90);
        sparseIntArray.append(0, 26);
        sparseIntArray.append(48, 31);
        sparseIntArray.append(49, 32);
        sparseIntArray.append(30, 10);
        sparseIntArray.append(29, 9);
        sparseIntArray.append(66, 13);
        sparseIntArray.append(69, 16);
        sparseIntArray.append(67, 14);
        sparseIntArray.append(64, 11);
        sparseIntArray.append(68, 15);
        sparseIntArray.append(65, 12);
        sparseIntArray.append(55, 38);
        sparseIntArray.append(41, 37);
        sparseIntArray.append(40, 39);
        sparseIntArray.append(54, 40);
        sparseIntArray.append(39, 20);
        sparseIntArray.append(53, 36);
        sparseIntArray.append(28, 5);
        sparseIntArray.append(42, 91);
        sparseIntArray.append(50, 91);
        sparseIntArray.append(45, 91);
        sparseIntArray.append(22, 91);
        sparseIntArray.append(18, 91);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(5, 27);
        sparseIntArray.append(7, 30);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(4, 33);
        sparseIntArray.append(6, 2);
        sparseIntArray.append(1, 22);
        sparseIntArray.append(2, 21);
        sparseIntArray.append(56, 41);
        sparseIntArray.append(34, 42);
        sparseIntArray.append(17, 41);
        sparseIntArray.append(16, 42);
        sparseIntArray.append(71, 76);
        sparseIntArray.append(25, 61);
        sparseIntArray.append(27, 62);
        sparseIntArray.append(26, 63);
        sparseIntArray.append(60, 69);
        sparseIntArray.append(38, 70);
        sparseIntArray.append(12, 71);
        sparseIntArray.append(10, 72);
        sparseIntArray.append(11, 73);
        sparseIntArray.append(13, 74);
        sparseIntArray.append(9, 75);
    }

    /* renamed from: a */
    public final void m4953a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2394r.f8056e);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            SparseIntArray sparseIntArray = f7949p0;
            int i3 = sparseIntArray.get(index);
            switch (i3) {
                case 1:
                    this.f8006p = C2390n.m4959f(obtainStyledAttributes, index, this.f8006p);
                    break;
                case 2:
                    this.f7958I = obtainStyledAttributes.getDimensionPixelSize(index, this.f7958I);
                    break;
                case 3:
                    this.f8004o = C2390n.m4959f(obtainStyledAttributes, index, this.f8004o);
                    break;
                case 4:
                    this.f8002n = C2390n.m4959f(obtainStyledAttributes, index, this.f8002n);
                    break;
                case 5:
                    this.f8015y = obtainStyledAttributes.getString(index);
                    break;
                case 6:
                    this.f7952C = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7952C);
                    break;
                case Platform.AIX /* 7 */:
                    this.f7953D = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7953D);
                    break;
                case Platform.ANDROID /* 8 */:
                    this.f7959J = obtainStyledAttributes.getDimensionPixelSize(index, this.f7959J);
                    break;
                case Platform.GNU /* 9 */:
                    this.f8012v = C2390n.m4959f(obtainStyledAttributes, index, this.f8012v);
                    break;
                case 10:
                    this.f8011u = C2390n.m4959f(obtainStyledAttributes, index, this.f8011u);
                    break;
                case Platform.NETBSD /* 11 */:
                    this.f7965P = obtainStyledAttributes.getDimensionPixelSize(index, this.f7965P);
                    break;
                case 12:
                    this.f7966Q = obtainStyledAttributes.getDimensionPixelSize(index, this.f7966Q);
                    break;
                case 13:
                    this.f7962M = obtainStyledAttributes.getDimensionPixelSize(index, this.f7962M);
                    break;
                case 14:
                    this.f7964O = obtainStyledAttributes.getDimensionPixelSize(index, this.f7964O);
                    break;
                case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                    this.f7967R = obtainStyledAttributes.getDimensionPixelSize(index, this.f7967R);
                    break;
                case DLLCallback.DLL_FPTRS /* 16 */:
                    this.f7963N = obtainStyledAttributes.getDimensionPixelSize(index, this.f7963N);
                    break;
                case 17:
                    this.f7982d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7982d);
                    break;
                case 18:
                    this.f7984e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7984e);
                    break;
                case 19:
                    this.f7986f = obtainStyledAttributes.getFloat(index, this.f7986f);
                    break;
                case 20:
                    this.f8013w = obtainStyledAttributes.getFloat(index, this.f8013w);
                    break;
                case 21:
                    this.f7980c = obtainStyledAttributes.getLayoutDimension(index, this.f7980c);
                    break;
                case 22:
                    this.f7978b = obtainStyledAttributes.getLayoutDimension(index, this.f7978b);
                    break;
                case 23:
                    this.f7955F = obtainStyledAttributes.getDimensionPixelSize(index, this.f7955F);
                    break;
                case 24:
                    this.f7990h = C2390n.m4959f(obtainStyledAttributes, index, this.f7990h);
                    break;
                case 25:
                    this.f7992i = C2390n.m4959f(obtainStyledAttributes, index, this.f7992i);
                    break;
                case 26:
                    this.f7954E = obtainStyledAttributes.getInt(index, this.f7954E);
                    break;
                case 27:
                    this.f7956G = obtainStyledAttributes.getDimensionPixelSize(index, this.f7956G);
                    break;
                case 28:
                    this.f7994j = C2390n.m4959f(obtainStyledAttributes, index, this.f7994j);
                    break;
                case 29:
                    this.f7996k = C2390n.m4959f(obtainStyledAttributes, index, this.f7996k);
                    break;
                case 30:
                    this.f7960K = obtainStyledAttributes.getDimensionPixelSize(index, this.f7960K);
                    break;
                case 31:
                    this.f8009s = C2390n.m4959f(obtainStyledAttributes, index, this.f8009s);
                    break;
                case 32:
                    this.f8010t = C2390n.m4959f(obtainStyledAttributes, index, this.f8010t);
                    break;
                case 33:
                    this.f7957H = obtainStyledAttributes.getDimensionPixelSize(index, this.f7957H);
                    break;
                case 34:
                    this.f8000m = C2390n.m4959f(obtainStyledAttributes, index, this.f8000m);
                    break;
                case 35:
                    this.f7998l = C2390n.m4959f(obtainStyledAttributes, index, this.f7998l);
                    break;
                case 36:
                    this.f8014x = obtainStyledAttributes.getFloat(index, this.f8014x);
                    break;
                case 37:
                    this.f7970U = obtainStyledAttributes.getFloat(index, this.f7970U);
                    break;
                case 38:
                    this.f7969T = obtainStyledAttributes.getFloat(index, this.f7969T);
                    break;
                case 39:
                    this.f7971V = obtainStyledAttributes.getInt(index, this.f7971V);
                    break;
                case 40:
                    this.f7972W = obtainStyledAttributes.getInt(index, this.f7972W);
                    break;
                case 41:
                    C2390n.m4960g(this, obtainStyledAttributes, index, 0);
                    break;
                case 42:
                    C2390n.m4960g(this, obtainStyledAttributes, index, 1);
                    break;
                default:
                    switch (i3) {
                        case 61:
                            this.f8016z = C2390n.m4959f(obtainStyledAttributes, index, this.f8016z);
                            break;
                        case 62:
                            this.f7950A = obtainStyledAttributes.getDimensionPixelSize(index, this.f7950A);
                            break;
                        case 63:
                            this.f7951B = obtainStyledAttributes.getFloat(index, this.f7951B);
                            break;
                        default:
                            switch (i3) {
                                case 69:
                                    this.f7983d0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                    break;
                                case 70:
                                    this.f7985e0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                    break;
                                case 71:
                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                    break;
                                case 72:
                                    this.f7987f0 = obtainStyledAttributes.getInt(index, this.f7987f0);
                                    break;
                                case 73:
                                    this.f7989g0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f7989g0);
                                    break;
                                case 74:
                                    this.f7995j0 = obtainStyledAttributes.getString(index);
                                    break;
                                case 75:
                                    this.f8003n0 = obtainStyledAttributes.getBoolean(index, this.f8003n0);
                                    break;
                                case 76:
                                    this.f8005o0 = obtainStyledAttributes.getInt(index, this.f8005o0);
                                    break;
                                case 77:
                                    this.f8007q = C2390n.m4959f(obtainStyledAttributes, index, this.f8007q);
                                    break;
                                case 78:
                                    this.f8008r = C2390n.m4959f(obtainStyledAttributes, index, this.f8008r);
                                    break;
                                case 79:
                                    this.f7968S = obtainStyledAttributes.getDimensionPixelSize(index, this.f7968S);
                                    break;
                                case 80:
                                    this.f7961L = obtainStyledAttributes.getDimensionPixelSize(index, this.f7961L);
                                    break;
                                case 81:
                                    this.f7973X = obtainStyledAttributes.getInt(index, this.f7973X);
                                    break;
                                case 82:
                                    this.f7974Y = obtainStyledAttributes.getInt(index, this.f7974Y);
                                    break;
                                case 83:
                                    this.f7977a0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f7977a0);
                                    break;
                                case 84:
                                    this.f7975Z = obtainStyledAttributes.getDimensionPixelSize(index, this.f7975Z);
                                    break;
                                case 85:
                                    this.f7981c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f7981c0);
                                    break;
                                case 86:
                                    this.f7979b0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f7979b0);
                                    break;
                                case 87:
                                    this.f7999l0 = obtainStyledAttributes.getBoolean(index, this.f7999l0);
                                    break;
                                case 88:
                                    this.f8001m0 = obtainStyledAttributes.getBoolean(index, this.f8001m0);
                                    break;
                                case 89:
                                    this.f7997k0 = obtainStyledAttributes.getString(index);
                                    break;
                                case 90:
                                    this.f7988g = obtainStyledAttributes.getBoolean(index, this.f7988g);
                                    break;
                                case 91:
                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                    break;
                                default:
                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                    break;
                            }
                    }
            }
        }
        obtainStyledAttributes.recycle();
    }
}
