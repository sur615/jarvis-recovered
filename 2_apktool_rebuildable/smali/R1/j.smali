.class public final LR1/j;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

.field public final synthetic d:LI1/j;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;LI1/j;Ljava/lang/String;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LR1/j;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    iput-object p2, p0, LR1/j;->d:LI1/j;

    iput-object p3, p0, LR1/j;->e:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 3

    new-instance p1, LR1/j;

    iget-object v0, p0, LR1/j;->d:LI1/j;

    iget-object v1, p0, LR1/j;->e:Ljava/lang/String;

    iget-object v2, p0, LR1/j;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    invoke-direct {p1, v2, v0, v1, p2}, LR1/j;-><init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;LI1/j;Ljava/lang/String;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LR1/j;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LR1/j;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LR1/j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    const/4 v0, 0x1

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, p0, LR1/j;->b:I

    sget-object v3, LX1/j;->a:LX1/j;

    iget-object v4, p0, LR1/j;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    if-eqz v2, :cond_1

    if-ne v2, v0, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, v4, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->C:LX1/g;

    invoke-virtual {p1}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LI1/t;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    iget-object v2, p0, LR1/j;->d:LI1/j;

    iget-wide v6, v2, LI1/j;->a:J

    sget-object v5, LI1/j;->g:Ljava/util/List;

    const-string v5, "category"

    iget-object v8, v2, LI1/j;->b:Ljava/lang/String;

    invoke-static {v5, v8}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v5, "key"

    iget-object v9, v2, LI1/j;->c:Ljava/lang/String;

    invoke-static {v5, v9}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v11, p0, LR1/j;->e:Ljava/lang/String;

    const-string v2, "value"

    invoke-static {v2, v11}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v2, LI1/j;

    move-object v5, v2

    move-object v10, v11

    invoke-direct/range {v5 .. v13}, LI1/j;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    iput v0, p0, LR1/j;->b:I

    iget-object p1, p1, LI1/t;->a:LI1/g;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, LI1/f;

    invoke-direct {v5, p1, v2, v0}, LI1/f;-><init>(LI1/g;Ljava/lang/Object;I)V

    iget-object p1, p1, LI1/g;->c:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/data/memory/MemoryDatabase_Impl;

    invoke-static {p1, v0, v5, p0}, Landroidx/room/CoroutinesRoom;->execute(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v3

    :goto_0
    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    const-string p1, "Memory updated"

    const/4 v0, 0x0

    invoke-static {v4, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-object v3
.end method
