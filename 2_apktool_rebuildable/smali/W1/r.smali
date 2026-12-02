.class public final LW1/r;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:I

.field public e:I

.field public final synthetic f:LW1/A;


# direct methods
.method public constructor <init>(LW1/A;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LW1/r;->f:LW1/A;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LW1/r;

    iget-object v0, p0, LW1/r;->f:LW1/A;

    invoke-direct {p1, v0, p2}, LW1/r;-><init>(LW1/A;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LW1/r;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LW1/r;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LW1/r;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LW1/r;->e:I

    sget-object v2, LY1/r;->b:LY1/r;

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, LW1/r;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, LW1/r;->b:Ljava/lang/Object;

    check-cast v1, Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto/16 :goto_6

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget v1, p0, LW1/r;->d:I

    iget-object v5, p0, LW1/r;->b:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v6, v5

    goto :goto_3

    :cond_2
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object p1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    sget-object p1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-nez p1, :cond_3

    const-string p1, "Screen context unavailable: Accessibility Service is not active."

    return-object p1

    :cond_3
    invoke-virtual {p1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v1

    if-eqz v1, :cond_4

    iget-object v5, p0, LW1/r;->f:LW1/A;

    iget-object v5, v5, LW1/A;->a:LU0/e;

    invoke-virtual {v5, v1}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v5

    goto :goto_0

    :cond_4
    move-object v5, v2

    :goto_0
    const/4 v6, 0x0

    move v10, v6

    move-object v6, p1

    move-object p1, v1

    move v1, v10

    :goto_1
    const/4 v7, 0x4

    if-ge v1, v7, :cond_a

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_5

    goto :goto_2

    :cond_5
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_6
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_7

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LW1/f;

    iget-object v9, v8, LW1/f;->b:Ljava/lang/String;

    invoke-static {v9}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v9

    if-eqz v9, :cond_a

    iget-object v8, v8, LW1/f;->c:Ljava/lang/String;

    invoke-static {v8}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v8

    if-nez v8, :cond_6

    goto :goto_5

    :cond_7
    :goto_2
    iput-object v6, p0, LW1/r;->b:Ljava/lang/Object;

    iput v1, p0, LW1/r;->d:I

    iput v4, p0, LW1/r;->e:I

    const-wide/16 v7, 0xfa

    invoke-static {v7, v8, p0}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_8

    return-object v0

    :cond_8
    :goto_3
    invoke-virtual {v6}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object p1

    if-eqz p1, :cond_9

    iget-object v5, p0, LW1/r;->f:LW1/A;

    iget-object v5, v5, LW1/A;->a:LU0/e;

    invoke-virtual {v5, p1}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v5

    goto :goto_4

    :cond_9
    move-object v5, v2

    :goto_4
    add-int/2addr v1, v4

    goto :goto_1

    :cond_a
    :goto_5
    if-nez p1, :cond_b

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_b

    const-string p1, "Screen context unavailable: Screen is blank or inaccessible."

    return-object p1

    :cond_b
    iget-object v1, p0, LW1/r;->f:LW1/A;

    iput-object p1, p0, LW1/r;->b:Ljava/lang/Object;

    iput-object v5, p0, LW1/r;->c:Ljava/lang/Object;

    iput v3, p0, LW1/r;->e:I

    invoke-static {v1, p0}, LW1/A;->b(LW1/A;Ld2/c;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_c

    return-object v0

    :cond_c
    move-object v1, p1

    move-object v0, v5

    :goto_6
    sget-object p1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {}, LU0/e;->s()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_d

    const-string v2, "\n[SYSTEM NOTICE: Detected incoming SMS/Notification OTP: \'"

    const-string v3, "\' (available for auto-entry)]"

    invoke-static {v2, p1, v3}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_7

    :cond_d
    const-string p1, ""

    :goto_7
    iget-object v2, p0, LW1/r;->f:LW1/A;

    iget-object v2, v2, LW1/A;->b:LW1/d;

    invoke-static {v2}, LW1/d;->b(LW1/d;)Z

    move-result v2

    if-eqz v2, :cond_e

    const-string v2, "[Screen share active: a recent visual frame is being streamed.]\n"

    goto :goto_8

    :cond_e
    iget-object v2, p0, LW1/r;->f:LW1/A;

    iget-object v2, v2, LW1/A;->a:LU0/e;

    invoke-static {v0}, LU0/e;->x(Ljava/util/List;)Z

    move-result v2

    if-eqz v2, :cond_f

    const-string v2, "[Google Flow detected. Current labeled controls can be used from accessibility. Screen coordinates require a fresh Screen Share frame; if the requested control has no accessible label, explain that limitation once.]\n"

    goto :goto_8

    :cond_f
    const-string v2, "[Current accessibility labels are available. Use a unique labeled target for actions; image-only and unlabeled controls are unavailable.]\n"

    :goto_8
    iget-object v3, p0, LW1/r;->f:LW1/A;

    iget-object v3, v3, LW1/A;->a:LU0/e;

    invoke-static {v1, v0}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0, p1}, Lt/a;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Screen inspection generated:\n"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "VisualTaskOrchestrator"

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-object p1
.end method
