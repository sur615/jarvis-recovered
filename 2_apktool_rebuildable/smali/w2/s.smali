.class public final Lw2/s;
.super Lx2/d;
.source "SourceFile"


# instance fields
.field public a:J

.field public b:Lt2/g;


# virtual methods
.method public final a(Lx2/b;)Z
    .locals 4

    check-cast p1, Lw2/q;

    iget-wide v0, p0, Lw2/s;->a:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-ltz v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    iget-wide v0, p1, Lw2/q;->i:J

    iget-wide v2, p1, Lw2/q;->j:J

    cmp-long v2, v0, v2

    if-gez v2, :cond_1

    iput-wide v0, p1, Lw2/q;->j:J

    :cond_1
    iput-wide v0, p0, Lw2/s;->a:J

    const/4 p1, 0x1

    :goto_0
    return p1
.end method

.method public final b(Lx2/b;)[Lb2/d;
    .locals 4

    check-cast p1, Lw2/q;

    iget-wide v0, p0, Lw2/s;->a:J

    const-wide/16 v2, -0x1

    iput-wide v2, p0, Lw2/s;->a:J

    const/4 v2, 0x0

    iput-object v2, p0, Lw2/s;->b:Lt2/g;

    invoke-virtual {p1, v0, v1}, Lw2/q;->s(J)[Lb2/d;

    move-result-object p1

    return-object p1
.end method
