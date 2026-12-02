.class public final synthetic LW1/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk2/a;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;I)V
    .locals 0

    iput p2, p0, LW1/k;->b:I

    iput-object p1, p0, LW1/k;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LW1/k;->b:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "down"

    const-string v1, "large"

    iget-object v2, p0, LW1/k;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-virtual {v2, v0, v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->N(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_0
    const-string v0, "down"

    const-string v1, "medium"

    iget-object v2, p0, LW1/k;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-virtual {v2, v0, v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->N(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
