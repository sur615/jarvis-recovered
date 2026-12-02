.class public final LQ1/J;
.super Lkotlin/jvm/internal/j;
.source "SourceFile"

# interfaces
.implements Lk2/a;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/home/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V
    .locals 0

    iput p2, p0, LQ1/J;->b:I

    iput-object p1, p0, LQ1/J;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LQ1/J;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LQ1/J;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-virtual {v0}, Lb/o;->a()Lg0/c;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LQ1/J;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-virtual {v0}, Lb/o;->d()Landroidx/lifecycle/h0;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LQ1/J;->c:Lcom/jarvis/assistant/ui/home/MainActivity;

    iget-object v0, v0, Lb/o;->s:LX1/g;

    invoke-virtual {v0}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/lifecycle/f0;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
