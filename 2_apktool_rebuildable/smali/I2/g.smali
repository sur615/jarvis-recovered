.class public final LI2/g;
.super LI2/b;
.source "SourceFile"


# instance fields
.field public e:Z


# virtual methods
.method public final close()V
    .locals 1

    iget-boolean v0, p0, LI2/b;->c:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-boolean v0, p0, LI2/g;->e:Z

    if-nez v0, :cond_1

    invoke-virtual {p0}, LI2/b;->a()V

    :cond_1
    const/4 v0, 0x1

    iput-boolean v0, p0, LI2/b;->c:Z

    return-void
.end method

.method public final e(LQ2/h;J)J
    .locals 2

    const-string p2, "sink"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean p2, p0, LI2/b;->c:Z

    if-nez p2, :cond_2

    iget-boolean p2, p0, LI2/g;->e:Z

    const-wide/16 v0, -0x1

    if-eqz p2, :cond_0

    return-wide v0

    :cond_0
    const-wide/16 p2, 0x2000

    invoke-super {p0, p1, p2, p3}, LI2/b;->e(LQ2/h;J)J

    move-result-wide p1

    cmp-long p3, p1, v0

    if-nez p3, :cond_1

    const/4 p1, 0x1

    iput-boolean p1, p0, LI2/g;->e:Z

    invoke-virtual {p0}, LI2/b;->a()V

    return-wide v0

    :cond_1
    return-wide p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
