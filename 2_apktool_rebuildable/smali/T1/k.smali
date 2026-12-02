.class public final synthetic LT1/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V
    .locals 0

    iput p2, p0, LT1/k;->b:I

    iput-object p1, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 8

    iget p1, p0, LT1/k;->b:I

    packed-switch p1, :pswitch_data_0

    const-string p1, "none"

    iget-object v0, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0, p1}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->S(Ljava/lang/String;)V

    return-void

    :pswitch_0
    const-string p1, "https://youtube.com/@jarvisxali"

    iget-object v0, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0, p1}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->S(Ljava/lang/String;)V

    return-void

    :pswitch_1
    const-string p1, "https://www.instagram.com/jarvisxali"

    iget-object v0, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0, p1}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->S(Ljava/lang/String;)V

    return-void

    :pswitch_2
    const-string p1, "none"

    iget-object v0, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0, p1}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->S(Ljava/lang/String;)V

    return-void

    :pswitch_3
    new-instance p1, LL0/b;

    iget-object v0, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    invoke-direct {p1, v1}, LL0/b;-><init>(Landroid/content/Context;)V

    const-string v1, "JARVIS App Identity"

    iget-object v2, p1, LE0/e;->c:Ljava/lang/Object;

    check-cast v2, Lh/b;

    iput-object v1, v2, Lh/b;->d:Ljava/lang/CharSequence;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LK2/l;->n(Landroid/content/Context;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_0

    const-string v1, "Unavailable"

    invoke-static {v1}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    :cond_0
    invoke-static {v0}, LK2/l;->n0(Landroid/content/Context;)Z

    move-result v3

    if-eqz v3, :cond_1

    const-string v3, "Matches the pinned release certificate"

    goto :goto_0

    :cond_1
    const-string v3, "NOT VERIFIED \u2014 release certificate pin missing or mismatched"

    :goto_0
    const/4 v4, 0x0

    const-string v5, ""

    const-string v6, "https://"

    invoke-static {v5, v6, v4}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v4

    if-eqz v4, :cond_2

    const-string v4, "Endpoint configured, but this build does not yet implement a remote verification protocol"

    goto :goto_1

    :cond_2
    const-string v4, "Remote publisher verification is not configured"

    :goto_1
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Developer: jarvisxali\nCopyright: jarvisxali\n"

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Official application ID: "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\nCurrent signing certificate SHA-256:\n"

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/16 v6, 0xa

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_2

    :cond_3
    const-string v0, "Local signature status: "

    invoke-virtual {v0, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v0, "Server status: "

    invoke-virtual {v0, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "toString(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v0, v2, Lh/b;->f:Ljava/lang/String;

    const-string v0, "Close"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, LL0/b;->e(Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V

    invoke-virtual {p1}, LE0/e;->d()V

    return-void

    :pswitch_4
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p1}, Ld0/t;->P(Landroid/content/Intent;)V

    return-void

    :pswitch_5
    new-instance p1, LT1/m;

    invoke-direct {p1}, LT1/m;-><init>()V

    iget-object v0, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0}, Ld0/t;->h()Ld0/I;

    move-result-object v0

    const/4 v1, 0x0

    iput-boolean v1, p1, Ld0/m;->i0:Z

    const/4 v2, 0x1

    iput-boolean v2, p1, Ld0/m;->j0:Z

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Ld0/a;

    invoke-direct {v3, v0}, Ld0/a;-><init>(Ld0/I;)V

    iput-boolean v2, v3, Ld0/a;->o:Z

    const-string v0, "ThemeSelectionBottomSheet"

    invoke-virtual {v3, v1, p1, v0, v2}, Ld0/a;->e(ILd0/t;Ljava/lang/String;I)V

    invoke-virtual {v3, v1}, Ld0/a;->d(Z)I

    return-void

    :pswitch_6
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p1}, Ld0/t;->P(Landroid/content/Intent;)V

    return-void

    :pswitch_7
    iget-object p1, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Landroid/widget/EditText;

    invoke-virtual {p1}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->Q()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, LJ1/b;->n()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_4

    const-string v1, "jarvisxali"

    :cond_4
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setSelection(I)V

    new-instance v1, LL0/b;

    invoke-virtual {p1}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v1, v2}, LL0/b;-><init>(Landroid/content/Context;)V

    const-string v2, "Operator Name"

    iget-object v3, v1, LE0/e;->c:Ljava/lang/Object;

    check-cast v3, Lh/b;

    iput-object v2, v3, Lh/b;->d:Ljava/lang/CharSequence;

    const-string v2, "Enter the name Jarvis should use to address you:"

    iput-object v2, v3, Lh/b;->f:Ljava/lang/String;

    iput-object v0, v3, Lh/b;->q:Landroid/view/View;

    new-instance v2, LQ1/e;

    const/4 v4, 0x3

    invoke-direct {v2, v0, v4, p1}, LQ1/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    const-string p1, "Save"

    invoke-virtual {v1, p1, v2}, LL0/b;->e(Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V

    const-string p1, "Cancel"

    iput-object p1, v3, Lh/b;->i:Ljava/lang/String;

    invoke-virtual {v1}, LE0/e;->d()V

    return-void

    :pswitch_8
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p1}, Ld0/t;->P(Landroid/content/Intent;)V

    return-void

    :pswitch_9
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/jarvis/assistant/ui/permission/PermissionActivity;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p1}, Ld0/t;->P(Landroid/content/Intent;)V

    return-void

    :pswitch_a
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p1}, Ld0/t;->P(Landroid/content/Intent;)V

    return-void

    :pswitch_b
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p1}, Ld0/t;->P(Landroid/content/Intent;)V

    return-void

    :pswitch_c
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/jarvis/assistant/ui/settings/PersonaActivity;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p1}, Ld0/t;->P(Landroid/content/Intent;)V

    return-void

    :pswitch_d
    iget-object p1, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lcom/jarvis/assistant/data/model/GeminiConstants;->INSTANCE:Lcom/jarvis/assistant/data/model/GeminiConstants;

    invoke-virtual {v0}, Lcom/jarvis/assistant/data/model/GeminiConstants;->getSUPPORTED_LANGUAGES()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/String;

    invoke-interface {v0, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    array-length v2, v0

    move v3, v1

    :goto_3
    if-ge v3, v2, :cond_6

    aget-object v4, v0, v3

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->Q()LJ1/b;

    move-result-object v5

    invoke-virtual {v5}, LJ1/b;->g()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_5

    goto :goto_4

    :cond_5
    add-int/lit8 v3, v3, 0x1

    goto :goto_3

    :cond_6
    const/4 v3, -0x1

    :goto_4
    if-ltz v3, :cond_7

    move v1, v3

    :cond_7
    new-instance v2, LL0/b;

    invoke-virtual {p1}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v3

    invoke-direct {v2, v3}, LL0/b;-><init>(Landroid/content/Context;)V

    const-string v3, "Select Conversation Language"

    iget-object v4, v2, LE0/e;->c:Ljava/lang/Object;

    check-cast v4, Lh/b;

    iput-object v3, v4, Lh/b;->d:Ljava/lang/CharSequence;

    move-object v3, v0

    check-cast v3, [Ljava/lang/CharSequence;

    new-instance v5, LQ1/e;

    const/4 v6, 0x2

    invoke-direct {v5, v0, v6, p1}, LQ1/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    iput-object v3, v4, Lh/b;->n:[Ljava/lang/CharSequence;

    iput-object v5, v4, Lh/b;->p:Landroid/content/DialogInterface$OnClickListener;

    iput v1, v4, Lh/b;->s:I

    const/4 p1, 0x1

    iput-boolean p1, v4, Lh/b;->r:Z

    const-string p1, "Cancel"

    iput-object p1, v4, Lh/b;->i:Ljava/lang/String;

    invoke-virtual {v2}, LE0/e;->d()V

    return-void

    :pswitch_e
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p1}, Ld0/t;->P(Landroid/content/Intent;)V

    return-void

    :pswitch_f
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LT1/k;->c:Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p1}, Ld0/t;->P(Landroid/content/Intent;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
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
