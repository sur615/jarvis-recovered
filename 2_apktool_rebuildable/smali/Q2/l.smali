.class public final LQ2/l;
.super LQ2/z;
.source "SourceFile"


# instance fields
.field public e:LQ2/z;


# direct methods
.method public constructor <init>(LQ2/z;)V
    .locals 1

    const-string v0, "delegate"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ2/l;->e:LQ2/z;

    return-void
.end method


# virtual methods
.method public final a()LQ2/z;
    .locals 1

    iget-object v0, p0, LQ2/l;->e:LQ2/z;

    invoke-virtual {v0}, LQ2/z;->a()LQ2/z;

    move-result-object v0

    return-object v0
.end method

.method public final b()LQ2/z;
    .locals 1

    iget-object v0, p0, LQ2/l;->e:LQ2/z;

    invoke-virtual {v0}, LQ2/z;->b()LQ2/z;

    move-result-object v0

    return-object v0
.end method

.method public final c()J
    .locals 2

    iget-object v0, p0, LQ2/l;->e:LQ2/z;

    invoke-virtual {v0}, LQ2/z;->c()J

    move-result-wide v0

    return-wide v0
.end method

.method public final d(J)LQ2/z;
    .locals 1

    iget-object v0, p0, LQ2/l;->e:LQ2/z;

    invoke-virtual {v0, p1, p2}, LQ2/z;->d(J)LQ2/z;

    move-result-object p1

    return-object p1
.end method

.method public final e()Z
    .locals 1

    iget-object v0, p0, LQ2/l;->e:LQ2/z;

    invoke-virtual {v0}, LQ2/z;->e()Z

    move-result v0

    return v0
.end method

.method public final f()V
    .locals 1

    iget-object v0, p0, LQ2/l;->e:LQ2/z;

    invoke-virtual {v0}, LQ2/z;->f()V

    return-void
.end method

.method public final g(JLjava/util/concurrent/TimeUnit;)LQ2/z;
    .locals 1

    const-string v0, "unit"

    invoke-static {v0, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LQ2/l;->e:LQ2/z;

    invoke-virtual {v0, p1, p2, p3}, LQ2/z;->g(JLjava/util/concurrent/TimeUnit;)LQ2/z;

    move-result-object p1

    return-object p1
.end method

.method public final h()J
    .locals 2

    iget-object v0, p0, LQ2/l;->e:LQ2/z;

    invoke-virtual {v0}, LQ2/z;->h()J

    move-result-wide v0

    return-wide v0
.end method
