package p017E0;

import androidx.room.RoomSQLiteQuery;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.sun.jna.win32.DLLCallback;
import p049N.AbstractC0479h;
import p049N.C0478g;

/* renamed from: E0.c */
/* loaded from: classes.dex */
public final class C0176c {

    /* renamed from: a */
    public final boolean f649a;

    /* renamed from: b */
    public final Object f650b;

    public C0176c(C0478g c0478g, boolean z2) {
        this.f650b = c0478g;
        this.f649a = z2;
    }

    /* renamed from: a */
    public boolean m418a() {
        return this.f649a;
    }

    /* renamed from: b */
    public boolean m419b(CharSequence charSequence, int i) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            throw new IllegalArgumentException();
        }
        if (((C0478g) this.f650b) == null) {
            return m418a();
        }
        char c3 = 2;
        for (int i3 = 0; i3 < i && c3 == 2; i3++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i3));
            C0176c c0176c = AbstractC0479h.f1765a;
            if (directionality != 0) {
                if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                            break;
                        case DLLCallback.DLL_FPTRS /* 16 */:
                        case 17:
                            break;
                        default:
                            c3 = 2;
                            break;
                    }
                }
                c3 = 0;
            }
            c3 = 1;
        }
        if (c3 == 0) {
            return true;
        }
        if (c3 != 1) {
            return m418a();
        }
        return false;
    }

    public C0176c(BottomSheetBehavior bottomSheetBehavior, boolean z2) {
        this.f650b = bottomSheetBehavior;
        this.f649a = z2;
    }
}
