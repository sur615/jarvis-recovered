.class public final synthetic LH1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk2/a;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Landroid/content/ComponentCallbacks;


# direct methods
.method public synthetic constructor <init>(Landroid/content/ComponentCallbacks;I)V
    .locals 0

    iput p2, p0, LH1/d;->b:I

    iput-object p1, p0, LH1/d;->c:Landroid/content/ComponentCallbacks;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LH1/d;->b:I

    packed-switch v0, :pswitch_data_0

    sget v0, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    const-string v0, "media_projection"

    iget-object v1, p0, LH1/d;->c:Landroid/content/ComponentCallbacks;

    check-cast v1, Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-virtual {v1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Landroid/media/projection/MediaProjectionManager;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LH1/d;->c:Landroid/content/ComponentCallbacks;

    check-cast v0, LQ1/v;

    invoke-virtual {v0}, LQ1/v;->T()LQ1/V;

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->H0:Lw2/v;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :pswitch_1
    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, p0, LH1/d;->c:Landroid/content/ComponentCallbacks;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.jarvis.assistant.JarvisApp"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Lcom/jarvis/assistant/JarvisApp;

    invoke-virtual {v0}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
