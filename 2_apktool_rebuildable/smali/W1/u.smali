.class public final LW1/u;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

.field public c:Lkotlin/jvm/internal/s;

.field public d:Lkotlin/jvm/internal/t;

.field public e:I

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:LW1/A;


# direct methods
.method public constructor <init>(LW1/A;Lb2/d;Ljava/lang/String;)V
    .locals 0

    iput-object p3, p0, LW1/u;->f:Ljava/lang/String;

    iput-object p1, p0, LW1/u;->g:LW1/A;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance p1, LW1/u;

    iget-object v0, p0, LW1/u;->f:Ljava/lang/String;

    iget-object v1, p0, LW1/u;->g:LW1/A;

    invoke-direct {p1, v1, p2, v0}, LW1/u;-><init>(LW1/A;Lb2/d;Ljava/lang/String;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LW1/u;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LW1/u;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LW1/u;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    move-object/from16 v0, p0

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, LW1/u;->e:I

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    if-ne v2, v3, :cond_0

    iget-object v1, v0, LW1/u;->d:Lkotlin/jvm/internal/t;

    iget-object v2, v0, LW1/u;->c:Lkotlin/jvm/internal/s;

    iget-object v3, v0, LW1/u;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v4, v3

    move-object/from16 v3, p1

    goto/16 :goto_2

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-nez v2, :cond_2

    new-instance v1, LW1/e;

    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v5, 0x0

    const-string v6, "Accessibility Service is not running."

    const/16 v10, 0xc

    move-object v4, v1

    invoke-direct/range {v4 .. v10}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v1

    :cond_2
    sget-object v4, LB1/n;->a:LB1/n;

    iget-object v5, v0, LW1/u;->f:Ljava/lang/String;

    const-string v6, "instagram-bulk-unlike"

    invoke-virtual {v4, v5, v6}, LB1/n;->b(Ljava/lang/String;Ljava/lang/String;)LB1/e;

    move-result-object v10

    iget-object v4, v10, LB1/e;->d:LB1/h;

    sget-object v5, LB1/h;->c:LB1/h;

    if-ne v4, v5, :cond_13

    iget-object v4, v0, LW1/u;->f:Ljava/lang/String;

    const-string v5, "instagram"

    invoke-static {v4, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-eqz v4, :cond_13

    iget-object v4, v0, LW1/u;->f:Ljava/lang/String;

    const-string v6, "unlike"

    invoke-static {v4, v6, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-nez v4, :cond_3

    goto/16 :goto_6

    :cond_3
    iget-object v4, v0, LW1/u;->f:Ljava/lang/String;

    const-string v6, "reel"

    invoke-static {v4, v6, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-eqz v4, :cond_4

    :goto_0
    move-object v9, v6

    goto :goto_1

    :cond_4
    iget-object v4, v0, LW1/u;->f:Ljava/lang/String;

    const-string v6, "post"

    invoke-static {v4, v6, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-eqz v4, :cond_5

    goto :goto_0

    :cond_5
    const/4 v4, 0x0

    move-object v9, v4

    :goto_1
    invoke-virtual {v2}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v4

    if-eqz v4, :cond_12

    invoke-virtual {v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v6

    if-eqz v6, :cond_12

    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_12

    invoke-static {v6, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-ne v5, v3, :cond_12

    iget-object v5, v0, LW1/u;->g:LW1/A;

    iget-object v5, v5, LW1/A;->a:LU0/e;

    invoke-virtual {v5, v4}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_6

    goto/16 :goto_5

    :cond_6
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_7
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_11

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LW1/f;

    invoke-virtual {v7}, LW1/f;->f()Ljava/lang/String;

    move-result-object v7

    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v11, "ROOT"

    const-string v12, "toLowerCase(...)"

    invoke-static {v8, v11, v7, v8, v12}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "posts you\'ve liked"

    const/4 v11, 0x0

    invoke-static {v7, v8, v11}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_8

    const-string v8, "posts you liked"

    invoke-static {v7, v8, v11}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_8

    const-string v8, "liked posts"

    invoke-static {v7, v8, v11}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_8

    const-string v8, "liked reels"

    invoke-static {v7, v8, v11}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_8

    const-string v8, "likes"

    invoke-virtual {v7, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_7

    :cond_8
    sget-object v6, LB1/n;->a:LB1/n;

    const-string v7, "Open Instagram"

    const-string v8, "Instagram is confirmed in the foreground"

    invoke-virtual {v6, v7, v8, v3}, LB1/n;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    const-string v7, "Navigate to liked content"

    const-string v8, "An identifiable liked-items list is visible"

    invoke-virtual {v6, v7, v8, v3}, LB1/n;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_9

    goto/16 :goto_4

    :cond_9
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_a
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_10

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LW1/f;

    iget-boolean v8, v7, LW1/f;->g:Z

    if-eqz v8, :cond_a

    invoke-virtual {v7}, LW1/f;->f()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    const-string v8, "Unlike"

    invoke-static {v7, v8, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v7

    if-eqz v7, :cond_a

    new-instance v11, Lkotlin/jvm/internal/s;

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    new-instance v13, Lkotlin/jvm/internal/s;

    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    new-instance v14, Lkotlin/jvm/internal/t;

    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    sget-object v15, LB1/n;->a:LB1/n;

    sget-object v4, LB1/g;->c:LB1/g;

    invoke-virtual {v15, v4}, LB1/n;->x(LB1/g;)V

    const-string v18, "Navigate to liked content"

    const-string v19, "Observe and process matching items"

    const-string v16, "Understand goal"

    const-string v17, "Open Instagram"

    const-string v20, "Scroll and wait for more items"

    const-string v21, "Verify list end and results"

    filled-new-array/range {v16 .. v21}, [Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    invoke-virtual {v15, v4}, LB1/n;->r(Ljava/util/List;)V

    new-instance v12, LW1/t;

    iget-object v8, v0, LW1/u;->g:LW1/A;

    const/16 v16, 0x0

    move-object v4, v12

    move-object v5, v14

    move-object v6, v13

    move-object v7, v2

    move-object/from16 v22, v12

    move-object/from16 v12, v16

    invoke-direct/range {v4 .. v12}, LW1/t;-><init>(Lkotlin/jvm/internal/t;Lkotlin/jvm/internal/s;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;LW1/A;Ljava/lang/String;LB1/e;Lkotlin/jvm/internal/s;Lb2/d;)V

    iput-object v2, v0, LW1/u;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object v13, v0, LW1/u;->c:Lkotlin/jvm/internal/s;

    iput-object v14, v0, LW1/u;->d:Lkotlin/jvm/internal/t;

    iput v3, v0, LW1/u;->e:I

    const/16 v3, 0x190

    move-object/from16 v4, v22

    invoke-virtual {v15, v3, v4, v0}, LB1/n;->w(ILk2/q;Ld2/c;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v1, :cond_b

    return-object v1

    :cond_b
    move-object v4, v2

    move-object v2, v13

    move-object v1, v14

    :goto_2
    check-cast v3, LB1/f;

    iget-object v1, v1, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    check-cast v1, LW1/e;

    if-nez v1, :cond_f

    iget-boolean v1, v3, LB1/f;->c:Z

    if-eqz v1, :cond_c

    new-instance v1, LW1/e;

    iget v2, v2, Lkotlin/jvm/internal/s;->b:I

    const-string v3, "Instagram bulk unlike was cancelled after verifying "

    const-string v4, " item(s)."

    invoke-static {v2, v3, v4}, LC1/a;->k(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v6, 0x0

    const/16 v11, 0xc

    move-object v5, v1

    invoke-direct/range {v5 .. v11}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    goto :goto_3

    :cond_c
    iget-boolean v1, v3, LB1/f;->b:Z

    if-eqz v1, :cond_d

    new-instance v1, LW1/e;

    iget v2, v2, Lkotlin/jvm/internal/s;->b:I

    const-string v3, "Stopped at the Instagram processing safety limit after verifying "

    const-string v5, " item(s); the list may contain more."

    invoke-static {v2, v3, v5}, LC1/a;->k(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iget-object v2, v0, LW1/u;->g:LW1/A;

    iget-object v2, v2, LW1/A;->a:LU0/e;

    invoke-virtual {v4}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v3

    invoke-virtual {v2, v3}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {v4}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v3

    invoke-static {v3, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v8

    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v6, 0x0

    const/4 v9, 0x0

    const/16 v11, 0x8

    move-object v5, v1

    invoke-direct/range {v5 .. v11}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    goto :goto_3

    :cond_d
    new-instance v1, LW1/e;

    iget-object v2, v3, LB1/f;->d:Ljava/lang/String;

    if-nez v2, :cond_e

    const-string v2, "Instagram processing stopped without verified completion."

    :cond_e
    move-object v14, v2

    iget-object v2, v0, LW1/u;->g:LW1/A;

    iget-object v2, v2, LW1/A;->a:LU0/e;

    invoke-virtual {v4}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v3

    invoke-virtual {v2, v3}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {v4}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v3

    invoke-static {v3, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v15

    sget-object v17, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v13, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x8

    move-object v12, v1

    invoke-direct/range {v12 .. v18}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    :cond_f
    :goto_3
    return-object v1

    :cond_10
    :goto_4
    new-instance v1, LW1/e;

    iget-object v2, v0, LW1/u;->g:LW1/A;

    iget-object v2, v2, LW1/A;->a:LU0/e;

    invoke-static {v4, v5}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v5

    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v4, "No explicit accessible Unlike controls are visible yet; continue to the Instagram liked-items list and inspect again."

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/16 v8, 0x8

    move-object v2, v1

    invoke-direct/range {v2 .. v8}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v1

    :cond_11
    :goto_5
    new-instance v1, LW1/e;

    iget-object v2, v0, LW1/u;->g:LW1/A;

    iget-object v2, v2, LW1/A;->a:LU0/e;

    invoke-static {v4, v5}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v12

    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v11, "Stopped safely: the current Instagram screen is not identifiable as the liked-items list."

    const/4 v13, 0x0

    const/4 v10, 0x0

    const/16 v15, 0x8

    move-object v9, v1

    invoke-direct/range {v9 .. v15}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v1

    :cond_12
    new-instance v1, LW1/e;

    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v3, 0x0

    const-string v4, "Instagram is not the foreground app."

    const/16 v8, 0xc

    move-object v2, v1

    invoke-direct/range {v2 .. v8}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v1

    :cond_13
    :goto_6
    new-instance v1, LW1/e;

    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v10, 0x0

    const-string v11, "This is not an Instagram bulk unlike task."

    const/16 v15, 0xc

    move-object v9, v1

    invoke-direct/range {v9 .. v15}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v1
.end method
