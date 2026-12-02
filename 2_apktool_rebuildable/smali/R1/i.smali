.class public final LR1/i;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;Ljava/lang/String;Ljava/lang/String;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LR1/i;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    iput-object p2, p0, LR1/i;->d:Ljava/lang/String;

    iput-object p3, p0, LR1/i;->e:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 3

    new-instance p1, LR1/i;

    iget-object v0, p0, LR1/i;->d:Ljava/lang/String;

    iget-object v1, p0, LR1/i;->e:Ljava/lang/String;

    iget-object v2, p0, LR1/i;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    invoke-direct {p1, v2, v0, v1, p2}, LR1/i;-><init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;Ljava/lang/String;Ljava/lang/String;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LR1/i;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LR1/i;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LR1/i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LR1/i;->b:I

    iget-object v2, p0, LR1/i;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, v2, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->C:LX1/g;

    invoke-virtual {p1}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object p1

    move-object v4, p1

    check-cast v4, LI1/t;

    iget-object v5, p0, LR1/i;->d:Ljava/lang/String;

    const/16 p1, 0x1e

    invoke-static {p1, v5}, Ls2/j;->g1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    iput v3, p0, LR1/i;->b:I

    iget-object v6, p0, LR1/i;->e:Ljava/lang/String;

    iget-object v8, p0, LR1/i;->d:Ljava/lang/String;

    move-object v9, p0

    invoke-virtual/range {v4 .. v9}, LI1/t;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    const-string p1, "Memory saved"

    const/4 v0, 0x0

    invoke-static {v2, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
