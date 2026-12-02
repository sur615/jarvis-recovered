.class public abstract LP/n0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LP/v0;

.field public b:[LG/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    new-instance v0, LP/v0;

    invoke-direct {v0}, LP/v0;-><init>()V

    invoke-direct {p0, v0}, LP/n0;-><init>(LP/v0;)V

    return-void
.end method

.method public constructor <init>(LP/v0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LP/n0;->a:LP/v0;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    iget-object v0, p0, LP/n0;->b:[LG/c;

    if-eqz v0, :cond_4

    const/4 v1, 0x0

    aget-object v1, v0, v1

    const/4 v2, 0x1

    aget-object v0, v0, v2

    iget-object v3, p0, LP/n0;->a:LP/v0;

    if-nez v0, :cond_0

    iget-object v0, v3, LP/v0;->a:LP/t0;

    const/4 v4, 0x2

    invoke-virtual {v0, v4}, LP/t0;->f(I)LG/c;

    move-result-object v0

    :cond_0
    if-nez v1, :cond_1

    iget-object v1, v3, LP/v0;->a:LP/t0;

    invoke-virtual {v1, v2}, LP/t0;->f(I)LG/c;

    move-result-object v1

    :cond_1
    invoke-static {v1, v0}, LG/c;->a(LG/c;LG/c;)LG/c;

    move-result-object v0

    invoke-virtual {p0, v0}, LP/n0;->g(LG/c;)V

    iget-object v0, p0, LP/n0;->b:[LG/c;

    const/16 v1, 0x10

    invoke-static {v1}, LS2/a;->C(I)I

    move-result v1

    aget-object v0, v0, v1

    if-eqz v0, :cond_2

    invoke-virtual {p0, v0}, LP/n0;->f(LG/c;)V

    :cond_2
    iget-object v0, p0, LP/n0;->b:[LG/c;

    const/16 v1, 0x20

    invoke-static {v1}, LS2/a;->C(I)I

    move-result v1

    aget-object v0, v0, v1

    if-eqz v0, :cond_3

    invoke-virtual {p0, v0}, LP/n0;->d(LG/c;)V

    :cond_3
    iget-object v0, p0, LP/n0;->b:[LG/c;

    const/16 v1, 0x40

    invoke-static {v1}, LS2/a;->C(I)I

    move-result v1

    aget-object v0, v0, v1

    if-eqz v0, :cond_4

    invoke-virtual {p0, v0}, LP/n0;->h(LG/c;)V

    :cond_4
    return-void
.end method

.method public abstract b()LP/v0;
.end method

.method public c(ILG/c;)V
    .locals 3

    iget-object v0, p0, LP/n0;->b:[LG/c;

    if-nez v0, :cond_0

    const/16 v0, 0x9

    new-array v0, v0, [LG/c;

    iput-object v0, p0, LP/n0;->b:[LG/c;

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const/16 v1, 0x100

    if-gt v0, v1, :cond_2

    and-int v1, p1, v0

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    iget-object v1, p0, LP/n0;->b:[LG/c;

    invoke-static {v0}, LS2/a;->C(I)I

    move-result v2

    aput-object p2, v1, v2

    :goto_1
    shl-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public d(LG/c;)V
    .locals 0

    return-void
.end method

.method public abstract e(LG/c;)V
.end method

.method public f(LG/c;)V
    .locals 0

    return-void
.end method

.method public abstract g(LG/c;)V
.end method

.method public h(LG/c;)V
    .locals 0

    return-void
.end method
