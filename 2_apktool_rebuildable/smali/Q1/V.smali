.class public final LQ1/V;
.super Landroidx/lifecycle/a;
.source "SourceFile"


# instance fields
.field public final c:LJ1/b;

.field public final d:Ll0/d;

.field public final e:Ll0/d;

.field public final f:Ll0/d;

.field public final g:Ll0/d;

.field public final h:Ll0/d;

.field public final i:Lw2/v;

.field public final j:Ll0/d;

.field public final k:Lw2/v;

.field public final l:Ll0/d;

.field public final m:Lw2/v;

.field public final n:Lw2/v;

.field public final o:Lw2/q;

.field public final p:Ll0/d;

.field public final q:Lt2/m0;


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 4

    const-string v0, "application"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p1}, Landroidx/lifecycle/a;-><init>(Landroid/app/Application;)V

    check-cast p1, Lcom/jarvis/assistant/JarvisApp;

    invoke-virtual {p1}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v0

    iput-object v0, p0, LQ1/V;->c:LJ1/b;

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->E0:Ll0/d;

    iput-object v1, p0, LQ1/V;->d:Ll0/d;

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->K0:Ll0/d;

    iput-object v1, p0, LQ1/V;->e:Ll0/d;

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->P0:Ll0/d;

    iput-object v1, p0, LQ1/V;->f:Ll0/d;

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->I0:Ll0/d;

    iput-object v1, p0, LQ1/V;->g:Ll0/d;

    invoke-virtual {p1}, Lcom/jarvis/assistant/JarvisApp;->a()LG1/h;

    move-result-object p1

    iget-object p1, p1, LG1/h;->d:Ljava/lang/Object;

    check-cast p1, Ll0/d;

    iput-object p1, p0, LQ1/V;->h:Ll0/d;

    const-string p1, "key_mic_muted"

    iget-object v1, v0, LJ1/b;->a:Landroid/content/SharedPreferences;

    const/4 v2, 0x0

    invoke-interface {v1, p1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {p1}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object p1

    iput-object p1, p0, LQ1/V;->i:Lw2/v;

    new-instance v1, Ll0/d;

    const/16 v3, 0xb

    invoke-direct {v1, v3, p1}, Ll0/d;-><init>(ILjava/lang/Object;)V

    iput-object v1, p0, LQ1/V;->j:Ll0/d;

    const-string p1, "READY"

    invoke-static {p1}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object p1

    iput-object p1, p0, LQ1/V;->k:Lw2/v;

    new-instance v1, Ll0/d;

    const/16 v3, 0xb

    invoke-direct {v1, v3, p1}, Ll0/d;-><init>(ILjava/lang/Object;)V

    iput-object v1, p0, LQ1/V;->l:Ll0/d;

    const-string p1, ""

    invoke-static {p1}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object p1

    iput-object p1, p0, LQ1/V;->m:Lw2/v;

    invoke-virtual {v0}, LJ1/b;->i()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object p1

    iput-object p1, p0, LQ1/V;->n:Lw2/v;

    const/4 p1, 0x7

    invoke-static {v2, p1}, Lw2/r;->a(II)Lw2/q;

    move-result-object p1

    iput-object p1, p0, LQ1/V;->o:Lw2/q;

    new-instance v0, Ll0/d;

    const/16 v1, 0xa

    invoke-direct {v0, v1, p1}, Ll0/d;-><init>(ILjava/lang/Object;)V

    iput-object v0, p0, LQ1/V;->p:Ll0/d;

    invoke-static {p0}, Landroidx/lifecycle/Y;->g(LQ1/V;)Lh0/a;

    move-result-object p1

    sget-object v0, Lt2/C;->a:LA2/e;

    new-instance v1, LQ1/P;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LQ1/P;-><init>(LQ1/V;Lb2/d;)V

    const/4 v3, 0x2

    invoke-static {p1, v0, v2, v1, v3}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    move-result-object p1

    iput-object p1, p0, LQ1/V;->q:Lt2/m0;

    invoke-static {p0}, Landroidx/lifecycle/Y;->g(LQ1/V;)Lh0/a;

    move-result-object p1

    new-instance v0, LQ1/O;

    invoke-direct {v0, p0, v2}, LQ1/O;-><init>(LQ1/V;Lb2/d;)V

    const/4 v1, 0x3

    invoke-static {p1, v2, v2, v0, v1}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    invoke-static {p0}, Landroidx/lifecycle/Y;->g(LQ1/V;)Lh0/a;

    move-result-object p1

    new-instance v0, LQ1/L;

    invoke-direct {v0, p0, v2}, LQ1/L;-><init>(LQ1/V;Lb2/d;)V

    invoke-static {p1, v2, v2, v0, v1}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    invoke-static {p0}, Landroidx/lifecycle/Y;->g(LQ1/V;)Lh0/a;

    move-result-object p1

    new-instance v0, LQ1/M;

    invoke-direct {v0, p0, v2}, LQ1/M;-><init>(LQ1/V;Lb2/d;)V

    invoke-static {p1, v2, v2, v0, v1}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    return-void
.end method


# virtual methods
.method public final d()V
    .locals 2

    iget-object v0, p0, LQ1/V;->q:Lt2/m0;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    return-void
.end method
