.class public final Lr1/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field public b:Lr1/l;

.field public c:Lr1/l;

.field public d:I

.field public final synthetic e:Lr1/m;

.field public final synthetic f:I


# direct methods
.method public constructor <init>(Lr1/m;I)V
    .locals 0

    iput p2, p0, Lr1/j;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr1/j;->e:Lr1/m;

    iget-object p2, p1, Lr1/m;->g:Lr1/l;

    iget-object p2, p2, Lr1/l;->e:Lr1/l;

    iput-object p2, p0, Lr1/j;->b:Lr1/l;

    const/4 p2, 0x0

    iput-object p2, p0, Lr1/j;->c:Lr1/l;

    iget p1, p1, Lr1/m;->f:I

    iput p1, p0, Lr1/j;->d:I

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lr1/j;->b()Lr1/l;

    move-result-object v0

    return-object v0
.end method

.method public final b()Lr1/l;
    .locals 3

    iget-object v0, p0, Lr1/j;->b:Lr1/l;

    iget-object v1, p0, Lr1/j;->e:Lr1/m;

    iget-object v2, v1, Lr1/m;->g:Lr1/l;

    if-eq v0, v2, :cond_1

    iget v1, v1, Lr1/m;->f:I

    iget v2, p0, Lr1/j;->d:I

    if-ne v1, v2, :cond_0

    iget-object v1, v0, Lr1/l;->e:Lr1/l;

    iput-object v1, p0, Lr1/j;->b:Lr1/l;

    iput-object v0, p0, Lr1/j;->c:Lr1/l;

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final hasNext()Z
    .locals 2

    iget-object v0, p0, Lr1/j;->b:Lr1/l;

    iget-object v1, p0, Lr1/j;->e:Lr1/m;

    iget-object v1, v1, Lr1/m;->g:Lr1/l;

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public next()Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lr1/j;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, Lr1/j;->a()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_0
    invoke-virtual {p0}, Lr1/j;->b()Lr1/l;

    move-result-object v0

    iget-object v0, v0, Lr1/l;->g:Ljava/lang/Object;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final remove()V
    .locals 3

    iget-object v0, p0, Lr1/j;->c:Lr1/l;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    iget-object v2, p0, Lr1/j;->e:Lr1/m;

    invoke-virtual {v2, v0, v1}, Lr1/m;->c(Lr1/l;Z)V

    const/4 v0, 0x0

    iput-object v0, p0, Lr1/j;->c:Lr1/l;

    iget v0, v2, Lr1/m;->f:I

    iput v0, p0, Lr1/j;->d:I

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0
.end method
