.class public final LQ1/F;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/jarvis/assistant/ui/home/MainActivity;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/ui/home/MainActivity;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LQ1/F;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance v0, LQ1/F;

    iget-object v1, p0, LQ1/F;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-direct {v0, v1, p2}, LQ1/F;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;Lb2/d;)V

    iput-object p1, v0, LQ1/F;->b:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LQ1/F;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LQ1/F;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LQ1/F;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LQ1/F;->b:Ljava/lang/Object;

    check-cast p1, Lt2/t;

    new-instance v0, LQ1/D;

    iget-object v1, p0, LQ1/F;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LQ1/D;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;Lb2/d;)V

    const/4 v3, 0x3

    invoke-static {p1, v2, v2, v0, v3}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    new-instance v0, LQ1/E;

    invoke-direct {v0, v1, v2}, LQ1/E;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;Lb2/d;)V

    invoke-static {p1, v2, v2, v0, v3}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
