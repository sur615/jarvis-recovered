.class public final LH1/n;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public final synthetic b:Lcom/jarvis/assistant/background/JarvisConversationService;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:LJ1/b;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lcom/jarvis/assistant/JarvisApp;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;LJ1/b;Ljava/lang/String;Lcom/jarvis/assistant/JarvisApp;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LH1/n;->b:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object p2, p0, LH1/n;->c:Ljava/lang/String;

    iput-object p3, p0, LH1/n;->d:LJ1/b;

    iput-object p4, p0, LH1/n;->e:Ljava/lang/String;

    iput-object p5, p0, LH1/n;->f:Lcom/jarvis/assistant/JarvisApp;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 7

    new-instance p1, LH1/n;

    iget-object v4, p0, LH1/n;->e:Ljava/lang/String;

    iget-object v5, p0, LH1/n;->f:Lcom/jarvis/assistant/JarvisApp;

    iget-object v1, p0, LH1/n;->b:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, p0, LH1/n;->c:Ljava/lang/String;

    iget-object v3, p0, LH1/n;->d:LJ1/b;

    move-object v0, p1

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LH1/n;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;LJ1/b;Ljava/lang/String;Lcom/jarvis/assistant/JarvisApp;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LH1/n;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LH1/n;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LH1/n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->D0:Lw2/v;

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    sget-object v0, LX1/j;->a:LX1/j;

    if-nez p1, :cond_0

    return-object v0

    :cond_0
    new-instance p1, LM1/c;

    iget-object v1, p0, LH1/n;->d:LJ1/b;

    invoke-virtual {v1}, LJ1/b;->a()Ljava/lang/String;

    move-result-object v3

    iget-object v2, v1, LJ1/b;->a:Landroid/content/SharedPreferences;

    const-string v4, "key_voice"

    const-string v5, "Puck"

    invoke-interface {v2, v4, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_1

    move-object v4, v5

    goto :goto_0

    :cond_1
    move-object v4, v2

    :goto_0
    new-instance v6, LH1/m;

    iget-object v2, p0, LH1/n;->f:Lcom/jarvis/assistant/JarvisApp;

    iget-object v7, p0, LH1/n;->b:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-direct {v6, v7, v1, v2}, LH1/m;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;LJ1/b;Lcom/jarvis/assistant/JarvisApp;)V

    iget-object v2, p0, LH1/n;->c:Ljava/lang/String;

    iget-object v5, p0, LH1/n;->e:Ljava/lang/String;

    move-object v1, p1

    invoke-direct/range {v1 .. v6}, LM1/c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LH1/m;)V

    iget-object v1, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    const-string v2, "scope"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v1, p1, LM1/c;->k:Ly2/e;

    iget-object v1, p1, LM1/c;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {p1}, LM1/c;->c()V

    iput-object p1, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    return-object v0
.end method
