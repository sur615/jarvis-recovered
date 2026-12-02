.class public final LH1/t;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:Lcom/jarvis/assistant/JarvisApp;

.field public final synthetic d:LS2/a;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/JarvisApp;LS2/a;Ljava/lang/String;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LH1/t;->c:Lcom/jarvis/assistant/JarvisApp;

    iput-object p2, p0, LH1/t;->d:LS2/a;

    iput-object p3, p0, LH1/t;->e:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 3

    new-instance p1, LH1/t;

    iget-object v0, p0, LH1/t;->d:LS2/a;

    iget-object v1, p0, LH1/t;->e:Ljava/lang/String;

    iget-object v2, p0, LH1/t;->c:Lcom/jarvis/assistant/JarvisApp;

    invoke-direct {p1, v2, v0, v1, p2}, LH1/t;-><init>(Lcom/jarvis/assistant/JarvisApp;LS2/a;Ljava/lang/String;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LH1/t;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LH1/t;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LH1/t;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget-object v0, p0, LH1/t;->e:Ljava/lang/String;

    const-string v1, "Command executed successfully: "

    sget-object v2, Lc2/a;->b:Lc2/a;

    iget v3, p0, LH1/t;->b:I

    iget-object v4, p0, LH1/t;->c:Lcom/jarvis/assistant/JarvisApp;

    const-string v5, "JarvisService"

    const/4 v6, 0x1

    if-eqz v3, :cond_1

    if-ne v3, v6, :cond_0

    :try_start_0
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    :try_start_1
    iget-object p1, v4, Lcom/jarvis/assistant/JarvisApp;->l:LB/j;

    const/4 v3, 0x0

    if-eqz p1, :cond_3

    iget-object v7, p0, LH1/t;->d:LS2/a;

    iput v6, p0, LH1/t;->b:I

    sget-object v6, Lt2/C;->a:LA2/e;

    sget-object v6, Ly2/o;->a:Lu2/d;

    new-instance v8, LC1/b;

    invoke-direct {v8, v7, p1, v3}, LC1/b;-><init>(LS2/a;LB/j;Lb2/d;)V

    invoke-static {v6, v8, p0}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_2

    return-object v2

    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " (source: "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v5, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v4}, Lcom/jarvis/assistant/JarvisApp;->b()Lh1/o;

    move-result-object v1

    invoke-virtual {v1, v0, p1}, Lh1/o;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    :cond_3
    const-string p1, "commandExecutor"

    invoke-static {p1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Command execution FAILED: "

    invoke-static {v1, v0, v5, p1}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :goto_2
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
