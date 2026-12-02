.class public final LW1/o;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

.field public c:LB1/p;

.field public d:Z

.field public e:I

.field public final synthetic f:LW1/A;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;


# direct methods
.method public constructor <init>(LW1/A;Ljava/lang/String;Ljava/lang/String;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LW1/o;->f:LW1/A;

    iput-object p2, p0, LW1/o;->g:Ljava/lang/String;

    iput-object p3, p0, LW1/o;->h:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 3

    new-instance p1, LW1/o;

    iget-object v0, p0, LW1/o;->g:Ljava/lang/String;

    iget-object v1, p0, LW1/o;->h:Ljava/lang/String;

    iget-object v2, p0, LW1/o;->f:LW1/A;

    invoke-direct {p1, v2, v0, v1, p2}, LW1/o;-><init>(LW1/A;Ljava/lang/String;Ljava/lang/String;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LW1/o;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LW1/o;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LW1/o;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v6, p0

    const/4 v7, 0x1

    sget-object v8, Lc2/a;->b:Lc2/a;

    iget v0, v6, LW1/o;->e:I

    const-string v9, "scroll:"

    const-string v10, ""

    const/4 v11, 0x0

    const/4 v1, 0x3

    const/4 v12, 0x2

    const/4 v13, 0x0

    if-eqz v0, :cond_3

    if-eq v0, v7, :cond_2

    if-eq v0, v12, :cond_1

    if-ne v0, v1, :cond_0

    iget-boolean v0, v6, LW1/o;->d:Z

    iget-object v1, v6, LW1/o;->c:LB1/p;

    iget-object v2, v6, LW1/o;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v14, v0

    move-object/from16 v0, p1

    goto/16 :goto_4

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-boolean v0, v6, LW1/o;->d:Z

    iget-object v2, v6, LW1/o;->c:LB1/p;

    iget-object v3, v6, LW1/o;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v14, v0

    move-object v15, v2

    move-object v5, v3

    goto/16 :goto_2

    :cond_2
    iget-object v0, v6, LW1/o;->c:LB1/p;

    iget-object v2, v6, LW1/o;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v3, p1

    goto/16 :goto_0

    :cond_3
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object v0, LB1/n;->a:LB1/n;

    sget-object v2, LB1/g;->d:LB1/g;

    invoke-virtual {v0, v2}, LB1/n;->x(LB1/g;)V

    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-nez v2, :cond_4

    new-instance v0, LW1/e;

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v15, 0x0

    const-string v16, "Accessibility Service not running."

    const/16 v17, 0x0

    const/16 v20, 0x1c

    move-object v14, v0

    invoke-direct/range {v14 .. v20}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_4
    iget-object v3, v6, LW1/o;->f:LW1/A;

    iget v4, v3, LW1/A;->c:I

    add-int/2addr v4, v7

    iput v4, v3, LW1/A;->c:I

    const/16 v5, 0xf

    if-le v4, v5, :cond_5

    iput v11, v3, LW1/A;->c:I

    iput-object v10, v3, LW1/A;->d:Ljava/lang/String;

    iput v11, v3, LW1/A;->e:I

    invoke-virtual {v2}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    iget-object v1, v6, LW1/o;->f:LW1/A;

    iget-object v1, v1, LW1/A;->a:LU0/e;

    invoke-virtual {v1, v0}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v1

    iget-object v2, v6, LW1/o;->f:LW1/A;

    iget-object v2, v2, LW1/A;->a:LU0/e;

    invoke-static {v0, v1}, LU0/e;->l(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)LX1/d;

    move-result-object v2

    iget-object v3, v2, LX1/d;->b:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v2, v2, LX1/d;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    new-instance v4, LW1/e;

    const-string v5, "Scrolled 15 times in a row without finding target. You are currently in app \'"

    const-string v7, "\' on screen \'"

    const-string v8, "\'. If the item is not here, try navigating to another section or folder."

    invoke-static {v5, v3, v7, v2, v8}, LC1/a;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-object v2, v6, LW1/o;->f:LW1/A;

    iget-object v2, v2, LW1/A;->a:LU0/e;

    invoke-static {v0, v1}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v8, 0x0

    const/16 v13, 0x18

    move-object v7, v4

    invoke-direct/range {v7 .. v13}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v4

    :cond_5
    sget-object v3, LB1/g;->f:LB1/g;

    invoke-virtual {v0, v3}, LB1/n;->x(LB1/g;)V

    invoke-virtual {v2}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    invoke-static {v0}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v0

    iget-object v3, v6, LW1/o;->f:LW1/A;

    iget-object v4, v6, LW1/o;->g:Ljava/lang/String;

    invoke-virtual {v9, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iget-object v5, v6, LW1/o;->g:Ljava/lang/String;

    iget-object v14, v6, LW1/o;->h:Ljava/lang/String;

    new-instance v15, LW1/i;

    invoke-direct {v15, v2, v5, v14, v7}, LW1/i;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Ljava/io/Serializable;Ljava/io/Serializable;I)V

    iput-object v2, v6, LW1/o;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object v0, v6, LW1/o;->c:LB1/p;

    iput v7, v6, LW1/o;->e:I

    invoke-static {v3, v4, v15, v6}, LW1/A;->n(LW1/A;Ljava/lang/String;Lk2/a;Ld2/h;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v8, :cond_6

    return-object v8

    :cond_6
    :goto_0
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    sget-object v4, LB1/n;->a:LB1/n;

    sget-object v4, LB1/n;->b:LB1/e;

    if-eqz v4, :cond_8

    sget-object v5, LB1/n;->b:LB1/e;

    if-eqz v5, :cond_7

    iget v5, v5, LB1/e;->A:I

    goto :goto_1

    :cond_7
    move v5, v11

    :goto_1
    add-int/2addr v5, v7

    iput v5, v4, LB1/e;->A:I

    :cond_8
    iget-object v4, v6, LW1/o;->f:LW1/A;

    iput-object v2, v6, LW1/o;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object v0, v6, LW1/o;->c:LB1/p;

    iput-boolean v3, v6, LW1/o;->d:Z

    iput v12, v6, LW1/o;->e:I

    invoke-static {v4, v6}, LW1/A;->b(LW1/A;Ld2/c;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v8, :cond_9

    return-object v8

    :cond_9
    move-object v15, v0

    move-object v5, v2

    move v14, v3

    :goto_2
    iget-object v0, v6, LW1/o;->f:LW1/A;

    invoke-virtual {v5}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v2

    if-eqz v2, :cond_a

    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v2

    if-eqz v2, :cond_a

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_3

    :cond_a
    move-object v2, v13

    :goto_3
    iput-object v5, v6, LW1/o;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object v15, v6, LW1/o;->c:LB1/p;

    iput-boolean v14, v6, LW1/o;->d:Z

    iput v1, v6, LW1/o;->e:I

    const-wide/16 v3, 0x1f40

    move-object v1, v15

    move-object/from16 v16, v5

    move-object/from16 v5, p0

    invoke-virtual/range {v0 .. v5}, LW1/A;->w(LB1/p;Ljava/lang/String;JLd2/h;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_b

    return-object v8

    :cond_b
    move-object v1, v15

    move-object/from16 v2, v16

    :goto_4
    check-cast v0, LW1/g;

    iget-object v3, v0, LW1/g;->b:Landroid/view/accessibility/AccessibilityNodeInfo;

    if-nez v3, :cond_c

    invoke-virtual {v2}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v3

    :cond_c
    iget-object v4, v0, LW1/g;->d:LB1/p;

    if-nez v4, :cond_d

    invoke-static {v3}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v4

    :cond_d
    invoke-virtual {v4, v1}, LB1/p;->c(LB1/p;)Z

    move-result v5

    if-eqz v5, :cond_f

    sget-object v5, LB1/n;->a:LB1/n;

    sget-object v5, LB1/n;->b:LB1/e;

    if-eqz v5, :cond_10

    sget-object v8, LB1/n;->b:LB1/e;

    if-eqz v8, :cond_e

    iget v8, v8, LB1/e;->B:I

    goto :goto_5

    :cond_e
    move v8, v11

    :goto_5
    add-int/2addr v8, v7

    iput v8, v5, LB1/e;->B:I

    goto :goto_6

    :cond_f
    sget-object v5, LB1/n;->a:LB1/n;

    sget-object v5, LB1/n;->b:LB1/e;

    if-eqz v5, :cond_10

    iput v11, v5, LB1/e;->B:I

    :cond_10
    :goto_6
    iget-object v5, v6, LW1/o;->f:LW1/A;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v13}, LW1/A;->u(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Ljava/lang/String;)V

    sget-object v2, LB1/n;->a:LB1/n;

    iget-object v5, v6, LW1/o;->g:Ljava/lang/String;

    invoke-virtual {v9, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v14, :cond_11

    const-string v8, "scroll dispatched"

    goto :goto_7

    :cond_11
    const-string v8, "scroll not dispatched"

    :goto_7
    if-eqz v14, :cond_12

    invoke-virtual {v4, v1}, LB1/p;->c(LB1/p;)Z

    move-result v9

    if-nez v9, :cond_12

    move v9, v7

    goto :goto_8

    :cond_12
    move v9, v11

    :goto_8
    invoke-virtual {v2, v5, v8, v9}, LB1/n;->o(Ljava/lang/String;Ljava/lang/String;Z)V

    sget-object v5, LB1/g;->h:LB1/g;

    invoke-virtual {v2, v5}, LB1/n;->x(LB1/g;)V

    iget-object v2, v6, LW1/o;->f:LW1/A;

    iget-object v2, v2, LW1/A;->a:LU0/e;

    invoke-virtual {v2, v3}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v2

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_13
    :goto_9
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_14

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v13, v9

    check-cast v13, LW1/f;

    iget-object v13, v13, LW1/f;->f:Landroid/graphics/Rect;

    iget v13, v13, Landroid/graphics/Rect;->top:I

    const/16 v15, 0x15e

    if-le v13, v15, :cond_13

    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_14
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v8

    const/4 v9, 0x6

    if-nez v8, :cond_15

    invoke-static {v5, v9}, LY1/i;->B0(Ljava/util/List;I)Ljava/util/List;

    move-result-object v15

    new-instance v5, LB1/a;

    const/16 v8, 0x10

    invoke-direct {v5, v8}, LB1/a;-><init>(I)V

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-string v16, "|"

    const/16 v20, 0x1e

    move-object/from16 v19, v5

    invoke-static/range {v15 .. v20}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v5

    goto :goto_a

    :cond_15
    invoke-static {v2, v9}, LY1/i;->B0(Ljava/util/List;I)Ljava/util/List;

    move-result-object v15

    new-instance v5, LB1/a;

    const/16 v8, 0x11

    invoke-direct {v5, v8}, LB1/a;-><init>(I)V

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-string v16, "|"

    const/16 v20, 0x1e

    move-object/from16 v19, v5

    invoke-static/range {v15 .. v20}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v5

    :goto_a
    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v8

    if-nez v8, :cond_16

    iget-object v8, v6, LW1/o;->f:LW1/A;

    iget-object v8, v8, LW1/A;->d:Ljava/lang/String;

    invoke-virtual {v5, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_16

    iget-object v8, v6, LW1/o;->f:LW1/A;

    iget v9, v8, LW1/A;->e:I

    add-int/2addr v9, v7

    iput v9, v8, LW1/A;->e:I

    if-lt v9, v12, :cond_17

    iput v11, v8, LW1/A;->c:I

    iput-object v10, v8, LW1/A;->d:Ljava/lang/String;

    iput v11, v8, LW1/A;->e:I

    iget-object v0, v8, LW1/A;->a:LU0/e;

    invoke-static {v3, v2}, LU0/e;->l(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)LX1/d;

    move-result-object v0

    iget-object v1, v0, LX1/d;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v0, v0, LX1/d;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    new-instance v4, LW1/e;

    iget-object v5, v6, LW1/o;->g:Ljava/lang/String;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Reached end of screen in direction \'"

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\'. Cannot scroll further in this view. Current screen: \'"

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\' in app \'"

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\'. If looking for a photo/document, try opening another folder like \'WhatsApp Images\', \'Screenshots\', or \'Downloads\'."

    invoke-static {v7, v1, v0}, LC1/a;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-object v0, v6, LW1/o;->f:LW1/A;

    iget-object v0, v0, LW1/A;->a:LU0/e;

    invoke-static {v3, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v8, 0x0

    const/16 v13, 0x18

    move-object v7, v4

    invoke-direct/range {v7 .. v13}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v4

    :cond_16
    iget-object v8, v6, LW1/o;->f:LW1/A;

    iput v11, v8, LW1/A;->e:I

    :cond_17
    iget-object v8, v6, LW1/o;->f:LW1/A;

    iput-object v5, v8, LW1/A;->d:Ljava/lang/String;

    new-instance v5, LW1/e;

    if-eqz v14, :cond_18

    iget-boolean v9, v0, LW1/g;->a:Z

    if-eqz v9, :cond_18

    move/from16 v16, v7

    goto :goto_b

    :cond_18
    move/from16 v16, v11

    :goto_b
    iget-object v9, v6, LW1/o;->g:Ljava/lang/String;

    iget v8, v8, LW1/A;->c:I

    iget-object v10, v6, LW1/o;->h:Ljava/lang/String;

    new-instance v12, Ljava/lang/StringBuilder;

    const-string v13, "Scrolled screen "

    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, " (scroll #"

    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v8, ", distance: "

    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, ")."

    invoke-static {v12, v10, v8}, LC1/a;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    iget-object v8, v6, LW1/o;->f:LW1/A;

    iget-object v8, v8, LW1/A;->a:LU0/e;

    invoke-static {v3, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v18

    if-eqz v14, :cond_19

    iget-boolean v0, v0, LW1/g;->a:Z

    if-eqz v0, :cond_19

    invoke-virtual {v4, v1}, LB1/p;->c(LB1/p;)Z

    move-result v0

    if-nez v0, :cond_19

    goto :goto_c

    :cond_19
    move v7, v11

    :goto_c
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v20

    const/16 v21, 0x8

    const/16 v19, 0x0

    move-object v15, v5

    invoke-direct/range {v15 .. v21}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v5
.end method
