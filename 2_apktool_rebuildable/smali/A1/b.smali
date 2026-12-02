.class public final synthetic LA1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;II)V
    .locals 0

    iput p3, p0, LA1/b;->b:I

    iput-object p1, p0, LA1/b;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput p2, p0, LA1/b;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, LA1/b;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iget v1, p0, LA1/b;->d:I

    iget v2, p0, LA1/b;->b:I

    packed-switch v2, :pswitch_data_0

    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->S(I)V

    return-void

    :pswitch_0
    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->P(I)V

    return-void

    :pswitch_1
    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->O(I)V

    return-void

    :pswitch_2
    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->Q(I)V

    return-void

    :pswitch_3
    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->T(I)V

    return-void

    :pswitch_4
    sget-object v2, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, v1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->R(I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
