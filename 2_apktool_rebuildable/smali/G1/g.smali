.class public final LG1/g;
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

    iput-object p1, p0, LG1/g;->b:LG1/h;

    iput-object p2, p0, LG1/g;->c:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance p1, LG1/g;

    iget-object v0, p0, LG1/g;->b:LG1/h;

    iget-object v1, p0, LG1/g;->c:Ljava/lang/String;

    invoke-direct {p1, v0, v1, p2}, LG1/g;-><init>(LG1/h;Ljava/lang/String;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LG1/g;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LG1/g;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LG1/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LG1/g;->b:LG1/h;

    iget-object p1, p1, LG1/h;->b:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/JarvisApp;

    iget-object v0, p0, LG1/g;->c:Ljava/lang/String;

    invoke-static {p1, v0}, La/a;->Q(Landroid/content/Context;Ljava/lang/String;)LG1/i;

    move-result-object p1

    iget-object p1, p1, LG1/i;->c:Ljava/lang/String;

    if-nez p1, :cond_0

    const-string p1, "Opening YouTube search."

    :cond_0
    return-object p1
.end method
