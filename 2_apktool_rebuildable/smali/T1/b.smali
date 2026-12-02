.class public final LT1/b;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

.field public final synthetic d:J


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;JLb2/d;)V
    .locals 0

    iput-object p1, p0, LT1/b;->b:Ljava/lang/String;

    iput-object p2, p0, LT1/b;->c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    iput-wide p3, p0, LT1/b;->d:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 6

    new-instance p1, LT1/b;

    iget-object v2, p0, LT1/b;->c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    iget-wide v3, p0, LT1/b;->d:J

    iget-object v1, p0, LT1/b;->b:Ljava/lang/String;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LT1/b;-><init>(Ljava/lang/String;Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;JLb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LT1/b;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LT1/b;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LT1/b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    const-string v0, "https://generativelanguage.googleapis.com/v1beta/models?key="

    sget-object v1, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    :try_start_0
    iget-object p1, p0, LT1/b;->b:Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, LB/j;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LB/j;-><init>(I)V

    invoke-virtual {v0, p1}, LB/j;->J(Ljava/lang/String;)V

    invoke-virtual {v0}, LB/j;->c()LI1/g;

    move-result-object p1

    iget-object v0, p0, LT1/b;->c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    iget-object v0, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->D:LC2/t;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LG2/j;

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, v2}, LG2/j;-><init>(LC2/t;LI1/g;Z)V

    invoke-virtual {v1}, LG2/j;->e()LC2/w;

    move-result-object p1

    iget-wide v0, p0, LT1/b;->d:J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sub-long/2addr v2, v0

    invoke-virtual {p1}, LC2/w;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, LX1/d;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    new-instance v4, Ljava/lang/Long;

    invoke-direct {v4, v2, v3}, Ljava/lang/Long;-><init>(J)V

    invoke-direct {v0, v1, v4}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    new-instance v0, LX1/d;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iget v2, p1, LC2/w;->e:I

    new-instance v3, Ljava/lang/Integer;

    invoke-direct {v3, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-direct {v0, v1, v3}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    const/4 v1, 0x0

    :try_start_2
    invoke-static {p1, v1}, LS2/a;->l(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :goto_1
    :try_start_3
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception v1

    :try_start_4
    invoke-static {p1, v0}, LS2/a;->l(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :catch_0
    new-instance v0, LX1/d;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v1, Ljava/lang/Integer;

    const/4 v2, -0x1

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    invoke-direct {v0, p1, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_2
    return-object v0
.end method
