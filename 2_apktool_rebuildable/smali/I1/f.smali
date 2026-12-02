.class public final LI1/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:LI1/g;


# direct methods
.method public synthetic constructor <init>(LI1/g;Ljava/lang/Object;I)V
    .locals 0

    iput p3, p0, LI1/f;->a:I

    iput-object p1, p0, LI1/f;->c:LI1/g;

    iput-object p2, p0, LI1/f;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 5

    iget v0, p0, LI1/f;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LI1/f;->c:LI1/g;

    iget-object v1, v0, LI1/g;->g:Ljava/lang/Object;

    check-cast v1, LI1/e;

    iget-object v0, v0, LI1/g;->c:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/data/memory/MemoryDatabase_Impl;

    invoke-virtual {v1}, Landroidx/room/SharedSQLiteStatement;->acquire()Lo0/j;

    move-result-object v2

    iget-object v3, p0, LI1/f;->b:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    const/4 v4, 0x1

    if-nez v3, :cond_0

    invoke-interface {v2, v4}, Lo0/h;->bindNull(I)V

    goto :goto_0

    :cond_0
    invoke-interface {v2, v4, v3}, Lo0/h;->bindString(ILjava/lang/String;)V

    :goto_0
    const/4 v4, 0x2

    if-nez v3, :cond_1

    invoke-interface {v2, v4}, Lo0/h;->bindNull(I)V

    goto :goto_1

    :cond_1
    invoke-interface {v2, v4, v3}, Lo0/h;->bindString(ILjava/lang/String;)V

    :goto_1
    const/4 v4, 0x3

    if-nez v3, :cond_2

    invoke-interface {v2, v4}, Lo0/h;->bindNull(I)V

    goto :goto_2

    :cond_2
    invoke-interface {v2, v4, v3}, Lo0/h;->bindString(ILjava/lang/String;)V

    :goto_2
    :try_start_0
    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->beginTransaction()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-interface {v2}, Lo0/j;->executeUpdateDelete()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->endTransaction()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {v1, v2}, Landroidx/room/SharedSQLiteStatement;->release(Lo0/j;)V

    return-object v3

    :catchall_0
    move-exception v0

    goto :goto_3

    :catchall_1
    move-exception v3

    :try_start_3
    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->endTransaction()V

    throw v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_3
    invoke-virtual {v1, v2}, Landroidx/room/SharedSQLiteStatement;->release(Lo0/j;)V

    throw v0

    :pswitch_0
    iget-object v0, p0, LI1/f;->c:LI1/g;

    iget-object v1, v0, LI1/g;->c:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/data/memory/MemoryDatabase_Impl;

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->beginTransaction()V

    :try_start_4
    iget-object v0, v0, LI1/g;->e:Ljava/lang/Object;

    check-cast v0, LI1/d;

    iget-object v2, p0, LI1/f;->b:Ljava/lang/Object;

    check-cast v2, LI1/j;

    invoke-virtual {v0, v2}, Landroidx/room/EntityDeletionOrUpdateAdapter;->handle(Ljava/lang/Object;)I

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->setTransactionSuccessful()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->endTransaction()V

    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :catchall_2
    move-exception v0

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->endTransaction()V

    throw v0

    :pswitch_1
    iget-object v0, p0, LI1/f;->c:LI1/g;

    iget-object v1, v0, LI1/g;->c:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/data/memory/MemoryDatabase_Impl;

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->beginTransaction()V

    :try_start_5
    iget-object v0, v0, LI1/g;->d:Ljava/lang/Object;

    check-cast v0, LI1/c;

    iget-object v2, p0, LI1/f;->b:Ljava/lang/Object;

    check-cast v2, LI1/j;

    invoke-virtual {v0, v2}, Landroidx/room/EntityInsertionAdapter;->insertAndReturnId(Ljava/lang/Object;)J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->setTransactionSuccessful()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->endTransaction()V

    return-object v0

    :catchall_3
    move-exception v0

    invoke-virtual {v1}, Landroidx/room/RoomDatabase;->endTransaction()V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
