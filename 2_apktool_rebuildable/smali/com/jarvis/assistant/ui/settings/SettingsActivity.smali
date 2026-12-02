.class public final Lcom/jarvis/assistant/ui/settings/SettingsActivity;
.super Lh/i;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lh/i;-><init>()V

    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 0

    invoke-static {p0}, LS2/a;->d(Landroid/app/Activity;)V

    invoke-super {p0, p1}, Lh/i;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0c0024

    invoke-virtual {p0, p1}, Lh/i;->setContentView(I)V

    const p1, 0x7f090230

    invoke-virtual {p0, p1}, Lh/i;->findViewById(I)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {p1}, LS2/a;->c(Landroid/view/View;)V

    :cond_0
    return-void
.end method
