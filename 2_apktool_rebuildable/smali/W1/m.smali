.class public final LW1/m;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:J

.field public g:I

.field public h:I

.field public i:Z

.field public j:I

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:LW1/A;

.field public final synthetic n:Ljava/lang/String;

.field public final synthetic o:Ljava/lang/String;

.field public final synthetic p:Ljava/lang/Integer;

.field public final synthetic q:Ljava/lang/Integer;

.field public final synthetic r:Z

.field public final synthetic s:Z

.field public final synthetic t:Ljava/lang/Integer;

.field public final synthetic u:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LW1/A;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZZLjava/lang/Integer;ZLb2/d;)V
    .locals 0

    iput-object p1, p0, LW1/m;->l:Ljava/lang/String;

    iput-object p2, p0, LW1/m;->m:LW1/A;

    iput-object p3, p0, LW1/m;->n:Ljava/lang/String;

    iput-object p4, p0, LW1/m;->o:Ljava/lang/String;

    iput-object p5, p0, LW1/m;->p:Ljava/lang/Integer;

    iput-object p6, p0, LW1/m;->q:Ljava/lang/Integer;

    iput-boolean p7, p0, LW1/m;->r:Z

    iput-boolean p8, p0, LW1/m;->s:Z

    iput-object p9, p0, LW1/m;->t:Ljava/lang/Integer;

    iput-boolean p10, p0, LW1/m;->u:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p11}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 13

    new-instance v12, LW1/m;

    iget-object v9, p0, LW1/m;->t:Ljava/lang/Integer;

    iget-boolean v10, p0, LW1/m;->u:Z

    iget-object v1, p0, LW1/m;->l:Ljava/lang/String;

    iget-object v2, p0, LW1/m;->m:LW1/A;

    iget-object v3, p0, LW1/m;->n:Ljava/lang/String;

    iget-object v4, p0, LW1/m;->o:Ljava/lang/String;

    iget-object v5, p0, LW1/m;->p:Ljava/lang/Integer;

    iget-object v6, p0, LW1/m;->q:Ljava/lang/Integer;

    iget-boolean v7, p0, LW1/m;->r:Z

    iget-boolean v8, p0, LW1/m;->s:Z

    move-object v0, v12

    move-object v11, p2

    invoke-direct/range {v0 .. v11}, LW1/m;-><init>(Ljava/lang/String;LW1/A;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZZLjava/lang/Integer;ZLb2/d;)V

    iput-object p1, v12, LW1/m;->k:Ljava/lang/Object;

    return-object v12
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LW1/m;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LW1/m;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LW1/m;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 68

    move-object/from16 v6, p0

    const-string v7, "download"

    const-string v8, "install"

    const-string v9, "click:"

    const-string v0, "menu"

    const-string v4, "url_bar"

    sget-object v13, Lc2/a;->b:Lc2/a;

    iget v14, v6, LW1/m;->j:I

    iget-object v15, v6, LW1/m;->l:Ljava/lang/String;

    iget-object v1, v6, LW1/m;->o:Ljava/lang/String;

    iget-object v2, v6, LW1/m;->n:Ljava/lang/String;

    iget-object v3, v6, LW1/m;->m:LW1/A;

    const-string v5, "Tap was dispatched for \'"

    const-string v10, "Tapped \'"

    const-string v11, ""

    const-string v12, "settings"

    move-object/from16 v21, v7

    const-string v7, "search"

    move-object/from16 v22, v8

    const-string v8, "input"

    move-object/from16 v24, v9

    const-string v9, "compile(...)"

    move-object/from16 v25, v0

    const-string v0, "chrome"

    move-object/from16 v26, v12

    const-string v12, "send"

    move-object/from16 v27, v8

    const-string v8, "VisualTaskOrchestrator"

    move-object/from16 v28, v4

    const-string v4, "ROOT"

    move-object/from16 v29, v7

    const-string v7, "toLowerCase(...)"

    move-object/from16 v30, v5

    packed-switch v14, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    iget-wide v0, v6, LW1/m;->f:J

    iget-boolean v2, v6, LW1/m;->i:Z

    iget-object v12, v6, LW1/m;->e:Ljava/lang/Object;

    check-cast v12, LB1/p;

    iget-object v13, v6, LW1/m;->d:Ljava/lang/Object;

    check-cast v13, Ljava/lang/String;

    iget-object v14, v6, LW1/m;->c:Ljava/lang/Object;

    check-cast v14, LW1/f;

    iget-object v5, v6, LW1/m;->b:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    move-wide/from16 v16, v0

    iget-object v0, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v6, v8

    move-object/from16 v18, v9

    move-object v8, v10

    move-object/from16 v33, v11

    move-object v1, v12

    move-object/from16 v37, v15

    move-object/from16 v10, v24

    const/4 v12, 0x0

    move-object v11, v3

    move-object v9, v4

    move-object v3, v14

    move-object v14, v0

    move-object/from16 v0, p1

    goto/16 :goto_65

    :pswitch_1
    iget-wide v0, v6, LW1/m;->f:J

    iget-boolean v2, v6, LW1/m;->i:Z

    iget-object v5, v6, LW1/m;->e:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v12, v6, LW1/m;->d:Ljava/lang/Object;

    check-cast v12, LW1/f;

    iget-object v14, v6, LW1/m;->c:Ljava/lang/Object;

    check-cast v14, Ljava/lang/String;

    move-wide/from16 v16, v0

    iget-object v0, v6, LW1/m;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/accessibility/AccessibilityNodeInfo;

    iget-object v1, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v18, v9

    move-object/from16 v36, v10

    move-object/from16 v33, v11

    move-object/from16 v37, v15

    move-object/from16 v10, v24

    move-object v11, v4

    move-object v9, v5

    move-object v15, v12

    move-object v12, v14

    move-object v14, v1

    move-object v1, v0

    move-object v0, v8

    :goto_0
    move v8, v2

    goto/16 :goto_64

    :pswitch_2
    iget-boolean v0, v6, LW1/m;->i:Z

    iget-object v1, v6, LW1/m;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, v6, LW1/m;->d:Ljava/lang/Object;

    check-cast v2, LW1/f;

    iget-object v5, v6, LW1/m;->c:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v12, v6, LW1/m;->b:Ljava/lang/Object;

    check-cast v12, Landroid/view/accessibility/AccessibilityNodeInfo;

    iget-object v14, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v14, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v18, v9

    move-object/from16 v36, v10

    move-object/from16 v33, v11

    move-object/from16 v37, v15

    move-object/from16 v10, v24

    move-object/from16 v40, v29

    move-object v9, v2

    move v2, v0

    move-object v0, v8

    move-object v8, v1

    move-object v1, v12

    move-object v12, v5

    move-object/from16 v5, p1

    goto/16 :goto_61

    :pswitch_3
    iget-boolean v0, v6, LW1/m;->i:Z

    iget-object v1, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    :cond_0
    move v15, v0

    goto/16 :goto_57

    :pswitch_4
    iget-boolean v0, v6, LW1/m;->i:Z

    iget-object v1, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto/16 :goto_56

    :pswitch_5
    iget-object v0, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v1, p1

    goto/16 :goto_55

    :pswitch_6
    iget v0, v6, LW1/m;->h:I

    iget v1, v6, LW1/m;->g:I

    iget-object v4, v6, LW1/m;->e:Ljava/lang/Object;

    check-cast v4, LB1/p;

    iget-object v5, v6, LW1/m;->d:Ljava/lang/Object;

    check-cast v5, Lkotlin/jvm/internal/t;

    iget-object v7, v6, LW1/m;->c:Ljava/lang/Object;

    check-cast v7, Ljava/util/List;

    iget-object v9, v6, LW1/m;->b:Ljava/lang/Object;

    check-cast v9, Landroid/view/accessibility/AccessibilityNodeInfo;

    iget-object v10, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v10, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v14, v10

    move-object/from16 v67, v8

    move v8, v0

    move-object/from16 v0, v67

    goto/16 :goto_52

    :pswitch_7
    iget v0, v6, LW1/m;->h:I

    iget v1, v6, LW1/m;->g:I

    iget-object v4, v6, LW1/m;->e:Ljava/lang/Object;

    check-cast v4, LB1/p;

    iget-object v5, v6, LW1/m;->d:Ljava/lang/Object;

    check-cast v5, Lkotlin/jvm/internal/t;

    iget-object v7, v6, LW1/m;->c:Ljava/lang/Object;

    check-cast v7, Ljava/util/List;

    iget-object v9, v6, LW1/m;->b:Ljava/lang/Object;

    check-cast v9, Landroid/view/accessibility/AccessibilityNodeInfo;

    iget-object v10, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v10, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v14, v10

    move-object/from16 v10, p1

    move-object/from16 v67, v8

    move v8, v0

    move-object/from16 v0, v67

    goto/16 :goto_4f

    :pswitch_8
    iget-object v1, v6, LW1/m;->b:Ljava/lang/Object;

    check-cast v1, LB1/p;

    iget-object v2, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v11, v0

    move-object/from16 v10, v26

    goto/16 :goto_47

    :pswitch_9
    iget-object v1, v6, LW1/m;->d:Ljava/lang/Object;

    check-cast v1, LB1/p;

    iget-object v2, v6, LW1/m;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    iget-object v4, v6, LW1/m;->b:Ljava/lang/Object;

    check-cast v4, Landroid/view/accessibility/AccessibilityNodeInfo;

    iget-object v5, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v11, v0

    move-object/from16 v10, v26

    move-object/from16 v0, p1

    move-object/from16 v67, v4

    move-object v4, v2

    move-object v2, v5

    move-object/from16 v5, v67

    goto/16 :goto_46

    :pswitch_a
    iget-object v1, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v11, v0

    move-object/from16 v10, v26

    goto/16 :goto_45

    :pswitch_b
    iget-object v1, v6, LW1/m;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    iget-object v2, v6, LW1/m;->b:Ljava/lang/Object;

    check-cast v2, Landroid/view/accessibility/AccessibilityNodeInfo;

    iget-object v4, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v11, v0

    move-object v5, v1

    move-object v1, v4

    move-object/from16 v10, v26

    move-object/from16 v0, p1

    goto/16 :goto_44

    :pswitch_c
    iget-boolean v0, v6, LW1/m;->i:Z

    iget-object v1, v6, LW1/m;->b:Ljava/lang/Object;

    check-cast v1, LW1/f;

    iget-object v2, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    :cond_1
    move v12, v0

    goto/16 :goto_2b

    :pswitch_d
    iget-boolean v0, v6, LW1/m;->i:Z

    iget-object v1, v6, LW1/m;->b:Ljava/lang/Object;

    check-cast v1, LW1/f;

    iget-object v2, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v10, v13

    goto/16 :goto_2a

    :pswitch_e
    iget-object v0, v6, LW1/m;->b:Ljava/lang/Object;

    check-cast v0, LW1/f;

    iget-object v1, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v15, v1

    move-object v10, v13

    move-object/from16 v1, p1

    goto/16 :goto_29

    :pswitch_f
    iget-boolean v0, v6, LW1/m;->i:Z

    iget-object v1, v6, LW1/m;->b:Ljava/lang/Object;

    check-cast v1, LB1/p;

    iget-object v4, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v8, v0

    move-object v5, v6

    move-object/from16 v36, v10

    goto/16 :goto_20

    :pswitch_10
    iget-boolean v0, v6, LW1/m;->i:Z

    iget-object v1, v6, LW1/m;->b:Ljava/lang/Object;

    check-cast v1, LB1/p;

    iget-object v4, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v15, v4

    move-object v5, v6

    move-object/from16 v36, v10

    move-object v4, v13

    goto/16 :goto_1f

    :pswitch_11
    iget v0, v6, LW1/m;->g:I

    iget-object v1, v6, LW1/m;->b:Ljava/lang/Object;

    check-cast v1, LB1/p;

    iget-object v4, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v15, v4

    move-object v5, v6

    move-object/from16 v36, v10

    move-object v4, v13

    move v6, v0

    move-object/from16 v0, p1

    goto/16 :goto_1d

    :pswitch_12
    move-object/from16 v32, v8

    move-object v14, v9

    iget-wide v8, v6, LW1/m;->f:J

    iget-object v5, v6, LW1/m;->b:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    move-object/from16 v33, v5

    iget-object v5, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v5, Lt2/t;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v35, v1

    move-object/from16 v36, v10

    move-object/from16 v34, v14

    move-object/from16 v5, v33

    move-object/from16 v33, v11

    move-object v11, v15

    goto/16 :goto_6

    :pswitch_13
    move-object/from16 v32, v8

    move-object v14, v9

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object v5, v6, LW1/m;->k:Ljava/lang/Object;

    check-cast v5, Lt2/t;

    invoke-static {v15}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v8

    if-nez v8, :cond_2

    invoke-static {v15}, LB1/n;->c(Ljava/lang/String;)V

    :cond_2
    sget-object v8, LB1/n;->a:LB1/n;

    sget-object v9, LB1/g;->d:LB1/g;

    invoke-virtual {v8, v9}, LB1/n;->x(LB1/g;)V

    const/4 v8, 0x0

    iput v8, v3, LW1/A;->c:I

    iput-object v11, v3, LW1/A;->d:Ljava/lang/String;

    iput v8, v3, LW1/A;->e:I

    sget-object v8, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {}, LU0/e;->r()Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    move-result-object v8

    if-nez v8, :cond_3

    new-instance v0, LW1/e;

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v34, 0x0

    const-string v35, "Accessibility Service is not enabled. Please enable it in Settings."

    const/16 v36, 0x0

    const/16 v39, 0x1c

    move-object/from16 v33, v0

    invoke-direct/range {v33 .. v39}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_3
    invoke-static {v3, v2, v1}, LW1/A;->l(LW1/A;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_4

    new-instance v0, LW1/e;

    const-string v1, "Sensitive action detected (\'"

    const-string v3, "\'). Please ask the user for explicit confirmation before proceeding."

    invoke-static {v1, v2, v3}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v35

    const/16 v37, 0x1

    const/16 v38, 0x0

    const/16 v34, 0x0

    const/16 v36, 0x0

    const/16 v39, 0x14

    move-object/from16 v33, v0

    invoke-direct/range {v33 .. v39}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_4
    invoke-virtual {v8}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v9

    if-eqz v9, :cond_5

    invoke-virtual {v9}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v33

    if-eqz v33, :cond_5

    invoke-virtual/range {v33 .. v33}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v33

    goto :goto_1

    :cond_5
    const/16 v33, 0x0

    :goto_1
    if-nez v33, :cond_6

    move-object/from16 v33, v11

    move-object/from16 v34, v14

    move-object/from16 v14, v33

    goto :goto_2

    :cond_6
    move-object/from16 v34, v14

    move-object/from16 v14, v33

    move-object/from16 v33, v11

    :goto_2
    sget-object v11, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v11, v4, v14, v11, v7}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v35, v1

    invoke-virtual {v2, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v7, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v36, v10

    const-string v10, "com.google.android.gm"

    invoke-static {v14, v10}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_d

    invoke-static {v1, v12}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_7

    const-string v10, "send email"

    invoke-static {v1, v10}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_7

    const-string v10, "send message"

    invoke-static {v1, v10}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_d

    :cond_7
    invoke-virtual {v15, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v7, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v10, "email"

    invoke-static {v1, v10}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v10

    if-nez v10, :cond_8

    const-string v10, "gmail"

    invoke-static {v1, v10}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_9

    :cond_8
    invoke-static {v1, v12}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v10

    if-nez v10, :cond_a

    const-string v10, "email this"

    invoke-static {v1, v10}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v10

    if-nez v10, :cond_a

    const-string v10, "mail this"

    invoke-static {v1, v10}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_9

    goto :goto_3

    :cond_9
    new-instance v0, LW1/e;

    invoke-static {v3, v8}, LW1/A;->a(LW1/A;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;)Ljava/lang/String;

    move-result-object v40

    const/4 v1, 0x0

    invoke-static {v1}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v42

    const-string v39, "Blocked Gmail Send: the active user request did not explicitly ask to send an email. No message was sent."

    const/16 v41, 0x0

    const/16 v38, 0x0

    const/16 v43, 0x8

    move-object/from16 v37, v0

    invoke-direct/range {v37 .. v43}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_a
    :goto_3
    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v1

    invoke-virtual {v1, v9}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_b

    goto :goto_5

    :cond_b
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_4
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_d

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LW1/f;

    invoke-virtual {v11}, LW1/f;->f()Ljava/lang/String;

    move-result-object v11

    const-string v14, "add at least one recipient"

    move-object/from16 p1, v10

    const/4 v10, 0x1

    invoke-static {v11, v14, v10}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v11

    if-eqz v11, :cond_c

    new-instance v0, LW1/e;

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9, v1}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v40

    const/4 v1, 0x0

    invoke-static {v1}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v42

    const-string v39, "Blocked Gmail Send because Gmail says no recipient is present. Add and verify the intended recipient first."

    const/16 v41, 0x0

    const/16 v38, 0x0

    const/16 v43, 0x8

    move-object/from16 v37, v0

    invoke-direct/range {v37 .. v43}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_c
    move-object/from16 v10, p1

    goto :goto_4

    :cond_d
    :goto_5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    move-object v11, v15

    iget-wide v14, v3, LW1/A;->f:J

    sub-long v14, v9, v14

    const-wide/16 v37, 0x118

    cmp-long v1, v14, v37

    if-gez v1, :cond_f

    sub-long v14, v37, v14

    iput-object v5, v6, LW1/m;->k:Ljava/lang/Object;

    iput-object v8, v6, LW1/m;->b:Ljava/lang/Object;

    iput-wide v9, v6, LW1/m;->f:J

    const/4 v1, 0x1

    iput v1, v6, LW1/m;->j:I

    invoke-static {v14, v15, v6}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v13, :cond_e

    return-object v13

    :cond_e
    move-object v5, v8

    move-wide v8, v9

    :goto_6
    move-object v14, v5

    move-wide v9, v8

    goto :goto_7

    :cond_f
    move-object v14, v8

    :goto_7
    iget-object v1, v6, LW1/m;->p:Ljava/lang/Integer;

    const-string v5, "browser"

    const-string v8, " "

    const-string v15, ")"

    move-object/from16 v37, v11

    if-eqz v1, :cond_3d

    iget-object v11, v6, LW1/m;->q:Ljava/lang/Integer;

    if-eqz v11, :cond_3d

    move-object/from16 v38, v13

    new-instance v13, Lp2/c;

    invoke-direct {v13}, Lp2/c;-><init>()V

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-virtual {v13, v6}, Lp2/c;->f(I)Z

    move-result v6

    if-eqz v6, :cond_3c

    new-instance v6, Lp2/c;

    invoke-direct {v6}, Lp2/c;-><init>()V

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v13

    invoke-virtual {v6, v13}, Lp2/c;->f(I)Z

    move-result v6

    if-eqz v6, :cond_3c

    invoke-static {v3}, LW1/A;->h(LW1/A;)LW1/d;

    move-result-object v6

    invoke-virtual {v6}, LW1/d;->c()Ll0/d;

    move-result-object v6

    invoke-virtual {v6}, Ll0/d;->q()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_3c

    new-instance v6, Landroid/util/DisplayMetrics;

    invoke-direct {v6}, Landroid/util/DisplayMetrics;-><init>()V

    const-string v13, "window"

    move-wide/from16 v39, v9

    invoke-virtual {v14, v13}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v9

    instance-of v10, v9, Landroid/view/WindowManager;

    if-eqz v10, :cond_10

    check-cast v9, Landroid/view/WindowManager;

    goto :goto_8

    :cond_10
    const/4 v9, 0x0

    :goto_8
    if-eqz v9, :cond_11

    invoke-interface {v9}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v9

    if-eqz v9, :cond_11

    invoke-virtual {v9, v6}, Landroid/view/Display;->getRealMetrics(Landroid/util/DisplayMetrics;)V

    :cond_11
    iget v9, v6, Landroid/util/DisplayMetrics;->widthPixels:I

    if-lez v9, :cond_12

    iget v9, v6, Landroid/util/DisplayMetrics;->heightPixels:I

    if-gtz v9, :cond_13

    :cond_12
    invoke-virtual {v14}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v9

    invoke-virtual {v9}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v9

    invoke-virtual {v6, v9}, Landroid/util/DisplayMetrics;->setTo(Landroid/util/DisplayMetrics;)V

    :cond_13
    new-instance v9, Lkotlin/jvm/internal/r;

    invoke-direct {v9}, Lkotlin/jvm/internal/r;-><init>()V

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v10

    int-to-float v10, v10

    const/high16 v16, 0x447a0000    # 1000.0f

    div-float v10, v10, v16

    move-object/from16 p1, v13

    iget v13, v6, Landroid/util/DisplayMetrics;->widthPixels:I

    int-to-float v13, v13

    mul-float/2addr v10, v13

    iput v10, v9, Lkotlin/jvm/internal/r;->b:F

    new-instance v10, Lkotlin/jvm/internal/r;

    invoke-direct {v10}, Lkotlin/jvm/internal/r;-><init>()V

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v13

    int-to-float v13, v13

    div-float v13, v13, v16

    move-object/from16 v41, v12

    iget v12, v6, Landroid/util/DisplayMetrics;->heightPixels:I

    int-to-float v12, v12

    mul-float/2addr v13, v12

    iput v13, v10, Lkotlin/jvm/internal/r;->b:F

    invoke-virtual {v14}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v12

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v13

    invoke-virtual {v13, v12}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v13

    move-object/from16 v42, v12

    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_9
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_16

    move-object/from16 v43, v6

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v16, v6

    check-cast v16, LW1/f;

    invoke-virtual/range {v16 .. v16}, LW1/f;->i()Z

    move-result v17

    if-eqz v17, :cond_15

    move-object/from16 v17, v13

    invoke-virtual/range {v16 .. v16}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v13

    move-object/from16 v44, v15

    iget v15, v9, Lkotlin/jvm/internal/r;->b:F

    float-to-int v15, v15

    move-object/from16 v45, v11

    iget v11, v10, Lkotlin/jvm/internal/r;->b:F

    float-to-int v11, v11

    invoke-virtual {v13, v15, v11}, Landroid/graphics/Rect;->contains(II)Z

    move-result v11

    if-eqz v11, :cond_14

    invoke-virtual {v12, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_14
    :goto_a
    move-object/from16 v13, v17

    move-object/from16 v6, v43

    move-object/from16 v15, v44

    move-object/from16 v11, v45

    goto :goto_9

    :cond_15
    move-object/from16 v45, v11

    move-object/from16 v17, v13

    move-object/from16 v44, v15

    goto :goto_a

    :cond_16
    move-object/from16 v43, v6

    move-object/from16 v45, v11

    move-object/from16 v44, v15

    invoke-virtual {v12}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-nez v11, :cond_17

    move-object v15, v0

    move-object/from16 v46, v1

    move-object/from16 v47, v9

    move-object/from16 v48, v10

    const/4 v11, 0x0

    goto :goto_d

    :cond_17
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-nez v12, :cond_18

    move-object v15, v0

    move-object/from16 v46, v1

    move-object/from16 v47, v9

    move-object/from16 v48, v10

    goto :goto_d

    :cond_18
    move-object v12, v11

    check-cast v12, LW1/f;

    invoke-virtual {v12}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v13

    invoke-virtual {v13}, Landroid/graphics/Rect;->width()I

    move-result v13

    move-object v15, v0

    move-object/from16 v46, v1

    int-to-long v0, v13

    invoke-virtual {v12}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v12

    invoke-virtual {v12}, Landroid/graphics/Rect;->height()I

    move-result v12

    int-to-long v12, v12

    mul-long/2addr v0, v12

    :goto_b
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object v13, v12

    check-cast v13, LW1/f;

    invoke-virtual {v13}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v16

    move-object/from16 v17, v11

    invoke-virtual/range {v16 .. v16}, Landroid/graphics/Rect;->width()I

    move-result v11

    move-object/from16 v16, v12

    int-to-long v11, v11

    invoke-virtual {v13}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v13

    invoke-virtual {v13}, Landroid/graphics/Rect;->height()I

    move-result v13

    move-object/from16 v47, v9

    move-object/from16 v48, v10

    int-to-long v9, v13

    mul-long/2addr v11, v9

    cmp-long v9, v0, v11

    if-lez v9, :cond_19

    move-wide v0, v11

    move-object/from16 v11, v16

    goto :goto_c

    :cond_19
    move-object/from16 v11, v17

    :goto_c
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-nez v9, :cond_3b

    :goto_d
    check-cast v11, LW1/f;

    if-eqz v11, :cond_23

    invoke-virtual {v11}, LW1/f;->d()Z

    move-result v0

    if-eqz v0, :cond_23

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v0, v4, v2, v0, v7}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "\\b(icon|button|item|the|on|screen)\\b"

    const-string v6, "replaceAll(...)"

    move-object/from16 v9, v34

    invoke-static {v1, v9, v0, v8, v6}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "[^a-z0-9]+"

    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v9, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v6, 0x0

    invoke-static {v6}, Ls2/j;->Y0(I)V

    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/regex/Matcher;->find()Z

    move-result v6

    if-nez v6, :cond_1a

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    goto :goto_e

    :cond_1a
    new-instance v6, Ljava/util/ArrayList;

    const/16 v8, 0xa

    invoke-direct {v6, v8}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v8, 0x0

    :cond_1b
    invoke-static {v1, v0, v8, v6}, LC1/a;->h(Ljava/util/regex/Matcher;Ljava/lang/String;ILjava/util/ArrayList;)I

    move-result v8

    invoke-virtual {v1}, Ljava/util/regex/Matcher;->find()Z

    move-result v9

    if-nez v9, :cond_1b

    invoke-static {v0, v8, v6}, LC1/a;->A(Ljava/lang/String;ILjava/util/ArrayList;)V

    move-object v0, v6

    :goto_e
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1c
    :goto_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v8, v6

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    const/4 v9, 0x3

    if-lt v8, v9, :cond_1c

    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_f

    :cond_1d
    invoke-virtual {v11}, LW1/f;->f()Ljava/lang/String;

    move-result-object v0

    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v6, v4, v0, v6, v7}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_22

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_1e

    goto :goto_10

    :cond_1e
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_20

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v0, v6}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_1f

    goto :goto_11

    :cond_20
    :goto_10
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v1, v4, v2, v1, v7}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_21

    goto :goto_11

    :cond_21
    new-instance v0, LW1/e;

    invoke-virtual {v11}, LW1/f;->f()Ljava/lang/String;

    move-result-object v1

    const-string v4, "The screen point lands on \'"

    const-string v5, "\', which does not match \'"

    const-string v6, "\'. No tap was made."

    invoke-static {v4, v1, v5, v2, v6}, LC1/a;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v23

    invoke-static {v3, v14}, LW1/A;->a(LW1/A;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;)Ljava/lang/String;

    move-result-object v24

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x18

    move-object/from16 v21, v0

    invoke-direct/range {v21 .. v27}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_22
    :goto_11
    invoke-virtual {v11}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Rect;->exactCenterX()F

    move-result v0

    move-object/from16 v10, v47

    iput v0, v10, Lkotlin/jvm/internal/r;->b:F

    invoke-virtual {v11}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Rect;->exactCenterY()F

    move-result v0

    move-object/from16 v12, v48

    iput v0, v12, Lkotlin/jvm/internal/r;->b:F

    goto :goto_12

    :cond_23
    move-object/from16 v10, v47

    move-object/from16 v12, v48

    :goto_12
    invoke-virtual {v14}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    if-eqz v0, :cond_25

    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v0

    if-eqz v0, :cond_25

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_24

    goto :goto_14

    :cond_24
    move-object v11, v0

    move-object v13, v15

    :goto_13
    const/4 v0, 0x1

    goto :goto_15

    :cond_25
    :goto_14
    move-object v13, v15

    move-object/from16 v11, v33

    goto :goto_13

    :goto_15
    invoke-static {v11, v13, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-nez v1, :cond_27

    invoke-static {v11, v5, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_26

    goto :goto_16

    :cond_26
    const/4 v11, 0x0

    goto :goto_17

    :cond_27
    :goto_16
    const/4 v11, 0x1

    :goto_17
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v0, v4, v2, v0, v7}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "enter"

    const-string v4, "create"

    const-string v5, "arrow"

    const-string v6, "submit"

    const-string v7, "generate"

    const-string v8, ", "

    if-eqz v11, :cond_2b

    invoke-virtual/range {v46 .. v46}, Ljava/lang/Integer;->intValue()I

    move-result v9

    const/16 v13, 0x352

    if-lt v9, v13, :cond_28

    invoke-virtual/range {v45 .. v45}, Ljava/lang/Integer;->intValue()I

    move-result v9

    const/16 v13, 0x96

    if-gt v9, v13, :cond_28

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Blocked accidental tap on Chrome 3-dots menu button at ("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object/from16 v15, v46

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v9, v45

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-object/from16 v13, v44

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v1, v32

    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, LW1/e;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v3, 0x0

    const-string v4, "Refusing to click Chrome 3-dots browser menu. Stay on the web creation page."

    const/4 v5, 0x0

    const/16 v8, 0x1c

    move-object v2, v0

    invoke-direct/range {v2 .. v8}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_28
    move/from16 v16, v11

    move-object/from16 v11, v32

    move-object/from16 v13, v44

    move-object/from16 v9, v45

    move-object/from16 v15, v46

    invoke-static {v0, v7}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v17

    if-nez v17, :cond_2c

    invoke-static {v0, v6}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v17

    if-nez v17, :cond_2c

    invoke-static {v0, v5}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v17

    if-nez v17, :cond_2c

    invoke-static {v0, v4}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v17

    if-nez v17, :cond_2c

    invoke-static {v0, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v17

    if-nez v17, :cond_2c

    move-object/from16 v32, v14

    move-object/from16 v14, v41

    invoke-static {v0, v14}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v17

    if-eqz v17, :cond_29

    move-object/from16 v41, v14

    goto/16 :goto_18

    :cond_29
    move-object/from16 v41, v14

    const-string v14, "video"

    invoke-static {v0, v14}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v14

    if-nez v14, :cond_2a

    const-string v14, "720p"

    invoke-static {v0, v14}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v14

    if-nez v14, :cond_2a

    const-string v14, "8s"

    invoke-static {v0, v14}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v14

    if-nez v14, :cond_2a

    const-string v14, "x1"

    invoke-static {v0, v14}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v14

    if-nez v14, :cond_2a

    const-string v14, "frames"

    invoke-static {v0, v14}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v14

    if-nez v14, :cond_2a

    const-string v14, "omni"

    invoke-static {v0, v14}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v14

    if-nez v14, :cond_2a

    const-string v14, "ingredients"

    invoke-static {v0, v14}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v14

    if-eqz v14, :cond_2d

    :cond_2a
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Blocked accidental tap on Google Flow settings chip: \'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' at ("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, LW1/e;

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v2, 0x0

    const-string v3, "Refusing to click video settings chip. The prompt is ready; click the Generate arrow [\u2192] on the right to start."

    const/4 v4, 0x0

    const/16 v7, 0x1c

    move-object v1, v0

    invoke-direct/range {v1 .. v7}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_2b
    move/from16 v16, v11

    move-object/from16 v11, v32

    move-object/from16 v13, v44

    move-object/from16 v9, v45

    move-object/from16 v15, v46

    :cond_2c
    move-object/from16 v32, v14

    :cond_2d
    :goto_18
    iget v14, v10, Lkotlin/jvm/internal/r;->b:F

    invoke-static {v3}, LW1/A;->d(LW1/A;)F

    move-result v17

    sub-float v14, v14, v17

    invoke-static {v14}, Ljava/lang/Math;->abs(F)F

    move-result v14

    const/high16 v17, 0x41f00000    # 30.0f

    cmpg-float v14, v14, v17

    if-gez v14, :cond_2e

    iget v14, v12, Lkotlin/jvm/internal/r;->b:F

    invoke-static {v3}, LW1/A;->e(LW1/A;)F

    move-result v18

    sub-float v14, v14, v18

    invoke-static {v14}, Ljava/lang/Math;->abs(F)F

    move-result v14

    cmpg-float v14, v14, v17

    if-gez v14, :cond_2e

    move-object/from16 v46, v15

    iget-wide v14, v3, LW1/A;->f:J

    sub-long v14, v39, v14

    const-wide/16 v17, 0x708

    cmp-long v14, v14, v17

    if-gez v14, :cond_2f

    iget v0, v10, Lkotlin/jvm/internal/r;->b:F

    iget v1, v12, Lkotlin/jvm/internal/r;->b:F

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Suppressed rapid duplicate click at ("

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, LW1/e;

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v2, 0x1

    const-string v3, "Already tapped at this location. Waiting for UI update."

    const/4 v4, 0x0

    const/16 v7, 0x1c

    move-object v1, v0

    invoke-direct/range {v1 .. v7}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_2e
    move-object/from16 v46, v15

    :cond_2f
    invoke-static {v0, v7}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_32

    invoke-static {v0, v6}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_32

    invoke-static {v0, v5}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_32

    invoke-static {v0, v4}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_32

    invoke-static {v0, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_32

    move-object/from16 v14, v41

    invoke-static {v0, v14}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_30

    goto :goto_19

    :cond_30
    invoke-virtual/range {v46 .. v46}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v1, 0x320

    if-lt v0, v1, :cond_31

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v1, 0x370

    if-lt v0, v1, :cond_31

    goto :goto_19

    :cond_31
    move-object/from16 v15, v32

    goto/16 :goto_1c

    :cond_32
    :goto_19
    invoke-virtual/range {v32 .. v32}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->G()Z

    move-result v0

    if-nez v0, :cond_31

    if-eqz v16, :cond_31

    move-object/from16 v0, p1

    move-object/from16 v15, v32

    invoke-virtual {v15, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Landroid/view/WindowManager;

    if-eqz v1, :cond_33

    move-object v5, v0

    check-cast v5, Landroid/view/WindowManager;

    goto :goto_1a

    :cond_33
    const/4 v5, 0x0

    :goto_1a
    new-instance v0, Landroid/util/DisplayMetrics;

    invoke-direct {v0}, Landroid/util/DisplayMetrics;-><init>()V

    if-eqz v5, :cond_34

    invoke-interface {v5}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v1

    if-eqz v1, :cond_34

    invoke-virtual {v1, v0}, Landroid/view/Display;->getRealMetrics(Landroid/util/DisplayMetrics;)V

    goto :goto_1b

    :cond_34
    move-object/from16 v1, v43

    iget v1, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    iput v1, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    const/16 v1, 0x968

    iput v1, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    :goto_1b
    iget v1, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    int-to-float v1, v1

    const v4, 0x3f6eecc0    # 0.9333f

    mul-float/2addr v1, v4

    iget v0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    int-to-float v0, v0

    const v4, 0x3f71a9fc    # 0.944f

    mul-float/2addr v0, v4

    iget v4, v10, Lkotlin/jvm/internal/r;->b:F

    iget v5, v12, Lkotlin/jvm/internal/r;->b:F

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Snapping Generate/Submit arrow click from ("

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v4, ") -> exact button center ("

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v11, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iput v1, v10, Lkotlin/jvm/internal/r;->b:F

    iput v0, v12, Lkotlin/jvm/internal/r;->b:F

    :goto_1c
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-static {v3, v0, v1}, LW1/A;->q(LW1/A;J)V

    iget v0, v10, Lkotlin/jvm/internal/r;->b:F

    invoke-static {v3, v0}, LW1/A;->o(LW1/A;F)V

    iget v0, v12, Lkotlin/jvm/internal/r;->b:F

    invoke-static {v3, v0}, LW1/A;->p(LW1/A;F)V

    iget v0, v10, Lkotlin/jvm/internal/r;->b:F

    iget v1, v12, Lkotlin/jvm/internal/r;->b:F

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Direct visual tap at normalized ("

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object/from16 v5, v46

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ") -> physical ("

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v11, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static/range {v42 .. v42}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v1

    sget-object v0, LB1/n;->a:LB1/n;

    sget-object v4, LB1/g;->f:LB1/g;

    invoke-virtual {v0, v4}, LB1/n;->x(LB1/g;)V

    const-string v0, "visual-click:"

    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v4, LW1/i;

    const/4 v5, 0x0

    invoke-direct {v4, v15, v10, v12, v5}, LW1/i;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Ljava/io/Serializable;Ljava/io/Serializable;I)V

    move-object/from16 v5, p0

    iput-object v15, v5, LW1/m;->k:Ljava/lang/Object;

    iput-object v1, v5, LW1/m;->b:Ljava/lang/Object;

    move/from16 v6, v16

    iput v6, v5, LW1/m;->g:I

    const/4 v7, 0x2

    iput v7, v5, LW1/m;->j:I

    invoke-static {v3, v0, v4, v5}, LW1/A;->n(LW1/A;Ljava/lang/String;Lk2/a;Ld2/h;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v4, v38

    if-ne v0, v4, :cond_35

    return-object v4

    :cond_35
    :goto_1d
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v6, :cond_36

    const-wide/16 v6, 0x320

    goto :goto_1e

    :cond_36
    const-wide/16 v6, 0x190

    :goto_1e
    iput-object v15, v5, LW1/m;->k:Ljava/lang/Object;

    iput-object v1, v5, LW1/m;->b:Ljava/lang/Object;

    iput-boolean v0, v5, LW1/m;->i:Z

    const/4 v8, 0x3

    iput v8, v5, LW1/m;->j:I

    invoke-static {v6, v7, v5}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v4, :cond_37

    return-object v4

    :cond_37
    :goto_1f
    iput-object v15, v5, LW1/m;->k:Ljava/lang/Object;

    iput-object v1, v5, LW1/m;->b:Ljava/lang/Object;

    iput-boolean v0, v5, LW1/m;->i:Z

    const/4 v6, 0x4

    iput v6, v5, LW1/m;->j:I

    invoke-static {v3, v5}, LW1/A;->b(LW1/A;Ld2/c;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v4, :cond_38

    return-object v4

    :cond_38
    move v8, v0

    move-object v4, v15

    :goto_20
    invoke-virtual {v4}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v4

    invoke-virtual {v4, v0}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v4

    invoke-static {v0}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v6

    invoke-virtual {v6, v1}, LB1/p;->c(LB1/p;)Z

    move-result v1

    new-instance v6, LW1/e;

    if-nez v8, :cond_39

    const-string v1, "Tap could not be dispatched for \'"

    const-string v7, "\'. No action was completed."

    invoke-static {v1, v2, v7}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :goto_21
    move-object v9, v1

    goto :goto_22

    :cond_39
    if-nez v1, :cond_3a

    const-string v1, "\' and observed a screen change, but the requested result is not semantically verified. Inspect the fresh screen before continuing."

    move-object/from16 v7, v36

    invoke-static {v7, v2, v1}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_21

    :cond_3a
    const-string v1, "\', but a screen change was not detected. Do not claim it succeeded; inspect the screen before deciding what to do next."

    move-object/from16 v7, v30

    invoke-static {v7, v2, v1}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_21

    :goto_22
    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v4}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v10

    const/4 v0, 0x0

    invoke-static {v0}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v12

    const/16 v13, 0x8

    const/4 v11, 0x0

    move-object v7, v6

    invoke-direct/range {v7 .. v13}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v6

    :cond_3b
    move-wide/from16 v16, v0

    move-object/from16 v18, v11

    move-object v13, v15

    move-object/from16 v0, v30

    move-object/from16 v11, v32

    move-object/from16 v10, v38

    move-object/from16 v38, p1

    move-object/from16 p1, v6

    move-object v15, v14

    move-object/from16 v6, p0

    move-object/from16 v6, p1

    move-wide/from16 v0, v16

    move-object/from16 v11, v18

    move-object/from16 p1, v38

    move-object/from16 v9, v47

    move-object/from16 v38, v10

    move-object v15, v13

    move-object/from16 v10, v48

    goto/16 :goto_b

    :cond_3c
    move-object/from16 v6, p0

    move-object v13, v0

    move-object v1, v15

    move-object/from16 v0, v30

    move-object/from16 v11, v32

    move-object/from16 v9, v34

    move-object/from16 v10, v38

    move-object v15, v14

    :goto_23
    move-object/from16 v12, v35

    goto :goto_24

    :cond_3d
    move-object v10, v13

    move-object v1, v15

    move-object/from16 v11, v32

    move-object/from16 v9, v34

    move-object v13, v0

    move-object v15, v14

    move-object/from16 v0, v30

    goto :goto_23

    :goto_24
    invoke-static {v3, v2, v12}, LW1/A;->k(LW1/A;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v14

    if-eqz v14, :cond_3e

    new-instance v0, LW1/e;

    const-string v1, "Refusing to click \'"

    const-string v4, "\'. Do not clear or erase the search input! Instead, click a matching result/folder from the list below, or submit."

    invoke-static {v1, v2, v4}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v40

    invoke-static {v3, v15}, LW1/A;->a(LW1/A;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;)Ljava/lang/String;

    move-result-object v41

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v39, 0x0

    const/16 v44, 0x18

    move-object/from16 v38, v0

    invoke-direct/range {v38 .. v44}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_3e
    const-string v63, "ingredients"

    const-string v64, "omni 1.1 flash"

    const-string v45, "16:9"

    const-string v46, "9:16"

    const-string v47, "360p"

    const-string v48, "480p"

    const-string v49, "720p"

    const-string v50, "1080p"

    const-string v51, "4s"

    const-string v52, "6s"

    const-string v53, "8s"

    const-string v54, "10s"

    const-string v55, "12s"

    const-string v56, "15s"

    const-string v57, "x1"

    const-string v58, "x2"

    const-string v59, "x3"

    const-string v60, "x4"

    const-string v61, "x5"

    const-string v62, "frames"

    const-string v65, "omni"

    const-string v66, "veo 2"

    filled-new-array/range {v45 .. v66}, [Ljava/lang/String;

    move-result-object v14

    invoke-static {v14}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v14

    invoke-static {v2}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v30

    move-object/from16 p1, v5

    invoke-virtual/range {v30 .. v30}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v30, v0

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v5, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v7, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v14, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3f

    const-string v5, "\\d+[sp]|x\\d+|\\d+[sS]ec?"

    invoke-static {v5, v9, v0}, LC1/a;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_40

    :cond_3f
    move-object v7, v2

    move-object v11, v3

    goto/16 :goto_7d

    :cond_40
    invoke-static {v3, v15}, LW1/A;->j(LW1/A;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;)Z

    move-result v0

    if-eqz v0, :cond_48

    move-object/from16 v0, v29

    invoke-static {v2, v0}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_42

    const-string v5, "search bar"

    const/4 v14, 0x1

    invoke-static {v2, v5, v14}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_42

    move-object/from16 v5, v28

    invoke-static {v2, v5, v14}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v28

    if-eqz v28, :cond_41

    goto :goto_26

    :cond_41
    move-object/from16 v44, v1

    move-object/from16 v34, v5

    :goto_25
    move-object/from16 v28, v13

    goto/16 :goto_2c

    :cond_42
    move-object/from16 v5, v28

    :goto_26
    invoke-virtual {v15}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v14

    move-object/from16 v28, v13

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v13

    invoke-virtual {v13, v14}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v13

    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_27
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v29

    if-eqz v29, :cond_45

    move-object/from16 v44, v1

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v29, v1

    check-cast v29, LW1/f;

    invoke-virtual/range {v29 .. v29}, LW1/f;->i()Z

    move-result v32

    if-eqz v32, :cond_44

    invoke-virtual/range {v29 .. v29}, LW1/f;->j()Z

    move-result v32

    if-nez v32, :cond_44

    move-object/from16 v32, v13

    invoke-virtual/range {v29 .. v29}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v13

    iget v13, v13, Landroid/graphics/Rect;->top:I

    move-object/from16 v34, v5

    const/16 v5, 0xfa

    if-le v13, v5, :cond_43

    invoke-virtual/range {v29 .. v29}, LW1/f;->g()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_43

    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_43
    :goto_28
    move-object/from16 v13, v32

    move-object/from16 v5, v34

    move-object/from16 v1, v44

    goto :goto_27

    :cond_44
    move-object/from16 v34, v5

    move-object/from16 v32, v13

    goto :goto_28

    :cond_45
    move-object/from16 v44, v1

    move-object/from16 v34, v5

    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_49

    invoke-static {v14}, LY1/i;->p0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LW1/f;

    invoke-virtual {v0}, LW1/f;->f()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Re-routing search bar click on search results page to top result link: \'"

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\'"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v11, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v1, LW1/j;

    const/4 v2, 0x0

    invoke-direct {v1, v15, v0, v2}, LW1/j;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;LW1/f;I)V

    iput-object v15, v6, LW1/m;->k:Ljava/lang/Object;

    iput-object v0, v6, LW1/m;->b:Ljava/lang/Object;

    const/4 v2, 0x5

    iput v2, v6, LW1/m;->j:I

    const-string v2, "click-search-result"

    invoke-static {v3, v2, v1, v6}, LW1/A;->n(LW1/A;Ljava/lang/String;Lk2/a;Ld2/h;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v10, :cond_46

    return-object v10

    :cond_46
    :goto_29
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iput-object v15, v6, LW1/m;->k:Ljava/lang/Object;

    iput-object v0, v6, LW1/m;->b:Ljava/lang/Object;

    iput-boolean v1, v6, LW1/m;->i:Z

    const/4 v2, 0x6

    iput v2, v6, LW1/m;->j:I

    const-wide/16 v4, 0x2bc

    invoke-static {v4, v5, v6}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v10, :cond_47

    return-object v10

    :cond_47
    move-object v2, v15

    move/from16 v67, v1

    move-object v1, v0

    move/from16 v0, v67

    :goto_2a
    iput-object v2, v6, LW1/m;->k:Ljava/lang/Object;

    iput-object v1, v6, LW1/m;->b:Ljava/lang/Object;

    iput-boolean v0, v6, LW1/m;->i:Z

    const/4 v4, 0x7

    iput v4, v6, LW1/m;->j:I

    invoke-static {v3, v6}, LW1/A;->b(LW1/A;Ld2/c;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v10, :cond_1

    return-object v10

    :goto_2b
    invoke-virtual {v2}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v2

    invoke-virtual {v2, v0}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v2

    new-instance v4, LW1/e;

    invoke-virtual {v1}, LW1/f;->f()Ljava/lang/String;

    move-result-object v1

    const-string v5, "Navigating to website: automatically clicked search result link \'"

    const-string v7, "\'. Wait for page to load and locate generation prompt input."

    invoke-static {v5, v1, v7}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v14

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x18

    move-object v11, v4

    invoke-direct/range {v11 .. v17}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v4

    :cond_48
    move-object/from16 v44, v1

    move-object/from16 v34, v28

    move-object/from16 v0, v29

    goto/16 :goto_25

    :cond_49
    :goto_2c
    invoke-virtual {v15}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v1

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v5

    invoke-virtual {v5, v1}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v5

    invoke-static {v1}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v13

    sget-object v14, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v4, v14}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, v14}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v14

    invoke-static {v7, v14}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v14}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v14

    invoke-static {v14}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v29

    move-object/from16 v38, v10

    if-nez v29, :cond_4a

    invoke-static {v3}, LW1/A;->g(LW1/A;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v14, v10}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_4a

    invoke-static {v3}, LW1/A;->f(LW1/A;)LB1/p;

    move-result-object v10

    if-eqz v10, :cond_4a

    invoke-virtual {v10, v13}, LB1/p;->c(LB1/p;)Z

    move-result v10

    const/4 v13, 0x1

    if-ne v10, v13, :cond_4a

    new-instance v0, LW1/e;

    const-string v4, "Refusing to repeat \'"

    const-string v7, "\': the previous tap did not change this screen. No second tap was made; inspect the current screen or choose a different target."

    invoke-static {v4, v2, v7}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v47

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v5}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v48

    const/4 v1, 0x0

    invoke-static {v1}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v50

    const/16 v46, 0x0

    const/16 v49, 0x0

    const/16 v51, 0x8

    move-object/from16 v45, v0

    invoke-direct/range {v45 .. v51}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_4a
    if-eqz v1, :cond_4c

    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v10

    if-eqz v10, :cond_4c

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    if-eqz v10, :cond_4c

    const-string v13, "instagram"

    move-object/from16 v29, v14

    const/4 v14, 0x1

    invoke-static {v10, v13, v14}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v10

    if-ne v10, v14, :cond_4b

    const/4 v10, 0x1

    goto :goto_2e

    :cond_4b
    :goto_2d
    const/4 v10, 0x0

    goto :goto_2e

    :cond_4c
    move-object/from16 v29, v14

    goto :goto_2d

    :goto_2e
    sget-object v13, Ls2/i;->b:[Ls2/i;

    const/16 v13, 0x42

    const-string v14, "\\blike\\b"

    invoke-static {v14, v13}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v13

    invoke-static {v9, v13}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v32, v11

    if-nez v12, :cond_4d

    move-object/from16 v14, v33

    goto :goto_2f

    :cond_4d
    move-object v14, v12

    :goto_2f
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    move-object/from16 v14, v27

    invoke-static {v14, v11}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v13, v11}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v11

    invoke-virtual {v11}, Ljava/util/regex/Matcher;->find()Z

    move-result v11

    if-eqz v11, :cond_4f

    if-nez v12, :cond_4e

    move-object/from16 v11, v33

    goto :goto_30

    :cond_4e
    move-object v11, v12

    :goto_30
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    const-string v11, "unlike"

    const/4 v13, 0x1

    invoke-static {v8, v11, v13}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_4f

    const/4 v8, 0x1

    goto :goto_31

    :cond_4f
    const/4 v8, 0x0

    :goto_31
    iget-boolean v11, v6, LW1/m;->r:Z

    if-eqz v11, :cond_50

    if-eqz v10, :cond_50

    if-eqz v8, :cond_50

    new-instance v0, LW1/e;

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v5}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v48

    const/4 v1, 0x0

    invoke-static {v1}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v50

    const-string v47, "Blocked a Like action during an Instagram bulk unlike task. Use the Likes screen\'s Select mode and its Unlike action; do not open a Reel or add likes."

    const/16 v49, 0x0

    const/16 v46, 0x0

    const/16 v51, 0x8

    move-object/from16 v45, v0

    invoke-direct/range {v45 .. v51}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_50
    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5}, LU0/e;->x(Ljava/util/List;)Z

    move-result v8

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v10

    iget-boolean v11, v6, LW1/m;->s:Z

    if-nez v11, :cond_53

    invoke-static {v3, v2}, LW1/A;->m(LW1/A;Ljava/lang/String;)Z

    move-result v11

    if-nez v11, :cond_53

    if-nez v12, :cond_51

    move-object/from16 v11, v33

    goto :goto_32

    :cond_51
    move-object v11, v12

    :goto_32
    invoke-static {v3, v11}, LW1/A;->m(LW1/A;Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_52

    goto :goto_33

    :cond_52
    const/4 v11, 0x0

    goto :goto_34

    :cond_53
    :goto_33
    const/4 v11, 0x1

    :goto_34
    iget-object v13, v6, LW1/m;->t:Ljava/lang/Integer;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5, v2, v11, v13}, LU0/e;->m(Ljava/util/List;Ljava/lang/String;ZLjava/lang/Integer;)LW1/f;

    move-result-object v10

    invoke-static {v3, v15}, LW1/A;->j(LW1/A;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;)Z

    move-result v11

    if-eqz v11, :cond_66

    if-eqz v10, :cond_54

    invoke-virtual {v10}, LW1/f;->j()Z

    move-result v11

    const/4 v13, 0x1

    if-ne v11, v13, :cond_55

    goto :goto_35

    :cond_54
    const/4 v13, 0x1

    :cond_55
    if-eqz v10, :cond_56

    invoke-virtual {v10}, LW1/f;->h()Ljava/lang/String;

    move-result-object v11

    if-eqz v11, :cond_56

    invoke-static {v11, v0, v13}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v11

    if-ne v11, v13, :cond_56

    goto :goto_35

    :cond_56
    if-eqz v10, :cond_66

    invoke-virtual {v10}, LW1/f;->h()Ljava/lang/String;

    move-result-object v11

    if-eqz v11, :cond_66

    move-object/from16 v14, v34

    invoke-static {v11, v14, v13}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v11

    if-ne v11, v13, :cond_66

    :goto_35
    iget-object v11, v6, LW1/m;->t:Ljava/lang/Integer;

    if-nez v11, :cond_66

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_36
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_5b

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v27, v14

    check-cast v27, LW1/f;

    invoke-virtual/range {v27 .. v27}, LW1/f;->j()Z

    move-result v34

    if-nez v34, :cond_5a

    move-object/from16 v34, v10

    invoke-virtual/range {v27 .. v27}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v10

    iget v10, v10, Landroid/graphics/Rect;->top:I

    move-object/from16 v35, v13

    const/16 v13, 0xfa

    if-le v10, v13, :cond_59

    invoke-virtual/range {v27 .. v27}, LW1/f;->i()Z

    move-result v10

    if-nez v10, :cond_57

    invoke-virtual/range {v27 .. v27}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v10

    iget v10, v10, Landroid/graphics/Rect;->top:I

    const/16 v13, 0x118

    if-le v10, v13, :cond_59

    :cond_57
    invoke-virtual/range {v27 .. v27}, LW1/f;->g()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_58

    invoke-virtual/range {v27 .. v27}, LW1/f;->c()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v10

    if-nez v10, :cond_59

    :cond_58
    invoke-virtual {v11, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_59
    :goto_37
    move-object/from16 v10, v34

    move-object/from16 v13, v35

    goto :goto_36

    :cond_5a
    move-object/from16 v34, v10

    move-object/from16 v35, v13

    goto :goto_37

    :cond_5b
    move-object/from16 v34, v10

    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v10

    if-nez v10, :cond_65

    sget-object v10, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v10, v4, v2, v10, v7}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v13, "\\s+"

    invoke-static {v13}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v13

    invoke-static {v9, v13}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v14, 0x0

    invoke-static {v14}, Ls2/j;->Y0(I)V

    invoke-virtual {v13, v10}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v13

    invoke-virtual {v13}, Ljava/util/regex/Matcher;->find()Z

    move-result v14

    if-nez v14, :cond_5c

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    move-object/from16 v18, v9

    goto :goto_38

    :cond_5c
    new-instance v14, Ljava/util/ArrayList;

    move-object/from16 v18, v9

    const/16 v9, 0xa

    invoke-direct {v14, v9}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v9, 0x0

    :cond_5d
    invoke-static {v13, v10, v9, v14}, LC1/a;->h(Ljava/util/regex/Matcher;Ljava/lang/String;ILjava/util/ArrayList;)I

    move-result v9

    invoke-virtual {v13}, Ljava/util/regex/Matcher;->find()Z

    move-result v27

    if-nez v27, :cond_5d

    invoke-static {v10, v9, v14}, LC1/a;->A(Ljava/lang/String;ILjava/util/ArrayList;)V

    move-object v10, v14

    :goto_38
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_39
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_5f

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object v14, v13

    check-cast v14, Ljava/lang/String;

    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v14

    move-object/from16 v27, v10

    const/4 v10, 0x2

    if-le v14, v10, :cond_5e

    invoke-virtual {v9, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5e
    move-object/from16 v10, v27

    goto :goto_39

    :cond_5f
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_3a
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_63

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v27, v14

    check-cast v27, LW1/f;

    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v34

    if-eqz v34, :cond_61

    :cond_60
    move-object/from16 v40, v0

    move-object/from16 v39, v9

    move-object/from16 v35, v13

    goto :goto_3c

    :cond_61
    invoke-virtual {v9}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v34

    :goto_3b
    invoke-interface/range {v34 .. v34}, Ljava/util/Iterator;->hasNext()Z

    move-result v35

    if-eqz v35, :cond_60

    invoke-interface/range {v34 .. v34}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v35

    move-object/from16 v39, v9

    move-object/from16 v9, v35

    check-cast v9, Ljava/lang/String;

    move-object/from16 v35, v13

    invoke-virtual/range {v27 .. v27}, LW1/f;->f()Ljava/lang/String;

    move-result-object v13

    move-object/from16 v40, v0

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v0, v4, v13, v0, v7}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v9}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_62

    invoke-virtual {v10, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_3c
    move-object/from16 v13, v35

    move-object/from16 v9, v39

    move-object/from16 v0, v40

    goto :goto_3a

    :cond_62
    move-object/from16 v13, v35

    move-object/from16 v9, v39

    move-object/from16 v0, v40

    goto :goto_3b

    :cond_63
    move-object/from16 v40, v0

    invoke-static {v10}, LY1/i;->q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LW1/f;

    if-nez v0, :cond_64

    invoke-static {v11}, LY1/i;->p0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LW1/f;

    :cond_64
    invoke-virtual {v0}, LW1/f;->f()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v0}, LW1/f;->e()I

    move-result v10

    new-instance v11, Ljava/lang/StringBuilder;

    const-string v13, "Prevented search bar re-tap: re-routing target from search bar to search result \'"

    invoke-direct {v11, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, "\' (id="

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v9, v44

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    move-object/from16 v10, v32

    invoke-static {v10, v9}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    move-object v9, v0

    move-object v0, v10

    goto :goto_3f

    :cond_65
    move-object/from16 v40, v0

    move-object/from16 v18, v9

    :goto_3d
    move-object/from16 v0, v32

    goto :goto_3e

    :cond_66
    move-object/from16 v40, v0

    move-object/from16 v18, v9

    move-object/from16 v34, v10

    goto :goto_3d

    :goto_3e
    move-object/from16 v9, v34

    :goto_3f
    if-eqz v1, :cond_68

    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v10

    if-eqz v10, :cond_68

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_67

    goto :goto_41

    :cond_67
    move-object/from16 v11, v28

    :goto_40
    const/4 v13, 0x1

    goto :goto_42

    :cond_68
    :goto_41
    move-object/from16 v11, v28

    move-object/from16 v10, v33

    goto :goto_40

    :goto_42
    invoke-static {v10, v11, v13}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v10

    if-eqz v9, :cond_6a

    invoke-static {v3, v9}, LW1/A;->i(LW1/A;LW1/f;)Z

    move-result v14

    if-eqz v14, :cond_69

    goto :goto_43

    :cond_69
    move-object/from16 v13, v38

    goto/16 :goto_4d

    :cond_6a
    :goto_43
    if-eqz v10, :cond_69

    move-object/from16 v10, v26

    invoke-static {v2, v10, v13}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v14

    if-eqz v14, :cond_69

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v0

    const-string v2, "More options"

    invoke-static {v0, v5, v2}, LU0/e;->n(LU0/e;Ljava/util/List;Ljava/lang/String;)LW1/f;

    move-result-object v0

    if-nez v0, :cond_6b

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v0

    const-string v2, "Customize and control Chrome"

    invoke-static {v0, v5, v2}, LU0/e;->n(LU0/e;Ljava/util/List;Ljava/lang/String;)LW1/f;

    move-result-object v0

    :cond_6b
    if-eqz v0, :cond_78

    new-instance v2, LW1/j;

    const/4 v4, 0x1

    invoke-direct {v2, v15, v0, v4}, LW1/j;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;LW1/f;I)V

    iput-object v15, v6, LW1/m;->k:Ljava/lang/Object;

    iput-object v1, v6, LW1/m;->b:Ljava/lang/Object;

    iput-object v5, v6, LW1/m;->c:Ljava/lang/Object;

    const/16 v0, 0x8

    iput v0, v6, LW1/m;->j:I

    const-string v0, "open-chrome-menu"

    invoke-static {v3, v0, v2, v6}, LW1/A;->n(LW1/A;Ljava/lang/String;Lk2/a;Ld2/h;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v13, v38

    if-ne v0, v13, :cond_6c

    return-object v13

    :cond_6c
    move-object v2, v1

    move-object v1, v15

    :goto_44
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_6d

    move-object v1, v2

    goto/16 :goto_4c

    :cond_6d
    iput-object v1, v6, LW1/m;->k:Ljava/lang/Object;

    const/4 v0, 0x0

    iput-object v0, v6, LW1/m;->b:Ljava/lang/Object;

    iput-object v0, v6, LW1/m;->c:Ljava/lang/Object;

    const/16 v0, 0x9

    iput v0, v6, LW1/m;->j:I

    const-wide/16 v4, 0x15e

    invoke-static {v4, v5, v6}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v13, :cond_6e

    return-object v13

    :cond_6e
    :goto_45
    invoke-virtual {v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v4

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v0

    invoke-virtual {v0, v4}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v2

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v0

    const-string v5, "Settings"

    invoke-static {v0, v2, v5}, LU0/e;->n(LU0/e;Ljava/util/List;Ljava/lang/String;)LW1/f;

    move-result-object v0

    if-nez v0, :cond_6f

    new-instance v0, LW1/e;

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v27

    const/4 v1, 0x0

    invoke-static {v1}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v29

    const-string v26, "Opened Chrome\'s menu, but its Settings item is not visible. Inspect the fresh screen before continuing."

    const/16 v28, 0x0

    const/16 v25, 0x0

    const/16 v30, 0x8

    move-object/from16 v24, v0

    invoke-direct/range {v24 .. v30}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_6f
    invoke-static {v4}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v5

    new-instance v7, LW1/j;

    const/4 v8, 0x2

    invoke-direct {v7, v1, v0, v8}, LW1/j;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;LW1/f;I)V

    iput-object v1, v6, LW1/m;->k:Ljava/lang/Object;

    iput-object v4, v6, LW1/m;->b:Ljava/lang/Object;

    iput-object v2, v6, LW1/m;->c:Ljava/lang/Object;

    iput-object v5, v6, LW1/m;->d:Ljava/lang/Object;

    const/16 v0, 0xa

    iput v0, v6, LW1/m;->j:I

    const-string v0, "open-chrome-settings"

    invoke-static {v3, v0, v7, v6}, LW1/A;->n(LW1/A;Ljava/lang/String;Lk2/a;Ld2/h;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v13, :cond_70

    return-object v13

    :cond_70
    move-object/from16 v67, v2

    move-object v2, v1

    move-object v1, v5

    move-object v5, v4

    move-object/from16 v4, v67

    :goto_46
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_71

    new-instance v0, LW1/e;

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5, v4}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v24

    const/4 v1, 0x0

    invoke-static {v1}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v26

    const-string v23, "Could not tap Chrome Settings."

    const/16 v25, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x8

    move-object/from16 v21, v0

    invoke-direct/range {v21 .. v27}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_71
    iput-object v2, v6, LW1/m;->k:Ljava/lang/Object;

    iput-object v1, v6, LW1/m;->b:Ljava/lang/Object;

    const/4 v0, 0x0

    iput-object v0, v6, LW1/m;->c:Ljava/lang/Object;

    iput-object v0, v6, LW1/m;->d:Ljava/lang/Object;

    const/16 v0, 0xb

    iput v0, v6, LW1/m;->j:I

    const-wide/16 v4, 0x2bc

    invoke-static {v4, v5, v6}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v13, :cond_72

    return-object v13

    :cond_72
    :goto_47
    invoke-virtual {v2}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v2

    invoke-virtual {v2, v0}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v2

    invoke-static {v0}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v4

    if-eqz v0, :cond_76

    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v5

    if-eqz v5, :cond_76

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_76

    const/4 v7, 0x1

    invoke-static {v5, v11, v7}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-ne v5, v7, :cond_76

    invoke-virtual {v4, v1}, LB1/p;->c(LB1/p;)Z

    move-result v1

    if-nez v1, :cond_76

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_73

    goto :goto_48

    :cond_73
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_74
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_76

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LW1/f;

    invoke-virtual {v4}, LW1/f;->f()Ljava/lang/String;

    move-result-object v5

    const/4 v7, 0x1

    invoke-static {v5, v10, v7}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_75

    invoke-virtual {v4}, LW1/f;->h()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v10, v7}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-eqz v4, :cond_74

    :cond_75
    const/4 v12, 0x1

    goto :goto_49

    :cond_76
    :goto_48
    const/4 v12, 0x0

    :goto_49
    new-instance v1, LW1/e;

    if-eqz v12, :cond_77

    const-string v4, "Chrome Settings opened and screen change verified."

    :goto_4a
    move-object v13, v4

    goto :goto_4b

    :cond_77
    const-string v4, "Tapped Chrome Settings, but could not verify the Settings screen. Inspect the current screen."

    goto :goto_4a

    :goto_4b
    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v14

    invoke-static {v12}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v16

    const/16 v17, 0x8

    const/4 v15, 0x0

    move-object v11, v1

    invoke-direct/range {v11 .. v17}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v1

    :cond_78
    :goto_4c
    new-instance v0, LW1/e;

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v5}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v10

    const/4 v1, 0x0

    invoke-static {v1}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v12

    const-string v9, "Chrome\'s Settings menu button was not found; no tap was made."

    const/4 v11, 0x0

    const/4 v8, 0x0

    const/16 v13, 0x8

    move-object v7, v0

    invoke-direct/range {v7 .. v13}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :goto_4d
    if-nez v9, :cond_87

    if-eqz v8, :cond_79

    new-instance v0, LW1/e;

    const-string v1, "Could not find \'"

    const-string v4, "\' as an actionable control on Google Flow. No tap or scroll was made; inspect the current screen and choose a visible Flow control."

    invoke-static {v1, v2, v4}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v16

    invoke-static {v3, v15}, LW1/A;->a(LW1/A;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;)Ljava/lang/String;

    move-result-object v17

    const/4 v1, 0x0

    invoke-static {v1}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v19

    const/4 v15, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x8

    move-object v14, v0

    invoke-direct/range {v14 .. v20}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_79
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v7, "Target \'"

    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "\' not visible on current screen. Running auto-scroll search..."

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v0, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v4, Lkotlin/jvm/internal/t;

    invoke-direct {v4}, Lkotlin/jvm/internal/t;-><init>()V

    move-object v7, v5

    move-object v14, v15

    const/4 v8, 0x1

    const/4 v9, 0x0

    move-object v5, v4

    move-object v4, v1

    const/4 v1, 0x0

    :goto_4e
    const/16 v10, 0x15

    if-ge v8, v10, :cond_81

    sget-object v10, LB1/n;->a:LB1/n;

    sget-object v11, LB1/g;->f:LB1/g;

    invoke-virtual {v10, v11}, LB1/n;->x(LB1/g;)V

    new-instance v10, Ljava/lang/StringBuilder;

    const-string v11, "auto-scroll-search:"

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    new-instance v11, LW1/k;

    const/4 v12, 0x0

    invoke-direct {v11, v14, v12}, LW1/k;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;I)V

    iput-object v14, v6, LW1/m;->k:Ljava/lang/Object;

    iput-object v4, v6, LW1/m;->b:Ljava/lang/Object;

    iput-object v7, v6, LW1/m;->c:Ljava/lang/Object;

    iput-object v5, v6, LW1/m;->d:Ljava/lang/Object;

    iput-object v1, v6, LW1/m;->e:Ljava/lang/Object;

    iput v9, v6, LW1/m;->g:I

    iput v8, v6, LW1/m;->h:I

    const/16 v12, 0xc

    iput v12, v6, LW1/m;->j:I

    invoke-static {v3, v10, v11, v6}, LW1/A;->n(LW1/A;Ljava/lang/String;Lk2/a;Ld2/h;)Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v13, :cond_7a

    return-object v13

    :cond_7a
    move-object/from16 v67, v4

    move-object v4, v1

    move v1, v9

    move-object/from16 v9, v67

    :goto_4f
    check-cast v10, Ljava/lang/Boolean;

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    sget-object v11, LB1/n;->a:LB1/n;

    sget-object v11, LB1/n;->b:LB1/e;

    if-eqz v11, :cond_7c

    sget-object v12, LB1/n;->b:LB1/e;

    if-eqz v12, :cond_7b

    invoke-virtual {v12}, LB1/e;->b()I

    move-result v12

    :goto_50
    const/4 v15, 0x1

    goto :goto_51

    :cond_7b
    const/4 v12, 0x0

    goto :goto_50

    :goto_51
    add-int/2addr v12, v15

    invoke-virtual {v11, v12}, LB1/e;->c(I)V

    :cond_7c
    invoke-static {}, LB1/n;->i()Z

    move-result v11

    if-nez v11, :cond_80

    if-eqz v10, :cond_80

    iput-object v14, v6, LW1/m;->k:Ljava/lang/Object;

    iput-object v9, v6, LW1/m;->b:Ljava/lang/Object;

    iput-object v7, v6, LW1/m;->c:Ljava/lang/Object;

    iput-object v5, v6, LW1/m;->d:Ljava/lang/Object;

    iput-object v4, v6, LW1/m;->e:Ljava/lang/Object;

    iput v1, v6, LW1/m;->g:I

    iput v8, v6, LW1/m;->h:I

    const/16 v10, 0xd

    iput v10, v6, LW1/m;->j:I

    const-wide/16 v10, 0x258

    invoke-static {v10, v11, v6}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v13, :cond_7d

    return-object v13

    :cond_7d
    :goto_52
    invoke-virtual {v14}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v10

    invoke-static {v10}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v11

    if-eqz v4, :cond_7e

    invoke-virtual {v11, v4}, LB1/p;->c(LB1/p;)Z

    move-result v4

    if-eqz v4, :cond_7e

    const/4 v4, 0x1

    add-int/2addr v1, v4

    const/4 v4, 0x3

    if-lt v1, v4, :cond_7f

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v8, "Stopping target search after "

    invoke-direct {v4, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " consecutive unchanged screen signatures."

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_53

    :cond_7e
    const/4 v1, 0x0

    :cond_7f
    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v4

    invoke-virtual {v4, v10}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v4

    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v10

    iget-boolean v12, v6, LW1/m;->s:Z

    iget-object v15, v6, LW1/m;->t:Ljava/lang/Integer;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4, v2, v12, v15}, LU0/e;->m(Ljava/util/List;Ljava/lang/String;ZLjava/lang/Integer;)LW1/f;

    move-result-object v4

    if-eqz v4, :cond_82

    iput-object v4, v5, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "Found target \'"

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "\' after "

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, " scroll(s)!"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_80
    :goto_53
    move-object v4, v9

    :cond_81
    move-object v0, v14

    goto :goto_54

    :cond_82
    const/4 v4, 0x1

    add-int/2addr v8, v4

    move-object v4, v9

    move v9, v1

    move-object v1, v11

    goto/16 :goto_4e

    :goto_54
    iget-object v1, v5, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    if-eqz v1, :cond_86

    sget-object v1, LB1/n;->a:LB1/n;

    sget-object v4, LB1/g;->f:LB1/g;

    invoke-virtual {v1, v4}, LB1/n;->x(LB1/g;)V

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "click-after-scroll:"

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v4, LW1/l;

    const/4 v7, 0x0

    invoke-direct {v4, v0, v5, v7}, LW1/l;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Ljava/io/Serializable;I)V

    iput-object v0, v6, LW1/m;->k:Ljava/lang/Object;

    const/4 v5, 0x0

    iput-object v5, v6, LW1/m;->b:Ljava/lang/Object;

    iput-object v5, v6, LW1/m;->c:Ljava/lang/Object;

    iput-object v5, v6, LW1/m;->d:Ljava/lang/Object;

    iput-object v5, v6, LW1/m;->e:Ljava/lang/Object;

    const/16 v5, 0xe

    iput v5, v6, LW1/m;->j:I

    invoke-static {v3, v1, v4, v6}, LW1/A;->n(LW1/A;Ljava/lang/String;Lk2/a;Ld2/h;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v13, :cond_83

    return-object v13

    :cond_83
    :goto_55
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iput-object v0, v6, LW1/m;->k:Ljava/lang/Object;

    iput-boolean v1, v6, LW1/m;->i:Z

    const/16 v4, 0xf

    iput v4, v6, LW1/m;->j:I

    const-wide/16 v4, 0x12c

    invoke-static {v4, v5, v6}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v13, :cond_84

    return-object v13

    :cond_84
    move/from16 v67, v1

    move-object v1, v0

    move/from16 v0, v67

    :goto_56
    iput-object v1, v6, LW1/m;->k:Ljava/lang/Object;

    iput-boolean v0, v6, LW1/m;->i:Z

    const/16 v4, 0x10

    iput v4, v6, LW1/m;->j:I

    invoke-static {v3, v6}, LW1/A;->b(LW1/A;Ld2/c;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v13, :cond_0

    return-object v13

    :goto_57
    new-instance v0, LW1/e;

    if-eqz v15, :cond_85

    const-string v4, "\' after scrolling. Inspect the updated screen before claiming success or taking the next action."

    move-object/from16 v5, v30

    invoke-static {v5, v2, v4}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :goto_58
    move-object/from16 v16, v2

    goto :goto_59

    :cond_85
    const-string v4, "Could not dispatch a tap for \'"

    const-string v5, "\' after scrolling."

    invoke-static {v4, v2, v5}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_58

    :goto_59
    invoke-static {v3, v1}, LW1/A;->a(LW1/A;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;)Ljava/lang/String;

    move-result-object v17

    const/4 v1, 0x0

    invoke-static {v1}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v19

    const/16 v20, 0x8

    const/16 v18, 0x0

    move-object v14, v0

    invoke-direct/range {v14 .. v20}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_86
    invoke-static {v3}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4, v7}, LU0/e;->l(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)LX1/d;

    move-result-object v1

    iget-object v4, v1, LX1/d;->b:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v1}, LX1/d;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    new-instance v5, LW1/e;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Could not find element \'"

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\' on current screen (\'"

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' in "

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "). Check screen title or navigate to the correct section."

    invoke-static {v7, v4, v1}, LC1/a;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v3, v0}, LW1/A;->a(LW1/A;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v8, 0x0

    const/16 v13, 0x18

    move-object v7, v5

    invoke-direct/range {v7 .. v13}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v5

    :cond_87
    const/4 v5, 0x0

    if-eqz v1, :cond_89

    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v8

    if-eqz v8, :cond_89

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    if-nez v8, :cond_88

    goto :goto_5b

    :cond_88
    :goto_5a
    const/4 v10, 0x1

    goto :goto_5c

    :cond_89
    :goto_5b
    move-object/from16 v8, v33

    goto :goto_5a

    :goto_5c
    invoke-static {v8, v11, v10}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v11

    if-nez v11, :cond_8b

    move-object/from16 v11, p1

    invoke-static {v8, v11, v10}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v11

    if-eqz v11, :cond_8a

    goto :goto_5d

    :cond_8a
    const/4 v10, 0x0

    goto :goto_5e

    :cond_8b
    :goto_5d
    const/4 v10, 0x1

    :goto_5e
    sget-object v11, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v11, v4, v2, v11, v7}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v5, v25

    invoke-static {v14, v5}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v14

    if-nez v14, :cond_8e

    invoke-virtual {v2, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v7, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v14, "more options"

    invoke-static {v2, v14}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_8e

    if-nez v12, :cond_8c

    move-object/from16 v12, v33

    :cond_8c
    invoke-virtual {v12, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v7, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v2, v5}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_8e

    iget-boolean v2, v6, LW1/m;->u:Z

    if-eqz v2, :cond_8d

    if-eqz v10, :cond_8d

    goto :goto_5f

    :cond_8d
    const/4 v2, 0x0

    goto :goto_60

    :cond_8e
    :goto_5f
    const/4 v2, 0x1

    :goto_60
    if-eqz v10, :cond_8f

    if-nez v2, :cond_8f

    invoke-static {v3, v9}, LW1/A;->i(LW1/A;LW1/f;)Z

    move-result v2

    if-eqz v2, :cond_8f

    invoke-virtual {v9}, LW1/f;->f()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Blocked clicking browser overflow menu (\'More options\' / 3 dots). Target: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, LW1/e;

    invoke-static {v3, v15}, LW1/A;->a(LW1/A;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v8, 0x0

    const-string v9, "Refusing to click Chrome\'s browser menu (\'More options\' / three dots). Please interact directly with the website content, search results, or prompt input instead of the browser menu."

    const/16 v13, 0x18

    move-object v7, v0

    invoke-direct/range {v7 .. v13}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_8f
    iget-boolean v2, v9, LW1/f;->i:Z

    sget-object v5, LB1/n;->a:LB1/n;

    sget-object v10, LB1/g;->f:LB1/g;

    invoke-virtual {v5, v10}, LB1/n;->x(LB1/g;)V

    invoke-virtual {v9}, LW1/f;->f()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v10, v24

    invoke-virtual {v10, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    new-instance v11, LW1/j;

    const/4 v12, 0x3

    invoke-direct {v11, v15, v9, v12}, LW1/j;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;LW1/f;I)V

    iput-object v15, v6, LW1/m;->k:Ljava/lang/Object;

    iput-object v1, v6, LW1/m;->b:Ljava/lang/Object;

    move-object/from16 v12, v29

    iput-object v12, v6, LW1/m;->c:Ljava/lang/Object;

    iput-object v9, v6, LW1/m;->d:Ljava/lang/Object;

    iput-object v8, v6, LW1/m;->e:Ljava/lang/Object;

    iput-boolean v2, v6, LW1/m;->i:Z

    const/16 v14, 0x11

    iput v14, v6, LW1/m;->j:I

    invoke-static {v3, v5, v11, v6}, LW1/A;->n(LW1/A;Ljava/lang/String;Lk2/a;Ld2/h;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v13, :cond_90

    return-object v13

    :cond_90
    move-object v14, v15

    :goto_61
    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-nez v5, :cond_91

    new-instance v0, LW1/e;

    invoke-virtual {v9}, LW1/f;->f()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Failed to tap coordinates for \'"

    const-string v4, "\'."

    invoke-static {v2, v1, v4}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v26

    invoke-static {v3, v14}, LW1/A;->a(LW1/A;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;)Ljava/lang/String;

    move-result-object v27

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v25, 0x0

    const/16 v30, 0x18

    move-object/from16 v24, v0

    invoke-direct/range {v24 .. v30}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_91
    invoke-virtual {v9}, LW1/f;->i()Z

    move-result v5

    if-eqz v5, :cond_93

    invoke-virtual {v9}, LW1/f;->f()Ljava/lang/String;

    move-result-object v5

    const-string v11, "http"

    const/4 v15, 0x1

    invoke-static {v5, v11, v15}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_92

    invoke-virtual {v9}, LW1/f;->f()Ljava/lang/String;

    move-result-object v5

    const-string v11, ".com"

    invoke-static {v5, v11, v15}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_92

    invoke-virtual {v9}, LW1/f;->f()Ljava/lang/String;

    move-result-object v5

    const-string v11, "www."

    invoke-static {v5, v11, v15}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_92

    invoke-virtual {v9}, LW1/f;->f()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v11, v40

    invoke-static {v5, v11, v15}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_92

    invoke-virtual {v9}, LW1/f;->f()Ljava/lang/String;

    move-result-object v5

    const-string v11, "flow"

    invoke-static {v5, v11, v15}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-eqz v5, :cond_93

    :cond_92
    const-wide/16 v15, 0x2ee0

    :goto_62
    move-object v11, v4

    move-wide v4, v15

    goto :goto_63

    :cond_93
    const-wide/16 v15, 0x1f40

    goto :goto_62

    :goto_63
    iput-object v14, v6, LW1/m;->k:Ljava/lang/Object;

    iput-object v1, v6, LW1/m;->b:Ljava/lang/Object;

    iput-object v12, v6, LW1/m;->c:Ljava/lang/Object;

    iput-object v9, v6, LW1/m;->d:Ljava/lang/Object;

    iput-object v8, v6, LW1/m;->e:Ljava/lang/Object;

    iput-boolean v2, v6, LW1/m;->i:Z

    iput-wide v4, v6, LW1/m;->f:J

    const/16 v15, 0x12

    iput v15, v6, LW1/m;->j:I

    invoke-static {v3, v6}, LW1/A;->b(LW1/A;Ld2/c;)Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v13, :cond_94

    return-object v13

    :cond_94
    move-wide/from16 v16, v4

    move-object v15, v9

    move-object v9, v8

    goto/16 :goto_0

    :goto_64
    invoke-static {v1}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v5

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iput-object v14, v6, LW1/m;->k:Ljava/lang/Object;

    iput-object v12, v6, LW1/m;->b:Ljava/lang/Object;

    iput-object v15, v6, LW1/m;->c:Ljava/lang/Object;

    iput-object v9, v6, LW1/m;->d:Ljava/lang/Object;

    iput-object v5, v6, LW1/m;->e:Ljava/lang/Object;

    iput-boolean v8, v6, LW1/m;->i:Z

    iput-wide v1, v6, LW1/m;->f:J

    const/16 v4, 0x13

    iput v4, v6, LW1/m;->j:I

    iget-object v4, v6, LW1/m;->m:LW1/A;

    move-object v6, v0

    move-object v0, v4

    move-wide/from16 v24, v1

    move-object/from16 v4, v36

    move-object v1, v5

    move-object v2, v9

    move/from16 v19, v8

    move-object/from16 v26, v9

    move-object v9, v11

    move-object v11, v3

    move-object v8, v4

    move-wide/from16 v3, v16

    move-object/from16 v17, v5

    move-object/from16 v16, v12

    const/4 v12, 0x0

    move-object/from16 v5, p0

    invoke-virtual/range {v0 .. v5}, LW1/A;->w(LB1/p;Ljava/lang/String;JLd2/h;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v13, :cond_95

    return-object v13

    :cond_95
    move-object v3, v15

    move-object/from16 v5, v16

    move-object/from16 v1, v17

    move/from16 v2, v19

    move-wide/from16 v16, v24

    move-object/from16 v13, v26

    :goto_65
    check-cast v0, LW1/g;

    iget-object v4, v0, LW1/g;->b:Landroid/view/accessibility/AccessibilityNodeInfo;

    if-nez v4, :cond_96

    invoke-virtual {v14}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v4

    :cond_96
    iget-object v15, v0, LW1/g;->c:Ljava/util/List;

    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    move-result v19

    if-eqz v19, :cond_97

    invoke-static {v11}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v15

    invoke-virtual {v15, v4}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v15

    :cond_97
    invoke-virtual {v0}, LW1/g;->b()LB1/p;

    move-result-object v0

    if-nez v0, :cond_98

    invoke-static {v4}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v0

    :cond_98
    invoke-virtual {v0, v1}, LB1/p;->c(LB1/p;)Z

    move-result v1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v24

    move-object/from16 v19, v13

    sub-long v12, v24, v16

    invoke-virtual {v3}, LW1/f;->l()Z

    move-result v16

    if-eqz v16, :cond_9d

    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_66
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_9a

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v24, v17

    check-cast v24, LW1/f;

    move-object/from16 v25, v10

    invoke-virtual/range {v24 .. v24}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v10

    move-object/from16 p1, v14

    invoke-virtual {v3}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v14

    invoke-static {v10, v14}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_9b

    invoke-virtual/range {v24 .. v24}, LW1/f;->e()I

    move-result v10

    invoke-virtual {v3}, LW1/f;->e()I

    move-result v14

    if-ne v10, v14, :cond_99

    goto :goto_67

    :cond_99
    move-object/from16 v14, p1

    move-object/from16 v10, v25

    goto :goto_66

    :cond_9a
    move-object/from16 v25, v10

    move-object/from16 p1, v14

    const/16 v17, 0x0

    :cond_9b
    :goto_67
    move-object/from16 v10, v17

    check-cast v10, LW1/f;

    if-eqz v10, :cond_9c

    iget-boolean v10, v10, LW1/f;->i:Z

    invoke-static {v10}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v10

    goto :goto_68

    :cond_9c
    const/4 v10, 0x0

    :goto_68
    invoke-static {v2}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v14

    invoke-static {v10, v14}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    const/16 v16, 0x1

    xor-int/lit8 v14, v14, 0x1

    move-object/from16 v16, v4

    new-instance v4, Ljava/lang/StringBuilder;

    move-object/from16 v36, v8

    const-string v8, "Toggle verified: was="

    invoke-direct {v4, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, ", now="

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", changed="

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v6, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    move v8, v14

    goto :goto_69

    :cond_9d
    move-object/from16 v16, v4

    move-object/from16 v36, v8

    move-object/from16 v25, v10

    move-object/from16 p1, v14

    const/4 v8, 0x0

    :goto_69
    if-eqz v1, :cond_9e

    invoke-virtual {v3}, LW1/f;->l()Z

    move-result v2

    if-nez v2, :cond_9e

    invoke-virtual {v3}, LW1/f;->f()Ljava/lang/String;

    move-result-object v2

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v10, "No UI state transition after "

    invoke-direct {v4, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v10, "ms for \'"

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\'. NOT re-tapping (a second tap could undo a toggle)."

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v6, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    iput-object v5, v11, LW1/A;->i:Ljava/lang/String;

    iput-object v0, v11, LW1/A;->j:LB1/p;

    move-object/from16 v0, v33

    goto :goto_6a

    :cond_9e
    move-object/from16 v0, v33

    iput-object v0, v11, LW1/A;->i:Ljava/lang/String;

    const/4 v2, 0x0

    iput-object v2, v11, LW1/A;->j:LB1/p;

    :goto_6a
    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {}, LU0/e;->s()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_9f

    const-string v0, "\n[SYSTEM NOTICE: Detected incoming SMS/Notification OTP: \'"

    const-string v4, "\' (available for auto-entry)]"

    invoke-static {v0, v2, v4}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_9f
    invoke-virtual {v3}, LW1/f;->f()Ljava/lang/String;

    move-result-object v2

    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v4, v9, v2, v4, v7}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v5, v22

    invoke-static {v2, v5}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_a1

    invoke-static {v2, v5}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_a1

    move-object/from16 v5, v21

    invoke-static {v2, v5}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_a1

    invoke-static {v2, v5}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_a0

    goto :goto_6b

    :cond_a0
    const/4 v5, 0x0

    goto :goto_6c

    :cond_a1
    :goto_6b
    const/4 v5, 0x1

    :goto_6c
    const-string v2, "vending"

    move-object/from16 v10, v19

    const/4 v6, 0x1

    invoke-static {v10, v2, v6}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v10

    move-object/from16 v2, v37

    invoke-virtual {v2, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v14

    invoke-static {v7, v14}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v3}, LW1/f;->f()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v7, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_6d
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v19

    if-eqz v19, :cond_a3

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v19, v6

    check-cast v19, LW1/f;

    invoke-virtual/range {v19 .. v19}, LW1/f;->j()Z

    move-result v19

    if-nez v19, :cond_a2

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_a2
    const/4 v6, 0x1

    goto :goto_6d

    :cond_a3
    new-instance v6, Ljava/util/ArrayList;

    move-object/from16 v17, v0

    invoke-static {v2}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v0

    invoke-direct {v6, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_6e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_a4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/f;

    invoke-virtual {v2}, LW1/f;->f()Ljava/lang/String;

    move-result-object v2

    move-object/from16 v19, v0

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v0, v9, v2, v0, v7}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v0, v19

    goto :goto_6e

    :cond_a4
    const-string v0, "play"

    const-string v2, "play it"

    const-string v7, "play karo"

    const-string v9, "bajao"

    filled-new-array {v0, v2, v7, v9}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_a6

    :cond_a5
    const/4 v0, 0x0

    goto :goto_6f

    :cond_a6
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_a7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_a5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v14, v2}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_a7

    const/4 v0, 0x1

    :goto_6f
    const-string v2, "[^\\p{L}\\p{N}]+"

    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v2

    move-object/from16 v7, v18

    invoke-static {v7, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v7, 0x0

    invoke-static {v7}, Ls2/j;->Y0(I)V

    invoke-virtual {v2, v14}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v9

    invoke-virtual {v9}, Ljava/util/regex/Matcher;->find()Z

    move-result v2

    if-nez v2, :cond_a8

    invoke-virtual {v14}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    goto :goto_71

    :cond_a8
    new-instance v2, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-direct {v2, v7}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v7, 0x0

    :goto_70
    invoke-static {v9, v14, v7, v2}, LC1/a;->h(Ljava/util/regex/Matcher;Ljava/lang/String;ILjava/util/ArrayList;)I

    move-result v7

    invoke-virtual {v9}, Ljava/util/regex/Matcher;->find()Z

    move-result v18

    if-nez v18, :cond_bf

    invoke-static {v14, v7, v2}, LC1/a;->A(Ljava/lang/String;ILjava/util/ArrayList;)V

    :goto_71
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_72
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_aa

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v14, v9

    check-cast v14, Ljava/lang/String;

    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v14

    move-object/from16 v18, v2

    const/4 v2, 0x3

    if-lt v14, v2, :cond_a9

    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_a9
    move-object/from16 v2, v18

    goto :goto_72

    :cond_aa
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_73
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_ac

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v14, v9

    check-cast v14, Ljava/lang/String;

    const-string v56, "the"

    const-string v57, "for"

    const-string v37, "please"

    const-string v38, "spotify"

    const-string v39, "youtube"

    const-string v40, "playlist"

    const-string v41, "meri"

    const-string v42, "mera"

    const-string v43, "par"

    const-string v44, "mein"

    const-string v45, "song"

    const-string v46, "track"

    const-string v47, "find"

    const-string v48, "search"

    const-string v49, "play"

    const-string v50, "karo"

    const-string v51, "kar"

    const-string v52, "do"

    const-string v53, "dhundo"

    const-string v54, "dhoondh"

    const-string v55, "aur"

    const-string v58, "and"

    const-string v59, "with"

    filled-new-array/range {v37 .. v59}, [Ljava/lang/String;

    move-result-object v18

    move-object/from16 v19, v7

    invoke-static/range {v18 .. v18}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v7

    invoke-interface {v7, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_ab

    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_ab
    move-object/from16 v7, v19

    goto :goto_73

    :cond_ac
    if-eqz v0, :cond_b5

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_b5

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_ad

    goto :goto_74

    :cond_ad
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_ae
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_af

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v4, v2}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_ae

    goto :goto_75

    :cond_af
    :goto_74
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_b0

    goto :goto_75

    :cond_b0
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_b1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_b5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2, v4}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_b1

    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_b2

    goto :goto_75

    :cond_b2
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_b3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_b5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const-string v4, "pause"

    invoke-static {v2, v4}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_b4

    const-string v4, "now playing"

    invoke-static {v2, v4}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_b4

    const-string v4, "currently playing"

    invoke-static {v2, v4}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_b3

    :cond_b4
    const/4 v0, 0x1

    goto :goto_76

    :cond_b5
    :goto_75
    const/4 v0, 0x0

    :goto_76
    if-nez v8, :cond_b7

    if-eqz v0, :cond_b6

    goto :goto_77

    :cond_b6
    const/4 v2, 0x0

    goto :goto_78

    :cond_b7
    :goto_77
    const/4 v2, 0x1

    :goto_78
    if-eqz v10, :cond_b8

    if-eqz v5, :cond_b8

    const-string v0, "Tapped Install on Google Play Store. The app is downloading and installing. NEXT ACTION: Wait for installation to complete and inspect screen for the \'Open\' button, then tap \'Open\' to launch and set up the app. DO NOT stop the task!"

    goto :goto_79

    :cond_b8
    const-string v4, "Clicked \'"

    if-eqz v8, :cond_b9

    invoke-virtual {v3}, LW1/f;->f()Ljava/lang/String;

    move-result-object v0

    const-string v5, "\' and verified its checked state changed."

    invoke-static {v4, v0, v5}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_79

    :cond_b9
    if-eqz v0, :cond_ba

    invoke-virtual {v3}, LW1/f;->f()Ljava/lang/String;

    move-result-object v0

    const-string v5, "\'; the requested track is visible and the player exposes an active playback state."

    invoke-static {v4, v0, v5}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_79

    :cond_ba
    if-nez v1, :cond_bb

    invoke-virtual {v3}, LW1/f;->f()Ljava/lang/String;

    move-result-object v0

    const-string v5, "\' and observed a UI change, but the requested result is unverified. Inspect the fresh screen before claiming success or taking a dependent action."

    invoke-static {v4, v0, v5}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_79

    :cond_bb
    invoke-virtual {v3}, LW1/f;->f()Ljava/lang/String;

    move-result-object v0

    long-to-double v4, v12

    const-wide v6, 0x408f400000000000L    # 1000.0

    div-double/2addr v4, v6

    new-instance v6, Ljava/lang/StringBuilder;

    move-object/from16 v7, v36

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\' once, but no screen change appeared after "

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v0, "s. Do NOT tap it again blindly (it may be a toggle that already worked): call inspect_screen and look at the screen first."

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_79
    invoke-static {v11}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v4, v16

    invoke-static {v4, v15}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v4, v17

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    move-object/from16 v5, p1

    invoke-static {v5, v4}, LW1/A;->u(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Ljava/lang/String;)V

    sget-object v5, LB1/n;->a:LB1/n;

    invoke-virtual {v3}, LW1/f;->f()Ljava/lang/String;

    move-result-object v3

    move-object/from16 v6, v25

    invoke-virtual {v6, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v3, v0, v2}, LB1/n;->o(Ljava/lang/String;Ljava/lang/String;Z)V

    if-eqz v2, :cond_bc

    sget-object v3, LB1/g;->h:LB1/g;

    goto :goto_7a

    :cond_bc
    sget-object v3, LB1/g;->j:LB1/g;

    :goto_7a
    invoke-virtual {v5, v3}, LB1/n;->x(LB1/g;)V

    new-instance v3, LW1/e;

    if-eqz v1, :cond_be

    if-eqz v8, :cond_bd

    goto :goto_7b

    :cond_bd
    const/16 v27, 0x0

    goto :goto_7c

    :cond_be
    :goto_7b
    const/16 v27, 0x1

    :goto_7c
    invoke-static {v2}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v31

    const/16 v32, 0x8

    const/16 v30, 0x0

    move-object/from16 v26, v3

    move-object/from16 v28, v0

    move-object/from16 v29, v4

    invoke-direct/range {v26 .. v32}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v3

    :cond_bf
    move-object/from16 v20, v2

    move-object/from16 v18, v16

    const/4 v2, 0x3

    move-object/from16 v2, v20

    goto/16 :goto_70

    :goto_7d
    new-instance v0, LW1/e;

    const-string v1, "BLOCKED: \'"

    const-string v2, "\' is a Google Flow video settings control (quality/duration/multiplier). Do NOT click these. The ONLY thing you should do is: call type_text(text=\'<your prompt>\', target_input_name=\'What do you want to create\') to type the video description into the prompt box. THEN call inspect_screen() to find the arrow/generate button ID and click it."

    invoke-static {v1, v7, v2}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v25

    invoke-static {v11, v15}, LW1/A;->a(LW1/A;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;)Ljava/lang/String;

    move-result-object v26

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v24, 0x0

    const/16 v29, 0x18

    move-object/from16 v23, v0

    invoke-direct/range {v23 .. v29}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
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
