.class public final LA1/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public c:I

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/widget/TextView;Landroid/graphics/Typeface;I)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LA1/j;->b:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA1/j;->d:Ljava/lang/Object;

    iput-object p2, p0, LA1/j;->e:Ljava/lang/Object;

    iput p3, p0, LA1/j;->c:I

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Landroid/view/View;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LA1/j;->b:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA1/j;->e:Ljava/lang/Object;

    iput-object p2, p0, LA1/j;->d:Ljava/lang/Object;

    iput p3, p0, LA1/j;->c:I

    return-void
.end method

.method public constructor <init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Landroid/os/Handler;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LA1/j;->b:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LA1/j;->d:Ljava/lang/Object;

    iput-object p2, p0, LA1/j;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, LA1/j;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LA1/j;->e:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Typeface;

    iget v1, p0, LA1/j;->c:I

    iget-object v2, p0, LA1/j;->d:Ljava/lang/Object;

    check-cast v2, Landroid/widget/TextView;

    invoke-virtual {v2, v0, v1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    return-void

    :pswitch_0
    iget-object v0, p0, LA1/j;->e:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    iget-object v1, p0, LA1/j;->d:Ljava/lang/Object;

    check-cast v1, Landroid/view/View;

    iget v2, p0, LA1/j;->c:I

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->K(Landroid/view/View;IZ)V

    return-void

    :pswitch_1
    iget-object v0, p0, LA1/j;->d:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-virtual {v0}, Landroid/accessibilityservice/AccessibilityService;->getRootInActiveWindow()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-static {v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->C(Landroid/view/accessibility/AccessibilityNodeInfo;)Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-static {v0, v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->a(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    iget v0, p0, LA1/j;->c:I

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Successfully tapped WhatsApp send button on attempt "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ". Disarming."

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "JarvisAccessibility"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_0
    iget v0, p0, LA1/j;->c:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, LA1/j;->c:I

    const/16 v1, 0xe

    if-ge v0, v1, :cond_1

    iget-object v0, p0, LA1/j;->e:Ljava/lang/Object;

    check-cast v0, Landroid/os/Handler;

    const-wide/16 v1, 0x12c

    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_1
    :goto_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
