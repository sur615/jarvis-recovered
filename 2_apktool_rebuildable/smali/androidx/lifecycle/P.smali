.class public final Landroidx/lifecycle/P;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Landroidx/lifecycle/x;

.field public final synthetic e:Ld2/h;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/x;Lk2/p;Lb2/d;)V
    .locals 0

    iput-object p1, p0, Landroidx/lifecycle/P;->d:Landroidx/lifecycle/x;

    check-cast p2, Ld2/h;

    iput-object p2, p0, Landroidx/lifecycle/P;->e:Ld2/h;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 3

    new-instance v0, Landroidx/lifecycle/P;

    iget-object v1, p0, Landroidx/lifecycle/P;->e:Ld2/h;

    iget-object v2, p0, Landroidx/lifecycle/P;->d:Landroidx/lifecycle/x;

    invoke-direct {v0, v2, v1, p2}, Landroidx/lifecycle/P;-><init>(Landroidx/lifecycle/x;Lk2/p;Lb2/d;)V

    iput-object p1, v0, Landroidx/lifecycle/P;->c:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/P;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, Landroidx/lifecycle/P;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, Landroidx/lifecycle/P;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, Landroidx/lifecycle/P;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, Landroidx/lifecycle/P;->c:Ljava/lang/Object;

    check-cast p1, Lt2/t;

    sget-object v1, Lt2/C;->a:LA2/e;

    sget-object v1, Ly2/o;->a:Lu2/d;

    iget-object v1, v1, Lu2/d;->g:Lu2/d;

    new-instance v3, Landroidx/lifecycle/O;

    iget-object v4, p0, Landroidx/lifecycle/P;->e:Ld2/h;

    const/4 v5, 0x0

    iget-object v6, p0, Landroidx/lifecycle/P;->d:Landroidx/lifecycle/x;

    invoke-direct {v3, v6, p1, v4, v5}, Landroidx/lifecycle/O;-><init>(Landroidx/lifecycle/x;Lt2/t;Lk2/p;Lb2/d;)V

    iput v2, p0, Landroidx/lifecycle/P;->b:I

    invoke-static {v1, v3, p0}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
