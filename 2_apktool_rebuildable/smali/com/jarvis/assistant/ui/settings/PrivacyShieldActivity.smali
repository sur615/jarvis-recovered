.class public final Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;
.super Lh/i;
.source "SourceFile"


# static fields
.field public static final synthetic C:I


# instance fields
.field public B:Lh1/o;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lh/i;-><init>()V

    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 10

    invoke-static {p0}, LS2/a;->d(Landroid/app/Activity;)V

    invoke-super {p0, p1}, Lh/i;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p1

    const v0, 0x7f0c0023

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-virtual {p1, v0, v2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    const v0, 0x7f09006d

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v5, v1

    check-cast v5, Landroid/widget/ImageButton;

    if-eqz v5, :cond_6

    const v0, 0x7f090082

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Landroid/widget/LinearLayout;

    if-eqz v6, :cond_6

    const v0, 0x7f090083

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v7, v1

    check-cast v7, Landroid/widget/LinearLayout;

    if-eqz v7, :cond_6

    const v0, 0x7f090084

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v8, v1

    check-cast v8, Landroid/widget/LinearLayout;

    if-eqz v8, :cond_6

    const v0, 0x7f090085

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Landroid/widget/LinearLayout;

    if-eqz v9, :cond_6

    new-instance v0, Lh1/o;

    check-cast p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    move-object v3, v0

    move-object v4, p1

    invoke-direct/range {v3 .. v9}, Lh1/o;-><init>(Landroid/view/ViewGroup;Landroid/widget/ImageButton;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V

    iput-object v0, p0, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->B:Lh1/o;

    invoke-virtual {p0, p1}, Lh/i;->setContentView(Landroid/view/View;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->B:Lh1/o;

    const-string v0, "binding"

    if-eqz p1, :cond_5

    iget-object p1, p1, Lh1/o;->a:Ljava/lang/Object;

    check-cast p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    const-string v1, "getRoot(...)"

    invoke-static {v1, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LS2/a;->c(Landroid/view/View;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->B:Lh1/o;

    if-eqz p1, :cond_4

    new-instance v1, LT1/j;

    const/4 v3, 0x0

    invoke-direct {v1, p0, v3}, LT1/j;-><init>(Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;I)V

    iget-object p1, p1, Lh1/o;->b:Ljava/lang/Object;

    check-cast p1, Landroid/widget/ImageButton;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->B:Lh1/o;

    if-eqz p1, :cond_3

    new-instance v1, LT1/j;

    const/4 v3, 0x1

    invoke-direct {v1, p0, v3}, LT1/j;-><init>(Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;I)V

    iget-object p1, p1, Lh1/o;->d:Ljava/lang/Object;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->B:Lh1/o;

    if-eqz p1, :cond_2

    new-instance v1, LT1/j;

    const/4 v3, 0x2

    invoke-direct {v1, p0, v3}, LT1/j;-><init>(Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;I)V

    iget-object p1, p1, Lh1/o;->e:Ljava/lang/Object;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->B:Lh1/o;

    if-eqz p1, :cond_1

    new-instance v1, LT1/j;

    const/4 v3, 0x3

    invoke-direct {v1, p0, v3}, LT1/j;-><init>(Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;I)V

    iget-object p1, p1, Lh1/o;->c:Ljava/lang/Object;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;->B:Lh1/o;

    if-eqz p1, :cond_0

    new-instance v0, LT1/j;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, LT1/j;-><init>(Lcom/jarvis/assistant/ui/settings/PrivacyShieldActivity;I)V

    iget-object p1, p1, Lh1/o;->f:Ljava/lang/Object;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void

    :cond_0
    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_1
    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_2
    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_3
    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_4
    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_5
    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_6
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Missing required view with ID: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final v(Ljava/lang/String;)V
    .locals 2

    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.VIEW"

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method
