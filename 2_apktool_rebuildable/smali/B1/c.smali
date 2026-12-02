.class public final LB1/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LB1/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LB1/c;->a:LB1/c;

    return-void
.end method

.method public static synthetic b(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Landroid/graphics/Rect;Ljava/lang/String;LW1/q;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LB1/c;->a:LB1/c;

    const/4 v4, 0x2

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v5, p3

    invoke-virtual/range {v0 .. v5}, LB1/c;->a(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Landroid/graphics/Rect;Ljava/lang/String;ILd2/c;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Landroid/graphics/Rect;Ljava/lang/String;ILd2/c;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p5

    instance-of v1, v0, LB1/b;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LB1/b;

    iget v2, v1, LB1/b;->i:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LB1/b;->i:I

    move-object/from16 v2, p0

    goto :goto_0

    :cond_0
    new-instance v1, LB1/b;

    move-object/from16 v2, p0

    invoke-direct {v1, v2, v0}, LB1/b;-><init>(LB1/c;Ld2/c;)V

    :goto_0
    iget-object v0, v1, LB1/b;->g:Ljava/lang/Object;

    sget-object v3, Lc2/a;->b:Lc2/a;

    iget v4, v1, LB1/b;->i:I

    const/4 v5, 0x1

    if-eqz v4, :cond_2

    if-ne v4, v5, :cond_1

    iget v4, v1, LB1/b;->f:I

    iget v6, v1, LB1/b;->e:I

    iget-object v7, v1, LB1/b;->d:Ljava/lang/String;

    iget-object v8, v1, LB1/b;->c:Landroid/graphics/Rect;

    iget-object v9, v1, LB1/b;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static {v0}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v0, v9

    move-object/from16 v16, v7

    move-object v7, v1

    move-object v1, v8

    move-object/from16 v8, v16

    goto :goto_2

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, LS2/a;->P(Ljava/lang/Object;)V

    invoke-static/range {p3 .. p3}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_3

    new-instance v0, LB1/w;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v7, 0x1

    const-string v8, "Empty text to type"

    const/16 v11, 0x1c

    move-object v6, v0

    invoke-direct/range {v6 .. v11}, LB1/w;-><init>(ZLjava/lang/String;ZZI)V

    return-object v0

    :cond_3
    if-ltz p4, :cond_c

    const/4 v4, 0x0

    move-object v8, v0

    move-object v6, v1

    move v7, v4

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move/from16 v4, p4

    :goto_1
    iput-object v0, v6, LB1/b;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object v1, v6, LB1/b;->c:Landroid/graphics/Rect;

    iput-object v8, v6, LB1/b;->d:Ljava/lang/String;

    iput v4, v6, LB1/b;->e:I

    iput v7, v6, LB1/b;->f:I

    iput v5, v6, LB1/b;->i:I

    const-wide/16 v9, 0x50

    invoke-static {v9, v10, v6}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v3, :cond_4

    return-object v3

    :cond_4
    move-object/from16 v16, v6

    move v6, v4

    move v4, v7

    move-object/from16 v7, v16

    :goto_2
    invoke-virtual {v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v9

    if-nez v9, :cond_5

    invoke-virtual {v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v9

    :cond_5
    if-nez v9, :cond_6

    if-lt v4, v6, :cond_b

    new-instance v0, LB1/w;

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v11, 0x0

    const-string v12, "No active root node found to verify typed text"

    const/16 v15, 0x1c

    move-object v10, v0

    invoke-direct/range {v10 .. v15}, LB1/w;-><init>(ZLjava/lang/String;ZZI)V

    return-object v0

    :cond_6
    if-eqz v1, :cond_7

    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    move-result v10

    if-lez v10, :cond_7

    invoke-static {v9, v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->w(Landroid/view/accessibility/AccessibilityNodeInfo;Landroid/graphics/Rect;)Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v10

    goto :goto_3

    :cond_7
    const/4 v10, 0x0

    :goto_3
    if-nez v10, :cond_8

    if-nez v1, :cond_8

    invoke-virtual {v9, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->findFocus(I)Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v10

    if-nez v10, :cond_8

    invoke-static {v9}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y(Landroid/view/accessibility/AccessibilityNodeInfo;)Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v9

    move-object v10, v9

    :cond_8
    if-eqz v10, :cond_b

    invoke-virtual {v10}, Landroid/view/accessibility/AccessibilityNodeInfo;->isVisibleToUser()Z

    move-result v9

    if-eqz v9, :cond_b

    invoke-virtual {v10}, Landroid/view/accessibility/AccessibilityNodeInfo;->isEditable()Z

    move-result v9

    if-eqz v9, :cond_b

    invoke-virtual {v10}, Landroid/view/accessibility/AccessibilityNodeInfo;->getText()Ljava/lang/CharSequence;

    move-result-object v9

    if-eqz v9, :cond_9

    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v9

    if-nez v9, :cond_a

    :cond_9
    const-string v9, ""

    :cond_a
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v10

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v11

    new-instance v12, Ljava/lang/StringBuilder;

    const-string v13, "Verify typing: target length="

    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, ", expected length="

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    const-string v11, "ActionVerifier"

    invoke-static {v11, v10}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v10, LB1/a;

    const/4 v11, 0x0

    invoke-direct {v10, v11}, LB1/a;-><init>(I)V

    invoke-virtual {v10, v9}, LB1/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v10, v8}, LB1/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    invoke-static {v9, v10}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_b

    new-instance v0, LB1/w;

    const/4 v13, 0x1

    const/4 v14, 0x0

    const/4 v11, 0x1

    const-string v12, "Text verified in target field"

    const/16 v15, 0x10

    move-object v10, v0

    invoke-direct/range {v10 .. v15}, LB1/w;-><init>(ZLjava/lang/String;ZZI)V

    return-object v0

    :cond_b
    if-eq v4, v6, :cond_c

    add-int/lit8 v4, v4, 0x1

    move-object/from16 v16, v7

    move v7, v4

    move v4, v6

    move-object/from16 v6, v16

    goto/16 :goto_1

    :cond_c
    new-instance v0, LB1/w;

    const/4 v12, 0x0

    const/4 v13, 0x1

    const/4 v10, 0x0

    const-string v11, "Text mismatch: the target input value did not match the requested text"

    const/16 v14, 0x8

    move-object v9, v0

    invoke-direct/range {v9 .. v14}, LB1/w;-><init>(ZLjava/lang/String;ZZI)V

    return-object v0
.end method
