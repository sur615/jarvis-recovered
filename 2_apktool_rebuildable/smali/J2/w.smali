.class public final LJ2/w;
.super LQ2/f;
.source "SourceFile"


# instance fields
.field public final synthetic m:LJ2/x;


# direct methods
.method public constructor <init>(LJ2/x;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ2/w;->m:LJ2/x;

    return-void
.end method


# virtual methods
.method public final k()V
    .locals 6

    iget-object v0, p0, LJ2/w;->m:LJ2/x;

    const/16 v1, 0x9

    invoke-virtual {v0, v1}, LJ2/x;->e(I)V

    iget-object v0, p0, LJ2/w;->m:LJ2/x;

    iget-object v0, v0, LJ2/x;->b:LJ2/p;

    monitor-enter v0

    :try_start_0
    iget-wide v1, v0, LJ2/p;->p:J

    iget-wide v3, v0, LJ2/p;->o:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    cmp-long v1, v1, v3

    if-gez v1, :cond_0

    monitor-exit v0

    goto :goto_0

    :cond_0
    const-wide/16 v1, 0x1

    add-long/2addr v3, v1

    :try_start_1
    iput-wide v3, v0, LJ2/p;->o:J

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v1

    const v3, 0x3b9aca00

    int-to-long v3, v3

    add-long/2addr v1, v3

    iput-wide v1, v0, LJ2/p;->q:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    iget-object v1, v0, LJ2/p;->i:LF2/c;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, v0, LJ2/p;->d:Ljava/lang/String;

    const-string v4, " ping"

    invoke-static {v2, v3, v4}, LC1/a;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, LF2/b;

    const/4 v4, 0x2

    invoke-direct {v3, v2, v0, v4}, LF2/b;-><init>(Ljava/lang/String;Ljava/lang/Object;I)V

    const-wide/16 v4, 0x0

    invoke-virtual {v1, v3, v4, v5}, LF2/c;->c(LF2/a;J)V

    :goto_0
    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final l()V
    .locals 2

    invoke-virtual {p0}, LQ2/f;->j()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/net/SocketTimeoutException;

    const-string v1, "timeout"

    invoke-direct {v0, v1}, Ljava/net/SocketTimeoutException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
