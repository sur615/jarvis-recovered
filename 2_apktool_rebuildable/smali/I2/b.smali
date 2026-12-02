.class public abstract LI2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ2/x;


# instance fields
.field public final b:LQ2/l;

.field public c:Z

.field public final synthetic d:LG2/p;


# direct methods
.method public constructor <init>(LG2/p;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI2/b;->d:LG2/p;

    new-instance v0, LQ2/l;

    iget-object p1, p1, LG2/p;->d:Ljava/lang/Object;

    check-cast p1, LQ2/r;

    iget-object p1, p1, LQ2/r;->b:LQ2/x;

    invoke-interface {p1}, LQ2/x;->c()LQ2/z;

    move-result-object p1

    invoke-direct {v0, p1}, LQ2/l;-><init>(LQ2/z;)V

    iput-object v0, p0, LI2/b;->b:LQ2/l;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    iget-object v0, p0, LI2/b;->d:LG2/p;

    iget v1, v0, LG2/p;->a:I

    const/4 v2, 0x6

    if-ne v1, v2, :cond_0

    return-void

    :cond_0
    const/4 v3, 0x5

    if-ne v1, v3, :cond_1

    iget-object v1, p0, LI2/b;->b:LQ2/l;

    iget-object v3, v1, LQ2/l;->e:LQ2/z;

    sget-object v4, LQ2/z;->d:LQ2/y;

    iput-object v4, v1, LQ2/l;->e:LQ2/z;

    invoke-virtual {v3}, LQ2/z;->a()LQ2/z;

    invoke-virtual {v3}, LQ2/z;->b()LQ2/z;

    iput v2, v0, LG2/p;->a:I

    return-void

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "state: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v0, v0, LG2/p;->a:I

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final c()LQ2/z;
    .locals 1

    iget-object v0, p0, LI2/b;->b:LQ2/l;

    return-object v0
.end method

.method public e(LQ2/h;J)J
    .locals 2

    iget-object v0, p0, LI2/b;->d:LG2/p;

    const-string v1, "sink"

    invoke-static {v1, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :try_start_0
    iget-object v1, v0, LG2/p;->d:Ljava/lang/Object;

    check-cast v1, LQ2/r;

    invoke-virtual {v1, p1, p2, p3}, LQ2/r;->e(LQ2/h;J)J

    move-result-wide p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-wide p1

    :catch_0
    move-exception p1

    iget-object p2, v0, LG2/p;->c:Ljava/lang/Object;

    check-cast p2, LG2/m;

    invoke-virtual {p2}, LG2/m;->k()V

    invoke-virtual {p0}, LI2/b;->a()V

    throw p1
.end method
