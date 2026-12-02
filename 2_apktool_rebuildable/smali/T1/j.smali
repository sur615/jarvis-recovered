.class public final synthetic LT1/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;I)V
    .locals 0

    iput p2, p0, LT1/j;->b:I

    iput-object p1, p0, LT1/j;->c:Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, LT1/j;->c:Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;

    iget v0, p0, LT1/j;->b:I

    packed-switch v0, :pswitch_data_0

    sget v0, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->C:I

    const-string v0, "https://youtube.com/@jarvisxali"

    invoke-virtual {p1, v0}, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->v(Ljava/lang/String;)V

    return-void

    :pswitch_0
    sget v0, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->C:I

    const-string v0, "https://www.instagram.com/jarvisxali"

    invoke-virtual {p1, v0}, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->v(Ljava/lang/String;)V

    return-void

    :pswitch_1
    sget v0, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->C:I

    const-string v0, "https://t.me/+DmyO7NFUia01YTVl"

    invoke-virtual {p1, v0}, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->v(Ljava/lang/String;)V

    return-void

    :pswitch_2
    sget v0, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->C:I

    const-string v0, "none"

    invoke-virtual {p1, v0}, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->v(Ljava/lang/String;)V

    return-void

    :pswitch_3
    sget v0, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->C:I

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
