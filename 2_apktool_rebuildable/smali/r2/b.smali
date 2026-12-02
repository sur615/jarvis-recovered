.class public final Lr2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements Ll2/a;


# instance fields
.field public final synthetic b:I

.field public c:I

.field public final d:Ljava/util/Iterator;


# direct methods
.method public constructor <init>(Lr2/c;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lr2/b;->b:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iget-object v0, p1, Lr2/c;->a:Lr2/g;

    .line 7
    invoke-interface {v0}, Lr2/g;->iterator()Ljava/util/Iterator;

    move-result-object v0

    iput-object v0, p0, Lr2/b;->d:Ljava/util/Iterator;

    .line 8
    iget p1, p1, Lr2/c;->b:I

    iput p1, p0, Lr2/b;->c:I

    return-void
.end method

.method public constructor <init>(Lr2/n;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lr2/b;->b:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v0, 0xc

    .line 3
    iput v0, p0, Lr2/b;->c:I

    .line 4
    iget-object p1, p1, Lr2/n;->a:Lr2/g;

    invoke-interface {p1}, Lr2/g;->iterator()Ljava/util/Iterator;

    move-result-object p1

    iput-object p1, p0, Lr2/b;->d:Ljava/util/Iterator;

    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 2

    iget v0, p0, Lr2/b;->b:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, Lr2/b;->c:I

    if-lez v0, :cond_0

    iget-object v0, p0, Lr2/b;->d:Ljava/util/Iterator;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0

    :goto_1
    :pswitch_0
    iget v0, p0, Lr2/b;->c:I

    iget-object v1, p0, Lr2/b;->d:Ljava/util/Iterator;

    if-lez v0, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    iget v0, p0, Lr2/b;->c:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lr2/b;->c:I

    goto :goto_1

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final next()Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lr2/b;->b:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, Lr2/b;->c:I

    if-eqz v0, :cond_0

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lr2/b;->c:I

    iget-object v0, p0, Lr2/b;->d:Ljava/util/Iterator;

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :goto_0
    :pswitch_0
    iget v0, p0, Lr2/b;->c:I

    iget-object v1, p0, Lr2/b;->d:Ljava/util/Iterator;

    if-lez v0, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    iget v0, p0, Lr2/b;->c:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lr2/b;->c:I

    goto :goto_0

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final remove()V
    .locals 2

    iget v0, p0, Lr2/b;->b:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Operation is not supported for read-only collection"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Operation is not supported for read-only collection"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
