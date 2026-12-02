.class public final LO1/b;
.super Landroidx/webkit/WebViewClientCompat;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LO1/b;->b:I

    iput-object p2, p0, LO1/b;->c:Ljava/lang/Object;

    invoke-direct {p0}, Landroidx/webkit/WebViewClientCompat;-><init>()V

    return-void
.end method


# virtual methods
.method public onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 5

    iget v0, p0, LO1/b;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    return-void

    :pswitch_0
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    sget p1, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->E:I

    iget-object p1, p0, LO1/b;->c:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->x()LJ1/b;

    move-result-object p2

    invoke-virtual {p2}, LJ1/b;->k()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->v(Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;Ljava/lang/String;)V

    iget-object p2, p1, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->B:Landroid/webkit/WebView;

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    const v1, 0x7f040484

    invoke-static {p1, v1}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->w(Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;I)Ljava/lang/String;

    move-result-object v1

    const v2, 0x7f04046e

    invoke-static {p1, v2}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->w(Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;I)Ljava/lang/String;

    move-result-object p1

    const-string v2, "window.setGalleryTheme && window.setGalleryTheme(\'#"

    const-string v3, "\', \'#"

    const-string v4, "\')"

    invoke-static {v2, v1, v3, p1, v4}, LC1/a;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1, v0}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    return-void

    :cond_0
    const-string p1, "avatarGallery"

    invoke-static {p1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;
    .locals 1

    iget v0, p0, LO1/b;->b:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "view"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "request"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, LO1/b;->c:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;

    iget-object p1, p1, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->D:LC2/m;

    if-eqz p1, :cond_0

    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object p2

    invoke-virtual {p1, p2}, LC2/m;->d(Landroid/net/Uri;)Landroid/webkit/WebResourceResponse;

    move-result-object p1

    return-object p1

    :cond_0
    const-string p1, "assetLoader"

    invoke-static {p1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    :pswitch_0
    const-string v0, "view"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "request"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, LO1/b;->c:Ljava/lang/Object;

    check-cast p1, LO1/c;

    iget-object p1, p1, LO1/c;->c:LC2/m;

    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object p2

    invoke-virtual {p1, p2}, LC2/m;->d(Landroid/net/Uri;)Landroid/webkit/WebResourceResponse;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
