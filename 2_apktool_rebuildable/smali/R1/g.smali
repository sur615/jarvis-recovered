.class public final LR1/g;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LR1/g;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LR1/g;

    iget-object v0, p0, LR1/g;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    invoke-direct {p1, v0, p2}, LR1/g;-><init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LR1/g;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LR1/g;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LR1/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LR1/g;->b:I

    sget-object v2, LX1/j;->a:LX1/j;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LR1/g;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    iget-object v1, p1, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->C:LX1/g;

    invoke-virtual {v1}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LI1/t;

    iget-object v1, v1, LI1/t;->a:LI1/g;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "SELECT * FROM memories ORDER BY timestamp DESC"

    const/4 v9, 0x0

    invoke-static {v4, v9}, Landroidx/room/RoomSQLiteQuery;->acquire(Ljava/lang/String;I)Landroidx/room/RoomSQLiteQuery;

    move-result-object v4

    const-string v5, "memories"

    filled-new-array {v5}, [Ljava/lang/String;

    move-result-object v5

    new-instance v6, LI1/b;

    const/4 v7, 0x0

    invoke-direct {v6, v1, v4, v7}, LI1/b;-><init>(LI1/g;Landroidx/room/RoomSQLiteQuery;I)V

    iget-object v1, v1, LI1/g;->c:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/data/memory/MemoryDatabase_Impl;

    invoke-static {v1, v9, v5, v6}, Landroidx/room/CoroutinesRoom;->createFlow(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Lw2/d;

    move-result-object v7

    new-instance v1, LR1/f;

    const/4 v4, 0x0

    invoke-direct {v1, p1, v4}, LR1/f;-><init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;Lb2/d;)V

    iput v3, p0, LR1/g;->b:I

    sget p1, Lw2/h;->a:I

    new-instance v6, Lw2/g;

    invoke-direct {v6, v1, v4}, Lw2/g;-><init>(LR1/f;Lb2/d;)V

    sget-object v8, Lb2/j;->b:Lb2/j;

    sget-object v10, Lv2/a;->b:Lv2/a;

    invoke-virtual {v8, v8}, Lb2/j;->plus(Lb2/i;)Lb2/i;

    invoke-static {v8, v8}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    new-instance p1, Lx2/l;

    move-object v5, p1

    invoke-direct/range {v5 .. v10}, Lx2/l;-><init>(Lw2/g;Lw2/d;Lb2/i;ILv2/a;)V

    sget-object v1, Lx2/u;->b:Lx2/u;

    invoke-virtual {p1, v1, p0}, Lx2/l;->h(Lw2/e;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    move-object p1, v2

    :goto_1
    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_2
    return-object v2
.end method
