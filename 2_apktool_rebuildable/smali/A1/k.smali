.class public final LA1/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public b:I

.field public c:Z

.field public final synthetic d:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

.field public final synthetic e:Z

.field public final synthetic f:Landroid/os/Handler;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;ZLandroid/os/Handler;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA1/k;->d:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-boolean p2, p0, LA1/k;->e:Z

    iput-object p3, p0, LA1/k;->f:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    iget-object v0, p0, LA1/k;->d:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-virtual {v0}, Landroid/accessibilityservice/AccessibilityService;->getRootInActiveWindow()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v1

    const/4 v2, 0x1

    const/16 v3, 0x10

    if-eqz v1, :cond_4

    iget-boolean v4, p0, LA1/k;->c:Z

    const-string v5, "JarvisAccessibility"

    if-nez v4, :cond_3

    iget-boolean v4, p0, LA1/k;->e:Z

    invoke-static {v1, v4}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->A(Landroid/view/accessibility/AccessibilityNodeInfo;Z)Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->isClickable()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-virtual {v1, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->performAction(I)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->getParent()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->isClickable()Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-virtual {v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->getViewIdResourceName()Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_1

    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v6, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "toLowerCase(...)"

    invoke-static {v7, v6}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    const-string v6, ""

    :goto_0
    const-string v7, "header"

    const/4 v8, 0x0

    invoke-static {v6, v7, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v7

    if-nez v7, :cond_2

    const-string v7, "action_bar"

    invoke-static {v6, v7, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v7

    if-nez v7, :cond_2

    const-string v7, "toolbar"

    invoke-static {v6, v7, v8}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v6

    if-nez v6, :cond_2

    invoke-virtual {v4, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->performAction(I)Z

    move-result v4

    if-eqz v4, :cond_2

    goto :goto_1

    :cond_2
    new-instance v4, Landroid/graphics/Rect;

    invoke-direct {v4}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {v1, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->getBoundsInScreen(Landroid/graphics/Rect;)V

    invoke-virtual {v4}, Landroid/graphics/Rect;->width()I

    move-result v1

    if-lez v1, :cond_4

    invoke-virtual {v4}, Landroid/graphics/Rect;->height()I

    move-result v1

    if-lez v1, :cond_4

    invoke-virtual {v4}, Landroid/graphics/Rect;->centerX()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v4}, Landroid/graphics/Rect;->centerY()I

    move-result v4

    int-to-float v4, v4

    invoke-virtual {v0, v1, v4}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->h(FF)Z

    :goto_1
    iput-boolean v2, p0, LA1/k;->c:Z

    const-string v0, "Tapped WhatsApp call button, watching for confirmation dialog..."

    invoke-static {v5, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_2

    :cond_3
    invoke-static {v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-static {v0, v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->a(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    const-string v0, "Tapped WhatsApp Call confirmation dialog button!"

    invoke-static {v5, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_4
    :goto_2
    iget v0, p0, LA1/k;->b:I

    add-int/2addr v0, v2

    iput v0, p0, LA1/k;->b:I

    if-ge v0, v3, :cond_5

    iget-object v0, p0, LA1/k;->f:Landroid/os/Handler;

    const-wide/16 v1, 0x15e

    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_5
    return-void
.end method
