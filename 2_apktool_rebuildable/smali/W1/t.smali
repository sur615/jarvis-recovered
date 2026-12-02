.class public final LW1/t;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/q;


# instance fields
.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/String;

.field public d:LW1/f;

.field public e:Ljava/lang/String;

.field public f:I

.field public g:I

.field public final synthetic h:Lkotlin/jvm/internal/t;

.field public final synthetic i:Lkotlin/jvm/internal/s;

.field public final synthetic j:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

.field public final synthetic k:LW1/A;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:LB1/e;

.field public final synthetic n:Lkotlin/jvm/internal/s;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/t;Lkotlin/jvm/internal/s;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;LW1/A;Ljava/lang/String;LB1/e;Lkotlin/jvm/internal/s;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LW1/t;->h:Lkotlin/jvm/internal/t;

    iput-object p2, p0, LW1/t;->i:Lkotlin/jvm/internal/s;

    iput-object p3, p0, LW1/t;->j:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object p4, p0, LW1/t;->k:LW1/A;

    iput-object p5, p0, LW1/t;->l:Ljava/lang/String;

    iput-object p6, p0, LW1/t;->m:LB1/e;

    iput-object p7, p0, LW1/t;->n:Lkotlin/jvm/internal/s;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p8}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    check-cast p2, LB1/e;

    move-object v8, p3

    check-cast v8, Lb2/d;

    new-instance p1, LW1/t;

    iget-object v4, p0, LW1/t;->k:LW1/A;

    iget-object v5, p0, LW1/t;->l:Ljava/lang/String;

    iget-object v1, p0, LW1/t;->h:Lkotlin/jvm/internal/t;

    iget-object v2, p0, LW1/t;->i:Lkotlin/jvm/internal/s;

    iget-object v3, p0, LW1/t;->j:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iget-object v6, p0, LW1/t;->m:LB1/e;

    iget-object v7, p0, LW1/t;->n:Lkotlin/jvm/internal/s;

    move-object v0, p1

    invoke-direct/range {v0 .. v8}, LW1/t;-><init>(Lkotlin/jvm/internal/t;Lkotlin/jvm/internal/s;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;LW1/A;Ljava/lang/String;LB1/e;Lkotlin/jvm/internal/s;Lb2/d;)V

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LW1/t;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    move-object/from16 v7, p0

    const/4 v0, 0x3

    const/4 v1, 0x4

    const/4 v8, 0x1

    sget-object v9, Lc2/a;->b:Lc2/a;

    iget v2, v7, LW1/t;->g:I

    const/16 v10, 0x42

    const/4 v12, 0x0

    const/4 v13, 0x2

    if-eqz v2, :cond_4

    if-eq v2, v8, :cond_3

    if-eq v2, v13, :cond_2

    if-eq v2, v0, :cond_1

    if-ne v2, v1, :cond_0

    iget-object v0, v7, LW1/t;->b:Ljava/lang/Object;

    check-cast v0, LB1/p;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v10, v0

    move-object/from16 v0, p1

    goto/16 :goto_10

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-object v0, v7, LW1/t;->c:Ljava/lang/String;

    iget-object v2, v7, LW1/t;->b:Ljava/lang/Object;

    check-cast v2, LB1/p;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v22, v0

    move-object v10, v2

    move-object/from16 v0, p1

    goto/16 :goto_f

    :cond_2
    iget v0, v7, LW1/t;->f:I

    iget-object v1, v7, LW1/t;->c:Ljava/lang/String;

    iget-object v2, v7, LW1/t;->b:Ljava/lang/Object;

    check-cast v2, LW1/f;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v10, v0

    move-object/from16 v0, p1

    goto/16 :goto_8

    :cond_3
    iget v0, v7, LW1/t;->f:I

    iget-object v1, v7, LW1/t;->e:Ljava/lang/String;

    iget-object v2, v7, LW1/t;->d:LW1/f;

    iget-object v3, v7, LW1/t;->c:Ljava/lang/String;

    iget-object v4, v7, LW1/t;->b:Ljava/lang/Object;

    check-cast v4, LB1/p;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v10, v0

    move-object v11, v1

    move-object v13, v2

    move-object/from16 v22, v3

    move-object v2, v4

    move-object/from16 v0, p1

    goto/16 :goto_7

    :cond_4
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object v2, LB1/n;->a:LB1/n;

    invoke-static {}, LB1/n;->i()Z

    move-result v3

    if-eqz v3, :cond_5

    iget-object v0, v7, LW1/t;->h:Lkotlin/jvm/internal/t;

    new-instance v1, LW1/e;

    iget-object v2, v7, LW1/t;->i:Lkotlin/jvm/internal/s;

    iget v2, v2, Lkotlin/jvm/internal/s;->b:I

    const-string v3, "Instagram bulk unlike was cancelled after "

    const-string v4, " verified item(s)."

    invoke-static {v2, v3, v4}, LC1/a;->k(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v9, 0x0

    const/16 v14, 0xc

    move-object v8, v1

    move-object v13, v2

    invoke-direct/range {v8 .. v14}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v1, v0, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v2

    :cond_5
    iget-object v3, v7, LW1/t;->j:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-virtual {v3}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v3

    if-eqz v3, :cond_3d

    invoke-virtual {v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v4

    if-eqz v4, :cond_3d

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_3d

    const-string v5, "instagram"

    invoke-static {v4, v5, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-ne v4, v8, :cond_3d

    iget-object v2, v7, LW1/t;->k:LW1/A;

    iget-object v2, v2, LW1/A;->a:LU0/e;

    invoke-virtual {v2, v3}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_6

    goto/16 :goto_16

    :cond_6
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3c

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LW1/f;

    invoke-virtual {v5}, LW1/f;->f()Ljava/lang/String;

    move-result-object v5

    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v14, "ROOT"

    const-string v15, "toLowerCase(...)"

    invoke-static {v6, v14, v5, v6, v15}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "posts you\'ve liked"

    invoke-static {v5, v6, v12}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v6

    if-nez v6, :cond_8

    const-string v6, "posts you liked"

    invoke-static {v5, v6, v12}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v6

    if-nez v6, :cond_8

    const-string v6, "liked posts"

    invoke-static {v5, v6, v12}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v6

    if-nez v6, :cond_8

    const-string v6, "liked reels"

    invoke-static {v5, v6, v12}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v6

    if-nez v6, :cond_8

    const-string v6, "likes"

    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7

    :cond_8
    invoke-static {v3}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v4

    iget-object v5, v7, LW1/t;->k:LW1/A;

    iget-object v5, v5, LW1/A;->a:LU0/e;

    invoke-static {v3, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v5

    sget-object v6, LB1/n;->a:LB1/n;

    invoke-virtual {v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v3

    if-eqz v3, :cond_9

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_0

    :cond_9
    const/4 v3, 0x0

    :goto_0
    invoke-virtual {v6, v4, v3, v5}, LB1/n;->k(LB1/p;Ljava/lang/String;Ljava/lang/String;)V

    sget-object v3, LB1/g;->d:LB1/g;

    invoke-virtual {v6, v3}, LB1/n;->x(LB1/g;)V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_b

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    move-object v15, v14

    check-cast v15, LW1/f;

    iget-boolean v13, v15, LW1/f;->g:Z

    if-eqz v13, :cond_a

    const-string v13, "^unlike(?:\\b|\\s)"

    sget-object v17, Ls2/i;->b:[Ls2/i;

    invoke-static {v13, v10}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v13

    const-string v10, "compile(...)"

    invoke-static {v10, v13}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v15}, LW1/f;->f()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    const-string v15, "input"

    invoke-static {v15, v10}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v13, v10}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v10

    invoke-virtual {v10}, Ljava/util/regex/Matcher;->find()Z

    move-result v10

    if-eqz v10, :cond_a

    invoke-virtual {v3, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_a
    const/16 v10, 0x42

    const/4 v13, 0x2

    goto :goto_1

    :cond_b
    new-instance v6, LB/i;

    invoke-direct {v6, v0}, LB/i;-><init>(I)V

    invoke-static {v3, v6}, LY1/i;->z0(Ljava/util/ArrayList;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v3

    invoke-static {v3}, LY1/i;->q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LW1/f;

    if-eqz v6, :cond_2c

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_c
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_d

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object v14, v13

    check-cast v14, LW1/f;

    iget-boolean v15, v14, LW1/f;->j:Z

    if-nez v15, :cond_c

    iget-object v15, v14, LW1/f;->f:Landroid/graphics/Rect;

    iget-object v11, v6, LW1/f;->f:Landroid/graphics/Rect;

    invoke-virtual {v15, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_c

    iget-object v11, v14, LW1/f;->f:Landroid/graphics/Rect;

    invoke-virtual {v11}, Landroid/graphics/Rect;->centerY()I

    move-result v11

    iget-object v15, v6, LW1/f;->f:Landroid/graphics/Rect;

    invoke-virtual {v15}, Landroid/graphics/Rect;->centerY()I

    move-result v15

    sub-int/2addr v11, v15

    invoke-static {v11}, Ljava/lang/Math;->abs(I)I

    move-result v11

    const/16 v15, 0x6e

    if-gt v11, v15, :cond_c

    invoke-virtual {v14}, LW1/f;->d()Z

    move-result v11

    if-eqz v11, :cond_c

    invoke-virtual {v14}, LW1/f;->f()Ljava/lang/String;

    move-result-object v11

    const-string v15, "unlike"

    invoke-static {v11, v15, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v11

    if-nez v11, :cond_c

    invoke-virtual {v14}, LW1/f;->f()Ljava/lang/String;

    move-result-object v11

    const-string v15, "like"

    invoke-virtual {v11, v15}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v11

    if-nez v11, :cond_c

    invoke-virtual {v14}, LW1/f;->f()Ljava/lang/String;

    move-result-object v11

    const-string v14, "comment"

    invoke-static {v11, v14, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v11

    if-nez v11, :cond_c

    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_d
    new-instance v2, Ljava/util/ArrayList;

    invoke-static {v10}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v11

    invoke-direct {v2, v11}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_3
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_e

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LW1/f;

    invoke-virtual {v11}, LW1/f;->f()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_e
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_f
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_10

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    move-object v13, v11

    check-cast v13, Ljava/lang/String;

    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v13

    if-lt v13, v0, :cond_f

    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_10
    invoke-static {v10}, LY1/i;->n0(Ljava/util/ArrayList;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_11

    sget-object v0, LB1/n;->a:LB1/n;

    const-string v1, "resolve Instagram item"

    const-string v2, "Unlike control has no accessible item identity"

    invoke-virtual {v0, v1, v2, v12}, LB1/n;->o(Ljava/lang/String;Ljava/lang/String;Z)V

    const-string v1, "Unlike control has no unique accessible item identity."

    invoke-virtual {v0, v1, v8}, LB1/n;->g(Ljava/lang/String;Z)V

    iget-object v0, v7, LW1/t;->h:Lkotlin/jvm/internal/t;

    new-instance v1, LW1/e;

    const-string v16, "Stopped safely: Instagram exposes an Unlike button but not enough nearby item text to identify which item it belongs to."

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v15, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x8

    move-object v14, v1

    move-object/from16 v17, v5

    move-object/from16 v19, v2

    invoke-direct/range {v14 .. v20}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v1, v0, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v2

    :cond_11
    const-string v20, "|"

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x3e

    move-object/from16 v19, v0

    invoke-static/range {v19 .. v24}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v2

    sget-object v10, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v11, "ROOT"

    const-string v13, "toLowerCase(...)"

    invoke-static {v10, v11, v2, v10, v13}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iget-object v10, v7, LW1/t;->l:Ljava/lang/String;

    if-eqz v10, :cond_16

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v11

    if-eqz v11, :cond_12

    goto :goto_5

    :cond_12
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_15

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    invoke-static {v11, v10, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v13

    if-nez v13, :cond_16

    const-string v13, "reel"

    invoke-virtual {v10, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_14

    const-string v13, "video"

    invoke-static {v11, v13, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v13

    if-nez v13, :cond_16

    :cond_14
    const-string v13, "post"

    invoke-virtual {v10, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_13

    const-string v13, "photo"

    invoke-static {v11, v13, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v11

    if-eqz v11, :cond_13

    goto :goto_6

    :cond_15
    :goto_5
    sget-object v0, LB1/n;->a:LB1/n;

    iget-object v1, v7, LW1/t;->l:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Visible item type cannot be verified as "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "."

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v8}, LB1/n;->g(Ljava/lang/String;Z)V

    iget-object v0, v7, LW1/t;->h:Lkotlin/jvm/internal/t;

    new-instance v1, LW1/e;

    iget-object v2, v7, LW1/t;->l:Ljava/lang/String;

    const-string v3, "Stopped safely: the visible liked item cannot be verified as a requested "

    const-string v4, "."

    invoke-static {v3, v2, v4}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v16

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v15, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x8

    move-object v14, v1

    move-object/from16 v17, v5

    move-object/from16 v19, v2

    invoke-direct/range {v14 .. v20}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v1, v0, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v2

    :cond_16
    :goto_6
    iget-object v0, v7, LW1/t;->m:LB1/e;

    iget-object v0, v0, LB1/e;->r:Ljava/util/Set;

    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_17

    sget-object v0, LB1/n;->a:LB1/n;

    const-string v1, "resolve Instagram item"

    const-string v3, "Refusing to toggle previously processed item \'"

    const-string v4, "\'"

    invoke-static {v3, v2, v4}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2, v12}, LB1/n;->o(Ljava/lang/String;Ljava/lang/String;Z)V

    const-string v1, "A previously processed item identity is still exposed as Unlike."

    invoke-virtual {v0, v1, v8}, LB1/n;->g(Ljava/lang/String;Z)V

    iget-object v0, v7, LW1/t;->h:Lkotlin/jvm/internal/t;

    new-instance v1, LW1/e;

    const-string v16, "Stopped safely: the same item identity is still exposed as Unlike after an earlier verified action."

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v15, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x8

    move-object v14, v1

    move-object/from16 v17, v5

    move-object/from16 v19, v2

    invoke-direct/range {v14 .. v20}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v1, v0, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v2

    :cond_17
    sget-object v0, LB1/n;->a:LB1/n;

    sget-object v10, LB1/g;->e:LB1/g;

    invoke-virtual {v0, v10}, LB1/n;->x(LB1/g;)V

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    sget-object v10, LB1/g;->f:LB1/g;

    invoke-virtual {v0, v10}, LB1/n;->x(LB1/g;)V

    iget-object v0, v7, LW1/t;->k:LW1/A;

    const/16 v10, 0x30

    invoke-static {v10, v2}, Ls2/j;->g1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v11, "instagram-unlike:"

    invoke-virtual {v11, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    iget-object v11, v7, LW1/t;->j:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    new-instance v13, LW1/j;

    invoke-direct {v13, v11, v6, v1}, LW1/j;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;LW1/f;I)V

    iput-object v4, v7, LW1/t;->b:Ljava/lang/Object;

    iput-object v5, v7, LW1/t;->c:Ljava/lang/String;

    iput-object v6, v7, LW1/t;->d:LW1/f;

    iput-object v2, v7, LW1/t;->e:Ljava/lang/String;

    iput v3, v7, LW1/t;->f:I

    iput v8, v7, LW1/t;->g:I

    invoke-static {v0, v10, v13, v7}, LW1/A;->n(LW1/A;Ljava/lang/String;Lk2/a;Ld2/h;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_18

    return-object v9

    :cond_18
    move-object v11, v2

    move v10, v3

    move-object v2, v4

    move-object/from16 v22, v5

    move-object v13, v6

    :goto_7
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_19

    sget-object v0, LB1/n;->a:LB1/n;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "unlike:"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "UI action was not dispatched"

    invoke-virtual {v0, v1, v2, v12}, LB1/n;->o(Ljava/lang/String;Ljava/lang/String;Z)V

    const-string v1, "Could not dispatch the Unlike action."

    invoke-virtual {v0, v1, v12}, LB1/n;->g(Ljava/lang/String;Z)V

    iget-object v0, v7, LW1/t;->h:Lkotlin/jvm/internal/t;

    new-instance v1, LW1/e;

    const-string v21, "Could not safely dispatch the Unlike action; stopped."

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/16 v20, 0x0

    const/16 v23, 0x0

    const/16 v25, 0x8

    move-object/from16 v19, v1

    move-object/from16 v24, v2

    invoke-direct/range {v19 .. v25}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v1, v0, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v2

    :cond_19
    iget-object v1, v7, LW1/t;->k:LW1/A;

    const-string v3, "instagram"

    iput-object v13, v7, LW1/t;->b:Ljava/lang/Object;

    iput-object v11, v7, LW1/t;->c:Ljava/lang/String;

    const/4 v0, 0x0

    iput-object v0, v7, LW1/t;->d:LW1/f;

    iput-object v0, v7, LW1/t;->e:Ljava/lang/String;

    iput v10, v7, LW1/t;->f:I

    const/4 v0, 0x2

    iput v0, v7, LW1/t;->g:I

    const-wide/16 v4, 0x1770

    move-object/from16 v6, p0

    invoke-virtual/range {v1 .. v6}, LW1/A;->w(LB1/p;Ljava/lang/String;JLd2/h;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_1a

    return-object v9

    :cond_1a
    move-object v1, v11

    move-object v2, v13

    :goto_8
    check-cast v0, LW1/g;

    iget-boolean v3, v0, LW1/g;->a:Z

    if-nez v3, :cond_1b

    sget-object v1, LB1/n;->a:LB1/n;

    const-string v2, "UI did not settle after Unlike action; item result is unverified."

    invoke-virtual {v1, v2, v8}, LB1/n;->g(Ljava/lang/String;Z)V

    iget-object v1, v7, LW1/t;->h:Lkotlin/jvm/internal/t;

    new-instance v2, LW1/e;

    const-string v10, "Stopped: the Instagram list did not settle after the item action; its result is unverified."

    iget-object v3, v7, LW1/t;->k:LW1/A;

    iget-object v3, v3, LW1/A;->a:LU0/e;

    iget-object v3, v0, LW1/g;->c:Ljava/util/List;

    iget-object v0, v0, LW1/g;->b:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-static {v0, v3}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v11

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v9, 0x0

    const/4 v12, 0x0

    const/16 v14, 0x8

    move-object v8, v2

    move-object v13, v0

    invoke-direct/range {v8 .. v14}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v2, v1, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v0

    :cond_1b
    iget-object v3, v0, LW1/g;->b:Landroid/view/accessibility/AccessibilityNodeInfo;

    if-nez v3, :cond_1c

    iget-object v3, v7, LW1/t;->j:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-virtual {v3}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v3

    :cond_1c
    iget-object v0, v0, LW1/g;->c:Ljava/util/List;

    if-eqz v0, :cond_1d

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_1d

    move v5, v12

    goto :goto_a

    :cond_1d
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move v5, v12

    :cond_1e
    :goto_9
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_21

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LW1/f;

    iget-boolean v9, v6, LW1/f;->g:Z

    if-eqz v9, :cond_20

    const-string v9, "^unlike(?:\\b|\\s)"

    sget-object v11, Ls2/i;->b:[Ls2/i;

    const/16 v11, 0x42

    invoke-static {v9, v11}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v9

    const-string v13, "compile(...)"

    invoke-static {v13, v9}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v6}, LW1/f;->f()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v6

    const-string v13, "input"

    invoke-static {v13, v6}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v9, v6}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v6

    invoke-virtual {v6}, Ljava/util/regex/Matcher;->find()Z

    move-result v6

    if-eqz v6, :cond_1e

    add-int/2addr v5, v8

    if-ltz v5, :cond_1f

    goto :goto_9

    :cond_1f
    invoke-static {}, LY1/j;->i0()V

    const/4 v0, 0x0

    throw v0

    :cond_20
    const/16 v11, 0x42

    goto :goto_9

    :cond_21
    :goto_a
    if-eqz v0, :cond_23

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_23

    :cond_22
    move v2, v12

    goto :goto_b

    :cond_23
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_24
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_22

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LW1/f;

    iget-object v9, v6, LW1/f;->f:Landroid/graphics/Rect;

    invoke-virtual {v9}, Landroid/graphics/Rect;->centerX()I

    move-result v9

    iget-object v11, v2, LW1/f;->f:Landroid/graphics/Rect;

    invoke-virtual {v11}, Landroid/graphics/Rect;->centerX()I

    move-result v11

    sub-int/2addr v9, v11

    invoke-static {v9}, Ljava/lang/Math;->abs(I)I

    move-result v9

    const/16 v11, 0x50

    if-gt v9, v11, :cond_24

    iget-object v9, v6, LW1/f;->f:Landroid/graphics/Rect;

    invoke-virtual {v9}, Landroid/graphics/Rect;->centerY()I

    move-result v9

    iget-object v11, v2, LW1/f;->f:Landroid/graphics/Rect;

    invoke-virtual {v11}, Landroid/graphics/Rect;->centerY()I

    move-result v11

    sub-int/2addr v9, v11

    invoke-static {v9}, Ljava/lang/Math;->abs(I)I

    move-result v9

    const/16 v11, 0x64

    if-gt v9, v11, :cond_24

    invoke-virtual {v6}, LW1/f;->f()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v9

    const-string v11, "like"

    invoke-static {v9, v11, v8}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v9

    if-eqz v9, :cond_24

    invoke-virtual {v6}, LW1/f;->f()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v6

    const-string v9, "unlike"

    invoke-static {v6, v9, v8}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v6

    if-nez v6, :cond_24

    move v2, v8

    :goto_b
    if-lt v5, v10, :cond_26

    if-eqz v2, :cond_25

    goto :goto_c

    :cond_25
    move v4, v12

    goto :goto_d

    :cond_26
    :goto_c
    move v4, v8

    :goto_d
    sget-object v6, LB1/n;->a:LB1/n;

    const-string v9, "unlike:"

    invoke-static {v9, v1}, Lt/a;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    new-instance v10, Ljava/lang/StringBuilder;

    const-string v11, "Before=Unlike; afterCount="

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, "; toggledToLike="

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v6, v9, v2, v4}, LB1/n;->o(Ljava/lang/String;Ljava/lang/String;Z)V

    if-eqz v4, :cond_2b

    monitor-enter v6

    :try_start_0
    const-string v2, "identity"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v2, :cond_27

    monitor-exit v6

    goto :goto_e

    :cond_27
    :try_start_1
    sget-object v2, LB1/n;->b:LB1/e;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v2, :cond_28

    monitor-exit v6

    goto :goto_e

    :cond_28
    :try_start_2
    iget-object v4, v2, LB1/e;->r:Ljava/util/Set;

    invoke-interface {v4, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez v4, :cond_29

    monitor-exit v6

    goto :goto_e

    :cond_29
    :try_start_3
    iget-object v0, v2, LB1/e;->q:Ljava/util/Set;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-static {v2}, LB1/n;->n(LB1/e;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    monitor-exit v6

    iget-object v0, v7, LW1/t;->i:Lkotlin/jvm/internal/s;

    iget v2, v0, Lkotlin/jvm/internal/s;->b:I

    add-int/2addr v2, v8

    iput v2, v0, Lkotlin/jvm/internal/s;->b:I

    iget-object v0, v7, LW1/t;->m:LB1/e;

    iget-object v0, v0, LB1/e;->k:Ljava/util/List;

    const-string v2, "Unlike "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, v7, LW1/t;->m:LB1/e;

    iget-object v0, v0, LB1/e;->l:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2a

    iget-object v0, v7, LW1/t;->m:LB1/e;

    iget-object v0, v0, LB1/e;->l:Ljava/util/List;

    invoke-interface {v0, v12}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    :cond_2a
    iget-object v0, v7, LW1/t;->i:Lkotlin/jvm/internal/s;

    iget v0, v0, Lkotlin/jvm/internal/s;->b:I

    const/16 v2, 0x5a

    invoke-static {v2, v1}, Ls2/j;->g1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Verified unlike for item "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ": "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, LB1/g;->h:LB1/g;

    invoke-virtual {v6, v1, v0}, LB1/n;->z(LB1/g;Ljava/lang/String;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_4
    monitor-exit v6
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw v0

    :cond_2b
    :goto_e
    const-string v1, "Post-action state could not be verified."

    invoke-virtual {v6, v1, v8}, LB1/n;->g(Ljava/lang/String;Z)V

    iget-object v1, v7, LW1/t;->h:Lkotlin/jvm/internal/t;

    new-instance v2, LW1/e;

    const-string v10, "Stopped: the item\'s post-action state could not be verified, so it was not marked processed."

    iget-object v4, v7, LW1/t;->k:LW1/A;

    iget-object v4, v4, LW1/A;->a:LU0/e;

    invoke-static {v3, v0}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v11

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v9, 0x0

    const/4 v12, 0x0

    const/16 v14, 0x8

    move-object v8, v2

    move-object v13, v0

    invoke-direct/range {v8 .. v14}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v2, v1, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v0

    :cond_2c
    sget-object v2, LB1/n;->a:LB1/n;

    sget-object v3, LB1/g;->f:LB1/g;

    invoke-virtual {v2, v3}, LB1/n;->x(LB1/g;)V

    iget-object v2, v7, LW1/t;->k:LW1/A;

    const-string v3, "instagram-bulk-scroll"

    iget-object v6, v7, LW1/t;->j:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    new-instance v10, LW1/k;

    invoke-direct {v10, v6, v8}, LW1/k;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;I)V

    iput-object v4, v7, LW1/t;->b:Ljava/lang/Object;

    iput-object v5, v7, LW1/t;->c:Ljava/lang/String;

    iput v0, v7, LW1/t;->g:I

    invoke-static {v2, v3, v10, v7}, LW1/A;->n(LW1/A;Ljava/lang/String;Lk2/a;Ld2/h;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_2d

    return-object v9

    :cond_2d
    move-object v10, v4

    move-object/from16 v22, v5

    :goto_f
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2e

    sget-object v0, LB1/n;->a:LB1/n;

    sget-object v1, LB1/d;->f:LB1/d;

    const-string v2, "Instagram did not accept a scroll gesture"

    invoke-virtual {v0, v1, v2}, LB1/n;->p(LB1/d;Ljava/lang/String;)V

    const-string v1, "Instagram did not accept a scroll gesture."

    invoke-virtual {v0, v1, v8}, LB1/n;->g(Ljava/lang/String;Z)V

    iget-object v0, v7, LW1/t;->h:Lkotlin/jvm/internal/t;

    new-instance v1, LW1/e;

    const-string v21, "Stopped: Instagram could not scroll the liked-items list; completion is unverified."

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/16 v20, 0x0

    const/16 v23, 0x0

    const/16 v25, 0x8

    move-object/from16 v19, v1

    move-object/from16 v24, v2

    invoke-direct/range {v19 .. v25}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v1, v0, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v2

    :cond_2e
    iget-object v0, v7, LW1/t;->k:LW1/A;

    const-string v3, "instagram"

    iput-object v10, v7, LW1/t;->b:Ljava/lang/Object;

    const/4 v2, 0x0

    iput-object v2, v7, LW1/t;->c:Ljava/lang/String;

    iput v1, v7, LW1/t;->g:I

    const-wide/16 v4, 0x1f40

    move-object v1, v0

    move-object v2, v10

    move-object/from16 v6, p0

    invoke-virtual/range {v1 .. v6}, LW1/A;->w(LB1/p;Ljava/lang/String;JLd2/h;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_2f

    return-object v9

    :cond_2f
    :goto_10
    check-cast v0, LW1/g;

    iget-object v1, v0, LW1/g;->b:Landroid/view/accessibility/AccessibilityNodeInfo;

    iget-object v2, v0, LW1/g;->c:Ljava/util/List;

    iget-object v3, v0, LW1/g;->d:LB1/p;

    iget-boolean v0, v0, LW1/g;->a:Z

    if-eqz v0, :cond_3b

    if-eqz v1, :cond_3b

    if-eqz v3, :cond_3b

    iget v0, v3, LB1/p;->c:I

    if-nez v0, :cond_30

    goto/16 :goto_15

    :cond_30
    invoke-virtual {v10, v3}, LB1/p;->c(LB1/p;)Z

    move-result v0

    if-eqz v0, :cond_31

    iget-object v0, v7, LW1/t;->n:Lkotlin/jvm/internal/s;

    iget v4, v0, Lkotlin/jvm/internal/s;->b:I

    add-int/lit8 v5, v4, 0x1

    iput v5, v0, Lkotlin/jvm/internal/s;->b:I

    invoke-static {v4}, Ld2/f;->b(I)Ljava/lang/Integer;

    goto :goto_11

    :cond_31
    iget-object v0, v7, LW1/t;->n:Lkotlin/jvm/internal/s;

    iput v12, v0, Lkotlin/jvm/internal/s;->b:I

    :goto_11
    sget-object v0, LB1/n;->a:LB1/n;

    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v4

    if-eqz v4, :cond_32

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    goto :goto_12

    :cond_32
    const/4 v4, 0x0

    :goto_12
    iget-object v5, v7, LW1/t;->k:LW1/A;

    iget-object v5, v5, LW1/A;->a:LU0/e;

    invoke-static {v1, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v3, v4, v5}, LB1/n;->k(LB1/p;Ljava/lang/String;Ljava/lang/String;)V

    sget-object v3, LB1/n;->b:LB1/e;

    if-eqz v3, :cond_33

    iget-object v4, v7, LW1/t;->n:Lkotlin/jvm/internal/s;

    iget v4, v4, Lkotlin/jvm/internal/s;->b:I

    iput v4, v3, LB1/e;->B:I

    :cond_33
    iget-object v3, v7, LW1/t;->n:Lkotlin/jvm/internal/s;

    iget v3, v3, Lkotlin/jvm/internal/s;->b:I

    const/4 v4, 0x2

    if-lt v3, v4, :cond_3a

    iget-object v3, v7, LW1/t;->i:Lkotlin/jvm/internal/s;

    iget v3, v3, Lkotlin/jvm/internal/s;->b:I

    if-nez v3, :cond_34

    iget-object v3, v7, LW1/t;->m:LB1/e;

    iget-object v3, v3, LB1/e;->r:Ljava/util/Set;

    invoke-interface {v3}, Ljava/util/Set;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_34

    sget-object v3, LB1/d;->g:LB1/d;

    const-string v4, "Reached a stable viewport without verifying any item actions"

    invoke-virtual {v0, v3, v4}, LB1/n;->p(LB1/d;Ljava/lang/String;)V

    const-string v3, "No item was verifiably unliked before the list stopped progressing."

    invoke-virtual {v0, v3, v8}, LB1/n;->g(Ljava/lang/String;Z)V

    iget-object v0, v7, LW1/t;->h:Lkotlin/jvm/internal/t;

    new-instance v3, LW1/e;

    const-string v10, "Reached an unchanged viewport, but no item was verifiably unliked; completion is not claimed."

    iget-object v4, v7, LW1/t;->k:LW1/A;

    iget-object v4, v4, LW1/A;->a:LU0/e;

    invoke-static {v1, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v11

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v9, 0x0

    const/4 v12, 0x0

    const/16 v14, 0x8

    move-object v8, v3

    move-object v13, v1

    invoke-direct/range {v8 .. v14}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v3, v0, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v1

    :cond_34
    const-string v19, "end of list"

    const-string v20, "no more posts"

    const-string v21, "no more reels"

    const-string v22, "you\'ve seen all"

    const-string v23, "you have seen all"

    const-string v24, "you\'re all caught up"

    const-string v25, "you are all caught up"

    const-string v26, "nothing to show"

    filled-new-array/range {v19 .. v26}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_35

    goto/16 :goto_14

    :cond_35
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_13
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_39

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LW1/f;

    invoke-virtual {v4}, LW1/f;->f()Ljava/lang/String;

    move-result-object v4

    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v6, "ROOT"

    const-string v9, "toLowerCase(...)"

    invoke-static {v5, v6, v4, v5, v9}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_37

    :cond_36
    const/4 v6, 0x0

    goto :goto_13

    :cond_37
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_38
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_36

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/CharSequence;

    invoke-static {v4, v6, v12}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v6

    if-eqz v6, :cond_38

    sget-object v0, LB1/n;->a:LB1/n;

    sget-object v3, LB1/d;->e:LB1/d;

    iget-object v4, v7, LW1/t;->m:LB1/e;

    iget-object v4, v4, LB1/e;->r:Ljava/util/Set;

    invoke-interface {v4}, Ljava/util/Set;->size()I

    move-result v4

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Explicit Instagram end marker visible after two stable post-scroll observations; "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, " unique item(s) were individually verified"

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v3, v4}, LB1/n;->p(LB1/d;Ljava/lang/String;)V

    const-string v3, "Observe and process matching items"

    iget-object v4, v7, LW1/t;->m:LB1/e;

    iget-object v4, v4, LB1/e;->r:Ljava/util/Set;

    invoke-interface {v4}, Ljava/util/Set;->size()I

    move-result v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, " unique item(s) were verified individually"

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v3, v4, v8}, LB1/n;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    const-string v3, "Scroll and wait for more items"

    const-string v4, "Explicit end marker visible after fresh post-scroll observations"

    invoke-virtual {v0, v3, v4, v8}, LB1/n;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    const-string v3, "Verify list end and results"

    iget-object v4, v7, LW1/t;->m:LB1/e;

    iget-object v4, v4, LB1/e;->r:Ljava/util/Set;

    invoke-interface {v4}, Ljava/util/Set;->size()I

    move-result v4

    const-string v5, "End marker and "

    const-string v6, " verified item(s)"

    invoke-static {v4, v5, v6}, LC1/a;->k(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v3, v4, v8}, LB1/n;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    sget-object v3, LB1/g;->m:LB1/g;

    const/4 v6, 0x0

    invoke-virtual {v0, v3, v6}, LB1/n;->h(LB1/g;Ljava/lang/String;)Z

    iget-object v0, v7, LW1/t;->h:Lkotlin/jvm/internal/t;

    new-instance v3, LW1/e;

    iget-object v4, v7, LW1/t;->m:LB1/e;

    iget-object v4, v4, LB1/e;->r:Ljava/util/Set;

    invoke-interface {v4}, Ljava/util/Set;->size()I

    move-result v4

    const-string v5, "Verified Instagram\'s end-of-list marker after processing "

    const-string v6, " item(s)."

    invoke-static {v4, v5, v6}, LC1/a;->k(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    iget-object v4, v7, LW1/t;->k:LW1/A;

    iget-object v4, v4, LW1/A;->a:LU0/e;

    invoke-static {v1, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v11

    sget-object v13, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 v9, 0x1

    const/4 v12, 0x0

    const/16 v14, 0x8

    move-object v8, v3

    invoke-direct/range {v8 .. v14}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v3, v0, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_39
    :goto_14
    sget-object v0, LB1/n;->a:LB1/n;

    sget-object v3, LB1/d;->f:LB1/d;

    const-string v4, "Repeated scroll produced no movement, but the screen exposes no explicit end-of-content marker"

    invoke-virtual {v0, v3, v4}, LB1/n;->p(LB1/d;Ljava/lang/String;)V

    const-string v3, "Instagram stopped scrolling, but the UI did not prove the end of the liked-items list."

    invoke-virtual {v0, v3, v8}, LB1/n;->g(Ljava/lang/String;Z)V

    iget-object v0, v7, LW1/t;->h:Lkotlin/jvm/internal/t;

    new-instance v3, LW1/e;

    const-string v10, "Stopped safely after repeated no-progress observations. Instagram did not expose evidence that this is the end of the full liked-items list, so I cannot claim all items were processed."

    iget-object v4, v7, LW1/t;->k:LW1/A;

    iget-object v4, v4, LW1/A;->a:LU0/e;

    invoke-static {v1, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v11

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v9, 0x0

    const/4 v12, 0x0

    const/16 v14, 0x8

    move-object v8, v3

    move-object v13, v1

    invoke-direct/range {v8 .. v14}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v3, v0, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v1

    :cond_3a
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :cond_3b
    :goto_15
    sget-object v0, LB1/n;->a:LB1/n;

    const-string v1, "Fresh Instagram content did not become ready after scrolling."

    invoke-virtual {v0, v1, v8}, LB1/n;->g(Ljava/lang/String;Z)V

    iget-object v0, v7, LW1/t;->h:Lkotlin/jvm/internal/t;

    new-instance v1, LW1/e;

    const-string v10, "Stopped: the fresh Instagram screen did not become stable after scrolling."

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v9, 0x0

    const/16 v14, 0xc

    move-object v8, v1

    move-object v13, v2

    invoke-direct/range {v8 .. v14}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v1, v0, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v2

    :cond_3c
    :goto_16
    sget-object v0, LB1/n;->a:LB1/n;

    const-string v1, "Liked-items list is no longer identifiable on a fresh observation."

    invoke-virtual {v0, v1, v8}, LB1/n;->g(Ljava/lang/String;Z)V

    iget-object v0, v7, LW1/t;->h:Lkotlin/jvm/internal/t;

    new-instance v1, LW1/e;

    const-string v10, "Stopped safely: the liked-items list is no longer identifiable on the fresh screen."

    iget-object v4, v7, LW1/t;->k:LW1/A;

    iget-object v4, v4, LW1/A;->a:LU0/e;

    invoke-static {v3, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v11

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v9, 0x0

    const/4 v12, 0x0

    const/16 v14, 0x8

    move-object v8, v1

    move-object v13, v2

    invoke-direct/range {v8 .. v14}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v1, v0, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v2

    :cond_3d
    sget-object v0, LB1/d;->g:LB1/d;

    const-string v1, "Foreground app changed during bulk processing"

    invoke-virtual {v2, v0, v1}, LB1/n;->p(LB1/d;Ljava/lang/String;)V

    const-string v0, "Instagram is no longer the foreground app."

    invoke-virtual {v2, v0, v8}, LB1/n;->g(Ljava/lang/String;Z)V

    iget-object v0, v7, LW1/t;->h:Lkotlin/jvm/internal/t;

    new-instance v1, LW1/e;

    const-string v10, "Stopped: Instagram is no longer the foreground app."

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v9, 0x0

    const/16 v14, 0xc

    move-object v8, v1

    move-object v13, v2

    invoke-direct/range {v8 .. v14}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v1, v0, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v2
.end method
