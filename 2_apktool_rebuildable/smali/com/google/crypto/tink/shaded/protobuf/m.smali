.class public final Lcom/google/crypto/tink/shaded/protobuf/m;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lc1/d;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    const-string v0, "input"

    invoke-static {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/D;->a(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    iput-object p0, p1, Lc1/d;->b:Ljava/lang/Object;

    return-void
.end method

.method public static y(I)V
    .locals 0

    and-int/lit8 p0, p0, 0x3

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->f()Lcom/google/crypto/tink/shaded/protobuf/F;

    move-result-object p0

    throw p0
.end method

.method public static z(I)V
    .locals 0

    and-int/lit8 p0, p0, 0x7

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->f()Lcom/google/crypto/tink/shaded/protobuf/F;

    move-result-object p0

    throw p0
.end method


# virtual methods
.method public a(II)V
    .locals 5

    if-ltz p1, :cond_3

    if-ltz p2, :cond_2

    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    mul-int/lit8 v1, v0, 0x2

    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v2, [I

    const/4 v3, 0x4

    if-nez v2, :cond_0

    new-array v0, v3, [I

    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    const/4 v2, -0x1

    invoke-static {v0, v2}, Ljava/util/Arrays;->fill([II)V

    goto :goto_0

    :cond_0
    array-length v4, v2

    if-lt v1, v4, :cond_1

    mul-int/2addr v0, v3

    new-array v0, v0, [I

    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    array-length v3, v2

    const/4 v4, 0x0

    invoke-static {v2, v4, v0, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v0, [I

    aput p1, v0, v1

    add-int/lit8 v1, v1, 0x1

    aput p2, v0, v1

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Pixel distance must be non-negative"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Layout positions must be non-negative"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public b(Landroidx/recyclerview/widget/RecyclerView;Z)V
    .locals 4

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v0, [I

    if-eqz v0, :cond_0

    const/4 v1, -0x1

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    :cond_0
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView;->o:Ll0/V;

    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView;->n:Ll0/M;

    if-eqz v1, :cond_3

    if-eqz v0, :cond_3

    iget-boolean v1, v0, Ll0/V;->i:Z

    if-eqz v1, :cond_3

    if-eqz p2, :cond_1

    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView;->f:Ll0/b;

    invoke-virtual {v1}, Ll0/b;->j()Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView;->n:Ll0/M;

    invoke-virtual {v1}, Ll0/M;->a()I

    move-result v1

    invoke-virtual {v0, v1, p0}, Ll0/V;->i(ILcom/google/crypto/tink/shaded/protobuf/m;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->N()Z

    move-result v1

    if-nez v1, :cond_2

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->b:I

    iget-object v3, p1, Landroidx/recyclerview/widget/RecyclerView;->h0:Ll0/h0;

    invoke-virtual {v0, v1, v2, v3, p0}, Ll0/V;->h(IILl0/h0;Lcom/google/crypto/tink/shaded/protobuf/m;)V

    :cond_2
    :goto_0
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    iget v2, v0, Ll0/V;->j:I

    if-le v1, v2, :cond_3

    iput v1, v0, Ll0/V;->j:I

    iput-boolean p2, v0, Ll0/V;->k:Z

    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView;->d:Ll0/b0;

    invoke-virtual {p1}, Ll0/b0;->m()V

    :cond_3
    return-void
.end method

.method public c()I
    .locals 2

    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    if-eqz v0, :cond_0

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v0, Lc1/d;

    invoke-virtual {v0}, Lc1/d;->B()I

    move-result v0

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    :goto_0
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eqz v0, :cond_2

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->b:I

    if-ne v0, v1, :cond_1

    goto :goto_1

    :cond_1
    ushr-int/lit8 v0, v0, 0x3

    return v0

    :cond_2
    :goto_1
    const v0, 0x7fffffff

    return v0
.end method

.method public d(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/r;)V
    .locals 2

    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->b:I

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    ushr-int/lit8 v1, v1, 0x3

    shl-int/lit8 v1, v1, 0x3

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->b:I

    :try_start_0
    invoke-interface {p2, p1, p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/f0;->c(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m;Lcom/google/crypto/tink/shaded/protobuf/r;)V

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    iget p2, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->b:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne p1, p2, :cond_0

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->b:I

    return-void

    :cond_0
    :try_start_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->f()Lcom/google/crypto/tink/shaded/protobuf/F;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception p1

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->b:I

    throw p1
.end method

.method public e(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/r;)V
    .locals 4

    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v0, Lc1/d;

    invoke-virtual {v0}, Lc1/d;->C()I

    move-result v1

    iget v2, v0, Lc1/d;->a:I

    const/16 v3, 0x64

    if-ge v2, v3, :cond_0

    invoke-virtual {v0, v1}, Lc1/d;->l(I)I

    move-result v1

    iget v2, v0, Lc1/d;->a:I

    add-int/lit8 v2, v2, 0x1

    iput v2, v0, Lc1/d;->a:I

    invoke-interface {p2, p1, p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/f0;->c(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/m;Lcom/google/crypto/tink/shaded/protobuf/r;)V

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Lc1/d;->b(I)V

    iget p1, v0, Lc1/d;->a:I

    add-int/lit8 p1, p1, -0x1

    iput p1, v0, Lc1/d;->a:I

    invoke-virtual {v0, v1}, Lc1/d;->j(I)V

    return-void

    :cond_0
    new-instance p1, Lcom/google/crypto/tink/shaded/protobuf/F;

    const-string p2, "Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit."

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public f(Ljava/util/List;)V
    .locals 3

    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/e;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v2, Lc1/d;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/e;

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result p1

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Lc1/d;->m()Z

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/e;->h(Z)V

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Lc1/d;->m()Z

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/e;->h(Z)V

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result p1

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result v0

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Lc1/d;->m()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    :goto_0
    return-void

    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Lc1/d;->m()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result v0

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void
.end method

.method public g()Lcom/google/crypto/tink/shaded/protobuf/j;
    .locals 1

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/m;->x(I)V

    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v0, Lc1/d;

    invoke-virtual {v0}, Lc1/d;->n()Lcom/google/crypto/tink/shaded/protobuf/i;

    move-result-object v0

    return-object v0
.end method

.method public h(Ljava/util/List;)V
    .locals 2

    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    const/4 v1, 0x2

    if-ne v0, v1, :cond_2

    :cond_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m;->g()Lcom/google/crypto/tink/shaded/protobuf/j;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v0, Lc1/d;

    invoke-virtual {v0}, Lc1/d;->g()Z

    move-result v1

    if-eqz v1, :cond_1

    return-void

    :cond_1
    invoke-virtual {v0}, Lc1/d;->B()I

    move-result v0

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v1, :cond_0

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1
.end method

.method public i(Ljava/util/List;)V
    .locals 6

    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/p;

    const/4 v1, 0x2

    const/4 v2, 0x1

    iget-object v3, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v3, Lc1/d;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/p;

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v3}, Lc1/d;->C()I

    move-result p1

    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/m;->z(I)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v3}, Lc1/d;->o()D

    move-result-wide v4

    invoke-virtual {v0, v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/p;->h(D)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result p1

    if-lt p1, v1, :cond_0

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v3}, Lc1/d;->o()D

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/p;->h(D)V

    invoke-virtual {v3}, Lc1/d;->g()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    invoke-virtual {v3}, Lc1/d;->B()I

    move-result p1

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v3}, Lc1/d;->C()I

    move-result v0

    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/m;->z(I)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v3}, Lc1/d;->o()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v0

    if-lt v0, v1, :cond_5

    :goto_0
    return-void

    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v3}, Lc1/d;->o()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lc1/d;->g()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    invoke-virtual {v3}, Lc1/d;->B()I

    move-result v0

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void
.end method

.method public j(Ljava/util/List;)V
    .locals 3

    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/A;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v2, Lc1/d;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/A;

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result p1

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Lc1/d;->p()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/A;->h(I)V

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Lc1/d;->p()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/A;->h(I)V

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result p1

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result v0

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Lc1/d;->p()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    :goto_0
    return-void

    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Lc1/d;->p()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result v0

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void
.end method

.method public k(Ljava/util/List;)V
    .locals 5

    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/A;

    const/4 v1, 0x5

    const/4 v2, 0x2

    iget-object v3, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v3, Lc1/d;

    if-eqz v0, :cond_5

    move-object v0, p1

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/A;

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_3

    if-ne p1, v1, :cond_2

    :cond_0
    invoke-virtual {v3}, Lc1/d;->q()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/A;->h(I)V

    invoke-virtual {v3}, Lc1/d;->g()Z

    move-result p1

    if-eqz p1, :cond_1

    return-void

    :cond_1
    invoke-virtual {v3}, Lc1/d;->B()I

    move-result p1

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq p1, v1, :cond_0

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_3
    invoke-virtual {v3}, Lc1/d;->C()I

    move-result p1

    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/m;->y(I)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v1

    add-int v4, v1, p1

    :cond_4
    invoke-virtual {v3}, Lc1/d;->q()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/A;->h(I)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result p1

    if-lt p1, v4, :cond_4

    goto :goto_0

    :cond_5
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_9

    if-ne v0, v1, :cond_8

    :cond_6
    invoke-virtual {v3}, Lc1/d;->q()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lc1/d;->g()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    :cond_7
    invoke-virtual {v3}, Lc1/d;->B()I

    move-result v0

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_8
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_9
    invoke-virtual {v3}, Lc1/d;->C()I

    move-result v0

    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/m;->y(I)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, v0

    :cond_a
    invoke-virtual {v3}, Lc1/d;->q()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v0

    if-lt v0, v1, :cond_a

    :goto_0
    return-void
.end method

.method public l(Ljava/util/List;)V
    .locals 6

    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/M;

    const/4 v1, 0x2

    const/4 v2, 0x1

    iget-object v3, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v3, Lc1/d;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/M;

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v3}, Lc1/d;->C()I

    move-result p1

    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/m;->z(I)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v3}, Lc1/d;->r()J

    move-result-wide v4

    invoke-virtual {v0, v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/M;->h(J)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result p1

    if-lt p1, v1, :cond_0

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v3}, Lc1/d;->r()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/M;->h(J)V

    invoke-virtual {v3}, Lc1/d;->g()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    invoke-virtual {v3}, Lc1/d;->B()I

    move-result p1

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v3}, Lc1/d;->C()I

    move-result v0

    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/m;->z(I)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v3}, Lc1/d;->r()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v0

    if-lt v0, v1, :cond_5

    :goto_0
    return-void

    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v3}, Lc1/d;->r()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lc1/d;->g()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    invoke-virtual {v3}, Lc1/d;->B()I

    move-result v0

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void
.end method

.method public m(Ljava/util/List;)V
    .locals 5

    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/v;

    const/4 v1, 0x5

    const/4 v2, 0x2

    iget-object v3, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v3, Lc1/d;

    if-eqz v0, :cond_5

    move-object v0, p1

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/v;

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_3

    if-ne p1, v1, :cond_2

    :cond_0
    invoke-virtual {v3}, Lc1/d;->s()F

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/v;->h(F)V

    invoke-virtual {v3}, Lc1/d;->g()Z

    move-result p1

    if-eqz p1, :cond_1

    return-void

    :cond_1
    invoke-virtual {v3}, Lc1/d;->B()I

    move-result p1

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq p1, v1, :cond_0

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_3
    invoke-virtual {v3}, Lc1/d;->C()I

    move-result p1

    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/m;->y(I)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v1

    add-int v4, v1, p1

    :cond_4
    invoke-virtual {v3}, Lc1/d;->s()F

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/v;->h(F)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result p1

    if-lt p1, v4, :cond_4

    goto :goto_0

    :cond_5
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_9

    if-ne v0, v1, :cond_8

    :cond_6
    invoke-virtual {v3}, Lc1/d;->s()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lc1/d;->g()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    :cond_7
    invoke-virtual {v3}, Lc1/d;->B()I

    move-result v0

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_8
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_9
    invoke-virtual {v3}, Lc1/d;->C()I

    move-result v0

    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/m;->y(I)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, v0

    :cond_a
    invoke-virtual {v3}, Lc1/d;->s()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v0

    if-lt v0, v1, :cond_a

    :goto_0
    return-void
.end method

.method public n(Ljava/util/List;)V
    .locals 3

    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/A;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v2, Lc1/d;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/A;

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result p1

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Lc1/d;->t()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/A;->h(I)V

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Lc1/d;->t()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/A;->h(I)V

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result p1

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result v0

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Lc1/d;->t()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    :goto_0
    return-void

    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Lc1/d;->t()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result v0

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void
.end method

.method public o(Ljava/util/List;)V
    .locals 5

    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/M;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v2, Lc1/d;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/M;

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result p1

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Lc1/d;->u()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/M;->h(J)V

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Lc1/d;->u()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/M;->h(J)V

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result p1

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result v0

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Lc1/d;->u()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    :goto_0
    return-void

    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Lc1/d;->u()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result v0

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void
.end method

.method public p(Ljava/util/List;)V
    .locals 5

    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/A;

    const/4 v1, 0x5

    const/4 v2, 0x2

    iget-object v3, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v3, Lc1/d;

    if-eqz v0, :cond_5

    move-object v0, p1

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/A;

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_3

    if-ne p1, v1, :cond_2

    :cond_0
    invoke-virtual {v3}, Lc1/d;->v()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/A;->h(I)V

    invoke-virtual {v3}, Lc1/d;->g()Z

    move-result p1

    if-eqz p1, :cond_1

    return-void

    :cond_1
    invoke-virtual {v3}, Lc1/d;->B()I

    move-result p1

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq p1, v1, :cond_0

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_3
    invoke-virtual {v3}, Lc1/d;->C()I

    move-result p1

    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/m;->y(I)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v1

    add-int v4, v1, p1

    :cond_4
    invoke-virtual {v3}, Lc1/d;->v()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/A;->h(I)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result p1

    if-lt p1, v4, :cond_4

    goto :goto_0

    :cond_5
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_9

    if-ne v0, v1, :cond_8

    :cond_6
    invoke-virtual {v3}, Lc1/d;->v()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lc1/d;->g()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    :cond_7
    invoke-virtual {v3}, Lc1/d;->B()I

    move-result v0

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_8
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_9
    invoke-virtual {v3}, Lc1/d;->C()I

    move-result v0

    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/m;->y(I)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, v0

    :cond_a
    invoke-virtual {v3}, Lc1/d;->v()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v0

    if-lt v0, v1, :cond_a

    :goto_0
    return-void
.end method

.method public q(Ljava/util/List;)V
    .locals 6

    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/M;

    const/4 v1, 0x2

    const/4 v2, 0x1

    iget-object v3, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v3, Lc1/d;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/M;

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v3}, Lc1/d;->C()I

    move-result p1

    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/m;->z(I)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v3}, Lc1/d;->w()J

    move-result-wide v4

    invoke-virtual {v0, v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/M;->h(J)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result p1

    if-lt p1, v1, :cond_0

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v3}, Lc1/d;->w()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/M;->h(J)V

    invoke-virtual {v3}, Lc1/d;->g()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    invoke-virtual {v3}, Lc1/d;->B()I

    move-result p1

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v3}, Lc1/d;->C()I

    move-result v0

    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/m;->z(I)V

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v3}, Lc1/d;->w()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lc1/d;->f()I

    move-result v0

    if-lt v0, v1, :cond_5

    :goto_0
    return-void

    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v3}, Lc1/d;->w()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lc1/d;->g()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    invoke-virtual {v3}, Lc1/d;->B()I

    move-result v0

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void
.end method

