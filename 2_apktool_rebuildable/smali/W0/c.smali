.class public final LW0/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 8

    const/4 v0, 0x2

    const/4 v1, 0x0

    iget v2, p1, Landroid/os/Message;->what:I

    const/4 v3, 0x1

    if-eqz v2, :cond_5

    if-eq v2, v3, :cond_0

    return v1

    :cond_0
    iget-object v2, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v2, LW0/i;

    iget p1, p1, Landroid/os/Message;->arg1:I

    iget-object v4, v2, LW0/i;->u:Landroid/view/accessibility/AccessibilityManager;

    if-nez v4, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v4, v3}, Landroid/view/accessibility/AccessibilityManager;->getEnabledAccessibilityServiceList(I)Ljava/util/List;

    move-result-object v4

    if-eqz v4, :cond_4

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_4

    :goto_0
    iget-object v4, v2, LW0/i;->i:LW0/h;

    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    move-result v5

    if-nez v5, :cond_4

    invoke-virtual {v4}, LW0/h;->getAnimationMode()I

    move-result v5

    if-ne v5, v3, :cond_2

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    iget-object v4, v2, LW0/i;->d:Landroid/animation/TimeInterpolator;

    invoke-virtual {v0, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    new-instance v4, LW0/b;

    invoke-direct {v4, v2, v1, v1}, LW0/b;-><init>(LW0/i;IB)V

    invoke-virtual {v0, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    iget v4, v2, LW0/i;->b:I

    int-to-long v4, v4

    invoke-virtual {v0, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    new-instance v4, LW0/a;

    invoke-direct {v4, v2, p1, v1}, LW0/a;-><init>(LW0/i;II)V

    invoke-virtual {v0, v4}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    goto :goto_1

    :cond_2
    new-instance v5, Landroid/animation/ValueAnimator;

    invoke-direct {v5}, Landroid/animation/ValueAnimator;-><init>()V

    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    move-result v6

    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v4

    instance-of v7, v4, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v7, :cond_3

    check-cast v4, Landroid/view/ViewGroup$MarginLayoutParams;

    iget v4, v4, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int/2addr v6, v4

    :cond_3
    filled-new-array {v1, v6}, [I

    move-result-object v4

    invoke-virtual {v5, v4}, Landroid/animation/ValueAnimator;->setIntValues([I)V

    iget-object v4, v2, LW0/i;->e:Landroid/animation/TimeInterpolator;

    invoke-virtual {v5, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget v4, v2, LW0/i;->c:I

    int-to-long v6, v4

    invoke-virtual {v5, v6, v7}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    new-instance v4, LW0/a;

    invoke-direct {v4, v2, p1, v0}, LW0/a;-><init>(LW0/i;II)V

    invoke-virtual {v5, v4}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    new-instance p1, LW0/b;

    const/4 v0, 0x3

    invoke-direct {p1, v2, v0, v1}, LW0/b;-><init>(LW0/i;IB)V

    invoke-virtual {v5, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    invoke-virtual {v5}, Landroid/animation/ValueAnimator;->start()V

    goto :goto_1

    :cond_4
    invoke-virtual {v2}, LW0/i;->c()V

    :goto_1
    return v3

    :cond_5
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, LW0/i;

    iget-object v2, p1, LW0/i;->i:LW0/h;

    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    if-nez v4, :cond_a

    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v4

    instance-of v5, v4, LB/e;

    if-eqz v5, :cond_8

    check-cast v4, LB/e;

    new-instance v5, Lcom/google/android/material/snackbar/BaseTransientBottomBar$Behavior;

    invoke-direct {v5}, Lcom/google/android/material/snackbar/BaseTransientBottomBar$Behavior;-><init>()V

    iget-object v6, v5, Lcom/google/android/material/snackbar/BaseTransientBottomBar$Behavior;->i:LB/a;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v7, p1, LW0/i;->v:LW0/f;

    iput-object v7, v6, LB/a;->c:Ljava/lang/Object;

    new-instance v6, LW0/e;

    invoke-direct {v6, p1}, LW0/e;-><init>(LW0/i;)V

    iput-object v6, v5, Lcom/google/android/material/behavior/SwipeDismissBehavior;->b:LW0/e;

    iget-object v6, v4, LB/e;->a:LB/b;

    if-eq v6, v5, :cond_7

    if-eqz v6, :cond_6

    invoke-virtual {v6}, LB/b;->i()V

    :cond_6
    iput-object v5, v4, LB/e;->a:LB/b;

    iput-boolean v3, v4, LB/e;->b:Z

    :cond_7
    invoke-virtual {p1}, LW0/i;->b()Landroid/view/View;

    move-result-object v5

    if-nez v5, :cond_8

    const/16 v5, 0x50

    iput v5, v4, LB/e;->g:I

    :cond_8
    iput-boolean v3, v2, LW0/h;->l:Z

    iget-object v4, p1, LW0/i;->g:Landroid/view/ViewGroup;

    invoke-virtual {v4, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iput-boolean v1, v2, LW0/h;->l:Z

    invoke-virtual {p1}, LW0/i;->b()Landroid/view/View;

    move-result-object v5

    if-nez v5, :cond_9

    goto :goto_2

    :cond_9
    new-array v1, v0, [I

    invoke-virtual {p1}, LW0/i;->b()Landroid/view/View;

    move-result-object v5

    invoke-virtual {v5, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    aget v1, v1, v3

    new-array v0, v0, [I

    invoke-virtual {v4, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    aget v0, v0, v3

    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    move-result v4

    add-int/2addr v4, v0

    sub-int v1, v4, v1

    :goto_2
    iput v1, p1, LW0/i;->q:I

    invoke-virtual {p1}, LW0/i;->f()V

    const/4 v0, 0x4

    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    :cond_a
    sget-object v0, LP/P;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v2}, Landroid/view/View;->isLaidOut()Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-virtual {p1}, LW0/i;->e()V

    goto :goto_3

    :cond_b
    iput-boolean v3, p1, LW0/i;->t:Z

    :goto_3
    return v3

    nop

    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method
