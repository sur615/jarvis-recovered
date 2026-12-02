.class public final LW1/n;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

.field public c:Z

.field public d:I

.field public final synthetic e:LW1/A;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public constructor <init>(LW1/A;Lb2/d;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LW1/n;->e:LW1/A;

    iput-object p3, p0, LW1/n;->f:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance p1, LW1/n;

    iget-object v0, p0, LW1/n;->e:LW1/A;

    iget-object v1, p0, LW1/n;->f:Ljava/lang/String;

    invoke-direct {p1, v0, p2, v1}, LW1/n;-><init>(LW1/A;Lb2/d;Ljava/lang/String;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LW1/n;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LW1/n;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LW1/n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    const/4 v0, 0x1

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, p0, LW1/n;->d:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    if-eqz v2, :cond_3

    if-eq v2, v0, :cond_2

    if-eq v2, v4, :cond_1

    if-ne v2, v3, :cond_0

    iget-boolean v0, p0, LW1/n;->c:Z

    iget-object v1, p0, LW1/n;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v4, v0

    goto/16 :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-boolean v0, p0, LW1/n;->c:Z

    iget-object v2, p0, LW1/n;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    iget-object v0, p0, LW1/n;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LW1/n;->e:LW1/A;

    const/4 v2, 0x0

    iput v2, p1, LW1/A;->c:I

    const-string v5, ""

    iput-object v5, p1, LW1/A;->d:Ljava/lang/String;

    iput v2, p1, LW1/A;->e:I

    sget-object p1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    sget-object p1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-nez p1, :cond_4

    new-instance p1, LW1/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v6, 0x0

    const-string v7, "Accessibility Service not running."

    const/4 v8, 0x0

    const/16 v11, 0x1c

    move-object v5, p1

    invoke-direct/range {v5 .. v11}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object p1

    :cond_4
    iget-object v2, p0, LW1/n;->e:LW1/A;

    iget-object v5, p0, LW1/n;->f:Ljava/lang/String;

    const-string v6, "navigation:"

    invoke-virtual {v6, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iget-object v6, p0, LW1/n;->f:Ljava/lang/String;

    new-instance v7, LW1/l;

    invoke-direct {v7, p1, v6, v0}, LW1/l;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Ljava/io/Serializable;I)V

    iput-object p1, p0, LW1/n;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput v0, p0, LW1/n;->d:I

    invoke-static {v2, v5, v7, p0}, LW1/A;->n(LW1/A;Ljava/lang/String;Lk2/a;Ld2/h;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_5

    return-object v1

    :cond_5
    move-object v12, v0

    move-object v0, p1

    move-object p1, v12

    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-object v0, p0, LW1/n;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-boolean p1, p0, LW1/n;->c:Z

    iput v4, p0, LW1/n;->d:I

    const-wide/16 v4, 0x190

    invoke-static {v4, v5, p0}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_6

    return-object v1

    :cond_6
    move-object v2, v0

    move v0, p1

    :goto_1
    iget-object p1, p0, LW1/n;->e:LW1/A;

    iput-object v2, p0, LW1/n;->b:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-boolean v0, p0, LW1/n;->c:Z

    iput v3, p0, LW1/n;->d:I

    invoke-static {p1, p0}, LW1/A;->b(LW1/A;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    return-object v1

    :cond_7
    move v4, v0

    move-object v1, v2

    :goto_2
    new-instance p1, LW1/e;

    iget-object v0, p0, LW1/n;->f:Ljava/lang/String;

    const-string v2, "Pressed system key \'"

    const-string v3, "\'."

    invoke-static {v2, v0, v3}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iget-object v0, p0, LW1/n;->e:LW1/A;

    invoke-static {v0, v1}, LW1/A;->a(LW1/A;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v9, 0x18

    move-object v3, p1

    invoke-direct/range {v3 .. v9}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    return-object p1
.end method
