package p001A0;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Log;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import p161s.C2021k;

/* renamed from: A0.b */
/* loaded from: classes.dex */
public final class C0002b {

    /* renamed from: a */
    public final C2021k f6a = new C2021k();

    /* renamed from: b */
    public final C2021k f7b = new C2021k();

    /* renamed from: a */
    public static C0002b m3a(Context context, int i) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (loadAnimator instanceof AnimatorSet) {
                return m4b(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return m4b(arrayList);
        } catch (Exception e) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i), e);
            return null;
        }
    }

    /* renamed from: b */
    public static C0002b m4b(ArrayList arrayList) {
        C0002b c0002b = new C0002b();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Animator animator = (Animator) arrayList.get(i);
            if (!(animator instanceof ObjectAnimator)) {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c0002b.f7b.put(objectAnimator.getPropertyName(), objectAnimator.getValues());
            String propertyName = objectAnimator.getPropertyName();
            long startDelay = objectAnimator.getStartDelay();
            long duration = objectAnimator.getDuration();
            TimeInterpolator interpolator = objectAnimator.getInterpolator();
            if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
                interpolator = AbstractC0001a.f3b;
            } else if (interpolator instanceof AccelerateInterpolator) {
                interpolator = AbstractC0001a.f4c;
            } else if (interpolator instanceof DecelerateInterpolator) {
                interpolator = AbstractC0001a.f5d;
            }
            C0003c c0003c = new C0003c();
            c0003c.f11d = 0;
            c0003c.f12e = 1;
            c0003c.f8a = startDelay;
            c0003c.f9b = duration;
            c0003c.f10c = interpolator;
            c0003c.f11d = objectAnimator.getRepeatCount();
            c0003c.f12e = objectAnimator.getRepeatMode();
            c0002b.f6a.put(propertyName, c0003c);
        }
        return c0002b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0002b) {
            return this.f6a.equals(((C0002b) obj).f6a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6a.hashCode();
    }

    public final String toString() {
        return "\n" + C0002b.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f6a + "}\n";
    }
}
