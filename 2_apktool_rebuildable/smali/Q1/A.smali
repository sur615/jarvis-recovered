.class public final synthetic LQ1/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld/b;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/jarvis/assistant/ui/home/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V
    .locals 0

    iput p2, p0, LQ1/A;->a:I

    iput-object p1, p0, LQ1/A;->b:Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 7

    const/4 v0, 0x1

    iget v1, p0, LQ1/A;->a:I

    packed-switch v1, :pswitch_data_0

    iget-object v1, p0, LQ1/A;->b:Lcom/jarvis/assistant/ui/home/MainActivity;

    check-cast p1, Ld/a;

    sget v2, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    const-string v2, "result"

    invoke-static {v2, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget v2, p1, Ld/a;->b:I

    const/4 v3, -0x1

    const/4 v4, 0x0

    if-ne v2, v3, :cond_7

    iget-object v2, p1, Ld/a;->c:Landroid/content/Intent;

    if-eqz v2, :cond_7

    :try_start_0
    sget-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->E0:Ll0/d;

    iget-object v2, v2, Ll0/d;->c:Ljava/lang/Object;

    check-cast v2, Lw2/n;

    check-cast v2, Lw2/v;

    invoke-virtual {v2}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_5

    sget-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->M0:Ll0/d;

    iget-object v2, v2, Ll0/d;->c:Ljava/lang/Object;

    check-cast v2, Lw2/n;

    check-cast v2, Lw2/v;

    invoke-virtual {v2}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    const-string v3, "LIVE"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    goto/16 :goto_2

    :cond_0
    sget-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz v2, :cond_4

    const-string v3, "JarvisService"

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1d

    if-lt v5, v6, :cond_1

    invoke-virtual {v2}, Lcom/jarvis/assistant/background/JarvisConversationService;->O()Landroid/app/Notification;

    move-result-object v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    invoke-static {v2, v5}, LA1/l;->w(Lcom/jarvis/assistant/background/JarvisConversationService;Landroid/app/Notification;)V

    const-string v2, "Foreground service elevated to include MEDIA_PROJECTION"

    invoke-static {v3, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Failed to elevate to MEDIA_PROJECTION: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v2, v1, Lcom/jarvis/assistant/ui/home/MainActivity;->L:LX1/g;

    invoke-virtual {v2}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/media/projection/MediaProjectionManager;

    iget v3, p1, Ld/a;->b:I

    iget-object p1, p1, Ld/a;->c:Landroid/content/Intent;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {v2, v3, p1}, Landroid/media/projection/MediaProjectionManager;->getMediaProjection(ILandroid/content/Intent;)Landroid/media/projection/MediaProjection;

    move-result-object p1

    new-instance v2, Landroid/util/DisplayMetrics;

    invoke-direct {v2}, Landroid/util/DisplayMetrics;-><init>()V

    invoke-virtual {v1}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v3

    invoke-interface {v3}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v3

    invoke-virtual {v3, v2}, Landroid/view/Display;->getRealMetrics(Landroid/util/DisplayMetrics;)V

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {p1, v2}, LK2/l;->H0(Landroid/media/projection/MediaProjection;Landroid/util/DisplayMetrics;)Z

    move-result p1

    if-nez p1, :cond_3

    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lcom/jarvis/assistant/background/JarvisConversationService;->R()V

    :cond_2
    const-string p1, "Android did not start screen capture. Please try again."

    invoke-static {v1, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_4

    :catch_1
    move-exception p1

    goto :goto_3

    :cond_3
    const-string p1, "Checking screen capture\u2026"

    invoke-static {v1, p1, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    invoke-static {v1}, Landroidx/lifecycle/Y;->e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;

    move-result-object p1

    new-instance v2, LQ1/I;

    const/4 v3, 0x0

    invoke-direct {v2, v1, v3}, LQ1/I;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;Lb2/d;)V

    const/4 v4, 0x3

    invoke-static {p1, v3, v3, v2, v4}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    goto :goto_4

    :cond_4
    :goto_1
    const-string p1, "Could not start Android\'s screen-capture service."

    invoke-static {v1, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_4

    :cond_5
    :goto_2
    const-string p1, "Start Jarvis and wait for LIVE before sharing your screen."

    invoke-static {v1, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_4

    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Error starting MediaProjection: "

    const-string v4, "MainActivity"

    invoke-static {v3, v2, v4, p1}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    sget-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    sget-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz v2, :cond_6

    invoke-virtual {v2}, Lcom/jarvis/assistant/background/JarvisConversationService;->R()V

    :cond_6
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Screen capture failed: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_4

    :cond_7
    const-string p1, "Screen capture permission denied."

    invoke-static {v1, p1, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :goto_4
    return-void

    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    sget v1, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    iget-object v1, p0, LQ1/A;->b:Lcom/jarvis/assistant/ui/home/MainActivity;

    if-eqz p1, :cond_8

    invoke-virtual {v1}, Lcom/jarvis/assistant/ui/home/MainActivity;->v()V

    goto :goto_5

    :cond_8
    const-string p1, "Notification permission is required to run in the background."

    invoke-static {v1, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :goto_5
    return-void

    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    sget v1, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    iget-object v1, p0, LQ1/A;->b:Lcom/jarvis/assistant/ui/home/MainActivity;

    if-eqz p1, :cond_9

    invoke-virtual {v1}, Lcom/jarvis/assistant/ui/home/MainActivity;->v()V

    goto :goto_6

    :cond_9
    const-string p1, "Microphone permission is required for voice conversation."

    invoke-static {v1, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :goto_6
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
