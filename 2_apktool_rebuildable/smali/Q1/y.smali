.class public final synthetic LQ1/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/home/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V
    .locals 0

    iput p2, p0, LQ1/y;->b:I

    iput-object p1, p0, LQ1/y;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, LQ1/y;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    iget v0, p0, LQ1/y;->b:I

    packed-switch v0, :pswitch_data_0

    sget v0, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/home/MainActivity;->y()V

    return-void

    :pswitch_0
    sget v0, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    const/4 v0, 0x3

    invoke-virtual {p1, v0}, Lcom/jarvis/assistant/ui/home/MainActivity;->z(I)V

    return-void

    :pswitch_1
    sget v0, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    const/4 v0, 0x2

    invoke-virtual {p1, v0}, Lcom/jarvis/assistant/ui/home/MainActivity;->z(I)V

    return-void

    :pswitch_2
    sget v0, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lcom/jarvis/assistant/ui/home/MainActivity;->z(I)V

    return-void

    :pswitch_3
    sget v0, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/jarvis/assistant/ui/home/MainActivity;->z(I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
