.class public final LR1/e;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

.field public final synthetic d:LI1/j;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;LI1/j;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LR1/e;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    iput-object p2, p0, LR1/e;->d:LI1/j;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance p1, LR1/e;

    iget-object v0, p0, LR1/e;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    iget-object v1, p0, LR1/e;->d:LI1/j;

    invoke-direct {p1, v0, v1, p2}, LR1/e;-><init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;LI1/j;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LR1/e;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LR1/e;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LR1/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LR1/e;->b:I

    sget-object v2, LX1/j;->a:LX1/j;

    iget-object v3, p0, LR1/e;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    const/4 v4, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v4, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->C:LX1/g;

    invoke-virtual {p1}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LI1/t;

    iget-object v1, p0, LR1/e;->d:LI1/j;

    iget-wide v5, v1, LI1/j;->a:J

    iput v4, p0, LR1/e;->b:I

    iget-object p1, p1, LI1/t;->a:LI1/g;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LI1/a;

    invoke-direct {v1, p1, v5, v6}, LI1/a;-><init>(LI1/g;J)V

    iget-object p1, p1, LI1/g;->c:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/data/memory/MemoryDatabase_Impl;

    invoke-static {p1, v4, v1, p0}, Landroidx/room/CoroutinesRoom;->execute(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    const-string p1, "Memory deleted"

    const/4 v0, 0x0

    invoke-static {v3, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-object v2
.end method
