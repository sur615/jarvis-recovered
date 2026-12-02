.class public final Lx2/h;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:Lx2/l;

.field public final synthetic d:Lw2/e;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lx2/l;Lw2/e;Ljava/lang/Object;Lb2/d;)V
    .locals 0

    iput-object p1, p0, Lx2/h;->c:Lx2/l;

    iput-object p2, p0, Lx2/h;->d:Lw2/e;

    iput-object p3, p0, Lx2/h;->e:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 3

    new-instance p1, Lx2/h;

    iget-object v0, p0, Lx2/h;->d:Lw2/e;

    iget-object v1, p0, Lx2/h;->e:Ljava/lang/Object;

    iget-object v2, p0, Lx2/h;->c:Lx2/l;

    invoke-direct {p1, v2, v0, v1, p2}, Lx2/h;-><init>(Lx2/l;Lw2/e;Ljava/lang/Object;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, Lx2/h;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, Lx2/h;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, Lx2/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, Lx2/h;->b:I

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

    iget-object p1, p0, Lx2/h;->c:Lx2/l;

    iget-object p1, p1, Lx2/l;->g:Lw2/g;

    iput v2, p0, Lx2/h;->b:I

    iget-object v1, p0, Lx2/h;->d:Lw2/e;

    iget-object v2, p0, Lx2/h;->e:Ljava/lang/Object;

    invoke-virtual {p1, v1, v2, p0}, Lw2/g;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
