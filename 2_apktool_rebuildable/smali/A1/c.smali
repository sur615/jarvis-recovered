.class public final synthetic LA1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;I)V
    .locals 0

    iput p2, p0, LA1/c;->b:I

    iput-object p1, p0, LA1/c;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    const/4 v0, 0x1

    iget-object v1, p0, LA1/c;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iget v2, p0, LA1/c;->b:I

    packed-switch v2, :pswitch_data_0

    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-virtual {v1, v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->P(I)V

    return-void

    :pswitch_0
    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-virtual {v1, v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->R(I)V

    return-void

    :pswitch_1
    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-virtual {v1, v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->T(I)V

    return-void

    :pswitch_2
    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-virtual {v1, v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->S(I)V

    return-void

    :pswitch_3
    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-virtual {v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->F(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const-string v0, "JarvisAccessibility"

    const-string v2, "Verified: WhatsApp entry field is clear. Disarming send."

    invoke-static {v0, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v0, 0x0

    iput-boolean v0, v1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->c:Z

    const/4 v0, 0x0

    iput-object v0, v1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->d:Ljava/lang/String;

    :cond_1
    return-void

    :pswitch_4
    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-virtual {v1, v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->Q(I)V

    return-void

    :pswitch_5
    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-virtual {v1, v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->O(I)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
