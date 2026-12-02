package p141n;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p004B.C0031a;
import p019E2.C0197c;
import p026G1.C0247h;
import p028H.AbstractC0272h;
import p028H.InterfaceC0271g;
import p051O.AbstractC0485e;
import p089Z.C0952j;
import p097b0.C1133b;
import p097b0.C1136e;
import p097b0.C1139h;
import p097b0.C1140i;
import p116g.AbstractC1399a;

/* renamed from: n.A */
/* loaded from: classes.dex */
public class C1761A {

    /* renamed from: d */
    public static final int[] f6165d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* renamed from: a */
    public final /* synthetic */ int f6166a = 2;

    /* renamed from: b */
    public View f6167b;

    /* renamed from: c */
    public Object f6168c;

    public /* synthetic */ C1761A() {
    }

    /* renamed from: a */
    public KeyListener m3999a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((C0197c) ((C0031a) this.f6168c).f95c).getClass();
        if (keyListener instanceof C1136e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new C1136e(keyListener);
    }

    /* renamed from: b */
    public void mo4000b(AttributeSet attributeSet, int i) {
        switch (this.f6166a) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.f6167b;
                C0247h m589t = C0247h.m589t(absSeekBar.getContext(), attributeSet, f6165d, i);
                Drawable m602m = m589t.m602m(0);
                if (m602m != null) {
                    if (m602m instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) m602m;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i3 = 0; i3 < numberOfFrames; i3++) {
                            Drawable m4003e = m4003e(animationDrawable.getFrame(i3), true);
                            m4003e.setLevel(10000);
                            animationDrawable2.addFrame(m4003e, animationDrawable.getDuration(i3));
                        }
                        animationDrawable2.setLevel(10000);
                        m602m = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(m602m);
                }
                Drawable m602m2 = m589t.m602m(1);
                if (m602m2 != null) {
                    absSeekBar.setProgressDrawable(m4003e(m602m2, false));
                }
                m589t.m610w();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.f6167b).getContext().obtainStyledAttributes(attributeSet, AbstractC1399a.f5111i, i, 0);
                try {
                    boolean z2 = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
                    obtainStyledAttributes.recycle();
                    m4002d(z2);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    /* renamed from: c */
    public C1133b m4001c(InputConnection inputConnection, EditorInfo editorInfo) {
        C0031a c0031a = (C0031a) this.f6168c;
        if (inputConnection == null) {
            c0031a.getClass();
            inputConnection = null;
        } else {
            C0197c c0197c = (C0197c) c0031a.f95c;
            c0197c.getClass();
            if (!(inputConnection instanceof C1133b)) {
                inputConnection = new C1133b((EditText) c0197c.f709c, inputConnection, editorInfo);
            }
        }
        return (C1133b) inputConnection;
    }

    /* renamed from: d */
    public void m4002d(boolean z2) {
        C1140i c1140i = (C1140i) ((C0197c) ((C0031a) this.f6168c).f95c).f710d;
        if (c1140i.f3938d != z2) {
            if (c1140i.f3937c != null) {
                C0952j m1965a = C0952j.m1965a();
                C1139h c1139h = c1140i.f3937c;
                m1965a.getClass();
                AbstractC0485e.m1095d("initCallback cannot be null", c1139h);
                ReentrantReadWriteLock reentrantReadWriteLock = m1965a.f3142a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    m1965a.f3143b.remove(c1139h);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            c1140i.f3938d = z2;
            if (z2) {
                C1140i.m2488a(c1140i.f3936b, C0952j.m1965a().m1966b());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public Drawable m4003e(Drawable drawable, boolean z2) {
        if (drawable instanceof InterfaceC0271g) {
            ((AbstractC0272h) ((InterfaceC0271g) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i = 0; i < numberOfLayers; i++) {
                    int id = layerDrawable.getId(i);
                    drawableArr[i] = m4003e(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i3 = 0; i3 < numberOfLayers; i3++) {
                    layerDrawable2.setId(i3, layerDrawable.getId(i3));
                    layerDrawable2.setLayerGravity(i3, layerDrawable.getLayerGravity(i3));
                    layerDrawable2.setLayerWidth(i3, layerDrawable.getLayerWidth(i3));
                    layerDrawable2.setLayerHeight(i3, layerDrawable.getLayerHeight(i3));
                    layerDrawable2.setLayerInsetLeft(i3, layerDrawable.getLayerInsetLeft(i3));
                    layerDrawable2.setLayerInsetRight(i3, layerDrawable.getLayerInsetRight(i3));
                    layerDrawable2.setLayerInsetTop(i3, layerDrawable.getLayerInsetTop(i3));
                    layerDrawable2.setLayerInsetBottom(i3, layerDrawable.getLayerInsetBottom(i3));
                    layerDrawable2.setLayerInsetStart(i3, layerDrawable.getLayerInsetStart(i3));
                    layerDrawable2.setLayerInsetEnd(i3, layerDrawable.getLayerInsetEnd(i3));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.f6168c) == null) {
                    this.f6168c = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z2 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    public C1761A(AbsSeekBar absSeekBar) {
        this.f6167b = absSeekBar;
    }

    public C1761A(EditText editText) {
        this.f6167b = editText;
        this.f6168c = new C0031a(editText);
    }
}
