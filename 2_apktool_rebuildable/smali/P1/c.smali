.class public final LP1/c;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:LP1/e;


# direct methods
.method public constructor <init>(LP1/e;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LP1/c;->c:LP1/e;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LP1/c;

    iget-object v0, p0, LP1/c;->c:LP1/e;

    invoke-direct {p1, v0, p2}, LP1/c;-><init>(LP1/e;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LP1/c;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LP1/c;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LP1/c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lc2/a;->b:Lc2/a;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LP1/c;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-eq v1, v2, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    new-instance p1, LX1/b;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LP1/c;->c:LP1/e;

    invoke-virtual {p1}, Ld0/t;->J()Lh/i;

    move-result-object v1

    check-cast v1, Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-virtual {v1}, Lcom/jarvis/assistant/ui/home/MainActivity;->w()LQ1/V;

    move-result-object v1

    new-instance v3, LH1/E;

    const/4 v4, 0x2

    invoke-direct {v3, p1, v4}, LH1/E;-><init>(Landroid/content/ComponentCallbacks;I)V

    iput v2, p0, LP1/c;->b:I

    iget-object p1, v1, LQ1/V;->h:Ll0/d;

    iget-object p1, p1, Ll0/d;->c:Ljava/lang/Object;

    check-cast p1, Lw2/n;

    check-cast p1, Lw2/v;

    invoke-virtual {p1, v3, p0}, Lw2/v;->h(Lw2/e;Lb2/d;)Ljava/lang/Object;

    return-object v0
.end method
