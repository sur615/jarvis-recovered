.class public final synthetic LQ1/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lh/i;


# direct methods
.method public synthetic constructor <init>(Lh/i;I)V
    .locals 0

    iput p2, p0, LQ1/x;->b:I

    iput-object p1, p0, LQ1/x;->c:Lh/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 2

    iget-object p1, p0, LQ1/x;->c:Lh/i;

    iget p2, p0, LQ1/x;->b:I

    packed-switch p2, :pswitch_data_0

    sget p2, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->M:I

    check-cast p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->v()LJ1/b;

    move-result-object p2

    iget-object p2, p2, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {p2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    const-string v0, "key_owner_voice_profile"

    invoke-interface {p2, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    const-string v0, "key_owner_voice_samples"

    invoke-interface {p2, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    const-string v0, "key_owner_voice_sample_count"

    invoke-interface {p2, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    const-string v0, "key_owner_voice_enabled"

    const/4 v1, 0x0

    invoke-interface {p2, v0, v1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    invoke-interface {p2}, Landroid/content/SharedPreferences$Editor;->apply()V

    iget-object p2, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->E:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->clear()V

    iput v1, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->F:I

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->w()V

    const-string p2, "Voice profile cleared"

    invoke-static {p1, p2, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void

    :pswitch_0
    sget p2, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    check-cast p1, Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-static {p1}, LK2/l;->y0(Landroid/content/Context;)V

    return-void

    :pswitch_1
    sget p2, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    check-cast p1, Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void

    :pswitch_2
    sget p2, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    const/4 p2, 0x2

    check-cast p1, Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-virtual {p1, p2}, Lcom/jarvis/assistant/ui/home/MainActivity;->z(I)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
