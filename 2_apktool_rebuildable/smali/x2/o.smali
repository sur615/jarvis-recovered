.class public final Lx2/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw2/e;


# instance fields
.field public final synthetic b:Lv2/e;

.field public final synthetic c:I


# direct methods
.method public constructor <init>(Lv2/e;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx2/o;->b:Lv2/e;

    iput p2, p0, Lx2/o;->c:I

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p2, Lx2/n;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lx2/n;

    iget v1, v0, Lx2/n;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lx2/n;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, Lx2/n;

    invoke-direct {v0, p0, p2}, Lx2/n;-><init>(Lx2/o;Lb2/d;)V

    :goto_0
    iget-object p2, v0, Lx2/n;->b:Ljava/lang/Object;

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, Lx2/n;->d:I

    sget-object v3, LX1/j;->a:LX1/j;

    const/4 v4, 0x1

    const/4 v5, 0x2

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v5, :cond_1

    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_5

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V

    new-instance p2, LY1/u;

    iget v2, p0, Lx2/o;->c:I

    invoke-direct {p2, v2, p1}, LY1/u;-><init>(ILjava/lang/Object;)V

    iput v4, v0, Lx2/n;->d:I

    iget-object p1, p0, Lx2/o;->b:Lv2/e;

    invoke-interface {p1, v0, p2}, Lv2/x;->c(Lb2/d;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    :goto_1
    iput v5, v0, Lx2/n;->d:I

    invoke-interface {v0}, Lb2/d;->getContext()Lb2/i;

    move-result-object p1

    invoke-static {p1}, Lt2/v;->h(Lb2/i;)V

    invoke-static {v0}, LK2/d;->S(Lb2/d;)Lb2/d;

    move-result-object p2

    instance-of v0, p2, Ly2/h;

    const/4 v2, 0x0

    if-eqz v0, :cond_5

    move-object v2, p2

    check-cast v2, Ly2/h;

    :cond_5
    if-nez v2, :cond_6

    move-object p1, v3

    goto :goto_3

    :cond_6
    iget-object p2, v2, Ly2/h;->e:Lt2/r;

    invoke-virtual {p2}, Lt2/r;->m()Z

    move-result v0

    if-eqz v0, :cond_7

    iput-object v3, v2, Ly2/h;->g:Ljava/lang/Object;

    iput v4, v2, Lt2/B;->d:I

    invoke-virtual {p2, p1, v2}, Lt2/r;->l(Lb2/i;Ljava/lang/Runnable;)V

    goto :goto_2

    :cond_7
    new-instance v0, Lt2/w0;

    sget-object v5, Lt2/w0;->c:Lt2/s;

    invoke-direct {v0, v5}, Lb2/a;-><init>(Lb2/h;)V

    invoke-interface {p1, v0}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object p1

    iput-object v3, v2, Ly2/h;->g:Ljava/lang/Object;

    iput v4, v2, Lt2/B;->d:I

    invoke-virtual {p2, p1, v2}, Lt2/r;->l(Lb2/i;Ljava/lang/Runnable;)V

    :goto_2
    move-object p1, v1

    :goto_3
    sget-object p2, Lc2/a;->b:Lc2/a;

    if-ne p1, p2, :cond_8

    goto :goto_4

    :cond_8
    move-object p1, v3

    :goto_4
    if-ne p1, v1, :cond_9

    return-object v1

    :cond_9
    :goto_5
    return-object v3
.end method
