.class public final synthetic LQ1/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:LQ1/v;


# direct methods
.method public synthetic constructor <init>(LQ1/v;I)V
    .locals 0

    iput p2, p0, LQ1/f;->b:I

    iput-object p1, p0, LQ1/f;->c:LQ1/v;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 8

    const/4 p1, 0x0

    const/4 v0, 0x0

    const/4 v1, 0x1

    iget v2, p0, LQ1/f;->b:I

    packed-switch v2, :pswitch_data_0

    iget-object p1, p0, LQ1/f;->c:LQ1/v;

    invoke-virtual {p1}, Ld0/t;->g()Lh/i;

    move-result-object p1

    instance-of v1, p1, Lcom/jarvis/assistant/ui/home/MainActivity;

    if-eqz v1, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/jarvis/assistant/ui/home/MainActivity;

    :cond_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/jarvis/assistant/ui/home/MainActivity;->y()V

    :cond_1
    return-void

    :pswitch_0
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LQ1/f;->c:LQ1/v;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/jarvis/assistant/ui/permission/PermissionActivity;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p1}, Ld0/t;->P(Landroid/content/Intent;)V

    return-void

    :pswitch_1
    iget-object p1, p0, LQ1/f;->c:LQ1/v;

    invoke-virtual {p1}, Ld0/t;->K()Landroid/content/Context;

    move-result-object p1

    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.settings.ACCESSIBILITY_SETTINGS"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void

    :pswitch_2
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LQ1/f;->c:LQ1/v;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p1}, Ld0/t;->P(Landroid/content/Intent;)V

    return-void

    :pswitch_3
    iget-object p1, p0, LQ1/f;->c:LQ1/v;

    invoke-virtual {p1}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v0

    const-string v1, "android.permission.ACCESS_FINE_LOCATION"

    invoke-static {v0, v1}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_3

    const-string v2, "android.permission.ACCESS_COARSE_LOCATION"

    invoke-static {v0, v2}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    filled-new-array {v1, v2}, [Ljava/lang/String;

    move-result-object v0

    iget-object p1, p1, LQ1/v;->e0:Ld0/n;

    invoke-virtual {p1, v0}, Ld0/n;->a(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    :goto_0
    invoke-virtual {p1}, LQ1/v;->R()V

    :goto_1
    return-void

    :pswitch_4
    iget-object v0, p0, LQ1/f;->c:LQ1/v;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Lcom/jarvis/assistant/data/model/GeminiConstants;->INSTANCE:Lcom/jarvis/assistant/data/model/GeminiConstants;

    invoke-virtual {v2}, Lcom/jarvis/assistant/data/model/GeminiConstants;->getSUPPORTED_LANGUAGES()Ljava/util/List;

    move-result-object v2

    new-array v3, p1, [Ljava/lang/String;

    invoke-interface {v2, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Ljava/lang/String;

    invoke-virtual {v0}, LQ1/v;->S()LJ1/b;

    move-result-object v3

    invoke-virtual {v3}, LJ1/b;->g()Ljava/lang/String;

    move-result-object v3

    array-length v4, v2

    move v5, p1

    :goto_2
    if-ge v5, v4, :cond_5

    aget-object v6, v2, v5

    invoke-static {v6, v3}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_4

    goto :goto_3

    :cond_4
    add-int/2addr v5, v1

    goto :goto_2

    :cond_5
    const/4 v5, -0x1

    :goto_3
    if-ltz v5, :cond_6

    goto :goto_4

    :cond_6
    move v5, p1

    :goto_4
    new-instance v3, LL0/b;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v4

    invoke-direct {v3, v4}, LL0/b;-><init>(Landroid/content/Context;)V

    const-string v4, "Select Conversation Language"

    iget-object v6, v3, LE0/e;->c:Ljava/lang/Object;

    check-cast v6, Lh/b;

    iput-object v4, v6, Lh/b;->d:Ljava/lang/CharSequence;

    move-object v4, v2

    check-cast v4, [Ljava/lang/CharSequence;

    new-instance v7, LQ1/e;

    invoke-direct {v7, v2, p1, v0}, LQ1/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    iput-object v4, v6, Lh/b;->n:[Ljava/lang/CharSequence;

    iput-object v7, v6, Lh/b;->p:Landroid/content/DialogInterface$OnClickListener;

    iput v5, v6, Lh/b;->s:I

    iput-boolean v1, v6, Lh/b;->r:Z

    const-string p1, "Cancel"

    iput-object p1, v6, Lh/b;->i:Ljava/lang/String;

    invoke-virtual {v3}, LE0/e;->d()V

    return-void

    :pswitch_5
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LQ1/f;->c:LQ1/v;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p1}, Ld0/t;->P(Landroid/content/Intent;)V

    return-void

    :pswitch_6
    iget-object v2, p0, LQ1/f;->c:LQ1/v;

    invoke-virtual {v2}, Ld0/t;->g()Lh/i;

    move-result-object v2

    instance-of v3, v2, Lcom/jarvis/assistant/ui/home/MainActivity;

    if-eqz v3, :cond_7

    move-object v0, v2

    check-cast v0, Lcom/jarvis/assistant/ui/home/MainActivity;

    :cond_7
    if-eqz v0, :cond_c

    sget-object v2, LW1/d;->s:LU0/e;

    invoke-virtual {v2}, LU0/e;->p()LW1/d;

    move-result-object v3

    iget-object v3, v3, LW1/d;->h:Ll0/d;

    iget-object v3, v3, Ll0/d;->c:Ljava/lang/Object;

    check-cast v3, Lw2/n;

    check-cast v3, Lw2/v;

    invoke-virtual {v3}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_9

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v2}, LU0/e;->p()LW1/d;

    move-result-object v1

    invoke-virtual {v1}, LW1/d;->d()V

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz v1, :cond_8

    invoke-virtual {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->R()V

    :cond_8
    const-string v1, "Screen sharing stopped."

    invoke-static {v0, v1, p1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_6

    :cond_9
    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->E0:Ll0/d;

    iget-object p1, p1, Ll0/d;->c:Ljava/lang/Object;

    check-cast p1, Lw2/n;

    check-cast p1, Lw2/v;

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_b

    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->M0:Ll0/d;

    iget-object p1, p1, Ll0/d;->c:Ljava/lang/Object;

    check-cast p1, Lw2/n;

    check-cast p1, Lw2/v;

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object p1

    const-string v2, "LIVE"

    invoke-static {p1, v2}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_a

    goto :goto_5

    :cond_a
    iget-object p1, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->M:Ld/h;

    iget-object v0, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->L:LX1/g;

    invoke-virtual {v0}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/projection/MediaProjectionManager;

    invoke-virtual {v0}, Landroid/media/projection/MediaProjectionManager;->createScreenCaptureIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "createScreenCaptureIntent(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Ld/h;->a(Ljava/lang/Object;)V

    goto :goto_6

    :cond_b
    :goto_5
    const-string p1, "Start Jarvis and wait for LIVE before sharing your screen."

    invoke-static {v0, p1, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :cond_c
    :goto_6
    return-void

    :pswitch_7
    new-instance p1, LH1/d;

    iget-object v0, p0, LQ1/f;->c:LQ1/v;

    invoke-direct {p1, v0, v1}, LH1/d;-><init>(Landroid/content/ComponentCallbacks;I)V

    invoke-virtual {v0, p1}, LQ1/v;->U(Lk2/a;)V

    return-void

    :pswitch_8
    iget-object p1, p0, LQ1/f;->c:LQ1/v;

    invoke-virtual {p1}, Ld0/t;->g()Lh/i;

    move-result-object p1

    instance-of v1, p1, Lcom/jarvis/assistant/ui/home/MainActivity;

    if-eqz v1, :cond_d

    move-object v0, p1

    check-cast v0, Lcom/jarvis/assistant/ui/home/MainActivity;

    :cond_d
    if-eqz v0, :cond_e

    const/4 p1, 0x2

    invoke-virtual {v0, p1}, Lcom/jarvis/assistant/ui/home/MainActivity;->z(I)V

    :cond_e
    return-void

    :pswitch_9
    iget-object p1, p0, LQ1/f;->c:LQ1/v;

    invoke-virtual {p1}, Ld0/t;->g()Lh/i;

    move-result-object p1

    instance-of v2, p1, Lcom/jarvis/assistant/ui/home/MainActivity;

    if-eqz v2, :cond_f

    move-object v0, p1

    check-cast v0, Lcom/jarvis/assistant/ui/home/MainActivity;

    :cond_f
    if-eqz v0, :cond_10

    invoke-virtual {v0, v1}, Lcom/jarvis/assistant/ui/home/MainActivity;->z(I)V

    :cond_10
    return-void

    :pswitch_a
    iget-object p1, p0, LQ1/f;->c:LQ1/v;

    const-string v0, "package:"

    :try_start_1
    new-instance v2, Landroid/content/Intent;

    const-string v3, "android.settings.action.MANAGE_OVERLAY_PERMISSION"

    invoke-virtual {p1}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    invoke-direct {v2, v3, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-virtual {p1, v2}, Ld0/t;->P(Landroid/content/Intent;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_7

    :catch_1
    invoke-virtual {p1}, Ld0/t;->K()Landroid/content/Context;

    move-result-object p1

    const-string v0, "Open Android Settings \u2192 Apps \u2192 JARVIS \u2192 Display over other apps."

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :goto_7
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
