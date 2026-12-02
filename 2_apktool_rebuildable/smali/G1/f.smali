.class public final LG1/f;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public final synthetic b:LG1/h;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(LG1/h;Ljava/lang/String;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LG1/f;->b:LG1/h;

    iput-object p2, p0, LG1/f;->c:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance p1, LG1/f;

    iget-object v0, p0, LG1/f;->b:LG1/h;

    iget-object v1, p0, LG1/f;->c:Ljava/lang/String;

    invoke-direct {p1, v0, v1, p2}, LG1/f;-><init>(LG1/h;Ljava/lang/String;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LG1/f;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LG1/f;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LG1/f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LG1/f;->b:LG1/h;

    iget-object v0, p1, LG1/h;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/JarvisApp;

    iget-object p1, p1, LG1/h;->c:Ljava/lang/Object;

    check-cast p1, LE2/c;

    invoke-virtual {p1}, LE2/c;->z()Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, LG1/f;->c:Ljava/lang/String;

    invoke-static {v0, v1, p1}, La/a;->P(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)LG1/i;

    move-result-object p1

    iget-object v0, p1, LG1/i;->c:Ljava/lang/String;

    if-nez v0, :cond_1

    iget-boolean p1, p1, LG1/i;->a:Z

    if-eqz p1, :cond_0

    const-string v0, "Playing on YouTube."

    goto :goto_0

    :cond_0
    const-string v0, "Failed to play on YouTube."

    :cond_1
    :goto_0
    return-object v0
.end method
