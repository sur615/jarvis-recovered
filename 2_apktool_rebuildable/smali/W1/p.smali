.class public final LW1/p;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/l;


# instance fields
.field public final synthetic b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lkotlin/jvm/internal/t;

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Z


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Ljava/lang/String;Lkotlin/jvm/internal/t;ZZZLb2/d;)V
    .locals 0

    iput-object p1, p0, LW1/p;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object p2, p0, LW1/p;->c:Ljava/lang/String;

    iput-object p3, p0, LW1/p;->d:Lkotlin/jvm/internal/t;

    iput-boolean p4, p0, LW1/p;->e:Z

    iput-boolean p5, p0, LW1/p;->f:Z

    iput-boolean p6, p0, LW1/p;->g:Z

    const/4 p1, 0x1

    invoke-direct {p0, p1, p7}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Lb2/d;)Lb2/d;
    .locals 9

    new-instance v8, LW1/p;

    iget-boolean v5, p0, LW1/p;->f:Z

    iget-boolean v6, p0, LW1/p;->g:Z

    iget-object v1, p0, LW1/p;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iget-object v2, p0, LW1/p;->c:Ljava/lang/String;

    iget-object v3, p0, LW1/p;->d:Lkotlin/jvm/internal/t;

    iget-boolean v4, p0, LW1/p;->e:Z

    move-object v0, v8

    move-object v7, p1

    invoke-direct/range {v0 .. v7}, LW1/p;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Ljava/lang/String;Lkotlin/jvm/internal/t;ZZZLb2/d;)V

    return-object v8
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lb2/d;

    invoke-virtual {p0, p1}, LW1/p;->create(Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LW1/p;

    sget-object v0, LX1/j;->a:LX1/j;

    invoke-virtual {p1, v0}, LW1/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    const-string v0, "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE"

    sget-object v1, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LW1/p;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iget-object v1, p0, LW1/p;->c:Ljava/lang/String;

    iget-object v2, p0, LW1/p;->d:Lkotlin/jvm/internal/t;

    iget-object v2, v2, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    check-cast v2, Landroid/graphics/Rect;

    iget-boolean v3, p0, LW1/p;->e:Z

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v3, :cond_0

    iget-boolean v3, p0, LW1/p;->f:Z

    if-nez v3, :cond_0

    iget-boolean v3, p0, LW1/p;->g:Z

    if-nez v3, :cond_0

    move v3, v5

    goto :goto_0

    :cond_0
    move v3, v4

    :goto_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v6, "textToType"

    invoke-static {v6, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-boolean v4, p1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->u:Z

    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v6

    const-string v7, "JarvisAccessibility"

    if-eqz v6, :cond_1

    const-string p1, "smartTypeText refused blank input"

    invoke-static {v7, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_c

    :cond_1
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v6

    if-eqz v2, :cond_2

    move v8, v5

    goto :goto_1

    :cond_2
    move v8, v4

    :goto_1
    new-instance v9, Ljava/lang/StringBuilder;

    const-string v10, "smartTypeText starting (length="

    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, ", targeted="

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v6, ", submit="

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v6, ")"

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v7, v6}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    move-result v6

    if-lez v6, :cond_4

    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    move-result v6

    if-lez v6, :cond_4

    invoke-virtual {p1, v2}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->M(Landroid/graphics/Rect;)Z

    move-result v6

    if-nez v6, :cond_3

    goto/16 :goto_c

    :cond_3
    const-wide/16 v8, 0x64

    invoke-static {v8, v9}, Ljava/lang/Thread;->sleep(J)V

    :cond_4
    invoke-virtual {p1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v6

    if-nez v6, :cond_5

    invoke-virtual {p1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v6

    if-nez v6, :cond_5

    goto/16 :goto_c

    :cond_5
    invoke-virtual {v6}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v8

    const-string v9, ""

    if-eqz v8, :cond_6

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    if-nez v8, :cond_7

    :cond_6
    move-object v8, v9

    :cond_7
    const-string v10, "chrome"

    invoke-static {v8, v10, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v10

    if-nez v10, :cond_8

    const-string v10, "browser"

    invoke-static {v8, v10, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    :cond_8
    invoke-static {v2, p1, v6}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->W(Landroid/graphics/Rect;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Landroid/view/accessibility/AccessibilityNodeInfo;)Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v6

    if-eqz v6, :cond_9

    invoke-static {v6}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->H(Landroid/view/accessibility/AccessibilityNodeInfo;)Z

    move-result v8

    if-eqz v8, :cond_9

    const-string p1, "smartTypeText refused browser URL/address bar"

    invoke-static {v7, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_c

    :cond_9
    if-nez v6, :cond_a

    const-string p1, "smartTypeText found no verified editable target; no text was entered"

    invoke-static {v7, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_c

    :cond_a
    invoke-static {v6, v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->X(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_b

    iput-boolean v5, p1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->u:Z

    const-string v0, "smartTypeText skipped duplicate request: the exact text is already present"

    invoke-static {v7, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_a

    :cond_b
    const/high16 v5, 0x200000

    :try_start_0
    new-instance v8, Landroid/os/Bundle;

    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {v8, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    invoke-virtual {v6, v5, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->performAction(ILandroid/os/Bundle;)Z

    move-result v8
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v8

    invoke-virtual {v8}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v8

    new-instance v10, Ljava/lang/StringBuilder;

    const-string v11, "ACTION_SET_TEXT failed: "

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v7, v8}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    move v8, v4

    :goto_2
    const-wide/16 v10, 0xb4

    if-eqz v8, :cond_c

    invoke-static {v10, v11}, Ljava/lang/Thread;->sleep(J)V

    invoke-static {p1, v2}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->V(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Landroid/graphics/Rect;)Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    invoke-static {v0, v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->X(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)Z

    move-result v0

    iput-boolean v0, p1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->u:Z

    iget-boolean v0, p1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->u:Z

    if-nez v0, :cond_1a

    const-string p1, "Text set was not read back exactly; refusing append-style fallback"

    invoke-static {v7, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_c

    :cond_c
    invoke-static {p1, v2}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->V(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Landroid/graphics/Rect;)Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v8

    if-nez v8, :cond_d

    goto :goto_3

    :cond_d
    move-object v6, v8

    :goto_3
    invoke-virtual {v6}, Landroid/view/accessibility/AccessibilityNodeInfo;->getText()Ljava/lang/CharSequence;

    move-result-object v8

    const/4 v12, 0x0

    if-eqz v8, :cond_e

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    goto :goto_4

    :cond_e
    move-object v8, v12

    :goto_4
    if-nez v8, :cond_f

    move-object v8, v9

    :cond_f
    invoke-static {v8}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v8

    if-nez v8, :cond_12

    :try_start_1
    new-instance v8, Landroid/os/Bundle;

    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {v8, v0, v9}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    invoke-virtual {v6, v5, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->performAction(ILandroid/os/Bundle;)Z

    move-result v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_5

    :catch_1
    move v0, v4

    :goto_5
    const-wide/16 v5, 0x78

    invoke-static {v5, v6}, Ljava/lang/Thread;->sleep(J)V

    invoke-static {p1, v2}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->V(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Landroid/graphics/Rect;)Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v6

    if-eqz v0, :cond_11

    if-eqz v6, :cond_10

    invoke-virtual {v6}, Landroid/view/accessibility/AccessibilityNodeInfo;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    if-eqz v0, :cond_10

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_6

    :cond_10
    move-object v0, v12

    :goto_6
    if-eqz v0, :cond_12

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_11

    goto :goto_7

    :cond_11
    const-string p1, "Existing input could not be safely cleared; refusing to append text"

    invoke-static {v7, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_c

    :cond_12
    :goto_7
    const-string v0, "clipboard"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    instance-of v5, v0, Landroid/content/ClipboardManager;

    if-eqz v5, :cond_13

    move-object v12, v0

    check-cast v12, Landroid/content/ClipboardManager;

    :cond_13
    if-eqz v12, :cond_14

    :try_start_2
    const-string v0, "JarvisInput"

    invoke-static {v0, v1}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object v0

    invoke-virtual {v12, v0}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    goto :goto_8

    :catch_2
    move-exception p1

    goto :goto_b

    :cond_14
    :goto_8
    invoke-static {p1, v2}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->V(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Landroid/graphics/Rect;)Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    if-nez v0, :cond_15

    if-nez v6, :cond_16

    goto :goto_c

    :cond_15
    move-object v6, v0

    :cond_16
    invoke-static {v6}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->H(Landroid/view/accessibility/AccessibilityNodeInfo;)Z

    move-result v0

    if-eqz v0, :cond_17

    goto :goto_c

    :cond_17
    const v0, 0x8000

    invoke-virtual {v6, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->performAction(I)Z

    move-result v0

    if-nez v0, :cond_19

    sget-object v0, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_PASTE:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->getId()I

    move-result v0

    invoke-virtual {v6, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->performAction(I)Z

    move-result v0

    if-eqz v0, :cond_18

    goto :goto_9

    :cond_18
    const-string p1, "Safe paste unavailable; no second typing strategy was attempted"

    invoke-static {v7, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_c

    :cond_19
    :goto_9
    invoke-static {v10, v11}, Ljava/lang/Thread;->sleep(J)V

    invoke-static {p1, v2}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->V(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Landroid/graphics/Rect;)Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    invoke-static {v0, v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->X(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)Z

    move-result v0

    iput-boolean v0, p1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->u:Z

    iget-boolean v0, p1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->u:Z

    if-nez v0, :cond_1a

    const-string p1, "Pasted text could not be verified exactly; refusing to retry and duplicate it"

    invoke-static {v7, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_c

    :cond_1a
    :goto_a
    if-eqz v3, :cond_1b

    const-string v0, "Submit requested after typing; waiting for an explicit grounded submit action"

    invoke-static {v7, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1b
    iget-boolean v4, p1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->u:Z

    goto :goto_c

    :goto_b
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Safe paste failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v7, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :goto_c
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
