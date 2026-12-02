.class public final LG2/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LH2/e;


# instance fields
.field public a:I

.field public final b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LC2/a;LB/a;LG2/j;)V
    .locals 1

    const-string v0, "routeDatabase"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "call"

    invoke-static {v0, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LG2/p;->b:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, LG2/p;->c:Ljava/lang/Object;

    .line 4
    iput-object p3, p0, LG2/p;->d:Ljava/lang/Object;

    .line 5
    sget-object p2, LY1/r;->b:LY1/r;

    iput-object p2, p0, LG2/p;->e:Ljava/lang/Object;

    .line 6
    iput-object p2, p0, LG2/p;->f:Ljava/lang/Object;

    .line 7
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, LG2/p;->g:Ljava/lang/Object;

    .line 8
    iget-object p2, p1, LC2/a;->h:LC2/p;

    const-string p3, "url"

    invoke-static {p3, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 9
    invoke-virtual {p2}, LC2/p;->g()Ljava/net/URI;

    move-result-object p2

    .line 10
    invoke-virtual {p2}, Ljava/net/URI;->getHost()Ljava/lang/String;

    move-result-object p3

    if-nez p3, :cond_0

    sget-object p1, Ljava/net/Proxy;->NO_PROXY:Ljava/net/Proxy;

    filled-new-array {p1}, [Ljava/net/Proxy;

    move-result-object p1

    invoke-static {p1}, LD2/c;->l([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    goto :goto_1

    .line 11
    :cond_0
    iget-object p1, p1, LC2/a;->g:Ljava/net/ProxySelector;

    invoke-virtual {p1, p2}, Ljava/net/ProxySelector;->select(Ljava/net/URI;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 12
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_1

    goto :goto_0

    .line 13
    :cond_1
    invoke-static {p1}, LD2/c;->x(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    goto :goto_1

    .line 14
    :cond_2
    :goto_0
    sget-object p1, Ljava/net/Proxy;->NO_PROXY:Ljava/net/Proxy;

    filled-new-array {p1}, [Ljava/net/Proxy;

    move-result-object p1

    invoke-static {p1}, LD2/c;->l([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    .line 15
    :goto_1
    iput-object p1, p0, LG2/p;->e:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 16
    iput p1, p0, LG2/p;->a:I

    return-void
.end method

.method public constructor <init>(LC2/t;LG2/m;LQ2/r;LQ2/q;)V
    .locals 1

    const-string v0, "connection"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "source"

    invoke-static {v0, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "sink"

    invoke-static {v0, p4}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object p1, p0, LG2/p;->b:Ljava/lang/Object;

    .line 19
    iput-object p2, p0, LG2/p;->c:Ljava/lang/Object;

    .line 20
    iput-object p3, p0, LG2/p;->d:Ljava/lang/Object;

    .line 21
    iput-object p4, p0, LG2/p;->e:Ljava/lang/Object;

    .line 22
    new-instance p1, LI2/a;

    invoke-direct {p1, p3}, LI2/a;-><init>(LQ2/r;)V

    iput-object p1, p0, LG2/p;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LF2/d;)V
    .locals 1

    const-string v0, "taskRunner"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    iput-object p1, p0, LG2/p;->b:Ljava/lang/Object;

    .line 25
    sget-object p1, LJ2/h;->a:LJ2/g;

    iput-object p1, p0, LG2/p;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(LC2/w;)J
    .locals 2

    invoke-static {p1}, LH2/f;->a(LC2/w;)Z

    move-result v0

    if-nez v0, :cond_0

    const-wide/16 v0, 0x0

    goto :goto_0

    :cond_0
    const-string v0, "Transfer-Encoding"

    invoke-static {p1, v0}, LC2/w;->a(LC2/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "chunked"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-wide/16 v0, -0x1

    goto :goto_0

    :cond_1
    invoke-static {p1}, LD2/c;->k(LC2/w;)J

    move-result-wide v0

    :goto_0
    return-wide v0
.end method

.method public b(LC2/w;)LQ2/x;
    .locals 8

    invoke-static {p1}, LH2/f;->a(LC2/w;)Z

    move-result v0

    if-nez v0, :cond_0

    const-wide/16 v0, 0x0

    invoke-virtual {p0, v0, v1}, LG2/p;->j(J)LI2/e;

    move-result-object p1

    goto :goto_0

    :cond_0
    const-string v0, "Transfer-Encoding"

    invoke-static {p1, v0}, LC2/w;->a(LC2/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "chunked"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    const-string v1, "state: "

    const/4 v2, 0x5

    const/4 v3, 0x4

    if-eqz v0, :cond_2

    iget-object p1, p1, LC2/w;->b:LI1/g;

    iget-object p1, p1, LI1/g;->c:Ljava/lang/Object;

    check-cast p1, LC2/p;

    iget v0, p0, LG2/p;->a:I

    if-ne v0, v3, :cond_1

    iput v2, p0, LG2/p;->a:I

    new-instance v0, LI2/d;

    invoke-direct {v0, p0, p1}, LI2/d;-><init>(LG2/p;LC2/p;)V

    move-object p1, v0

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v0, p0, LG2/p;->a:I

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {p1}, LD2/c;->k(LC2/w;)J

    move-result-wide v4

    const-wide/16 v6, -0x1

    cmp-long p1, v4, v6

    if-eqz p1, :cond_3

    invoke-virtual {p0, v4, v5}, LG2/p;->j(J)LI2/e;

    move-result-object p1

    goto :goto_0

    :cond_3
    iget p1, p0, LG2/p;->a:I

    if-ne p1, v3, :cond_4

    iput v2, p0, LG2/p;->a:I

    iget-object p1, p0, LG2/p;->c:Ljava/lang/Object;

    check-cast p1, LG2/m;

    invoke-virtual {p1}, LG2/m;->k()V

    new-instance p1, LI2/g;

    invoke-direct {p1, p0}, LI2/b;-><init>(LG2/p;)V

    :goto_0
    return-object p1

    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v0, p0, LG2/p;->a:I

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public c(LI1/g;J)LQ2/v;
    .locals 5

    iget-object p1, p1, LI1/g;->e:Ljava/lang/Object;

    check-cast p1, LC2/n;

    const-string v0, "Transfer-Encoding"

    invoke-virtual {p1, v0}, LC2/n;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "chunked"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    const-string v0, "state: "

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eqz p1, :cond_1

    iget p1, p0, LG2/p;->a:I

    if-ne p1, v2, :cond_0

    iput v1, p0, LG2/p;->a:I

    new-instance p1, LI2/c;

    invoke-direct {p1, p0}, LI2/c;-><init>(LG2/p;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p2, p0, LG2/p;->a:I

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_1
    const-wide/16 v3, -0x1

    cmp-long p1, p2, v3

    if-eqz p1, :cond_3

    iget p1, p0, LG2/p;->a:I

    if-ne p1, v2, :cond_2

    iput v1, p0, LG2/p;->a:I

    new-instance p1, LI2/f;

    invoke-direct {p1, p0}, LI2/f;-><init>(LG2/p;)V

    :goto_0
    return-object p1

    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p2, p0, LG2/p;->a:I

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Cannot stream a request body without chunked encoding or a known content length!"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public cancel()V
    .locals 1

    iget-object v0, p0, LG2/p;->c:Ljava/lang/Object;

    check-cast v0, LG2/m;

    iget-object v0, v0, LG2/m;->c:Ljava/net/Socket;

    if-eqz v0, :cond_0

    invoke-static {v0}, LD2/c;->d(Ljava/net/Socket;)V

    :cond_0
    return-void
.end method

.method public d()V
    .locals 1

    iget-object v0, p0, LG2/p;->e:Ljava/lang/Object;

    check-cast v0, LQ2/q;

    invoke-virtual {v0}, LQ2/q;->flush()V

    return-void
.end method

.method public e()V
    .locals 1

    iget-object v0, p0, LG2/p;->e:Ljava/lang/Object;

    check-cast v0, LQ2/q;

    invoke-virtual {v0}, LQ2/q;->flush()V

    return-void
.end method

.method public f(LI1/g;)V
    .locals 4

    iget-object v0, p0, LG2/p;->c:Ljava/lang/Object;

    check-cast v0, LG2/m;

    iget-object v0, v0, LG2/m;->b:LC2/y;

    iget-object v0, v0, LC2/y;->b:Ljava/net/Proxy;

    invoke-virtual {v0}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v0

    const-string v1, "connection.route().proxy.type()"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p1, LI1/g;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x20

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v2, p1, LI1/g;->c:Ljava/lang/Object;

    check-cast v2, LC2/p;

    iget-boolean v3, v2, LC2/p;->i:Z

    if-nez v3, :cond_0

    sget-object v3, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;

    if-ne v0, v3, :cond_0

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, LC2/p;->b()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2}, LC2/p;->d()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x3f

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_1
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_0
    const-string v0, " HTTP/1.1"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "StringBuilder().apply(builderAction).toString()"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p1, LI1/g;->e:Ljava/lang/Object;

    check-cast p1, LC2/n;

    invoke-virtual {p0, p1, v0}, LG2/p;->k(LC2/n;Ljava/lang/String;)V

    return-void
.end method

.method public g(Z)LC2/v;
    .locals 8

    iget-object v0, p0, LG2/p;->f:Ljava/lang/Object;

    check-cast v0, LI2/a;

    iget v1, p0, LG2/p;->a:I

    const/4 v2, 0x1

    const/4 v3, 0x3

    if-eq v1, v2, :cond_1

    const/4 v2, 0x2

    if-eq v1, v2, :cond_1

    if-ne v1, v3, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "state: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v0, p0, LG2/p;->a:I

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    :try_start_0
    iget-object v1, v0, LI2/a;->c:Ljava/lang/Object;

    check-cast v1, LQ2/r;

    iget-wide v4, v0, LI2/a;->b:J

    invoke-virtual {v1, v4, v5}, LQ2/r;->p(J)Ljava/lang/String;

    move-result-object v1

    iget-wide v4, v0, LI2/a;->b:J

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    int-to-long v6, v2

    sub-long/2addr v4, v6

    iput-wide v4, v0, LI2/a;->b:J

    invoke-static {v1}, La/a;->K(Ljava/lang/String;)LF/d;

    move-result-object v1
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    iget v2, v1, LF/d;->b:I

    :try_start_1
    new-instance v4, LC2/v;

    invoke-direct {v4}, LC2/v;-><init>()V

    iget-object v5, v1, LF/d;->c:Ljava/lang/Object;

    check-cast v5, LC2/u;

    iput-object v5, v4, LC2/v;->b:LC2/u;

    iput v2, v4, LC2/v;->c:I

    iget-object v1, v1, LF/d;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iput-object v1, v4, LC2/v;->d:Ljava/lang/String;

    invoke-virtual {v0}, LI2/a;->f()LC2/n;

    move-result-object v0

    invoke-virtual {v0}, LC2/n;->h()LC2/m;

    move-result-object v0

    iput-object v0, v4, LC2/v;->f:LC2/m;

    const/16 v0, 0x64

    if-eqz p1, :cond_2

    if-ne v2, v0, :cond_2

    const/4 v4, 0x0

    goto :goto_1

    :cond_2
    if-ne v2, v0, :cond_3

    iput v3, p0, LG2/p;->a:I

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_3
    const/16 p1, 0x66

    if-gt p1, v2, :cond_4

    const/16 p1, 0xc8

    if-ge v2, p1, :cond_4

    iput v3, p0, LG2/p;->a:I

    goto :goto_1

    :cond_4
    const/4 p1, 0x4

    iput p1, p0, LG2/p;->a:I
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0

    :goto_1
    return-object v4

    :goto_2
    iget-object v0, p0, LG2/p;->c:Ljava/lang/Object;

    check-cast v0, LG2/m;

    iget-object v0, v0, LG2/m;->b:LC2/y;

    iget-object v0, v0, LC2/y;->a:LC2/a;

    iget-object v0, v0, LC2/a;->h:LC2/p;

    invoke-virtual {v0}, LC2/p;->f()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/io/IOException;

    const-string v2, "unexpected end of stream on "

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method

.method public h()LG2/m;
    .locals 1

    iget-object v0, p0, LG2/p;->c:Ljava/lang/Object;

    check-cast v0, LG2/m;

    return-object v0
.end method

.method public i()Z
    .locals 2

    iget v0, p0, LG2/p;->a:I

    iget-object v1, p0, LG2/p;->e:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LG2/p;->g:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return v0
.end method

.method public j(J)LI2/e;
    .locals 2

    iget v0, p0, LG2/p;->a:I

    const/4 v1, 0x4

    if-ne v0, v1, :cond_0

    const/4 v0, 0x5

    iput v0, p0, LG2/p;->a:I

    new-instance v0, LI2/e;

    invoke-direct {v0, p0, p1, p2}, LI2/e;-><init>(LG2/p;J)V

    return-object v0

    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "state: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p2, p0, LG2/p;->a:I

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public k(LC2/n;Ljava/lang/String;)V
    .locals 4

    const-string v0, "requestLine"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget v0, p0, LG2/p;->a:I

    if-nez v0, :cond_1

    iget-object v0, p0, LG2/p;->e:Ljava/lang/Object;

    check-cast v0, LQ2/q;

    invoke-virtual {v0, p2}, LQ2/q;->i(Ljava/lang/String;)LQ2/i;

    const-string p2, "\r\n"

    invoke-virtual {v0, p2}, LQ2/q;->i(Ljava/lang/String;)LQ2/i;

    invoke-virtual {p1}, LC2/n;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    invoke-virtual {p1, v2}, LC2/n;->g(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, LQ2/q;->i(Ljava/lang/String;)LQ2/i;

    const-string v3, ": "

    invoke-virtual {v0, v3}, LQ2/q;->i(Ljava/lang/String;)LQ2/i;

    invoke-virtual {p1, v2}, LC2/n;->i(I)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3}, LQ2/i;->i(Ljava/lang/String;)LQ2/i;

    invoke-interface {v0, p2}, LQ2/i;->i(Ljava/lang/String;)LQ2/i;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p2}, LQ2/q;->i(Ljava/lang/String;)LQ2/i;

    const/4 p1, 0x1

    iput p1, p0, LG2/p;->a:I

    return-void

    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "state: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p2, p0, LG2/p;->a:I

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
.end method
