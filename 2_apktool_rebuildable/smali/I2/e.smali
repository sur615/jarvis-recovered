.class public final LI2/e;
.super LI2/b;
.source "SourceFile"


# instance fields
.field public e:J

.field public final synthetic f:LG2/p;


# direct methods
.method public constructor <init>(LG2/p;J)V
    .locals 2

    iput-object p1, p0, LI2/e;->f:LG2/p;

    invoke-direct {p0, p1}, LI2/b;-><init>(LG2/p;)V

    iput-wide p2, p0, LI2/e;->e:J

    const-wide/16 v0, 0x0

    cmp-long p1, p2, v0

    if-nez p1, :cond_0

    invoke-virtual {p0}, LI2/b;->a()V

    :cond_0
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 4

    iget-boolean v0, p0, LI2/b;->c:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-wide v0, p0, LI2/e;->e:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_1

    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {p0, v0}, LD2/c;->h(LQ2/x;Ljava/util/concurrent/TimeUnit;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LI2/e;->f:LG2/p;

    iget-object v0, v0, LG2/p;->c:Ljava/lang/Object;

    check-cast v0, LG2/m;

    invoke-virtual {v0}, LG2/m;->k()V

    invoke-virtual {p0}, LI2/b;->a()V

    :cond_1
    const/4 v0, 0x1

    iput-boolean v0, p0, LI2/b;->c:Z

    return-void
.end method

.method public final e(LQ2/h;J)J
    .locals 7

    const-string p2, "sink"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean p2, p0, LI2/b;->c:Z

    if-nez p2, :cond_3

    iget-wide p2, p0, LI2/e;->e:J

    const-wide/16 v0, 0x0

    cmp-long v2, p2, v0

    const-wide/16 v3, -0x1

    if-nez v2, :cond_0

    return-wide v3

    :cond_0
    const-wide/16 v5, 0x2000

    invoke-static {p2, p3, v5, v6}, Ljava/lang/Math;->min(JJ)J

    move-result-wide p2

    invoke-super {p0, p1, p2, p3}, LI2/b;->e(LQ2/h;J)J

    move-result-wide p1

    cmp-long p3, p1, v3

    if-eqz p3, :cond_2

    iget-wide v2, p0, LI2/e;->e:J

    sub-long/2addr v2, p1

    iput-wide v2, p0, LI2/e;->e:J

    cmp-long p3, v2, v0

    if-nez p3, :cond_1

    invoke-virtual {p0}, LI2/b;->a()V

    :cond_1
    return-wide p1

    :cond_2
    iget-object p1, p0, LI2/e;->f:LG2/p;

    iget-object p1, p1, LG2/p;->c:Ljava/lang/Object;

    check-cast p1, LG2/m;

    invoke-virtual {p1}, LG2/m;->k()V

    new-instance p1, Ljava/net/ProtocolException;

    const-string p2, "unexpected end of stream"

    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LI2/b;->a()V

    throw p1

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
