.class public final LG2/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# instance fields
.field public final b:LC2/t;

.field public final c:LI1/g;

.field public final d:Z

.field public final e:LG2/n;

.field public final f:LG2/i;

.field public final g:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public h:Ljava/lang/Object;

.field public i:LG2/f;

.field public j:LG2/m;

.field public k:Z

.field public l:LG2/e;

.field public m:Z

.field public n:Z

.field public o:Z

.field public volatile p:Z

.field public volatile q:LG2/e;

.field public volatile r:LG2/m;


# direct methods
.method public constructor <init>(LC2/t;LI1/g;Z)V
    .locals 1

    const-string v0, "client"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG2/j;->b:LC2/t;

    iput-object p2, p0, LG2/j;->c:LI1/g;

    iput-boolean p3, p0, LG2/j;->d:Z

    iget-object p2, p1, LC2/t;->c:LB/a;

    iget-object p2, p2, LB/a;->c:Ljava/lang/Object;

    check-cast p2, LG2/n;

    iput-object p2, p0, LG2/j;->e:LG2/n;

    iget-object p1, p1, LC2/t;->f:LD2/a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, LG2/i;

    invoke-direct {p1, p0}, LG2/i;-><init>(LG2/j;)V

    const/4 p2, 0x0

    int-to-long p2, p2

    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p1, p2, p3, v0}, LQ2/z;->g(JLjava/util/concurrent/TimeUnit;)LQ2/z;

    iput-object p1, p0, LG2/j;->f:LG2/i;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object p1, p0, LG2/j;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p1, 0x1

    iput-boolean p1, p0, LG2/j;->o:Z

    return-void
.end method

