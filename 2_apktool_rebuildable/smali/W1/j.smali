.class public final synthetic LW1/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk2/a;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

.field public final synthetic d:LW1/f;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;LW1/f;I)V
    .locals 0

    iput p3, p0, LW1/j;->b:I

    iput-object p1, p0, LW1/j;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object p2, p0, LW1/j;->d:LW1/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LW1/j;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LW1/j;->d:LW1/f;

    iget-object v0, v0, LW1/f;->f:Landroid/graphics/Rect;

    iget-object v1, p0, LW1/j;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-virtual {v1, v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->M(Landroid/graphics/Rect;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LW1/j;->d:LW1/f;

    iget-object v0, v0, LW1/f;->f:Landroid/graphics/Rect;

    iget-object v1, p0, LW1/j;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-virtual {v1, v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->M(Landroid/graphics/Rect;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LW1/j;->d:LW1/f;

    iget-object v0, v0, LW1/f;->f:Landroid/graphics/Rect;

    iget-object v1, p0, LW1/j;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-virtual {v1, v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->M(Landroid/graphics/Rect;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, p0, LW1/j;->d:LW1/f;

    iget-object v0, v0, LW1/f;->f:Landroid/graphics/Rect;

    iget-object v1, p0, LW1/j;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-virtual {v1, v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->M(Landroid/graphics/Rect;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_3
    iget-object v0, p0, LW1/j;->d:LW1/f;

    iget-object v0, v0, LW1/f;->f:Landroid/graphics/Rect;

    iget-object v1, p0, LW1/j;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-virtual {v1, v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->M(Landroid/graphics/Rect;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