.method public r(Ljava/util/List;)V
    .locals 3

    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/A;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v2, Lc1/d;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/A;

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result p1

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Lc1/d;->x()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/A;->h(I)V

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Lc1/d;->x()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/A;->h(I)V

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result p1

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result v0

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Lc1/d;->x()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    :goto_0
    return-void

    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Lc1/d;->x()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result v0

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void
.end method

.method public s(Ljava/util/List;)V
    .locals 5

    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/M;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v2, Lc1/d;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/M;

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result p1

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Lc1/d;->y()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/M;->h(J)V

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Lc1/d;->y()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/M;->h(J)V

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result p1

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result v0

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Lc1/d;->y()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    :goto_0
    return-void

    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Lc1/d;->y()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result v0

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void
.end method

.method public t(Ljava/util/List;Z)V
    .locals 4

    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    const/4 v1, 0x2

    if-ne v0, v1, :cond_5

    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/I;

    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v2, Lc1/d;

    if-eqz v0, :cond_2

    if-nez p2, :cond_2

    move-object v0, p1

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/I;

    :cond_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/m;->g()Lcom/google/crypto/tink/shaded/protobuf/j;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/I;->e(Lcom/google/crypto/tink/shaded/protobuf/j;)V

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result p1

    if-eqz p1, :cond_1

    return-void

    :cond_1
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result p1

    iget p2, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq p1, p2, :cond_0

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_2
    if-eqz p2, :cond_3

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->x(I)V

    invoke-virtual {v2}, Lc1/d;->A()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_3
    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->x(I)V

    invoke-virtual {v2}, Lc1/d;->z()Ljava/lang/String;

    move-result-object v0

    :goto_0
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result v0

    if-eqz v0, :cond_4

    return-void

    :cond_4
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result v0

    iget v3, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v3, :cond_2

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_5
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1
.end method

