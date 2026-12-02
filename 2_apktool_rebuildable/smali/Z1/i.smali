.class public final LZ1/i;
.super LY1/e;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final c:LZ1/i;


# instance fields
.field public final b:LZ1/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LZ1/i;

    sget-object v1, LZ1/f;->o:LZ1/f;

    sget-object v1, LZ1/f;->o:LZ1/f;

    invoke-direct {v0, v1}, LZ1/i;-><init>(LZ1/f;)V

    sput-object v0, LZ1/i;->c:LZ1/i;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 3
    new-instance v0, LZ1/f;

    invoke-direct {v0}, LZ1/f;-><init>()V

    invoke-direct {p0, v0}, LZ1/i;-><init>(LZ1/f;)V

    return-void
.end method

.method public constructor <init>(LZ1/f;)V
    .locals 1

    const-string v0, "backing"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, LY1/e;-><init>()V

    .line 2
    iput-object p1, p0, LZ1/i;->b:LZ1/f;

    return-void
.end method


# virtual methods
.method public final add(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LZ1/i;->b:LZ1/f;

    invoke-virtual {v0, p1}, LZ1/f;->a(Ljava/lang/Object;)I

    move-result p1

    if-ltz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final addAll(Ljava/util/Collection;)Z
    .locals 1

    const-string v0, "elements"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LZ1/i;->b:LZ1/f;

    invoke-virtual {v0}, LZ1/f;->c()V

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    move-result p1

    return p1
.end method

.method public final clear()V
    .locals 1

    iget-object v0, p0, LZ1/i;->b:LZ1/f;

    invoke-virtual {v0}, LZ1/f;->clear()V

    return-void
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LZ1/i;->b:LZ1/f;

    invoke-virtual {v0, p1}, LZ1/f;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final f()I
    .locals 1

    iget-object v0, p0, LZ1/i;->b:LZ1/f;

    iget v0, v0, LZ1/f;->j:I

    return v0
.end method

.method public final isEmpty()Z
    .locals 1

    iget-object v0, p0, LZ1/i;->b:LZ1/f;

    invoke-virtual {v0}, LZ1/f;->isEmpty()Z

    move-result v0

    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 3

    iget-object v0, p0, LZ1/i;->b:LZ1/f;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LZ1/d;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, LZ1/d;-><init>(LZ1/f;I)V

    return-object v1
.end method

.method public final remove(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LZ1/i;->b:LZ1/f;

    invoke-virtual {v0}, LZ1/f;->c()V

    invoke-virtual {v0, p1}, LZ1/f;->h(Ljava/lang/Object;)I

    move-result p1

    if-gez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1}, LZ1/f;->l(I)V

    const/4 p1, 0x1

    :goto_0
    return p1
.end method

.method public final removeAll(Ljava/util/Collection;)Z
    .locals 1

    const-string v0, "elements"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LZ1/i;->b:LZ1/f;

    invoke-virtual {v0}, LZ1/f;->c()V

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->removeAll(Ljava/util/Collection;)Z

    move-result p1

    return p1
.end method

.method public final retainAll(Ljava/util/Collection;)Z
    .locals 1

    const-string v0, "elements"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LZ1/i;->b:LZ1/f;

    invoke-virtual {v0}, LZ1/f;->c()V

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->retainAll(Ljava/util/Collection;)Z

    move-result p1

    return p1
.end method
