.class public LU0/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj0/e;


# static fields
.field public static b:LU0/e;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/view/View;I)V
    .locals 1

    packed-switch p2, :pswitch_data_0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void

    .line 3
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1e

    if-lt p2, v0, :cond_0

    .line 5
    new-instance p2, LP/t;

    const/4 v0, 0x6

    .line 6
    invoke-direct {p2, p1, v0}, LU0/e;-><init>(Landroid/view/View;I)V

    goto :goto_0

    .line 7
    :cond_0
    new-instance p2, LU0/e;

    const/4 v0, 0x6

    invoke-direct {p2, p1, v0}, LU0/e;-><init>(Landroid/view/View;I)V

    :goto_0
    return-void

    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_0
    .end packed-switch
.end method

.method public static A([B)LQ2/k;
    .locals 8

    sget-object v0, LQ2/k;->e:LQ2/k;

    array-length v0, p0

    array-length v1, p0

    int-to-long v2, v1

    const/4 v1, 0x0

    int-to-long v4, v1

    int-to-long v6, v0

    invoke-static/range {v2 .. v7}, LQ2/b;->d(JJJ)V

    new-instance v2, LQ2/k;

    invoke-static {v1, v0, p0}, LY1/h;->X(II[B)[B

    move-result-object p0

    invoke-direct {v2, p0}, LQ2/k;-><init>([B)V

    return-object v2
.end method

.method public static final C(LU0/e;Ljava/util/ArrayList;Lkotlin/jvm/internal/s;Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 22

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    new-instance v9, Landroid/graphics/Rect;

    invoke-direct {v9}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {v2, v9}, Landroid/view/accessibility/AccessibilityNodeInfo;->getBoundsInScreen(Landroid/graphics/Rect;)V

    invoke-virtual/range {p3 .. p3}, Landroid/view/accessibility/AccessibilityNodeInfo;->getText()Ljava/lang/CharSequence;

    move-result-object v3

    const-string v4, ""

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-static {v3}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_1

    :cond_0
    move-object v3, v4

    :cond_1
    invoke-virtual/range {p3 .. p3}, Landroid/view/accessibility/AccessibilityNodeInfo;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object v5

    if-eqz v5, :cond_3

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_3

    invoke-static {v5}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_2

    goto :goto_0

    :cond_2
    move-object v6, v5

    goto :goto_1

    :cond_3
    :goto_0
    move-object v6, v4

    :goto_1
    invoke-virtual/range {p3 .. p3}, Landroid/view/accessibility/AccessibilityNodeInfo;->getClassName()Ljava/lang/CharSequence;

    move-result-object v5

    if-eqz v5, :cond_5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_4

    goto :goto_2

    :cond_4
    move-object v7, v5

    goto :goto_3

    :cond_5
    :goto_2
    move-object v7, v4

    :goto_3
    invoke-virtual/range {p3 .. p3}, Landroid/view/accessibility/AccessibilityNodeInfo;->getViewIdResourceName()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_6

    move-object v8, v4

    goto :goto_4

    :cond_6
    move-object v8, v5

    :goto_4
    invoke-virtual/range {p3 .. p3}, Landroid/view/accessibility/AccessibilityNodeInfo;->getParent()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v4

    const/4 v15, 0x0

    move v5, v15

    :goto_5
    const/4 v10, 0x1

    if-eqz v4, :cond_8

    const/4 v11, 0x3

    if-ge v5, v11, :cond_8

    invoke-virtual {v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->isClickable()Z

    move-result v11

    if-eqz v11, :cond_7

    move v4, v10

    goto :goto_6

    :cond_7
    invoke-virtual {v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->getParent()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v4

    add-int/lit8 v5, v5, 0x1

    goto :goto_5

    :cond_8
    move v4, v15

    :goto_6
    invoke-virtual/range {p3 .. p3}, Landroid/view/accessibility/AccessibilityNodeInfo;->isClickable()Z

    move-result v5

    if-nez v5, :cond_a

    if-eqz v4, :cond_9

    goto :goto_7

    :cond_9
    move v11, v15

    goto :goto_8

    :cond_a
    :goto_7
    move v11, v10

    :goto_8
    invoke-virtual/range {p3 .. p3}, Landroid/view/accessibility/AccessibilityNodeInfo;->isCheckable()Z

    move-result v12

    invoke-virtual/range {p3 .. p3}, Landroid/view/accessibility/AccessibilityNodeInfo;->getActionList()Ljava/util/List;

    move-result-object v4

    const-string v5, "getActionList(...)"

    invoke-static {v5, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_c

    :cond_b
    move v4, v15

    goto :goto_9

    :cond_c
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_d
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_b

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-virtual {v5}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->getId()I

    move-result v13

    const/high16 v14, 0x200000

    if-eq v13, v14, :cond_e

    invoke-virtual {v5}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->getId()I

    move-result v5

    const v13, 0x8000

    if-ne v5, v13, :cond_d

    :cond_e
    move v4, v10

    :goto_9
    invoke-virtual/range {p3 .. p3}, Landroid/view/accessibility/AccessibilityNodeInfo;->isEditable()Z

    move-result v5

    if-nez v5, :cond_10

    const-string v5, "EditText"

    invoke-static {v7, v5, v10}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_10

    if-eqz v4, :cond_f

    goto :goto_a

    :cond_f
    move v13, v15

    goto :goto_b

    :cond_10
    :goto_a
    move v13, v10

    :goto_b
    invoke-virtual/range {p3 .. p3}, Landroid/view/accessibility/AccessibilityNodeInfo;->isScrollable()Z

    move-result v14

    invoke-static {v3}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_11

    invoke-static {v6}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_11

    invoke-virtual/range {p3 .. p3}, Landroid/view/accessibility/AccessibilityNodeInfo;->getChildCount()I

    move-result v4

    if-lez v4, :cond_11

    if-eqz v11, :cond_11

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v15}, LU0/e;->f(Landroid/view/accessibility/AccessibilityNodeInfo;I)Ljava/util/List;

    move-result-object v16

    invoke-interface/range {v16 .. v16}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_11

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-string v17, " \u2022 "

    const/16 v18, 0x0

    const/16 v21, 0x3e

    invoke-static/range {v16 .. v21}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v3

    :cond_11
    move-object v5, v3

    invoke-virtual {v9}, Landroid/graphics/Rect;->width()I

    move-result v3

    const/4 v4, 0x5

    if-le v3, v4, :cond_13

    invoke-virtual {v9}, Landroid/graphics/Rect;->height()I

    move-result v3

    if-le v3, v4, :cond_13

    if-nez v11, :cond_12

    if-nez v12, :cond_12

    if-nez v13, :cond_12

    if-nez v14, :cond_12

    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_12

    invoke-static {v6}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_13

    :cond_12
    new-instance v10, LW1/f;

    iget v4, v1, Lkotlin/jvm/internal/s;->b:I

    add-int/lit8 v3, v4, 0x1

    iput v3, v1, Lkotlin/jvm/internal/s;->b:I

    invoke-virtual/range {p3 .. p3}, Landroid/view/accessibility/AccessibilityNodeInfo;->isChecked()Z

    move-result v16

    move-object v3, v10

    move-object v15, v10

    move v10, v11

    move v11, v12

    move/from16 v12, v16

    invoke-direct/range {v3 .. v14}, LW1/f;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Rect;ZZZZZ)V

    invoke-virtual {v0, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_13
    invoke-virtual/range {p3 .. p3}, Landroid/view/accessibility/AccessibilityNodeInfo;->getChildCount()I

    move-result v3

    const/4 v15, 0x0

    :goto_c
    if-ge v15, v3, :cond_15

    invoke-virtual {v2, v15}, Landroid/view/accessibility/AccessibilityNodeInfo;->getChild(I)Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v4

    if-nez v4, :cond_14

    move-object/from16 v5, p0

    goto :goto_d

    :cond_14
    move-object/from16 v5, p0

    invoke-static {v5, v0, v1, v4}, LU0/e;->C(LU0/e;Ljava/util/ArrayList;Lkotlin/jvm/internal/s;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    :goto_d
    add-int/lit8 v15, v15, 0x1

    goto :goto_c

    :cond_15
    return-void
.end method

.method public static D(Z)V
    .locals 4

    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    iput-boolean v1, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->g:Z

    iput-boolean p0, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->h:Z

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iput-wide v1, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->i:J

    const/4 v1, 0x0

    iput v1, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->j:I

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Armed for WhatsApp auto-call (video="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string p0, ")"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v1, "JarvisAccessibility"

    invoke-static {v1, p0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p0, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->b:Landroid/os/Handler;

    new-instance v1, LA1/c;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LA1/c;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;I)V

    const-wide/16 v2, 0x2bc

    invoke-virtual {p0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    return-void
.end method

.method public static E(Z)V
    .locals 4

    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    iput-boolean v1, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->q:Z

    iput-boolean p0, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->r:Z

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iput-wide v1, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->s:J

    const/4 v1, 0x0

    iput v1, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->t:I

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Armed for WhatsApp delete message (forEveryone="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string p0, ")"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v1, "JarvisAccessibility"

    invoke-static {v1, p0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p0, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->b:Landroid/os/Handler;

    new-instance v1, LA1/c;

    const/4 v2, 0x6

    invoke-direct {v1, v0, v2}, LA1/c;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;I)V

    const-wide/16 v2, 0x384

    invoke-virtual {p0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    return-void
.end method

.method public static F(Ljava/lang/String;)V
    .locals 4

    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    iput-boolean v1, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->c:Z

    iput-object p0, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->d:Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->e:J

    const/4 v2, 0x0

    iput v2, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->f:I

    if-eqz p0, :cond_0

    invoke-static {p0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result p0

    if-eqz p0, :cond_1

    :cond_0
    move v2, v1

    :cond_1
    xor-int/lit8 p0, v2, 0x1

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Armed for WhatsApp auto-send (has text="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string p0, ")"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v1, "JarvisAccessibility"

    invoke-static {v1, p0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p0, v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->b:Landroid/os/Handler;

    new-instance v1, LA1/c;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, LA1/c;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;I)V

    const-wide/16 v2, 0x258

    invoke-virtual {p0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_2
    return-void
.end method

.method public static final a([B[[BI)Ljava/lang/String;
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, -0x1

    const/4 v3, 0x1

    sget-object v4, Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;->e:[B

    array-length v4, v0

    const/4 v5, 0x0

    move v6, v5

    :goto_0
    if-ge v6, v4, :cond_b

    add-int v7, v6, v4

    div-int/lit8 v7, v7, 0x2

    :goto_1
    const/16 v8, 0xa

    if-le v7, v2, :cond_0

    aget-byte v9, v0, v7

    if-eq v9, v8, :cond_0

    add-int/2addr v7, v2

    goto :goto_1

    :cond_0
    add-int/lit8 v9, v7, 0x1

    move v10, v3

    :goto_2
    add-int v11, v9, v10

    aget-byte v12, v0, v11

    if-eq v12, v8, :cond_1

    add-int/2addr v10, v3

    goto :goto_2

    :cond_1
    sub-int v8, v11, v9

    move/from16 v12, p2

    move v10, v5

    move v13, v10

    move v14, v13

    :goto_3
    if-eqz v10, :cond_2

    const/16 v10, 0x2e

    move v15, v5

    goto :goto_4

    :cond_2
    aget-object v15, v1, v12

    aget-byte v15, v15, v13

    sget-object v16, LD2/c;->a:[B

    and-int/lit16 v15, v15, 0xff

    move/from16 v17, v15

    move v15, v10

    move/from16 v10, v17

    :goto_4
    add-int v16, v9, v14

    aget-byte v2, v0, v16

    sget-object v16, LD2/c;->a:[B

    and-int/lit16 v2, v2, 0xff

    sub-int/2addr v10, v2

    if-nez v10, :cond_5

    add-int/2addr v14, v3

    add-int/2addr v13, v3

    if-eq v14, v8, :cond_5

    aget-object v2, v1, v12

    array-length v2, v2

    if-ne v2, v13, :cond_4

    array-length v2, v1

    sub-int/2addr v2, v3

    if-ne v12, v2, :cond_3

    goto :goto_5

    :cond_3
    add-int/2addr v12, v3

    move v10, v3

    const/4 v2, -0x1

    const/4 v13, -0x1

    goto :goto_3

    :cond_4
    move v10, v15

    const/4 v2, -0x1

    goto :goto_3

    :cond_5
    :goto_5
    if-gez v10, :cond_6

    :goto_6
    move v4, v7

    :goto_7
    const/4 v2, -0x1

    goto :goto_0

    :cond_6
    if-lez v10, :cond_7

    :goto_8
    add-int/lit8 v6, v11, 0x1

    goto :goto_7

    :cond_7
    sub-int v2, v8, v14

    aget-object v10, v1, v12

    array-length v10, v10

    sub-int/2addr v10, v13

    add-int/2addr v12, v3

    array-length v13, v1

    :goto_9
    if-ge v12, v13, :cond_8

    aget-object v14, v1, v12

    array-length v14, v14

    add-int/2addr v10, v14

    add-int/2addr v12, v3

    goto :goto_9

    :cond_8
    if-ge v10, v2, :cond_9

    goto :goto_6

    :cond_9
    if-le v10, v2, :cond_a

    goto :goto_8

    :cond_a
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    const-string v2, "UTF_8"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v2, Ljava/lang/String;

    invoke-direct {v2, v0, v9, v8, v1}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    goto :goto_a

    :cond_b
    const/4 v2, 0x0

    :goto_a
    return-object v2
.end method

.method public static b(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 4

    const-string v0, "protocols"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, LC2/u;

    sget-object v3, LC2/u;->c:LC2/u;

    if-eq v2, v3, :cond_0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    invoke-static {v0}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v1

    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LC2/u;

    iget-object v1, v1, LC2/u;->b:Ljava/lang/String;

    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    return-object p0
.end method

.method public static f(Landroid/view/accessibility/AccessibilityNodeInfo;I)Ljava/util/List;
    .locals 6

    const/4 v0, 0x3

    if-le p1, v0, :cond_0

    sget-object p0, LY1/r;->b:LY1/r;

    return-object p0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0}, Landroid/view/accessibility/AccessibilityNodeInfo;->getChildCount()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_7

    invoke-virtual {p0, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->getChild(I)Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v3

    if-nez v3, :cond_1

    goto :goto_2

    :cond_1
    invoke-virtual {v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->getText()Ljava/lang/CharSequence;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-static {v4}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_4

    :cond_2
    invoke-virtual {v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object v4

    if-eqz v4, :cond_3

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_3

    invoke-static {v4}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    goto :goto_1

    :cond_3
    const-string v4, ""

    :cond_4
    :goto_1
    invoke-static {v4}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_5

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    invoke-virtual {v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->getChildCount()I

    move-result v4

    if-lez v4, :cond_6

    add-int/lit8 v4, p1, 0x1

    invoke-static {v3, v4}, LU0/e;->f(Landroid/view/accessibility/AccessibilityNodeInfo;I)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    :cond_6
    :goto_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_7
    return-object v0
.end method

.method public static g(Ljava/util/List;)[B
    .locals 3

    const-string v0, "protocols"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, LQ2/h;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {p0}, LU0/e;->b(Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object p0

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    invoke-virtual {v0, v2}, LQ2/h;->z(I)V

    invoke-virtual {v0, v1}, LQ2/h;->D(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget-wide v1, v0, LQ2/h;->c:J

    invoke-virtual {v0, v1, v2}, LQ2/h;->l(J)[B

    move-result-object p0

    return-object p0
.end method

.method public static i(Landroid/content/Context;I)LU0/e;
    .locals 6

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    move v2, v0

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    const-string v3, "Cannot create a CalendarItemStyle with a styleResId of 0"

    invoke-static {v3, v2}, LO/e;->a(Ljava/lang/String;Z)V

    sget-object v2, Lz0/a;->o:[I

    invoke-virtual {p0, p1, v2}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object p1

    invoke-virtual {p1, v1, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v2

    const/4 v3, 0x2

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v3

    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v0

    const/4 v4, 0x3

    invoke-virtual {p1, v4, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v4

    new-instance v5, Landroid/graphics/Rect;

    invoke-direct {v5, v2, v3, v0, v4}, Landroid/graphics/Rect;-><init>(IIII)V

    const/4 v0, 0x4

    invoke-static {p0, p1, v0}, LK2/d;->B(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    const/16 v0, 0x9

    invoke-static {p0, p1, v0}, LK2/d;->B(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    const/4 v0, 0x7

    invoke-static {p0, p1, v0}, LK2/d;->B(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    const/16 v0, 0x8

    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    const/4 v0, 0x5

    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    const/4 v2, 0x6

    invoke-virtual {p1, v2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    new-instance v3, LU0/a;

    int-to-float v1, v1

    invoke-direct {v3, v1}, LU0/a;-><init>(F)V

    invoke-static {p0, v0, v2, v3}, LU0/j;->a(Landroid/content/Context;IILU0/a;)LL1/b;

    move-result-object p0

    invoke-virtual {p0}, LL1/b;->a()LU0/j;

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    new-instance p0, LU0/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget p1, v5, Landroid/graphics/Rect;->left:I

    invoke-static {p1}, LO/e;->c(I)V

    iget p1, v5, Landroid/graphics/Rect;->top:I

    invoke-static {p1}, LO/e;->c(I)V

    iget p1, v5, Landroid/graphics/Rect;->right:I

    invoke-static {p1}, LO/e;->c(I)V

    iget p1, v5, Landroid/graphics/Rect;->bottom:I

    invoke-static {p1}, LO/e;->c(I)V

    return-object p0
.end method

.method public static j(Ljava/lang/String;)LQ2/k;
    .locals 5

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    rem-int/lit8 v0, v0, 0x2

    if-nez v0, :cond_1

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    new-array v1, v0, [B

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_0

    mul-int/lit8 v3, v2, 0x2

    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v4

    invoke-static {v4}, LR2/b;->a(C)I

    move-result v4

    shl-int/lit8 v4, v4, 0x4

    add-int/lit8 v3, v3, 0x1

    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v3

    invoke-static {v3}, LR2/b;->a(C)I

    move-result v3

    add-int/2addr v3, v4

    int-to-byte v3, v3

    aput-byte v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    new-instance p0, LQ2/k;

    invoke-direct {p0, v1}, LQ2/k;-><init>([B)V

    return-object p0

    :cond_1
    const-string v0, "Unexpected hex string: "

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static k(Ljava/lang/String;)LQ2/k;
    .locals 3

    const-string v0, "<this>"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, LQ2/k;

    sget-object v1, Ls2/a;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v1

    const-string v2, "this as java.lang.String).getBytes(charset)"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {v0, v1}, LQ2/k;-><init>([B)V

    iput-object p0, v0, LQ2/k;->d:Ljava/lang/String;

    return-object v0
.end method

.method public static l(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)LX1/d;
    .locals 7

    const-string v0, "elements"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, ""

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_1

    :cond_0
    move-object p0, v0

    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LW1/f;

    iget-object v4, v3, LW1/f;->b:Ljava/lang/String;

    invoke-static {v4}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_2

    iget-object v4, v3, LW1/f;->f:Landroid/graphics/Rect;

    iget v5, v4, Landroid/graphics/Rect;->top:I

    const/16 v6, 0x3c

    if-gt v6, v5, :cond_2

    const/16 v6, 0x17d

    if-ge v5, v6, :cond_2

    invoke-virtual {v4}, Landroid/graphics/Rect;->height()I

    move-result v4

    const/16 v5, 0x14

    if-gt v5, v4, :cond_2

    const/16 v5, 0xdd

    if-ge v4, v5, :cond_2

    iget-object v3, v3, LW1/f;->b:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    const/4 v4, 0x3

    if-gt v4, v3, :cond_2

    const/16 v4, 0x3d

    if-ge v3, v4, :cond_2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_4

    const/4 p1, 0x0

    goto :goto_2

    :cond_4
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-nez v2, :cond_5

    :goto_1
    move-object p1, v1

    goto :goto_2

    :cond_5
    move-object v2, v1

    check-cast v2, LW1/f;

    iget-object v2, v2, LW1/f;->f:Landroid/graphics/Rect;

    iget v2, v2, Landroid/graphics/Rect;->top:I

    :cond_6
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LW1/f;

    iget-object v4, v4, LW1/f;->f:Landroid/graphics/Rect;

    iget v4, v4, Landroid/graphics/Rect;->top:I

    if-le v2, v4, :cond_7

    move-object v1, v3

    move v2, v4

    :cond_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_6

    goto :goto_1

    :goto_2
    check-cast p1, LW1/f;

    if-eqz p1, :cond_8

    iget-object v0, p1, LW1/f;->b:Ljava/lang/String;

    :cond_8
    new-instance p1, LX1/d;

    invoke-direct {p1, p0, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1
.end method

.method public static m(Ljava/util/List;Ljava/lang/String;ZLjava/lang/Integer;)LW1/f;
    .locals 34

    move-object/from16 v0, p1

    move-object/from16 v1, p3

    const-string v4, "elements"

    move-object/from16 v5, p0

    invoke-static {v4, v5}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "targetName"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v4, 0x3

    const/16 v6, 0xa

    const-string v7, "compile(...)"

    const/4 v8, 0x0

    const-string v9, "UiGroundingEngine"

    const-string v10, "toLowerCase(...)"

    const-string v11, "ROOT"

    if-eqz v1, :cond_11

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Integer;->intValue()I

    move-result v13

    if-lez v13, :cond_11

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :cond_0
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_1

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    move-object v15, v14

    check-cast v15, LW1/f;

    iget v15, v15, LW1/f;->a:I

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v15, v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v14, 0x0

    :goto_0
    check-cast v14, LW1/f;

    if-eqz v14, :cond_11

    invoke-static/range {p1 .. p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    sget-object v13, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v13, v11, v2, v13, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_10

    iget-object v13, v14, LW1/f;->b:Ljava/lang/String;

    iget-object v15, v14, LW1/f;->e:Ljava/lang/String;

    const-string v3, "/"

    invoke-static {v15, v3}, Ls2/j;->f1(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iget-object v15, v14, LW1/f;->c:Ljava/lang/String;

    filled-new-array {v13, v15, v3}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    new-instance v13, Ljava/util/ArrayList;

    invoke-static {v3}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v15

    invoke-direct {v13, v15}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/String;

    sget-object v12, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v11, v12}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v15, v12}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v12

    invoke-static {v10, v12}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v12}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v13, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :cond_3
    :goto_2
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_4

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object v15, v13

    check-cast v15, Ljava/lang/String;

    invoke-static {v15}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v15

    if-nez v15, :cond_3

    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_4
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v12

    if-eqz v12, :cond_5

    goto/16 :goto_7

    :cond_5
    const-string v12, "[^a-z0-9]+"

    invoke-static {v12}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v12

    invoke-static {v7, v12}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v8}, Ls2/j;->Y0(I)V

    invoke-virtual {v12, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v12

    invoke-virtual {v12}, Ljava/util/regex/Matcher;->find()Z

    move-result v13

    if-nez v13, :cond_6

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto :goto_3

    :cond_6
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13, v6}, Ljava/util/ArrayList;-><init>(I)V

    move v15, v8

    :cond_7
    invoke-static {v12, v2, v15, v13}, LC1/a;->h(Ljava/util/regex/Matcher;Ljava/lang/String;ILjava/util/ArrayList;)I

    move-result v15

    invoke-virtual {v12}, Ljava/util/regex/Matcher;->find()Z

    move-result v16

    if-nez v16, :cond_7

    invoke-static {v2, v15, v13}, LC1/a;->A(Ljava/lang/String;ILjava/util/ArrayList;)V

    move-object v12, v13

    :goto_3
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_4
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_9

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    move-object/from16 v16, v15

    check-cast v16, Ljava/lang/String;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/String;->length()I

    move-result v6

    if-lt v6, v4, :cond_8

    invoke-virtual {v13, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_8
    const/16 v6, 0xa

    goto :goto_4

    :cond_9
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_b
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_f

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v6, v2, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v12

    if-nez v12, :cond_10

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v12

    if-lt v12, v4, :cond_c

    invoke-static {v2, v6, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v12

    if-nez v12, :cond_10

    :cond_c
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v12

    if-eqz v12, :cond_d

    goto :goto_5

    :cond_d
    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :cond_e
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_b

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/String;

    invoke-static {v6, v15, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v15

    if-eqz v15, :cond_e

    goto :goto_7

    :cond_f
    :goto_6
    invoke-virtual {v14}, LW1/f;->f()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v6, "element_id="

    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " now points to \'"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' but target_name=\'"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\'. Screen changed since inspect_screen; matching by label instead of tapping the id."

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v9, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_8

    :cond_10
    :goto_7
    return-object v14

    :cond_11
    :goto_8
    invoke-static/range {p1 .. p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v1, v11, v0, v1, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_12

    const/4 v1, 0x0

    return-object v1

    :cond_12
    invoke-static/range {p0 .. p0}, LU0/e;->x(Ljava/util/List;)Z

    move-result v1

    if-eqz v1, :cond_13

    const-string v1, "google flow"

    invoke-static {v0, v1, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_13

    const-string v1, "new project"

    invoke-static {v0, v1, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-nez v1, :cond_13

    const-string v1, "open project"

    invoke-static {v0, v1, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-nez v1, :cond_13

    const/4 v1, 0x0

    return-object v1

    :cond_13
    const-string v1, "[^a-zA-Z0-9]"

    const-string v2, ""

    const-string v3, "replaceAll(...)"

    invoke-static {v1, v7, v0, v2, v3}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    sget-object v12, Ls2/i;->b:[Ls2/i;

    const/16 v12, 0x42

    const-string v13, "\\b(channel|group|folder|chat|app|page|tab|telegram|whatsapp|file)\\b"

    invoke-static {v13, v12}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v12

    invoke-static {v7, v12}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v12, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v12

    invoke-virtual {v12, v2}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-static {v3, v12}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v12}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v13

    invoke-static {v7, v13}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v14, "input"

    invoke-static {v14, v12}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v13, v12}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v12

    invoke-virtual {v12, v2}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-static {v3, v12}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v13, "send button"

    invoke-static {v0, v13, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v13

    const-string v15, ")"

    const-string v4, "\' (id="

    if-nez v13, :cond_14

    const-string v13, "generate button"

    invoke-static {v0, v13, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v13

    if-nez v13, :cond_14

    const-string v13, "submit button"

    invoke-static {v0, v13, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v13

    if-nez v13, :cond_14

    const-string v13, "enter button"

    invoke-static {v0, v13}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_14

    const-string v13, "create button"

    invoke-static {v0, v13}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_14

    const-string v13, "go button"

    invoke-static {v0, v13}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_14

    const-string v13, "send"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_14

    const-string v13, "generate"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_14

    const-string v13, "submit"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_14

    const-string v13, "enter"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_14

    const-string v13, "done"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_14

    const-string v13, "run"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_14

    const-string v13, "click send"

    invoke-static {v0, v13}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_14

    const-string v13, "press send"

    invoke-static {v0, v13}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_14

    const-string v13, "press enter"

    invoke-static {v0, v13}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_14

    const-string v13, "press generate"

    invoke-static {v0, v13}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    if-eqz v13, :cond_15

    :cond_14
    move-object/from16 v21, v0

    move-object/from16 v22, v1

    move-object/from16 v24, v4

    move-object/from16 p3, v6

    move-object/from16 p1, v12

    move-object/from16 v23, v15

    goto/16 :goto_f

    :cond_15
    const-string v13, "search"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    const-string v8, "describe"

    const-string v5, "prompt"

    if-nez v13, :cond_16

    const-string v13, "search bar"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_16

    const-string v13, "search box"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_16

    const-string v13, "search input"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_16

    const-string v13, "search field"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_16

    const-string v13, "type"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_16

    const-string v13, "url bar"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_16

    const-string v13, "address bar"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_16

    const-string v13, "input box"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_16

    const-string v13, "search query"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_16

    const-string v13, "text box"

    invoke-static {v0, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_16

    invoke-static {v0, v5}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_16

    const-string v13, "creation"

    invoke-static {v0, v13}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_16

    invoke-static {v0, v8}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_16

    invoke-static {v0, v14}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    if-eqz v13, :cond_14

    :cond_16
    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_9
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v19

    move-object/from16 p1, v12

    const-string v12, "omnibox"

    move-object/from16 p3, v6

    const-string v6, "url_bar"

    if-eqz v19, :cond_19

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v20, v13

    move-object/from16 v13, v19

    check-cast v13, LW1/f;

    move-object/from16 v21, v0

    invoke-virtual {v13}, LW1/f;->f()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v22, v1

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v1, v11, v0, v1, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "what do you want to create"

    invoke-static {v0, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_17

    const-string v1, "describe your"

    invoke-static {v0, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_17

    const-string v1, "type a prompt"

    invoke-static {v0, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_17

    const-string v1, "enter a prompt"

    invoke-static {v0, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_17

    const-string v1, "enter prompt"

    invoke-static {v0, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_17

    const-string v1, "ask gemini"

    invoke-static {v0, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_17

    const-string v1, "search or type"

    invoke-static {v0, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_18

    :cond_17
    iget-object v0, v13, LW1/f;->e:Ljava/lang/String;

    const/4 v1, 0x1

    invoke-static {v0, v6, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_18

    invoke-virtual {v13}, LW1/f;->h()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v12, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_18

    goto :goto_a

    :cond_18
    move-object/from16 v12, p1

    move-object/from16 v6, p3

    move-object/from16 v13, v20

    move-object/from16 v0, v21

    move-object/from16 v1, v22

    goto :goto_9

    :cond_19
    move-object/from16 v21, v0

    move-object/from16 v22, v1

    const/16 v19, 0x0

    :goto_a
    check-cast v19, LW1/f;

    if-eqz v19, :cond_1a

    invoke-virtual/range {v19 .. v19}, LW1/f;->f()Ljava/lang/String;

    move-result-object v0

    invoke-virtual/range {v19 .. v19}, LW1/f;->e()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Grounded web prompt placeholder input: \'"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-object v19

    :cond_1a
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_1d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object/from16 v19, v13

    check-cast v19, LW1/f;

    invoke-virtual/range {v19 .. v19}, LW1/f;->j()Z

    move-result v20

    if-nez v20, :cond_1b

    move-object/from16 v20, v1

    invoke-virtual/range {v19 .. v19}, LW1/f;->b()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v23, v15

    const-string v15, "EditText"

    move-object/from16 v24, v4

    const/4 v4, 0x1

    invoke-static {v1, v15, v4}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_1c

    goto :goto_c

    :cond_1b
    move-object/from16 v20, v1

    move-object/from16 v24, v4

    move-object/from16 v23, v15

    const/4 v4, 0x1

    :goto_c
    invoke-virtual/range {v19 .. v19}, LW1/f;->h()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v6, v4}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-nez v1, :cond_1c

    invoke-virtual/range {v19 .. v19}, LW1/f;->h()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v12, v4}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-nez v1, :cond_1c

    invoke-virtual {v0, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1c
    move-object/from16 v1, v20

    move-object/from16 v15, v23

    move-object/from16 v4, v24

    goto :goto_b

    :cond_1d
    move-object/from16 v24, v4

    move-object/from16 v23, v15

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_22

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1e
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_20

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LW1/f;

    invoke-virtual {v3}, LW1/f;->g()Ljava/lang/String;

    move-result-object v4

    const/4 v6, 0x1

    invoke-static {v4, v5, v6}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-nez v4, :cond_1f

    invoke-virtual {v3}, LW1/f;->c()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v5, v6}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-nez v4, :cond_1f

    invoke-virtual {v3}, LW1/f;->g()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v8, v6}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-nez v4, :cond_1f

    invoke-virtual {v3}, LW1/f;->c()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v8, v6}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-nez v4, :cond_1f

    invoke-virtual {v3}, LW1/f;->h()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v5, v6}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-nez v4, :cond_1f

    invoke-virtual {v3}, LW1/f;->h()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v14, v6}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-eqz v3, :cond_1e

    :cond_1f
    move-object v12, v2

    goto :goto_d

    :cond_20
    const/4 v12, 0x0

    :goto_d
    check-cast v12, LW1/f;

    if-nez v12, :cond_21

    invoke-static {v0}, LY1/i;->p0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    move-object v12, v0

    check-cast v12, LW1/f;

    :cond_21
    return-object v12

    :cond_22
    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_23
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_24

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v4, v1

    check-cast v4, LW1/f;

    invoke-virtual {v4}, LW1/f;->j()Z

    move-result v5

    if-eqz v5, :cond_23

    invoke-virtual {v4}, LW1/f;->h()Ljava/lang/String;

    move-result-object v5

    const/4 v8, 0x1

    invoke-static {v5, v6, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_23

    invoke-virtual {v4}, LW1/f;->h()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v12, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-nez v4, :cond_23

    goto :goto_e

    :cond_24
    const/4 v1, 0x0

    :goto_e
    check-cast v1, LW1/f;

    if-eqz v1, :cond_25

    return-object v1

    :cond_25
    :goto_f
    const-string v0, "____"

    if-eqz p2, :cond_3b

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_10
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2c

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, LW1/f;

    invoke-virtual {v6}, LW1/f;->g()Ljava/lang/String;

    move-result-object v8

    sget-object v12, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v12, v11, v8, v12, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6}, LW1/f;->c()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6, v12}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v10, v6}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v12, v22

    invoke-static {v12, v7, v8, v2, v3}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    move-object/from16 v14, v21

    invoke-static {v8, v14}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v15

    if-nez v15, :cond_2a

    invoke-static {v6, v14}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_2a

    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_26

    move-object/from16 v6, p3

    invoke-static {v13, v6}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_2b

    goto :goto_11

    :cond_26
    move-object/from16 v6, p3

    :goto_11
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v13

    const/4 v15, 0x3

    if-le v13, v15, :cond_27

    goto :goto_12

    :cond_27
    const/4 v8, 0x0

    :goto_12
    if-nez v8, :cond_28

    move-object v8, v0

    :cond_28
    invoke-static {v14, v8}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_29

    goto :goto_14

    :cond_29
    :goto_13
    move-object/from16 p3, v6

    move-object/from16 v22, v12

    move-object/from16 v21, v14

    goto :goto_10

    :cond_2a
    move-object/from16 v6, p3

    :cond_2b
    :goto_14
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_13

    :cond_2c
    move-object/from16 v6, p3

    move-object/from16 v14, v21

    move-object/from16 v12, v22

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_2d

    const/4 v4, 0x0

    goto :goto_15

    :cond_2d
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-nez v5, :cond_2e

    goto :goto_15

    :cond_2e
    move-object v5, v4

    check-cast v5, LW1/f;

    invoke-virtual {v5}, LW1/f;->f()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v8

    sub-int/2addr v5, v8

    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    move-result v5

    :cond_2f
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v13, v8

    check-cast v13, LW1/f;

    invoke-virtual {v13}, LW1/f;->f()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v13

    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v15

    sub-int/2addr v13, v15

    invoke-static {v13}, Ljava/lang/Math;->abs(I)I

    move-result v13

    if-le v5, v13, :cond_30

    move-object v4, v8

    move v5, v13

    :cond_30
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-nez v8, :cond_2f

    :goto_15
    check-cast v4, LW1/f;

    if-eqz v4, :cond_3a

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_16
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_33

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v13, v8

    check-cast v13, LW1/f;

    invoke-virtual {v13}, LW1/f;->l()Z

    move-result v15

    if-eqz v15, :cond_32

    invoke-virtual {v13}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v15

    invoke-virtual {v15}, Landroid/graphics/Rect;->centerY()I

    move-result v15

    invoke-virtual {v4}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v19

    invoke-virtual/range {v19 .. v19}, Landroid/graphics/Rect;->centerY()I

    move-result v19

    sub-int v15, v15, v19

    invoke-static {v15}, Ljava/lang/Math;->abs(I)I

    move-result v15

    move-object/from16 p3, v0

    const/16 v0, 0x96

    if-ge v15, v0, :cond_31

    invoke-virtual {v13}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Rect;->centerX()I

    move-result v0

    invoke-virtual {v4}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v13

    invoke-virtual {v13}, Landroid/graphics/Rect;->centerX()I

    move-result v13

    if-lt v0, v13, :cond_31

    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_31
    :goto_17
    move-object/from16 v0, p3

    goto :goto_16

    :cond_32
    move-object/from16 p3, v0

    goto :goto_17

    :cond_33
    move-object/from16 p3, v0

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_34

    const/4 v1, 0x0

    goto :goto_18

    :cond_34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-nez v5, :cond_35

    goto :goto_18

    :cond_35
    move-object v5, v1

    check-cast v5, LW1/f;

    invoke-virtual {v5}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v5

    invoke-virtual {v5}, Landroid/graphics/Rect;->centerY()I

    move-result v5

    invoke-virtual {v4}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v8

    invoke-virtual {v8}, Landroid/graphics/Rect;->centerY()I

    move-result v8

    sub-int/2addr v5, v8

    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    move-result v5

    :cond_36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v13, v8

    check-cast v13, LW1/f;

    invoke-virtual {v13}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v13

    invoke-virtual {v13}, Landroid/graphics/Rect;->centerY()I

    move-result v13

    invoke-virtual {v4}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v15

    invoke-virtual {v15}, Landroid/graphics/Rect;->centerY()I

    move-result v15

    sub-int/2addr v13, v15

    invoke-static {v13}, Ljava/lang/Math;->abs(I)I

    move-result v13

    if-le v5, v13, :cond_37

    move-object v1, v8

    move v5, v13

    :cond_37
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-nez v8, :cond_36

    :goto_18
    check-cast v1, LW1/f;

    if-eqz v1, :cond_38

    invoke-virtual {v1}, LW1/f;->e()I

    move-result v0

    invoke-virtual {v4}, LW1/f;->g()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Grounded toggle intent: matched adjacent switch "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " for label \'"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\'"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-object v1

    :cond_38
    invoke-virtual {v4}, LW1/f;->i()Z

    move-result v0

    if-nez v0, :cond_39

    iget-boolean v0, v4, LW1/f;->h:Z

    if-eqz v0, :cond_3c

    :cond_39
    return-object v4

    :cond_3a
    move-object/from16 p3, v0

    goto :goto_19

    :cond_3b
    move-object/from16 v6, p3

    move-object/from16 p3, v0

    move-object/from16 v14, v21

    move-object/from16 v12, v22

    :cond_3c
    :goto_19
    invoke-static/range {p0 .. p0}, LU0/e;->y(Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_40

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_3d
    :goto_1a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_41

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, LW1/f;

    invoke-virtual {v5}, LW1/f;->j()Z

    move-result v8

    if-nez v8, :cond_3d

    invoke-virtual {v5}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v8

    iget v8, v8, Landroid/graphics/Rect;->top:I

    const/16 v13, 0xc8

    if-le v8, v13, :cond_3d

    invoke-virtual {v5}, LW1/f;->i()Z

    move-result v8

    if-nez v8, :cond_3e

    invoke-virtual {v5}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v8

    iget v8, v8, Landroid/graphics/Rect;->top:I

    const/16 v13, 0xfa

    if-le v8, v13, :cond_3d

    :cond_3e
    invoke-virtual {v5}, LW1/f;->g()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_3f

    invoke-virtual {v5}, LW1/f;->c()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_3d

    :cond_3f
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1a

    :cond_40
    sget-object v0, LY1/r;->b:LY1/r;

    :cond_41
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    const-string v4, "\\s+"

    if-nez v1, :cond_6b

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_46

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v8, v5

    check-cast v8, LW1/f;

    invoke-virtual {v8}, LW1/f;->g()Ljava/lang/String;

    move-result-object v13

    sget-object v15, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v15, v11, v13, v15, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v8}, LW1/f;->c()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8, v15}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v10, v8}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v12, v7, v13, v2, v3}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    move-object/from16 p2, v1

    invoke-static {v12, v7, v8, v2, v3}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v13, v14}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_42

    invoke-static {v8, v14}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_42

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_43

    invoke-static {v15, v6}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_42

    invoke-static {v1, v6}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_42

    goto :goto_1c

    :cond_42
    move-object/from16 v8, p1

    goto :goto_1d

    :cond_43
    :goto_1c
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_44

    move-object/from16 v8, p1

    invoke-static {v15, v8}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_47

    invoke-static {v1, v8}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_45

    goto :goto_1d

    :cond_44
    move-object/from16 v8, p1

    :cond_45
    move-object/from16 v1, p2

    move-object/from16 p1, v8

    goto :goto_1b

    :cond_46
    move-object/from16 v8, p1

    const/4 v5, 0x0

    :cond_47
    :goto_1d
    check-cast v5, LW1/f;

    if-eqz v5, :cond_48

    invoke-virtual {v5}, LW1/f;->f()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5}, LW1/f;->e()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Grounded search result link exact match: \'"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v13, v24

    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v1, v23

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-object v5

    :cond_48
    move-object/from16 v1, v23

    move-object/from16 v13, v24

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_1e
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v19

    if-eqz v19, :cond_50

    move-object/from16 p1, v0

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v19, v0

    check-cast v19, LW1/f;

    move-object/from16 p2, v15

    invoke-virtual/range {v19 .. v19}, LW1/f;->g()Ljava/lang/String;

    move-result-object v15

    move-object/from16 v21, v14

    sget-object v14, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v14, v11, v15, v14, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    move-object/from16 v20, v11

    invoke-virtual/range {v19 .. v19}, LW1/f;->c()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v11, v14}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v11

    invoke-static {v10, v11}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v12, v7, v15, v2, v3}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-static {v12}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v15

    invoke-static {v7, v15}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v15, v11}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v11

    invoke-virtual {v11, v2}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-static {v3, v11}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v11

    const/4 v15, 0x3

    if-lt v11, v15, :cond_4b

    invoke-static {v14, v6}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v11

    if-nez v11, :cond_4e

    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v11

    if-lt v11, v15, :cond_49

    move-object v11, v14

    goto :goto_1f

    :cond_49
    const/4 v11, 0x0

    :goto_1f
    if-nez v11, :cond_4a

    move-object/from16 v11, p3

    :cond_4a
    invoke-static {v6, v11}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v11

    if-nez v11, :cond_4e

    :cond_4b
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v11

    const/4 v15, 0x3

    if-lt v11, v15, :cond_4f

    invoke-static {v14, v8}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v11

    if-nez v11, :cond_4e

    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v11

    if-lt v11, v15, :cond_4c

    goto :goto_20

    :cond_4c
    const/4 v14, 0x0

    :goto_20
    if-nez v14, :cond_4d

    move-object/from16 v14, p3

    :cond_4d
    invoke-static {v8, v14}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_4f

    :cond_4e
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_4f
    move-object/from16 v0, p1

    move-object/from16 v15, p2

    move-object/from16 v11, v20

    move-object/from16 v14, v21

    goto/16 :goto_1e

    :cond_50
    move-object/from16 p1, v0

    move-object/from16 v20, v11

    move-object/from16 v21, v14

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-nez v5, :cond_51

    const/4 v5, 0x0

    goto :goto_21

    :cond_51
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-nez v11, :cond_52

    goto :goto_21

    :cond_52
    move-object v11, v5

    check-cast v11, LW1/f;

    invoke-virtual {v11}, LW1/f;->f()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v11

    :cond_53
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    move-object v15, v14

    check-cast v15, LW1/f;

    invoke-virtual {v15}, LW1/f;->f()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v15}, Ljava/lang/String;->length()I

    move-result v15

    if-le v11, v15, :cond_54

    move-object v5, v14

    move v11, v15

    :cond_54
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-nez v14, :cond_53

    :goto_21
    check-cast v5, LW1/f;

    if-eqz v5, :cond_55

    invoke-virtual {v5}, LW1/f;->f()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5}, LW1/f;->e()I

    move-result v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Grounded search result link substring match: \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-object v5

    :cond_55
    invoke-static {v4}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    invoke-static {v7, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v5, 0x0

    invoke-static {v5}, Ls2/j;->Y0(I)V

    move-object/from16 v14, v21

    invoke-virtual {v0, v14}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v15

    invoke-virtual {v15}, Ljava/util/regex/Matcher;->find()Z

    move-result v0

    if-nez v0, :cond_56

    invoke-virtual {v14}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    goto :goto_22

    :cond_56
    new-instance v0, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-direct {v0, v5}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v5, 0x0

    :cond_57
    invoke-static {v15, v14, v5, v0}, LC1/a;->h(Ljava/util/regex/Matcher;Ljava/lang/String;ILjava/util/ArrayList;)I

    move-result v5

    invoke-virtual {v15}, Ljava/util/regex/Matcher;->find()Z

    move-result v11

    if-nez v11, :cond_57

    invoke-static {v14, v5, v0}, LC1/a;->A(Ljava/lang/String;ILjava/util/ArrayList;)V

    :goto_22
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_23
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_59

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    move-object v15, v11

    check-cast v15, Ljava/lang/String;

    invoke-virtual {v15}, Ljava/lang/String;->length()I

    move-result v15

    move-object/from16 p2, v0

    const/4 v0, 0x2

    if-le v15, v0, :cond_58

    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_58
    move-object/from16 v0, p2

    goto :goto_23

    :cond_59
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_6a

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_24
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_5d

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    move-object/from16 v19, v15

    check-cast v19, LW1/f;

    move-object/from16 p1, v11

    invoke-virtual/range {v19 .. v19}, LW1/f;->f()Ljava/lang/String;

    move-result-object v11

    move-object/from16 p2, v4

    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    move-object/from16 v19, v8

    move-object/from16 v8, v20

    invoke-static {v4, v8, v11, v4, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v11

    if-eqz v11, :cond_5a

    goto :goto_26

    :cond_5a
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_25
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v20

    if-eqz v20, :cond_5b

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v20

    move-object/from16 v21, v11

    move-object/from16 v11, v20

    check-cast v11, Ljava/lang/String;

    invoke-static {v4, v11}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_5c

    invoke-virtual {v0, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5b
    :goto_26
    move-object/from16 v11, p1

    move-object/from16 v4, p2

    move-object/from16 v20, v8

    move-object/from16 v8, v19

    goto :goto_24

    :cond_5c
    move-object/from16 v11, v21

    goto :goto_25

    :cond_5d
    move-object/from16 p2, v4

    move-object/from16 v19, v8

    move-object/from16 v8, v20

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_5e

    const/4 v4, 0x0

    goto/16 :goto_2d

    :cond_5e
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-nez v11, :cond_5f

    goto/16 :goto_2d

    :cond_5f
    move-object v11, v4

    check-cast v11, LW1/f;

    invoke-virtual {v11}, LW1/f;->f()Ljava/lang/String;

    move-result-object v11

    sget-object v15, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v15, v8, v11, v15, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v15

    if-eqz v15, :cond_60

    move-object/from16 p1, v4

    const/16 v20, 0x0

    goto :goto_28

    :cond_60
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v15

    const/16 v20, 0x0

    :goto_27
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v21

    if-eqz v21, :cond_63

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v21

    move-object/from16 p1, v4

    move-object/from16 v4, v21

    check-cast v4, Ljava/lang/String;

    invoke-static {v11, v4}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_61

    const/4 v4, 0x1

    add-int/lit8 v20, v20, 0x1

    if-ltz v20, :cond_62

    :cond_61
    move-object/from16 v4, p1

    goto :goto_27

    :cond_62
    invoke-static {}, LY1/j;->i0()V

    const/4 v0, 0x0

    throw v0

    :cond_63
    move-object/from16 p1, v4

    :goto_28
    move-object/from16 v4, p1

    move/from16 v11, v20

    :goto_29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    move-object/from16 v20, v15

    check-cast v20, LW1/f;

    move-object/from16 p1, v4

    invoke-virtual/range {v20 .. v20}, LW1/f;->f()Ljava/lang/String;

    move-result-object v4

    move-object/from16 v20, v15

    sget-object v15, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v15, v8, v4, v15, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v15

    if-eqz v15, :cond_64

    move-object/from16 v23, v5

    const/4 v4, 0x0

    goto :goto_2b

    :cond_64
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v15

    const/16 v21, 0x0

    :goto_2a
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v22

    if-eqz v22, :cond_67

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v22

    move-object/from16 v23, v5

    move-object/from16 v5, v22

    check-cast v5, Ljava/lang/String;

    invoke-static {v4, v5}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_65

    const/4 v5, 0x1

    add-int/lit8 v21, v21, 0x1

    if-ltz v21, :cond_66

    :cond_65
    move-object/from16 v5, v23

    goto :goto_2a

    :cond_66
    invoke-static {}, LY1/j;->i0()V

    const/4 v0, 0x0

    throw v0

    :cond_67
    move-object/from16 v23, v5

    move/from16 v4, v21

    :goto_2b
    if-ge v11, v4, :cond_68

    move v11, v4

    move-object/from16 v4, v20

    goto :goto_2c

    :cond_68
    move-object/from16 v4, p1

    :goto_2c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-nez v5, :cond_69

    :goto_2d
    check-cast v4, LW1/f;

    if-eqz v4, :cond_6c

    invoke-virtual {v4}, LW1/f;->f()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4}, LW1/f;->e()I

    move-result v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "Grounded search result link token overlap: \'"

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-object v4

    :cond_69
    move-object/from16 v5, v23

    goto/16 :goto_29

    :cond_6a
    move-object/from16 p2, v4

    move-object/from16 v19, v8

    move-object/from16 v8, v20

    goto :goto_2e

    :cond_6b
    move-object/from16 v19, p1

    move-object/from16 p2, v4

    move-object v8, v11

    :cond_6c
    :goto_2e
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_6d
    :goto_2f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6f

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, LW1/f;

    invoke-virtual {v5}, LW1/f;->j()Z

    move-result v9

    if-nez v9, :cond_6d

    invoke-virtual {v5}, LW1/f;->i()Z

    move-result v9

    if-nez v9, :cond_6e

    iget-boolean v5, v5, LW1/f;->h:Z

    if-eqz v5, :cond_6d

    :cond_6e
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2f

    :cond_6f
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_70
    :goto_30
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_71

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v9, v5

    check-cast v9, LW1/f;

    invoke-virtual {v9}, LW1/f;->j()Z

    move-result v9

    if-nez v9, :cond_70

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_30

    :cond_71
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_72
    :goto_31
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_73

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v11, v9

    check-cast v11, LW1/f;

    invoke-virtual {v11}, LW1/f;->j()Z

    move-result v11

    if-eqz v11, :cond_72

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_31

    :cond_73
    const/4 v9, 0x3

    new-array v5, v9, [Ljava/util/List;

    const/4 v9, 0x0

    aput-object v0, v5, v9

    const/4 v0, 0x1

    aput-object v1, v5, v0

    const/4 v0, 0x2

    aput-object v4, v5, v0

    invoke-static {v5}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_32
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_7b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_33
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_78

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v9, v5

    check-cast v9, LW1/f;

    invoke-virtual {v9}, LW1/f;->g()Ljava/lang/String;

    move-result-object v11

    sget-object v13, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v13, v8, v11, v13, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v9}, LW1/f;->c()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9, v13}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v10, v9}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v12, v7, v11, v2, v3}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-static {v12, v7, v9, v2, v3}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    invoke-static {v11, v14}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_74

    invoke-static {v9, v14}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_74

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_75

    invoke-static {v13, v6}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_74

    invoke-static {v15, v6}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_74

    goto :goto_34

    :cond_74
    move-object/from16 v9, v19

    goto :goto_35

    :cond_75
    :goto_34
    invoke-virtual/range {v19 .. v19}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_76

    move-object/from16 v9, v19

    invoke-static {v13, v9}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_79

    invoke-static {v15, v9}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_77

    goto :goto_35

    :cond_76
    move-object/from16 v9, v19

    :cond_77
    move-object/from16 v19, v9

    goto :goto_33

    :cond_78
    move-object/from16 v9, v19

    const/4 v5, 0x0

    :cond_79
    :goto_35
    check-cast v5, LW1/f;

    if-eqz v5, :cond_7a

    return-object v5

    :cond_7a
    move-object/from16 v19, v9

    goto/16 :goto_32

    :cond_7b
    move-object/from16 v9, v19

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_36
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_89

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_37
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_84

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    move-object v13, v11

    check-cast v13, LW1/f;

    invoke-virtual {v13}, LW1/f;->g()Ljava/lang/String;

    move-result-object v15

    move-object/from16 p1, v1

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v1, v8, v15, v1, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v13}, LW1/f;->c()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v10, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v12, v7, v15, v2, v3}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-static {v12}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v15

    invoke-static {v7, v15}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v15, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v15, 0x3

    if-lt v1, v15, :cond_7f

    invoke-static {v13, v6}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_82

    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v1

    if-lt v1, v15, :cond_7c

    move-object v1, v13

    goto :goto_38

    :cond_7c
    const/4 v1, 0x0

    :goto_38
    if-nez v1, :cond_7d

    move-object/from16 v1, p3

    :cond_7d
    invoke-static {v6, v1}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_7e

    goto :goto_39

    :cond_7e
    const/4 v15, 0x3

    goto :goto_3b

    :cond_7f
    :goto_39
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v15, 0x3

    if-lt v1, v15, :cond_83

    invoke-static {v13, v9}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_82

    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v1

    if-lt v1, v15, :cond_80

    goto :goto_3a

    :cond_80
    const/4 v13, 0x0

    :goto_3a
    if-nez v13, :cond_81

    move-object/from16 v13, p3

    :cond_81
    invoke-static {v9, v13}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_83

    :cond_82
    :goto_3b
    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_83
    move-object/from16 v1, p1

    goto/16 :goto_37

    :cond_84
    move-object/from16 p1, v1

    const/4 v15, 0x3

    new-instance v1, LF0/d;

    const/4 v4, 0x1

    invoke-direct {v1, v4, v6}, LF0/d;-><init>(ILjava/lang/Object;)V

    new-instance v4, LF0/d;

    const/4 v11, 0x2

    invoke-direct {v4, v11, v1}, LF0/d;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-nez v5, :cond_85

    const/4 v5, 0x0

    goto :goto_3d

    :cond_85
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    :cond_86
    :goto_3c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_87

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    invoke-virtual {v4, v5, v11}, LF0/d;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v13

    if-lez v13, :cond_86

    move-object v5, v11

    goto :goto_3c

    :cond_87
    :goto_3d
    check-cast v5, LW1/f;

    if-eqz v5, :cond_88

    return-object v5

    :cond_88
    move-object/from16 v1, p1

    goto/16 :goto_36

    :cond_89
    invoke-static/range {p2 .. p2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v7, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v5, 0x0

    invoke-static {v5}, Ls2/j;->Y0(I)V

    invoke-virtual {v1, v14}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/regex/Matcher;->find()Z

    move-result v2

    if-nez v2, :cond_8a

    invoke-virtual {v14}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    goto :goto_3e

    :cond_8a
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    move v3, v5

    :cond_8b
    invoke-static {v1, v14, v3, v2}, LC1/a;->h(Ljava/util/regex/Matcher;Ljava/lang/String;ILjava/util/ArrayList;)I

    move-result v3

    invoke-virtual {v1}, Ljava/util/regex/Matcher;->find()Z

    move-result v4

    if-nez v4, :cond_8b

    invoke-static {v14, v3, v2}, LC1/a;->A(Ljava/lang/String;ILjava/util/ArrayList;)V

    move-object v1, v2

    :goto_3e
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_8c
    :goto_3f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    const/4 v6, 0x2

    if-le v4, v6, :cond_8c

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3f

    :cond_8d
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_9e

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_8e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_9e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_8f
    :goto_40
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_92

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, LW1/f;

    invoke-virtual {v6}, LW1/f;->f()Ljava/lang/String;

    move-result-object v6

    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v7, v8, v6, v7, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_90

    goto :goto_40

    :cond_90
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_91
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_8f

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    invoke-static {v6, v11}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_91

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_40

    :cond_92
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_93

    const/4 v1, 0x0

    :goto_41
    const/4 v13, 0x1

    goto/16 :goto_46

    :cond_93
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_94

    move-object v1, v3

    goto :goto_41

    :cond_94
    move-object v4, v3

    check-cast v4, LW1/f;

    invoke-virtual {v4}, LW1/f;->f()Ljava/lang/String;

    move-result-object v4

    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v6, v8, v4, v6, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_95

    move v7, v5

    goto :goto_43

    :cond_95
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    move v7, v5

    :cond_96
    :goto_42
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_98

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    invoke-static {v4, v11}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_96

    const/4 v11, 0x1

    add-int/2addr v7, v11

    if-ltz v7, :cond_97

    goto :goto_42

    :cond_97
    invoke-static {}, LY1/j;->i0()V

    const/4 v0, 0x0

    throw v0

    :cond_98
    :goto_43
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, LW1/f;

    invoke-virtual {v6}, LW1/f;->f()Ljava/lang/String;

    move-result-object v6

    sget-object v11, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v11, v8, v6, v11, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v11

    if-eqz v11, :cond_9a

    move v12, v5

    :cond_99
    const/4 v13, 0x1

    goto :goto_45

    :cond_9a
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v11

    move v12, v5

    :cond_9b
    :goto_44
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_99

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    invoke-static {v6, v13}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v13

    if-eqz v13, :cond_9b

    const/4 v13, 0x1

    add-int/2addr v12, v13

    if-ltz v12, :cond_9c

    goto :goto_44

    :cond_9c
    invoke-static {}, LY1/j;->i0()V

    const/4 v0, 0x0

    throw v0

    :goto_45
    if-ge v7, v12, :cond_9d

    move-object v3, v4

    move v7, v12

    :cond_9d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_98

    move-object v1, v3

    :goto_46
    check-cast v1, LW1/f;

    if-eqz v1, :cond_8e

    return-object v1

    :cond_9e
    const-string v30, "bottom-center"

    const-string v31, "bottom center"

    const-string v16, "top-left"

    const-string v17, "top left"

    const-string v18, "top-center"

    const-string v19, "top center"

    const-string v20, "top-right"

    const-string v21, "top right"

    const-string v22, "mid-left"

    const-string v23, "mid left"

    const-string v24, "mid-center"

    const-string v25, "mid center"

    const-string v26, "mid-right"

    const-string v27, "mid right"

    const-string v28, "bottom-left"

    const-string v29, "bottom left"

    const-string v32, "bottom-right"

    const-string v33, "bottom right"

    filled-new-array/range {v16 .. v33}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    const-string v1, " "

    invoke-static {v14, v1, v9}, Lt/a;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v3, v8, v2, v3, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_9f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_a4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v2, v3}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_9f

    const-string v4, "-"

    invoke-static {v3, v1, v4}, Ls2/r;->C0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_a0
    :goto_47
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_a1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, LW1/f;

    invoke-virtual {v7}, LW1/f;->k()Z

    move-result v7

    if-eqz v7, :cond_a0

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_47

    :cond_a1
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_a2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_a3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, LW1/f;

    invoke-virtual {v6}, LW1/f;->a()Landroid/graphics/Rect;

    move-result-object v6

    const/16 v7, 0x438

    const/16 v9, 0x960

    invoke-static {v6, v7, v9}, LU0/e;->u(Landroid/graphics/Rect;II)Ljava/lang/String;

    move-result-object v6

    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v7, v8, v6, v7, v10}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_a2

    goto :goto_48

    :cond_a3
    const/4 v5, 0x0

    :goto_48
    check-cast v5, LW1/f;

    if-eqz v5, :cond_9f

    return-object v5

    :cond_a4
    const-string v0, "image"

    invoke-static {v14, v0}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a6

    const-string v0, "photo"

    invoke-static {v14, v0}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a6

    const-string v0, "thumbnail"

    invoke-static {v14, v0}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a6

    const-string v0, "picture"

    invoke-static {v14, v0}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a6

    const-string v0, "first photo"

    invoke-static {v14, v0}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_a6

    const-string v0, "first image"

    invoke-static {v14, v0}, Ls2/j;->I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_a5

    goto :goto_49

    :cond_a5
    const/4 v4, 0x0

    goto :goto_4b

    :cond_a6
    :goto_49
    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_a7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_a8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, LW1/f;

    invoke-virtual {v2}, LW1/f;->k()Z

    move-result v2

    if-eqz v2, :cond_a7

    goto :goto_4a

    :cond_a8
    const/4 v1, 0x0

    :goto_4a
    check-cast v1, LW1/f;

    if-eqz v1, :cond_a5

    return-object v1

    :goto_4b
    return-object v4
.end method

.method public static synthetic n(LU0/e;Ljava/util/List;Ljava/lang/String;)LW1/f;
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p0, 0x0

    const/4 v0, 0x0

    invoke-static {p1, p2, p0, v0}, LU0/e;->m(Ljava/util/List;Ljava/lang/String;ZLjava/lang/Integer;)LW1/f;

    move-result-object p0

    return-object p0
.end method

.method public static o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;
    .locals 13

    const-string v0, "elements"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0, p1}, LU0/e;->l(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)LX1/d;

    move-result-object v1

    iget-object v2, v1, LX1/d;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v1, v1, LX1/d;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_0

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "App: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " | "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    const-string v4, "\n"

    if-nez v3, :cond_1

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "Screen Title: \""

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\"\n"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_1
    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_2

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_2
    :goto_0
    const-string v1, "Visible Elements:\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_3
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-eqz v5, :cond_8

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v8, v5

    check-cast v8, LW1/f;

    iget-object v9, v8, LW1/f;->b:Ljava/lang/String;

    invoke-static {v9}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v9

    if-eqz v9, :cond_4

    iget-object v9, v8, LW1/f;->c:Ljava/lang/String;

    invoke-static {v9}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v9

    if-eqz v9, :cond_4

    iget-boolean v9, v8, LW1/f;->j:Z

    if-nez v9, :cond_4

    iget-boolean v9, v8, LW1/f;->h:Z

    if-nez v9, :cond_4

    iget-boolean v9, v8, LW1/f;->g:Z

    if-eqz v9, :cond_7

    invoke-virtual {v8}, LW1/f;->k()Z

    move-result v9

    if-eqz v9, :cond_7

    :cond_4
    invoke-virtual {v8}, LW1/f;->d()Z

    move-result v9

    if-eqz v9, :cond_5

    :goto_2
    move v8, v6

    goto :goto_3

    :cond_5
    invoke-virtual {v8}, LW1/f;->k()Z

    move-result v9

    if-eqz v9, :cond_6

    goto :goto_2

    :cond_6
    iget-object v8, v8, LW1/f;->d:Ljava/lang/String;

    const-string v9, "."

    invoke-static {v8, v9}, Ls2/j;->f1(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    sget-object v9, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v10, "ROOT"

    const-string v11, "toLowerCase(...)"

    invoke-static {v9, v10, v8, v9, v11}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    sget-object v9, LW1/f;->l:Ljava/util/Set;

    invoke-interface {v9, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v8

    :goto_3
    if-nez v8, :cond_7

    move v6, v7

    :cond_7
    if-eqz v6, :cond_3

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_8
    new-instance v3, Landroid/graphics/Rect;

    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    if-eqz p0, :cond_9

    invoke-virtual {p0, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->getBoundsInScreen(Landroid/graphics/Rect;)V

    :cond_9
    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    move-result p0

    const/4 v5, 0x0

    if-lez p0, :cond_a

    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    move-result p0

    goto :goto_6

    :cond_a
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-nez v8, :cond_b

    move-object v8, v5

    goto :goto_5

    :cond_b
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LW1/f;

    iget-object v8, v8, LW1/f;->f:Landroid/graphics/Rect;

    iget v8, v8, Landroid/graphics/Rect;->right:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    :cond_c
    :goto_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_d

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LW1/f;

    iget-object v9, v9, LW1/f;->f:Landroid/graphics/Rect;

    iget v9, v9, Landroid/graphics/Rect;->right:I

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    move-result v10

    if-gez v10, :cond_c

    move-object v8, v9

    goto :goto_4

    :cond_d
    :goto_5
    if-eqz v8, :cond_e

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result p0

    goto :goto_6

    :cond_e
    const/16 p0, 0x438

    :goto_6
    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    move-result v8

    if-lez v8, :cond_f

    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    move-result v3

    goto :goto_9

    :cond_f
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-nez v8, :cond_10

    goto :goto_8

    :cond_10
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LW1/f;

    iget-object v5, v5, LW1/f;->f:Landroid/graphics/Rect;

    iget v5, v5, Landroid/graphics/Rect;->bottom:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    :cond_11
    :goto_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_12

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LW1/f;

    iget-object v8, v8, LW1/f;->f:Landroid/graphics/Rect;

    iget v8, v8, Landroid/graphics/Rect;->bottom:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    move-result v9

    if-gez v9, :cond_11

    move-object v5, v8

    goto :goto_7

    :cond_12
    :goto_8
    if-eqz v5, :cond_13

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v3

    goto :goto_9

    :cond_13
    const/16 v3, 0x960

    :goto_9
    const-string v5, "chrome"

    invoke-static {v2, v5, v7}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_14

    const-string v5, "browser"

    invoke-static {v2, v5, v7}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_15

    :cond_14
    invoke-static {p1}, LU0/e;->y(Ljava/util/List;)Z

    move-result p1

    if-eqz p1, :cond_15

    move v6, v7

    :cond_15
    if-eqz v6, :cond_16

    const-string p1, "\u26a0\ufe0f [CURRENT VIEW: WEB SEARCH RESULTS]\nRULE: Do NOT type your generation/creative prompt into the Google search bar! Look at the clickable website result links below and click the matching result to enter the website.\n"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_16
    const/16 p1, 0x4b

    invoke-static {v1, p1}, LY1/i;->A0(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_a
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1f

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/f;

    invoke-virtual {v1}, LW1/f;->k()Z

    move-result v2

    if-eqz v2, :cond_18

    invoke-virtual {v1}, LW1/f;->f()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_17

    invoke-virtual {v1}, LW1/f;->f()Ljava/lang/String;

    move-result-object v2

    const-string v5, "ImageView"

    invoke-static {v2, v5, v7}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_18

    :cond_17
    const-string v2, "Image Thumbnail"

    goto :goto_b

    :cond_18
    invoke-virtual {v1}, LW1/f;->f()Ljava/lang/String;

    move-result-object v2

    :goto_b
    const-string v5, "[#"

    iget v8, v1, LW1/f;->a:I

    iget-boolean v9, v1, LW1/f;->j:Z

    if-eqz v6, :cond_19

    if-eqz v9, :cond_19

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "] Search / URL Bar (InputField - DO NOT TYPE CREATIVE PROMPTS HERE)\n"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_a

    :cond_19
    iget-object v10, v1, LW1/f;->f:Landroid/graphics/Rect;

    if-eqz v6, :cond_1a

    iget-boolean v11, v1, LW1/f;->g:Z

    if-eqz v11, :cond_1a

    if-nez v9, :cond_1a

    iget v11, v10, Landroid/graphics/Rect;->top:I

    const/16 v12, 0xfa

    if-le v11, v12, :cond_1a

    iget-object v11, v1, LW1/f;->b:Ljava/lang/String;

    invoke-static {v11}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v11

    if-nez v11, :cond_1a

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, "] Search Result Link: \""

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\" (Clickable - Tap to open site)\n"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/16 :goto_a

    :cond_1a
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, "] "

    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, LW1/f;->l()Z

    move-result v2

    if-eqz v2, :cond_1c

    iget-boolean v1, v1, LW1/f;->i:Z

    if-eqz v1, :cond_1b

    const-string v1, "ON"

    goto :goto_c

    :cond_1b
    const-string v1, "OFF"

    :goto_c
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v5, " (Switch: "

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_d

    :cond_1c
    if-eqz v9, :cond_1d

    const-string v1, " (InputField)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_d

    :cond_1d
    invoke-virtual {v1}, LW1/f;->k()Z

    move-result v1

    if-eqz v1, :cond_1e

    invoke-static {v10, p0, v3}, LU0/e;->u(Landroid/graphics/Rect;II)Ljava/lang/String;

    move-result-object v1

    iget v2, v10, Landroid/graphics/Rect;->left:I

    iget v5, v10, Landroid/graphics/Rect;->top:I

    iget v8, v10, Landroid/graphics/Rect;->right:I

    iget v9, v10, Landroid/graphics/Rect;->bottom:I

    new-instance v10, Ljava/lang/StringBuilder;

    const-string v11, " (Position: "

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", bounds=["

    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ","

    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "])"

    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1e
    :goto_d
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/16 :goto_a

    :cond_1f
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "toString(...)"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static r()Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;
    .locals 1

    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    return-object v0
.end method

.method public static s()Ljava/lang/String;
    .locals 6

    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->z:LA1/d;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iget-wide v4, v0, LA1/d;->b:J

    sub-long/2addr v2, v4

    const-wide/32 v4, 0x1d4c0

    cmp-long v2, v2, v4

    if-gez v2, :cond_1

    iget-object v0, v0, LA1/d;->a:Ljava/lang/String;

    return-object v0

    :cond_1
    return-object v1
.end method

.method public static u(Landroid/graphics/Rect;II)Ljava/lang/String;
    .locals 2

    const-string v0, "bounds"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Landroid/graphics/Rect;->centerX()I

    move-result v0

    invoke-virtual {p0}, Landroid/graphics/Rect;->centerY()I

    move-result p0

    int-to-float p0, p0

    int-to-float p2, p2

    const v1, 0x3eb33333    # 0.35f

    mul-float/2addr v1, p2

    cmpg-float v1, p0, v1

    if-gez v1, :cond_0

    const-string p0, "Top"

    goto :goto_0

    :cond_0
    const v1, 0x3f266666    # 0.65f

    mul-float/2addr p2, v1

    cmpg-float p0, p0, p2

    if-gez p0, :cond_1

    const-string p0, "Mid"

    goto :goto_0

    :cond_1
    const-string p0, "Bottom"

    :goto_0
    int-to-float p2, v0

    int-to-float p1, p1

    const v0, 0x3ea8f5c3    # 0.33f

    mul-float/2addr v0, p1

    cmpg-float v0, p2, v0

    if-gez v0, :cond_2

    const-string p1, "Left"

    goto :goto_1

    :cond_2
    const v0, 0x3f2b851f    # 0.67f

    mul-float/2addr p1, v0

    cmpg-float p1, p2, p1

    if-gez p1, :cond_3

    const-string p1, "Center"

    goto :goto_1

    :cond_3
    const-string p1, "Right"

    :goto_1
    const-string p2, "-"

    invoke-static {p0, p2, p1}, Lt/a;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static v(Lb0/b;Landroid/text/Editable;IIZ)Z
    .locals 7

    const/4 v0, 0x0

    if-eqz p1, :cond_19

    if-ltz p2, :cond_19

    if-gez p3, :cond_0

    goto/16 :goto_9

    :cond_0
    invoke-static {p1}, Landroid/text/Selection;->getSelectionStart(Ljava/lang/CharSequence;)I

    move-result v1

    invoke-static {p1}, Landroid/text/Selection;->getSelectionEnd(Ljava/lang/CharSequence;)I

    move-result v2

    const/4 v3, -0x1

    if-eq v1, v3, :cond_19

    if-eq v2, v3, :cond_19

    if-eq v1, v2, :cond_1

    goto/16 :goto_9

    :cond_1
    const/4 v4, 0x1

    if-eqz p4, :cond_16

    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p4

    if-ltz v1, :cond_3

    if-ge p4, v1, :cond_2

    goto :goto_0

    :cond_2
    if-gez p2, :cond_4

    :cond_3
    :goto_0
    move v1, v3

    goto :goto_3

    :cond_4
    :goto_1
    move p4, v0

    :goto_2
    if-nez p2, :cond_5

    goto :goto_3

    :cond_5
    add-int/lit8 v1, v1, -0x1

    if-gez v1, :cond_7

    if-eqz p4, :cond_6

    goto :goto_0

    :cond_6
    move v1, v0

    goto :goto_3

    :cond_7
    invoke-interface {p1, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v5

    if-eqz p4, :cond_9

    invoke-static {v5}, Ljava/lang/Character;->isHighSurrogate(C)Z

    move-result p4

    if-nez p4, :cond_8

    goto :goto_0

    :cond_8
    add-int/lit8 p2, p2, -0x1

    goto :goto_1

    :cond_9
    invoke-static {v5}, Ljava/lang/Character;->isSurrogate(C)Z

    move-result v6

    if-nez v6, :cond_a

    add-int/lit8 p2, p2, -0x1

    goto :goto_2

    :cond_a
    invoke-static {v5}, Ljava/lang/Character;->isHighSurrogate(C)Z

    move-result p4

    if-eqz p4, :cond_b

    goto :goto_0

    :cond_b
    move p4, v4

    goto :goto_2

    :goto_3
    invoke-static {p3, v0}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p3

    if-ltz v2, :cond_d

    if-ge p3, v2, :cond_c

    goto :goto_4

    :cond_c
    if-gez p2, :cond_e

    :cond_d
    :goto_4
    move p3, v3

    goto :goto_7

    :cond_e
    :goto_5
    move p4, v0

    :goto_6
    if-nez p2, :cond_f

    move p3, v2

    goto :goto_7

    :cond_f
    if-lt v2, p3, :cond_10

    if-eqz p4, :cond_15

    goto :goto_4

    :cond_10
    invoke-interface {p1, v2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v5

    if-eqz p4, :cond_12

    invoke-static {v5}, Ljava/lang/Character;->isLowSurrogate(C)Z

    move-result p4

    if-nez p4, :cond_11

    goto :goto_4

    :cond_11
    add-int/lit8 p2, p2, -0x1

    add-int/lit8 v2, v2, 0x1

    goto :goto_5

    :cond_12
    invoke-static {v5}, Ljava/lang/Character;->isSurrogate(C)Z

    move-result v6

    if-nez v6, :cond_13

    add-int/lit8 p2, p2, -0x1

    add-int/lit8 v2, v2, 0x1

    goto :goto_6

    :cond_13
    invoke-static {v5}, Ljava/lang/Character;->isLowSurrogate(C)Z

    move-result p4

    if-eqz p4, :cond_14

    goto :goto_4

    :cond_14
    add-int/lit8 v2, v2, 0x1

    move p4, v4

    goto :goto_6

    :cond_15
    :goto_7
    if-eq v1, v3, :cond_19

    if-ne p3, v3, :cond_17

    goto :goto_9

    :cond_16
    sub-int/2addr v1, p2

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v1

    add-int/2addr v2, p3

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p2

    invoke-static {v2, p2}, Ljava/lang/Math;->min(II)I

    move-result p3

    :cond_17
    const-class p2, LZ/x;

    invoke-interface {p1, v1, p3, p2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [LZ/x;

    if-eqz p2, :cond_19

    array-length p4, p2

    if-lez p4, :cond_19

    array-length p4, p2

    move v2, v0

    :goto_8
    if-ge v2, p4, :cond_18

    aget-object v3, p2, v2

    invoke-interface {p1, v3}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v5

    invoke-interface {p1, v3}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v3

    invoke-static {v5, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-static {v3, p3}, Ljava/lang/Math;->max(II)I

    move-result p3

    add-int/lit8 v2, v2, 0x1

    goto :goto_8

    :cond_18
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p4

    invoke-static {p3, p4}, Ljava/lang/Math;->min(II)I

    move-result p3

    invoke-virtual {p0}, Landroid/view/inputmethod/InputConnectionWrapper;->beginBatchEdit()Z

    invoke-interface {p1, p2, p3}, Landroid/text/Editable;->delete(II)Landroid/text/Editable;

    invoke-virtual {p0}, Landroid/view/inputmethod/InputConnectionWrapper;->endBatchEdit()Z

    move v0, v4

    :cond_19
    :goto_9
    return v0
.end method

.method public static w()Z
    .locals 2

    const-string v0, "java.vm.name"

    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Dalvik"

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method

.method public static x(Ljava/util/List;)Z
    .locals 11

    const-string v0, "elements"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, LY1/p;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p0}, LY1/p;-><init>(ILjava/lang/Object;)V

    new-instance v1, LB1/a;

    const/16 v2, 0xa

    invoke-direct {v1, v2}, LB1/a;-><init>(I)V

    new-instance v2, Li2/g;

    const/4 v3, 0x1

    invoke-direct {v2, v0, v1, v3}, Li2/g;-><init>(Lr2/g;Lk2/l;I)V

    new-instance v0, LB1/a;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, LB1/a;-><init>(I)V

    const/16 v1, 0x1e

    const-string v3, " "

    invoke-static {v2, v3, v0, v1}, Lr2/i;->u0(Lr2/g;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v2, "ROOT"

    const-string v3, "toLowerCase(...)"

    invoke-static {v1, v2, v0, v1, v3}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "flow.google"

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    const/4 v3, 0x1

    if-nez v1, :cond_6

    const-string v1, "labs.google/fx/tools/flow"

    invoke-static {v0, v1, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_2

    :cond_0
    new-instance v8, LB1/a;

    const/16 v0, 0xc

    invoke-direct {v8, v0}, LB1/a;-><init>(I)V

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-string v5, " "

    const/16 v9, 0x1e

    move-object v4, p0

    invoke-static/range {v4 .. v9}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object p0

    const-string v7, "google flow can make mistakes"

    const-string v8, "omni 1.1 flash"

    const-string v4, "what do you want to create"

    const-string v5, "start creating or drop media"

    const-string v6, "long live the process"

    const-string v9, "generating will use"

    const-string v10, "new project"

    filled-new-array/range {v4 .. v10}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    move v1, v2

    goto :goto_1

    :cond_1
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v1, v2

    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {p0, v4, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-eqz v4, :cond_2

    add-int/lit8 v1, v1, 0x1

    if-ltz v1, :cond_3

    goto :goto_0

    :cond_3
    invoke-static {}, LY1/j;->i0()V

    const/4 p0, 0x0

    throw p0

    :cond_4
    :goto_1
    const/4 p0, 0x2

    if-lt v1, p0, :cond_5

    move v2, v3

    :cond_5
    return v2

    :cond_6
    :goto_2
    return v3
.end method

.method public static y(Ljava/util/List;)Z
    .locals 10

    const-string v0, "elements"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p0}, LU0/e;->x(Ljava/util/List;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    new-instance v0, LY1/p;

    const/4 v2, 0x0

    invoke-direct {v0, v2, p0}, LY1/p;-><init>(ILjava/lang/Object;)V

    new-instance v2, LB1/a;

    const/16 v3, 0xd

    invoke-direct {v2, v3}, LB1/a;-><init>(I)V

    new-instance v3, Li2/g;

    const/4 v4, 0x1

    invoke-direct {v3, v0, v2, v4}, Li2/g;-><init>(Lr2/g;Lk2/l;I)V

    new-instance v0, LB1/a;

    const/16 v2, 0xe

    invoke-direct {v0, v2}, LB1/a;-><init>(I)V

    const/16 v2, 0x1e

    const-string v4, " "

    invoke-static {v3, v4, v0, v2}, Lr2/i;->u0(Lr2/g;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v0

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v3, "ROOT"

    const-string v4, "toLowerCase(...)"

    invoke-static {v2, v3, v0, v2, v4}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "google."

    invoke-static {v0, v2, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    const-string v2, "/search"

    invoke-static {v0, v2, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_2

    const-string v2, "?q="

    invoke-static {v0, v2, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_2

    const-string v2, "&q="

    invoke-static {v0, v2, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    const-string v2, "google.com/search"

    invoke-static {v0, v2, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    :goto_0
    return v3

    :cond_3
    new-instance v8, LB1/a;

    const/16 v0, 0xf

    invoke-direct {v8, v0}, LB1/a;-><init>(I)V

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-string v5, " "

    const/16 v9, 0x1e

    move-object v4, p0

    invoke-static/range {v4 .. v9}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object p0

    const-string v0, "google search results"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_4

    const-string v0, "search results for"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    if-eqz p0, :cond_5

    :cond_4
    move v1, v3

    :cond_5
    return v1
.end method


# virtual methods
.method public B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;
    .locals 3

    if-nez p1, :cond_0

    sget-object p1, LY1/r;->b:LY1/r;

    return-object p1

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Lkotlin/jvm/internal/s;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const/4 v2, 0x1

    iput v2, v1, Lkotlin/jvm/internal/s;->b:I

    :try_start_0
    invoke-static {p0, v0, v1, p1}, LU0/e;->C(LU0/e;Ljava/util/ArrayList;Lkotlin/jvm/internal/s;Landroid/view/accessibility/AccessibilityNodeInfo;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    const-string v1, "Error traversing accessibility tree: "

    const-string v2, "UiGroundingEngine"

    invoke-static {v1, p1, v2}, Lt/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-object v0
.end method

.method public c(Ld2/c;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, LA1/e;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LA1/e;

    iget v1, v0, LA1/e;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LA1/e;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, LA1/e;

    invoke-direct {v0, p0, p1}, LA1/e;-><init>(LU0/e;Ld2/c;)V

    :goto_0
    iget-object p1, v0, LA1/e;->b:Ljava/lang/Object;

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, LA1/e;->d:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    :try_start_0
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object p1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-nez p1, :cond_3

    return-object v4

    :cond_3
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1e

    if-ge v2, v5, :cond_4

    return-object v4

    :cond_4
    :try_start_1
    new-instance v2, LA1/g;

    invoke-direct {v2, p1, v4}, LA1/g;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Lb2/d;)V

    iput v3, v0, LA1/e;->d:I

    const-wide/16 v5, 0x5dc

    invoke-static {v5, v6, v2, v0}, Lt2/v;->A(JLk2/p;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    return-object v1

    :cond_5
    :goto_1
    check-cast p1, Landroid/graphics/Bitmap;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    move-object v4, p1

    goto :goto_3

    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "captureScreenBitmap timed out or failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "JarvisAccessibility"

    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :goto_3
    return-object v4
.end method

.method public d(ILd2/c;)Ljava/io/Serializable;
    .locals 8

    const-string v0, "JarvisAccessibility"

    const-string v1, "Captured native accessibility screenshot: "

    instance-of v2, p2, LA1/h;

    if-eqz v2, :cond_0

    move-object v2, p2

    check-cast v2, LA1/h;

    iget v3, v2, LA1/h;->e:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, LA1/h;->e:I

    goto :goto_0

    :cond_0
    new-instance v2, LA1/h;

    invoke-direct {v2, p0, p2}, LA1/h;-><init>(LU0/e;Ld2/c;)V

    :goto_0
    iget-object p2, v2, LA1/h;->c:Ljava/lang/Object;

    sget-object v3, Lc2/a;->b:Lc2/a;

    iget v4, v2, LA1/h;->e:I

    sget-object v5, LW1/d;->s:LU0/e;

    const/4 v6, 0x1

    if-eqz v4, :cond_2

    if-ne v4, v6, :cond_1

    iget p1, v2, LA1/h;->b:I

    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V

    invoke-virtual {v5}, LU0/e;->p()LW1/d;

    move-result-object p2

    iget-object v4, p2, LW1/d;->g:Lw2/v;

    invoke-virtual {v4}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-virtual {p2, p1}, LW1/d;->a(I)[B

    move-result-object p2

    if-eqz p2, :cond_3

    return-object p2

    :cond_3
    iput p1, v2, LA1/h;->b:I

    iput v6, v2, LA1/h;->e:I

    invoke-virtual {p0, v2}, LU0/e;->c(Ld2/c;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v3, :cond_4

    return-object v3

    :cond_4
    :goto_1
    check-cast p2, Landroid/graphics/Bitmap;

    if-eqz p2, :cond_8

    :try_start_0
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v2

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result v2

    int-to-float v2, v2

    const/high16 v3, 0x44200000    # 640.0f

    div-float/2addr v3, v2

    const/high16 v2, 0x3f800000    # 1.0f

    cmpl-float v4, v3, v2

    if-lez v4, :cond_5

    move v3, v2

    :cond_5
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v4

    int-to-float v4, v4

    mul-float/2addr v4, v3

    float-to-int v4, v4

    and-int/lit8 v4, v4, -0x2

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v7

    int-to-float v7, v7

    mul-float/2addr v7, v3

    float-to-int v7, v7

    and-int/lit8 v7, v7, -0x2

    cmpg-float v2, v3, v2

    if-gez v2, :cond_6

    if-lez v4, :cond_6

    if-lez v7, :cond_6

    invoke-static {p2, v4, v7, v6}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object v2

    goto :goto_2

    :catch_0
    move-exception p2

    goto :goto_3

    :cond_6
    move-object v2, p2

    :goto_2
    invoke-static {v2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v3, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    sget-object v6, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    invoke-virtual {v2, v6, p1, v3}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    invoke-virtual {v2, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_7

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->recycle()V

    :cond_7
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->recycle()V

    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p2

    array-length v2, p2

    div-int/lit16 v2, v2, 0x400

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " KB ("

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "x"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p2

    :goto_3
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    const-string v1, "Failed encoding accessibility screenshot to JPEG: "

    invoke-static {v1, p2, v0}, Lt/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_8
    invoke-virtual {v5}, LU0/e;->p()LW1/d;

    move-result-object p2

    invoke-virtual {p2, p1}, LW1/d;->a(I)[B

    move-result-object p1

    return-object p1
.end method

.method public e(ILjava/io/Serializable;)V
    .locals 0

    return-void
.end method

.method public h()V
    .locals 0

    return-void
.end method

.method public p()LW1/d;
    .locals 1

    sget-object v0, LW1/d;->t:LW1/d;

    if-nez v0, :cond_1

    monitor-enter p0

    :try_start_0
    sget-object v0, LW1/d;->t:LW1/d;

    if-nez v0, :cond_0

    new-instance v0, LW1/d;

    invoke-direct {v0}, LW1/d;-><init>()V

    sput-object v0, LW1/d;->t:LW1/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    goto :goto_2

    :goto_1
    monitor-exit p0

    throw v0

    :cond_1
    :goto_2
    return-object v0
.end method

.method public q()LW1/A;
    .locals 1

    sget-object v0, LW1/A;->l:LW1/A;

    if-nez v0, :cond_1

    monitor-enter p0

    :try_start_0
    sget-object v0, LW1/A;->l:LW1/A;

    if-nez v0, :cond_0

    new-instance v0, LW1/A;

    invoke-direct {v0}, LW1/A;-><init>()V

    sput-object v0, LW1/A;->l:LW1/A;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    goto :goto_2

    :goto_1
    monitor-exit p0

    throw v0

    :cond_1
    :goto_2
    return-object v0
.end method

.method public t(Landroid/content/pm/PackageManager;Ljava/lang/String;)[Landroid/content/pm/Signature;
    .locals 1

    const/16 v0, 0x40

    invoke-virtual {p1, p2, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p1

    iget-object p1, p1, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    return-object p1
.end method

.method public z(Ljava/lang/CharSequence;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method