.method public u(Ljava/util/List;)V
    .locals 3

    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/A;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v2, Lc1/d;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/A;

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result p1

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Lc1/d;->C()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/A;->h(I)V

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Lc1/d;->C()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/A;->h(I)V

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result p1

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result v0

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Lc1/d;->C()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    :goto_0
    return-void

    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Lc1/d;->C()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result v0

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void
.end method

.method public v(Ljava/util/List;)V
    .locals 5

    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/M;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v2, Lc1/d;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/M;

    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result p1

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Lc1/d;->D()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/M;->h(J)V

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Lc1/d;->D()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/M;->h(J)V

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result p1

    if-eqz p1, :cond_3

    return-void

    :cond_3
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result p1

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Lc1/d;->C()I

    move-result v0

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Lc1/d;->D()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->f()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/m;->w(I)V

    :goto_0
    return-void

    :cond_6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Lc1/d;->D()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc1/d;->g()Z

    move-result v0

    if-eqz v0, :cond_8

    return-void

    :cond_8
    invoke-virtual {v2}, Lc1/d;->B()I

    move-result v0

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->c:I

    return-void
.end method

.method public w(I)V
    .locals 1

    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->d:Ljava/lang/Object;

    check-cast v0, Lc1/d;

    invoke-virtual {v0}, Lc1/d;->f()I

    move-result v0

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->g()Lcom/google/crypto/tink/shaded/protobuf/F;

    move-result-object p1

    throw p1
.end method

.method public x(I)V
    .locals 1

    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/m;->a:I

    and-int/lit8 v0, v0, 0x7

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/F;->c()Lcom/google/crypto/tink/shaded/protobuf/E;

    move-result-object p1

    throw p1
.end method
