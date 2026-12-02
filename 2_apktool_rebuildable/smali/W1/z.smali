.class public final LW1/z;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

.field public c:LB1/p;

.field public d:Landroid/view/accessibility/AccessibilityNodeInfo;

.field public e:Ljava/util/List;

.field public f:LB1/p;

.field public g:J

.field public h:I

.field public i:I

.field public final synthetic j:J

.field public final synthetic k:LW1/A;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:LB1/p;


# direct methods
.method public constructor <init>(JLW1/A;Ljava/lang/String;LB1/p;Lb2/d;)V
    .locals 0

    iput-wide p1, p0, LW1/z;->j:J

    iput-object p3, p0, LW1/z;->k:LW1/A;

    iput-object p4, p0, LW1/z;->l:Ljava/lang/String;

    iput-object p5, p0, LW1/z;->m:LB1/p;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 7

    new-instance p1, LW1/z;

    iget-object v4, p0, LW1/z;->l:Ljava/lang/String;

    iget-object v5, p0, LW1/z;->m:LB1/p;

    iget-wide v1, p0, LW1/z;->j:J

    iget-object v3, p0, LW1/z;->k:LW1/A;

    move-object v0, p1

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LW1/z;-><init>(JLW1/A;Ljava/lang/String;LB1/p;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LW1/z;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LW1/z;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LW1/z;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    move-object/from16 v0, p0

    const/4 v1, 0x1

    sget-object v2, Lc2/a;->b:Lc2/a;

    iget v3, v0, LW1/z;->i:I

    const/4 v5, 0x2

    if-eqz v3, :cond_2

    if-eq v3, v1, :cond_1

    if-ne v3, v5, :cond_0

    iget v3, v0, LW1/z;->h:I

    iget-wide v7, v0, LW1/z;->g:J

    iget-object v9, v0, LW1/z;->f:LB1/p;

    iget-object v10, v0, LW1/z;->e:Ljava/util/List;

    iget-object v11, v0, LW1/z;->d:Landroid/view/accessibility/AccessibilityNodeInfo;

    iget-object v12, v0, LW1/z;->c:LB1/p;

    iget-object v13, v0, LW1/z;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v6, v5

    move-object v4, v10

    const/4 v5, 0x0

    move v10, v3

    move-object v3, v13

    move-object v13, v9

    move-object v9, v2

    move-wide/from16 v21, v7

    move v8, v1

    move-wide/from16 v1, v21

    const/4 v7, 0x0

    goto/16 :goto_d

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    iget v3, v0, LW1/z;->h:I

    iget-wide v7, v0, LW1/z;->g:J

    iget-object v9, v0, LW1/z;->f:LB1/p;

    iget-object v10, v0, LW1/z;->e:Ljava/util/List;

    iget-object v11, v0, LW1/z;->d:Landroid/view/accessibility/AccessibilityNodeInfo;

    iget-object v12, v0, LW1/z;->c:LB1/p;

    iget-object v13, v0, LW1/z;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v6, p1

    move-object v4, v10

    const/4 v5, 0x0

    move v10, v3

    move-object v3, v13

    move-object v13, v9

    move-object v9, v2

    move-wide/from16 v21, v7

    move v8, v1

    move-wide/from16 v1, v21

    const/4 v7, 0x0

    goto/16 :goto_b

    :cond_2
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object v3, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    sget-object v3, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    sget-object v10, LY1/r;->b:LY1/r;

    if-nez v3, :cond_3

    new-instance v1, LW1/g;

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v8, 0x0

    const/4 v12, 0x0

    const-string v13, "Accessibility Service is unavailable"

    move-object v7, v1

    invoke-direct/range {v7 .. v13}, LW1/g;-><init>(ZLandroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;LB1/p;ZLjava/lang/String;)V

    return-object v1

    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    iget-wide v11, v0, LW1/z;->j:J

    const-wide/16 v13, 0x3e8

    cmp-long v9, v11, v13

    if-gez v9, :cond_4

    :goto_0
    move-wide v11, v13

    goto :goto_1

    :cond_4
    const-wide/16 v13, 0x4e20

    cmp-long v9, v11, v13

    if-lez v9, :cond_5

    goto :goto_0

    :cond_5
    :goto_1
    add-long/2addr v7, v11

    sget-object v9, LB1/n;->a:LB1/n;

    sget-object v11, LB1/g;->k:LB1/g;

    const-string v12, "Waiting for the app UI to settle"

    invoke-virtual {v9, v11, v12}, LB1/n;->z(LB1/g;Ljava/lang/String;)V

    move-object v12, v10

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    :goto_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v14

    cmp-long v14, v14, v7

    if-gez v14, :cond_19

    sget-object v14, LB1/n;->a:LB1/n;

    invoke-static {}, LB1/n;->i()Z

    move-result v14

    if-eqz v14, :cond_6

    new-instance v1, LW1/g;

    const-string v15, "Task was cancelled while waiting for UI"

    const/4 v10, 0x0

    const/4 v14, 0x0

    move-object v9, v1

    invoke-direct/range {v9 .. v15}, LW1/g;-><init>(ZLandroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;LB1/p;ZLjava/lang/String;)V

    return-object v1

    :cond_6
    invoke-virtual {v3}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v11

    iget-object v12, v0, LW1/z;->k:LW1/A;

    iget-object v12, v12, LW1/A;->a:LU0/e;

    invoke-virtual {v12, v11}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v12

    invoke-static {v11}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v13

    if-eqz v11, :cond_7

    invoke-virtual {v11}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v14

    if-eqz v14, :cond_7

    invoke-virtual {v14}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v14

    goto :goto_3

    :cond_7
    const/4 v14, 0x0

    :goto_3
    if-nez v14, :cond_8

    const-string v14, ""

    :cond_8
    iget-object v15, v0, LW1/z;->l:Ljava/lang/String;

    if-eqz v15, :cond_b

    invoke-static {v15}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v15

    if-eqz v15, :cond_9

    goto :goto_4

    :cond_9
    iget-object v15, v0, LW1/z;->l:Ljava/lang/String;

    invoke-static {v14, v15, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v15

    if-eqz v15, :cond_a

    goto :goto_4

    :cond_a
    const/4 v15, 0x0

    goto :goto_5

    :cond_b
    :goto_4
    move v15, v1

    :goto_5
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    move-result v16

    if-eqz v16, :cond_c

    move-object/from16 v18, v2

    move-wide/from16 v19, v7

    const/4 v4, 0x0

    const/4 v5, 0x0

    goto :goto_8

    :cond_c
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_6
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_10

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    check-cast v17, LW1/f;

    invoke-virtual/range {v17 .. v17}, LW1/f;->f()Ljava/lang/String;

    move-result-object v5

    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v1, "ROOT"

    const-string v4, "toLowerCase(...)"

    invoke-static {v6, v1, v5, v6, v4}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v4, "buffering"

    const-string v5, "please wait"

    const-string v6, "loading"

    move-object/from16 v18, v2

    const-string v2, "working\u2026"

    move-wide/from16 v19, v7

    const-string v7, "working..."

    filled-new-array {v6, v4, v5, v2, v7}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_e

    :cond_d
    const/4 v5, 0x0

    goto :goto_7

    :cond_e
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_d

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    const/4 v5, 0x0

    invoke-static {v1, v4, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-eqz v4, :cond_f

    const/4 v4, 0x1

    goto :goto_8

    :goto_7
    move-object/from16 v2, v18

    move-wide/from16 v7, v19

    const/4 v1, 0x1

    const/4 v5, 0x2

    goto :goto_6

    :cond_10
    move-object/from16 v18, v2

    move-wide/from16 v19, v7

    const/4 v5, 0x0

    move v4, v5

    :goto_8
    sget-object v1, LB1/n;->a:LB1/n;

    iget-object v2, v0, LW1/z;->k:LW1/A;

    iget-object v2, v2, LW1/A;->a:LU0/e;

    invoke-static {v11, v12}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v13, v14, v2}, LB1/n;->k(LB1/p;Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v15, :cond_13

    if-nez v4, :cond_13

    if-eqz v11, :cond_13

    invoke-virtual {v13, v9}, LB1/p;->c(LB1/p;)Z

    move-result v2

    if-eqz v2, :cond_11

    const/4 v2, 0x1

    add-int/lit8 v4, v10, 0x1

    invoke-static {v10}, Ld2/f;->b(I)Ljava/lang/Integer;

    goto :goto_9

    :cond_11
    const/4 v2, 0x1

    move v4, v5

    :goto_9
    if-lt v4, v2, :cond_14

    sget-object v2, LB1/g;->g:LB1/g;

    invoke-virtual {v1, v2}, LB1/n;->x(LB1/g;)V

    new-instance v1, LW1/g;

    iget-object v2, v0, LW1/z;->m:LB1/p;

    if-eqz v2, :cond_12

    invoke-virtual {v13, v2}, LB1/p;->c(LB1/p;)Z

    move-result v2

    if-nez v2, :cond_12

    const/4 v7, 0x1

    goto :goto_a

    :cond_12
    move v7, v5

    :goto_a
    const-string v8, "UI tree stable across fresh accessibility observations"

    const/4 v3, 0x1

    move-object v2, v1

    move-object v4, v11

    move-object v5, v12

    move-object v6, v13

    invoke-direct/range {v2 .. v8}, LW1/g;-><init>(ZLandroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;LB1/p;ZLjava/lang/String;)V

    return-object v1

    :cond_13
    move v4, v5

    :cond_14
    sget-object v1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->x:Ll0/d;

    iget-object v1, v1, Ll0/d;->c:Ljava/lang/Object;

    check-cast v1, Lw2/n;

    check-cast v1, Lw2/v;

    invoke-virtual {v1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LA1/i;

    iget-wide v1, v1, LA1/i;->a:J

    new-instance v6, LW1/y;

    const/4 v7, 0x0

    invoke-direct {v6, v1, v2, v7}, LW1/y;-><init>(JLb2/d;)V

    iput-object v3, v0, LW1/z;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object v13, v0, LW1/z;->c:LB1/p;

    iput-object v11, v0, LW1/z;->d:Landroid/view/accessibility/AccessibilityNodeInfo;

    iput-object v12, v0, LW1/z;->e:Ljava/util/List;

    iput-object v13, v0, LW1/z;->f:LB1/p;

    move-wide/from16 v1, v19

    iput-wide v1, v0, LW1/z;->g:J

    iput v4, v0, LW1/z;->h:I

    const/4 v8, 0x1

    iput v8, v0, LW1/z;->i:I

    const-wide/16 v9, 0xdc

    invoke-static {v9, v10, v6, v0}, Lt2/v;->A(JLk2/p;Ld2/c;)Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v9, v18

    if-ne v6, v9, :cond_15

    return-object v9

    :cond_15
    move v10, v4

    move-object v4, v12

    move-object v12, v13

    :goto_b
    check-cast v6, Ljava/lang/Boolean;

    if-eqz v6, :cond_16

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    goto :goto_c

    :cond_16
    move v6, v5

    :goto_c
    if-nez v6, :cond_18

    iput-object v3, v0, LW1/z;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object v12, v0, LW1/z;->c:LB1/p;

    iput-object v11, v0, LW1/z;->d:Landroid/view/accessibility/AccessibilityNodeInfo;

    iput-object v4, v0, LW1/z;->e:Ljava/util/List;

    iput-object v13, v0, LW1/z;->f:LB1/p;

    iput-wide v1, v0, LW1/z;->g:J

    iput v10, v0, LW1/z;->h:I

    const/4 v6, 0x2

    iput v6, v0, LW1/z;->i:I

    const-wide/16 v14, 0x64

    invoke-static {v14, v15, v0}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v9, :cond_17

    return-object v9

    :cond_17
    :goto_d
    move v5, v6

    :goto_e
    move-object/from16 v21, v12

    move-object v12, v4

    move-wide/from16 v22, v1

    move v1, v8

    move-wide/from16 v7, v22

    move-object v2, v9

    move-object/from16 v9, v21

    goto/16 :goto_2

    :cond_18
    const/4 v5, 0x2

    goto :goto_e

    :cond_19
    move v8, v1

    const/4 v5, 0x0

    sget-object v1, LB1/n;->a:LB1/n;

    sget-object v2, LB1/g;->j:LB1/g;

    const-string v3, "UI did not become stable before the wait deadline"

    invoke-virtual {v1, v2, v3}, LB1/n;->z(LB1/g;Ljava/lang/String;)V

    new-instance v1, LW1/g;

    iget-object v2, v0, LW1/z;->m:LB1/p;

    if-eqz v2, :cond_1a

    if-eqz v13, :cond_1a

    invoke-virtual {v13, v2}, LB1/p;->c(LB1/p;)Z

    move-result v2

    if-nez v2, :cond_1a

    move v14, v8

    goto :goto_f

    :cond_1a
    move v14, v5

    :goto_f
    const-string v15, "Timed out waiting for a stable non-loading accessibility tree"

    const/4 v10, 0x0

    move-object v9, v1

    invoke-direct/range {v9 .. v15}, LW1/g;-><init>(ZLandroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;LB1/p;ZLjava/lang/String;)V

    return-object v1
.end method
