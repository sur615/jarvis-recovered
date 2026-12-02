.class public final LI1/t;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LI1/g;


# direct methods
.method public constructor <init>(LI1/g;)V
    .locals 1

    const-string v0, "memoryDao"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI1/t;->a:LI1/g;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ld2/c;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LI1/t;->a:LI1/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LI1/f;

    const/4 v2, 0x2

    invoke-direct {v1, v0, p1, v2}, LI1/f;-><init>(LI1/g;Ljava/lang/Object;I)V

    iget-object p1, v0, LI1/g;->c:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/data/memory/MemoryDatabase_Impl;

    const/4 v0, 0x1

    invoke-static {p1, v0, v1, p2}, Landroidx/room/CoroutinesRoom;->execute(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final b(Ld2/c;)Ljava/lang/Object;
    .locals 6

    iget-object v0, p0, LI1/t;->a:LI1/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "SELECT * FROM memories ORDER BY timestamp DESC"

    const/4 v2, 0x0

    invoke-static {v1, v2}, Landroidx/room/RoomSQLiteQuery;->acquire(Ljava/lang/String;I)Landroidx/room/RoomSQLiteQuery;

    move-result-object v1

    invoke-static {}, Landroidx/room/util/DBUtil;->createCancellationSignal()Landroid/os/CancellationSignal;

    move-result-object v3

    new-instance v4, LI1/b;

    const/4 v5, 0x1

    invoke-direct {v4, v0, v1, v5}, LI1/b;-><init>(LI1/g;Landroidx/room/RoomSQLiteQuery;I)V

    iget-object v0, v0, LI1/g;->c:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/data/memory/MemoryDatabase_Impl;

    invoke-static {v0, v2, v3, v4, p1}, Landroidx/room/CoroutinesRoom;->execute(Landroidx/room/RoomDatabase;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ld2/c;)Ljava/lang/Object;
    .locals 9

    invoke-static {p3}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 p3, 0x1e

    invoke-static {p3, p1}, Ls2/j;->g1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-static {p3}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p3

    :cond_0
    move-object v4, p3

    invoke-static {p4}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result p3

    if-eqz p3, :cond_1

    move-object v5, p1

    goto :goto_0

    :cond_1
    move-object v5, p4

    :goto_0
    new-instance p3, LI1/j;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    const-wide/16 v1, 0x0

    move-object v0, p3

    move-object v3, p2

    move-object v6, p1

    invoke-direct/range {v0 .. v8}, LI1/j;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    iget-object p1, p0, LI1/t;->a:LI1/g;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p2, LI1/f;

    const/4 p4, 0x0

    invoke-direct {p2, p1, p3, p4}, LI1/f;-><init>(LI1/g;Ljava/lang/Object;I)V

    iget-object p1, p1, LI1/g;->c:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/data/memory/MemoryDatabase_Impl;

    const/4 p3, 0x1

    invoke-static {p1, p3, p2, p5}, Landroidx/room/CoroutinesRoom;->execute(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
