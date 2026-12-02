.class public final LI2/d;
.super LI2/b;
.source "SourceFile"


# instance fields
.field public final e:LC2/p;

.field public f:J

.field public g:Z

.field public final synthetic h:LG2/p;


# direct methods
.method public constructor <init>(LG2/p;LC2/p;)V
    .locals 1

    const-string v0, "url"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p1, p0, LI2/d;->h:LG2/p;

    invoke-direct {p0, p1}, LI2/b;-><init>(LG2/p;)V

    iput-object p2, p0, LI2/d;->e:LC2/p;

    const-wide/16 p1, -0x1

    iput-wide p1, p0, LI2/d;->f:J

    const/4 p1, 0x1

    iput-boolean p1, p0, LI2/d;->g:Z

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1

    iget-boolean v0, p0, LI2/b;->c:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-boolean v0, p0, LI2/d;->g:Z

    if-eqz v0, :cond_1

    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {p0, v0}, LD2/c;->h(LQ2/x;Ljava/util/concurrent/TimeUnit;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LI2/d;->h:LG2/p;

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
    .locals 8

    const-string p2, "sink"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean p2, p0, LI2/b;->c:Z

    if-nez p2, :cond_8

    iget-boolean p2, p0, LI2/d;->g:Z

    const-wide/16 v0, -0x1

    if-nez p2, :cond_0

    return-wide v0

    :cond_0
    iget-wide p2, p0, LI2/d;->f:J

    const-wide/16 v2, 0x0

    cmp-long v4, p2, v2

    iget-object v5, p0, LI2/d;->h:LG2/p;

    if-eqz v4, :cond_1

    cmp-long v4, p2, v0

    if-nez v4, :cond_5

    :cond_1
    const-string v4, "expected chunk size and optional extensions but was \""

    cmp-long p2, p2, v0

    if-eqz p2, :cond_2

    iget-object p2, v5, LG2/p;->d:Ljava/lang/Object;

    check-cast p2, LQ2/r;

    const-wide v6, 0x7fffffffffffffffL

    invoke-virtual {p2, v6, v7}, LQ2/r;->p(J)Ljava/lang/String;

    :cond_2
    :try_start_0
    iget-object p2, v5, LG2/p;->d:Ljava/lang/Object;

    check-cast p2, LQ2/r;

    invoke-virtual {p2}, LQ2/r;->l()J

    move-result-wide p2

    iput-wide p2, p0, LI2/d;->f:J

    iget-object p2, v5, LG2/p;->d:Ljava/lang/Object;

    check-cast p2, LQ2/r;

    const-wide v6, 0x7fffffffffffffffL

    invoke-virtual {p2, v6, v7}, LQ2/r;->p(J)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    iget-wide v6, p0, LI2/d;->f:J

    cmp-long p3, v6, v2

    if-ltz p3, :cond_7

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p3

    const/4 v6, 0x0

    if-lez p3, :cond_3

    const-string p3, ";"

    invoke-static {p2, p3, v6}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p3
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p3, :cond_7

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_3
    :goto_0
    iget-wide p2, p0, LI2/d;->f:J

    cmp-long p2, p2, v2

    if-nez p2, :cond_4

    iput-boolean v6, p0, LI2/d;->g:Z

    iget-object p2, v5, LG2/p;->f:Ljava/lang/Object;

    check-cast p2, LI2/a;

    invoke-virtual {p2}, LI2/a;->f()LC2/n;

    move-result-object p2

    iput-object p2, v5, LG2/p;->g:Ljava/lang/Object;

    iget-object p2, v5, LG2/p;->b:Ljava/lang/Object;

    check-cast p2, LC2/t;

    invoke-static {p2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p3, v5, LG2/p;->g:Ljava/lang/Object;

    check-cast p3, LC2/n;

    invoke-static {p3}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p2, p2, LC2/t;->k:LC2/b;

    iget-object v2, p0, LI2/d;->e:LC2/p;

    invoke-static {p2, v2, p3}, LH2/f;->b(LC2/b;LC2/p;LC2/n;)V

    invoke-virtual {p0}, LI2/b;->a()V

    :cond_4
    iget-boolean p2, p0, LI2/d;->g:Z

    if-nez p2, :cond_5

    return-wide v0

    :cond_5
    iget-wide p2, p0, LI2/d;->f:J

    const-wide/16 v2, 0x2000

    invoke-static {v2, v3, p2, p3}, Ljava/lang/Math;->min(JJ)J

    move-result-wide p2

    invoke-super {p0, p1, p2, p3}, LI2/b;->e(LQ2/h;J)J

    move-result-wide p1

    cmp-long p3, p1, v0

    if-eqz p3, :cond_6

    iget-wide v0, p0, LI2/d;->f:J

    sub-long/2addr v0, p1

    iput-wide v0, p0, LI2/d;->f:J

    return-wide p1

    :cond_6
    iget-object p1, v5, LG2/p;->c:Ljava/lang/Object;

    check-cast p1, LG2/m;

    invoke-virtual {p1}, LG2/m;->k()V

    new-instance p1, Ljava/net/ProtocolException;

    const-string p2, "unexpected end of stream"

    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LI2/b;->a()V

    throw p1

    :cond_7
    :try_start_1
    new-instance p1, Ljava/net/ProtocolException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v0, p0, LI2/d;->f:J

    invoke-virtual {p3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p2, 0x22

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    :goto_1
    new-instance p2, Ljava/net/ProtocolException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
