package p106d0;

import android.util.Log;
import com.sun.jna.Platform;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import p109e0.AbstractC1388d;

/* renamed from: d0.a */
/* loaded from: classes.dex */
public final class C1350a implements InterfaceC1335G {

    /* renamed from: a */
    public final ArrayList f4921a;

    /* renamed from: b */
    public int f4922b;

    /* renamed from: c */
    public int f4923c;

    /* renamed from: d */
    public int f4924d;

    /* renamed from: e */
    public int f4925e;

    /* renamed from: f */
    public int f4926f;

    /* renamed from: g */
    public boolean f4927g;

    /* renamed from: h */
    public String f4928h;

    /* renamed from: i */
    public int f4929i;

    /* renamed from: j */
    public CharSequence f4930j;

    /* renamed from: k */
    public int f4931k;

    /* renamed from: l */
    public CharSequence f4932l;

    /* renamed from: m */
    public ArrayList f4933m;

    /* renamed from: n */
    public ArrayList f4934n;

    /* renamed from: o */
    public boolean f4935o;

    /* renamed from: p */
    public final C1337I f4936p;

    /* renamed from: q */
    public boolean f4937q;

    /* renamed from: r */
    public int f4938r;

    public C1350a(C1337I c1337i) {
        c1337i.m3174D();
        C1371v c1371v = c1337i.f4854t;
        if (c1371v != null) {
            c1371v.f5061h.getClassLoader();
        }
        this.f4921a = new ArrayList();
        this.f4935o = false;
        this.f4938r = -1;
        this.f4936p = c1337i;
    }

    @Override // p106d0.InterfaceC1335G
    /* renamed from: a */
    public final boolean mo3166a(ArrayList arrayList, ArrayList arrayList2) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f4927g) {
            return true;
        }
        C1337I c1337i = this.f4936p;
        if (c1337i.f4838d == null) {
            c1337i.f4838d = new ArrayList();
        }
        c1337i.f4838d.add(this);
        return true;
    }

    /* renamed from: b */
    public final void m3248b(C1344P c1344p) {
        this.f4921a.add(c1344p);
        c1344p.f4898d = this.f4922b;
        c1344p.f4899e = this.f4923c;
        c1344p.f4900f = this.f4924d;
        c1344p.f4901g = this.f4925e;
    }

    /* renamed from: c */
    public final void m3249c(int i) {
        if (this.f4927g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.f4921a;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                C1344P c1344p = (C1344P) arrayList.get(i3);
                AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1344p.f4896b;
                if (abstractComponentCallbacksC1369t != null) {
                    abstractComponentCallbacksC1369t.f5049r += i;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Bump nesting of " + c1344p.f4896b + " to " + c1344p.f4896b.f5049r);
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public final int m3250d(boolean z2) {
        if (this.f4937q) {
            throw new IllegalStateException("commit already called");
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C1346S());
            m3252f("  ", printWriter, true);
            printWriter.close();
        }
        this.f4937q = true;
        boolean z3 = this.f4927g;
        C1337I c1337i = this.f4936p;
        if (z3) {
            this.f4938r = c1337i.f4843i.getAndIncrement();
        } else {
            this.f4938r = -1;
        }
        c1337i.m3217w(this, z2);
        return this.f4938r;
    }

    /* renamed from: e */
    public final void m3251e(int i, AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t, String str, int i3) {
        String str2 = abstractComponentCallbacksC1369t.f5024L;
        if (str2 != null) {
            AbstractC1388d.m3306c(abstractComponentCallbacksC1369t, str2);
        }
        Class<?> cls = abstractComponentCallbacksC1369t.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = abstractComponentCallbacksC1369t.f5056y;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + abstractComponentCallbacksC1369t + ": was " + abstractComponentCallbacksC1369t.f5056y + " now " + str);
            }
            abstractComponentCallbacksC1369t.f5056y = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + abstractComponentCallbacksC1369t + " with tag " + str + " to container view with no id");
            }
            int i4 = abstractComponentCallbacksC1369t.f5054w;
            if (i4 != 0 && i4 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + abstractComponentCallbacksC1369t + ": was " + abstractComponentCallbacksC1369t.f5054w + " now " + i);
            }
            abstractComponentCallbacksC1369t.f5054w = i;
            abstractComponentCallbacksC1369t.f5055x = i;
        }
        m3248b(new C1344P(i3, abstractComponentCallbacksC1369t));
        abstractComponentCallbacksC1369t.f5050s = this.f4936p;
    }

    /* renamed from: f */
    public final void m3252f(String str, PrintWriter printWriter, boolean z2) {
        String str2;
        if (z2) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f4928h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f4938r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f4937q);
            if (this.f4926f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f4926f));
            }
            if (this.f4922b != 0 || this.f4923c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f4922b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f4923c));
            }
            if (this.f4924d != 0 || this.f4925e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f4924d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f4925e));
            }
            if (this.f4929i != 0 || this.f4930j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f4929i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f4930j);
            }
            if (this.f4931k != 0 || this.f4932l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f4931k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f4932l);
            }
        }
        ArrayList arrayList = this.f4921a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C1344P c1344p = (C1344P) arrayList.get(i);
            switch (c1344p.f4895a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case Platform.AIX /* 7 */:
                    str2 = "ATTACH";
                    break;
                case Platform.ANDROID /* 8 */:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case Platform.GNU /* 9 */:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + c1344p.f4895a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(c1344p.f4896b);
            if (z2) {
                if (c1344p.f4898d != 0 || c1344p.f4899e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(c1344p.f4898d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(c1344p.f4899e));
                }
                if (c1344p.f4900f != 0 || c1344p.f4901g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(c1344p.f4900f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(c1344p.f4901g));
                }
            }
        }
    }

    /* renamed from: g */
    public final void m3253g(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        C1337I c1337i = abstractComponentCallbacksC1369t.f5050s;
        if (c1337i == null || c1337i == this.f4936p) {
            m3248b(new C1344P(4, abstractComponentCallbacksC1369t));
            return;
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + abstractComponentCallbacksC1369t.toString() + " is already attached to a FragmentManager.");
    }

    /* renamed from: h */
    public final void m3254h(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        C1337I c1337i = abstractComponentCallbacksC1369t.f5050s;
        if (c1337i == null || c1337i == this.f4936p) {
            m3248b(new C1344P(3, abstractComponentCallbacksC1369t));
            return;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + abstractComponentCallbacksC1369t.toString() + " is already attached to a FragmentManager.");
    }

    /* renamed from: i */
    public final void m3255i(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        C1337I c1337i = abstractComponentCallbacksC1369t.f5050s;
        if (c1337i == null || c1337i == this.f4936p) {
            m3248b(new C1344P(5, abstractComponentCallbacksC1369t));
            return;
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + abstractComponentCallbacksC1369t.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f4938r >= 0) {
            sb.append(" #");
            sb.append(this.f4938r);
        }
        if (this.f4928h != null) {
            sb.append(" ");
            sb.append(this.f4928h);
        }
        sb.append("}");
        return sb.toString();
    }
}
