.class public final LT1/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT1/g;->a:Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;

    return-void
.end method


# virtual methods
.method public final pageReady()V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    new-instance v0, LD/a;

    iget-object v1, p0, LT1/g;->a:Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;

    const/4 v2, 0x4

    invoke-direct {v0, v2, v1}, LD/a;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final selectAvatar(Ljava/lang/String;)V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    const-string v0, "name"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, LF/n;

    iget-object v1, p0, LT1/g;->a:Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2, p1}, LF/n;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-virtual {v1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
