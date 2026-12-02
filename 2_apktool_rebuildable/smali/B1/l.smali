.class public final LB1/l;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/l;


# instance fields
.field public b:I

.field public final synthetic c:Lk2/l;


# direct methods
.method public constructor <init>(Lk2/l;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LB1/l;->c:Lk2/l;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Lb2/d;)Lb2/d;
    .locals 2

    new-instance v0, LB1/l;

    iget-object v1, p0, LB1/l;->c:Lk2/l;

    invoke-direct {v0, v1, p1}, LB1/l;-><init>(Lk2/l;Lb2/d;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lb2/d;

    invoke-virtual {p0, p1}, LB1/l;->create(Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LB1/l;

    sget-object v0, LX1/j;->a:LX1/j;

    invoke-virtual {p1, v0}, LB1/l;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LB1/l;->b:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object p1, LB1/n;->a:LB1/n;

    iput v3, p0, LB1/l;->b:I

    invoke-virtual {p1, p0}, LB1/n;->a(Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_5

    iput v2, p0, LB1/l;->b:I

    iget-object p1, p0, LB1/l;->c:Lk2/l;

    invoke-interface {p1, p0}, Lk2/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    goto :goto_2

    :cond_5
    const/4 p1, 0x0

    :goto_2
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
