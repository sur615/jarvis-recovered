.class public final synthetic LT1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;I)V
    .locals 0

    iput p2, p0, LT1/d;->b:I

    iput-object p1, p0, LT1/d;->c:Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 5

    const/high16 p1, 0x10000000

    const-string v0, "android.settings.ACCESSIBILITY_SETTINGS"

    const-string v1, "context"

    const-string v2, "none"

    iget-object v3, p0, LT1/d;->c:Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;

    iget v4, p0, LT1/d;->b:I

    packed-switch v4, :pswitch_data_0

    sget p1, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->C:I

    invoke-virtual {v3, v2}, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->v(Ljava/lang/String;)V

    return-void

    :pswitch_0
    sget p1, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->C:I

    const-string p1, "https://www.instagram.com/jarvisxali"

    invoke-virtual {v3, p1}, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->v(Ljava/lang/String;)V

    return-void

    :pswitch_1
    sget p1, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->C:I

    const-string p1, "https://t.me/+DmyO7NFUia01YTVl"

    invoke-virtual {v3, p1}, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->v(Ljava/lang/String;)V

    return-void

    :pswitch_2
    sget p1, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->C:I

    invoke-virtual {v3, v2}, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->v(Ljava/lang/String;)V

    return-void

    :pswitch_3
    sget p1, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->C:I

    new-instance p1, Landroid/content/Intent;

    const-class v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    invoke-direct {p1, v3, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v3, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void

    :pswitch_4
    sget p1, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->C:I

    new-instance p1, Landroid/content/Intent;

    const-class v0, Lcom/jarvis/assistant/ui/permission/PermissionActivity;

    invoke-direct {p1, v3, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v3, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void

    :pswitch_5
    sget v2, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->C:I

    invoke-static {v1, v3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :try_start_0
    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {v3, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void

    :pswitch_6
    sget v2, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->C:I

    invoke-static {v1, v3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :try_start_1
    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {v3, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    return-void

    :pswitch_7
    sget p1, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->C:I

    invoke-virtual {v3}, Landroid/app/Activity;->finish()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
