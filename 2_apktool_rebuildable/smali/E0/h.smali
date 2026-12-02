.class public final LE0/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LE0/h;->b:I

    iput-object p2, p0, LE0/h;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 17

    move-object/from16 v1, p0

    const-wide/16 v2, -0x1

    const/4 v0, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    iget v6, v1, LE0/h;->b:I

    packed-switch v6, :pswitch_data_0

    iget-object v0, v1, LE0/h;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/appcompat/widget/Toolbar;

    iget-object v0, v0, Landroidx/appcompat/widget/Toolbar;->b:Landroidx/appcompat/widget/ActionMenuView;

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/appcompat/widget/ActionMenuView;->u:Ln/k;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ln/k;->l()Z

    :cond_0
    return-void

    :pswitch_0
    iget-object v0, v1, LE0/h;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/appcompat/widget/SearchView$SearchAutoComplete;

    iget-boolean v2, v0, Landroidx/appcompat/widget/SearchView$SearchAutoComplete;->g:Z

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "input_method"

    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual {v2, v0, v5}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    iput-boolean v5, v0, Landroidx/appcompat/widget/SearchView$SearchAutoComplete;->g:Z

    :cond_1
    return-void

    :pswitch_1
    const/4 v0, 0x0

    iget-object v2, v1, LE0/h;->c:Ljava/lang/Object;

    check-cast v2, Ln/r0;

    iput-object v0, v2, Ln/r0;->m:LE0/h;

    invoke-virtual {v2}, Ln/r0;->drawableStateChanged()V

    return-void

    :pswitch_2
    iget-object v0, v1, LE0/h;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->D0()Z

    return-void

    :pswitch_3
    iget-object v2, v1, LE0/h;->c:Ljava/lang/Object;

    check-cast v2, Ll0/w;

    iget v3, v2, Ll0/w;->A:I

    iget-object v6, v2, Ll0/w;->z:Landroid/animation/ValueAnimator;

    if-eq v3, v4, :cond_2

    if-eq v3, v0, :cond_3

    goto :goto_0

    :cond_2
    invoke-virtual {v6}, Landroid/animation/ValueAnimator;->cancel()V

    :cond_3
    const/4 v3, 0x3

    iput v3, v2, Ll0/w;->A:I

    invoke-virtual {v6}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    new-array v0, v0, [F

    aput v2, v0, v5

    const/4 v2, 0x0

    aput v2, v0, v4

    invoke-virtual {v6, v0}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    const/16 v0, 0x1f4

    int-to-long v2, v0

    invoke-virtual {v6, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    invoke-virtual {v6}, Landroid/animation/ValueAnimator;->start()V

    :goto_0
    return-void

    :pswitch_4
    iget-object v0, v1, LE0/h;->c:Ljava/lang/Object;

    check-cast v0, Ld0/I;

    invoke-virtual {v0, v4}, Ld0/I;->y(Z)Z

    return-void

    :pswitch_5
    iget-object v0, v1, LE0/h;->c:Ljava/lang/Object;

    check-cast v0, Ld0/m;

    iget-object v2, v0, Ld0/m;->Y:Ld0/j;

    iget-object v0, v0, Ld0/m;->g0:Landroid/app/Dialog;

    invoke-virtual {v2, v0}, Ld0/j;->onDismiss(Landroid/content/DialogInterface;)V

    return-void

    :pswitch_6
    iget-object v0, v1, LE0/h;->c:Ljava/lang/Object;

    check-cast v0, Ld0/e;

    iget-object v2, v0, Ld0/e;->b:Landroid/view/ViewGroup;

    iget-object v3, v0, Ld0/e;->c:Landroid/view/View;

    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    iget-object v0, v0, Ld0/e;->d:Ld0/f;

    invoke-virtual {v0}, Lc1/f;->d()V

    return-void

    :pswitch_7
    iget-object v0, v1, LE0/h;->c:Ljava/lang/Object;

    check-cast v0, LY/e;

    invoke-virtual {v0, v5}, LY/e;->n(I)V

    return-void

    :pswitch_8
    iget-object v0, v1, LE0/h;->c:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v0, v0, Lcom/google/android/material/textfield/TextInputLayout;->d:LX0/n;

    iget-object v0, v0, LX0/n;->h:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/view/View;->performClick()Z

    invoke-virtual {v0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    return-void

    :pswitch_9
    iget-object v0, v1, LE0/h;->c:Ljava/lang/Object;

    check-cast v0, LV/g;

    iget-boolean v4, v0, LV/g;->p:Z

    if-nez v4, :cond_4

    goto/16 :goto_2

    :cond_4
    iget-boolean v4, v0, LV/g;->n:Z

    iget-object v6, v0, LV/g;->b:LV/a;

    if-eqz v4, :cond_5

    iput-boolean v5, v0, LV/g;->n:Z

    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v7

    iput-wide v7, v6, LV/a;->e:J

    iput-wide v2, v6, LV/a;->g:J

    iput-wide v7, v6, LV/a;->f:J

    const/high16 v2, 0x3f000000    # 0.5f

    iput v2, v6, LV/a;->h:F

    :cond_5
    iget-wide v2, v6, LV/a;->g:J

    const-wide/16 v7, 0x0

    cmp-long v2, v2, v7

    if-lez v2, :cond_6

    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v2

    iget-wide v9, v6, LV/a;->g:J

    iget v4, v6, LV/a;->i:I

    int-to-long v11, v4

    add-long/2addr v9, v11

    cmp-long v2, v2, v9

    if-lez v2, :cond_6

    goto :goto_1

    :cond_6
    invoke-virtual {v0}, LV/g;->e()Z

    move-result v2

    if-nez v2, :cond_7

    :goto_1
    iput-boolean v5, v0, LV/g;->p:Z

    goto :goto_2

    :cond_7
    iget-boolean v2, v0, LV/g;->o:Z

    iget-object v3, v0, LV/g;->d:Landroid/widget/ListView;

    if-eqz v2, :cond_8

    iput-boolean v5, v0, LV/g;->o:Z

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v11

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/4 v13, 0x3

    const/4 v14, 0x0

    move-wide v9, v11

    invoke-static/range {v9 .. v16}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v2

    invoke-virtual {v3, v2}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    invoke-virtual {v2}, Landroid/view/MotionEvent;->recycle()V

    :cond_8
    iget-wide v4, v6, LV/a;->f:J

    cmp-long v2, v4, v7

    if-eqz v2, :cond_9

    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v4

    invoke-virtual {v6, v4, v5}, LV/a;->a(J)F

    move-result v2

    const/high16 v7, -0x3f800000    # -4.0f

    mul-float/2addr v7, v2

    mul-float/2addr v7, v2

    const/high16 v8, 0x40800000    # 4.0f

    mul-float/2addr v2, v8

    add-float/2addr v2, v7

    iget-wide v7, v6, LV/a;->f:J

    sub-long v7, v4, v7

    iput-wide v4, v6, LV/a;->f:J

    long-to-float v4, v7

    mul-float/2addr v4, v2

    iget v2, v6, LV/a;->d:F

    mul-float/2addr v4, v2

    float-to-int v2, v4

    iget-object v0, v0, LV/g;->r:Ln/r0;

    invoke-virtual {v0, v2}, Landroid/widget/AbsListView;->scrollListBy(I)V

    sget-object v0, LP/P;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v3, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    :goto_2
    return-void

    :cond_9
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v2, "Cannot compute scroll delta before calling start()"

    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_a
    :goto_3
    :pswitch_a
    iget-object v0, v1, LE0/h;->c:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LF2/d;

    monitor-enter v4

    :try_start_0
    invoke-virtual {v4}, LF2/d;->c()LF2/a;

    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    monitor-exit v4

    if-nez v5, :cond_b

    return-void

    :cond_b
    iget-object v4, v5, LF2/a;->c:LF2/c;

    invoke-static {v4}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v1, LE0/h;->c:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, LF2/d;

    sget-object v0, LF2/d;->j:Ljava/util/logging/Logger;

    sget-object v7, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    invoke-virtual {v0, v7}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    move-result v7

    if-eqz v7, :cond_c

    iget-object v0, v4, LF2/c;->a:LF2/d;

    iget-object v0, v0, LF2/d;->a:LB/a;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v8

    const-string v0, "starting"

    invoke-static {v5, v4, v0}, La/a;->f(LF2/a;LF2/c;Ljava/lang/String;)V

    goto :goto_4

    :cond_c
    move-wide v8, v2

    :goto_4
    :try_start_1
    invoke-static {v6, v5}, LF2/d;->a(LF2/d;LF2/a;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v7, :cond_a

    iget-object v0, v4, LF2/c;->a:LF2/d;

    iget-object v0, v0, LF2/d;->a:LB/a;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v6

    sub-long/2addr v6, v8

    invoke-static {v6, v7}, La/a;->v(J)Ljava/lang/String;

    move-result-object v0

    const-string v6, "finished run in "

    invoke-virtual {v6, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v5, v4, v0}, La/a;->f(LF2/a;LF2/c;Ljava/lang/String;)V

    goto :goto_3

    :catchall_0
    move-exception v0

    move-object v2, v0

    :try_start_2
    iget-object v0, v6, LF2/d;->a:LB/a;

    iget-object v0, v0, LB/a;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/ThreadPoolExecutor;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    throw v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception v0

    if-eqz v7, :cond_d

    iget-object v2, v4, LF2/c;->a:LF2/d;

    iget-object v2, v2, LF2/d;->a:LB/a;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v2

    sub-long/2addr v2, v8

    invoke-static {v2, v3}, La/a;->v(J)Ljava/lang/String;

    move-result-object v2

    const-string v3, "failed a run in "

    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v5, v4, v2}, La/a;->f(LF2/a;LF2/c;Ljava/lang/String;)V

    :cond_d
    throw v0

    :catchall_2
    move-exception v0

    move-object v2, v0

    monitor-exit v4

    throw v2

    :pswitch_b
    iget-object v2, v1, LE0/h;->c:Ljava/lang/Object;

    check-cast v2, LE0/i;

    iput-boolean v5, v2, LE0/i;->c:Z

    iget-object v3, v2, LE0/i;->e:LB/b;

    check-cast v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    iget-object v4, v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M:LY/e;

    if-eqz v4, :cond_e

    invoke-virtual {v4}, LY/e;->f()Z

    move-result v4

    if-eqz v4, :cond_e

    iget v0, v2, LE0/i;->b:I

    invoke-virtual {v2, v0}, LE0/i;->a(I)V

    goto :goto_5

    :cond_e
    iget v4, v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->L:I

    if-ne v4, v0, :cond_f

    iget v0, v2, LE0/i;->b:I

    invoke-virtual {v3, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->I(I)V

    :cond_f
    :goto_5
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
