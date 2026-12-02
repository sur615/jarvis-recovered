.class public final synthetic LJ0/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LJ0/a;->a:I

    iput-object p2, p0, LJ0/a;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2

    iget-object v0, p0, LJ0/a;->b:Ljava/lang/Object;

    iget v1, p0, LJ0/a;->a:I

    packed-switch v1, :pswitch_data_0

    sget p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->M:I

    check-cast v0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    invoke-virtual {v0}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->v()LJ1/b;

    move-result-object p1

    iget-object p1, p1, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    const-string v1, "key_owner_voice_enabled"

    invoke-interface {p1, v1, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    invoke-virtual {v0}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->w()V

    return-void

    :pswitch_0
    check-cast v0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->Q()LJ1/b;

    move-result-object p1

    iget-object p1, p1, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    const-string v1, "key_silent_execution_mode"

    invoke-interface {p1, v1, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    if-eqz p2, :cond_0

    const-string p1, "Silent Execution Mode Enabled"

    goto :goto_0

    :cond_0
    const-string p1, "Silent Execution Mode Disabled"

    :goto_0
    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object p2

    const/4 v0, 0x0

    invoke-static {p2, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void

    :pswitch_1
    check-cast v0, Lcom/google/android/material/chip/Chip;

    iget-object v0, v0, Lcom/google/android/material/chip/Chip;->j:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p2}, Landroid/widget/CompoundButton$OnCheckedChangeListener;->onCheckedChanged(Landroid/widget/CompoundButton;Z)V

    :cond_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
