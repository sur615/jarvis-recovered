.class public final LQ1/u;
.super Landroid/view/GestureDetector$SimpleOnGestureListener;
.source "SourceFile"


# instance fields
.field public final synthetic a:LQ1/v;


# direct methods
.method public constructor <init>(LQ1/v;)V
    .locals 0

    iput-object p1, p0, LQ1/u;->a:LQ1/v;

    invoke-direct {p0}, Landroid/view/GestureDetector$SimpleOnGestureListener;-><init>()V

    return-void
.end method


# virtual methods
.method public final onLongPress(Landroid/view/MotionEvent;)V
    .locals 1

    const-string v0, "e"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, LQ1/u;->a:LQ1/v;

    invoke-virtual {p1}, Ld0/t;->g()Lh/i;

    move-result-object p1

    instance-of v0, p1, Lcom/jarvis/assistant/ui/home/MainActivity;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/jarvis/assistant/ui/home/MainActivity;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/home/MainActivity;->x()V

    :cond_1
    return-void
.end method

.method public final onSingleTapConfirmed(Landroid/view/MotionEvent;)Z
    .locals 1

    const-string v0, "e"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, LQ1/u;->a:LQ1/v;

    invoke-virtual {p1}, Ld0/t;->g()Lh/i;

    move-result-object p1

    instance-of v0, p1, Lcom/jarvis/assistant/ui/home/MainActivity;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/jarvis/assistant/ui/home/MainActivity;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/home/MainActivity;->y()V

    :cond_1
    const/4 p1, 0x1

    return p1
.end method
