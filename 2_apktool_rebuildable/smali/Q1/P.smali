.class public final LQ1/P;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:Ljava/text/SimpleDateFormat;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:LQ1/V;


# direct methods
.method public constructor <init>(LQ1/V;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LQ1/P;->e:LQ1/V;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance v0, LQ1/P;

    iget-object v1, p0, LQ1/P;->e:LQ1/V;

    invoke-direct {v0, v1, p2}, LQ1/P;-><init>(LQ1/V;Lb2/d;)V

    iput-object p1, v0, LQ1/P;->d:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LQ1/P;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LQ1/P;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LQ1/P;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LQ1/P;->c:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, LQ1/P;->b:Ljava/text/SimpleDateFormat;

    iget-object v3, p0, LQ1/P;->d:Ljava/lang/Object;

    check-cast v3, Lt2/t;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LQ1/P;->d:Ljava/lang/Object;

    check-cast p1, Lt2/t;

    new-instance v1, Ljava/text/SimpleDateFormat;

    const-string v3, "HH:mm"

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v4

    invoke-direct {v1, v3, v4}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    move-object v3, p1

    :cond_2
    :goto_0
    invoke-static {v3}, Lt2/v;->o(Lt2/t;)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, LQ1/P;->e:LQ1/V;

    iget-object p1, p1, LQ1/V;->m:Lw2/v;

    new-instance v4, Ljava/util/Date;

    invoke-direct {v4}, Ljava/util/Date;-><init>()V

    invoke-virtual {v1, v4}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lw2/v;->g(Ljava/lang/Object;)V

    iput-object v3, p0, LQ1/P;->d:Ljava/lang/Object;

    iput-object v1, p0, LQ1/P;->b:Ljava/text/SimpleDateFormat;

    iput v2, p0, LQ1/P;->c:I

    const-wide/16 v4, 0x3e8

    invoke-static {v4, v5, p0}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_3
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
