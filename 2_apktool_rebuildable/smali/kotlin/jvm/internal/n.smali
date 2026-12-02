.class public abstract Lkotlin/jvm/internal/n;
.super Lkotlin/jvm/internal/p;
.source "SourceFile"

# interfaces
.implements Lq2/k;


# virtual methods
.method public computeReflected()Lq2/b;
    .locals 1

    sget-object v0, Lkotlin/jvm/internal/u;->a:Lkotlin/jvm/internal/v;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p0
.end method

.method public getDelegate(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lkotlin/jvm/internal/p;->getReflected()Lq2/l;

    move-result-object v0

    check-cast v0, Lq2/k;

    invoke-interface {v0, p1}, Lq2/k;->getDelegate(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getGetter()Lq2/i;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkotlin/jvm/internal/n;->getGetter()Lq2/j;

    const/4 v0, 0x0

    return-object v0
.end method

.method public getGetter()Lq2/j;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lkotlin/jvm/internal/p;->getReflected()Lq2/l;

    move-result-object v0

    check-cast v0, Lq2/k;

    invoke-interface {v0}, Lq2/k;->getGetter()Lq2/j;

    const/4 v0, 0x0

    return-object v0
.end method

.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p0, p1}, Lq2/k;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
