.class public abstract Lt2/M;
.super Lt2/r;
.source "SourceFile"


# static fields
.field public static final synthetic g:I


# instance fields
.field public d:J

.field public e:Z

.field public f:LY1/g;


# virtual methods
.method public final n(Z)V
    .locals 4

    iget-wide v0, p0, Lt2/M;->d:J

    if-eqz p1, :cond_0

    const-wide v2, 0x100000000L

    goto :goto_0

    :cond_0
    const-wide/16 v2, 0x1

    :goto_0
    sub-long/2addr v0, v2

    iput-wide v0, p0, Lt2/M;->d:J

    const-wide/16 v2, 0x0

    cmp-long p1, v0, v2

    if-lez p1, :cond_1

    return-void

    :cond_1
    iget-boolean p1, p0, Lt2/M;->e:Z

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Lt2/M;->v()V

    :cond_2
    return-void
.end method

.method public final o(Lt2/B;)V
    .locals 1

    iget-object v0, p0, Lt2/M;->f:LY1/g;

    if-nez v0, :cond_0

    new-instance v0, LY1/g;

    invoke-direct {v0}, LY1/g;-><init>()V

    iput-object v0, p0, Lt2/M;->f:LY1/g;

    :cond_0
    invoke-virtual {v0, p1}, LY1/g;->h(Ljava/lang/Object;)V

    return-void
.end method

.method public abstract p()Ljava/lang/Thread;
.end method

.method public final q(Z)V
    .locals 4

    iget-wide v0, p0, Lt2/M;->d:J

    if-eqz p1, :cond_0

    const-wide v2, 0x100000000L

    goto :goto_0

    :cond_0
    const-wide/16 v2, 0x1

    :goto_0
    add-long/2addr v2, v0

    iput-wide v2, p0, Lt2/M;->d:J

    if-nez p1, :cond_1

    const/4 p1, 0x1

    iput-boolean p1, p0, Lt2/M;->e:Z

    :cond_1
    return-void
.end method

.method public final r()Z
    .locals 4

    iget-wide v0, p0, Lt2/M;->d:J

    const-wide v2, 0x100000000L

    cmp-long v0, v0, v2

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public abstract s()J
.end method

.method public final t()Z
    .locals 3

    iget-object v0, p0, Lt2/M;->f:LY1/g;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {v0}, LY1/g;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, LY1/g;->p()Ljava/lang/Object;

    move-result-object v0

    :goto_0
    check-cast v0, Lt2/B;

    if-nez v0, :cond_2

    return v1

    :cond_2
    invoke-virtual {v0}, Lt2/B;->run()V

    const/4 v0, 0x1

    return v0
.end method

.method public u(JLt2/J;)V
    .locals 1

    sget-object v0, Lt2/w;->k:Lt2/w;

    invoke-virtual {v0, p1, p2, p3}, Lt2/L;->z(JLt2/J;)V

    return-void
.end method

.method public abstract v()V
.end method
