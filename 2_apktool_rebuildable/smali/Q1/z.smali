.class public final synthetic LQ1/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic a:Lcom/jarvis/assistant/ui/home/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/home/MainActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ1/z;->a:Lcom/jarvis/assistant/ui/home/MainActivity;

    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 0

    sget p1, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    iget-object p1, p0, LQ1/z;->a:Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/home/MainActivity;->x()V

    const/4 p1, 0x1

    return p1
.end method
