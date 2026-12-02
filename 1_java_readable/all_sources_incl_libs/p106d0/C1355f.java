package p106d0;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.jarvis.assistant.R;
import p019E2.C0197c;
import p070S2.AbstractC0730a;
import p102c1.AbstractC1186f;

/* renamed from: d0.f */
/* loaded from: classes.dex */
public final class C1355f extends AbstractC1186f {

    /* renamed from: c */
    public boolean f4964c;

    /* renamed from: d */
    public boolean f4965d;

    /* renamed from: e */
    public C0197c f4966e;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c0  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0197c m3256n(Context context) {
        int i;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Animation loadAnimation;
        C0197c c0197c;
        if (this.f4965d) {
            return this.f4966e;
        }
        C1348U c1348u = (C1348U) this.f4022a;
        boolean z2 = c1348u.f4913a == 2;
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1348u.f4915c;
        C1367r c1367r = abstractComponentCallbacksC1369t.f5021I;
        int i3 = c1367r == null ? 0 : c1367r.f5006f;
        if (!this.f4964c) {
            if (z2) {
                if (c1367r != null) {
                    i = c1367r.f5002b;
                    abstractComponentCallbacksC1369t.m3278N(0, 0, 0, 0);
                    viewGroup = abstractComponentCallbacksC1369t.f5017E;
                    C0197c c0197c2 = null;
                    if (viewGroup != null) {
                    }
                    viewGroup2 = abstractComponentCallbacksC1369t.f5017E;
                    if (viewGroup2 != null) {
                    }
                    if (i == 0) {
                    }
                    if (i != 0) {
                    }
                    this.f4966e = c0197c2;
                    this.f4965d = true;
                    return c0197c2;
                }
                i = 0;
                abstractComponentCallbacksC1369t.m3278N(0, 0, 0, 0);
                viewGroup = abstractComponentCallbacksC1369t.f5017E;
                C0197c c0197c22 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = abstractComponentCallbacksC1369t.f5017E;
                if (viewGroup2 != null) {
                }
                if (i == 0) {
                }
                if (i != 0) {
                }
                this.f4966e = c0197c22;
                this.f4965d = true;
                return c0197c22;
            }
            if (c1367r != null) {
                i = c1367r.f5003c;
                abstractComponentCallbacksC1369t.m3278N(0, 0, 0, 0);
                viewGroup = abstractComponentCallbacksC1369t.f5017E;
                C0197c c0197c222 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = abstractComponentCallbacksC1369t.f5017E;
                if (viewGroup2 != null) {
                }
                if (i == 0) {
                }
                if (i != 0) {
                }
                this.f4966e = c0197c222;
                this.f4965d = true;
                return c0197c222;
            }
            i = 0;
            abstractComponentCallbacksC1369t.m3278N(0, 0, 0, 0);
            viewGroup = abstractComponentCallbacksC1369t.f5017E;
            C0197c c0197c2222 = null;
            if (viewGroup != null) {
            }
            viewGroup2 = abstractComponentCallbacksC1369t.f5017E;
            if (viewGroup2 != null) {
            }
            if (i == 0) {
            }
            if (i != 0) {
            }
            this.f4966e = c0197c2222;
            this.f4965d = true;
            return c0197c2222;
        }
        if (!z2) {
            if (c1367r != null) {
                i = c1367r.f5005e;
                abstractComponentCallbacksC1369t.m3278N(0, 0, 0, 0);
                viewGroup = abstractComponentCallbacksC1369t.f5017E;
                C0197c c0197c22222 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = abstractComponentCallbacksC1369t.f5017E;
                if (viewGroup2 != null) {
                }
                if (i == 0) {
                }
                if (i != 0) {
                }
                this.f4966e = c0197c22222;
                this.f4965d = true;
                return c0197c22222;
            }
            i = 0;
            abstractComponentCallbacksC1369t.m3278N(0, 0, 0, 0);
            viewGroup = abstractComponentCallbacksC1369t.f5017E;
            C0197c c0197c222222 = null;
            if (viewGroup != null) {
            }
            viewGroup2 = abstractComponentCallbacksC1369t.f5017E;
            if (viewGroup2 != null) {
            }
            if (i == 0) {
            }
            if (i != 0) {
            }
            this.f4966e = c0197c222222;
            this.f4965d = true;
            return c0197c222222;
        }
        if (c1367r != null) {
            i = c1367r.f5004d;
            abstractComponentCallbacksC1369t.m3278N(0, 0, 0, 0);
            viewGroup = abstractComponentCallbacksC1369t.f5017E;
            C0197c c0197c2222222 = null;
            if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
                abstractComponentCallbacksC1369t.f5017E.setTag(R.id.visible_removing_fragment_view_tag, null);
            }
            viewGroup2 = abstractComponentCallbacksC1369t.f5017E;
            if (viewGroup2 != null || viewGroup2.getLayoutTransition() == null) {
                if (i == 0 && i3 != 0) {
                    i = i3 == 4097 ? i3 != 8194 ? i3 != 8197 ? i3 != 4099 ? i3 != 4100 ? -1 : z2 ? AbstractC0730a.m1570Q(context, android.R.attr.activityOpenEnterAnimation) : AbstractC0730a.m1570Q(context, android.R.attr.activityOpenExitAnimation) : z2 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit : z2 ? AbstractC0730a.m1570Q(context, android.R.attr.activityCloseEnterAnimation) : AbstractC0730a.m1570Q(context, android.R.attr.activityCloseExitAnimation) : z2 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit : z2 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                }
                if (i != 0) {
                    boolean equals = "anim".equals(context.getResources().getResourceTypeName(i));
                    try {
                        if (equals) {
                            try {
                                loadAnimation = AnimationUtils.loadAnimation(context, i);
                            } catch (Resources.NotFoundException e) {
                                throw e;
                            } catch (RuntimeException unused) {
                            }
                            if (loadAnimation != null) {
                                c0197c = new C0197c(loadAnimation);
                                c0197c2222222 = c0197c;
                            }
                        }
                        Animator loadAnimator = AnimatorInflater.loadAnimator(context, i);
                        if (loadAnimator != null) {
                            c0197c = new C0197c(loadAnimator);
                            c0197c2222222 = c0197c;
                        }
                    } catch (RuntimeException e3) {
                        if (equals) {
                            throw e3;
                        }
                        Animation loadAnimation2 = AnimationUtils.loadAnimation(context, i);
                        if (loadAnimation2 != null) {
                            c0197c2222222 = new C0197c(loadAnimation2);
                        }
                    }
                }
            }
            this.f4966e = c0197c2222222;
            this.f4965d = true;
            return c0197c2222222;
        }
        i = 0;
        abstractComponentCallbacksC1369t.m3278N(0, 0, 0, 0);
        viewGroup = abstractComponentCallbacksC1369t.f5017E;
        C0197c c0197c22222222 = null;
        if (viewGroup != null) {
            abstractComponentCallbacksC1369t.f5017E.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        viewGroup2 = abstractComponentCallbacksC1369t.f5017E;
        if (viewGroup2 != null) {
        }
        if (i == 0) {
            i = i3 == 4097 ? i3 != 8194 ? i3 != 8197 ? i3 != 4099 ? i3 != 4100 ? -1 : z2 ? AbstractC0730a.m1570Q(context, android.R.attr.activityOpenEnterAnimation) : AbstractC0730a.m1570Q(context, android.R.attr.activityOpenExitAnimation) : z2 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit : z2 ? AbstractC0730a.m1570Q(context, android.R.attr.activityCloseEnterAnimation) : AbstractC0730a.m1570Q(context, android.R.attr.activityCloseExitAnimation) : z2 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit : z2 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
        }
        if (i != 0) {
        }
        this.f4966e = c0197c22222222;
        this.f4965d = true;
        return c0197c22222222;
    }
}
