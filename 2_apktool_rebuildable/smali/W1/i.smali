.class public final synthetic LW1/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk2/a;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

.field public final synthetic d:Ljava/io/Serializable;

.field public final synthetic e:Ljava/io/Serializable;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Ljava/io/Serializable;Ljava/io/Serializable;I)V
    .locals 0

    iput p4, p0, LW1/i;->b:I

    iput-object p1, p0, LW1/i;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object p2, p0, LW1/i;->d:Ljava/io/Serializable;

    iput-object p3, p0, LW1/i;->e:Ljava/io/Serializable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LW1/i;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LW1/i;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iget-object v1, p0, LW1/i;->d:Ljava/io/Serializable;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LW1/i;->e:Ljava/io/Serializable;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->N(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LW1/i;->d:Ljava/io/Serializable;

    check-cast v0, Lkotlin/jvm/internal/r;

    iget v0, v0, Lkotlin/jvm/internal/r;->b:F

    iget-object v1, p0, LW1/i;->e:Ljava/io/Serializable;

    check-cast v1, Lkotlin/jvm/internal/r;

    iget v1, v1, Lkotlin/jvm/internal/r;->b:F

    iget-object v2, p0, LW1/i;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-virtual {v2, v0, v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->h(FF)Z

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
