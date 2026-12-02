.class public final LG2/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:LE2/c;

.field public volatile c:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic d:LG2/j;


# direct methods
.method public constructor <init>(LG2/j;LE2/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG2/g;->d:LG2/j;

    iput-object p2, p0, LG2/g;->b:LE2/c;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object p1, p0, LG2/g;->c:Ljava/util/concurrent/atomic/AtomicInteger;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    const-string v0, "Callback failure for "

    const-string v1, "canceled due to "

    iget-object v2, p0, LG2/g;->d:LG2/j;

    iget-object v2, v2, LG2/j;->c:LI1/g;

    iget-object v2, v2, LI1/g;->c:Ljava/lang/Object;

    check-cast v2, LC2/p;

    invoke-virtual {v2}, LC2/p;->f()Ljava/lang/String;

    move-result-object v2

    const-string v3, "OkHttp "

    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LG2/g;->d:LG2/j;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v2}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    :try_start_0
    iget-object v2, v3, LG2/j;->f:LG2/i;

    invoke-virtual {v2}, LQ2/f;->i()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, 0x0

    const/4 v6, 0x0

    :try_start_1
    invoke-virtual {v3}, LG2/j;->g()LC2/w;

    move-result-object v6
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    const/4 v7, 0x1

    :try_start_2
    iget-object v8, p0, LG2/g;->b:LE2/c;

    invoke-virtual {v8, v3, v6}, LE2/c;->G(LG2/j;LC2/w;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    iget-object v0, v3, LG2/j;->b:LC2/t;

    iget-object v0, v0, LC2/t;->b:LB/j;

    :goto_0
    invoke-virtual {v0, p0}, LB/j;->m(LG2/g;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_5

    :catchall_0
    move-exception v0

    goto :goto_7

    :catchall_1
    move-exception v0

    move v6, v7

    goto :goto_1

    :catch_0
    move-exception v1

    move v6, v7

    goto :goto_3

    :catchall_2
    move-exception v0

    :goto_1
    :try_start_4
    invoke-virtual {v3}, LG2/j;->d()V

    if-nez v6, :cond_0

    new-instance v6, Ljava/io/IOException;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v6, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    invoke-static {v6, v0}, LK2/l;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    iget-object v1, p0, LG2/g;->b:LE2/c;

    iget-object v1, v1, LE2/c;->d:Ljava/lang/Object;

    check-cast v1, LP2/f;

    invoke-virtual {v1, v6, v2}, LP2/f;->c(Ljava/lang/Exception;LC2/w;)V

    goto :goto_2

    :catchall_3
    move-exception v0

    goto :goto_6

    :cond_0
    :goto_2
    throw v0

    :catch_1
    move-exception v1

    :goto_3
    if-eqz v6, :cond_1

    sget-object v2, LK2/n;->a:LK2/n;

    sget-object v2, LK2/n;->a:LK2/n;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v3}, LG2/j;->a(LG2/j;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x4

    invoke-static {v0, v2, v1}, LK2/n;->i(Ljava/lang/String;ILjava/lang/Throwable;)V

    goto :goto_4

    :cond_1
    iget-object v0, p0, LG2/g;->b:LE2/c;

    iget-object v0, v0, LE2/c;->d:Ljava/lang/Object;

    check-cast v0, LP2/f;

    invoke-virtual {v0, v1, v2}, LP2/f;->c(Ljava/lang/Exception;LC2/w;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :goto_4
    :try_start_5
    iget-object v0, v3, LG2/j;->b:LC2/t;

    iget-object v0, v0, LC2/t;->b:LB/j;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_0

    :goto_5
    invoke-virtual {v4, v5}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    return-void

    :goto_6
    :try_start_6
    iget-object v1, v3, LG2/j;->b:LC2/t;

    iget-object v1, v1, LC2/t;->b:LB/j;

    invoke-virtual {v1, p0}, LB/j;->m(LG2/g;)V

    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :goto_7
    invoke-virtual {v4, v5}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    throw v0
.end method