.method public static final a(LG2/j;)Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-boolean v1, p0, LG2/j;->p:Z

    if-eqz v1, :cond_0

    const-string v1, "canceled "

    goto :goto_0

    :cond_0
    const-string v1, ""

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LG2/j;->d:Z

    if-eqz v1, :cond_1

    const-string v1, "web socket"

    goto :goto_1

    :cond_1
    const-string v1, "call"

    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " to "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p0, LG2/j;->c:LI1/g;

    iget-object p0, p0, LI1/g;->c:Ljava/lang/Object;

    check-cast p0, LC2/p;

    invoke-virtual {p0}, LC2/p;->f()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final b(LG2/m;)V
    .locals 2

    sget-object v0, LD2/c;->a:[B

    iget-object v0, p0, LG2/j;->j:LG2/m;

    if-nez v0, :cond_0

    iput-object p1, p0, LG2/j;->j:LG2/m;

    iget-object p1, p1, LG2/m;->p:Ljava/util/ArrayList;

    new-instance v0, LG2/h;

    iget-object v1, p0, LG2/j;->h:Ljava/lang/Object;

    invoke-direct {v0, p0, v1}, LG2/h;-><init>(LG2/j;Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Check failed."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final c(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 2

    sget-object v0, LD2/c;->a:[B

    iget-object v0, p0, LG2/j;->j:LG2/m;

    if-eqz v0, :cond_2

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0}, LG2/j;->j()Ljava/net/Socket;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    iget-object v0, p0, LG2/j;->j:LG2/m;

    if-nez v0, :cond_0

    if-eqz v1, :cond_2

    invoke-static {v1}, LD2/c;->d(Ljava/net/Socket;)V

    goto :goto_0

    :cond_0
    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    const-string p1, "Check failed."

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    :cond_2
    :goto_0
    iget-boolean v0, p0, LG2/j;->k:Z

    if-eqz v0, :cond_3

    :goto_1
    move-object v0, p1

    goto :goto_2

    :cond_3
    iget-object v0, p0, LG2/j;->f:LG2/i;

    invoke-virtual {v0}, LQ2/f;->j()Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_1

    :cond_4
    new-instance v0, Ljava/io/InterruptedIOException;

    const-string v1, "timeout"

    invoke-direct {v0, v1}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    if-eqz p1, :cond_5

    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    :cond_5
    :goto_2
    if-eqz p1, :cond_6

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    :cond_6
    return-object v0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 4

    new-instance v0, LG2/j;

    iget-object v1, p0, LG2/j;->c:LI1/g;

    iget-object v2, p0, LG2/j;->b:LC2/t;

    iget-boolean v3, p0, LG2/j;->d:Z

    invoke-direct {v0, v2, v1, v3}, LG2/j;-><init>(LC2/t;LI1/g;Z)V

    return-object v0
.end method

.method public final d()V
    .locals 1

    iget-boolean v0, p0, LG2/j;->p:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LG2/j;->p:Z

    iget-object v0, p0, LG2/j;->q:LG2/e;

    if-eqz v0, :cond_1

    iget-object v0, v0, LG2/e;->c:LH2/e;

    invoke-interface {v0}, LH2/e;->cancel()V

    :cond_1
    iget-object v0, p0, LG2/j;->r:LG2/m;

    if-eqz v0, :cond_2

    iget-object v0, v0, LG2/m;->c:Ljava/net/Socket;

    if-eqz v0, :cond_2

    invoke-static {v0}, LD2/c;->d(Ljava/net/Socket;)V

    :cond_2
    return-void
.end method

.method public final e()LC2/w;
    .locals 3

    iget-object v0, p0, LG2/j;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LG2/j;->f:LG2/i;

    invoke-virtual {v0}, LQ2/f;->i()V

    sget-object v0, LK2/n;->a:LK2/n;

    sget-object v0, LK2/n;->a:LK2/n;

    invoke-virtual {v0}, LK2/n;->g()Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, LG2/j;->h:Ljava/lang/Object;

    :try_start_0
    iget-object v0, p0, LG2/j;->b:LC2/t;

    iget-object v0, v0, LC2/t;->b:LB/j;

    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v1, v0, LB/j;->e:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayDeque;

    invoke-virtual {v1, p0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit v0

    invoke-virtual {p0}, LG2/j;->g()LC2/w;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    iget-object v1, p0, LG2/j;->b:LC2/t;

    iget-object v1, v1, LC2/t;->b:LB/j;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v1, LB/j;->e:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayDeque;

    invoke-virtual {v1, v2, p0}, LB/j;->k(Ljava/util/ArrayDeque;Ljava/lang/Object;)V

    return-object v0

    :catchall_0
    move-exception v0

    goto :goto_0

    :catchall_1
    move-exception v1

    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_0
    iget-object v1, p0, LG2/j;->b:LC2/t;

    iget-object v1, v1, LC2/t;->b:LB/j;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v1, LB/j;->e:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayDeque;

    invoke-virtual {v1, v2, p0}, LB/j;->k(Ljava/util/ArrayDeque;Ljava/lang/Object;)V

    throw v0

    :cond_0
    const-string v0, "Already Executed"

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final f(Z)V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LG2/j;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_1

    monitor-exit p0

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    iget-object p1, p0, LG2/j;->q:LG2/e;

    if-eqz p1, :cond_0

    iget-object v1, p1, LG2/e;->c:LH2/e;

    invoke-interface {v1}, LH2/e;->cancel()V

    const/4 v1, 0x1

    iget-object v2, p1, LG2/e;->a:LG2/j;

    invoke-virtual {v2, p1, v1, v1, v0}, LG2/j;->h(LG2/e;ZZLjava/io/IOException;)Ljava/io/IOException;

    :cond_0
    iput-object v0, p0, LG2/j;->l:LG2/e;

    return-void

    :cond_1
    :try_start_1
    const-string p1, "released"

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final g()LC2/w;
    .locals 11

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iget-object v0, p0, LG2/j;->b:LC2/t;

    iget-object v0, v0, LC2/t;->d:Ljava/util/List;

    invoke-static {v2, v0}, LY1/o;->l0(Ljava/util/Collection;Ljava/lang/Iterable;)V

    new-instance v0, LH2/a;

    iget-object v1, p0, LG2/j;->b:LC2/t;

    invoke-direct {v0, v1}, LH2/a;-><init>(LC2/t;)V

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, LH2/a;

    iget-object v1, p0, LG2/j;->b:LC2/t;

    iget-object v1, v1, LC2/t;->k:LC2/b;

    invoke-direct {v0, v1}, LH2/a;-><init>(LC2/b;)V

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, LE2/b;

    iget-object v1, p0, LG2/j;->b:LC2/t;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v0, LG2/a;->a:LG2/a;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-boolean v0, p0, LG2/j;->d:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LG2/j;->b:LC2/t;

    iget-object v0, v0, LC2/t;->e:Ljava/util/List;

    invoke-static {v2, v0}, LY1/o;->l0(Ljava/util/Collection;Ljava/lang/Iterable;)V

    :cond_0
    new-instance v0, LH2/b;

    iget-boolean v1, p0, LG2/j;->d:Z

    invoke-direct {v0, v1}, LH2/b;-><init>(Z)V

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v9, LH2/g;

    iget-object v5, p0, LG2/j;->c:LI1/g;

    iget-object v0, p0, LG2/j;->b:LC2/t;

    iget v6, v0, LC2/t;->w:I

    iget v7, v0, LC2/t;->x:I

    iget v8, v0, LC2/t;->y:I

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, v9

    move-object v1, p0

    invoke-direct/range {v0 .. v8}, LH2/g;-><init>(LG2/j;Ljava/util/ArrayList;ILG2/e;LI1/g;III)V

    const/4 v0, 0x0

    const/4 v1, 0x0

    :try_start_0
    iget-object v2, p0, LG2/j;->c:LI1/g;

    invoke-virtual {v9, v2}, LH2/g;->b(LI1/g;)LC2/w;

    move-result-object v2

    iget-boolean v3, p0, LG2/j;->p:Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v3, :cond_1

    invoke-virtual {p0, v0}, LG2/j;->i(Ljava/io/IOException;)Ljava/io/IOException;

    return-object v2

    :cond_1
    :try_start_1
    invoke-static {v2}, LD2/c;->c(Ljava/io/Closeable;)V

    new-instance v2, Ljava/io/IOException;

    const-string v3, "Canceled"

    invoke-direct {v2, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception v2

    goto :goto_0

    :catch_0
    move-exception v1

    const/4 v2, 0x1

    :try_start_2
    invoke-virtual {p0, v1}, LG2/j;->i(Ljava/io/IOException;)Ljava/io/IOException;

    move-result-object v1

    const-string v3, "null cannot be cast to non-null type kotlin.Throwable"

    invoke-static {v3, v1}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception v1

    move v10, v2

    move-object v2, v1

    move v1, v10

    :goto_0
    if-nez v1, :cond_2

    invoke-virtual {p0, v0}, LG2/j;->i(Ljava/io/IOException;)Ljava/io/IOException;

    :cond_2
    throw v2
.end method

.method public final h(LG2/e;ZZLjava/io/IOException;)Ljava/io/IOException;
    .locals 2

    const-string v0, "exchange"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LG2/j;->q:LG2/e;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    return-object p4

    :cond_0
    monitor-enter p0

    const/4 p1, 0x1

    const/4 v0, 0x0

    if-eqz p2, :cond_1

    :try_start_0
    iget-boolean v1, p0, LG2/j;->m:Z

    if-nez v1, :cond_2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_0
    if-eqz p3, :cond_7

    iget-boolean v1, p0, LG2/j;->n:Z

    if-eqz v1, :cond_7

    :cond_2
    if-eqz p2, :cond_3

    iput-boolean v0, p0, LG2/j;->m:Z

    :cond_3
    if-eqz p3, :cond_4

    iput-boolean v0, p0, LG2/j;->n:Z

    :cond_4
    iget-boolean p2, p0, LG2/j;->m:Z

    if-nez p2, :cond_5

    iget-boolean p3, p0, LG2/j;->n:Z

    if-nez p3, :cond_5

    move p3, p1

    goto :goto_1

    :cond_5
    move p3, v0

    :goto_1
    if-nez p2, :cond_6

    iget-boolean p2, p0, LG2/j;->n:Z

    if-nez p2, :cond_6

    iget-boolean p2, p0, LG2/j;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p2, :cond_6

    move v0, p1

    :cond_6
    move p2, v0

    move v0, p3

    goto :goto_3

    :goto_2
    monitor-exit p0

    throw p1

    :cond_7
    move p2, v0

    :goto_3
    monitor-exit p0

    if-eqz v0, :cond_8

    const/4 p3, 0x0

    iput-object p3, p0, LG2/j;->q:LG2/e;

    iget-object p3, p0, LG2/j;->j:LG2/m;

    if-eqz p3, :cond_8

    monitor-enter p3

    :try_start_1
    iget v0, p3, LG2/m;->m:I

    add-int/2addr v0, p1

    iput v0, p3, LG2/m;->m:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit p3

    goto :goto_4

    :catchall_1
    move-exception p1

    :try_start_2
    monitor-exit p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1

    :cond_8
    :goto_4
    if-eqz p2, :cond_9

    invoke-virtual {p0, p4}, LG2/j;->c(Ljava/io/IOException;)Ljava/io/IOException;

    move-result-object p1

    return-object p1

    :cond_9
    return-object p4
.end method

.method public final i(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LG2/j;->o:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iput-boolean v1, p0, LG2/j;->o:Z

    iget-boolean v0, p0, LG2/j;->m:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, LG2/j;->n:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    if-eqz v1, :cond_1

    invoke-virtual {p0, p1}, LG2/j;->c(Ljava/io/IOException;)Ljava/io/IOException;

    move-result-object p1

    :cond_1
    return-object p1

    :goto_1
    monitor-exit p0

    throw p1
.end method

.method public final j()Ljava/net/Socket;
    .locals 7

    const/4 v0, 0x1

    iget-object v1, p0, LG2/j;->j:LG2/m;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    sget-object v2, LD2/c;->a:[B

    iget-object v2, v1, LG2/m;->p:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const/4 v4, 0x0

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v6, -0x1

    if-eqz v5, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/ref/Reference;

    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5, p0}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_1

    :cond_0
    add-int/2addr v4, v0

    goto :goto_0

    :cond_1
    move v4, v6

    :goto_1
    if-eq v4, v6, :cond_5

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    const/4 v3, 0x0

    iput-object v3, p0, LG2/j;->j:LG2/m;

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v4

    iput-wide v4, v1, LG2/m;->q:J

    iget-object v2, p0, LG2/j;->e:LG2/n;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LD2/c;->a:[B

    iget-boolean v4, v1, LG2/m;->j:Z

    iget-object v5, v2, LG2/n;->b:LF2/c;

    if-nez v4, :cond_2

    const-wide/16 v0, 0x0

    iget-object v2, v2, LG2/n;->c:LF2/b;

    invoke-virtual {v5, v2, v0, v1}, LF2/c;->c(LF2/a;J)V

    goto :goto_2

    :cond_2
    iput-boolean v0, v1, LG2/m;->j:Z

    iget-object v0, v2, LG2/n;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {v5}, LF2/c;->a()V

    :cond_3
    iget-object v0, v1, LG2/m;->d:Ljava/net/Socket;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    return-object v0

    :cond_4
    :goto_2
    return-object v3

    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Check failed."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
