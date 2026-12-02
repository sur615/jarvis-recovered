.class public final Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;
.super Lh/i;
.source "SourceFile"


# static fields
.field public static final synthetic C:I


# instance fields
.field public B:LL1/b;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lh/i;-><init>()V

    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 13

    invoke-static {p0}, LS2/a;->d(Landroid/app/Activity;)V

    invoke-super {p0, p1}, Lh/i;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p1

    const v0, 0x7f0c001d

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-virtual {p1, v0, v2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    const v0, 0x7f09006d

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageButton;

    if-eqz v1, :cond_a

    const v0, 0x7f090073

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Lcom/google/android/material/button/MaterialButton;

    if-eqz v3, :cond_a

    const v0, 0x7f09007f

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/LinearLayout;

    if-eqz v4, :cond_a

    const v0, 0x7f090080

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/LinearLayout;

    if-eqz v5, :cond_a

    const v0, 0x7f090081

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/LinearLayout;

    if-eqz v6, :cond_a

    const v0, 0x7f090086

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Lcom/google/android/material/button/MaterialButton;

    if-eqz v7, :cond_a

    const v0, 0x7f090087

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v8

    check-cast v8, Lcom/google/android/material/button/MaterialButton;

    if-eqz v8, :cond_a

    const v0, 0x7f090094

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Lcom/google/android/material/button/MaterialButton;

    if-eqz v9, :cond_a

    const v0, 0x7f0900f1

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v10

    if-eqz v10, :cond_a

    const v0, 0x7f09029b

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v11

    check-cast v11, Landroid/widget/TextView;

    if-eqz v11, :cond_a

    const v0, 0x7f0902a8

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v12

    check-cast v12, Landroid/widget/TextView;

    if-eqz v12, :cond_a

    new-instance v0, LL1/b;

    check-cast p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p1, v0, LL1/b;->a:Ljava/lang/Object;

    iput-object v1, v0, LL1/b;->b:Ljava/lang/Object;

    iput-object v3, v0, LL1/b;->c:Ljava/lang/Object;

    iput-object v4, v0, LL1/b;->g:Ljava/lang/Object;

    iput-object v5, v0, LL1/b;->h:Ljava/lang/Object;

    iput-object v6, v0, LL1/b;->i:Ljava/lang/Object;

    iput-object v7, v0, LL1/b;->d:Ljava/lang/Object;

    iput-object v8, v0, LL1/b;->e:Ljava/lang/Object;

    iput-object v9, v0, LL1/b;->f:Ljava/lang/Object;

    iput-object v10, v0, LL1/b;->j:Ljava/lang/Object;

    iput-object v11, v0, LL1/b;->k:Ljava/lang/Object;

    iput-object v12, v0, LL1/b;->l:Ljava/lang/Object;

    iput-object v0, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    invoke-virtual {p0, p1}, Lh/i;->setContentView(Landroid/view/View;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    const-string v0, "binding"

    if-eqz p1, :cond_9

    iget-object p1, p1, LL1/b;->a:Ljava/lang/Object;

    check-cast p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    const-string v1, "getRoot(...)"

    invoke-static {v1, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LS2/a;->c(Landroid/view/View;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz p1, :cond_8

    new-instance v1, LT1/d;

    const/4 v3, 0x0

    invoke-direct {v1, p0, v3}, LT1/d;-><init>(Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;I)V

    iget-object p1, p1, LL1/b;->b:Ljava/lang/Object;

    check-cast p1, Landroid/widget/ImageButton;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz p1, :cond_7

    new-instance v1, LT1/d;

    const/4 v3, 0x1

    invoke-direct {v1, p0, v3}, LT1/d;-><init>(Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;I)V

    iget-object p1, p1, LL1/b;->f:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz p1, :cond_6

    new-instance v1, LT1/d;

    const/4 v3, 0x2

    invoke-direct {v1, p0, v3}, LT1/d;-><init>(Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;I)V

    iget-object p1, p1, LL1/b;->d:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz p1, :cond_5

    new-instance v1, LT1/d;

    const/4 v3, 0x3

    invoke-direct {v1, p0, v3}, LT1/d;-><init>(Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;I)V

    iget-object p1, p1, LL1/b;->e:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz p1, :cond_4

    new-instance v1, LT1/d;

    const/4 v3, 0x4

    invoke-direct {v1, p0, v3}, LT1/d;-><init>(Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;I)V

    iget-object p1, p1, LL1/b;->c:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz p1, :cond_3

    new-instance v1, LT1/d;

    const/4 v3, 0x5

    invoke-direct {v1, p0, v3}, LT1/d;-><init>(Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;I)V

    iget-object p1, p1, LL1/b;->i:Ljava/lang/Object;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz p1, :cond_2

    new-instance v1, LT1/d;

    const/4 v3, 0x6

    invoke-direct {v1, p0, v3}, LT1/d;-><init>(Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;I)V

    iget-object p1, p1, LL1/b;->g:Ljava/lang/Object;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz p1, :cond_1

    new-instance v1, LT1/d;

    const/4 v3, 0x7

    invoke-direct {v1, p0, v3}, LT1/d;-><init>(Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;I)V

    iget-object p1, p1, LL1/b;->h:Ljava/lang/Object;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz p1, :cond_0

    new-instance v0, LT1/d;

    const/16 v1, 0x8

    invoke-direct {v0, p0, v1}, LT1/d;-><init>(Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;I)V

    iget-object p1, p1, LL1/b;->l:Ljava/lang/Object;

    check-cast p1, Landroid/widget/TextView;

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
    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_7
    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_8
    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_9
    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_a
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

.method public final onResume()V
    .locals 5

    invoke-super {p0}, Lh/i;->onResume()V

    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    const-class v1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "/"

    invoke-static {v0, v2, v1}, Lt/a;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    const-string v2, "enabled_accessibility_services"

    invoke-static {v1, v2}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_1

    move v0, v2

    goto :goto_0

    :cond_1
    invoke-static {v1, v0, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    :goto_0
    const/4 v1, 0x0

    const-string v2, "binding"

    if-eqz v0, :cond_6

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz v0, :cond_5

    iget-object v0, v0, LL1/b;->j:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    const v3, 0x7f060326

    invoke-static {p0, v3}, LE/b;->a(Landroid/content/Context;I)I

    move-result v4

    invoke-static {v4}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v4

    invoke-virtual {v0, v4}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz v0, :cond_4

    iget-object v0, v0, LL1/b;->k:Ljava/lang/Object;

    check-cast v0, Landroid/widget/TextView;

    const-string v4, "HANDS-FREE SERVICE: ACTIVE"

    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz v0, :cond_3

    iget-object v0, v0, LL1/b;->k:Ljava/lang/Object;

    check-cast v0, Landroid/widget/TextView;

    invoke-static {p0, v3}, LE/b;->a(Landroid/content/Context;I)I

    move-result v3

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz v0, :cond_2

    iget-object v0, v0, LL1/b;->f:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    const-string v1, "Accessibility Service is Active"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_3
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_5
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_6
    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz v0, :cond_a

    iget-object v0, v0, LL1/b;->j:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    const v3, 0x7f060327

    invoke-static {p0, v3}, LE/b;->a(Landroid/content/Context;I)I

    move-result v4

    invoke-static {v4}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v4

    invoke-virtual {v0, v4}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz v0, :cond_9

    iget-object v0, v0, LL1/b;->k:Ljava/lang/Object;

    check-cast v0, Landroid/widget/TextView;

    const-string v4, "SERVICE DISABLED \u2022 TAP TO ENABLE"

    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz v0, :cond_8

    iget-object v0, v0, LL1/b;->k:Ljava/lang/Object;

    check-cast v0, Landroid/widget/TextView;

    invoke-static {p0, v3}, LE/b;->a(Landroid/content/Context;I)I

    move-result v3

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/HandsFreeActivity;->B:LL1/b;

    if-eqz v0, :cond_7

    iget-object v0, v0, LL1/b;->f:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    const-string v1, "Enable Accessibility Service"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_1
    return-void

    :cond_7
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_8
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_9
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_a
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1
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

    goto :goto_0

    :catch_0
    const-string p1, "Unable to open link"

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :goto_0
    return-void
.end method
