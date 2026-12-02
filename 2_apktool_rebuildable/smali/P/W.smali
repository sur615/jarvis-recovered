.class public final LP/W;
.super Ld2/g;
.source "SourceFile"

# interfaces
.implements Lk2/p;
.implements Lkotlin/jvm/internal/f;


# instance fields
.field public final b:I

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/view/View;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LP/W;->e:Landroid/view/View;

    invoke-direct {p0, p2}, Ld2/g;-><init>(Lb2/d;)V

    const/4 p1, 0x2

    iput p1, p0, LP/W;->b:I

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance v0, LP/W;

    iget-object v1, p0, LP/W;->e:Landroid/view/View;

    invoke-direct {v0, v1, p2}, LP/W;-><init>(Landroid/view/View;Lb2/d;)V

    iput-object p1, v0, LP/W;->d:Ljava/lang/Object;

    return-object v0
.end method

.method public final getArity()I
    .locals 1

    iget v0, p0, LP/W;->b:I

    return v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lr2/h;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LP/W;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LP/W;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LP/W;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LP/W;->c:I

    iget-object v2, p0, LP/W;->e:Landroid/view/View;

    const/4 v3, 0x1

    if-eqz v1, :cond_5

    sget-object v4, LX1/j;->a:LX1/j;

    const/4 v5, 0x2

    if-eq v1, v3, :cond_1

    if-ne v1, v5, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LP/W;->d:Ljava/lang/Object;

    check-cast v1, Lr2/h;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    instance-of p1, v2, Landroid/view/ViewGroup;

    if-eqz p1, :cond_4

    check-cast v2, Landroid/view/ViewGroup;

    const/4 p1, 0x0

    iput-object p1, p0, LP/W;->d:Ljava/lang/Object;

    iput v5, p0, LP/W;->c:I

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, LP/u;

    new-instance v3, LP/V;

    const/4 v6, 0x0

    invoke-direct {v3, v6, v2}, LP/V;-><init>(ILjava/lang/Object;)V

    invoke-direct {p1, v3}, LP/u;-><init>(LP/V;)V

    iget-object v2, p1, LP/u;->c:Ljava/util/Iterator;

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-nez v2, :cond_2

    move-object p1, v4

    goto :goto_0

    :cond_2
    iput-object p1, v1, Lr2/h;->d:Ljava/util/Iterator;

    iput v5, v1, Lr2/h;->b:I

    iput-object p0, v1, Lr2/h;->e:Lb2/d;

    move-object p1, v0

    :goto_0
    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    move-object p1, v4

    :goto_1
    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_2
    return-object v4

    :cond_5
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LP/W;->d:Ljava/lang/Object;

    check-cast p1, Lr2/h;

    iput-object p1, p0, LP/W;->d:Ljava/lang/Object;

    iput v3, p0, LP/W;->c:I

    iput-object v2, p1, Lr2/h;->c:Ljava/lang/Object;

    const/4 v1, 0x3

    iput v1, p1, Lr2/h;->b:I

    iput-object p0, p1, Lr2/h;->e:Lb2/d;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Ld2/a;->getCompletion()Lb2/d;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lkotlin/jvm/internal/u;->a:Lkotlin/jvm/internal/v;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, Lkotlin/jvm/internal/v;->a(Lkotlin/jvm/internal/f;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "renderLambdaToString(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-super {p0}, Ld2/a;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_0
    return-object v0
.end method
