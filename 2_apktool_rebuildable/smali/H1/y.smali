.class public final LH1/y;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/l;


# instance fields
.field public b:I

.field public final synthetic c:Lcom/jarvis/assistant/JarvisApp;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/JarvisApp;Ljava/lang/String;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LH1/y;->c:Lcom/jarvis/assistant/JarvisApp;

    iput-object p2, p0, LH1/y;->d:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Lb2/d;)Lb2/d;
    .locals 3

    new-instance v0, LH1/y;

    iget-object v1, p0, LH1/y;->c:Lcom/jarvis/assistant/JarvisApp;

    iget-object v2, p0, LH1/y;->d:Ljava/lang/String;

    invoke-direct {v0, v1, v2, p1}, LH1/y;-><init>(Lcom/jarvis/assistant/JarvisApp;Ljava/lang/String;Lb2/d;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lb2/d;

    invoke-virtual {p0, p1}, LH1/y;->create(Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LH1/y;

    sget-object v0, LX1/j;->a:LX1/j;

    invoke-virtual {p1, v0}, LH1/y;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LH1/y;->b:I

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

    iget-object p1, p0, LH1/y;->c:Lcom/jarvis/assistant/JarvisApp;

    invoke-virtual {p1}, Lcom/jarvis/assistant/JarvisApp;->c()LE1/e;

    move-result-object p1

    iget-object v1, p0, LH1/y;->d:Ljava/lang/String;

    invoke-static {v1}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iput v2, p0, LH1/y;->b:I

    invoke-virtual {p1, v1, p0}, LE1/e;->g(Ljava/util/List;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    return-object p1
.end method
