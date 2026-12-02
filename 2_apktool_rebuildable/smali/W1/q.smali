.class public final LW1/q;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/util/List;

.field public f:Landroid/graphics/Rect;

.field public g:Z

.field public h:I

.field public i:I

.field public j:I

.field public k:I

.field public final synthetic l:LW1/A;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:Ljava/lang/Integer;

.field public final synthetic o:Ljava/lang/Integer;

.field public final synthetic p:Z

.field public final synthetic q:Ljava/lang/String;


# direct methods
.method public constructor <init>(LW1/A;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LW1/q;->l:LW1/A;

    iput-object p2, p0, LW1/q;->m:Ljava/lang/String;

    iput-object p3, p0, LW1/q;->n:Ljava/lang/Integer;

    iput-object p4, p0, LW1/q;->o:Ljava/lang/Integer;

    iput-boolean p5, p0, LW1/q;->p:Z

    iput-object p6, p0, LW1/q;->q:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 8

    new-instance p1, LW1/q;

    iget-boolean v5, p0, LW1/q;->p:Z

    iget-object v6, p0, LW1/q;->q:Ljava/lang/String;

    iget-object v1, p0, LW1/q;->l:LW1/A;

    iget-object v2, p0, LW1/q;->m:Ljava/lang/String;

    iget-object v3, p0, LW1/q;->n:Ljava/lang/Integer;

    iget-object v4, p0, LW1/q;->o:Ljava/lang/Integer;

    move-object v0, p1

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, LW1/q;-><init>(LW1/A;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LW1/q;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LW1/q;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LW1/q;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 51

    move-object/from16 v0, p0

    sget-object v2, Lc2/a;->b:Lc2/a;

    iget v3, v0, LW1/q;->k:I

    sget-object v4, LY1/r;->b:LY1/r;

    iget-object v5, v0, LW1/q;->m:Ljava/lang/String;

    iget-object v6, v0, LW1/q;->l:LW1/A;

    const-string v7, "type:"

    const-string v8, "prompt"

    const-string v9, "ask gemini"

    const-string v10, "what do you want to create"

    const-string v11, ""

    const-string v12, "compile(...)"

    const-string v15, "input"

    const-string v13, "browser"

    const-string v1, "chrome"

    const-string v14, " "

    const-string v21, "[^\\p{L}\\p{N}]+"

    move-object/from16 v22, v4

    const-string v4, "omnibox"

    move-object/from16 v23, v7

    const-string v7, "EditText"

    move-object/from16 v24, v8

    const-string v8, "url_bar"

    move-object/from16 v25, v9

    const-string v9, "toLowerCase(...)"

    move-object/from16 v26, v10

    const-string v10, "ROOT"

    move-object/from16 v27, v14

    packed-switch v3, :pswitch_data_0

    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_0
    iget v1, v0, LW1/q;->h:I

    iget-boolean v2, v0, LW1/q;->g:Z

    iget-object v3, v0, LW1/q;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/List;

    iget-object v4, v0, LW1/q;->c:Ljava/lang/Object;

    check-cast v4, Landroid/view/accessibility/AccessibilityNodeInfo;

    iget-object v7, v0, LW1/q;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v11, p1

    move v8, v1

    move-object v10, v3

    move-object/from16 v28, v15

    move-object/from16 v3, v23

    move-object v1, v0

    const/4 v0, 0x1

    goto/16 :goto_7a

    :pswitch_1
    iget v1, v0, LW1/q;->h:I

    iget-boolean v3, v0, LW1/q;->g:Z

    iget-object v4, v0, LW1/q;->c:Ljava/lang/Object;

    check-cast v4, Lkotlin/jvm/internal/t;

    iget-object v7, v0, LW1/q;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v8, v1

    move-object v14, v4

    move-object/from16 v28, v15

    move-object v1, v0

    move-object v4, v2

    move v2, v3

    move-object/from16 v3, v23

    const/4 v0, 0x1

    goto/16 :goto_78

    :pswitch_2
    iget v1, v0, LW1/q;->h:I

    iget-boolean v3, v0, LW1/q;->g:Z

    iget-object v4, v0, LW1/q;->c:Ljava/lang/Object;

    check-cast v4, Lkotlin/jvm/internal/t;

    iget-object v7, v0, LW1/q;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v8, v1

    move-object v14, v4

    move-object/from16 v28, v15

    move-object v1, v0

    move-object v4, v2

    move v2, v3

    move-object/from16 v3, v23

    const/4 v0, 0x1

    goto/16 :goto_77

    :pswitch_3
    iget v1, v0, LW1/q;->h:I

    iget-boolean v3, v0, LW1/q;->g:Z

    iget-object v4, v0, LW1/q;->c:Ljava/lang/Object;

    check-cast v4, Lkotlin/jvm/internal/t;

    iget-object v7, v0, LW1/q;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v8, v1

    move-object v14, v4

    move-object/from16 v28, v15

    move-object v1, v0

    move-object v4, v2

    move v2, v3

    move-object/from16 v3, v23

    const/4 v0, 0x1

    goto/16 :goto_76

    :pswitch_4
    iget v1, v0, LW1/q;->h:I

    iget-boolean v3, v0, LW1/q;->g:Z

    iget-object v4, v0, LW1/q;->c:Ljava/lang/Object;

    check-cast v4, Lkotlin/jvm/internal/t;

    iget-object v7, v0, LW1/q;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v8, v1

    move-object v14, v4

    move-object/from16 v28, v15

    move-object v1, v0

    move-object v4, v2

    move v2, v3

    move-object/from16 v3, v23

    const/4 v0, 0x1

    goto/16 :goto_75

    :pswitch_5
    iget v3, v0, LW1/q;->h:I

    iget-object v4, v0, LW1/q;->c:Ljava/lang/Object;

    check-cast v4, Lkotlin/jvm/internal/t;

    iget-object v7, v0, LW1/q;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v32, v1

    move-object v14, v4

    move-object/from16 v29, v11

    move-object/from16 v35, v13

    move-object/from16 v28, v15

    const/4 v8, 0x1

    move-object v1, v0

    move-object v4, v2

    move v0, v3

    move-object/from16 v3, v23

    move-object/from16 v2, p1

    goto/16 :goto_70

    :pswitch_6
    iget v3, v0, LW1/q;->j:I

    iget v14, v0, LW1/q;->i:I

    move/from16 v28, v3

    iget v3, v0, LW1/q;->h:I

    move/from16 v29, v3

    iget-boolean v3, v0, LW1/q;->g:Z

    move/from16 v30, v3

    iget-object v3, v0, LW1/q;->f:Landroid/graphics/Rect;

    move-object/from16 v31, v3

    iget-object v3, v0, LW1/q;->e:Ljava/util/List;

    move-object/from16 v32, v3

    iget-object v3, v0, LW1/q;->d:Ljava/lang/Object;

    check-cast v3, Landroid/view/accessibility/AccessibilityNodeInfo;

    move-object/from16 v33, v3

    iget-object v3, v0, LW1/q;->c:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/internal/t;

    move-object/from16 v34, v3

    iget-object v3, v0, LW1/q;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v42, v9

    move-object/from16 v39, v10

    move-object/from16 v35, v13

    move-object/from16 v38, v27

    move/from16 v9, v29

    const/4 v10, 0x1

    move-object v13, v4

    move-object/from16 v29, v11

    move-object/from16 v27, v12

    move v4, v14

    move/from16 v12, v30

    move-object/from16 v14, v32

    move-object/from16 v30, v34

    move-object/from16 v32, v1

    move-object v1, v3

    move-object v3, v7

    move-object v11, v8

    move/from16 v8, v28

    move-object/from16 v7, v33

    move-object/from16 v28, v15

    move-object/from16 v15, v31

    goto/16 :goto_41

    :pswitch_7
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v1, p1

    goto/16 :goto_f

    :pswitch_8
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto/16 :goto_e

    :pswitch_9
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    :cond_0
    const/4 v1, 0x2

    goto/16 :goto_d

    :pswitch_a
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    const/4 v3, 0x0

    iput v3, v6, LW1/A;->c:I

    iput-object v11, v6, LW1/A;->d:Ljava/lang/String;

    iput v3, v6, LW1/A;->e:I

    sget-object v3, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {}, LU0/e;->r()Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    move-result-object v3

    if-nez v3, :cond_1

    new-instance v1, LW1/e;

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v29, 0x0

    const-string v30, "Accessibility Service is not running."

    const/16 v31, 0x0

    const/16 v34, 0x1c

    move-object/from16 v28, v1

    invoke-direct/range {v28 .. v34}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v1

    :cond_1
    new-instance v14, Lkotlin/jvm/internal/t;

    invoke-direct {v14}, Lkotlin/jvm/internal/t;-><init>()V

    invoke-virtual {v3}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v28

    if-nez v28, :cond_2

    invoke-virtual {v3}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v28

    :cond_2
    move-object/from16 v29, v11

    move-object/from16 v11, v28

    move-object/from16 p1, v14

    if-eqz v11, :cond_3

    invoke-static {v6}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v14

    invoke-virtual {v14, v11}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v14

    move-object/from16 v28, v15

    goto :goto_0

    :cond_3
    move-object/from16 v28, v15

    move-object/from16 v14, v22

    :goto_0
    new-instance v15, LB1/a;

    move-object/from16 v36, v12

    const/16 v12, 0x12

    invoke-direct {v15, v12}, LB1/a;-><init>(I)V

    const/16 v32, 0x0

    const/16 v33, 0x0

    const-string v31, " "

    const/16 v35, 0x1e

    move-object/from16 v30, v14

    move-object/from16 v34, v15

    invoke-static/range {v30 .. v35}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v12

    sget-object v15, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v15, v10, v12, v15, v9}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    if-eqz v11, :cond_5

    invoke-virtual {v11}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v15

    if-eqz v15, :cond_5

    invoke-virtual {v15}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v15

    if-nez v15, :cond_4

    goto :goto_2

    :cond_4
    move-object/from16 v30, v11

    :goto_1
    const/4 v11, 0x1

    goto :goto_3

    :cond_5
    :goto_2
    move-object/from16 v30, v11

    move-object/from16 v15, v29

    goto :goto_1

    :goto_3
    invoke-static {v15, v1, v11}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v19

    if-nez v19, :cond_7

    invoke-static {v15, v13, v11}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v15

    if-eqz v15, :cond_6

    goto :goto_4

    :cond_6
    const/4 v11, 0x0

    goto :goto_5

    :cond_7
    :goto_4
    const/4 v11, 0x1

    :goto_5
    invoke-static {v6}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v15

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v14}, LU0/e;->x(Ljava/util/List;)Z

    move-result v15

    if-nez v15, :cond_9

    const-string v15, "flow.google"

    invoke-static {v12, v15}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v15

    if-nez v15, :cond_9

    const-string v15, "labs.google/fx/tools/flow"

    invoke-static {v12, v15}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v15

    if-eqz v15, :cond_8

    goto :goto_6

    :cond_8
    move/from16 v31, v11

    const/4 v15, 0x0

    goto :goto_7

    :cond_9
    :goto_6
    move/from16 v31, v11

    const/4 v15, 0x1

    :goto_7
    const-string v11, "aistudio.google"

    invoke-static {v12, v11}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v11

    if-nez v11, :cond_b

    const-string v11, "google ai studio"

    invoke-static {v12, v11}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_a

    goto :goto_8

    :cond_a
    const/4 v11, 0x0

    goto :goto_9

    :cond_b
    :goto_8
    const/4 v11, 0x1

    :goto_9
    const-string v41, "omni 1.1"

    const-string v42, "4s"

    const-string v37, "720p"

    const-string v38, "360p"

    const-string v39, "ingredients"

    const-string v40, "frames"

    const-string v43, "8s"

    const-string v44, "10s"

    filled-new-array/range {v37 .. v44}, [Ljava/lang/String;

    move-result-object v32

    invoke-static/range {v32 .. v32}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    if-eqz v15, :cond_10

    invoke-interface/range {v32 .. v32}, Ljava/util/Collection;->isEmpty()Z

    move-result v33

    if-eqz v33, :cond_c

    move-object/from16 v32, v1

    move-object/from16 v35, v13

    const/4 v1, 0x5

    const/4 v13, 0x0

    goto :goto_b

    :cond_c
    invoke-interface/range {v32 .. v32}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v32

    const/16 v33, 0x0

    :goto_a
    invoke-interface/range {v32 .. v32}, Ljava/util/Iterator;->hasNext()Z

    move-result v34

    if-eqz v34, :cond_f

    invoke-interface/range {v32 .. v32}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v34

    move-object/from16 v35, v13

    move-object/from16 v13, v34

    check-cast v13, Ljava/lang/String;

    invoke-static {v12, v13}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    if-eqz v13, :cond_d

    const/4 v13, 0x1

    add-int/lit8 v33, v33, 0x1

    if-ltz v33, :cond_e

    :cond_d
    move-object/from16 v13, v35

    goto :goto_a

    :cond_e
    invoke-static {}, LY1/j;->i0()V

    const/4 v1, 0x0

    throw v1

    :cond_f
    move-object/from16 v35, v13

    move-object/from16 v32, v1

    move/from16 v13, v33

    const/4 v1, 0x5

    :goto_b
    if-lt v13, v1, :cond_11

    const-string v1, "frames"

    invoke-static {v12, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_11

    const-string v1, "ingredients"

    invoke-static {v12, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_11

    const/4 v1, 0x1

    goto :goto_c

    :cond_10
    move-object/from16 v32, v1

    move-object/from16 v35, v13

    :cond_11
    const/4 v1, 0x0

    :goto_c
    if-eqz v1, :cond_14

    const/4 v1, 0x1

    invoke-virtual {v3, v1}, Landroid/accessibilityservice/AccessibilityService;->performGlobalAction(I)Z

    iput v1, v0, LW1/q;->k:I

    const-wide/16 v3, 0x1c2

    invoke-static {v3, v4, v0}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_0

    return-object v2

    :goto_d
    iput v1, v0, LW1/q;->k:I

    invoke-static {v6, v0}, LW1/A;->b(LW1/A;Ld2/c;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_12

    return-object v2

    :cond_12
    :goto_e
    const/4 v1, 0x3

    iput v1, v0, LW1/q;->k:I

    invoke-virtual {v6, v0}, LW1/A;->t(Ld2/c;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_13

    return-object v2

    :cond_13
    :goto_f
    move-object v5, v1

    check-cast v5, Ljava/lang/String;

    new-instance v1, LW1/e;

    const/4 v2, 0x0

    invoke-static {v2}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v7

    const-string v4, "Google Flow\'s settings panel was open, so no text was typed. I closed the panel; inspect the refreshed screen and target the prompt field before retrying."

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/16 v8, 0x8

    move-object v2, v1

    invoke-direct/range {v2 .. v8}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v1

    :cond_14
    if-nez v15, :cond_15

    if-eqz v11, :cond_16

    :cond_15
    move-object/from16 v33, v2

    move-object/from16 v34, v3

    move-object/from16 v40, v4

    move-object/from16 v39, v7

    move-object/from16 v41, v8

    move-object/from16 v42, v9

    move/from16 v37, v11

    move-object/from16 v4, v27

    move-object/from16 v27, v36

    move/from16 v36, v15

    goto/16 :goto_30

    :cond_16
    if-eqz v5, :cond_18

    :try_start_0
    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v1, :cond_17

    goto :goto_11

    :cond_17
    const/4 v1, 0x0

    goto :goto_12

    :catch_0
    move-object/from16 v33, v2

    move-object/from16 v34, v3

    move-object v13, v4

    move-object v3, v7

    move/from16 v37, v11

    move-object/from16 v12, v25

    move-object/from16 v4, v27

    move-object/from16 v27, v36

    move-object v11, v8

    move-object v8, v9

    move/from16 v36, v15

    move-object/from16 v15, v24

    :goto_10
    move-object/from16 v9, v26

    goto/16 :goto_3e

    :cond_18
    :goto_11
    const/4 v1, 0x1

    :goto_12
    if-nez v1, :cond_37

    :try_start_1
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_13
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_16

    if-eqz v13, :cond_1c

    :try_start_2
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object/from16 v33, v13

    check-cast v33, LW1/f;

    invoke-virtual/range {v33 .. v33}, LW1/f;->j()Z

    move-result v34
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    if-nez v34, :cond_19

    move-object/from16 v34, v3

    :try_start_3
    invoke-virtual/range {v33 .. v33}, LW1/f;->b()Ljava/lang/String;

    move-result-object v3
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    move/from16 v37, v11

    const/4 v11, 0x1

    :try_start_4
    invoke-static {v3, v7, v11}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-eqz v3, :cond_1a

    goto :goto_16

    :catch_1
    :goto_14
    move-object/from16 v33, v2

    move-object v13, v4

    move-object v3, v7

    move-object v11, v8

    move-object v8, v9

    move-object/from16 v12, v25

    move-object/from16 v9, v26

    move-object/from16 v4, v27

    move-object/from16 v27, v36

    move/from16 v36, v15

    move-object/from16 v15, v24

    goto/16 :goto_3e

    :catch_2
    :goto_15
    move/from16 v37, v11

    goto :goto_14

    :cond_19
    move-object/from16 v34, v3

    move/from16 v37, v11

    const/4 v11, 0x1

    :goto_16
    invoke-virtual/range {v33 .. v33}, LW1/f;->h()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v8, v11}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-nez v3, :cond_1a

    invoke-virtual/range {v33 .. v33}, LW1/f;->h()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v4, v11}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-nez v3, :cond_1a

    const/4 v3, 0x1

    goto :goto_17

    :cond_1a
    const/4 v3, 0x0

    :goto_17
    if-eqz v3, :cond_1b

    invoke-virtual {v1, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    :cond_1b
    move-object/from16 v3, v34

    move/from16 v11, v37

    goto :goto_13

    :catch_3
    move-object/from16 v34, v3

    goto :goto_15

    :cond_1c
    move-object/from16 v34, v3

    move/from16 v37, v11

    :try_start_5
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v10, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v5, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v9, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v3}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_15

    :try_start_6
    invoke-static/range {v21 .. v21}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v11
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_14

    move-object/from16 v12, v36

    :try_start_7
    invoke-static {v12, v11}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_13

    move-object/from16 v13, v28

    :try_start_8
    invoke-static {v13, v3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v20, 0x0

    invoke-static/range {v20 .. v20}, Ls2/j;->Y0(I)V

    invoke-virtual {v11, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v11

    invoke-virtual {v11}, Ljava/util/regex/Matcher;->find()Z

    move-result v28

    if-nez v28, :cond_1d

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_12

    move-object/from16 v33, v2

    move-object/from16 v28, v13

    move/from16 v36, v15

    goto :goto_19

    :cond_1d
    move-object/from16 v28, v13

    :try_start_9
    new-instance v13, Ljava/util/ArrayList;
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_11

    move-object/from16 v33, v2

    const/16 v2, 0xa

    :try_start_a
    invoke-direct {v13, v2}, Ljava/util/ArrayList;-><init>(I)V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_10

    move/from16 v36, v15

    const/4 v2, 0x0

    :goto_18
    :try_start_b
    invoke-virtual {v11}, Ljava/util/regex/Matcher;->start()I

    move-result v15

    invoke-virtual {v3, v2, v15}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v11}, Ljava/util/regex/Matcher;->end()I

    move-result v2

    invoke-virtual {v11}, Ljava/util/regex/Matcher;->find()Z

    move-result v15
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_f

    if-nez v15, :cond_36

    :try_start_c
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v11

    invoke-virtual {v3, v2, v11}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_e

    move-object v3, v13

    :goto_19
    :try_start_d
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1e
    :goto_1a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v11
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_d

    if-eqz v11, :cond_20

    :try_start_e
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    move-object v13, v11

    check-cast v13, Ljava/lang/String;

    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v13

    const/4 v15, 0x2

    if-lt v13, v15, :cond_1f

    const/4 v13, 0x1

    goto :goto_1b

    :cond_1f
    const/4 v13, 0x0

    :goto_1b
    if-eqz v13, :cond_1e

    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_4

    goto :goto_1a

    :catch_4
    move-object v13, v4

    move-object v3, v7

    move-object v11, v8

    move-object v8, v9

    move-object/from16 v15, v24

    move-object/from16 v9, v26

    move-object/from16 v4, v27

    move-object/from16 v27, v12

    move-object/from16 v12, v25

    goto/16 :goto_3e

    :cond_20
    :try_start_f
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_1c
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_2a

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object v15, v13

    check-cast v15, LW1/f;

    move-object/from16 v38, v11

    invoke-virtual {v15}, LW1/f;->f()Ljava/lang/String;

    move-result-object v11
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_d

    move-object/from16 v39, v7

    :try_start_10
    invoke-virtual {v15}, LW1/f;->h()Ljava/lang/String;

    move-result-object v7
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_c

    move-object/from16 v40, v4

    :try_start_11
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_b

    move-object/from16 v11, v27

    :try_start_12
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v10, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v4, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v9, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_a

    :try_start_13
    invoke-static/range {v21 .. v21}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v7

    invoke-static {v12, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v20, 0x0

    invoke-static/range {v20 .. v20}, Ls2/j;->Y0(I)V

    invoke-virtual {v7, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v7

    invoke-virtual {v7}, Ljava/util/regex/Matcher;->find()Z

    move-result v27

    if-nez v27, :cond_21

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_9

    move-object/from16 v41, v8

    move-object/from16 v42, v9

    move-object/from16 v27, v12

    goto :goto_1d

    :cond_21
    move-object/from16 v27, v12

    :try_start_14
    new-instance v12, Ljava/util/ArrayList;
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_8

    move-object/from16 v41, v8

    const/16 v8, 0xa

    :try_start_15
    invoke-direct {v12, v8}, Ljava/util/ArrayList;-><init>(I)V
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_7

    move-object/from16 v42, v9

    const/4 v8, 0x0

    :cond_22
    :try_start_16
    invoke-virtual {v7}, Ljava/util/regex/Matcher;->start()I

    move-result v9

    invoke-virtual {v4, v8, v9}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v12, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v7}, Ljava/util/regex/Matcher;->end()I

    move-result v8

    invoke-virtual {v7}, Ljava/util/regex/Matcher;->find()Z

    move-result v9

    if-nez v9, :cond_22

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v7

    invoke-virtual {v4, v8, v7}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v12, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v4, v12

    :goto_1d
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_26

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_24

    :cond_23
    const/4 v4, 0x1

    goto :goto_20

    :cond_24
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_25
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_23

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-interface {v4, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_25

    const/4 v4, 0x0

    goto :goto_20

    :catch_5
    :goto_1e
    move-object v4, v11

    :catch_6
    :goto_1f
    move-object/from16 v15, v24

    move-object/from16 v12, v25

    move-object/from16 v9, v26

    move-object/from16 v3, v39

    move-object/from16 v13, v40

    move-object/from16 v11, v41

    move-object/from16 v8, v42

    goto/16 :goto_3e

    :goto_20
    if-nez v4, :cond_27

    :cond_26
    invoke-virtual {v15}, LW1/f;->f()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v15}, LW1/f;->h()Ljava/lang/String;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v5}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_28

    :cond_27
    const/4 v4, 0x1

    goto :goto_21

    :cond_28
    const/4 v4, 0x0

    :goto_21
    if-eqz v4, :cond_29

    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_29
    move-object/from16 v12, v27

    move-object/from16 v7, v39

    move-object/from16 v4, v40

    move-object/from16 v8, v41

    move-object/from16 v9, v42

    move-object/from16 v27, v11

    move-object/from16 v11, v38

    goto/16 :goto_1c

    :catch_7
    :goto_22
    move-object/from16 v42, v9

    goto :goto_1e

    :catch_8
    move-object/from16 v41, v8

    goto :goto_22

    :catch_9
    move-object/from16 v41, v8

    move-object/from16 v42, v9

    move-object/from16 v27, v12

    goto :goto_1e

    :catch_a
    :goto_23
    move-object/from16 v27, v12

    move-object v4, v11

    move-object/from16 v15, v24

    move-object/from16 v12, v25

    move-object/from16 v3, v39

    move-object/from16 v13, v40

    :goto_24
    move-object v11, v8

    move-object v8, v9

    goto/16 :goto_10

    :catch_b
    move-object/from16 v11, v27

    goto :goto_23

    :catch_c
    move-object/from16 v11, v27

    move-object/from16 v27, v12

    move-object v13, v4

    move-object v4, v11

    move-object/from16 v15, v24

    move-object/from16 v12, v25

    move-object/from16 v3, v39

    goto :goto_24

    :catch_d
    move-object/from16 v11, v27

    move-object/from16 v27, v12

    move-object v13, v4

    move-object v3, v7

    move-object v4, v11

    move-object/from16 v15, v24

    move-object/from16 v12, v25

    goto :goto_24

    :cond_2a
    move-object/from16 v40, v4

    move-object/from16 v39, v7

    move-object/from16 v41, v8

    move-object/from16 v42, v9

    move-object/from16 v11, v27

    move-object/from16 v27, v12

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v4, 0x1

    if-ne v2, v4, :cond_2b

    invoke-static {v3}, LY1/i;->x0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/f;

    :goto_25
    move-object v4, v11

    move-object/from16 v15, v24

    move-object/from16 v12, v25

    move-object/from16 v9, v26

    move-object/from16 v3, v39

    move-object/from16 v13, v40

    move-object/from16 v11, v41

    move-object/from16 v8, v42

    goto/16 :goto_3a

    :cond_2b
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-le v2, v4, :cond_2c

    move-object v4, v11

    move-object/from16 v15, v24

    move-object/from16 v12, v25

    move-object/from16 v9, v26

    move-object/from16 v3, v39

    move-object/from16 v13, v40

    move-object/from16 v11, v41

    move-object/from16 v8, v42

    :goto_26
    const/4 v1, 0x0

    goto/16 :goto_3a

    :cond_2c
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ne v2, v4, :cond_2d

    invoke-static {v1}, LY1/i;->x0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/f;

    goto :goto_25

    :cond_2d
    invoke-static {v6}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v2

    iget-object v3, v0, LW1/q;->m:Ljava/lang/String;

    invoke-static {v2, v14, v3}, LU0/e;->n(LU0/e;Ljava/util/List;Ljava/lang/String;)LW1/f;

    move-result-object v2

    if-eqz v2, :cond_35

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2e
    :goto_27
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_30

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v7, v4

    check-cast v7, LW1/f;

    invoke-virtual {v7}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v7

    invoke-virtual {v7}, Landroid/graphics/Rect;->centerY()I

    move-result v7

    invoke-virtual {v2}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v8

    invoke-virtual {v8}, Landroid/graphics/Rect;->centerY()I

    move-result v8

    sub-int/2addr v7, v8

    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    move-result v7

    const/16 v8, 0xb4

    if-gt v7, v8, :cond_2f

    const/4 v7, 0x1

    goto :goto_28

    :cond_2f
    const/4 v7, 0x0

    :goto_28
    if-eqz v7, :cond_2e

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_27

    :cond_30
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_31

    const/4 v1, 0x0

    goto :goto_2a

    :cond_31
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_32

    :goto_29
    move-object v1, v3

    goto :goto_2a

    :cond_32
    move-object v4, v3

    check-cast v4, LW1/f;

    invoke-virtual {v4}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v4

    invoke-virtual {v4}, Landroid/graphics/Rect;->centerY()I

    move-result v4

    invoke-virtual {v2}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v7

    invoke-virtual {v7}, Landroid/graphics/Rect;->centerY()I

    move-result v7

    sub-int/2addr v4, v7

    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    move-result v4

    :cond_33
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, LW1/f;

    invoke-virtual {v8}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v8

    invoke-virtual {v8}, Landroid/graphics/Rect;->centerY()I

    move-result v8

    invoke-virtual {v2}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v9

    invoke-virtual {v9}, Landroid/graphics/Rect;->centerY()I

    move-result v9

    sub-int/2addr v8, v9

    invoke-static {v8}, Ljava/lang/Math;->abs(I)I

    move-result v8

    if-le v4, v8, :cond_34

    move-object v3, v7

    move v4, v8

    :cond_34
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-nez v7, :cond_33

    goto :goto_29

    :goto_2a
    check-cast v1, LW1/f;
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_5

    goto/16 :goto_25

    :cond_35
    const/4 v1, 0x0

    goto/16 :goto_25

    :catch_e
    move-object/from16 v40, v4

    move-object/from16 v39, v7

    move-object/from16 v41, v8

    move-object/from16 v42, v9

    move-object/from16 v11, v27

    move-object/from16 v27, v12

    goto/16 :goto_1e

    :cond_36
    move-object/from16 v40, v4

    goto/16 :goto_18

    :catch_f
    move-object/from16 v40, v4

    move-object/from16 v39, v7

    move-object/from16 v41, v8

    move-object/from16 v42, v9

    goto :goto_2d

    :catch_10
    :goto_2b
    move-object/from16 v40, v4

    move-object/from16 v39, v7

    move-object/from16 v41, v8

    move-object/from16 v42, v9

    goto :goto_2c

    :catch_11
    move-object/from16 v33, v2

    goto :goto_2b

    :catch_12
    move-object/from16 v33, v2

    move-object/from16 v40, v4

    move-object/from16 v39, v7

    move-object/from16 v41, v8

    move-object/from16 v42, v9

    move-object/from16 v28, v13

    :goto_2c
    move/from16 v36, v15

    :goto_2d
    move-object/from16 v4, v27

    move-object/from16 v27, v12

    goto/16 :goto_1f

    :catch_13
    move-object/from16 v33, v2

    move-object/from16 v40, v4

    move-object/from16 v39, v7

    move-object/from16 v41, v8

    move-object/from16 v42, v9

    move/from16 v36, v15

    goto :goto_2d

    :catch_14
    move-object/from16 v33, v2

    move-object/from16 v40, v4

    move-object/from16 v39, v7

    move-object/from16 v41, v8

    move-object/from16 v42, v9

    move-object/from16 v4, v27

    move-object/from16 v27, v36

    move/from16 v36, v15

    goto/16 :goto_1f

    :catch_15
    move-object/from16 v33, v2

    move-object/from16 v40, v4

    :goto_2e
    move-object/from16 v4, v27

    move-object/from16 v27, v36

    move/from16 v36, v15

    move-object v3, v7

    move-object v11, v8

    move-object v8, v9

    move-object/from16 v15, v24

    move-object/from16 v12, v25

    move-object/from16 v9, v26

    :goto_2f
    move-object/from16 v13, v40

    goto/16 :goto_3e

    :catch_16
    move-object/from16 v33, v2

    move-object/from16 v34, v3

    move-object/from16 v40, v4

    move/from16 v37, v11

    goto :goto_2e

    :cond_37
    move-object/from16 v33, v2

    move-object/from16 v34, v3

    move-object/from16 v40, v4

    move/from16 v37, v11

    move-object/from16 v4, v27

    move-object/from16 v27, v36

    move/from16 v36, v15

    move-object v3, v7

    move-object v11, v8

    move-object v8, v9

    move-object/from16 v15, v24

    move-object/from16 v12, v25

    move-object/from16 v9, v26

    move-object/from16 v13, v40

    goto/16 :goto_26

    :goto_30
    :try_start_17
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_31
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_41

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LW1/f;

    invoke-virtual {v3}, LW1/f;->f()Ljava/lang/String;

    move-result-object v7

    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v10, v8}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v7, v8}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v7
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_6

    move-object/from16 v8, v42

    :try_start_18
    invoke-static {v8, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v3}, LW1/f;->h()Ljava/lang/String;

    move-result-object v9
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_1c

    move-object/from16 v11, v41

    const/4 v12, 0x1

    :try_start_19
    invoke-static {v9, v11, v12}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v9

    if-nez v9, :cond_3e

    invoke-virtual {v3}, LW1/f;->h()Ljava/lang/String;

    move-result-object v9
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_19 .. :try_end_19} :catch_1b

    move-object/from16 v13, v40

    :try_start_1a
    invoke-static {v9, v13, v12}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v9
    :try_end_1a
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_1a

    if-nez v9, :cond_3d

    move-object/from16 v9, v26

    :try_start_1b
    invoke-static {v7, v9}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v12
    :try_end_1b
    .catch Ljava/lang/Exception; {:try_start_1b .. :try_end_1b} :catch_19

    if-nez v12, :cond_3c

    move-object/from16 v12, v25

    :try_start_1c
    invoke-static {v7, v12}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v15

    if-nez v15, :cond_3b

    const-string v15, "enter a prompt"

    invoke-static {v7, v15}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v15

    if-nez v15, :cond_3b

    const-string v15, "write a prompt"

    invoke-static {v7, v15}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v15
    :try_end_1c
    .catch Ljava/lang/Exception; {:try_start_1c .. :try_end_1c} :catch_18

    if-nez v15, :cond_3b

    move-object/from16 v15, v24

    :try_start_1d
    invoke-static {v7, v15}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v24

    if-nez v24, :cond_39

    move-object/from16 v24, v1

    const-string v1, "describe"

    invoke-static {v7, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_38

    goto :goto_33

    :cond_38
    move-object/from16 v3, v39

    goto/16 :goto_37

    :catch_17
    :goto_32
    move-object/from16 v3, v39

    goto/16 :goto_3e

    :cond_39
    move-object/from16 v24, v1

    :goto_33
    invoke-virtual {v3}, LW1/f;->j()Z

    move-result v1

    if-nez v1, :cond_3a

    invoke-virtual {v3}, LW1/f;->b()Ljava/lang/String;

    move-result-object v1
    :try_end_1d
    .catch Ljava/lang/Exception; {:try_start_1d .. :try_end_1d} :catch_17

    move-object/from16 v3, v39

    const/4 v7, 0x1

    :try_start_1e
    invoke-static {v1, v3, v7}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_3f

    goto :goto_35

    :cond_3a
    move-object/from16 v3, v39

    goto :goto_35

    :cond_3b
    move-object/from16 v15, v24

    :goto_34
    move-object/from16 v3, v39

    move-object/from16 v24, v1

    goto :goto_35

    :catch_18
    move-object/from16 v15, v24

    goto :goto_32

    :cond_3c
    move-object/from16 v15, v24

    move-object/from16 v12, v25

    goto :goto_34

    :goto_35
    const/4 v1, 0x1

    goto :goto_38

    :catch_19
    move-object/from16 v15, v24

    move-object/from16 v12, v25

    goto :goto_32

    :cond_3d
    move-object/from16 v15, v24

    move-object/from16 v12, v25

    move-object/from16 v9, v26

    move-object/from16 v3, v39

    :goto_36
    move-object/from16 v24, v1

    goto :goto_37

    :catch_1a
    move-object/from16 v15, v24

    move-object/from16 v12, v25

    move-object/from16 v9, v26

    goto :goto_32

    :catch_1b
    move-object/from16 v15, v24

    move-object/from16 v12, v25

    move-object/from16 v9, v26

    move-object/from16 v3, v39

    goto/16 :goto_2f

    :cond_3e
    move-object/from16 v15, v24

    move-object/from16 v12, v25

    move-object/from16 v9, v26

    move-object/from16 v3, v39

    move-object/from16 v13, v40

    goto :goto_36

    :cond_3f
    :goto_37
    const/4 v1, 0x0

    :goto_38
    if-eqz v1, :cond_40

    move-object v1, v2

    goto :goto_39

    :cond_40
    move-object/from16 v39, v3

    move-object/from16 v42, v8

    move-object/from16 v26, v9

    move-object/from16 v41, v11

    move-object/from16 v25, v12

    move-object/from16 v40, v13

    move-object/from16 v1, v24

    move-object/from16 v24, v15

    goto/16 :goto_31

    :catch_1c
    move-object/from16 v15, v24

    move-object/from16 v12, v25

    move-object/from16 v9, v26

    move-object/from16 v3, v39

    move-object/from16 v13, v40

    move-object/from16 v11, v41

    goto :goto_3e

    :cond_41
    move-object/from16 v15, v24

    move-object/from16 v12, v25

    move-object/from16 v9, v26

    move-object/from16 v3, v39

    move-object/from16 v13, v40

    move-object/from16 v11, v41

    move-object/from16 v8, v42

    const/4 v1, 0x0

    :goto_39
    check-cast v1, LW1/f;

    :goto_3a
    if-eqz v1, :cond_45

    invoke-virtual {v1}, LW1/f;->j()Z

    move-result v2

    if-nez v2, :cond_42

    invoke-virtual {v1}, LW1/f;->b()Ljava/lang/String;

    move-result-object v2

    const/4 v7, 0x1

    invoke-static {v2, v3, v7}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_43

    goto :goto_3b

    :cond_42
    const/4 v7, 0x1

    :goto_3b
    invoke-virtual {v1}, LW1/f;->h()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v11, v7}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_43

    invoke-virtual {v1}, LW1/f;->h()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v13, v7}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_43

    const/4 v2, 0x1

    goto :goto_3c

    :cond_43
    const/4 v2, 0x0

    :goto_3c
    if-eqz v2, :cond_44

    goto :goto_3d

    :cond_44
    const/4 v1, 0x0

    :goto_3d
    if-eqz v1, :cond_45

    invoke-virtual {v1}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v1
    :try_end_1e
    .catch Ljava/lang/Exception; {:try_start_1e .. :try_end_1e} :catch_1d

    goto :goto_3f

    :catch_1d
    :cond_45
    :goto_3e
    const/4 v1, 0x0

    :goto_3f
    if-eqz v36, :cond_48

    invoke-static {v6}, LW1/A;->h(LW1/A;)LW1/d;

    move-result-object v2

    iget-object v2, v2, LW1/d;->g:Lw2/v;

    invoke-virtual {v2}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_48

    invoke-static {v6}, LW1/A;->h(LW1/A;)LW1/d;

    move-result-object v2

    invoke-static {v2}, LW1/d;->b(LW1/d;)Z

    move-result v2

    if-nez v2, :cond_48

    move-object/from16 v2, p1

    move-object/from16 v38, v4

    move-object/from16 v42, v8

    move-object/from16 v26, v9

    move-object/from16 v39, v10

    move-object/from16 v25, v12

    move-object/from16 v24, v15

    move-object/from16 v7, v30

    move/from16 v12, v31

    move/from16 v9, v36

    move/from16 v4, v37

    const/4 v8, 0x0

    move-object v15, v1

    move-object/from16 v1, v34

    :goto_40
    const/16 v10, 0x14

    if-ge v8, v10, :cond_47

    invoke-static {v6}, LW1/A;->h(LW1/A;)LW1/d;

    move-result-object v10

    invoke-static {v10}, LW1/d;->b(LW1/d;)Z

    move-result v10

    if-nez v10, :cond_47

    iput-object v1, v0, LW1/q;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object v2, v0, LW1/q;->c:Ljava/lang/Object;

    iput-object v7, v0, LW1/q;->d:Ljava/lang/Object;

    iput-object v14, v0, LW1/q;->e:Ljava/util/List;

    iput-object v15, v0, LW1/q;->f:Landroid/graphics/Rect;

    iput-boolean v12, v0, LW1/q;->g:Z

    iput v9, v0, LW1/q;->h:I

    iput v4, v0, LW1/q;->i:I

    iput v8, v0, LW1/q;->j:I

    const/4 v10, 0x4

    iput v10, v0, LW1/q;->k:I

    move-object v10, v1

    move-object/from16 v30, v2

    const-wide/16 v1, 0x64

    invoke-static {v1, v2, v0}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v2, v33

    if-ne v1, v2, :cond_46

    return-object v2

    :cond_46
    move-object v1, v10

    const/4 v10, 0x1

    :goto_41
    add-int/2addr v8, v10

    move-object/from16 v33, v2

    move-object/from16 v2, v30

    goto :goto_40

    :cond_47
    move-object v10, v1

    move-object/from16 v30, v2

    move-object/from16 v2, v33

    move/from16 v31, v12

    move-object v8, v14

    move-object v1, v15

    move-object/from16 v14, v30

    move v15, v9

    goto :goto_42

    :cond_48
    move-object/from16 v38, v4

    move-object/from16 v42, v8

    move-object/from16 v26, v9

    move-object/from16 v39, v10

    move-object/from16 v25, v12

    move-object/from16 v24, v15

    move-object/from16 v2, v33

    move-object v8, v14

    move-object/from16 v7, v30

    move-object/from16 v10, v34

    move/from16 v15, v36

    move/from16 v4, v37

    move-object/from16 v14, p1

    :goto_42
    iget-object v9, v0, LW1/q;->o:Ljava/lang/Integer;

    iget-object v12, v0, LW1/q;->n:Ljava/lang/Integer;

    move-object/from16 v33, v2

    const-string v2, "VisualTaskOrchestrator"

    if-eqz v1, :cond_49

    iput-object v1, v14, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Using real input bounds "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " (ignoring model coordinates x="

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " y="

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    invoke-static {v1}, Ld2/f;->b(I)Ljava/lang/Integer;

    move-object v1, v0

    :goto_43
    move-object/from16 p1, v10

    move/from16 v27, v15

    move-object/from16 v4, v39

    move-object/from16 v2, v42

    goto/16 :goto_67

    :cond_49
    if-eqz v12, :cond_4c

    if-eqz v9, :cond_4c

    new-instance v1, Lp2/c;

    invoke-direct {v1}, Lp2/c;-><init>()V

    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v1, v0}, Lp2/c;->f(I)Z

    move-result v0

    if-eqz v0, :cond_4c

    new-instance v0, Lp2/c;

    invoke-direct {v0}, Lp2/c;-><init>()V

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v1}, Lp2/c;->f(I)Z

    move-result v0

    if-eqz v0, :cond_4c

    if-nez v15, :cond_4a

    if-eqz v4, :cond_4b

    :cond_4a
    invoke-static {v6}, LW1/A;->h(LW1/A;)LW1/d;

    move-result-object v0

    invoke-static {v0}, LW1/d;->b(LW1/d;)Z

    move-result v0

    if-eqz v0, :cond_4c

    :cond_4b
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    move-result v1

    int-to-float v1, v1

    const/high16 v3, 0x447a0000    # 1000.0f

    div-float/2addr v1, v3

    iget v4, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    int-to-float v4, v4

    mul-float/2addr v1, v4

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v4

    int-to-float v4, v4

    div-float/2addr v4, v3

    iget v0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    int-to-float v0, v0

    mul-float/2addr v4, v0

    new-instance v0, Landroid/graphics/Rect;

    const/16 v3, 0x28

    int-to-float v3, v3

    sub-float v7, v1, v3

    float-to-int v7, v7

    const/16 v8, 0x1e

    int-to-float v8, v8

    sub-float v11, v4, v8

    float-to-int v11, v11

    add-float/2addr v1, v3

    float-to-int v1, v1

    add-float/2addr v4, v8

    float-to-int v3, v4

    invoke-direct {v0, v7, v11, v1, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    iput-object v0, v14, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Direct visual focus at normalized ("

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ", "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ") -> targetRect "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ld2/f;->b(I)Ljava/lang/Integer;

    move-object/from16 v1, p0

    goto/16 :goto_43

    :cond_4c
    if-nez v15, :cond_4d

    if-eqz v4, :cond_4e

    :cond_4d
    move-object/from16 v1, p0

    goto/16 :goto_81

    :cond_4e
    if-eqz v5, :cond_50

    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_4f

    goto :goto_44

    :cond_4f
    const/4 v0, 0x0

    goto :goto_45

    :cond_50
    :goto_44
    const/4 v0, 0x1

    :goto_45
    if-nez v0, :cond_76

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_51
    :goto_46
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_54

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, LW1/f;

    invoke-virtual {v4}, LW1/f;->j()Z

    move-result v9

    if-nez v9, :cond_52

    invoke-virtual {v4}, LW1/f;->b()Ljava/lang/String;

    move-result-object v9

    const/4 v12, 0x1

    invoke-static {v9, v3, v12}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v9

    if-eqz v9, :cond_53

    goto :goto_47

    :cond_52
    const/4 v12, 0x1

    :goto_47
    invoke-virtual {v4}, LW1/f;->h()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v11, v12}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v9

    if-nez v9, :cond_53

    invoke-virtual {v4}, LW1/f;->h()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v13, v12}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-nez v4, :cond_53

    const/4 v4, 0x1

    goto :goto_48

    :cond_53
    const/4 v4, 0x0

    :goto_48
    if-eqz v4, :cond_51

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_46

    :cond_54
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    move-object/from16 v4, v39

    move-object/from16 v2, v42

    invoke-static {v1, v4, v5, v1, v2}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static/range {v21 .. v21}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v3

    move-object/from16 v9, v27

    invoke-static {v9, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v11, 0x0

    invoke-static {v11}, Ls2/j;->Y0(I)V

    invoke-virtual {v3, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v12

    invoke-virtual {v12}, Ljava/util/regex/Matcher;->find()Z

    move-result v3

    if-nez v3, :cond_55

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    goto :goto_4a

    :cond_55
    new-instance v3, Ljava/util/ArrayList;

    const/16 v11, 0xa

    invoke-direct {v3, v11}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v11, 0x0

    :goto_49
    invoke-static {v12, v1, v11, v3}, LC1/a;->h(Ljava/util/regex/Matcher;Ljava/lang/String;ILjava/util/ArrayList;)I

    move-result v11

    invoke-virtual {v12}, Ljava/util/regex/Matcher;->find()Z

    move-result v13

    if-nez v13, :cond_75

    invoke-static {v1, v11, v3}, LC1/a;->A(Ljava/lang/String;ILjava/util/ArrayList;)V

    move-object v1, v3

    :goto_4a
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_56
    :goto_4b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_58

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, Ljava/lang/String;

    invoke-virtual {v12}, Ljava/lang/String;->length()I

    move-result v12

    const/4 v13, 0x2

    if-lt v12, v13, :cond_57

    const/4 v12, 0x1

    goto :goto_4c

    :cond_57
    const/4 v12, 0x0

    :goto_4c
    if-eqz v12, :cond_56

    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4b

    :cond_58
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_59

    new-instance v0, LW1/e;

    const-string v1, "The named input \'"

    const-string v2, "\' is not exposed as an editable field. No text was entered."

    invoke-static {v1, v5, v2}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v41

    invoke-static {v6}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7, v8}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v42

    const/4 v1, 0x0

    invoke-static {v1}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v44

    const/16 v40, 0x0

    const/16 v43, 0x0

    const/16 v45, 0x8

    move-object/from16 v39, v0

    invoke-direct/range {v39 .. v45}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_59
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const-string v11, "Could not uniquely identify the \'"

    const/4 v12, 0x1

    if-le v1, v12, :cond_66

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_5b

    :cond_5a
    move-object/from16 v1, v38

    const/4 v12, 0x1

    goto :goto_4e

    :cond_5b
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_4d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_5a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LW1/f;

    invoke-virtual {v12}, LW1/f;->f()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v12}, LW1/f;->h()Ljava/lang/String;

    move-result-object v12

    move-object/from16 p1, v1

    move-object/from16 v1, v38

    invoke-static {v13, v1, v12}, Lt/a;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    sget-object v13, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v13, v4, v12, v13, v2}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v5, v13}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v13

    invoke-static {v2, v13}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v12, v13}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v12

    if-eqz v12, :cond_5c

    const/4 v12, 0x0

    goto :goto_4e

    :cond_5c
    move-object/from16 v38, v1

    move-object/from16 v1, p1

    goto :goto_4d

    :goto_4e
    if-eqz v12, :cond_67

    invoke-static {v6}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v1

    move-object/from16 v12, p0

    iget-object v3, v12, LW1/q;->m:Ljava/lang/String;

    invoke-static {v1, v8, v3}, LU0/e;->n(LU0/e;Ljava/util/List;Ljava/lang/String;)LW1/f;

    move-result-object v1

    if-eqz v1, :cond_64

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_4f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_5f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v13, v9

    check-cast v13, LW1/f;

    invoke-virtual {v13}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v13

    invoke-virtual {v13}, Landroid/graphics/Rect;->centerY()I

    move-result v13

    invoke-virtual {v1}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v21

    invoke-virtual/range {v21 .. v21}, Landroid/graphics/Rect;->centerY()I

    move-result v21

    sub-int v13, v13, v21

    invoke-static {v13}, Ljava/lang/Math;->abs(I)I

    move-result v13

    const/16 v12, 0xb4

    if-gt v13, v12, :cond_5d

    const/4 v13, 0x1

    goto :goto_50

    :cond_5d
    const/4 v13, 0x0

    :goto_50
    if-eqz v13, :cond_5e

    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5e
    move-object/from16 v12, p0

    goto :goto_4f

    :cond_5f
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_60

    const/4 v1, 0x0

    goto :goto_52

    :cond_60
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-nez v9, :cond_61

    :goto_51
    move-object v1, v3

    goto :goto_52

    :cond_61
    move-object v9, v3

    check-cast v9, LW1/f;

    invoke-virtual {v9}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v9

    invoke-virtual {v9}, Landroid/graphics/Rect;->centerY()I

    move-result v9

    invoke-virtual {v1}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v12

    invoke-virtual {v12}, Landroid/graphics/Rect;->centerY()I

    move-result v12

    sub-int/2addr v9, v12

    invoke-static {v9}, Ljava/lang/Math;->abs(I)I

    move-result v9

    :cond_62
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object v13, v12

    check-cast v13, LW1/f;

    invoke-virtual {v13}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v13

    invoke-virtual {v13}, Landroid/graphics/Rect;->centerY()I

    move-result v13

    invoke-virtual {v1}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v18

    invoke-virtual/range {v18 .. v18}, Landroid/graphics/Rect;->centerY()I

    move-result v18

    sub-int v13, v13, v18

    invoke-static {v13}, Ljava/lang/Math;->abs(I)I

    move-result v13

    if-le v9, v13, :cond_63

    move-object v3, v12

    move v9, v13

    :cond_63
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-nez v12, :cond_62

    goto :goto_51

    :goto_52
    check-cast v1, LW1/f;

    goto :goto_53

    :cond_64
    const/4 v1, 0x0

    :goto_53
    if-nez v1, :cond_65

    new-instance v0, LW1/e;

    const-string v1, "\' input. No text was entered; inspect the current screen and name the exact field."

    invoke-static {v11, v5, v1}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v38

    invoke-static {v6}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7, v8}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v39

    const/4 v1, 0x0

    invoke-static {v1}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v41

    const/16 v37, 0x0

    const/16 v40, 0x0

    const/16 v42, 0x8

    move-object/from16 v36, v0

    invoke-direct/range {v36 .. v42}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_65
    invoke-virtual {v1}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v0

    iput-object v0, v14, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    move-object/from16 v1, p0

    move-object/from16 p1, v10

    move/from16 v27, v15

    goto/16 :goto_67

    :cond_66
    move-object/from16 v1, v38

    :cond_67
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_54
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v18

    if-eqz v18, :cond_6f

    move-object/from16 p1, v10

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    move-object/from16 v18, v10

    check-cast v18, LW1/f;

    move-object/from16 v24, v13

    invoke-virtual/range {v18 .. v18}, LW1/f;->f()Ljava/lang/String;

    move-result-object v13

    move/from16 v27, v15

    invoke-virtual/range {v18 .. v18}, LW1/f;->h()Ljava/lang/String;

    move-result-object v15

    invoke-static {v13, v1, v15}, Lt/a;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    sget-object v15, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v15, v4, v13, v15, v2}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-static/range {v21 .. v21}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v15

    invoke-static {v9, v15}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v18, 0x0

    invoke-static/range {v18 .. v18}, Ls2/j;->Y0(I)V

    invoke-virtual {v15, v13}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v15

    invoke-virtual {v15}, Ljava/util/regex/Matcher;->find()Z

    move-result v18

    if-nez v18, :cond_68

    invoke-virtual {v13}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-static {v13}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v13

    move-object/from16 v38, v1

    move-object/from16 v36, v9

    goto :goto_55

    :cond_68
    move-object/from16 v38, v1

    new-instance v1, Ljava/util/ArrayList;

    move-object/from16 v36, v9

    const/16 v9, 0xa

    invoke-direct {v1, v9}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v9, 0x0

    :cond_69
    invoke-static {v15, v13, v9, v1}, LC1/a;->h(Ljava/util/regex/Matcher;Ljava/lang/String;ILjava/util/ArrayList;)I

    move-result v9

    invoke-virtual {v15}, Ljava/util/regex/Matcher;->find()Z

    move-result v18

    if-nez v18, :cond_69

    invoke-static {v13, v9, v1}, LC1/a;->A(Ljava/lang/String;ILjava/util/ArrayList;)V

    move-object v13, v1

    :goto_55
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_6d

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_6b

    :cond_6a
    const/4 v1, 0x1

    goto :goto_56

    :cond_6b
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_6c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_6a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-interface {v13, v9}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_6c

    const/4 v1, 0x0

    :goto_56
    if-eqz v1, :cond_6d

    const/4 v1, 0x1

    goto :goto_57

    :cond_6d
    const/4 v1, 0x0

    :goto_57
    if-eqz v1, :cond_6e

    invoke-virtual {v12, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_6e
    move-object/from16 v10, p1

    move-object/from16 v13, v24

    move/from16 v15, v27

    move-object/from16 v9, v36

    move-object/from16 v1, v38

    goto/16 :goto_54

    :cond_6f
    move-object/from16 p1, v10

    move/from16 v27, v15

    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_70

    const/4 v1, 0x0

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    goto :goto_58

    :cond_70
    const/4 v1, 0x0

    const/4 v9, 0x0

    :goto_58
    check-cast v9, LW1/f;

    if-nez v9, :cond_72

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v9

    if-ne v9, v3, :cond_71

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    goto :goto_59

    :cond_71
    const/4 v1, 0x0

    :goto_59
    move-object v9, v1

    check-cast v9, LW1/f;

    :cond_72
    if-eqz v9, :cond_73

    invoke-virtual {v9}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v1

    goto :goto_5a

    :cond_73
    const/4 v1, 0x0

    :goto_5a
    iput-object v1, v14, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    if-nez v1, :cond_74

    new-instance v0, LW1/e;

    const-string v1, "\' input. No text was entered."

    invoke-static {v11, v5, v1}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v38

    invoke-static {v6}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7, v8}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v39

    const/4 v1, 0x0

    invoke-static {v1}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v41

    const/16 v37, 0x0

    const/16 v40, 0x0

    const/16 v42, 0x8

    move-object/from16 v36, v0

    invoke-direct/range {v36 .. v42}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :cond_74
    move-object/from16 v1, p0

    goto/16 :goto_67

    :cond_75
    move-object/from16 v36, v9

    move-object/from16 p1, v10

    move-object v9, v1

    move-object/from16 v1, p0

    move-object v1, v9

    move-object/from16 v9, v36

    goto/16 :goto_49

    :cond_76
    move-object/from16 v1, p0

    move-object/from16 p1, v10

    move/from16 v27, v15

    move-object/from16 v4, v39

    move-object/from16 v2, v42

    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_5b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_7d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v9, v7

    check-cast v9, LW1/f;

    invoke-virtual {v9}, LW1/f;->f()Ljava/lang/String;

    move-result-object v10

    sget-object v12, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v12, v4, v10, v12, v2}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    move-object/from16 v12, v26

    invoke-static {v10, v12}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v15

    if-nez v15, :cond_7a

    const-string v15, "describe your"

    invoke-static {v10, v15}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v15

    if-nez v15, :cond_7a

    move-object/from16 v15, v25

    invoke-static {v10, v15}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v18

    if-nez v18, :cond_79

    move-object/from16 v18, v0

    move-object/from16 v0, v24

    invoke-static {v10, v0}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_78

    invoke-virtual {v9}, LW1/f;->j()Z

    move-result v10

    if-nez v10, :cond_77

    invoke-virtual {v9}, LW1/f;->b()Ljava/lang/String;

    move-result-object v10

    move-object/from16 v24, v0

    const/4 v0, 0x1

    invoke-static {v10, v3, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v10

    if-eqz v10, :cond_7b

    goto :goto_5d

    :cond_77
    move-object/from16 v24, v0

    :goto_5c
    const/4 v0, 0x1

    goto :goto_5d

    :cond_78
    move-object/from16 v24, v0

    goto :goto_5e

    :cond_79
    move-object/from16 v18, v0

    goto :goto_5c

    :cond_7a
    move-object/from16 v18, v0

    move-object/from16 v15, v25

    goto :goto_5c

    :goto_5d
    invoke-virtual {v9}, LW1/f;->h()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v11, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v9

    if-nez v9, :cond_7b

    const/4 v0, 0x1

    goto :goto_5f

    :cond_7b
    :goto_5e
    const/4 v0, 0x0

    :goto_5f
    if-eqz v0, :cond_7c

    goto :goto_60

    :cond_7c
    move-object/from16 v26, v12

    move-object/from16 v25, v15

    move-object/from16 v0, v18

    goto :goto_5b

    :cond_7d
    const/4 v7, 0x0

    :goto_60
    check-cast v7, LW1/f;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_61
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_81

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    move-object v12, v10

    check-cast v12, LW1/f;

    invoke-virtual {v12}, LW1/f;->j()Z

    move-result v15

    if-nez v15, :cond_7e

    invoke-virtual {v12}, LW1/f;->b()Ljava/lang/String;

    move-result-object v15

    move-object/from16 v18, v9

    const/4 v9, 0x1

    invoke-static {v15, v3, v9}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v15

    if-eqz v15, :cond_7f

    goto :goto_62

    :cond_7e
    move-object/from16 v18, v9

    const/4 v9, 0x1

    :goto_62
    invoke-virtual {v12}, LW1/f;->h()Ljava/lang/String;

    move-result-object v15

    invoke-static {v15, v11, v9}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v15

    if-nez v15, :cond_7f

    invoke-virtual {v12}, LW1/f;->h()Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v13, v9}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v12

    if-nez v12, :cond_7f

    const/4 v9, 0x1

    goto :goto_63

    :cond_7f
    const/4 v9, 0x0

    :goto_63
    if-eqz v9, :cond_80

    invoke-virtual {v0, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_80
    move-object/from16 v9, v18

    goto :goto_61

    :cond_81
    if-nez v7, :cond_85

    invoke-static {v0}, LY1/i;->q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, LW1/f;

    if-nez v7, :cond_85

    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_82
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_84

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v7, v3

    check-cast v7, LW1/f;

    invoke-virtual {v7}, LW1/f;->j()Z

    move-result v8

    if-eqz v8, :cond_83

    invoke-virtual {v7}, LW1/f;->h()Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x1

    invoke-static {v8, v11, v9}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_83

    invoke-virtual {v7}, LW1/f;->h()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v13, v9}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v7

    if-nez v7, :cond_83

    const/4 v7, 0x1

    goto :goto_64

    :cond_83
    const/4 v7, 0x0

    :goto_64
    if-eqz v7, :cond_82

    goto :goto_65

    :cond_84
    const/4 v3, 0x0

    :goto_65
    move-object v7, v3

    check-cast v7, LW1/f;

    :cond_85
    if-eqz v7, :cond_86

    invoke-virtual {v7}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v0

    goto :goto_66

    :cond_86
    const/4 v0, 0x0

    :goto_66
    iput-object v0, v14, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    :goto_67
    if-nez v31, :cond_88

    if-eqz v27, :cond_87

    goto :goto_68

    :cond_87
    const/4 v0, 0x0

    goto :goto_69

    :cond_88
    :goto_68
    const/4 v0, 0x1

    :goto_69
    if-eqz v5, :cond_8c

    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v3, v4, v5, v3, v2}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v10, "compose"

    const-string v11, "subject"

    const-string v7, "recipient"

    const-string v8, "email"

    const-string v9, "message"

    const-string v12, "body"

    const-string v13, "to"

    filled-new-array/range {v7 .. v13}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_8a

    :cond_89
    const/4 v2, 0x0

    :goto_6a
    const/4 v3, 0x1

    goto :goto_6b

    :cond_8a
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_8b
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_89

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v2, v4}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_8b

    const/4 v2, 0x1

    goto :goto_6a

    :goto_6b
    if-ne v2, v3, :cond_8c

    const/16 v49, 0x1

    goto :goto_6c

    :cond_8c
    const/16 v49, 0x0

    :goto_6c
    sget-object v2, LB1/n;->a:LB1/n;

    sget-object v3, LB1/g;->f:LB1/g;

    invoke-virtual {v2, v3}, LB1/n;->x(LB1/g;)V

    sget-object v2, LB1/s;->a:LB2/d;

    if-nez v5, :cond_8d

    const-string v2, "focused-field"

    :goto_6d
    move-object/from16 v3, v23

    goto :goto_6e

    :cond_8d
    move-object v2, v5

    goto :goto_6d

    :goto_6e
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    sget-object v4, LB1/n;->b:LB1/e;

    if-eqz v4, :cond_8e

    invoke-virtual {v4}, LB1/e;->a()J

    move-result-wide v7

    invoke-static {v7, v8}, Ld2/f;->c(J)Ljava/lang/Long;

    move-result-object v4

    goto :goto_6f

    :cond_8e
    const/4 v4, 0x0

    :goto_6f
    new-instance v7, LW1/p;

    iget-object v8, v1, LW1/q;->q:Ljava/lang/String;

    iget-boolean v9, v1, LW1/q;->p:Z

    const/16 v50, 0x0

    move-object/from16 v43, v7

    move-object/from16 v44, p1

    move-object/from16 v45, v8

    move-object/from16 v46, v14

    move/from16 v47, v9

    move/from16 v48, v0

    invoke-direct/range {v43 .. v50}, LW1/p;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Ljava/lang/String;Lkotlin/jvm/internal/t;ZZZLb2/d;)V

    move-object/from16 v10, p1

    iput-object v10, v1, LW1/q;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object v14, v1, LW1/q;->c:Ljava/lang/Object;

    const/4 v8, 0x0

    iput-object v8, v1, LW1/q;->d:Ljava/lang/Object;

    iput-object v8, v1, LW1/q;->e:Ljava/util/List;

    iput-object v8, v1, LW1/q;->f:Landroid/graphics/Rect;

    iput v0, v1, LW1/q;->h:I

    const/4 v8, 0x5

    iput v8, v1, LW1/q;->k:I

    invoke-static {v2, v4, v7, v1}, LB1/s;->b(Ljava/lang/String;Ljava/lang/Long;Lk2/l;Ld2/c;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v4, v33

    if-ne v2, v4, :cond_8f

    return-object v4

    :cond_8f
    move-object v7, v10

    const/4 v8, 0x1

    :goto_70
    invoke-static {v8}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v9

    invoke-static {v2, v9}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v7}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v8

    if-eqz v8, :cond_91

    invoke-virtual {v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v8

    if-eqz v8, :cond_91

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    if-nez v8, :cond_90

    goto :goto_71

    :cond_90
    move-object v11, v8

    goto :goto_72

    :cond_91
    :goto_71
    move-object/from16 v11, v29

    :goto_72
    if-nez v0, :cond_93

    move-object/from16 v8, v32

    const/4 v0, 0x1

    invoke-static {v11, v8, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_94

    move-object/from16 v8, v35

    invoke-static {v11, v8, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-eqz v8, :cond_92

    goto :goto_73

    :cond_92
    const/4 v8, 0x0

    goto :goto_74

    :cond_93
    const/4 v0, 0x1

    :cond_94
    :goto_73
    move v8, v0

    :goto_74
    if-eqz v2, :cond_95

    if-eqz v8, :cond_95

    iput-object v7, v1, LW1/q;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object v14, v1, LW1/q;->c:Ljava/lang/Object;

    iput-boolean v2, v1, LW1/q;->g:Z

    iput v8, v1, LW1/q;->h:I

    const/4 v9, 0x6

    iput v9, v1, LW1/q;->k:I

    const-wide/16 v9, 0x12c

    invoke-static {v9, v10, v1}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v4, :cond_95

    return-object v4

    :cond_95
    :goto_75
    if-eqz v2, :cond_96

    iget-boolean v9, v1, LW1/q;->p:Z

    if-eqz v9, :cond_96

    if-nez v8, :cond_96

    iput-object v7, v1, LW1/q;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object v14, v1, LW1/q;->c:Ljava/lang/Object;

    iput-boolean v2, v1, LW1/q;->g:Z

    iput v8, v1, LW1/q;->h:I

    const/4 v9, 0x7

    iput v9, v1, LW1/q;->k:I

    const-wide/16 v9, 0x78

    invoke-static {v9, v10, v1}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v4, :cond_96

    return-object v4

    :cond_96
    :goto_76
    iput-object v7, v1, LW1/q;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object v14, v1, LW1/q;->c:Ljava/lang/Object;

    iput-boolean v2, v1, LW1/q;->g:Z

    iput v8, v1, LW1/q;->h:I

    const/16 v9, 0x8

    iput v9, v1, LW1/q;->k:I

    const-wide/16 v9, 0x190

    invoke-static {v9, v10, v1}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v4, :cond_97

    return-object v4

    :cond_97
    :goto_77
    iput-object v7, v1, LW1/q;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object v14, v1, LW1/q;->c:Ljava/lang/Object;

    iput-boolean v2, v1, LW1/q;->g:Z

    iput v8, v1, LW1/q;->h:I

    const/16 v9, 0x9

    iput v9, v1, LW1/q;->k:I

    invoke-static {v6, v1}, LW1/A;->b(LW1/A;Ld2/c;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v4, :cond_98

    return-object v4

    :cond_98
    :goto_78
    invoke-virtual {v7}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v9

    if-nez v9, :cond_99

    invoke-virtual {v7}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v9

    :cond_99
    if-eqz v9, :cond_9a

    invoke-static {v6}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v10

    invoke-virtual {v10, v9}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v10

    goto :goto_79

    :cond_9a
    move-object/from16 v10, v22

    :goto_79
    if-eqz v8, :cond_9c

    if-eqz v2, :cond_9b

    invoke-virtual {v7}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->E()Z

    move-result v4

    if-eqz v4, :cond_9b

    move-object v4, v9

    move v9, v0

    goto :goto_7b

    :cond_9b
    move-object v4, v9

    const/4 v9, 0x0

    goto :goto_7b

    :cond_9c
    iget-object v11, v14, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    check-cast v11, Landroid/graphics/Rect;

    iput-object v7, v1, LW1/q;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object v9, v1, LW1/q;->c:Ljava/lang/Object;

    iput-object v10, v1, LW1/q;->d:Ljava/lang/Object;

    iput-boolean v2, v1, LW1/q;->g:Z

    iput v8, v1, LW1/q;->h:I

    const/16 v12, 0xa

    iput v12, v1, LW1/q;->k:I

    iget-object v12, v1, LW1/q;->q:Ljava/lang/String;

    invoke-static {v7, v11, v12, v1}, LB1/c;->b(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Landroid/graphics/Rect;Ljava/lang/String;LW1/q;)Ljava/lang/Object;

    move-result-object v11

    if-ne v11, v4, :cond_9d

    return-object v4

    :cond_9d
    move-object v4, v9

    :goto_7a
    check-cast v11, LB1/w;

    invoke-virtual {v11}, LB1/w;->a()Z

    move-result v9

    :goto_7b
    if-eqz v2, :cond_9e

    if-eqz v9, :cond_9e

    move v12, v0

    goto :goto_7c

    :cond_9e
    const/4 v12, 0x0

    :goto_7c
    invoke-static {v6}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4, v10}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v7, v0}, LW1/A;->u(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Ljava/lang/String;)V

    sget-object v0, LB1/n;->a:LB1/n;

    if-nez v5, :cond_9f

    move-object/from16 v5, v28

    :cond_9f
    invoke-virtual {v3, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v12, :cond_a0

    const-string v5, "field readback verified"

    goto :goto_7d

    :cond_a0
    const-string v5, "field readback failed"

    :goto_7d
    invoke-virtual {v0, v3, v5, v12}, LB1/n;->o(Ljava/lang/String;Ljava/lang/String;Z)V

    if-eqz v12, :cond_a1

    sget-object v3, LB1/g;->h:LB1/g;

    goto :goto_7e

    :cond_a1
    sget-object v3, LB1/g;->j:LB1/g;

    :goto_7e
    invoke-virtual {v0, v3}, LB1/n;->x(LB1/g;)V

    if-eqz v12, :cond_a2

    const-string v0, "Text entered and verified in the named input. Inspect the fresh screen; submit only by clicking the visible intended control when the user explicitly requested submission."

    :goto_7f
    move-object v13, v0

    goto :goto_80

    :cond_a2
    if-eqz v2, :cond_a3

    if-nez v9, :cond_a3

    if-eqz v8, :cond_a3

    const-string v0, "NOT CONFIRMED: the text was sent but is NOT visible in the page input. Do NOT say it was typed and do NOT tap Generate. LOOK at the latest screen frame: if the prompt box still shows its placeholder, tap inside the prompt box ONCE, then call type_text again. If it fails twice, tell the user honestly."

    goto :goto_7f

    :cond_a3
    if-eqz v2, :cond_a4

    if-nez v9, :cond_a4

    const-string v0, "FAILED: Text input was attempted, but could NOT be verified in the input field. NEXT ACTION: Tap the input box directly to focus it, then retry."

    goto :goto_7f

    :cond_a4
    if-eqz v8, :cond_a5

    const-string v0, "FAILED: No page input box was found (the address bar is never used). If this is the Flow homepage there is NO prompt box yet: tap \'+ New project\' first, wait for the editor, then call type_text."

    goto :goto_7f

    :cond_a5
    const-string v0, "FAILED: Could not type into input field. Tap the text field first, then call type_text."

    goto :goto_7f

    :goto_80
    invoke-static {v6}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4, v10}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v14

    new-instance v0, LW1/e;

    invoke-static {v12}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v16

    const/16 v17, 0x8

    const/4 v15, 0x0

    move-object v11, v0

    invoke-direct/range {v11 .. v17}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :goto_81
    if-eqz v4, :cond_a6

    const-string v0, "Google AI Studio"

    goto :goto_82

    :cond_a6
    const-string v0, "Google Flow"

    :goto_82
    invoke-static {v6}, LW1/A;->h(LW1/A;)LW1/d;

    move-result-object v2

    invoke-static {v2}, LW1/d;->b(LW1/d;)Z

    move-result v2

    if-nez v2, :cond_a8

    invoke-static {v6}, LW1/A;->h(LW1/A;)LW1/d;

    move-result-object v2

    iget-object v2, v2, LW1/d;->g:Lw2/v;

    invoke-virtual {v2}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_a7

    const-string v2, "\'s prompt field is not exposed to accessibility. Screen Share is enabled, but Android has not delivered a fresh frame yet; wait for the preview to update and retry once."

    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_83
    move-object v11, v0

    goto :goto_84

    :cond_a7
    const-string v2, "\'s prompt field is not exposed to accessibility and no visual frame is available. Enable Screen Share once, then JARVIS can target the visible prompt field."

    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_83

    :cond_a8
    const-string v2, "\'s prompt field could not be identified from the current frame. Keep the editor/composer visible and inspect the screen before retrying."

    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_83

    :goto_84
    new-instance v0, LW1/e;

    invoke-static {v6}, LW1/A;->c(LW1/A;)LU0/e;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7, v8}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v12

    const/4 v2, 0x0

    invoke-static {v2}, Ld2/f;->a(Z)Ljava/lang/Boolean;

    move-result-object v14

    const/4 v10, 0x0

    const/4 v13, 0x0

    const/16 v15, 0x8

    move-object v9, v0

    invoke-direct/range {v9 .. v15}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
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
