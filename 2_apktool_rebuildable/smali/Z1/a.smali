.class public final LZ1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/ListIterator;
.implements Ll2/a;


# instance fields
.field public final synthetic b:I

.field public c:I

.field public d:I

.field public e:I

.field public final f:LY1/d;


# direct methods
.method public constructor <init>(LZ1/b;I)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LZ1/a;->b:I

    const-string v0, "list"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, LZ1/a;->f:LY1/d;

    .line 8
    iput p2, p0, LZ1/a;->c:I

    const/4 p2, -0x1

    .line 9
    iput p2, p0, LZ1/a;->d:I

    .line 10
    invoke-static {p1}, LZ1/b;->h(LZ1/b;)I

    move-result p1

    iput p1, p0, LZ1/a;->e:I

    return-void
.end method

.method public constructor <init>(LZ1/c;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LZ1/a;->b:I

    const-string v0, "list"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LZ1/a;->f:LY1/d;

    .line 3
    iput p2, p0, LZ1/a;->c:I

    const/4 p2, -0x1

    .line 4
    iput p2, p0, LZ1/a;->d:I

    .line 5
    invoke-static {p1}, LZ1/c;->h(LZ1/c;)I

    move-result p1

    iput p1, p0, LZ1/a;->e:I

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    iget-object v0, p0, LZ1/a;->f:LY1/d;

    check-cast v0, LZ1/b;

    iget-object v0, v0, LZ1/b;->f:LZ1/c;

    invoke-static {v0}, LZ1/c;->h(LZ1/c;)I

    move-result v0

    iget v1, p0, LZ1/a;->e:I

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw v0
.end method

.method public final add(Ljava/lang/Object;)V
    .locals 2

    iget v0, p0, LZ1/a;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, LZ1/a;->b()V

    iget v0, p0, LZ1/a;->c:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, LZ1/a;->c:I

    iget-object v1, p0, LZ1/a;->f:LY1/d;

    check-cast v1, LZ1/c;

    invoke-virtual {v1, v0, p1}, LZ1/c;->add(ILjava/lang/Object;)V

    const/4 p1, -0x1

    iput p1, p0, LZ1/a;->d:I

    invoke-static {v1}, LZ1/c;->h(LZ1/c;)I

    move-result p1

    iput p1, p0, LZ1/a;->e:I

    return-void

    :pswitch_0
    invoke-virtual {p0}, LZ1/a;->a()V

    iget v0, p0, LZ1/a;->c:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, LZ1/a;->c:I

    iget-object v1, p0, LZ1/a;->f:LY1/d;

    check-cast v1, LZ1/b;

    invoke-virtual {v1, v0, p1}, LZ1/b;->add(ILjava/lang/Object;)V

    const/4 p1, -0x1

    iput p1, p0, LZ1/a;->d:I

    invoke-static {v1}, LZ1/b;->h(LZ1/b;)I

    move-result p1

    iput p1, p0, LZ1/a;->e:I

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public b()V
    .locals 2

    iget-object v0, p0, LZ1/a;->f:LY1/d;

    check-cast v0, LZ1/c;

    invoke-static {v0}, LZ1/c;->h(LZ1/c;)I

    move-result v0

    iget v1, p0, LZ1/a;->e:I

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw v0
.end method

.method public final hasNext()Z
    .locals 2

    iget v0, p0, LZ1/a;->b:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, LZ1/a;->c:I

    iget-object v1, p0, LZ1/a;->f:LY1/d;

    check-cast v1, LZ1/c;

    iget v1, v1, LZ1/c;->c:I

    if-ge v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0

    :pswitch_0
    iget v0, p0, LZ1/a;->c:I

    iget-object v1, p0, LZ1/a;->f:LY1/d;

    check-cast v1, LZ1/b;

    iget v1, v1, LZ1/b;->d:I

    if-ge v0, v1, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final hasPrevious()Z
    .locals 1

    iget v0, p0, LZ1/a;->b:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, LZ1/a;->c:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0

    :pswitch_0
    iget v0, p0, LZ1/a;->c:I

    if-lez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final next()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LZ1/a;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, LZ1/a;->b()V

    iget v0, p0, LZ1/a;->c:I

    iget-object v1, p0, LZ1/a;->f:LY1/d;

    check-cast v1, LZ1/c;

    iget v2, v1, LZ1/c;->c:I

    if-ge v0, v2, :cond_0

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, LZ1/a;->c:I

    iput v0, p0, LZ1/a;->d:I

    iget-object v1, v1, LZ1/c;->b:[Ljava/lang/Object;

    aget-object v0, v1, v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_0
    invoke-virtual {p0}, LZ1/a;->a()V

    iget v0, p0, LZ1/a;->c:I

    iget-object v1, p0, LZ1/a;->f:LY1/d;

    check-cast v1, LZ1/b;

    iget v2, v1, LZ1/b;->d:I

    if-ge v0, v2, :cond_1

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, LZ1/a;->c:I

    iput v0, p0, LZ1/a;->d:I

    iget-object v2, v1, LZ1/b;->b:[Ljava/lang/Object;

    iget v1, v1, LZ1/b;->c:I

    add-int/2addr v1, v0

    aget-object v0, v2, v1

    return-object v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final nextIndex()I
    .locals 1

    iget v0, p0, LZ1/a;->b:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, LZ1/a;->c:I

    return v0

    :pswitch_0
    iget v0, p0, LZ1/a;->c:I

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final previous()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LZ1/a;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, LZ1/a;->b()V

    iget v0, p0, LZ1/a;->c:I

    if-lez v0, :cond_0

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, LZ1/a;->c:I

    iput v0, p0, LZ1/a;->d:I

    iget-object v1, p0, LZ1/a;->f:LY1/d;

    check-cast v1, LZ1/c;

    iget-object v1, v1, LZ1/c;->b:[Ljava/lang/Object;

    aget-object v0, v1, v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_0
    invoke-virtual {p0}, LZ1/a;->a()V

    iget v0, p0, LZ1/a;->c:I

    if-lez v0, :cond_1

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, LZ1/a;->c:I

    iput v0, p0, LZ1/a;->d:I

    iget-object v1, p0, LZ1/a;->f:LY1/d;

    check-cast v1, LZ1/b;

    iget-object v2, v1, LZ1/b;->b:[Ljava/lang/Object;

    iget v1, v1, LZ1/b;->c:I

    add-int/2addr v1, v0

    aget-object v0, v2, v1

    return-object v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final previousIndex()I
    .locals 1

    iget v0, p0, LZ1/a;->b:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, LZ1/a;->c:I

    add-int/lit8 v0, v0, -0x1

    return v0

    :pswitch_0
    iget v0, p0, LZ1/a;->c:I

    add-int/lit8 v0, v0, -0x1

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final remove()V
    .locals 3

    iget v0, p0, LZ1/a;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, LZ1/a;->b()V

    iget v0, p0, LZ1/a;->d:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    iget-object v2, p0, LZ1/a;->f:LY1/d;

    check-cast v2, LZ1/c;

    invoke-virtual {v2, v0}, LZ1/c;->g(I)Ljava/lang/Object;

    iget v0, p0, LZ1/a;->d:I

    iput v0, p0, LZ1/a;->c:I

    iput v1, p0, LZ1/a;->d:I

    invoke-static {v2}, LZ1/c;->h(LZ1/c;)I

    move-result v0

    iput v0, p0, LZ1/a;->e:I

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Call next() or previous() before removing element from the iterator."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    invoke-virtual {p0}, LZ1/a;->a()V

    iget v0, p0, LZ1/a;->d:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    iget-object v2, p0, LZ1/a;->f:LY1/d;

    check-cast v2, LZ1/b;

    invoke-virtual {v2, v0}, LZ1/b;->g(I)Ljava/lang/Object;

    iget v0, p0, LZ1/a;->d:I

    iput v0, p0, LZ1/a;->c:I

    iput v1, p0, LZ1/a;->d:I

    invoke-static {v2}, LZ1/b;->h(LZ1/b;)I

    move-result v0

    iput v0, p0, LZ1/a;->e:I

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Call next() or previous() before removing element from the iterator."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final set(Ljava/lang/Object;)V
    .locals 2

    iget v0, p0, LZ1/a;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, LZ1/a;->b()V

    iget v0, p0, LZ1/a;->d:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    iget-object v1, p0, LZ1/a;->f:LY1/d;

    check-cast v1, LZ1/c;

    invoke-virtual {v1, v0, p1}, LZ1/c;->set(ILjava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Call next() or previous() before replacing element from the iterator."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    invoke-virtual {p0}, LZ1/a;->a()V

    iget v0, p0, LZ1/a;->d:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    iget-object v1, p0, LZ1/a;->f:LY1/d;

    check-cast v1, LZ1/b;

    invoke-virtual {v1, v0, p1}, LZ1/b;->set(ILjava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Call next() or previous() before replacing element from the iterator."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
