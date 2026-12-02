.class public final LH1/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw2/e;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Landroid/content/ComponentCallbacks;


# direct methods
.method public synthetic constructor <init>(Landroid/content/ComponentCallbacks;I)V
    .locals 0

    iput p2, p0, LH1/E;->b:I

    iput-object p1, p0, LH1/E;->c:Landroid/content/ComponentCallbacks;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LH1/E;->b:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/util/List;

    iget-object p2, p0, LH1/E;->c:Landroid/content/ComponentCallbacks;

    check-cast p2, LP1/e;

    iget-object v0, p2, LP1/e;->W:LP1/j;

    new-instance v1, LF/n;

    const/4 v2, 0x1

    invoke-direct {v1, p1, v2, p2}, LF/n;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    iget-object p2, v0, Ll0/H;->d:Ll0/f;

    invoke-virtual {p2, p1, v1}, Ll0/f;->b(Ljava/util/List;LF/n;)V

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->F0:Lw2/v;

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LH1/E;->c:Landroid/content/ComponentCallbacks;

    check-cast p1, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object p2, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->n0:Lorg/vosk/android/SpeechService;

    if-nez p2, :cond_0

    invoke-static {p1}, Lcom/jarvis/assistant/background/JarvisConversationService;->G(Lcom/jarvis/assistant/background/JarvisConversationService;)V

    :cond_0
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :pswitch_1
    check-cast p1, LX1/d;

    iget-object v0, p1, LX1/d;->b:Ljava/lang/Object;

    check-cast v0, LB1/o;

    iget-object p1, p1, LX1/d;->c:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iget-object v1, p0, LH1/E;->c:Landroid/content/ComponentCallbacks;

    check-cast v1, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->c:LO1/c;

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    invoke-virtual {v2, v0, p1}, LO1/c;->g(LB1/o;Z)Z

    move-result p1

    const/4 v2, 0x1

    if-ne p1, v2, :cond_1

    move v3, v2

    :cond_1
    sget-object p1, LX1/j;->a:LX1/j;

    if-eqz v0, :cond_2

    if-nez v3, :cond_2

    iget-object v2, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->e:Ljava/lang/String;

    iget-object v0, v0, LB1/o;->a:Ljava/lang/String;

    invoke-static {v2, v0}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    iput-object v0, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->e:Ljava/lang/String;

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->S0:Lw2/q;

    const-string v1, "Task progress is shown inside JARVIS Home. Allow Display over other apps if you want the floating task panel over Instagram, Spotify, and Chrome."

    invoke-virtual {v0, v1, p2}, Lw2/q;->a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object p2

    sget-object v0, Lc2/a;->b:Lc2/a;

    if-ne p2, v0, :cond_2

    move-object p1, p2

    :cond_2
    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
