.class public final Lw2/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw2/e;


# instance fields
.field public final synthetic b:Ld2/h;

.field public final synthetic c:Lkotlin/jvm/internal/t;


# direct methods
.method public constructor <init>(Lk2/p;Lkotlin/jvm/internal/t;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    check-cast p1, Ld2/h;

    iput-object p1, p0, Lw2/j;->b:Ld2/h;

    iput-object p2, p0, Lw2/j;->c:Lkotlin/jvm/internal/t;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p2, Lw2/i;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lw2/i;

    iget v1, v0, Lw2/i;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lw2/i;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, Lw2/i;

    invoke-direct {v0, p0, p2}, Lw2/i;-><init>(Lw2/j;Lb2/d;)V

    :goto_0
    iget-object p2, v0, Lw2/i;->c:Ljava/lang/Object;

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, Lw2/i;->d:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lw2/i;->f:Ljava/lang/Object;

    iget-object v0, v0, Lw2/i;->b:Lw2/j;

    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V

    iput-object p0, v0, Lw2/i;->b:Lw2/j;

    iput-object p1, v0, Lw2/i;->f:Ljava/lang/Object;

    iput v3, v0, Lw2/i;->d:I

    iget-object p2, p0, Lw2/j;->b:Ld2/h;

    invoke-interface {p2, p1, v0}, Lk2/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_4

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :cond_4
    iget-object p2, v0, Lw2/j;->c:Lkotlin/jvm/internal/t;

    iput-object p1, p2, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    new-instance p1, Lx2/a;

    invoke-direct {p1, v0}, Lx2/a;-><init>(Lw2/j;)V

    throw p1
.end method
