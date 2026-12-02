.class public final Landroidx/lifecycle/p;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Landroidx/lifecycle/q;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/q;Lb2/d;)V
    .locals 0

    iput-object p1, p0, Landroidx/lifecycle/p;->c:Landroidx/lifecycle/q;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance v0, Landroidx/lifecycle/p;

    iget-object v1, p0, Landroidx/lifecycle/p;->c:Landroidx/lifecycle/q;

    invoke-direct {v0, v1, p2}, Landroidx/lifecycle/p;-><init>(Landroidx/lifecycle/q;Lb2/d;)V

    iput-object p1, v0, Landroidx/lifecycle/p;->b:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/p;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, Landroidx/lifecycle/p;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, Landroidx/lifecycle/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, Landroidx/lifecycle/p;->b:Ljava/lang/Object;

    check-cast p1, Lt2/t;

    iget-object v0, p0, Landroidx/lifecycle/p;->c:Landroidx/lifecycle/q;

    iget-object v1, v0, Landroidx/lifecycle/q;->b:Landroidx/lifecycle/x;

    iget-object v2, v1, Landroidx/lifecycle/x;->d:Landroidx/lifecycle/o;

    sget-object v3, Landroidx/lifecycle/o;->c:Landroidx/lifecycle/o;

    invoke-virtual {v2, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v2

    if-ltz v2, :cond_0

    invoke-virtual {v1, v0}, Landroidx/lifecycle/x;->a(Landroidx/lifecycle/u;)V

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Lt2/t;->g()Lb2/i;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lt2/v;->d(Lb2/i;Ljava/util/concurrent/CancellationException;)V

    :goto_0
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
