.class public final Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;
.super Lh/i;
.source "SourceFile"


# static fields
.field public static final synthetic E:I


# instance fields
.field public B:Landroid/webkit/WebView;

.field public C:Landroidx/appcompat/widget/SwitchCompat;

.field public D:LC2/m;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lh/i;-><init>()V

    return-void
.end method

.method public static final v(Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;Ljava/lang/String;)V
    .locals 3

    iget-object p0, p0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->B:Landroid/webkit/WebView;

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "window.setSelectedAvatar && window.setSelectedAvatar(\'"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\')"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1, v0}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    return-void

    :cond_0
    const-string p0, "avatarGallery"

    invoke-static {p0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v0
.end method

.method public static final w(Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;I)Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p0

    const/4 v1, 0x1

    invoke-virtual {p0, p1, v0, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    sget-object p0, Ljava/util/Locale;->US:Ljava/util/Locale;

    const p1, 0xffffff

    iget v0, v0, Landroid/util/TypedValue;->data:I

    and-int/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    const-string v0, "%06X"

    invoke-static {p0, v0, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static x()LJ1/b;
    .locals 1

    sget-object v0, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object v0

    invoke-virtual {v0}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 10

    invoke-static {p0}, LS2/a;->d(Landroid/app/Activity;)V

    invoke-super {p0, p1}, Lh/i;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0c0020

    invoke-virtual {p0, p1}, Lh/i;->setContentView(I)V

    const p1, 0x7f0901cf

    invoke-virtual {p0, p1}, Lh/i;->findViewById(I)Landroid/view/View;

    move-result-object p1

    const-string v0, "findViewById(...)"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LS2/a;->c(Landroid/view/View;)V

    const p1, 0x7f09006d

    invoke-virtual {p0, p1}, Lh/i;->findViewById(I)Landroid/view/View;

    move-result-object p1

    new-instance v0, LP1/h;

    const/4 v1, 0x2

    invoke-direct {v0, v1, p0}, LP1/h;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f09025f

    invoke-virtual {p0, p1}, Lh/i;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/appcompat/widget/SwitchCompat;

    iput-object p1, p0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->C:Landroidx/appcompat/widget/SwitchCompat;

    const/4 v0, 0x0

    const-string v1, "overlaySwitch"

    if-eqz p1, :cond_c

    invoke-static {}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->x()LJ1/b;

    move-result-object v2

    invoke-virtual {v2}, LJ1/b;->r()Z

    move-result v2

    invoke-virtual {p1, v2}, Landroidx/appcompat/widget/SwitchCompat;->setChecked(Z)V

    const p1, 0x7f0901e9

    invoke-virtual {p0, p1}, Lh/i;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/RadioGroup;

    invoke-static {}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->x()LJ1/b;

    move-result-object v2

    invoke-virtual {v2}, LJ1/b;->m()Ljava/lang/String;

    move-result-object v2

    const-string v3, "working"

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const v2, 0x7f0901f0

    goto :goto_0

    :cond_0
    const v2, 0x7f0901ef

    :goto_0
    invoke-virtual {p1, v2}, Landroid/widget/RadioGroup;->check(I)V

    new-instance v2, LT1/e;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, LT1/e;-><init>(Lh/i;I)V

    invoke-virtual {p1, v2}, Landroid/widget/RadioGroup;->setOnCheckedChangeListener(Landroid/widget/RadioGroup$OnCheckedChangeListener;)V

    const v2, 0x7f090243

    invoke-virtual {p0, v2}, Lh/i;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Spinner;

    const-string v3, "right"

    const-string v4, "left"

    const-string v5, "top"

    const-string v6, "bottom"

    filled-new-array {v3, v4, v5, v6}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    new-instance v4, Lkotlin/jvm/internal/q;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->x()LJ1/b;

    move-result-object v5

    invoke-virtual {v5}, LJ1/b;->l()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v3, v5}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v5

    const/4 v6, 0x0

    if-gez v5, :cond_1

    move v5, v6

    :cond_1
    invoke-virtual {v2, v5}, Landroid/widget/AdapterView;->setSelection(I)V

    new-instance v5, LD/a;

    const/4 v7, 0x3

    invoke-direct {v5, v7, v4}, LD/a;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v2, v5}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    invoke-static {}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->x()LJ1/b;

    move-result-object v5

    invoke-virtual {v5}, LJ1/b;->r()Z

    move-result v5

    invoke-virtual {p1, v5}, Landroid/view/View;->setEnabled(Z)V

    invoke-static {}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->x()LJ1/b;

    move-result-object v5

    invoke-virtual {v5}, LJ1/b;->r()Z

    move-result v5

    invoke-virtual {v2, v5}, Landroid/widget/Spinner;->setEnabled(Z)V

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v5

    move v7, v6

    :goto_1
    if-ge v7, v5, :cond_2

    invoke-virtual {p1, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v8

    invoke-static {}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->x()LJ1/b;

    move-result-object v9

    invoke-virtual {v9}, LJ1/b;->r()Z

    move-result v9

    invoke-virtual {v8, v9}, Landroid/view/View;->setEnabled(Z)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :cond_2
    new-instance v5, LT1/h;

    invoke-direct {v5, v4, v3, p0}, LT1/h;-><init>(Lkotlin/jvm/internal/q;Ljava/util/List;Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;)V

    invoke-virtual {v2, v5}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    iget-object v3, p0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->C:Landroidx/appcompat/widget/SwitchCompat;

    if-eqz v3, :cond_b

    new-instance v1, LT1/f;

    invoke-direct {v1, p0, p1, v2}, LT1/f;-><init>(Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;Landroid/widget/RadioGroup;Landroid/widget/Spinner;)V

    invoke-virtual {v3, v1}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    const p1, 0x7f090057

    invoke-virtual {p0, p1}, Lh/i;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/webkit/WebView;

    iput-object p1, p0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->B:Landroid/webkit/WebView;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Lx0/d;

    invoke-direct {v1, p0}, Lx0/d;-><init>(Landroid/content/ContextWrapper;)V

    new-instance v2, LO/b;

    const-string v3, "/assets/"

    invoke-direct {v2, v3, v1}, LO/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LO/b;

    iget-object v3, v2, LO/b;->a:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v2, v2, LO/b;->b:Ljava/lang/Object;

    check-cast v2, Lx0/d;

    new-instance v4, Lx0/e;

    invoke-direct {v4, v3, v2}, Lx0/e;-><init>(Ljava/lang/String;Lx0/d;)V

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_3
    new-instance p1, LC2/m;

    invoke-direct {p1, v1}, LC2/m;-><init>(Ljava/util/ArrayList;)V

    iput-object p1, p0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->D:LC2/m;

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->B:Landroid/webkit/WebView;

    const-string v1, "avatarGallery"

    if-eqz p1, :cond_a

    invoke-virtual {p1, v6}, Landroid/webkit/WebView;->setBackgroundColor(I)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->B:Landroid/webkit/WebView;

    if-eqz p1, :cond_9

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    const/4 v2, 0x1

    invoke-virtual {p1, v2}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->B:Landroid/webkit/WebView;

    if-eqz p1, :cond_8

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, v2}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->B:Landroid/webkit/WebView;

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, v6}, Landroid/webkit/WebSettings;->setAllowFileAccess(Z)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->B:Landroid/webkit/WebView;

    if-eqz p1, :cond_6

    new-instance v2, LT1/g;

    invoke-direct {v2, p0}, LT1/g;-><init>(Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;)V

    const-string v3, "JarvisAvatarPicker"

    invoke-virtual {p1, v2, v3}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->B:Landroid/webkit/WebView;

    if-eqz p1, :cond_5

    new-instance v2, LO1/b;

    const/4 v3, 0x1

    invoke-direct {v2, v3, p0}, LO1/b;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p1, v2}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->B:Landroid/webkit/WebView;

    if-eqz p1, :cond_4

    const-string v0, "https://appassets.androidplatform.net/assets/overlay-toys/gallery.html"

    invoke-virtual {p1, v0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    return-void

    :cond_4
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v0

    :cond_5
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v0

    :cond_6
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v0

    :cond_7
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v0

    :cond_8
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v0

    :cond_9
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v0

    :cond_a
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v0

    :cond_b
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v0

    :cond_c
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v0
.end method

.method public final onDestroy()V
    .locals 4

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->B:Landroid/webkit/WebView;

    if-eqz v0, :cond_3

    const/4 v1, 0x0

    const-string v2, "avatarGallery"

    if-eqz v0, :cond_2

    const-string v3, "JarvisAvatarPicker"

    invoke-virtual {v0, v3}, Landroid/webkit/WebView;->removeJavascriptInterface(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->B:Landroid/webkit/WebView;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/webkit/WebView;->stopLoading()V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->B:Landroid/webkit/WebView;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/webkit/WebView;->destroy()V

    goto :goto_0

    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_3
    :goto_0
    invoke-super {p0}, Lh/i;->onDestroy()V

    return-void
.end method
