package p165t0;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.jarvis.assistant.R;
import java.util.HashMap;

/* renamed from: t0.g */
/* loaded from: classes.dex */
public final class C2080g extends AbstractC2085l {

    /* renamed from: C */
    public static final String[] f6940C = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: B */
    public final int f6941B;

    public C2080g(int i) {
        this();
        this.f6941B = i;
    }

    /* renamed from: I */
    public static void m4365I(C2093t c2093t) {
        int visibility = c2093t.f6990b.getVisibility();
        HashMap hashMap = c2093t.f6989a;
        hashMap.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = c2093t.f6990b;
        hashMap.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        hashMap.put("android:visibility:screenLocation", iArr);
    }

    /* renamed from: K */
    public static float m4366K(C2093t c2093t, float f3) {
        Float f4;
        return (c2093t == null || (f4 = (Float) c2093t.f6989a.get("android:fade:transitionAlpha")) == null) ? f3 : f4.floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2073F m4367L(C2093t c2093t, C2093t c2093t2) {
        C2073F c2073f = new C2073F();
        c2073f.f6912a = false;
        c2073f.f6913b = false;
        if (c2093t != null) {
            HashMap hashMap = c2093t.f6989a;
            if (hashMap.containsKey("android:visibility:visibility")) {
                c2073f.f6914c = ((Integer) hashMap.get("android:visibility:visibility")).intValue();
                c2073f.f6916e = (ViewGroup) hashMap.get("android:visibility:parent");
                if (c2093t2 != null) {
                    HashMap hashMap2 = c2093t2.f6989a;
                    if (hashMap2.containsKey("android:visibility:visibility")) {
                        c2073f.f6915d = ((Integer) hashMap2.get("android:visibility:visibility")).intValue();
                        c2073f.f6917f = (ViewGroup) hashMap2.get("android:visibility:parent");
                        if (c2093t == null && c2093t2 != null) {
                            int i = c2073f.f6914c;
                            int i3 = c2073f.f6915d;
                            if (i == i3 && c2073f.f6916e == c2073f.f6917f) {
                                return c2073f;
                            }
                            if (i != i3) {
                                if (i == 0) {
                                    c2073f.f6913b = false;
                                    c2073f.f6912a = true;
                                } else if (i3 == 0) {
                                    c2073f.f6913b = true;
                                    c2073f.f6912a = true;
                                }
                            } else if (c2073f.f6917f == null) {
                                c2073f.f6913b = false;
                                c2073f.f6912a = true;
                            } else if (c2073f.f6916e == null) {
                                c2073f.f6913b = true;
                                c2073f.f6912a = true;
                            }
                        } else if (c2093t != null && c2073f.f6915d == 0) {
                            c2073f.f6913b = true;
                            c2073f.f6912a = true;
                        } else if (c2093t2 == null && c2073f.f6914c == 0) {
                            c2073f.f6913b = false;
                            c2073f.f6912a = true;
                        }
                        return c2073f;
                    }
                }
                c2073f.f6915d = -1;
                c2073f.f6917f = null;
                if (c2093t == null) {
                }
                if (c2093t != null) {
                }
                if (c2093t2 == null) {
                    c2073f.f6913b = false;
                    c2073f.f6912a = true;
                }
                return c2073f;
            }
        }
        c2073f.f6914c = -1;
        c2073f.f6916e = null;
        if (c2093t2 != null) {
        }
        c2073f.f6915d = -1;
        c2073f.f6917f = null;
        if (c2093t == null) {
        }
        if (c2093t != null) {
        }
        if (c2093t2 == null) {
        }
        return c2073f;
    }

    /* renamed from: J */
    public final ObjectAnimator m4368J(View view, float f3, float f4) {
        if (f3 == f4) {
            return null;
        }
        AbstractC2095v.f6992a.mo4335c(view, f3);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, AbstractC2095v.f6993b, f4);
        C2079f c2079f = new C2079f(view);
        ofFloat.addListener(c2079f);
        m4381o().m4375a(c2079f);
        return ofFloat;
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: d */
    public final void mo4352d(C2093t c2093t) {
        m4365I(c2093t);
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: g */
    public final void mo4354g(C2093t c2093t) {
        m4365I(c2093t);
        View view = c2093t.f6990b;
        Float f3 = (Float) view.getTag(R.id.transition_pause_alpha);
        if (f3 == null) {
            f3 = view.getVisibility() == 0 ? Float.valueOf(AbstractC2095v.f6992a.mo4334b(view)) : Float.valueOf(0.0f);
        }
        c2093t.f6989a.put("android:fade:transitionAlpha", f3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        if (m4367L(m4380n(r3, false), m4382r(r3, false)).f6912a != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d1  */
    @Override // p165t0.AbstractC2085l
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator mo4362k(FrameLayout frameLayout, C2093t c2093t, C2093t c2093t2) {
        boolean z2;
        View view;
        int i;
        View view2;
        View view3;
        ViewGroup viewGroup;
        int i3;
        Bitmap bitmap;
        int i4 = this.f6941B;
        C2073F m4367L = m4367L(c2093t, c2093t2);
        if (!m4367L.f6912a || (m4367L.f6916e == null && m4367L.f6917f == null)) {
            return null;
        }
        boolean z3 = false;
        if (m4367L.f6913b) {
            if ((i4 & 1) == 1 && c2093t2 != null) {
                View view4 = c2093t2.f6990b;
                if (c2093t == null) {
                    View view5 = (View) view4.getParent();
                }
                AbstractC2095v.f6992a.getClass();
                return m4368J(view4, m4366K(c2093t, 0.0f), 1.0f);
            }
            return null;
        }
        int i5 = m4367L.f6915d;
        if ((i4 & 2) == 2 && c2093t != null) {
            View view6 = c2093t2 != null ? c2093t2.f6990b : null;
            View view7 = c2093t.f6990b;
            View view8 = (View) view7.getTag(R.id.save_overlay_view);
            if (view8 != null) {
                i = i5;
                z3 = true;
                view3 = null;
            } else {
                if (view6 == null || view6.getParent() == null) {
                    if (view6 != null) {
                        z2 = false;
                        view = null;
                        if (z2) {
                            if (view7.getParent() == null) {
                                i = i5;
                                view3 = view;
                                view8 = view7;
                            } else if (view7.getParent() instanceof View) {
                                View view9 = (View) view7.getParent();
                                if (m4367L(m4382r(view9, true), m4380n(view9, true)).f6912a) {
                                    i = i5;
                                    view2 = view;
                                    int id = view9.getId();
                                    if (view9.getParent() == null && id != -1) {
                                        frameLayout.findViewById(id);
                                    }
                                    view8 = view6;
                                    view3 = view2;
                                    z3 = false;
                                } else {
                                    boolean z4 = AbstractC2092s.f6988a;
                                    Matrix matrix = new Matrix();
                                    matrix.setTranslate(-view9.getScrollX(), -view9.getScrollY());
                                    C2069B c2069b = AbstractC2095v.f6992a;
                                    c2069b.mo4332f(view7, matrix);
                                    c2069b.mo4333g(frameLayout, matrix);
                                    RectF rectF = new RectF(0.0f, 0.0f, view7.getWidth(), view7.getHeight());
                                    matrix.mapRect(rectF);
                                    int round = Math.round(rectF.left);
                                    int round2 = Math.round(rectF.top);
                                    int round3 = Math.round(rectF.right);
                                    int round4 = Math.round(rectF.bottom);
                                    ImageView imageView = new ImageView(view7.getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                    boolean isAttachedToWindow = view7.isAttachedToWindow();
                                    boolean z5 = frameLayout != null && frameLayout.isAttachedToWindow();
                                    if (isAttachedToWindow) {
                                        view2 = view;
                                        viewGroup = null;
                                        i3 = 0;
                                    } else if (z5) {
                                        ViewGroup viewGroup2 = (ViewGroup) view7.getParent();
                                        int indexOfChild = viewGroup2.indexOfChild(view7);
                                        frameLayout.getOverlay().add(view7);
                                        viewGroup = viewGroup2;
                                        view2 = view;
                                        i3 = indexOfChild;
                                    } else {
                                        i = i5;
                                        view2 = view;
                                        bitmap = null;
                                        if (bitmap != null) {
                                            imageView.setImageBitmap(bitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(round3 - round, 1073741824), View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824));
                                        imageView.layout(round, round2, round3, round4);
                                        view8 = imageView;
                                        view3 = view2;
                                        z3 = false;
                                    }
                                    i = i5;
                                    int round5 = Math.round(rectF.width());
                                    int round6 = Math.round(rectF.height());
                                    if (round5 <= 0 || round6 <= 0) {
                                        bitmap = null;
                                    } else {
                                        float min = Math.min(1.0f, 1048576.0f / (round5 * round6));
                                        int round7 = Math.round(round5 * min);
                                        int round8 = Math.round(round6 * min);
                                        matrix.postTranslate(-rectF.left, -rectF.top);
                                        matrix.postScale(min, min);
                                        if (AbstractC2092s.f6988a) {
                                            Picture picture = new Picture();
                                            Canvas beginRecording = picture.beginRecording(round7, round8);
                                            beginRecording.concat(matrix);
                                            view7.draw(beginRecording);
                                            picture.endRecording();
                                            bitmap = AbstractC2091r.m4387a(picture);
                                        } else {
                                            bitmap = Bitmap.createBitmap(round7, round8, Bitmap.Config.ARGB_8888);
                                            Canvas canvas = new Canvas(bitmap);
                                            canvas.concat(matrix);
                                            view7.draw(canvas);
                                        }
                                    }
                                    if (!isAttachedToWindow) {
                                        frameLayout.getOverlay().remove(view7);
                                        viewGroup.addView(view7, i3);
                                    }
                                    if (bitmap != null) {
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(round3 - round, 1073741824), View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824));
                                    imageView.layout(round, round2, round3, round4);
                                    view8 = imageView;
                                    view3 = view2;
                                    z3 = false;
                                }
                            }
                        }
                        i = i5;
                        view2 = view;
                        view8 = view6;
                        view3 = view2;
                        z3 = false;
                    }
                } else if (i5 == 4 || view7 == view6) {
                    view = view6;
                    z2 = false;
                    view6 = null;
                    if (z2) {
                    }
                    i = i5;
                    view2 = view;
                    view8 = view6;
                    view3 = view2;
                    z3 = false;
                }
                z2 = true;
                view6 = null;
                view = null;
                if (z2) {
                }
                i = i5;
                view2 = view;
                view8 = view6;
                view3 = view2;
                z3 = false;
            }
            if (view8 != null) {
                if (!z3) {
                    int[] iArr = (int[]) c2093t.f6989a.get("android:visibility:screenLocation");
                    int i6 = iArr[0];
                    int i7 = iArr[1];
                    int[] iArr2 = new int[2];
                    frameLayout.getLocationOnScreen(iArr2);
                    view8.offsetLeftAndRight((i6 - iArr2[0]) - view8.getLeft());
                    view8.offsetTopAndBottom((i7 - iArr2[1]) - view8.getTop());
                    frameLayout.getOverlay().add(view8);
                }
                C2069B c2069b2 = AbstractC2095v.f6992a;
                c2069b2.getClass();
                ObjectAnimator m4368J = m4368J(view8, m4366K(c2093t, 1.0f), 0.0f);
                if (m4368J == null) {
                    c2069b2.mo4335c(view8, m4366K(c2093t2, 1.0f));
                }
                if (z3) {
                    return m4368J;
                }
                if (m4368J == null) {
                    frameLayout.getOverlay().remove(view8);
                    return m4368J;
                }
                view7.setTag(R.id.save_overlay_view, view8);
                C2072E c2072e = new C2072E(this, frameLayout, view8, view7);
                m4368J.addListener(c2072e);
                m4368J.addPauseListener(c2072e);
                m4381o().m4375a(c2072e);
                return m4368J;
            }
            if (view3 != null) {
                int visibility = view3.getVisibility();
                AbstractC2095v.m4391b(view3, 0);
                C2069B c2069b3 = AbstractC2095v.f6992a;
                c2069b3.getClass();
                ObjectAnimator m4368J2 = m4368J(view3, m4366K(c2093t, 1.0f), 0.0f);
                if (m4368J2 == null) {
                    c2069b3.mo4335c(view3, m4366K(c2093t2, 1.0f));
                }
                if (m4368J2 != null) {
                    C2071D c2071d = new C2071D(view3, i);
                    m4368J2.addListener(c2071d);
                    m4381o().m4375a(c2071d);
                } else {
                    AbstractC2095v.m4391b(view3, visibility);
                }
                return m4368J2;
            }
        }
        return null;
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: q */
    public final String[] mo4363q() {
        return f6940C;
    }

    @Override // p165t0.AbstractC2085l
    /* renamed from: s */
    public final boolean mo4369s(C2093t c2093t, C2093t c2093t2) {
        if (c2093t == null && c2093t2 == null) {
            return false;
        }
        if (c2093t != null && c2093t2 != null && c2093t2.f6989a.containsKey("android:visibility:visibility") != c2093t.f6989a.containsKey("android:visibility:visibility")) {
            return false;
        }
        C2073F m4367L = m4367L(c2093t, c2093t2);
        if (m4367L.f6912a) {
            return m4367L.f6914c == 0 || m4367L.f6915d == 0;
        }
        return false;
    }

    public C2080g() {
        this.f6941B = 3;
    }
}
