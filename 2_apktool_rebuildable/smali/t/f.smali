.class public final Lt/f;
.super LK2/l;
.source "SourceFile"


# virtual methods
.method public final d(Lt/h;Lt/d;)Z
    .locals 2

    sget-object v0, Lt/d;->b:Lt/d;

    monitor-enter p1

    :try_start_0
    iget-object v1, p1, Lt/h;->b:Lt/d;

    if-ne v1, p2, :cond_0

    iput-object v0, p1, Lt/h;->b:Lt/d;

    monitor-exit p1

    const/4 p1, 0x1

    return p1

    :catchall_0
    move-exception p2

    goto :goto_0

    :cond_0
    monitor-exit p1

    const/4 p1, 0x0

    return p1

    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public final e(Lt/h;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    monitor-enter p1

    :try_start_0
    iget-object v0, p1, Lt/h;->a:Ljava/lang/Object;

    if-ne v0, p2, :cond_0

    iput-object p3, p1, Lt/h;->a:Ljava/lang/Object;

    monitor-exit p1

    const/4 p1, 0x1

    return p1

    :catchall_0
    move-exception p2

    goto :goto_0

    :cond_0
    monitor-exit p1

    const/4 p1, 0x0

    return p1

    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public final f(Lt/h;Lt/g;Lt/g;)Z
    .locals 1

    monitor-enter p1

    :try_start_0
    iget-object v0, p1, Lt/h;->c:Lt/g;

    if-ne v0, p2, :cond_0

    iput-object p3, p1, Lt/h;->c:Lt/g;

    monitor-exit p1

    const/4 p1, 0x1

    return p1

    :catchall_0
    move-exception p2

    goto :goto_0

    :cond_0
    monitor-exit p1

    const/4 p1, 0x0

    return p1

    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public final v0(Lt/g;Lt/g;)V
    .locals 0

    iput-object p2, p1, Lt/g;->b:Lt/g;

    return-void
.end method

.method public final w0(Lt/g;Ljava/lang/Thread;)V
    .locals 0

    iput-object p2, p1, Lt/g;->a:Ljava/lang/Thread;

    return-void
.end method
